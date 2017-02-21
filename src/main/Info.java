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

public class Info extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	JLabel lblFacebook;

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
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		setTitle("Infomation");
		setIconImage(Toolkit.getDefaultToolkit().getImage(Info.class.getResource("/resource/box-16.png")));
		setBounds(100, 100, 596, 436);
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
					java.awt.Desktop.getDesktop().browse(new URI("http://forum.truyencv.com/showthread.php?t=2125&page=6&p=31601&viewfull=1#post31601"));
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
		lblTiXungT.setToolTipText("truy cập trang hướng dẫn");
		lblTiXungT.setForeground(Color.BLUE);
		lblTiXungT.setFont(new Font("Tahoma", Font.BOLD, 11));
		contentPanel.add(lblTiXungT, "4, 12, 3, 1, left, center");

		JTextPane txtpnPhnMmTi = new JTextPane();
		txtpnPhnMmTi.setFont(new Font("Tahoma", Font.PLAIN, 11));
		txtpnPhnMmTi.setEditable(false);
		txtpnPhnMmTi.setText(
				"╔════════════════════════════════════════════════════════════════╗\r\n║                                   WRITTEN BY MKBYME                                                                                                     ║  \r\n╚════════════════════════════════════════════════════════════════╝\r\n#           __      __                                    \r\n#   /'\\_/`\\/\\ \\    /\\ \\                                   \r\n#  /\\      \\ \\ \\/'\\\\ \\ \\____  __  __    ___ ___      __   \r\n#  \\ \\ \\__\\ \\ \\ , < \\ \\ '__`\\/\\ \\/\\ \\ /' __` __`\\  /'__`\\ \r\n#   \\ \\ \\_/\\ \\ \\ \\\\`\\\\ \\ \\M\\ \\ \\ \\_\\ \\/\\ \\/\\ \\/\\ \\/\\  __/ \r\n#    \\ \\_\\\\ \\_\\ \\_\\ \\_\\ \\_,__/\\/`____ \\ \\_\\ \\_\\ \\_\\ \\____\\\r\n#     \\/_/ \\/_/\\/_/\\/_/\\/___/  `/___/> \\/_/\\/_/\\/_/\\/____/\r\n#                                 /\\___/                  \r\n#                                 \\/__/                   \r\n#\r\n#\tPhần mềm tải truyện chữ đa năng.\r\n#\tLink project: https://sourceforge.net/p/gethtmlfromurl/\r\n#\tHỗ trợ lấy truyện từ các trang đọc truyện online thành dạng HTML\r\n#\tDùng làm ebook PRC bằng phần mềm MobiPRC Creator\r\n#\tThêm mẫu trang mới thông qua mục cài đặt\r\n#------------------------------------\r\n#\tFANPAGE: https://www.facebook.com/gethtmlfromurl/?rc=p\r\n#------------------------------------\r\n#\tHướng dẫn sử dụng: \r\n#\t- Post: http://forum.truyencv.com/showthread.php?t=2125\r\n#\thoặc\r\n#\thttp://4vn.eu/forum/showthread.php?97372-Phan-mem-Tai-truyen-tu-cac-host-truyen#post1004765\r\n#\t- Video: \r\n#\t - Tải và sử dụng\r\n#\t\tfb: https://www.facebook.com/gethtmlfromurl/videos/1865950080346966/\r\n#\t\tyt: https://www.youtube.com/watch?v=2xLOKHM6uyY\r\n#\t - Video tạo ebook: \r\n#\t\tfb: https://www.facebook.com/gethtmlfromurl/videos/1868069856801655/\r\n#\t\tyt: https://www.youtube.com/watch?v=9Zd2L1YJW2w\r\n#\r\n#------------------------------------\r\n#Liên hệ:\r\n#\tmail: mkbyme@gmail.com.\r\n#\tfacebook: fb.com/mkbyme\r\n#\t\r\n╔════════════════════════════════════════════════════════════════╗\r\n║                                                           LOGS                                                                                                       ║  \r\n╚════════════════════════════════════════════════════════════════╝\r\n[1.2.6]\r\n\t- Fix lại tính năng cập nhật (hoạt động trở lại)\r\n\t- Fix một số lỗi nhỏ\r\n\t-  Xuất ra truyện dạng Text\r\n\t- Thêm cài đặt dãn dòng\r\n[1.2.5]\r\n\t- Fix lỗi filter các phiên bản trước\r\n\t- Hỗ trợ site dạng diễn đàn\r\n\t- Fix config một số trang việt bị thay đổi bởi chủ web.\r\n\t- Cải thiện tính năng get.\r\n[1.2.4]\r\n\t- Fix lỗi cập nhật file thiết lập (bản 1.2.3 không cập nhật được file config tự động, mà phải cập\r\nnhập bằng tay).\r\n[1.2.3]\r\n\t- Nâng cấp khả năng GET \r\n\t- Sửa những host thủ công sang tự động\r\n\t- Thêm pattern mới có CSSQuery : $replace=(replacle)&wiht=(replacment) cho địa chỉ của chapter\r\nkhi là đương đẫn tương đối (trước kia ghép đường dẫn tương đối theo kiểu host + path, nay có thể linh động hơn).\r\n[1.2.2]\r\n\t- Tự động xóa file cũ sau update.\r\n[1.2.1] \r\n\t- Thêm màn hình load, trước kia chạy 4s là do nó kiểm tra cập nhật mà không hiện ra.\r\n\t- Fix lỗi Khi tải link ở china, lỗi ngẫu nhiên báo đường dẫn không hợp lệ dù là nhập đúng\r\n\t- Fix Crash khi mở HostManager trong tiếng anh\r\n\t- Thêm menu truy cập trang chủ của phần mềm trong menu TRỢ GIÚP\r\n[1.2.0]                                                        \r\n \t- Fix lỗi khi nhấn nút tải xuống mà không hoạt động.\r\n[1.1.9] \r\n\t- Thêm tính năng cập nhật file config tự động.\r\n\t- Thêm tính năng chọn số chương để tải trong phạm vi \r\n     định trước\r\n \t- Fix mutilthread issue, improve get function\r\n \t- Công cụ sửa text cho ManualGet\r\n[1.1.8] \r\n \t- Tăng tính năng get - thêm host qidian,uukansu\r\n[1.1.7] \r\n \t- Update option\r\n[1.1.6] \r\n \t- Fix lỗi không tải được trong manual GET.\r\n[1.1.5] \r\n \t- thêm tính năng tự động cập nhật\r\n \t-cải thiện module get\r\n[1.1.4]  \r\n \t-thêm chức năng tải đa luồng x8 tốc độ (max to 8 thread per/story)\r\n \t- Thêm tính năng nhập thông tin bản quyền ebook\r\n \t- Giảm tải sử dụng bộ nhớ RAM (đệm thẳng xuống ổ HDD)\r\n[1.1.3] \r\n \t- thêm tính năng CSS Filter, loại bỏ nội dung không mong muốn khỏi trang\r\n \t- tự động tải file ghfuConfig.data nếu không có.\r\n[1.1.2]\r\n \t- sửa lỗi không lưu được tệp tin khi truyện hơn 2K chapter, giảm tải sử dụng bộ nhớ.\r\n[1.1.1]\r\n \t- cải thiện tính năng, thêm chức năng hướng dẫn tải cho từng host.\r\n[1.1.0]\r\n \t- thêm 2 regex cho pagePattern(dạng text{số_trang}text, thêm regex {start=0&end=n} cho \r\n \t\tcssGetListChapterQuery dùng cho truy vấn\r\n \t\tdocument.querySelectorAll() trên DOM.\r\n[1.0.9]\r\n \t- thêm menu context chuột phải tại textbox (để dán hoặc truy cập nhanh),UX.\r\n[1.0.8]\r\n \t- cải thiện tính năng tải manual cho trang có link chapter trộn giữa tuyệt đối & tương đối.\r\n[1.0.7]\r\n \t- ổn định hóa.\r\n[1.0.6]\r\n\t- thêm tính năng tải tiếp khi gặp lỗi hoặc hủy,biểu tượng mới.\r\n[1.0.5]\r\n\t- thêm tính năng mới hỗ trợ nhiều trang hơn, fix lỗi 403\r\n[1.0.4]\r\n\t- fix lỗi tag h2, thêm tính năng sửa ảnh thành link để xem khi đọc dưới dạng PRC.\r\n[1.0.2] \r\n\t- fix lỗi khi tải bị lỗi font chữ.\r\n[1.0.1] \r\n\t- phiên bản đầu tiên.");
		txtpnPhnMmTi.setCaretPosition(0);
		scrollPane.setViewportView(txtpnPhnMmTi);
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
			contentPanel.add(okButton, "4, 18, right, default");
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
