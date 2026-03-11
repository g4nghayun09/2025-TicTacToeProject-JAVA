import javax.swing.*;
import java.awt.*;

public class YourScores extends JFrame {
    public YourScores(){
        setTitle("yourScore");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // title 부분
        JPanel titlePanel = new JPanel();

        JLabel title = new JLabel("your Score");
        title.setFont(new Font("Pretendard", Font.BOLD, 80));
        titlePanel.add(title);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        add(titlePanel, BorderLayout.NORTH);
        // 스코어 부분
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new GridLayout(4, 1));
        JLabel yourName = new JLabel(UserSession.userID+"님의", SwingConstants.CENTER);
        JLabel yourWin = new JLabel("승리 : "+UserSession.userWin, SwingConstants.CENTER);
        JLabel yourLose = new JLabel("패배 : "+UserSession.userLose, SwingConstants.CENTER);
        JLabel yourScore = new JLabel("점수 : "+UserSession.userScore, SwingConstants.CENTER);

        yourName.setFont(new Font("Pretendard", Font.BOLD, 24));
        yourWin.setFont(new Font("Pretendard", Font.BOLD, 24));
        yourLose.setFont(new Font("Pretendard", Font.BOLD, 24));
        yourScore.setFont(new Font("Pretendard", Font.BOLD, 24));

        scorePanel.add(yourName);
        scorePanel.add(yourWin);
        scorePanel.add(yourLose);
        scorePanel.add(yourScore);

        add(scorePanel, BorderLayout.CENTER);



        // button부분
        JPanel buttonPanel = new JPanel();
        JButton isPlay = new JButton("게임하기");
        isPlay.setFont(new Font("Pretendard", Font.BOLD, 64));
        isPlay.setBackground(new Color(206, 212, 218 ));
        isPlay.setFocusPainted(false);
        isPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.add(isPlay);
        isPlay.addActionListener(e -> {
            dispose();
            new TicTacToeMain();
        });
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(YourScores :: new);

    }
}
