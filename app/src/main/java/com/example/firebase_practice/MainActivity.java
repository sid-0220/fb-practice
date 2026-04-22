package com.example.firebase_practice;

import java.util.*;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private FloatingActionButton floatingActionButton;
    private RecyclerView quotesRecyclerView;
    private QuoteAdapter quoteAdapter;
    private List<Quote> quoteList;
    private DatabaseReference databaseReference;
    private ValueEventListener quoteEventListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        floatingActionButton = findViewById(R.id.floatingActionButton);
        floatingActionButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddQuoteActivity.class);
            startActivity(intent);
        });

        // Setup RecyclerView
        quotesRecyclerView = findViewById(R.id.quotes_rv);
        quotesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        quoteList = new ArrayList<>();
        quoteAdapter = new QuoteAdapter(this, quoteList);
        quotesRecyclerView.setAdapter(quoteAdapter);

        // Firebase reference
        databaseReference = FirebaseDatabase.getInstance().getReference("quotes");

        loadQuotesFromFirebase();
    }

    private void loadQuotesFromFirebase() {
        quoteEventListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<Quote> fetchedQuotes = new ArrayList<>();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Quote quote = dataSnapshot.getValue(Quote.class);
                    if (quote != null) {
                        fetchedQuotes.add(quote);
                    }
                }
                quoteAdapter.updateList(fetchedQuotes);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Handle possible errors (e.g., show a toast)
            }
        };
        databaseReference.addValueEventListener(quoteEventListener);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseReference != null && quoteEventListener != null) {
            databaseReference.removeEventListener(quoteEventListener);
        }
    }
}