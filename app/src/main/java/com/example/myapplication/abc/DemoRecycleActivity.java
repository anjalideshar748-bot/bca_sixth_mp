package com.example.myapplication.abc;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.R;

public class DemoRecycleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_demo_recycle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RecyclerView rv = findViewById(R.id.recycle_view);
        RecycleAdapter adapter=new RecycleAdapter();
        //LinearLayoutManager layoutManager=new LinearLayoutManager(this);
        //LinearLayoutManager layoutManager=new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        GridLayoutManager layoutManager=new GridLayoutManager(this,3);
        rv.setLayoutManager(layoutManager);
        rv.setAdapter(adapter);
    }
}
class RecycleAdapter extends RecyclerView.Adapter<RecycleAdapter.MyViewHolder>{
    String[] name = {"Abhash", "Anjali", "Bimal", "Dipen", "Joyesh",
            "Mallika", "Manisa", "Manjit", "Nabaraj", "Nayan",
            "Nirjala", "Pratiksha"};
    String[] nickName = {"Hallankari", "Hasmati", "Silent", "Chasmis", "Joker",
            "Motax", "Small", "Galatey", "LoverBoi", "Mote",
            "Gayab", "Danger"
    };
    int[] images = {com.example.myapplication.R.drawable.anjali, com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img,
            com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img,
            com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img, com.example.myapplication.R.drawable.img,
            com.example.myapplication.R.drawable.img};


    @NonNull
    @Override
    public RecycleAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_row_list,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecycleAdapter.MyViewHolder holder, int position) {
        holder.img.setImageResource(images[position]);
        holder.tvName.setText(name[position]);
        holder.tvNickname.setText(nickName[position]);
    }

    @Override
    public int getItemCount() {

        return images.length;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvName;
        TextView tvNickname;
        public MyViewHolder(@NonNull View itemView) {

            super(itemView);
            img=itemView.findViewById(R.id.myImg);
            tvName=itemView.findViewById(R.id.name);
            tvNickname=itemView.findViewById(R.id.nickname);
        }
    }
}
