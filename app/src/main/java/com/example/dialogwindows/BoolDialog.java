package com.example.dialogwindows;


import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.annotation.NonNull;

public class BoolDialog extends DialogFragment {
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
                .setTitle("Кнопка 3")
                .setIcon(R.mipmap.ic_launcher)
                .setMessage("Dialog с текстом")
                .setPositiveButton("OK", this::processFeedBack)
                .setNegativeButton("Отмена", this::processFeedBack).
                create();
    }

    public void processFeedBack(DialogInterface dialog, int which){


        if (which == -1){
            mainWindow.changeBtnColor();
        }
        else {
            mainWindow.showToast("Закрытие диалога" );
        }

    }


}