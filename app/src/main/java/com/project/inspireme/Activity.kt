package com.project.inspireme

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.project.inspireme.databinding.ActivityBinding
import com.project.inspireme.databinding.ActivityMainBinding

class Activity : AppCompatActivity() {

    lateinit var binding: ActivityBinding
private lateinit var navController: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        binding=ActivityBinding.inflate(layoutInflater)
        setContentView(binding.root )

    }


    override fun onSupportNavigateUp(): Boolean {
        navController=findNavController(R.id.navHostFragmentContainerView)
        return navController.navigateUp()|| super.onSupportNavigateUp()
    }

}