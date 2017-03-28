package main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EmptyBorder;

import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;

import utils.CommandValue;
import utils.GetFileContent;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Info extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	JLabel lblFacebook;
	JTextPane txtInfo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Info frame = new Info();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the dialog.
	 */
	public Info() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent arg0) {
				String netInfo = GetFileContent
						.getStringContentFromURI(CommandValue.sourceForceDirectLink + "README.txt");
				if (netInfo != "")
				{
					txtInfo.setText(netInfo);
					txtInfo.setCaretPosition(2000);
				}
			}
		});
		try

		{
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}

		setTitle("Infomation");
		setIconImage(Toolkit.getDefaultToolkit().getImage(Info.class.getResource("/resource/box-16.png")));
		setBounds(100, 100, 561, 458);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JLabel lblSoftwareGettextfromurl = new JLabel("Software:GetTextFromURL");

		JLabel lblWrittenByMkbyme = new JLabel("Written by: Mkbyme");

		JLabel lblVersion = new JLabel("Version: " + CommandValue.appVersion);

		JLabel lblEmailMkbymegmailcom = new JLabel("Email: mkbyme@gmail.com");

		JLabel lblFbFbmemkbyme = new JLabel("fb: fb.me/mkbyme");

		JScrollPane scrollPane = new JScrollPane();

		lblFacebook = new JLabel("Gethtmlfromurl Phần Mềm Tải Truyện Chữ Đa Năng");
		lblFacebook.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					java.awt.Desktop.getDesktop().browse(new URI("https://www.facebook.com/gethtmlfromurl/?rc=p"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblFacebook.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblFacebook.setForeground(Color.BLUE);
			}
		});
		lblFacebook.setToolTipText("truy cập fanpage của phần mềm");
		lblFacebook.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblFacebook.setForeground(new Color(0, 0, 255));

		JLabel lblFanpage = new JLabel("fanpage:");
		contentPanel.setLayout(new FormLayout(
				new ColumnSpec[] { FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("56px"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("143px"),
						FormSpecs.RELATED_GAP_COLSPEC, ColumnSpec.decode("default:grow"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, },
				new RowSpec[] { FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("14px"),
						FormSpecs.LINE_GAP_ROWSPEC, RowSpec.decode("14px"), FormSpecs.RELATED_GAP_ROWSPEC,
						RowSpec.decode("14px"), FormSpecs.RELATED_GAP_ROWSPEC, RowSpec.decode("14px"),
						FormSpecs.RELATED_GAP_ROWSPEC, RowSpec.decode("14px"), FormSpecs.RELATED_GAP_ROWSPEC,
						FormSpecs.DEFAULT_ROWSPEC, FormSpecs.RELATED_GAP_ROWSPEC, RowSpec.decode("14px"),
						FormSpecs.RELATED_GAP_ROWSPEC, RowSpec.decode("113px:grow"), FormSpecs.RELATED_GAP_ROWSPEC,
						FormSpecs.DEFAULT_ROWSPEC, }));

		JLabel lblQuickLink = new JLabel("Hướng Dẫn");
		lblQuickLink.setFont(new Font("Tahoma", Font.BOLD, 11));
		contentPanel.add(lblQuickLink, "6, 2, center, center");

		JLabel lblHuongDanTai = new JLabel("Hướng dẩn tải và sử dụng phần mềm");
		lblHuongDanTai.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					java.awt.Desktop.getDesktop().browse(new URI("http://forum.truyencv.com/showthread.php?t=2125"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblHuongDanTai.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblHuongDanTai.setForeground(Color.BLUE);
			}
		});
		lblHuongDanTai.setToolTipText("truy cập trang hướng dẫn");
		lblHuongDanTai.setForeground(Color.BLUE);
		lblHuongDanTai.setFont(new Font("Tahoma", Font.ITALIC, 11));
		contentPanel.add(lblHuongDanTai, "6, 4, center, center");

		JLabel lblHuongDanTaoPRC = new JLabel("Hướng dẫn tạo Ebook PRC từ tệp HTML");
		lblHuongDanTaoPRC.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					java.awt.Desktop.getDesktop().browse(
							new URI("http://forum.truyencv.com/showthread.php?t=2125&p=29779&viewfull=1#post29779"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblHuongDanTaoPRC.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblHuongDanTaoPRC.setForeground(Color.BLUE);
			}
		});
		lblHuongDanTaoPRC.setToolTipText("truy cập trang hướng dẫn");
		lblHuongDanTaoPRC.setForeground(Color.BLUE);
		lblHuongDanTaoPRC.setFont(new Font("Tahoma", Font.ITALIC, 11));
		contentPanel.add(lblHuongDanTaoPRC, "6, 6, center, default");

		JLabel lblHuongDanConvert = new JLabel("Hướng dẫn tạo Ebook tiếng việt từ truyện tiếng Trung");
		lblHuongDanConvert.setToolTipText("truy cập trang hướng dẫn");
		lblHuongDanConvert.setForeground(Color.BLUE);
		lblHuongDanConvert.setFont(new Font("Tahoma", Font.ITALIC, 11));

		lblHuongDanConvert.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					java.awt.Desktop.getDesktop().browse(new URI("http://forum.truyencv.com/showthread.php?t=2266"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblHuongDanConvert.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblHuongDanConvert.setForeground(Color.BLUE);
			}
		});
		contentPanel.add(lblHuongDanConvert, "6, 8, center, default");

		JLabel lblHuongDangSDQLHost = new JLabel("Hướng dẫn sử dụng tính năng Quản Lý Host");
		lblHuongDangSDQLHost.setToolTipText("truy cập trang hướng dẫn");
		lblHuongDangSDQLHost.setForeground(Color.BLUE);
		lblHuongDangSDQLHost.setFont(new Font("Tahoma", Font.ITALIC, 11));

		lblHuongDangSDQLHost.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					java.awt.Desktop.getDesktop().browse(new URI(
							"http://forum.truyencv.com/showthread.php?t=2125&page=6&p=31601&viewfull=1#post31601"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblHuongDangSDQLHost.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblHuongDangSDQLHost.setForeground(Color.BLUE);
			}
		});
		contentPanel.add(lblHuongDangSDQLHost, "6, 10, center, center");

		JLabel lblDownloadLink = new JLabel("homepage:");
		contentPanel.add(lblDownloadLink, "2, 12");

		JLabel lblTiXungT = new JLabel("Tải Xuống từ SourceForce");
		lblTiXungT.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					java.awt.Desktop.getDesktop().browse(new URI("https://sourceforge.net/projects/gethtmlfromurl"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblTiXungT.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblTiXungT.setForeground(Color.BLUE);
			}
		});
		lblTiXungT.setToolTipText("truy cập trang chủ phần mềm");
		lblTiXungT.setForeground(Color.BLUE);
		lblTiXungT.setFont(new Font("Tahoma", Font.BOLD, 11));
		contentPanel.add(lblTiXungT, "4, 12, 3, 1, left, center");

		txtInfo = new JTextPane();
		txtInfo.setFont(new Font("Tahoma", Font.PLAIN, 11));
		txtInfo.setEditable(false);
		txtInfo.setText(
				"╔══════════════════════════════════════════════════════════════╗\r\n║                                   WRITTEN BY MKBYME\r\n╚══════════════════════════════════════════════════════════════╝\r\n#           __      __                                    \r\n#   /'\\_/`\\/\\ \\    /\\ \\                                   \r\n#  /\\      \\ \\ \\/'\\\\ \\ \\____  __  __    ___ ___      __   \r\n#  \\ \\ \\__\\ \\ \\ , < \\ \\ '__`\\/\\ \\/\\ \\ /' __` __`\\  /'__`\\ \r\n#   \\ \\ \\_/\\ \\ \\ \\\\`\\\\ \\ \\M\\ \\ \\ \\_\\ \\/\\ \\/\\ \\/\\ \\/\\  __/ \r\n#    \\ \\_\\\\ \\_\\ \\_\\ \\_\\ \\_,__/\\/`____ \\ \\_\\ \\_\\ \\_\\ \\____\\\r\n#     \\/_/ \\/_/\\/_/\\/_/\\/___/  `/___/> \\/_/\\/_/\\/_/\\/____/\r\n#                                 /\\___/                  \r\n#                                 \\/__/                   \r\n#\tPhần mềm tải truyện chữ đa năng.\r\n#\tLink project: https://sourceforge.net/p/gethtmlfromurl/\r\n#\tHỗ trợ lấy truyện từ các trang đọc truyện online thành dạng HTML\r\n#\tDùng làm ebook PRC bằng phần mềm MobiPRC Creator");
		txtInfo.setCaretPosition(0);
		scrollPane.setViewportView(txtInfo);
		contentPanel.add(scrollPane, "2, 16, 5, 1, fill, fill");
		contentPanel.add(lblSoftwareGettextfromurl, "2, 2, 3, 1, left, top");
		contentPanel.add(lblWrittenByMkbyme, "2, 4, 3, 1, left, top");
		contentPanel.add(lblVersion, "2, 6, 3, 1, left, top");
		contentPanel.add(lblEmailMkbymegmailcom, "2, 8, 3, 1, left, top");
		contentPanel.add(lblFbFbmemkbyme, "2, 10, 3, 1, left, top");
		contentPanel.add(lblFanpage, "2, 14, left, top");
		contentPanel.add(lblFacebook, "4, 14, 3, 1, left, top");
		{
			JButton okButton = new JButton("OK");
			contentPanel.add(okButton, "6, 18, right, default");
			okButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					setVisible(false);
				}
			});
			getRootPane().setDefaultButton(okButton);
		}
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setVisible(true);
	}
}
