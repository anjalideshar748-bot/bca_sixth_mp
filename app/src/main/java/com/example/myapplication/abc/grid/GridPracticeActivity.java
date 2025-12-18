package com.example.myapplication.abc.grid;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class GridPracticeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grid_practice);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        GridView main_grid=findViewById(R.id.main_grid);
        GridAdapter adapter=new GridAdapter(GridPracticeActivity.this);
        main_grid.setAdapter(adapter);

        }
    }

 class GridAdapter extends BaseAdapter{
     String[] name = {"Abhash", "Anjali", "Bimal", "Dipen", "Joyesh",
             "Mallika", "Manisa", "Manjit", "Nabaraj", "Nayan",
             "Nirjala", "Pratiksha"};
     String[] nickName = {"Hallankari", "Hasmati", "Silent", "Chasmis", "Joker",
             "Motax", "Small", "Galatey", "LoverBoi", "Mote",
             "Gayab", "Danger"
     };
     int[] images = {R.drawable.anjali,R.drawable.img,R.drawable.img,
             R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,
             R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,
             R.drawable.img};

     private final Context myContext;
     GridAdapter(Context context){
         myContext=context;
     }


         @Override
     public int getCount() {
         return images.length;
     }

     @Override
     public Object getItem(int position) {
         return images[position];
     }

     @Override
     public long getItemId(int position) {
         return position;
     }

     @Override
     public View getView(int position, View view, ViewGroup parent) {

         view = LayoutInflater.from(myContext).inflate(R.layout.activity_grid_practice,parent, false);
     //   ImageView img= view.findViewById(R.id.grid_img);
    //    TextView Name=view.findViewById(R.id.name);
     //    TextView nickname=view.findViewById(R.id.nickname);

         //data halne
//         img.setImageResource(images[position]);
//         Name.setText(name[position]);
   //      nickname.setText(nickName[position]);
         return view;
     }
 }