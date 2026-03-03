package com.example.rmp_lab_2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class MainFragment extends BaseFragment {

    // Интерфейс обратного вызова для связи с активити
    public interface Callbacks {
        void onFirstButtonClicked();
        void onSecondButtonClicked();
    }

    private Callbacks callbacks;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        // Проверяем, что активити реализует наш интерфейс
        if (context instanceof Callbacks) {
            callbacks = (Callbacks) context;
        } else {
            throw new ClassCastException(context.toString() +
                    " должен реализовывать MainFragment.Callbacks");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Подключаем макет фрагмента
        View view = inflater.inflate(R.layout.fragment_main, container, false);
        Button btnActivity = view.findViewById(R.id.btn_activity);
        Button btnFragment = view.findViewById(R.id.btn_fragment);

        btnActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callbacks.onFirstButtonClicked();
            }
        });

        btnFragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callbacks.onSecondButtonClicked();
            }
        });

        return view;
    }
}

