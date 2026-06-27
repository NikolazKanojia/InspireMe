package com.project.inspireme

import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.project.inspireme.databinding.FragmentSignUpBinding


class SignUpFragment : Fragment() {

    private lateinit var binding: FragmentSignUpBinding
    private lateinit var checkLength: CheckBox
    private lateinit var checkNumber: CheckBox
    private lateinit var checkSpecial: CheckBox
    private var isPasswordVisible = false
    private var iscomfirmPasswordVisible = false
    lateinit var sharedPreferences: SharedPreferences
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentSignUpBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        animateViews()
        setupListeners()
        setupPasswordValidation()

        checkLength              = view.findViewById(R.id.checkLength)
        checkNumber              = view.findViewById(R.id.checkNumber)
        checkSpecial             = view.findViewById(R.id.checkSpecial)
        // All unchecked initially
        checkLength.isChecked = false
        checkNumber.isChecked = false
        checkSpecial.isChecked = false
    }

    private fun setupPasswordValidation() {
        binding.etPassword.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                validatePasswordRules(s?.toString() ?: "")
            }
        })
    }

    private fun validatePasswordRules(password: String) {
        checkLength.isChecked = password.length >= 8
        checkNumber.isChecked = password.any { it.isDigit() }
        checkSpecial.isChecked = password.any { !it.isLetterOrDigit() }
    }


    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        binding.btnSignUp.setOnClickListener {
            handleSignUp()
        }
        binding.tvLogin.setOnClickListener {
            findNavController().navigate(R.id.action_signUpFragment_to_loginFragment2)
        }
        binding.btnTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                binding.etPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.btnTogglePassword.setColorFilter(Color.parseColor("#667eea"))
            } else {
                binding.etPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.btnTogglePassword.setColorFilter(Color.parseColor("#bbbccc"))
            }
            // Keep cursor at end
            binding.etPassword.setSelection(binding.etPassword.text.length)
        }

        binding.btnToggleConfirmPassword.setOnClickListener {
            iscomfirmPasswordVisible = !iscomfirmPasswordVisible
            if (iscomfirmPasswordVisible) {
                binding.etConfirmPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.btnToggleConfirmPassword.setColorFilter(Color.parseColor("#667eea"))
            } else {
                binding.etConfirmPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.btnToggleConfirmPassword.setColorFilter(Color.parseColor("#bbbccc"))
            }
            // Keep cursor at end
            binding.etPassword.setSelection(binding.etPassword.text.length)
        }
    }

    private fun handleSignUp() {
        val fullName = binding.etFullName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()


        when {
            fullName.isEmpty() -> {
                binding.etFullName.error = "Please enter your full name"
                binding.etFullName.requestFocus()
            }

            email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding.etEmail.error = "Please enter a valid email address"
                binding.etEmail.requestFocus()
            }

            password.length < 8 -> {
                binding.etPassword.error = "Password must be at least 8 characters"
                binding.etPassword.requestFocus()
            }

            !password.any { it.isDigit() } -> {
                binding.etPassword.error = "Password must include at least one number"
                binding.etPassword.requestFocus()
            }

            !password.any { !it.isLetterOrDigit() } -> {
                binding.etPassword.error = "Password must include at least one special character"
                binding.etPassword.requestFocus()
            }

            password != confirmPassword -> {
                binding.etConfirmPassword.error = "Passwords do not match"
                binding.etConfirmPassword.requestFocus()
            }

            else -> {

                sharedPreferences = requireContext().getSharedPreferences(
                    "UserData",
                    android.content.Context.MODE_PRIVATE
                )

                val editor = sharedPreferences.edit()

                editor.putString("FULL_NAME", fullName)
                editor.putString("EMAIL", email)
                editor.putString("PASSWORD", password)
                editor.putBoolean("IS_LOGGED_IN", true)
                editor.apply()

                Toast.makeText(
                    requireContext(),
                    "Account created successfully!",
                    Toast.LENGTH_SHORT
                ).show()
                Toast.makeText(
                    requireContext(),
                    "Account created successfully!",
                    Toast.LENGTH_SHORT
                ).show()
                findNavController().navigate(R.id.action_signUpFragment_to_mainActivity)
            }
        }
    }

    private fun animateViews() {
        val root = requireView()
        val views = listOf(
            root.findViewById<View>(R.id.btnBack),
            root.findViewById<View>(R.id.ivAvatar),
            root.findViewById<View>(R.id.tvTitle),
            root.findViewById<View>(R.id.tvSubtitle),
            root.findViewById<View>(R.id.parentFullName),
            root.findViewById<View>(R.id.parentEmail),
            root.findViewById<View>(R.id.parentPassword),
            root.findViewById<View>(R.id.ConfirmPasswordContainer),
            root.findViewById<View>(R.id.parentcheckboxes),
            root.findViewById<View>(R.id.btnSignUp),
            root.findViewById<View>(R.id.parentAlreadyHaveAccount)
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

    override fun onDestroyView() {
        super.onDestroyView()
    }

}