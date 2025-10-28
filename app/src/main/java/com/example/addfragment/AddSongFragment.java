package com.example.addfragment;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;
public class AddSongFragment extends Fragment {
    private EditText etSongName, etAuthor, etPublisher, etPublishDate;
    private Button btnAddSong;
    private FirebaseFirestore db;

    public AddSongFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_add_song, container, false);

        etSongName = view.findViewById(R.id.etSongName);
        etAuthor = view.findViewById(R.id.etAuthor);
        etPublisher = view.findViewById(R.id.etPublisher);
        etPublishDate = view.findViewById(R.id.etPublishDate);
        btnAddSong = view.findViewById(R.id.btnAddSong);

        db = FirebaseFirestore.getInstance();

        btnAddSong.setOnClickListener(v -> addSongToFirestore());

        return view;
    }

    private void addSongToFirestore() {
        String title = etSongName.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String publisher = etPublisher.getText().toString().trim();
        String publishDate = etPublishDate.getText().toString().trim();

        if (title.isEmpty() || author.isEmpty() || publisher.isEmpty() || publishDate.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Song song = new Song(title, author, publisher, publishDate);

        db.collection("songs")
                .add(song)
                .addOnSuccessListener(documentReference ->
                        Toast.makeText(getActivity(), "Song added!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(getActivity(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

}
