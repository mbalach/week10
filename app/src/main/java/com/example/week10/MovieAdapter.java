package com.example.week10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    // 3. Methods
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        if (!movie.getTitle().isEmpty()) {
            holder.titleTextView.setText(movie.getTitle());
        } else {
            holder.titleTextView.setText("No Title");
        }
        if (movie.getYear() != null) {
            holder.yearTextView.setText(String.valueOf(movie.getYear()));
        } else {
            holder.yearTextView.setText("No Year");
        }
        if (!movie.getGenre().isEmpty()) {
            holder.genreTextView.setText(movie.getGenre());
        } else {
            holder.genreTextView.setText("No Genre");
        }
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView;
        TextView yearTextView;
        TextView genreTextView;

        public MovieViewHolder(View itemView) {
            super(itemView); // needs itemView, not empty!
            titleTextView = itemView.findViewById(R.id.titleTextView);
            yearTextView = itemView.findViewById(R.id.yearTextView);
            genreTextView = itemView.findViewById(R.id.genreTextView);
        }
    }
}
