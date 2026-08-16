package com.example.quoteapp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvQuoteText;
    private TextView tvQuoteAuthor;
    private TextView btnNewQuote;
    private ImageView btnShare;

    private final List<Quote> quoteList = new ArrayList<>();
    private final Random random = new Random();
    private int lastIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuoteText = findViewById(R.id.tvQuoteText);
        tvQuoteAuthor = findViewById(R.id.tvQuoteAuthor);
        btnNewQuote = findViewById(R.id.btnNewQuote);
        btnShare = findViewById(R.id.btnShare);

        setupQuotes();
        showRandomQuote();

        btnNewQuote.setOnClickListener(v -> showRandomQuote());
        btnShare.setOnClickListener(v -> shareCurrentQuote());
    }

    private void setupQuotes() {
        quoteList.add(new Quote("The only way to do great work is to love what you do.", "Steve Jobs"));
        quoteList.add(new Quote("Life is what happens when you're busy making other plans.", "John Lennon"));
        quoteList.add(new Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"));
        quoteList.add(new Quote("It does not matter how slowly you go as long as you do not stop.", "Confucius"));
        quoteList.add(new Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"));
        quoteList.add(new Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"));
        quoteList.add(new Quote("The only limit to our realization of tomorrow is our doubts of today.", "Franklin D. Roosevelt"));
        quoteList.add(new Quote("Do not wait to strike till the iron is hot, but make it hot by striking.", "William Butler Yeats"));
        quoteList.add(new Quote("Whether you think you can or you think you can't, you're right.", "Henry Ford"));
        quoteList.add(new Quote("The best way to predict the future is to create it.", "Peter Drucker"));
        quoteList.add(new Quote("Your time is limited, so don't waste it living someone else's life.", "Steve Jobs"));
        quoteList.add(new Quote("In the middle of difficulty lies opportunity.", "Albert Einstein"));
        quoteList.add(new Quote("It always seems impossible until it's done.", "Nelson Mandela"));
        quoteList.add(new Quote("What lies behind us and what lies before us are tiny matters compared to what lies within us.", "Ralph Waldo Emerson"));
        quoteList.add(new Quote("Act as if what you do makes a difference. It does.", "William James"));
    }

    private void showRandomQuote() {
        if (quoteList.isEmpty()) return;

        int newIndex;
        if (quoteList.size() == 1) {
            newIndex = 0;
        } else {
            do {
                newIndex = random.nextInt(quoteList.size());
            } while (newIndex == lastIndex);
        }
        lastIndex = newIndex;

        final Quote quote = quoteList.get(newIndex);

        // Fade-out, swap text, fade-in animation for a smooth, professional feel
        View card = findViewById(R.id.cardQuote);
        card.animate()
                .alpha(0f)
                .translationY(20f)
                .setDuration(180)
                .setInterpolator(new AccelerateInterpolator())
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        tvQuoteText.setText(quote.getText());
                        tvQuoteAuthor.setText(String.format("— %s", quote.getAuthor()));
                        card.setTranslationY(-20f);
                        card.animate()
                                .alpha(1f)
                                .translationY(0f)
                                .setDuration(220)
                                .setInterpolator(new DecelerateInterpolator())
                                .setListener(null)
                                .start();
                    }
                })
                .start();
    }

    private void shareCurrentQuote() {
        String text = tvQuoteText.getText().toString();
        String author = tvQuoteAuthor.getText().toString();
        String shareBody = text + "\n" + author;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.share_intent_title)));
    }
}
