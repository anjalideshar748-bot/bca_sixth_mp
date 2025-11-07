package com.example.myapplication.abc.dialogs;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class MyDialogActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_dialog);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button customButton=findViewById(R.id.btn_custom);
        customButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              Dialog myDialog =new Dialog(MyDialogActivity.this);
              myDialog.setContentView(R.layout.activity_custom_dialog);
              //start referencing views
                Button btnyes= myDialog.findViewById(R.id.yes);
                Button btnno=myDialog.findViewById(R.id.no);
                btnyes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MyDialogActivity.this, "let's go", Toast.LENGTH_SHORT).show();
                        myDialog.dismiss();
                    }
                });
                btnno.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MyDialogActivity.this, "go back where you came from", Toast.LENGTH_SHORT).show();
                        myDialog.dismiss();


                    }
                });
              myDialog.show();
            }
        });
         Button btnShowDialog=findViewById(R.id.btn_show_dialog);
         btnShowDialog.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 //todo; write dialog box code here
                AlertDialog.Builder dialog = new AlertDialog.Builder(MyDialogActivity.this);
                 dialog.setTitle("dialog title");
                 dialog.setCancelable(false);
                 dialog.setMessage("helloo");
                 dialog.setPositiveButton("yes", new DialogInterface.OnClickListener() {
                     @Override
                     public void onClick(DialogInterface dialog, int which) {
                         //todo; welcome
                         Toast.makeText(MyDialogActivity.this, "welcome ", Toast.LENGTH_SHORT).show();
                         dialog.cancel();
                     }
                 });
                 dialog.setNegativeButton("no", new DialogInterface.OnClickListener() {
                     @Override
                     public void onClick(DialogInterface dialog, int which) {
                         Toast.makeText(MyDialogActivity.this, "go back ", Toast.LENGTH_SHORT).show();
                         dialog.cancel();
                     }
                 });
                 dialog.setNeutralButton("what?", new DialogInterface.OnClickListener() {
                     @Override
                     public void onClick(DialogInterface dialog, int which) {
                         Toast.makeText(MyDialogActivity.this, "nothing ", Toast.LENGTH_SHORT).show();
                         dialog.cancel();
                     }
                 });
                 dialog.show();
             }
         });
    }
}