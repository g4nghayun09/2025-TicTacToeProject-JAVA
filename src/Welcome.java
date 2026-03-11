import java.awt.*;
import javax.swing.*;

public class Welcome extends JFrame{
    public Welcome(){
        // Welcome to TicTacToe 타이틀
        setTitle("Welcome");        // 창의 이름을 지정
        setSize(1280, 800);     // 창의 크기를 지정
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);     // 창이 완전하게 꺼지게하는 코드p
        setLayout(new BorderLayout());          // borderlayout으로 함
        //----------------------------------------------------------------------- title 부분
        JLabel welcome = new JLabel("Welcome to", SwingConstants.CENTER);   // welcome 글씨
        JLabel tictactoe = new JLabel("TicTacToe", SwingConstants.CENTER);  // tictactoe 글씨
        JPanel titlePanel = new JPanel();   // 위의 글을 넣을 panel

        titlePanel.setLayout(new GridLayout(2, 1)); // 옆으로 정렬되지 않고 아래로 정렬되게 하기 위해서 2행 1열을 줌.

        welcome.setFont(new Font("Pretendard", Font.BOLD, 80)); // welcome의 스타일 지정
        welcome.setForeground(Color.BLACK); // welcome의 색상 지정

        tictactoe.setFont(new Font("Pretendard", Font.BOLD, 80));   // tictactoe의 스타일 지정
        tictactoe.setForeground(Color.BLACK);   // tictactoe의 색상 지정

        titlePanel.add(welcome);    // panel에 넣기
        titlePanel.add(tictactoe);  // panel에 넣기
        titlePanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 100, 0));  // panel 위의 여백 100, 아래 100
        add(titlePanel, BorderLayout.NORTH);    // 위쪽에 titlePanel 넣기
        //----------------------------------------------------------------------- button 부분

        // 로그인, 회원가입 버튼 만들기
        JPanel buttonPanel = new JPanel();      // button을 넣을 panel
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 100, 0));       // 가로 간격 100, 중앙에 배열

        JButton isLogIn = new JButton("로그인하기");     // 로그인 하기 button
        JButton isSignup = new JButton("회원가입하기");   // 회원가입 button

        isLogIn.setFont(new Font("맑은 고딕", Font.PLAIN, 20));     // 로그인 버튼 스타일 지정
        isSignup.setFont(new Font("맑은 고딕", Font.PLAIN, 20));    // 회원가입 버튼 스타일 지정

        isLogIn.setBackground(new Color(206, 212, 218));    // 로그인 버튼 색상 지정
        isSignup.setBackground(new Color(206, 212, 218));   // 로그인 버튼 색상 지정

        isLogIn.setFocusPainted(false); // 깔끔하게 하기 위해서 이 코드를 씀
        isSignup.setFocusPainted(false);// 깔끔하게 하기 위해서 이 코드를 씀
        isLogIn.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));// 로그인 버튼 여백 추가
        isSignup.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));// 회원가입 버튼 여백 추가

        isLogIn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        isSignup.setCursor(new Cursor(Cursor.HAND_CURSOR));

        buttonPanel.add(isLogIn);   // 버튼 panel에 로그인 버튼 추가
        buttonPanel.add(isSignup);  // 버튼 panel에 회원가입 버튼 추가
        add(buttonPanel, BorderLayout.CENTER);  // 버튼 panel 넣는데 중앙에 넣음.
        // 로그인 버튼을 누르면 LogIn클래스로 이동합니다.
        isLogIn.addActionListener(e ->{
            dispose();
            new LogIn();
        });
        // 회원가입 버튼을 누르면 SignUp클래스로 이동합니다.
        isSignup.addActionListener(e ->{
            dispose();
            new SignUp();
        });
        //-----------------------------------------------------------------------

        setVisible(true);
    }// end of Welcome

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Welcome:: new);
    }
}
