package com.example.rmp_lab_2;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends BaseActivity implements MainFragment.Callbacks {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Если приложение только запущено
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, new MainFragment())
                    .commit();
        }
    }

    // Обработка нажатия кнопки для открытия новой активити
    @Override
    public void onFirstButtonClicked() {
        Intent intent = new Intent(this, SecondActivity.class);
        // Флаги позволяют корректно управлять стэком активити
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    // Обработка нажатия кнопки для замены фрагмента
    @Override
    public void onSecondButtonClicked() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new DetailFragment())
                .addToBackStack(null)  // Добавляем транзакцию в back stack
                .commit();
    }
}

