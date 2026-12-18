import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Canvas;
import javax.swing.JLabel;
import javax.swing.JButton;

public class first_try_version1o2 {

	private JFrame frame;
	int ball_x = 386;
	int pad = 301;
	int speed = 20;
	int ball_y = 208;
	int speed_x = 3;
	int speed_y = 3;
	int score = 0;
	final static int START = 1;
	final static int RESTART = 2;
	
	int state = START;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					first_try_version1o2 window = new first_try_version1o2();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public first_try_version1o2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setForeground(new Color(0, 0, 0));
		frame.getContentPane().setBackground(new Color(0, 0, 0));
		frame.getContentPane().setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 240, 240));
		panel.setBounds(20, 21, 799, 455);
		frame.getContentPane().add(panel);
		panel.setLayout(null);

		JLabel lblNewLabel = new JLabel("o");
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 43));
		lblNewLabel.setBounds(386, 208, 24, 41);
		panel.add(lblNewLabel);

		Canvas canvas = new Canvas();
		canvas.setBounds(425, 12, 0, 0);
		panel.add(canvas);

		JLabel lblNewLabel_1 = new JLabel("_______________");
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 22));
		lblNewLabel_1.setBounds(301, 388, 196, 20);
		panel.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("SCORE : ");

		lblNewLabel_2.setFont(new Font("Arial", Font.PLAIN, 17));
		lblNewLabel_2.setBounds(10, 12, 97, 20);
		panel.add(lblNewLabel_2);

		JButton btnNewButton = new JButton("START GAME");
		btnNewButton.setFont(new Font("Arial", Font.PLAIN, 64));
		btnNewButton.setBounds(142, 179, 480, 85);
		panel.add(btnNewButton);

		JLabel lblNewLabel_2_1 = new JLabel("0");
		lblNewLabel_2_1.setFont(new Font("Arial", Font.PLAIN, 17));
		lblNewLabel_2_1.setBounds(141, 12, 56, 20);
		panel.add(lblNewLabel_2_1);

		JButton restart = new JButton("restart");
		restart.setBounds(321, 66, 89, 23);
		panel.add(restart);
		frame.setBackground(new Color(0, 0, 0));
		frame.setBounds(100, 100, 858, 566);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBorderPainted(false);
		menuBar.setForeground(new Color(0, 0, 0));
		menuBar.setBackground(new Color(255, 255, 255));
		frame.setJMenuBar(menuBar);

		JMenuItem mntmNewMenuItem = new JMenuItem("Info");
		mntmNewMenuItem.setFont(new Font("Arial", Font.PLAIN, 16));
		mntmNewMenuItem.setHorizontalAlignment(SwingConstants.CENTER);
		mntmNewMenuItem.setBackground(new Color(255, 255, 255));
		menuBar.add(mntmNewMenuItem);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Version Change Log");
		mntmNewMenuItem_1.setFont(new Font("Arial", Font.PLAIN, 16));
		menuBar.add(mntmNewMenuItem_1);

		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null,
						"---CHANGE LOG---"
						+ "\nVERSION 1.1"
						+ "\nBeta tester : Yalçın"
						+ "\nFeedback(s) : BALL should be changed to 0 or O for simplicity"
						+ "\nDate : 13/12/2026"
						+ "\nVERSION 1.2"
						+ "\nBeta tester : Ty"
						+ "\nFeedback(s) + Paddle changed to underscore for visual ease."
						+ "\n Date: 14/12/2026"
						+ "\nBeta Tester: Ty"
						+ "\nFeedback(s) : Restrat button should be added to ensure continuity."
						+ "\nDate : 18/12/2026");
			}
		});

		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, "This is Ty's first ever game!");

			}
		});

		lblNewLabel_2.hide();
		restart.hide();
		lblNewLabel.hide();
		lblNewLabel_1.hide();
		lblNewLabel_2_1.hide();

		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblNewLabel_1.show();
				lblNewLabel_2.show();
				btnNewButton.hide();
				lblNewLabel.show();
				lblNewLabel_2_1.show();
				lblNewLabel_1.setFocusable(true);
				lblNewLabel_1.requestFocusInWindow();
				// countdown?

				Timer timer = new Timer(15, new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						if(state == START) {
							
							ball_x += speed_x;
							ball_y += speed_y;

							lblNewLabel.setLocation(ball_x, ball_y);

							if (ball_x >= 775 || ball_x <= 0) {
								speed_x = -speed_x;
							}
							if (ball_y >= 414 || ball_y <= 0) {
								speed_y = -speed_y;
							}
							if (lblNewLabel.getBounds().intersects(lblNewLabel_1.getBounds()) && speed_y > 0) {
								speed_y = -speed_y;
								score += 5;
								if (score % 15 == 0) {
									speed_x += 1;
									speed_y += 1;
								}
								lblNewLabel_2_1.setText("" + score);
							}
							if (ball_y >= 414) {
								((Timer) e.getSource()).stop();

								JOptionPane.showMessageDialog(null, "GAME OVER!");
								state = RESTART;

								restart.show();

								restart.addActionListener(new ActionListener() {
									public void actionPerformed(ActionEvent e) {
										state = START;
										lblNewLabel_1.setLocation(301, 388);
										lblNewLabel.setLocation(386, 208);
										btnNewButton.show();
										restart.hide();
									}
								});
							}
						}
					
						}
						});

				timer.start();

			}
		});

		lblNewLabel_1.addKeyListener(new KeyListener() {
			public void keyPressed(KeyEvent e) {

				int key = e.getKeyCode();

				if (key == KeyEvent.VK_LEFT) {
					pad -= speed;
				}
				if (key == KeyEvent.VK_RIGHT) {
					pad += speed;
				}
				lblNewLabel_1.setLocation(pad, 388);
			}

			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub

			}
		});

	}
}
