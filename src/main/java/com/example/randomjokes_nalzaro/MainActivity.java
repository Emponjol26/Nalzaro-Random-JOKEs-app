package com.example.randomjokes_nalzaro;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView jokeText;
    Button btnNext, btnBack, btnShare;

    int currentIndex = 0;

    String[] jokes = {
            "Why don’t programmers like nature? Too many bugs.",
            "Why did the developer go broke? Because he used up all his cache.",
            "Why do Java developers wear glasses? Because they don’t see sharp.",
            "I told my computer I needed a break, and it said no problem—it froze.",
            "Why was the computer cold? It left its Windows open.",
            "Debugging: Removing the needles from the haystack.",
            "I love you like a programmer loves coffee—strong, constant, and slightly unhealthy.",
            "You must be made of copper and tellurium… because you’re Cu-Te.",
            "Our love is like a software update… unexpected but necessary.",
            "Are you a keyboard? Because you’re just my type.",
            "Ang love parang load… mabilis maubos, mahal pa.",
            "Excuse me… may lahi ka bang keyboard? Kasi type kita.",
            "Why did the programmer quit his job? Because he didn't get arrays.",
            "I would tell you a UDP joke… but you might not get it.",
            "Why do programmers prefer dark mode? Because light attracts bugs.",
            "There’s no place like 127.0.0.1.",
            "Why did the computer go to therapy? It had too many bytes of trauma.",
            "My code doesn’t have bugs… it just develops random features.",
            "I just got a new keyboard… it’s pretty key-ute.",
            "Why did the smartphone need glasses? It lost its contacts.",
            "I tried to make a joke about coding… but it didn’t compile.",
            "Programmer: A machine that turns coffee into code.",
            "I wish I were your Wi-Fi… so I could connect with you automatically.",
            "Are you Google? Because you have everything I’m searching for.",
            "Kung pag-ibig ka, sana may tutorial ka… hirap mo i-debug.",
            "Hindi ako programmer… pero kaya kitang i-handle.",
            "Sana ikaw na lang ang password ko… para hindi kita makalimutan.",
            "Ang feelings ko parang data… walang backup, delikado.",
            "Parang exam ka… kasi pinagpapawisan ako kapag nakikita kita.",
            "Hindi ka signal… pero bakit nawawala ka kapag kailangan kita?",
            "Kung love ka, sana open source… para lahat maintindihan ka.",
            "Ikaw ba ay notification? Kasi ikaw lang ang gusto kong makita.",
            "Why did the app break up with the user? Too many requests.",
            "I tried to fix bugs… but they kept multiplying.",
            "Life without coding is like a broken pencil… pointless.",
            "Why did the coder stay single? He couldn’t commit.",
            "My brain is like RAM… full and slow.",
            "I need a break… preferably coffee-shaped.",
            "Why did the laptop go to school? To improve its processing skills.",
            "Loading… please wait… still loading… same with my life decisions.",
            "Kung feelings ko code… matagal na 'to nag-error.",
            "Ang puso ko parang WiFi… mahina kapag malayo ka.",
            "Di ako multitasking… sabay-sabay lang akong nalilito.",
            "Parang traffic ang love life ko… walang galaw.",
            "Kung ikaw ay exam… babagsak ako sayo araw-araw.",
            "Hindi ako antivirus… pero kaya kitang protektahan.",
            "Ang buhay parang loading screen… matagal bago sumaya.",
            "Ikaw ba ay update? Kasi bigla kang dumating sa buhay ko.",
            "Kung may shortcut lang sa love… matagal na kitang pinindot.",
            "Di ako perfect… pero at least hindi ako '404 not found'."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        jokeText = findViewById(R.id.jokeText);
        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);
        btnShare = findViewById(R.id.btnShare);

        // Random start
        Random random = new Random();
        currentIndex = random.nextInt(jokes.length);
        jokeText.setText(jokes[currentIndex]);

        // NEXT BUTTON
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex++;
                if (currentIndex >= jokes.length) {
                    currentIndex = 0;
                }
                jokeText.setText(jokes[currentIndex]);
            }
        });

        // BACK BUTTON
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex--;
                if (currentIndex < 0) {
                    currentIndex = jokes.length - 1;
                }
                jokeText.setText(jokes[currentIndex]);
            }
        });

        // SHARE BUTTON
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String jokeToShare = jokes[currentIndex] + "\n\n😂 Shared from Joke App!";

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, jokeToShare);

                startActivity(Intent.createChooser(shareIntent, "Share via"));
            }
        });
    }
}