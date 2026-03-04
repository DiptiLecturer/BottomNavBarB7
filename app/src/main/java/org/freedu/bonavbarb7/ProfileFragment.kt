package org.freedu.bonavbarb7

import android.os.Bundle
import android.view.Gravity
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView


class ProfileFragment : Fragment() {

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
        ): View? {
            val textView = TextView(requireContext())
            textView.text = "Profile Fragment"
            textView.textSize = 33f
            textView.gravity = Gravity.CENTER
            return textView
        }
    }