package com.example.dialogwindows;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class TestSelectDialog extends DialogFragment {

    final String[] animals = new String[] {
            "Тигр",
            "Кролик",
            "Олень",
            "Волк",
            "Корова"
    };


    final boolean[] correct = new boolean[] { false, true, true, false, true };

    final boolean[] checked = new boolean[animals.length];


    private Dialogs mainWindow;

    @Override
    public void onAttach(Context context){
        super.onAttach(context);
        mainWindow = (Dialogs) context;
    }

    @NonNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());

        return builder
                .setTitle("Выберите только травоядных животных (выберите >= 2)")
                .setIcon(R.mipmap.ic_launcher)
                .setMultiChoiceItems(animals, checked, (dialog, which, isChecked) -> {
                    checked[which] = isChecked;
                })
                .setPositiveButton("Завершить", this::processFeedBack)
                .setNegativeButton("Отмена", this::processFeedBack).
                create();
    }



    private void processFeedBack(DialogInterface dialog, int which){
        if (which == -1){
            int selectedCount = 0;
            boolean allSelectedAreCorrect = true;
            for (int i = 0; i < checked.length; i++) {
                if (checked[i]) {
                    selectedCount++;
                    if (!correct[i]) {
                        allSelectedAreCorrect = false;
                    }
                }
            }
            if (selectedCount >= 2 && allSelectedAreCorrect) {
                mainWindow.showToast("Всё верно");
            } else {

                mainWindow.hideButtons();

                mainWindow.showToast("Неверно — все кнопки скрыты");
            }
        }
        else {
            mainWindow.showToast("Закрытие диалога" );
        }

    }

}
