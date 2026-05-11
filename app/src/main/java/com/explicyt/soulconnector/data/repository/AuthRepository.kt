package com.explicyt.soulconnector.data.repository

import android.content.Context
import androidx.activity.contextaware.ContextAwareHelper
import androidx.credentials.CredentialManager
import com.explicyt.soulconnector.GoogleSignInActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthRepository(val context: Context) {

    // [START declare_auth]
    private var auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    // [END declare_auth]

}