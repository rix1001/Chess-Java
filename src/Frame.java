import board.Board;
import board.BoardControl;
import board.BoardView;
import chesstimer.ChessTimer;
import chesstimer.ChessTimerControl;
import chesstimer.ChessTimerView;
import chesscomponents.chesspiece.ChessPieceColor;
import guicomponents.BackgroundPanel;
import guicomponents.ImageButton;
import stats.Stats;
import utils.Sound;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Frame extends JFrame {
    private final CardLayout cardLayout;
    private final BoardView boardView;
    private final JLabel blackMaterialLabel;
    private final JLabel whiteMaterialLabel;
    private JButton backFromChessPanel,backFromStatsPanel,startButton,classicButton,bulletButton,statsButton;
    private final ChessTimerView blackTimerView;
    private final ChessTimerView whiteTimerView;
    private JPanel chessPanel;
    private JPanel buttonPanel;
    private JPanel leftBorder,rightBorder,topBorder,bottomBorder;
    private JPanel centerWrapper;
    private JLabel classicWhiteWins,classicBlackWins,classicTies,classicWhiteCheckmates,classicBlackCheckmates;
    private JLabel bulletWhiteWins,bulletBlackWins,bulletTies,bulletWhiteCheckmates,bulletBlackCheckmates;
    private JPanel letterPanel;

    public Frame() {
        this.setSize(550,550);
        this.setLocationRelativeTo(null);
        this.setTitle("Chess");

        Sound music = new Sound("sound/music.wav");
        music.play();

        Sound clickSound = new Sound("sound/sword-sound.wav");
        Sound startSound = new Sound("sound/sword-sound-2.wav");

        BufferedImage img;

        try {
            img = ImageIO.read(new File("img/background.jpg"));
            this.setContentPane(new BackgroundPanel(img));
        }
        catch(IOException e) {
            System.out.println(e);
        }


        cardLayout = new CardLayout();
        this.setLayout(cardLayout);

        whiteMaterialLabel = new JLabel("White material: 0",SwingConstants.CENTER);
        whiteMaterialLabel.setForeground(Color.WHITE);
        whiteMaterialLabel.setFont(new Font("Algerian",Font.PLAIN,16));

        ChessTimer blackTimer = new ChessTimer(0,0);
        blackTimerView = new ChessTimerView(blackTimer);

        startButton = new JButton("Start");

        ChessTimer whiteTimer = new ChessTimer(0,0);
        whiteTimerView = new ChessTimerView(whiteTimer);

        ChessTimerControl blackTimerControl = new ChessTimerControl(blackTimer,blackTimerView);
        ChessTimerControl whiteTimerControl = new ChessTimerControl(whiteTimer,whiteTimerView);

        chessPanel = new JPanel();
        chessPanel.setLayout(new BorderLayout());


        blackMaterialLabel = new JLabel("Black material: 0",SwingConstants.CENTER);
        blackMaterialLabel.setFont(new Font("Algerian",Font.PLAIN,16));

        blackMaterialLabel.setForeground(Color.WHITE);


        blackTimer.setColor(ChessPieceColor.BLACK);
        whiteTimer.setColor(ChessPieceColor.WHITE);

        statsButton = new JButton("Stats");

        Stats classicStats = new Stats("stats/classic.txt");
        Stats bulletStats = new Stats("stats/bullet.txt");

        classicButton = new JButton("Classic");
        bulletButton = new JButton("Bullet");
        backFromChessPanel = new JButton("Back");

        try {
            img = ImageIO.read(new File("img/brickwall.jpg"));


            classicButton = new ImageButton("Classic",img);
            classicButton.setPreferredSize(new Dimension(0,40));
            classicButton.setFont(new Font("Algerian",Font.PLAIN,20));
            classicButton.setForeground(Color.WHITE);
            classicButton.setBorder(BorderFactory.createRaisedBevelBorder());

            bulletButton = new ImageButton("Bullet",img);
            bulletButton.setPreferredSize(new Dimension(0,40));
            bulletButton.setFont(new Font("Algerian",Font.PLAIN,20));
            bulletButton.setForeground(Color.WHITE);
            bulletButton.setBorder(BorderFactory.createRaisedBevelBorder());

            statsButton = new ImageButton("Stats",img);
            statsButton.setPreferredSize(new Dimension(0,40));
            statsButton.setFont(new Font("Algerian",Font.PLAIN,20));
            statsButton.setForeground(Color.WHITE);
            statsButton.setBorder(BorderFactory.createRaisedBevelBorder());


            startButton = new ImageButton("Start",img);
            startButton.setFont(new Font("Algerian",Font.BOLD,20));
            startButton.setForeground(Color.WHITE);
            startButton.setBorder(BorderFactory.createRaisedBevelBorder());

            backFromChessPanel = new ImageButton("Back",img);
            backFromChessPanel.setPreferredSize(new Dimension(0,40));
            backFromChessPanel.setForeground(Color.WHITE);
            backFromChessPanel.setBorder(BorderFactory.createRaisedBevelBorder());

        } catch (Exception ex) {
            System.out.println(ex);
        }


        backFromChessPanel.addActionListener(e -> {
            clickSound.play();

            cardLayout.show(this.getContentPane(),"mainPanel");

            blackTimer.setStopped(true);
            whiteTimer.setStopped(true);

            if(!music.isCurrentlyPlaying()) {
                music.play();
            }

            updateStats(classicStats,bulletStats);
        });


        Board board = new Board();
        boardView = new BoardView(board);

        BoardControl boardControl =
                new BoardControl(board,boardView,blackTimer,whiteTimer,blackMaterialLabel,whiteMaterialLabel,bulletStats);


        classicButton.addActionListener((event) -> {
            clickSound.play();

            whiteMaterialLabel.setText("White material: 0");
            blackMaterialLabel.setText("Black material: 0");

            board.init();   // resetting the board everytime we start a game

            boardView.init(board);
            boardControl.init(board,boardView,blackTimer,whiteTimer,blackMaterialLabel,whiteMaterialLabel,classicStats);

            blackTimer.setBoardControl(boardControl);
            whiteTimer.setBoardControl(boardControl);

            cardLayout.show(this.getContentPane(),"chessPanel");
            blackTimer.setCurrentMinute(10);
            blackTimer.setCurrentSecond(0);
            blackTimer.setPaused(true);
            blackTimer.setStopped(false);

            whiteTimer.setCurrentMinute(10);
            whiteTimer.setCurrentSecond(0);
            whiteTimer.setPaused(true);
            whiteTimer.setStopped(false);

            Thread thread = new Thread(blackTimerControl);
            Thread thread2 = new Thread(whiteTimerControl);
            thread.start();
            thread2.start();
        });

        bulletButton.addActionListener(event -> {
            clickSound.play();

            whiteMaterialLabel.setText("White material: 0");
            blackMaterialLabel.setText("Black material: 0");

            board.init();   // resetting the board everytime we start a game
            boardView.init(board);
            boardControl.init(board,boardView,blackTimer,whiteTimer,blackMaterialLabel,whiteMaterialLabel,bulletStats);

            blackTimer.setBoardControl(boardControl);
            whiteTimer.setBoardControl(boardControl);

            cardLayout.show(this.getContentPane(),"chessPanel");

            blackTimer.setCurrentMinute(1);
            blackTimer.setCurrentSecond(0);
            blackTimer.setPaused(true);
            blackTimer.setStopped(false);

            whiteTimer.setCurrentMinute(1);
            whiteTimer.setCurrentSecond(0);
            whiteTimer.setPaused(true);
            whiteTimer.setStopped(false);

            Thread thread = new Thread(blackTimerControl);
            Thread thread2 = new Thread(whiteTimerControl);
            thread.start();
            thread2.start();
        });

        statsButton.addActionListener(event -> {
            clickSound.play();
            cardLayout.show(this.getContentPane(),"statsPanel");
        });

        startButton.addActionListener(event -> {
            music.stop();

            startSound.play();
            boardControl.start();

            whiteTimer.setPaused(false);
        });


        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {   // when the window gets resized
                super.componentResized(e);

                int width = e.getComponent().getWidth();
                int height = e.getComponent().getHeight();

                leftBorder.setPreferredSize(new Dimension(width / 15,0));
                bottomBorder.setPreferredSize(new Dimension(0,height/12));
                topBorder.setPreferredSize(new Dimension(0,height/12));

                letterPanel.setPreferredSize(new Dimension(Math.max(boardView.getWidth(),425),letterPanel.getHeight()));

                chessPanel.revalidate();
            }
        });

        backFromStatsPanel = new JButton();

        setupButtonPanel();
        setupMainPanel();
        setupChessPanel();
        setupStatsPanel(clickSound,classicStats,bulletStats);

        this.setVisible(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }


    public void setupChessPanel() {
        chessPanel = new JPanel();
        chessPanel.setLayout(new BorderLayout());

        leftBorder = new JPanel();
        bottomBorder = new JPanel();
        rightBorder = new JPanel();
        topBorder = new JPanel();
        centerWrapper = new JPanel();

        setupChessPanelBorders();

        centerWrapper.setLayout(new GridBagLayout());

        leftBorder.setPreferredSize(new Dimension(36,0));
        bottomBorder.setPreferredSize(new Dimension(0,45));
        rightBorder.setPreferredSize(new Dimension(100,0));
        topBorder.setPreferredSize(new Dimension(0,25));

        chessPanel.add(leftBorder,BorderLayout.WEST);
        chessPanel.add(bottomBorder,BorderLayout.SOUTH);
        chessPanel.add(rightBorder,BorderLayout.EAST);
        chessPanel.add(topBorder,BorderLayout.NORTH);


        // BorderLayout doesn't respect the preferredSize of the component that's in the center
        // so we wrap it in a panel that has a layout that respects it
        centerWrapper.add(boardView);

        chessPanel.add(centerWrapper, BorderLayout.CENTER);

        this.add(chessPanel,"chessPanel");
    }

    public void setupChessPanelBorders() {


        try {
            BufferedImage img = ImageIO.read(new File("img/wooden-background.jpg"));
            leftBorder = new BackgroundPanel(img);
            bottomBorder = new BackgroundPanel(img);
            rightBorder = new BackgroundPanel(img);
            topBorder = new BackgroundPanel(img);
            centerWrapper = new BackgroundPanel(img);
        }
        catch(IOException e) {
            System.out.println(e);
        }


        leftBorder.setLayout(new GridLayout(8,1));


        bottomBorder.setLayout(new GridLayout(2,1));
        int c = 'A'-1;

        JLabel label;

        letterPanel = new JPanel(new GridLayout(1,8));
        letterPanel.setOpaque(false);

        for(int i=1;i<=8;i++) {
            label = new JLabel(Integer.toString(9-i),SwingConstants.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Algerian",Font.PLAIN,18));

            leftBorder.add(label);

            label = new JLabel(Character.toString((char)(c+i)),SwingConstants.CENTER);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Algerian",Font.PLAIN,16));

            letterPanel.add(label);
        }

        letterPanel.setPreferredSize(new Dimension(425,15));


        JPanel letterPanelWrapper = new JPanel(new GridBagLayout());
        letterPanelWrapper.setOpaque(false);

        letterPanelWrapper.add(letterPanel);

        bottomBorder.add(whiteMaterialLabel);
        bottomBorder.add(letterPanelWrapper);


        topBorder.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        gbc.anchor = GridBagConstraints.LINE_START;

        topBorder.add(backFromChessPanel,gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.CENTER;

        topBorder.add(blackMaterialLabel,gbc);


        gbc.gridx = 2;
        gbc.weightx = 0.2;

        topBorder.add(Box.createHorizontalGlue(),gbc);



        rightBorder.setLayout(new GridLayout(3,1));
        rightBorder.add(blackTimerView);

        rightBorder.add(startButton);
        rightBorder.add(whiteTimerView);

    }

    public void setupMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());

        JLabel titleLabel = new JLabel("Chess");

        Font font = new Font("Algerian",Font.BOLD,70);

        titleLabel.setFont(font);
        titleLabel.setForeground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0,0,30,0);

        mainPanel.add(titleLabel,gbc);

        mainPanel.setOpaque(false);


        gbc.gridx = 0;
        gbc.gridy = 1;

        mainPanel.add(buttonPanel,gbc);

        this.add(mainPanel,"mainPanel");
    }

    public void setupButtonPanel() {
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3,1,0,15));
        buttonPanel.add(classicButton);
        buttonPanel.add(bulletButton);
        buttonPanel.add(statsButton);

        buttonPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
    }

    public void setupStatsPanel(Sound clickSound,Stats classicStats,Stats bulletStats) {
        BackgroundPanel statsPanel = new BackgroundPanel();

        try {
            BufferedImage img = ImageIO.read(new File("img/background.jpg"));
            statsPanel.setImage(img);
        }
        catch(IOException e) {
            System.out.println(e);     // we don't return, because we still want the panel, it just
        }                              // won't have a background image


        statsPanel.setLayout(new BorderLayout());


        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);


        GridBagConstraints gbc = new GridBagConstraints();

        // CLASSIC
        JLabel classicLabel = new JLabel("Classic");
        classicLabel.setFont(new Font("Algerian", Font.BOLD,40));
        classicLabel.setForeground(Color.WHITE);

        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;


        gbc.insets = new Insets(0,0,5,0);
        centerPanel.add(classicLabel,gbc);

        gbc.insets = new Insets(0,0,0,0);

        classicWhiteWins
                = new JLabel("White wins: " + classicStats.getWhiteWins());
        classicWhiteWins.setFont(new Font("Aerial",Font.BOLD,18));
        classicWhiteWins.setForeground(Color.WHITE);

        gbc.gridy = 2;
        centerPanel.add(classicWhiteWins,gbc);

        classicBlackWins
                = new JLabel("Black wins: " + classicStats.getBlackWins());
        classicBlackWins.setFont(new Font("Aerial",Font.BOLD,18));
        classicBlackWins.setForeground(Color.WHITE);

        gbc.gridy = 3;
        centerPanel.add(classicBlackWins,gbc);

        classicTies
                = new JLabel("Ties: " + classicStats.getTies());
        classicTies.setForeground(Color.WHITE);
        classicTies.setFont(new Font("Aerial",Font.BOLD,18));

        gbc.gridy = 4;
        centerPanel.add(classicTies,gbc);

        classicWhiteCheckmates
                = new JLabel("White checkmates: " + classicStats.getWhiteCheckmates());
        classicWhiteCheckmates.setForeground(Color.WHITE);
        classicWhiteCheckmates.setFont(new Font("Aerial",Font.BOLD,18));


        gbc.gridy = 5;
        centerPanel.add(classicWhiteCheckmates,gbc);

        classicBlackCheckmates
                = new JLabel("Black checkmates: " + classicStats.getBlackCheckmates());
        classicBlackCheckmates.setForeground(Color.WHITE);
        classicBlackCheckmates.setFont(new Font("Aerial",Font.BOLD,18));


        gbc.gridy = 6;
        centerPanel.add(classicBlackCheckmates,gbc);


        // BULLET
        JLabel bulletLabel = new JLabel("Bullet");
        bulletLabel.setFont(new Font("Algerian", Font.BOLD,40));
        bulletLabel.setForeground(Color.WHITE);

        gbc.gridy = 7;
        gbc.insets = new Insets(30,0,5,0);
        centerPanel.add(bulletLabel,gbc);
        gbc.insets = new Insets(0,0,0,0);

        bulletWhiteWins
                = new JLabel("White wins: " + bulletStats.getWhiteWins());
        bulletWhiteWins.setForeground(Color.WHITE);
        bulletWhiteWins.setFont(new Font("Aerial", Font.BOLD,18));


        gbc.gridy = 8;
        centerPanel.add(bulletWhiteWins,gbc);

        bulletBlackWins
                = new JLabel("Black wins: " + bulletStats.getBlackWins());
        bulletBlackWins.setForeground(Color.WHITE);
        bulletBlackWins.setFont(new Font("Aerial", Font.BOLD,18));

        gbc.gridy = 9;
        centerPanel.add(bulletBlackWins,gbc);

        bulletTies
                = new JLabel("Ties: " + bulletStats.getTies());
        bulletTies.setForeground(Color.WHITE);
        bulletTies.setFont(new Font("Aerial", Font.BOLD,18));

        gbc.gridy = 10;
        centerPanel.add(bulletTies,gbc);

        bulletWhiteCheckmates
                = new JLabel("White checkmates: " + bulletStats.getWhiteCheckmates());
        bulletWhiteCheckmates.setForeground(Color.WHITE);
        bulletWhiteCheckmates.setFont(new Font("Aerial", Font.BOLD,18));

        gbc.gridy = 11;
        centerPanel.add(bulletWhiteCheckmates,gbc);

        bulletBlackCheckmates
                = new JLabel("Black checkmates: " + bulletStats.getBlackCheckmates());
        bulletBlackCheckmates.setForeground(Color.WHITE);
        bulletBlackCheckmates.setFont(new Font("Aerial", Font.BOLD,18));

        gbc.gridy = 12;
        centerPanel.add(bulletBlackCheckmates,gbc);

        try {
            BufferedImage img = ImageIO.read(new File("img/brickwall.jpg"));
            backFromStatsPanel = new ImageButton("Back", img);
            backFromStatsPanel.setForeground(Color.WHITE);
            backFromStatsPanel.setBorder(BorderFactory.createRaisedBevelBorder());
        }
        catch(Exception e) {
            System.out.println(e);
        }

        backFromStatsPanel.setFont(new Font("Algerian",Font.BOLD,16));

        backFromStatsPanel.setPreferredSize(new Dimension(90,40));

        backFromStatsPanel.addActionListener(e -> {
            clickSound.play();
            cardLayout.show(this.getContentPane(),"mainPanel");
        });



        JPanel panelForBackButton = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelForBackButton.setOpaque(false);
        panelForBackButton.add(backFromStatsPanel);

        statsPanel.add(panelForBackButton,BorderLayout.NORTH);
        statsPanel.add(centerPanel,BorderLayout.CENTER);

        this.add(statsPanel,"statsPanel");
    }

    public void updateStats(Stats classicStats,Stats bulletStats) {
        // CLASSIC
        classicWhiteWins.setText("White wins: " + classicStats.getWhiteWins());
        classicBlackWins.setText("Black wins: " + classicStats.getBlackWins());
        classicTies.setText("Ties: " + classicStats.getTies());
        classicWhiteCheckmates.setText("White checkmates: " + classicStats.getWhiteCheckmates());
        classicBlackCheckmates.setText("Black checkmates: " + classicStats.getBlackCheckmates());

        // BULLET
        bulletWhiteWins.setText("White wins: " + bulletStats.getWhiteWins());
        bulletBlackWins.setText("Black wins: " + bulletStats.getBlackWins());
        bulletTies.setText("Ties: " + bulletStats.getTies());
        bulletWhiteCheckmates.setText("White checkmates: " + bulletStats.getWhiteCheckmates());
        bulletBlackCheckmates.setText("Black checkmates: " + bulletStats.getBlackCheckmates());
    }
}
