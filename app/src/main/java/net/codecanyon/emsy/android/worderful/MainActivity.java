package net.codecanyon.emsy.android.worderful;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.HashMap;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Spinner inputAnimalCategory;
    private AppCompatButton btnSpin, btnShare, btnClear, btnCopy;
    private CardView outputCard;
    private ImageView animalImage;
    private TextView animalName, animalFact;

    private static final String[] categories = {"Any", "Mammal", "Bird", "Reptile"};

    // Animal data: name, fact (logo used for all)
    private static final HashMap<String, Animal[]> animalMap = new HashMap<String, Animal[]>() {{
        put("Mammal", new Animal[]{
                new Animal("Elephant", "Elephants are the largest land animals on Earth."),
                new Animal("Tiger", "A tiger's stripes are unique to each individual."),
                new Animal("Dolphin", "Dolphins are highly intelligent marine mammals."),
                new Animal("Kangaroo", "Kangaroos use their strong tails for balance."),
                new Animal("Panda", "Pandas spend up to 14 hours a day eating bamboo.")
        });
        put("Bird", new Animal[]{
                new Animal("Penguin", "Penguins are birds that cannot fly but can swim."),
                new Animal("Eagle", "Eagles have incredible eyesight and hunting skills."),
                new Animal("Parrot", "Parrots are known for their ability to mimic sounds."),
                new Animal("Ostrich", "Ostriches are the largest birds and can run fast."),
                new Animal("Hummingbird", "Hummingbirds can flap their wings up to 80 times per second.")
        });
        put("Reptile", new Animal[]{
                new Animal("Crocodile", "Crocodiles have the strongest bite of any animal."),
                new Animal("Turtle", "Turtles can live for over 100 years."),
                new Animal("Snake", "Snakes smell with their tongues."),
                new Animal("Lizard", "Some lizards can detach their tails to escape predators."),
                new Animal("Chameleon", "Chameleons can change their skin color for camouflage.")
        });
        put("Any", new Animal[]{
                // All animals from all categories
                new Animal("Elephant", "Elephants are the largest land animals on Earth."),
                new Animal("Tiger", "A tiger's stripes are unique to each individual."),
                new Animal("Dolphin", "Dolphins are highly intelligent marine mammals."),
                new Animal("Kangaroo", "Kangaroos use their strong tails for balance."),
                new Animal("Panda", "Pandas spend up to 14 hours a day eating bamboo."),
                new Animal("Penguin", "Penguins are birds that cannot fly but can swim."),
                new Animal("Eagle", "Eagles have incredible eyesight and hunting skills."),
                new Animal("Parrot", "Parrots are known for their ability to mimic sounds."),
                new Animal("Ostrich", "Ostriches are the largest birds and can run fast."),
                new Animal("Hummingbird", "Hummingbirds can flap their wings up to 80 times per second."),
                new Animal("Crocodile", "Crocodiles have the strongest bite of any animal."),
                new Animal("Turtle", "Turtles can live for over 100 years."),
                new Animal("Snake", "Snakes smell with their tongues."),
                new Animal("Lizard", "Some lizards can detach their tails to escape predators."),
                new Animal("Chameleon", "Chameleons can change their skin color for camouflage.")
        });
    }};

    private Animal selectedAnimal = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputAnimalCategory = findViewById(R.id.inputAnimalCategory);
        btnSpin = findViewById(R.id.btnSpin);
        btnShare = findViewById(R.id.btnShare);
        btnClear = findViewById(R.id.btnClear);
        btnCopy = findViewById(R.id.btnCopy);

        outputCard = findViewById(R.id.outputCard);
        animalImage = findViewById(R.id.animalImage);
        animalName = findViewById(R.id.animalName);
        animalFact = findViewById(R.id.animalFact);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        inputAnimalCategory.setAdapter(adapter);

        btnSpin.setOnClickListener(v -> spinAnimal());
        btnShare.setOnClickListener(v -> shareAnimal());
        btnClear.setOnClickListener(v -> clearAnimal());
        btnCopy.setOnClickListener(v -> copyAnimalFact());
    }

    private void spinAnimal() {
        String category = inputAnimalCategory.getSelectedItem().toString();
        Animal[] pool = animalMap.get(category);
        if (pool == null || pool.length == 0) {
            category = "Any";
            pool = animalMap.get(category);
        }
        int idx = new Random().nextInt(pool.length);
        selectedAnimal = pool[idx];

        // Show output
        animalImage.setImageResource(R.drawable.logo); // Always show the logo
        animalImage.setVisibility(View.VISIBLE);
        animalName.setText(selectedAnimal.name);
        animalName.setVisibility(View.VISIBLE);
        animalFact.setText(selectedAnimal.fact);
        animalFact.setVisibility(View.VISIBLE);

        outputCard.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
        btnCopy.setVisibility(View.VISIBLE);
    }

    private void shareAnimal() {
        if (selectedAnimal != null) {
            String text = "CritterSpin: " + selectedAnimal.name + "\n" + selectedAnimal.fact;
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, text);
            startActivity(Intent.createChooser(shareIntent, "Share Animal"));
        }
    }

    private void copyAnimalFact() {
        if (selectedAnimal != null) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Animal Fact", selectedAnimal.name + ": " + selectedAnimal.fact);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAnimal() {
        selectedAnimal = null;
        animalImage.setVisibility(View.GONE);
        animalName.setVisibility(View.GONE);
        animalFact.setVisibility(View.GONE);
        outputCard.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        btnCopy.setVisibility(View.GONE);
        inputAnimalCategory.setSelection(0);
    }

    // Animal model class
    private static class Animal {
        String name;
        String fact;

        Animal(String name, String fact) {
            this.name = name;
            this.fact = fact;
        }
    }
}