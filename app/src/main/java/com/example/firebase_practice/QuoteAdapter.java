package com.example.firebase_practice;

import java.util.*;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class QuoteAdapter extends RecyclerView.Adapter<QuoteViewHolder> {

    private Context context;
    private List<Quote> quoteList;

    public QuoteAdapter(Context context, List<Quote> quoteList) {
        this.context = context;
        this.quoteList = quoteList;
    }

    @NonNull
    @Override
    public QuoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.quote_item, parent, false);
        return new QuoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuoteViewHolder holder, int position) {
        Quote quote = quoteList.get(position);
        holder.quotesTv.setText(quote.getQuote());
        // Format the author with a tilde and space
        holder.authorTv.setText("~ " + quote.getAuthor());
    }

    @Override
    public int getItemCount() {
        return quoteList.size();
    }

    // Helper method to update the list dynamically
    public void updateList(List<Quote> newList) {
        quoteList = newList;
        notifyDataSetChanged();
    }
}