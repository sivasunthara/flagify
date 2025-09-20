package com.example.flagify;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

public class ScoreboardActivity extends AppCompatActivity {

    RecyclerView rvScores;
    ArrayList<Integer> scores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scoreboard);

        rvScores = findViewById(R.id.rvScores);

        // Get scores from Player class
        scores = new ArrayList<>(Player.scores);

        // Sort scores descending (highest first)
        Collections.sort(scores, Collections.reverseOrder());

        rvScores.setLayoutManager(new LinearLayoutManager(this));
        rvScores.setAdapter(new ScoreAdapter(scores));
    }

    class ScoreAdapter extends RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder> {

        ArrayList<Integer> scores;

        ScoreAdapter(ArrayList<Integer> scores) {
            this.scores = scores;
        }

        @NonNull
        @Override
        public ScoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_score, parent, false);
            return new ScoreViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ScoreViewHolder holder, int position) {
            int score = scores.get(position);
            holder.tvAttempt.setText("Attempt " + (position + 1));
            holder.tvScore.setText(String.valueOf(score));

            // Highlight highest score (first item)
            if (position == 0) {
                holder.itemView.setBackgroundColor(Color.parseColor("#00FFAA"));
                holder.tvAttempt.setTextColor(Color.BLACK);
                holder.tvScore.setTextColor(Color.BLACK);
            } else {
                holder.itemView.setBackgroundColor(Color.parseColor("#222222"));
                holder.tvAttempt.setTextColor(Color.WHITE);
                holder.tvScore.setTextColor(Color.parseColor("#00FFAA"));
            }
        }

        @Override
        public int getItemCount() {
            return scores.size();
        }

        class ScoreViewHolder extends RecyclerView.ViewHolder {

            TextView tvAttempt, tvScore;

            public ScoreViewHolder(@NonNull View itemView) {
                super(itemView);
                tvAttempt = itemView.findViewById(R.id.tvAttempt);
                tvScore = itemView.findViewById(R.id.tvScore);
            }
        }
    }
}
