import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

@SuppressWarnings("serial")
public class FlappyBird extends JPanel implements ActionListener, KeyListener{
	
	int boardWidth = 900;
	int boardHeight = 504;
	
	//Set images
	Image backgroundIMG;
	Image birdIMG;
	Image toppipeIMG;
	Image bottompipeIMG;
	
	//BIRB
	int birdX = boardWidth/10;
	int birdY = boardHeight/2;
	int birdWidth = 34;
	int birdHeight = 24;
	
	class Bird{
		int x = birdX;
		int y = birdY;
		int width = birdWidth;
		int height = birdHeight;
		Image img;
		
		Bird(Image img){
			this.img = img;
		}
	}
	
	//Pipes
	int pipeX = boardWidth;
	int pipeY = 0;
	int pipeWidth = 64;
	int pipeHeight = 512;
	
	class Pipe {
        int x = pipeX;
        int y = pipeY;
        int width = pipeWidth;
        int height = pipeHeight;
        Image img;
        boolean passed = false;

        Pipe(Image img) {
            this.img = img;
		}
	}
	
	
	//Game logic
	Bird bird;
	int velocityX = -4; //Pipe Movement
	int velocityY = 0;
	int gravityY = 1;
	
	ArrayList<Pipe> pipes;
	Random random = new Random();
	
	Timer gameLoop;
	Timer placepipestimer;
	boolean gameover = false;
	double score = 0;
	
	//Construction
	FlappyBird(){
		setPreferredSize(new Dimension(boardWidth, boardHeight));
		//setBackground(Color.BLUE);
		
		//movement
		setFocusable(true);
		addKeyListener(this);
		
		//Load images
		backgroundIMG = new ImageIcon(getClass().getResource("./BG.png")).getImage();
		birdIMG = new ImageIcon(getClass().getResource("./flappybird.png")).getImage();
		toppipeIMG = new ImageIcon(getClass().getResource("./toppipe.png")).getImage();
		bottompipeIMG = new ImageIcon(getClass().getResource("./bottompipe.png")).getImage();
		
		//bird
		bird = new Bird(birdIMG);
		pipes = new ArrayList<Pipe>();
		
		//place pipes timer
		placepipestimer = new Timer(1800, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				placepipes();
			}
		});
		placepipestimer.start();		
		//game timer
		gameLoop = new Timer(1000/60, this); //60fps
		gameLoop.start();
		}
	public void placepipes() {
		int randompipeY = (int)(pipeY - 50 - pipeHeight/5 - Math.random()*(pipeHeight/2));
		int opening = boardHeight/4;
		Pipe toppipe = new Pipe(toppipeIMG);
		toppipe.y = randompipeY;
		pipes.add(toppipe);
		
		Pipe bottompipe = new Pipe(bottompipeIMG);
		bottompipe.y = toppipe.y + pipeHeight + opening;
		pipes.add(bottompipe);      
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
		}
	public void draw(Graphics g) {
		//BG
		g.drawImage(backgroundIMG,0 ,0, boardWidth, boardHeight, null);
		//BIRB
		g.drawImage(bird.img, bird.x , bird.y, bird.width, bird.height, null);//g.drawImage(birdIMG,birdX ,birdY, birdWidth, birdHeight, null); (BECAUSE OF CLASS BIRD)
		//PIPES
		for (int i = 0; i<pipes.size(); i++) {
			Pipe pipe = pipes.get(i);
			g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
			}
		//score
		g.setColor(Color.white);
		g.setFont(new Font("Arial", Font.PLAIN, 36));
		if (gameover) {
			g.drawString("GAMEOVER", 320, 220);
			g.drawString("Score = " + String.valueOf((int)score), 330, 260);
		}
		else {
			g.drawString(String.valueOf((int)score), 10, 35);
		}
		}
	//Movement
	public void move() {
		//bird
		velocityY += gravityY;
		bird.y += velocityY;
		bird.y = Math.max(bird.y, 0);
		
		//pipes
		for (int i = 0; i<pipes.size(); i++) {
			Pipe pipe = pipes.get(i);
			pipe.x += velocityX;
			
			if (!pipe.passed && bird.x > pipe.x + pipe.width) {
				pipe.passed = true;
				score += 0.5;// because 2 pipes
			}			
			if (collision(bird,pipe)) {
				gameover = true;
			}			  
		}
		if (bird.y>boardHeight) {
			gameover = true;
		}
	}
	
	public boolean collision(Bird a, Pipe b) {
		return a.x < b.x + b.width &&
			   a.x + a.width > b.x &&
			   a.y < b.y + b.height &&
			   a.y + a.height > b.y;
	}
	@Override
	public void actionPerformed(ActionEvent e) {		
		move();
		repaint();
		if (gameover == true) {
			placepipestimer.stop();
			gameLoop.stop();
		}
		}
	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_SPACE){
			velocityY = -10;
			if (gameover) {
				bird.y = birdY;
				velocityY = 0;
				pipes.clear();
				score = 0;
				gameover = false;
				gameLoop.start();
				placepipestimer.start();
			}
		}
	}
	
	@Override
	public void keyTyped(KeyEvent e) {}
	
	@Override
	public void keyReleased(KeyEvent e) {}
	
	
	
	
	
	
	
	
}