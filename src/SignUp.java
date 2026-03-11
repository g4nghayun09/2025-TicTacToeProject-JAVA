import javax.swing.*;
import java.awt.*;
import java.io.*;

public class SignUp extends JFrame {
    private static String userPath = "src/user.txt";
    String backIMGPath = "src\\backbutton.png";

    public SignUp(){
        setTitle("SignUp");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        //----------------------------------------------------------------------- title 부분
        JPanel titlePanel = new JPanel();
        JLabel title = new JLabel("SignUp");
        title.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        title.setFont(new Font("Pretendard", Font.BOLD, 80));
        titlePanel.add(title);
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
        //----------------------------------------------------------------------- createButton 부분
        JPanel buttonPanel = new JPanel();  // 버튼 묶은 panel
        JButton createButton = new JButton("생성하기");
        createButton.setFont(new Font("맑은 고딕", Font.PLAIN, 40));
        createButton.setBackground(new Color(206, 212, 218));
        createButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createButton.setFocusPainted(false);
        buttonPanel.add(createButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(100, 0,100,0));
        add(buttonPanel, BorderLayout.SOUTH);

        createButton.addActionListener(e ->{
            String userID = isID.getText().trim();
            String userPW = new String(isPW.getPassword()).trim();

            if(userID.isEmpty() || userPW.isEmpty()){
                JOptionPane.showMessageDialog(this, "ID와 PW를 모두 입력해주세요.");
                return;
            }
            if(isDuplicateCheckID(userID)){
                JOptionPane.showMessageDialog(this, "이미 존재하는 ID입니다. 다른 ID를 적어주세요!");
                return;
            }

            saveUserToFile(userID, userPW);

            JOptionPane.showMessageDialog(this, "회원가입 성공");

            dispose();
            new Welcome();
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

        setVisible(true);
    }
    private void saveUserToFile(String id, String pw){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(userPath, true))){
            writer.write(id+" ");
            writer.write(pw+" ");
            writer.write(0+" ");    //승리
            writer.write(0+" ");    //패배
            writer.write(10+" ");    //총점수


            writer.newLine();
            System.out.println("저장 완료");
        }
        catch(IOException e){
            System.out.println("저장 오류" + e.getMessage());
        }
    }
    private boolean isDuplicateCheckID(String id){
        try(BufferedReader reader = new BufferedReader(new FileReader(userPath))){ // 한줄한줄 읽기 사용
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split(" ");
                if(parts[0].equals(id))
                    return true;
            }
        }
        catch(FileNotFoundException e){

        }
        catch(IOException e){
            System.out.println("파일 읽기 오류 : "+e.getMessage());
        }
        return false;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SignUp:: new);
    }
}
