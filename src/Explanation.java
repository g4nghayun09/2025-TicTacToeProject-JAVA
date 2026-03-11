import javax.swing.*;
import java.awt.*;

public class Explanation extends JFrame{
    public Explanation() {
        setTitle("Explanation");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        //----------------------------------------------------------------------- title 부분
        JPanel titlePanel = new JPanel();
        JLabel title = new JLabel("Explanation");
        title.setFont(new Font("Pretendard", Font.BOLD, 80));
        title.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        titlePanel.add(title);
        add(titlePanel, BorderLayout.NORTH);
        //----------------------------------------------------------------------- explanation 부분
        JPanel explanationPanel = new JPanel();
        explanationPanel.setLayout(new GridLayout(5, 1)); // 옆으로 정렬되지 않고 아래로 정렬되게 하기 위해서 2행 1열을 줌.
        // 아래들은 글을 작성하기위해서 쓴 label
        JLabel expltn1 = new JLabel("틱택토는 3×3 칸으로 이루어진 판에서 두 명의 플레이어가 번갈", SwingConstants.CENTER);
        JLabel expltn2 = new JLabel("아 가며 자신의 표시(X 또는 O)를 하나씩 놓는 게임이다.", SwingConstants.CENTER);
        JLabel expltn3 = new JLabel("가로, 세로, 혹은 대각선 중 한 줄에 자신의 표시를 세 개 ", SwingConstants.CENTER);
        JLabel expltn4 = new JLabel("연속으로 놓으면 승리한다. 만약 모든 칸이 가득 찼는데도 어느", SwingConstants.CENTER);
        JLabel expltn5 = new JLabel("누구도 세 줄을 완성하지 못하면, 게임은 무승부로 끝난다.", SwingConstants.CENTER);
        // 위으 라벨들의 스타일
        expltn1.setFont(new Font("Pretendard", Font.PLAIN, 16));
        expltn2.setFont(new Font("Pretendard", Font.PLAIN, 16));
        expltn3.setFont(new Font("Pretendard", Font.PLAIN, 16));
        expltn4.setFont(new Font("Pretendard", Font.PLAIN, 16));
        expltn5.setFont(new Font("Pretendard", Font.PLAIN, 16));
        //panel에 추가해줌
        explanationPanel.add(expltn1);
        explanationPanel.add(expltn2);
        explanationPanel.add(expltn3);
        explanationPanel.add(expltn4);
        explanationPanel.add(expltn5);
        // panel을 중앙에 배치
        add(explanationPanel, BorderLayout.CENTER);
        //----------------------------------------------------------------------- playButton 부분
        JPanel buttonPanel = new JPanel();  // 플레이하기 panel
        JButton isPlay = new JButton("플레이하기");  // 플레이하기 button
        isPlay.setFont(new Font("맑은 고딕", Font.PLAIN, 20));  //버튼의 스타일
        isPlay.setBackground(new Color(206, 212, 218)); // 버튼의 색상
        isPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));   // 버튼을 hover할때 마우스 모양이 손모양으로 변경
        isPlay.setFocusPainted(false);  // 나머지 애매한 색상 제거
        buttonPanel.add(isPlay);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 0,50,0)); // 빈공간 추가
        add(buttonPanel, BorderLayout.SOUTH);   // 남쪽에 배치
        // 클릭했을때 TicTacToeMain으로 이동함
        isPlay.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                dispose(); // 현재 창 닫기
                new TicTacToeMain();  // 다음 창 열기
            }
        });
        //-----------------------------------------------------------------------

        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Explanation :: new);
    }
}
