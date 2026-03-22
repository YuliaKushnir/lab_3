package com.example.lab_3;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class InputFragment extends Fragment {
    private RadioGroup radioGroup;
    private CheckBox checkBox, checkBox2, checkBox3;
    private Button buttonOk, buttonOpen;

    private OnInputListener listener;

    public interface OnInputListener {
        void onSendResult(String text);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnInputListener) {
            listener = (OnInputListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnInputListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_input, container, false);

        radioGroup = v.findViewById(R.id.radioGroup);
        checkBox = v.findViewById(R.id.checkBox);
        checkBox2 = v.findViewById(R.id.checkBox2);
        checkBox3 = v.findViewById(R.id.checkBox3);
        buttonOk = v.findViewById(R.id.buttonOk);
        buttonOpen = v.findViewById(R.id.buttonOpen);

        buttonOk.setOnClickListener(view -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(getActivity(), "Виберіть діаметр", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = v.findViewById(selectedId);
            StringBuilder result = new StringBuilder("\nПіца діаметром: " + rb.getText() + "\nОбрано додаткові опції: ");
            if (checkBox.isChecked()) result.append("Додатковий сир; ");
            if (checkBox2.isChecked()) result.append("Безглютенове тісто; ");
            if (checkBox3.isChecked()) result.append("Борт хот-дог; ");
            listener.onSendResult(result.toString());
        });

        buttonOpen.setOnClickListener(view -> {
            String textFromFile = ((MainActivity) getActivity()).readFromFile();
            if (textFromFile.isEmpty()) {
                Toast.makeText(getActivity(), "Файл порожній або відсутній", Toast.LENGTH_SHORT).show();
                return;
            }

            ResultFragment fragment = ResultFragment.newInstance(textFromFile);
            getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.main, fragment)
                    .commit();
        });

        return v;
    }
}