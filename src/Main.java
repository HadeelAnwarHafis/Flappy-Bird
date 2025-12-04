import javax.swing.*;

public class Main {

	public static void main(String[] args) {

		//less goo
		int boardWidth = 900;
		int boardHeight = 504;
		
		JFrame frame = new JFrame("Flappy Bird");
		//frame.setVisible(true);
		frame.setSize(boardWidth, boardHeight);
		frame.setLocationRelativeTo(null);
		frame.setResizable(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		FlappyBird flappybird = new FlappyBird();
		frame.add(flappybird);
		frame.pack();
		flappybird.requestFocus();
		frame.setVisible(true);
		
		
	}

}
