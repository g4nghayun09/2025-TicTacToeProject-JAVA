import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;
import java.io.*;

public class TicTacToeMain extends JFrame{
    private static String userPath = "src/user.txt";
    private static String current = UserSession.userID;  // O부터 시작함
    private JButton[] buttons = new JButton[9]; // 판에 있는 버튼에 있는 값을 저장하기 위한 배열

    private Timer gameTimer;    // 30초 타이머를 위한 것
    public int secondsRemaining = 30; // 30초부터 시작
    private JLabel timeRemainingLabel; // 시간을 표시할 라벨
    private JLabel currentLabel; // 턴을 표시할 라벨

    public TicTacToeMain(){
        // 기본
        setTitle("TicTacToePlay");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        //----------------------------------------------------------------------- 최근에 추가한거
        timeRemainingLabel = new JLabel("남은 시간 : " + secondsRemaining); // 남은 시간 label
        timeRemainingLabel.setFont(new Font("맑은 고딕", Font.BOLD, 64));   //남은 시간 label 스타일

        JPanel infoPanel = new JPanel();    // info panel 위에 것들 추가할 판넬
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));    // 위치 조정
        infoPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));   // 빈공간

        infoPanel.add(timeRemainingLabel);     // info판넬에 남은 시간 label을 추가
        infoPanel.add(Box.createVerticalStrut(20));

        add(infoPanel, BorderLayout.NORTH);    // 추가하는데 중앙에 배열함
        //----------------------------------------------------------------------- 남은 시간 부분
        //----------------------------------------------------------------------- 틱택토 부분, O, X의 차례 부분
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));   // 3x3 판 만들기
        boardPanel.setPreferredSize(new Dimension(600, 600));  // 크기 조절
        boardPanel.setBackground(new Color(206, 212, 218));        // 색상 넣기
        currentLabel = new JLabel(current+"의 차례");       // 누구누구의 차례인지 넣는 label
        currentLabel.setFont(new Font("맑은 고딕", Font.BOLD, 34)); // 위의 label의 스타일
        add(currentLabel, BorderLayout.EAST);       // 동쪽에 넣음
        for(int i=0; i<9; i++){// 9칸 만듬
            JButton b = new JButton();
            int index = i;
            b.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 40));
            b.setFocusPainted(false);
            b.addActionListener(e -> {      // 만약 눌렀을때 중복확인 or 표시되게
                if(!b.getText().isEmpty()){
                    JOptionPane.showMessageDialog(this, "이미 선택된 칸입니다.");
                }
                else{
                    b.setText(String.valueOf(current));

                    if(checkWin()){
                        return;
                    }

                    current = (current.equals("상대방")) ? UserSession.userID : "상대방";
                    currentLabel.setText(current+"의 차례");
                    startGameTimer();// 턴이 지나고 타이머 초기화 즉 30초부터 다시 시작함
                }
            });
            buttons[i] = b;
            boardPanel.add(b);
        }
        add(boardPanel, BorderLayout.WEST);

        //----------------------------------------------------------------------- 버튼 부분
        JPanel buttonPanel = new JPanel();      // 버튼들을 넣을 panel
        JButton resetButton = new JButton("다시하기");  // 다시하기 button
        JButton stopButton = new JButton("그만하기");   // 그만하기 button
        JButton roleButton = new JButton("역할보기");
        JButton yourButton = new JButton("당신의 점수");
        JButton rankingButton = new JButton("랭킹보기");
        resetButton.setFont(new Font("맑은 고딕", Font.PLAIN, 20)); // 다시하기 버튼 스타일
        stopButton.setFont(new Font("맑은 고딕", Font.PLAIN, 20));  // 그만하기 버튼 스타일
        roleButton.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
        yourButton.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
        rankingButton.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
        resetButton.setBackground(new Color(206, 212, 218));        // 다시하기 버튼 색상
        stopButton.setBackground(new Color(206, 212, 218));         // 그만하기 버튼 색상
        roleButton.setBackground(new Color(206, 212, 218));
        yourButton.setBackground(new Color(206, 212, 218 ));
        rankingButton.setBackground(new Color(206, 212, 218 ));
        resetButton.setFocusPainted(false);     // 애매한 색상 다 삭제
        stopButton.setFocusPainted(false);      // 애매한 색상 다 삭제
        roleButton.setFocusPainted(false);
        yourButton.setFocusPainted(false);
        rankingButton.setFocusPainted(false);
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));  // 손모양 커서로 변경하기(버튼위에 마우스를 올려놓으면)
        stopButton.setCursor(new Cursor(Cursor.HAND_CURSOR));   // 손모양 커서로 변경하기(버튼위에 마우스를 올려놓으면)
        roleButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        yourButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        rankingButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // stopButton 누르면 welcome으로 이동함, 즉 처음으로 돌아가서 다시 로그인 할 수 있음
        stopButton.addActionListener(e -> {
            dispose();
            new Welcome();
        });
        // resetButton을 누르면 다시 TiTacToeMain으로 이동해서 처음부터 시작하게 함.
        resetButton.addActionListener(e -> {
            dispose();
            new TicTacToeMain();
        });

        roleButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "O님이 로그인한 사용자 입니다. X님이 상대방입니다. O님이 이기면 로그인한 계정에 1점이 추가 됩니다. 반대로 X님이 이기시면 -1점이 됩니다.");
        });
        yourButton.addActionListener(e -> {
            dispose();
            new YourScores();
        });
        rankingButton.addActionListener(e -> {
            dispose();
            new RankingTop10();
        });
        buttonPanel.add(resetButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(roleButton);
        buttonPanel.add(yourButton);
        buttonPanel.add(rankingButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 0,50,0)); // 아래에 빈공간을 만들기위해서 넣은 코드 입니다.
        add(buttonPanel, BorderLayout.SOUTH);       // 남쪽에 배치
        //-----------------------------------------------------------------------
        startGameTimer();// 타이머 시작

        setVisible(true);
    }
    // 이겼는지 확인하는 함수
    private boolean checkWin() {
        int[][] lines = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},   // 가로
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},   // 세로
                {0, 4, 8}, {2, 4, 6}               // 대각선
        };

        // 1. 승리 확인
        for (int[] line : lines) {
            String s0 = buttons[line[0]].getText();
            String s1 = buttons[line[1]].getText();
            String s2 = buttons[line[2]].getText();

            if (!s0.isEmpty() && s0.equals(s1) && s1.equals(s2)) {
                stopGameTimer(); // ★ 승리 시 타이머 즉시 정지
                JOptionPane.showMessageDialog(this, current + "의 승리입니다, 축하합니다.");

                if (current.equals(UserSession.userID))
                    updateScore(UserSession.userID, "win");
                else if (current.equals("상대방"))
                    updateScore(UserSession.userID, "lose");

                disableButtons();
                return true; // true를 반환하여 클릭 이벤트에서 startGameTimer() 실행을 막음
            }
        }

        // 2. 무승부 확인
        boolean isFull = true;
        for (int i = 0; i < 9; i++) {
            if (buttons[i].getText().isEmpty()) {
                isFull = false;
                break;
            }
        }

        if (isFull) {
            stopGameTimer(); // ★ 무승부 시 타이머 즉시 정지
            JOptionPane.showMessageDialog(this, "무승부 입니다. '다시하기'나 '그만하기'를 눌러주세요.");
            disableButtons();
            return true; // ★ 중요: 무승부도 게임 종료이므로 true 반환!
        }

        return false; // 게임이 아직 안 끝났으면 false 반환 (다음 턴 타이머 시작)
    }
    // 버튼이 작동되지 않게 하기 위한 것
    private void disableButtons(){
        for(JButton button : buttons)
            button.setEnabled(false);
    }
    // 타이머를 시작하기 위한 것
    private void startGameTimer() {
        if(gameTimer != null){
            gameTimer.cancel();
        }
        gameTimer = new Timer();
        secondsRemaining = 30;
        timeRemainingLabel.setText("남은 시간 : " + secondsRemaining);

        gameTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (secondsRemaining > 0) {
                        secondsRemaining--;
                        timeRemainingLabel.setText("남은 시간 : " + secondsRemaining);
                    } else {
                        // 0초가 되었을 때
                        hurry();
                        startGameTimer(); // 다시 30초 시작
                    }
                });
            }
        }, 1000, 1000);
    }
    private void hurry(){
        JOptionPane.showMessageDialog(this, current+"님 빨리 입력해주세요");
    }
    // 타이머를 멈추기 위한 것 즉 0초로 멈춤
    private void stopGameTimer() {
        timeRemainingLabel.setText("남은 시간 : " + 0);
        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }
    // 점수 업데이트
    public static void updateScore(String ID, String result) {
        File file = new File(userPath);
        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue; // 빈 줄 건너뛰기

                String[] parts = line.split(" ");

                // 데이터가 정상적인 형식(5개 요소)인지 확인하고 ID가 일치하는지 확인
                if (parts.length >= 5 && parts[0].equals(ID)) {
                    try {
                        int win = Integer.parseInt(parts[2]);
                        int lose = Integer.parseInt(parts[3]);
                        int score = Integer.parseInt(parts[4]);

                        if (result.equals("win")) {
                            win++;
                            score++;
                        } else if (result.equals("lose")) {
                            lose++;
                            score--;
                        }
                        // 무승부("draw")일 경우는 변동 없음

                        // 세션 실시간 동기화
                        UserSession.userWin = String.valueOf(win);
                        UserSession.userLose = String.valueOf(lose);
                        UserSession.userScore = String.valueOf(score);

                        // 수정된 데이터로 line 교체
                        line = parts[0] + " " + parts[1] + " " + win + " " + lose + " " + score;
                    } catch (NumberFormatException e) {
                        System.out.println("숫자 변환 오류: " + line);
                    }
                }
                // 수정한 줄이든 아니든 무조건 저장용 StringBuilder에 추가
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
            return; // 에러 발생 시 쓰기 단계를 건너뛰어 파일 파손 방지
        }

        // 파일 쓰기 (try-with-resources로 자동 close)
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // 실행을 위한 것
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToeMain :: new);
    }
}
