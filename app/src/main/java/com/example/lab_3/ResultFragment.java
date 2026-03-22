package com.example.lab_3;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ResultFragment extends Fragment {

    private static final String ARG_TEXT = "arg_text";
    TextView resultText;
    Button buttonBack;

    OnCancelListener listener;

    public interface OnCancelListener {
        void onCancel();
    }

    public static ResultFragment newInstance(String text) {
        ResultFragment fragment = new ResultFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_TEXT, text);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnCancelListener) {
            listener = (OnCancelListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnCancelListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_result, container, false);

        resultText = v.findViewById(R.id.textResult);
        buttonBack = v.findViewById(R.id.buttonBack);

        if (getArguments() != null && getArguments().containsKey(ARG_TEXT)) {
            resultText.setText(getArguments().getString(ARG_TEXT));
        } else {
            resultText.setText("Дані відсутні");
        }

        buttonBack.setOnClickListener(view -> {
            if (listener != null) {
                listener.onCancel();
            }
        });

        return v;
    }
}