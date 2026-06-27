package com.project.inspireme

import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.Spanned
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.text.style.ForegroundColorSpan
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.project.inspireme.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private lateinit var binding: FragmentLoginBinding
    private var isPasswordVisible = false
    lateinit var sharedPreferences: SharedPreferences
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentLoginBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment
        setupAppNameSpan()
        setupClickListeners()
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        animateViews()
    }


    override fun onResume() {
        super.onResume()
        binding.etPassword.text=null
    }

    private fun animateViews() {
        val root = binding.root
        val views = listOf(
            root.findViewById<View>(R.id.cardLogo),
            root.findViewById<View>(R.id.tvAppName),
            root.findViewById<View>(R.id.tvTagline),
            root.findViewById<View>(R.id.tvWelcome),
            root.findViewById<View>(R.id.tvSubtitle),
            root.findViewById<View>(R.id.cardEmail),
            root.findViewById<View>(R.id.cardPassword),
            root.findViewById<View>(R.id.tvForgotPassword),
            root.findViewById<View>(R.id.cardLoginBtn),
            root.findViewById<View>(R.id.llSignUp)
        )

        views.forEachIndexed { index, view ->
            view.alpha = 0f
            view.translationY = 40f
            view.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .setStartDelay((index * 60).toLong())
                .start()
        }
    }

    private fun setupClickListeners() {

        // Password visibility toggle
        binding.ivPasswordToggle.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                binding.etPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.ivPasswordToggle.setColorFilter(Color.parseColor("#667eea"))
            } else {
                binding.etPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.ivPasswordToggle.setColorFilter(Color.parseColor("#bbbccc"))
            }
            // Keep cursor at end
            binding.etPassword.setSelection(binding.etPassword.text.length)
        }

        // Login button
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (validateInput(email, password)) {
                performLogin(email, password)
            }
        }

        // Forgot password
        binding.tvForgotPassword.setOnClickListener {
           // Toast.makeText(requireContext(), "Forgot Password tapped", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_loginFragment_to_forgetPasswordFragment)
        }


        // Sign Up
        binding.tvSignUp.setOnClickListener {
            Toast.makeText(requireContext(), "Navigate to Sign Up", Toast.LENGTH_SHORT).show()
            it.findNavController().navigate(R.id.action_loginFragment_to_signUpFragment)
        }
    }

    private fun validateInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.etEmail.error = "Email is required"
            binding.etEmail.requestFocus()
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Enter a valid email"
            binding.etEmail.requestFocus()
            return false
        }
        if (password.isEmpty()) {
            binding.etPassword.error = "Password is required"
            binding.etPassword.requestFocus()
            return false
        }
        if (password.length < 6) {
            binding.etPassword.error = "Password must be at least 6 characters"
            binding.etPassword.requestFocus()
            return false
        }
        return true
    }

    private fun performLogin(email: String, password: String) {

        sharedPreferences =
            requireContext().getSharedPreferences("UserData", android.content.Context.MODE_PRIVATE)

        val savedEmail = sharedPreferences.getString("EMAIL", null)
        val savedPassword = sharedPreferences.getString("PASSWORD", null)
        sharedPreferences.edit()
            .putBoolean("IS_LOGGED_IN", true)
            .apply()

        // Check if account exists
        if (savedEmail == null || savedPassword == null) {
            Toast.makeText(
                requireContext(),
                "No account found. Please create an account first.",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        // Validate credentials
        if (email != savedEmail || password != savedPassword) {
            Toast.makeText(
                requireContext(),
                "Invalid Email or Password",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        // Login Success
        binding.btnLogin.isEnabled = false
        binding.btnLogin.text = "Logging in..."

        binding.btnLogin.postDelayed({

            if (!isAdded) return@postDelayed

            binding.btnLogin.isEnabled = true
            binding.btnLogin.text = "Login"

            Toast.makeText(
                requireContext(),
                "Login Successful!",
                Toast.LENGTH_SHORT
            ).show()
            Log.i("login button ", "clicked ")
            findNavController().navigate(R.id.action_loginFragment_to_mainActivity)

        }, 1500)
    }

    private fun setupAppNameSpan() {
        val fullText = getString(R.string.app_name)
        val spannable = SpannableString(fullText)


        // "Task" → dark/black
        spannable.setSpan(
            ForegroundColorSpan(
                ContextCompat.getColor(requireContext(), R.color.start_color)
            ),
            0, 5,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        // "Flow" → brand purple
        spannable.setSpan(
            ForegroundColorSpan(
                ContextCompat.getColor(requireContext(), R.color.end_color)
            ),
            5, fullText.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        binding.tvAppName.text = spannable
    }

}