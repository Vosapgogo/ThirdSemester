package tutorials.fileIO;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public
class MyFrame
        extends Frame {

    public static void main(String[] args) {
        new MyFrame();
    }

    private int[] circles;
    private int circlesCount;

    public MyFrame() {
        this.circles = new int[1000];
        this.circlesCount = 0;

        Panel drawPanel = new Panel(){
            public void paint(Graphics g){
                for(int i = 0; i < circles.length; i++){
                    int[] decoded = PositionAndColor.decode(
                            MyFrame.this.circles[i]
                    );
                    g.setColor(PositionAndColor.byteToColor(decoded[2]));
                    g.fillOval(decoded[0]-5, decoded[1]-5, 10, 10);
                }
            }
        };

        drawPanel.addMouseListener(
                new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {
                        MyFrame.this.circles[circlesCount++] = PositionAndColor.encode(
                                e.getX(),
                                e.getY(),
                                new Color(
                                        (int)(Math.random()*255),
                                        (int)(Math.random()*255),
                                        (int)(Math.random()*255)
                                )
                        );
                        drawPanel.repaint();
                    }
                }
        );

        Panel actionPanel = new Panel();

        Button loadButton = new Button("Load");
        Button saveButton = new Button("Save");

        actionPanel.setLayout(
                new FlowLayout()
        );

        actionPanel.add(loadButton);
        actionPanel.add(saveButton);

        this.setLayout(new BorderLayout());
        this.add(actionPanel, BorderLayout.SOUTH);
        this.add(drawPanel, BorderLayout.CENTER);

        this.setSize(500, 500);
        this.setVisible(true);

        this.addWindowListener(
                new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        System.exit(0);
                    }
                }
        );

        loadButton.addActionListener(
                new ActionListener() {
                    //TODO  loadButton actionPerformed implementation
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Path path = Paths.get("circles.bin");
                        try (FileChannel channel = FileChannel.open(path, StandardOpenOption.READ)) {

                            long size = channel.size();
                            ByteBuffer buffer = ByteBuffer.allocate((int) size);

                            channel.read(buffer);
                            buffer.flip();

                            MyFrame.this.circlesCount = buffer.getInt();
                            MyFrame.this.circles = new int[MyFrame.this.circlesCount];
                            for (int i = 0; i < MyFrame.this.circlesCount; i++) {
                                MyFrame.this.circles[i] = buffer.getInt();
                            }
                        } catch (IOException ex) {
                            System.err.println("Error: " + ex.getMessage());
                        }

                        drawPanel.repaint();
                    }
                }
        );

        saveButton.addActionListener(
                new ActionListener() {
                    //TODO  saveButton actionPerformed implementation
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Path path = Paths.get("circles.bin");
                        try (FileChannel channel = FileChannel.open(path,
                                StandardOpenOption.CREATE,
                                StandardOpenOption.WRITE,
                                StandardOpenOption.TRUNCATE_EXISTING)) {

                            int size = Integer.BYTES * (1 + MyFrame.this.circles.length);
                            ByteBuffer buffer = ByteBuffer.allocate(size);

                            buffer.putInt(MyFrame.this.circlesCount);
                            for (int c : MyFrame.this.circles) {
                                buffer.putInt(c);
                            }

                            buffer.flip();
                            channel.write(buffer);
                        } catch (IOException ex) {
                            System.err.println("Error: " + ex.getMessage());
                        }
                    }
                }
        );
    }
//TODO saveInt method
    private void saveInt(OutputStream os, int value) throws IOException {
        os.write(value);
        os.write(value >> 8);
        os.write(value >> 16);
        os.write(value >> 24);
    }

//TODO loadInt method
    private int loadInt(InputStream is) throws IOException {
        int value = is.read();
        value |= is.read() << 8;
        value |= is.read() << 16;
        value |= is.read() << 24;

        return value;
    }

}
