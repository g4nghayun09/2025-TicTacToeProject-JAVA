import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.List;


public class RankingTop10 extends JFrame {
    private static String userPath = "src/user.txt";
    private List<Map.Entry<String, Integer>> top10List = new ArrayList<>();

    public RankingTop10() {
        setTitle("yourScore");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //title부분
        JPanel titlePanel = new JPanel();

        JLabel title = new JLabel("ranking");
        title.setFont(new Font("Pretendard", Font.BOLD, 80));
        titlePanel.add(title);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        add(titlePanel, BorderLayout.NORTH);
        // top10
        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> rankJList = new JList<>(model);
        rankJList.setFont(new Font("Pretendard", Font.PLAIN, 40));
        rankJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        saveDataRank(model);

        JScrollPane scrollPane = new JScrollPane(rankJList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 200, 10, 200));
        add(scrollPane, BorderLayout.CENTER);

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

    // 랭킹에 쓰일 파일에 있는 아이디와 score를 해쉬맵에 저장
    private void saveDataRank(DefaultListModel<String> model) {
        HashMap<String, Integer> userScores = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(userPath))) {
            String line;
            while((line=br.readLine())!=null) {
                // 빈줄건너뛰기
                if(line.trim().isEmpty())
                    continue;
                String[] parts = line.split(" ");
                if(parts.length >= 5) {
                    String id = parts[0];
                    int score = Integer.parseInt(parts[4]);

                    userScores.put(id, score);
                }
            }
        } catch (IOException e) {
            System.out.println("파일을 읽는 중 오류 발생: " + e.getMessage());
        }
        List<Map.Entry<String, Integer>> list = new ArrayList<>(userScores.entrySet());
        list.sort((o1,o2)->o2.getValue().compareTo(o1.getValue()));
        top10List.clear();
        int limit = Math.min(list.size(), 10); // 데이터가 10개 미만일 경우 대비

        for (int i = 0; i < limit; i++) {
            top10List.add(list.get(i));

            Map.Entry<String, Integer> entry = list.get(i);
            String rankText = String.format("%d위  |  아이디: %s  |  점수: %d", (i + 1), entry.getKey(), entry.getValue());
            model.addElement(rankText);
        }

        if (top10List.isEmpty()) {
            model.addElement("등록된 랭킹 데이터가 없습니다.");
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(RankingTop10 :: new);
    }
}
