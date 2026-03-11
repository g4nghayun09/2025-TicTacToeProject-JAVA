import java.awt.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LogIn extends JFrame{
    private static String userPath = "src/user.txt";
    String userWin, userLose, userScore;
    String backIMGPath = "src\\backbutton.png";

    public LogIn() {
        setTitle("LogIn");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        //----------------------------------------------------------------------- title 부분
        JPanel titlePanel = new JPanel();
        JLabel title = new JLabel("Log In", SwingConstants.CENTER);
        title.setFont(new Font("Pretendard", Font.BOLD, 80));
        add(title, BorderLayout.NORTH);
        titlePanel.add(title);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));  // 여백 추가 위에 50, 아래 50
        add(titlePanel, BorderLayout.NORTH);
        //----------------------------------------------------------------------- textbox 부분
        JPanel textPanel = new JPanel();    // 입력 묶은 panel
        JLabel IDLabel = new JLabel("your ID : ");
        JLabel PWLabel = new JLabel("your PW : ");
        JTextField isID = new JTextField(); // ID 입력
        JPasswordField isPW = new JPasswordField(); // PW 입력
        // textBox 스타일
        isID.setBackground(new Color(206, 212, 218));   // 색넣음
        isPW.setBackground(new Color(206, 212, 218));   // 색넣음
        isID.setFont(new Font("Pretendard", Font.PLAIN, 24));    // 스타일 넣기
        isPW.setFont(new Font("Pretendard", Font.PLAIN, 24));    // 스타일 넣기
        isID.setPreferredSize(new Dimension(500, 70));  // 크기 지정
        isPW.setPreferredSize(new Dimension(500, 70));  // 크기 지정
        // label 스타일
        textPanel.add(IDLabel);
        textPanel.add(isID);    // panel에 넣기
        textPanel.add(PWLabel);
        textPanel.add(isPW);    // panel에 넣기
        // 위치 조정 및 넣기
        textPanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 100, 0));
        add(textPanel, BorderLayout.CENTER);
        //----------------------------------------------------------------------- button 부분
        JPanel buttonPanel = new JPanel();  // 버튼 묶은 panel
        JButton startButton = new JButton("시작하기");
        startButton.setFont(new Font("맑은 고딕", Font.PLAIN, 40));
        startButton.setBackground(new Color(206, 212, 218));
        startButton.setFocusPainted(false);
        startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonPanel.add(startButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(100, 0,100,0));
        add(buttonPanel, BorderLayout.SOUTH);
        // event 추가. 버튼을 누르면 다른 창으로 이동함.----------------------------------------------------------
        startButton.addActionListener(e ->{
            String userID = isID.getText().trim();
            String userPW = new String(isPW.getPassword()).trim();
            if(checkCorrectIDPW(userID, userPW)){
                JOptionPane.showMessageDialog(this, "로그인 실패.");
                return;
            }
            JOptionPane.showMessageDialog(this, "로그인 성공.");
            UserSession.userID = isID.getText().trim();
            UserSession.userWin = userWin;
            UserSession.userLose = userLose;
            UserSession.userScore = userScore;

            dispose();
            new Explanation();
        });
        //----------------------------------------------------------------------- 이미지 뒤로가기 버튼 부분
        ImageIcon backIcon = new ImageIcon(backIMGPath);    // 이미지 지정
        JLabel backLabel = new JLabel(backIcon);    // 이미지를 label에 붙이기
        backLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // 클릭하면 welcome으로 이동
        backLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                dispose(); // 현재 창 닫기
                new Welcome();  // 다음 창 열기
            }
        });
        add(backLabel, BorderLayout.WEST);
        //-----------------------------------------------------------------------

        setVisible(true);   // 창을 만듬. 무조건 있어야하는 코드임.
    }
    private boolean checkCorrectIDPW(String id, String pw){
        try(BufferedReader reader = new BufferedReader(new FileReader(userPath))){ // 한줄한줄 읽기 사용
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split(" ");
                if(parts[0].equals(id)&&parts[1].equals(pw)){
                    userWin = parts[2];
                    userLose = parts[3];
                    userScore = parts[4];
                    return false;
                }
            }
        }
        catch(FileNotFoundException e){

        }
        catch(IOException e){
            System.out.println("파일 읽기 오류 : "+e.getMessage());
        }
        return true;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LogIn:: new);
    }
}
