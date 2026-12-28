package es.rafapuig.pmdm.lifecycle.views.awareness.intro

import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import es.rafapuig.pmdm.compose.lifecycle.TAG

class MyObserver : DefaultLifecycleObserver {

    override fun onCreate(owner: LifecycleOwner) {
        Log.i(TAG, "$owner onCreate")
    }

    override fun onStart(owner: LifecycleOwner) {
        Log.i(TAG, "$owner onStart")
    }

    override fun onResume(owner: LifecycleOwner) {
        Log.i(TAG, "$owner onResume")
    }

    override fun onPause(owner: LifecycleOwner) {
        Log.i(TAG, "$owner onPause")
    }

    override fun onStop(owner: LifecycleOwner) {
        Log.i(TAG, "$owner onStop")
    }

    override fun onDestroy(owner: LifecycleOwner) {
        Log.i(TAG, "$owner onDestroy")
    }


}