import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.text.*;
class editor extends JFrame implements ActionListener 
{
    JTextArea textarea;
    JFrame frame;
    String fonttype;
    int size;
    int bold;
    int italics;
    int plain;
    int save;
    editor()
    {
        //frame and text area
        frame = new JFrame("Text editor");
        textarea = new JTextArea();
        //Menu
        JMenuBar menubar = new JMenuBar();
        UIManager.put("MenuBar.background", Color.PINK);
        /**FILE****************************************************************************************/
        JMenu file = new JMenu("File");
        JMenuItem newfile = new JMenuItem("New");
        JMenuItem openfile = new JMenuItem("Open");
        JMenuItem savefile = new JMenuItem("Save");
        JMenuItem printfile = new JMenuItem("Print");
        /**CLOSE****************************************************************************************/
        JMenuItem close = new JMenuItem("Close");
        /**HELP****************************************************************************************/
        JMenu help = new JMenu("Help");
        JMenuItem about=new JMenuItem("About");
        JMenuItem how=new JMenuItem("How to Use");
        /**ACTIONLISTENERS FOR FILE****************************************************************************************/
        newfile.addActionListener(this);
        openfile.addActionListener(this);
        savefile.addActionListener(this);
        printfile.addActionListener(this);
        /**ACTIONLISTENER FOR CLOSE****************************************************************************************/
        close.addActionListener(this);
        /**ACTIONLISTENER FOR HELP****************************************************************************************/
        help.addActionListener(this);
        about.addActionListener(this);
        how.addActionListener(this);
        /**ADD NEW, OPEN, SAVE, PRINT TO FILE****************************************************************************************/
        file.add(newfile);
        file.add(openfile);
        file.add(savefile);
        file.add(printfile);
        /**ADD ABOUT, HOW TO USE TO HELP****************************************************************************************/
        help.add(about);
        help.add(how);
        /**EDIT****************************************************************************************/
        JMenu edit = new JMenu("Edit");
        /**CUT, COPY, PASTE****************************************************************************************/
        JMenuItem cutedit = new JMenuItem("Cut");
        JMenuItem copyedit = new JMenuItem("Copy");
        JMenuItem pasteedit = new JMenuItem("Paste");
        /**FONT COLOUR****************************************************************************************/
        JMenu colouredit =new JMenu("Choose font colour");
        JMenuItem black= new JMenuItem("Black");
        JMenuItem red= new JMenuItem("Red");
        JMenuItem green= new JMenuItem("Green");
        JMenuItem yellow= new JMenuItem("Yellow");
        JMenuItem cyan= new JMenuItem("Cyan");
        JMenuItem dgrey= new JMenuItem("Dark Grey");
        JMenuItem grey= new JMenuItem("Grey");
        JMenuItem lgrey= new JMenuItem("Light Grey");
        JMenuItem magenta= new JMenuItem("Magenta");
        JMenuItem orange= new JMenuItem("Orange");
        JMenuItem pink= new JMenuItem("Pink");
        JMenuItem white= new JMenuItem("White");
        JMenuItem blue= new JMenuItem("Blue");
        /**FONT****************************************************************************************/
        JMenu fontedit=new JMenu("Choose font");
        JMenuItem tnr =new JMenuItem("Times New Roman");
        JMenuItem ss=new JMenuItem("Segoe Script");
        JMenuItem cs=new JMenuItem("Comic Sans MS");
        JMenuItem def=new JMenuItem("Default");
        /**BG COLOUR****************************************************************************************/
        JMenu bgedit =new JMenu("Choose background colour");
        JMenuItem blackbg= new JMenuItem("Black BG");
        JMenuItem redbg= new JMenuItem("Red BG");
        JMenuItem greenbg= new JMenuItem("Green BG");
        JMenuItem yellowbg= new JMenuItem("Yellow BG");
        JMenuItem cyanbg= new JMenuItem("Cyan BG");
        JMenuItem dgreybg= new JMenuItem("Dark Grey BG");
        JMenuItem greybg= new JMenuItem("Grey BG");
        JMenuItem lgreybg= new JMenuItem("Light Grey BG");
        JMenuItem magentabg= new JMenuItem("Magenta BG");
        JMenuItem orangebg= new JMenuItem("Orange BG");
        JMenuItem pinkbg= new JMenuItem("Pink BG");
        JMenuItem whitebg= new JMenuItem("White BG");
        JMenuItem bluebg= new JMenuItem("Blue BG");
        /**FONT SIZE****************************************************************************************/
        JMenuItem sizeedit=new JMenuItem("Change font size");
        /**FONT STYLE****************************************************************************************/
        JMenu styleedit=new JMenu("Choose font style");
        JMenuItem plaintxt=new JMenuItem("Plain");
        JMenuItem italictxt=new JMenuItem("Italics");
        JMenuItem boldtxt=new JMenuItem("Bold");
        /**ACTION LISTENERS FOR CUT, COPY, PASTE****************************************************************************************/
        cutedit.addActionListener(this);
        copyedit.addActionListener(this);
        pasteedit.addActionListener(this);
        /**ACTION LISTENERS FOR FONT COLOURS****************************************************************************************/
        colouredit.addActionListener(this);
        black.addActionListener(this);
        red.addActionListener(this);
        green.addActionListener(this);
        yellow.addActionListener(this);
        cyan.addActionListener(this);
        dgrey.addActionListener(this);
        lgrey.addActionListener(this);
        grey.addActionListener(this);
        pink.addActionListener(this);
        orange.addActionListener(this);
        magenta.addActionListener(this);
        white.addActionListener(this);
        blue.addActionListener(this);
        /**ACTION LISTENERS FOR FONT****************************************************************************************/
        fontedit.addActionListener(this);
        ss.addActionListener(this);
        tnr.addActionListener(this);
        cs.addActionListener(this);
        def.addActionListener(this);
        /**ACTION LISTENERS FOR BG COLOUR****************************************************************************************/
        bgedit.addActionListener(this);
        blackbg.addActionListener(this);
        redbg.addActionListener(this);
        greenbg.addActionListener(this);
        yellowbg.addActionListener(this);
        cyanbg.addActionListener(this);
        dgreybg.addActionListener(this);
        lgreybg.addActionListener(this);
        greybg.addActionListener(this);
        pinkbg.addActionListener(this);
        orangebg.addActionListener(this);
        magentabg.addActionListener(this);
        whitebg.addActionListener(this);
        bluebg.addActionListener(this);
        /**ACTION LISTENER FOR FONT SIZE****************************************************************************************/
        sizeedit.addActionListener(this);
        /**ACTION LISTENER FOR FONT STYLE****************************************************************************************/
        styleedit.addActionListener(this);
        plaintxt.addActionListener(this);
        italictxt.addActionListener(this);
        boldtxt.addActionListener(this);
        /**ADD CUT, COPY, PASTE TO EDIT****************************************************************************************/
        edit.add(cutedit);
        edit.add(copyedit);
        edit.add(pasteedit);
        /**ADD COLOURS TO FONT COLOURS****************************************************************************************/
        colouredit.add(black);
        colouredit.add(red);
        colouredit.add(green);
        colouredit.add(yellow);
        colouredit.add(cyan);
        colouredit.add(dgrey);
        colouredit.add(grey);
        colouredit.add(lgrey);
        colouredit.add(magenta);
        colouredit.add(pink);
        colouredit.add(white);
        colouredit.add(orange);
        colouredit.add(blue);
        /**ADD FONTS TO FONTS****************************************************************************************/
        fontedit.add(tnr);
        fontedit.add(ss);
        fontedit.add(cs);
        fontedit.add(def);
        /**ADD COLOURS TO BG COLOURS****************************************************************************************/
        bgedit.add(blackbg);
        bgedit.add(redbg);
        bgedit.add(greenbg);
        bgedit.add(yellowbg);
        bgedit.add(cyanbg);
        bgedit.add(dgreybg);
        bgedit.add(greybg);
        bgedit.add(lgreybg);
        bgedit.add(magentabg);
        bgedit.add(pinkbg);
        bgedit.add(whitebg);
        bgedit.add(orangebg);
        bgedit.add(bluebg);
        /**ADD STYLES TO FONT STYLES****************************************************************************************/
        styleedit.add(plaintxt);
        styleedit.add(italictxt);
        styleedit.add(boldtxt);
        /**ADD SIZE, FONT, COLOUR, STYLE, BG COLOUR TO EDIT****************************************************************************************/
        edit.add(sizeedit);
        edit.add(fontedit);
        edit.add(colouredit);
        edit.add(styleedit);
        edit.add(bgedit);
        /**ADD FILE, EDIT, HELP, CLOSE TO MENU****************************************************************************************/
        menubar.add(file);
        menubar.add(edit);
        menubar.add(help);
        menubar.add(close);
        //Default settings
        Font font = new Font("", Font.PLAIN, 20);
        textarea.setFont(font);
        textarea.setForeground(Color.BLACK);
        fonttype="";
        size=20;
        bold=0;
        italics=0;
        plain=1;
        save=0;
        frame.setJMenuBar(menubar);
        frame.add(textarea);
        frame.setSize(500, 500);
        frame.show();
    }
    //Actions to be carried out by each option
    public void actionPerformed(ActionEvent ob)
    {
        String s = ob.getActionCommand();
        if (s.equals("Cut")) 
            textarea.cut();
        else if (s.equals("Copy")) 
            textarea.copy();
        else if (s.equals("Paste")) 
            textarea.paste();
        else if(s.equals("About"))
            JOptionPane.showMessageDialog(frame, "This Text Editor was created by Khushi Pandey, a student at St. Mary's Junior College. This editor can be used to type and edit text, as well as to save it for future reference.");
        else if(s.equals("How to Use"))
            JOptionPane.showMessageDialog(frame, "This text editor is very simple to use. The text can be typed on the text area given just below the menu bar. \nThe menu bar houses options like File (which can be used to save, open or print a file or to open a new file), \nEdit (which can be used to edit the text entered), \nHelp (which you are currently using! Congratulations on having made it this far!) and \nClose (which closes the text editor). \nHope this was informative.");
        else if(s.equals("Change font size"))
        {
            String inputS=JOptionPane.showInputDialog(frame,"Enter size"); 
            size=Integer.parseInt(inputS);
            Font font=new Font("",Font.PLAIN,size);
            if(plain==1)
                font=new Font(fonttype,Font.PLAIN, size);
            if(italics==1)
                font=new Font(fonttype,Font.ITALIC, size);
            if(bold==1)
                font=new Font(fonttype,Font.BOLD, size);
            textarea.setFont(font);
        }
        else if(s.equals("Black BG"))
            textarea.setBackground(Color.BLACK);
        else if(s.equals("Cyan BG"))
            textarea.setBackground(Color.CYAN);
        else if(s.equals("Orange BG"))
            textarea.setBackground(Color.ORANGE);
        else if(s.equals("Yellow BG"))
            textarea.setBackground(Color.YELLOW);
        else if(s.equals("White BG"))
            textarea.setBackground(Color.WHITE);
        else if(s.equals("Pink BG"))
            textarea.setBackground(Color.PINK);
        else if(s.equals("Magenta BG"))
            textarea.setBackground(Color.MAGENTA);
        else if(s.equals("Light Grey BG"))
            textarea.setBackground(Color.LIGHT_GRAY);
        else if(s.equals("Dark Grey BG"))
            textarea.setBackground(Color.DARK_GRAY);
        else if(s.equals("Grey BG"))
            textarea.setBackground(Color.GRAY);
        else if(s.equals("Red BG"))
            textarea.setBackground(Color.RED);
        else if(s.equals("Blue BG"))
            textarea.setBackground(Color.BLUE);
        else if(s.equals("Green BG"))
            textarea.setBackground(Color.GREEN);
        else if(s.equals("Plain"))
        {
            Font font=new Font(fonttype,Font.PLAIN,size);
            textarea.setFont(font);
            plain=1;
            bold=0;
            italics=0;
        }
        else if(s.equals("Italics"))
        {
            Font font=new Font(fonttype,Font.ITALIC,size);
            textarea.setFont(font);
            plain=0;
            italics=1;
            bold=0;
        }
        else if(s.equals("Bold"))
        {
            Font font=new Font(fonttype,Font.BOLD,size);
            textarea.setFont(font);
            plain=0;
            bold=1;
            italics=0;
        }
        else if(s.equals("Default"))
        {
            Font font=new Font("",Font.PLAIN,size);
            if(plain==1)
                font=new Font("",Font.PLAIN, size);
            if(italics==1)
                font=new Font("",Font.ITALIC, size);
            if(bold==1)
                font=new Font("",Font.BOLD, size);
            textarea.setFont(font);
            fonttype="";
        }
        else if(s.equals("Times New Roman"))
        {
            Font font=new Font("",Font.PLAIN,size);
            if(plain==1)
                font=new Font("Times New Roman",Font.PLAIN, size);
            if(italics==1)
                font=new Font("Times New Roman",Font.ITALIC, size);
            if(bold==1)
                font=new Font("Times New Roman",Font.BOLD, size);
            textarea.setFont(font);
            fonttype="Times New Roman";
        }
        else if(s.equals("Comic Sans MS"))
        {
            Font font=new Font("",Font.PLAIN,size);
            if(plain==1)
                font=new Font("Comic Sans MS",Font.PLAIN, size);
            if(italics==1)
                font=new Font("Comic Sans MS",Font.ITALIC, size);
            if(bold==1)
                font=new Font("Comic Sans MS",Font.BOLD, size);
            textarea.setFont(font);
            fonttype="Comic Sans MS";
        }
        else if(s.equals("Segoe Script"))
        {
            Font font=new Font("",Font.PLAIN,size);
            if(plain==1)
                font=new Font("Segoe Script",Font.PLAIN, size);
            if(italics==1)
                font=new Font("Segoe Script",Font.ITALIC, size);
            if(bold==1)
                font=new Font("Segoe Script",Font.BOLD, size);
            textarea.setFont(font);
            fonttype="Segoe Script";
        }
        else if(s.equals("Cyan"))
            textarea.setForeground(Color.CYAN);
        else if(s.equals("Orange"))
            textarea.setForeground(Color.ORANGE);
        else if(s.equals("Grey"))
            textarea.setForeground(Color.GRAY);
        else if(s.equals("Dark Grey"))
            textarea.setForeground(Color.DARK_GRAY);
        else if(s.equals("Light Grey"))
            textarea.setForeground(Color.LIGHT_GRAY);
        else if(s.equals("Black"))
            textarea.setForeground(Color.BLACK);
        else if(s.equals("Red"))
            textarea.setForeground(Color.RED);
        else if(s.equals("Green"))
            textarea.setForeground(Color.GREEN);
        else if(s.equals("Blue"))
            textarea.setForeground(Color.BLUE);
        else if(s.equals("Yellow"))
            textarea.setForeground(Color.YELLOW);
        else if(s.equals("Pink"))
            textarea.setForeground(Color.PINK);
        else if(s.equals("Magenta"))
            textarea.setForeground(Color.MAGENTA);
        else if(s.equals("White"))
            textarea.setForeground(Color.WHITE);
        else if (s.equals("Save")) 
        {
            JFileChooser ob1 = new JFileChooser();
            int r = ob1.showSaveDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) 
            {
                File file = new File(ob1.getSelectedFile().getAbsolutePath());
                try 
                {
                    BufferedWriter w = new BufferedWriter(new FileWriter(file, false));
                    w.write(textarea.getText());
                    w.flush();
                    w.close();
                    save=1;
                }
                catch (Exception evt) 
                {
                    JOptionPane.showMessageDialog(frame, evt.getMessage());
                }
            }
            else
                JOptionPane.showMessageDialog(frame, "The operation was cancelled.");
        }
        else if (s.equals("Print")) {
            try 
            {
                textarea.print();
            }
            catch (Exception evt) 
            {
                JOptionPane.showMessageDialog(frame, evt.getMessage());
            }
        }
        else if (s.equals("Open")) 
        {
            JFileChooser ob2 = new JFileChooser();
            int r = ob2.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) 
            {
                File file= new File(ob2.getSelectedFile().getAbsolutePath());
                try 
                {
                    String s1 = "", sl = "";
                    BufferedReader br = new BufferedReader(new FileReader(file));
                    sl = br.readLine();
                    while ((s1 = br.readLine()) != null) {
                        sl = sl + "\n" + s1;
                    }
                    textarea.setText(sl);
                }
                catch (Exception evt) 
                {
                    JOptionPane.showMessageDialog(frame, evt.getMessage());
                }
            }
            else
                JOptionPane.showMessageDialog(frame, "The operation was cancelled.");
        }
        else if (s.equals("New")) 
        {
            if(save==0)
            {
                int a=JOptionPane.showConfirmDialog(frame,"Would you like to save your work?");  
                if(a==JOptionPane.NO_OPTION)
                {  
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
                    textarea.setText("");
                    Font font = new Font("", Font.PLAIN, 20);
                    textarea.setFont(font);
                    textarea.setForeground(Color.BLACK);
                    fonttype="";
                    italics=0;
                    bold=0;
                    plain=1;
                    size=20;
                    textarea.setBackground(Color.WHITE);
                }
                else if(a==JOptionPane.YES_OPTION)
                {
                    JFileChooser ob1 = new JFileChooser();
                    int r = ob1.showSaveDialog(null);
                    if (r == JFileChooser.APPROVE_OPTION) 
                    {
                        File file = new File(ob1.getSelectedFile().getAbsolutePath());
                        try 
                        {
                            BufferedWriter w = new BufferedWriter(new FileWriter(file, false));
                            w.write(textarea.getText());
                            w.close();
                        }
                        catch (Exception evt) 
                        {
                            JOptionPane.showMessageDialog(frame, evt.getMessage());
                        }
                    }
                    else
                        JOptionPane.showMessageDialog(frame, "The operation was cancelled.");
                }
            }
            else
            {
                textarea.setText("");
                Font font = new Font("", Font.PLAIN, 20);
                textarea.setFont(font);
                textarea.setForeground(Color.BLACK);
                fonttype="";
                italics=0;
                bold=0;
                plain=1;
                size=20;
                textarea.setBackground(Color.WHITE);
            }
            save=0;
        }
        else if (s.equals("Close")) 
        {
            if(save==0)
            {
                int a=JOptionPane.showConfirmDialog(frame,"Would you like to save your work?");  
                if(a==JOptionPane.NO_OPTION)
                {  
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
                    frame.setVisible(false);
                }
                else if(a==JOptionPane.YES_OPTION)
                {
                    JFileChooser ob1 = new JFileChooser();
                    int r = ob1.showSaveDialog(null);
                    if (r == JFileChooser.APPROVE_OPTION) 
                    {
                        File file = new File(ob1.getSelectedFile().getAbsolutePath());
                        try 
                        {
                            BufferedWriter w = new BufferedWriter(new FileWriter(file, false));
                            w.write(textarea.getText());
                            w.close();
                        }
                        catch (Exception evt) 
                        {
                            JOptionPane.showMessageDialog(frame, evt.getMessage());
                        }
                    }
                    else
                        JOptionPane.showMessageDialog(frame, "The operation was cancelled.");
                }
            }
            else
            {
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
                frame.setVisible(false);
            }
        }
    }
    //Main Method including scrollbar addition
    public static void main(String args[])
    {
        editor ob = new editor();
        JScrollPane scrollBar=new JScrollPane(ob.textarea,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS); 
        ob.frame.add(scrollBar);
    }
}
