package com.example.myapplication.abc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class ParentActivity extends AppCompatActivity {

    private ActivityResultLauncher<Object> result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_parent);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnAddUser = findViewById(R.id.btnAddUser);
        //register the launcher to get the result

         registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
             @Override
             public void onActivityResult(ActivityResult o) {
                 Intent data=o.getData();
                 String userName=data.getStringExtra("user_name");
                 Toast.makeText(ParentActivity.this, "", Toast.LENGTH_SHORT).show();
             }
         });
       /* result= registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
         @Override
         public void onActivityResult(ActivityResult o) {
             Intent data=o.getData();
             String userName=data.getStringExtra("user_name");
             Toast.makeText(ParentActivity.this, "", Toast.LENGTH_SHORT).show();

         }
     }); */
//        ActivityResultLauncher<Intent> mStartForResult =
//                registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
//                new ActivityResultCallback<ActivityResult>() {
//                    @Override
//                    public void onActivityResult(ActivityResult result) {
//                        if()
//                        if (result.getResultCode() == RESULT_CANCELED) {
//                            Toast.makeText(ParentActivity.this, "Action cancelled", Toast.LENGTH_SHORT).show();
//                        }
//                    }
//                });
//        btnAddUser.setOnClickListener(v -> {
//
//            Intent intent = new Intent(ParentActivity.this, AddUserActivity.class);
//            mStartForResult.launch(intent);
//        });
  }

    public void onAddClick(View view) {
        Intent intent=new Intent(ParentActivity.this,AddUserActivity.class);
        result.launch(intent);
    }
}