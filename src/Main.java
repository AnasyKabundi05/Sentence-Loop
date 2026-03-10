import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String output = "";
        String sentence = "";
        String[] articles = {"the", "a", "one", "some", "any"};
        String[] nouns = {"cat", "man", "woman", "village", "horse"};
        String[] verbs = {"drove", "hopped", "ran", "walked", "skipped"};
        String[] prepositions = {"through", "to", "over", "under", "behind"};

        //article, noun, verb, preposition, article and noun

        for(int i = 0; i < 20; i++){

            sentence = (
                    (articles[(int) (Math.random() * 5)])+" "+
                    (nouns[(int) (Math.random() * 5)])+" "+
                    (verbs[(int) (Math.random() * 5)])+" "+
                    (prepositions[(int) (Math.random() * 5)])+" "+
                    (articles[(int) (Math.random() * 5)])+" "+
                    (nouns[(int) (Math.random() * 5)])+"\n"
            );


            sentence = sentence.substring(0,1).toUpperCase() + sentence.substring(1);
            output += sentence;
        }System.out.println(output);

        JTextArea display = new JTextArea();

        display.setText(output);

        JOptionPane.showMessageDialog(null,display);



    }
}