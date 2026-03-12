public class Del3 {
}






//# Svar til review-spørgsmål (kort version)
//
//## 1. Klassediagram (forenklet)
//```
//Playable (interface) ← Song, Podcast, Audiobook ← MediaPlayer (bruger)
//   ▲
//   │
//MediaItem (abstract)
//   ▲
//   │
//Song   Podcast   Audiobook
//
//Shape (interface) ← Rectangle, Circle, Square ← PaintJob (bruger)
//```
//
//## 2. Fordel ved ArrayList<Shape>
//**Polymorfi** - kan blande alle figurer (rektangler, cirkler, kvadrater) i samme liste. Med ArrayList<Rectangle> kunne man kun have rektangler.
//
//## 3. Hvorfor abstrakt MediaItem?
//- Indeholder fælles felter (title, durationSeconds)
//- Skal ikke kunne oprettes som objekt (kun konkret som Song, Podcast)
//- Undgår kodeduplikation
//
//## 4. Interface vs abstrakt klasse
//
//**Interface:**
//- Kun metode-signaturer (hvad klassen skal kunne)
//- Ingen instansfelter
//- Kan implementere flere
//
//**Abstrakt klasse:**
//- Kan have både abstrakte og konkrete metoder
//- Kan have instansfelter
//- Kan kun arve én
//
//**Hvornår vælger man hvad?**
//- **Interface**: Når du vil definere en kontrakt (fx Playable, Shape)
//- **Abstrakt klasse**: Når du har fælles kode/felter (fx MediaItem)