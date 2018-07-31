package main;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.DropMode;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;

import mkgethtml.Config;
import mkgethtml.Enumeration;
import mkgethtml.Enumeration.EnumConfigKey;
import mkgethtml.GetHtmlCsMix;
import mkgethtml.GetHtmlCss;
import models.PageConfig;
import resource.text.Messages;
import utils.UrlHandler;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTabbedPane;

public class PageConfigManager extends JFrame {

	enum FONT_TYPE {
		NORMAL, ADD, EDIT, DELETE, NONE, DUPLICATE
	}

	/**
	*
	*/
	private static final long serialVersionUID = 1L;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					PageConfigManager frame = new PageConfigManager();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	private JPanel contentPane;
	private JTextField txtChapterContent;
	private JTextField txtChapterTitle;
	private JTextField txtListChapter;
	private JTextField txtPagePattern;
	private JTextField txtHost;
	JButton btnTestListChapter;
	JButton btnTestChapterTitle;
	JButton btnTestChapterContent;
	JButton btnSave;
	JButton btnCancel;
	JButton btnDelete;
	JButton btnEdit;
	JButton btnAdd;
	JButton btnRefresh;
	JComboBox<Enumeration.OverMaxSizePageCountState> cboPageStateWhenOver;
	JComboBox<PageConfig> cboPageConfigList;
	JTextArea txtLog;
	JTextArea txtGuide;
	JCheckBox chckboxUseForManualGET;
	JCheckBox chckbxEnableChapterSign;
	JCheckBox chckbxRevertListChapter;
	JCheckBox chckbxngPathIsAbsoluted;
	FONT_TYPE actionType = FONT_TYPE.NORMAL;
	private JScrollPane scrollPane_1;
	private JTextField txtCssRemoveContent;
	private JTextField txtCssTestAll;
	private JButton btnTestAll;
	private JPanel panel_4;
	private Element eDivListChapter;
	private JCheckBox chkTestSelectAll;
	private JPanel panel_1;
	private JButton btnSmall;
	private JButton btnBig;
	private JButton btnDefault;
	private JPanel panel_5;

	private JCheckBox chkForumType;

	private JTextField txtFilter;
	private JCheckBox chkIsVietNamHost;
	private JLabel lblDivchapter;
	private JCheckBox chkIsUseJsoupGet;
	private JTabbedPane tabbedPane;
	private JScrollPane scrollPane_2;
	private JTextArea txtScript;
	private JButton btnClearLog;
	private JButton btnDuplicate;

	/**
	 * Create the frame.
	 */
	public PageConfigManager() {
		Locale.setDefault(new Locale(Config.get(EnumConfigKey.LANGUAGE).toString()));

		setIconImage(Toolkit.getDefaultToolkit().getImage(PageConfigManager.class.getResource("/resource/box-16.png")));
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
			e2.printStackTrace();
		}

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent arg0) {
				GetListToCombo("");
				setComponentEnable(false);

			}

		});
		setTitle(ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.this.title")); //$NON-NLS-1$ //$NON-NLS-2$
		setBounds(100, 100, 742, 630);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		contentPane.setLayout(new FormLayout(
				new ColumnSpec[] { FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("601px:grow"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, FormSpecs.DEFAULT_COLSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, },
				new RowSpec[] { FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("475px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("2dlu:grow"), }));
		contentPane.add(panel, "2, 2, fill, fill");
		panel.setLayout(new FormLayout(
				new ColumnSpec[] { FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("max(80dlu;default)"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("193px:grow"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("169px"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, },
				new RowSpec[] { FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("fill:max(259dlu;min):grow"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, }));

		JLabel lblChnTrang = new JLabel(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.lblChoosePage.text"));
		panel.add(lblChnTrang, "2, 2, right, center");
		lblChnTrang.setToolTipText(ResourceBundle.getBundle("resource.text.messages")
				.getString("PageConfigManager.lblChoosePage.toolTipText"));

		cboPageConfigList = new JComboBox<>();
		cboPageConfigList.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(cboPageConfigList, "4, 2, fill, fill");

		txtFilter = new JTextField();
		txtFilter.setBackground(SystemColor.control);
		txtFilter.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent arg0) {
				GetListToCombo(txtFilter.getText());
			}
		});

		txtFilter.setBorder(new TitledBorder(UIManager.getBorder("ComboBox.border"),
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.txtFilter.borderTitle"), //$NON-NLS-1$ //$NON-NLS-2$
				TitledBorder.LEFT, TitledBorder.TOP, null, new Color(0, 0, 0)));
		txtFilter.setText("");
		panel.add(txtFilter, "6, 2, fill, fill");
		txtFilter.setColumns(10);

		JPanel panel_2 = new JPanel();
		panel.add(panel_2, "2, 4, 5, 1, fill, fill");
		panel_2.setBorder(new TitledBorder(null,
				ResourceBundle.getBundle("resource.text.messages").getString("Setting.panel_2.borderTitle"), //$NON-NLS-1$ //$NON-NLS-2$
				TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_2.setLayout(new FormLayout(
				new ColumnSpec[] { FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("112px"),
						FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, ColumnSpec.decode("196px:grow"),
						FormSpecs.RELATED_GAP_COLSPEC, FormSpecs.DEFAULT_COLSPEC, FormSpecs.RELATED_GAP_COLSPEC,
						FormSpecs.DEFAULT_COLSPEC, FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("18px:grow"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, },
				new RowSpec[] { FormSpecs.MIN_ROWSPEC, FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("min:grow"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, }));

		JButton button = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnHelp.text")); //$NON-NLS-1$ //$NON-NLS-2$
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				if (JOptionPane.showConfirmDialog(null,
						"PagePattern: là dạng truy vấn phân trang của trang web.\n"
								+ " Ví dụ: \"http://abc.xy/page-10\" thì \"page-\" là PagePattern, số 10 là 1 con số chương trình sẽ tự tăng nó.\n"
								+ " Hoặc dạng \"http://abc.xy/page/3\" thì \"page/\" là PagePattern.\n\n"
								+ "CssSeletor: là truy vấn cssQuery để tìm ra thẻ mong muốn.\n"
								+ " - Div List Chapter: là cssQuery lấy ra được thẻ chứa danh sách link các chapter(tức thẻ a).\n"
								+ "	  Nhấn nút TEST để kiểm tra cssQuery nếu đúng sẽ dạng Số trang: [Tổng số trang].\n"
								+ " - Div chapter Title: là cssQuery lấy ra thẻ chứa TITLE của chapter(ví dụ thẻ a, h2).\n"
								+ " - Div Chapter Content: là cssQuery lấy ra thẻ chứa TEXT truyện của link.\n\n"
								+ "Tham khảo thêm về CssSeletor trên W3Schools.com và thử bằng chính trình duyệt.\n\n"
								+ "XEM VIDEO HƯỚNG DẪN TRÊN YOUTUBE",
						Messages.getGlobalString("title.help"), JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
					try {
						java.awt.Desktop.getDesktop().browse(new URI("https://youtu.be/IKl3uKBxJ6I"));
					} catch (IOException | URISyntaxException e) {
						e.printStackTrace();
					}
				}
			}
		});
		panel_2.add(button, "2, 1, right, top");

		chckboxUseForManualGET = new JCheckBox(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxIsManualGet.text")); //$NON-NLS-1$
		chckboxUseForManualGET.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent arg0) {
				if (chckboxUseForManualGET.isSelected()) {
					txtPagePattern.setEnabled(false);
					cboPageStateWhenOver.setEnabled(false);
				} else {
					txtPagePattern.setEnabled(true);
					cboPageStateWhenOver.setEnabled(true);
				}
			}
		});

		chckboxUseForManualGET.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxIsManualGet.toolTipText"));
		panel_2.add(chckboxUseForManualGET, "4, 1, 7, 1, left, center");

		JLabel lblMTrang = new JLabel(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.lblHost.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_2.add(lblMTrang, "2, 3, right, center");

		txtHost = new JTextField();
		txtHost.setColumns(10);
		panel_2.add(txtHost, "4, 3, 7, 1, fill, top");

		JLabel lblPagePattern = new JLabel(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.lblPagePattern.text")); //$NON-NLS-1$ //$NON-NLS-2$
		lblPagePattern.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblPagePattern.toolTipText")); //$NON-NLS-1$
		panel_2.add(lblPagePattern, "2, 5, right, center");

		txtPagePattern = new JTextField();
		txtPagePattern.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.txtPagePattern.toolTipText")); //$NON-NLS-1$
		txtPagePattern.setColumns(10);
		panel_2.add(txtPagePattern, "4, 5, 7, 1, fill, top");

		cboPageStateWhenOver = new JComboBox<>();// $NON-NLS-1$
		cboPageStateWhenOver.addItem(Enumeration.OverMaxSizePageCountState.MOVE_TO_FIRST);
		cboPageStateWhenOver.addItem(Enumeration.OverMaxSizePageCountState.MOVE_TO_LAST);
		cboPageStateWhenOver.addItem(Enumeration.OverMaxSizePageCountState.MOVE_TO_PAGE_WITHOUT_CHAPTER_LIST);

		JLabel lblOverPageState = new JLabel(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblOverPageState.text")); //$NON-NLS-1$
		lblOverPageState.setToolTipText(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.label.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_2.add(lblOverPageState, "2, 7, right, center");
		// //$NON-NLS-2$
		cboPageStateWhenOver.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxOverloadGotoFirst.toolTipText")); //$NON-NLS-1$
		panel_2.add(cboPageStateWhenOver, "4, 7, 7, 1, fill, top");

		chckbxEnableChapterSign = new JCheckBox(ResourceBundle.getBundle("resource.text.messages")
				.getString("PageConfigManager.chckbxEnableChapterSign.text"));
		panel_2.add(chckbxEnableChapterSign, "4, 9, fill, fill");

		chkForumType = new JCheckBox(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.chckbxForumType.text")); //$NON-NLS-1$ //$NON-NLS-2$
		chkForumType.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				txtListChapter.setEnabled(chkForumType.isSelected());

				if (chkForumType.isSelected()) {
					lblDivchapter.setText(Messages.getString("PageConfigManager.lblDivchapter.textSelectAll"));
				} else {
					lblDivchapter.setText(Messages.getString("PageConfigManager.lblDivchapter.text"));
				}
			}
		});
		panel_2.add(chkForumType, "6, 9, fill, fill");

		chkIsVietNamHost = new JCheckBox(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.cbIsVietNamHost.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_2.add(chkIsVietNamHost, "8, 9, fill, fill");

		chkIsUseJsoupGet = new JCheckBox(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.cbIsUseJsoupGet.text")); //$NON-NLS-1$ //$NON-NLS-2$
		chkIsUseJsoupGet.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.cbIsUseJsoupGet.toolTipText")); //$NON-NLS-1$
		panel_2.add(chkIsUseJsoupGet, "10, 9, fill, fill");

		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new TitledBorder(null,
				ResourceBundle.getBundle("resource.text.messages").getString("Setting.panel_3.borderTitle"), //$NON-NLS-1$ //$NON-NLS-2$
				TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_2.add(panel_3, "2, 11, 10, 1, fill, fill");
		panel_3.setLayout(new FormLayout(
				new ColumnSpec[] { ColumnSpec.decode("103px"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("193px"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("203px:grow"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("55px"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC, },
				new RowSpec[] { FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.MIN_ROWSPEC,
						FormSpecs.UNRELATED_GAP_ROWSPEC, FormSpecs.DEFAULT_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("20px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.DEFAULT_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, }));

		panel_5 = new JPanel();
		panel_5.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null),
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.panel_5.borderTitle"), //$NON-NLS-1$ //$NON-NLS-2$
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel_3.add(panel_5, "1, 2, 7, 1, fill, fill");
		panel_5.setLayout(
				new FormLayout(new ColumnSpec[] { ColumnSpec.decode("103px"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("193px"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("203px:grow"), FormSpecs.LABEL_COMPONENT_GAP_COLSPEC,
						ColumnSpec.decode("55px"), }, new RowSpec[] { RowSpec.decode("23px"), }));

		chkTestSelectAll = new JCheckBox(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxTestSelectAll.text")); //$NON-NLS-1$
		panel_5.add(chkTestSelectAll, "1, 1, right, center");

		txtCssTestAll = new JTextField();
		panel_5.add(txtCssTestAll, "3, 1, 3, 1, fill, center");
		txtCssTestAll.setText("");
		txtCssTestAll.setColumns(10);

		btnTestAll = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnTestAll.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_5.add(btnTestAll, "7, 1, fill, center");
		btnTestAll.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				getTestAllHtml();

			}
		});
		chkTestSelectAll.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent arg0) {
				if (chkTestSelectAll.isSelected()) {
					chkTestSelectAll.setText(Messages.getString("PageConfigManager.chkTestSelectAll.text"));
				} else {
					chkTestSelectAll.setText(Messages.getString("PageConfigManager.chkTestSelectAll.textSelectOne"));
				}
			}
		});

		JLabel lblDivchapter = new JLabel(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.lblDivchapter.text")); //$NON-NLS-1$ //$NON-NLS-2$
		lblDivchapter.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblDivchapter.toolTipText")); //$NON-NLS-1$
		lblDivchapter.setHorizontalAlignment(SwingConstants.CENTER);

		panel_3.add(lblDivchapter, "1, 4, right, center");

		txtListChapter = new JTextField();
		txtListChapter.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.txtListChapter.toolTipText")); //$NON-NLS-1$
		txtListChapter.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
		txtListChapter.setDropMode(DropMode.INSERT);
		txtListChapter.setHorizontalAlignment(SwingConstants.LEFT);
		panel_3.add(txtListChapter, "3, 4, 3, 1, fill, center");

		btnTestListChapter = new JButton(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.btnTestListChapter.text")); //$NON-NLS-1$
		btnTestListChapter.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				getTestDivListChapter();
			}
		});
		panel_3.add(btnTestListChapter, "7, 4, fill, top");

		chckbxngPathIsAbsoluted = new JCheckBox(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxChapterLinkIsAsoluted.text")); //$NON-NLS-1$
		panel_3.add(chckbxngPathIsAbsoluted, "3, 6, left, center");
		chckbxngPathIsAbsoluted.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxChapterLinkIsAbsoluted.toolTipText")); //$NON-NLS-1$
		chckbxngPathIsAbsoluted.setSelected(true);

		chckbxRevertListChapter = new JCheckBox(ResourceBundle.getBundle("resource.text.messages")
				.getString("PageConfigManager.chckbxRevertListChapter.text"));
		panel_3.add(chckbxRevertListChapter, "5, 6, left, center");
		chckbxRevertListChapter.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.chckbxRevertListChapter.toolTipText"));

		JLabel lblDivchapterTitle = new JLabel(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblDivchapterTitle.text")); //$NON-NLS-1$
		lblDivchapterTitle.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblDivchapterTitle.toolTipText")); //$NON-NLS-1$
		panel_3.add(lblDivchapterTitle, "1, 8, right, center");

		txtChapterTitle = new JTextField();
		txtChapterTitle.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.txtChapterTitle.toolTipText")); //$NON-NLS-1$
		txtChapterTitle.setColumns(10);
		panel_3.add(txtChapterTitle, "3, 8, 3, 1, fill, center");

		btnTestChapterTitle = new JButton(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.btnTestChapterTitle.text")); //$NON-NLS-1$
		btnTestChapterTitle.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				getTestChapterTitle();
			}
		});
		panel_3.add(btnTestChapterTitle, "7, 8, fill, top");

		JLabel lblDivchapterContent = new JLabel(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblDivchapterContent.text")); //$NON-NLS-1$
		lblDivchapterContent.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.lblDivchapterContent.toolTipText")); //$NON-NLS-1$
		panel_3.add(lblDivchapterContent, "1, 10, right, center");

		txtChapterContent = new JTextField();
		txtChapterContent.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.txtChapterContent.toolTipText")); //$NON-NLS-1$
		txtChapterContent.setColumns(10);
		panel_3.add(txtChapterContent, "3, 10, 3, 1, fill, center");

		btnTestChapterContent = new JButton(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.btnTestChapterContent.text")); //$NON-NLS-1$
		btnTestChapterContent.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				getTestChapterContent();
			}
		});
		panel_3.add(btnTestChapterContent, "7, 10, fill, top");

		JLabel labelCssRemoveContent = new JLabel(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.labelCssRemoveContent.text")); //$NON-NLS-1$
		labelCssRemoveContent.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.labelCssRemoveContent.toolTipText")); //$NON-NLS-1$
		panel_3.add(labelCssRemoveContent, "1, 12, right, center");

		txtCssRemoveContent = new JTextField();
		txtCssRemoveContent.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.txtCssRemoveContent.toolTipText")); //$NON-NLS-1$
		txtCssRemoveContent.setColumns(10);
		panel_3.add(txtCssRemoveContent, "3, 12, 3, 1, fill, top");

		JLabel lblGuide = new JLabel(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.lblGuide.text"));
		lblGuide.setToolTipText(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.lblGuide.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		lblGuide.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				panel_3.setVisible(!panel_3.isVisible());
			}
		});
		panel_2.add(lblGuide, "2, 13, right, fill");

		tabbedPane = new JTabbedPane(JTabbedPane.RIGHT);
		panel_2.add(tabbedPane, "4, 13, 7, 1, fill, fill");

		scrollPane_1 = new JScrollPane();
		tabbedPane.addTab(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.scrollPane_1.title"), //$NON-NLS-1$ //$NON-NLS-2$
				null, scrollPane_1,
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.scrollPane_1.tooltip")); //$NON-NLS-1$ //$NON-NLS-2$
		txtGuide = new JTextArea();
		txtGuide.setFont(UIManager.getFont("TextArea.font"));
		txtGuide.setForeground(new Color(240, 248, 255));
		txtGuide.setBackground(new Color(0, 128, 0));
		txtGuide.setText("");
		scrollPane_1.setViewportView(txtGuide);

		scrollPane_2 = new JScrollPane();
		tabbedPane.addTab(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.scrollPane_2.title"), //$NON-NLS-1$ //$NON-NLS-2$
				null, scrollPane_2,
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.scrollPane_2.tooltip")); //$NON-NLS-1$ //$NON-NLS-2$
		tabbedPane.setEnabledAt(1, true);

		txtScript = new JTextArea();
		txtScript.setCaretColor(Color.WHITE);
		txtScript.setText("");
		txtScript.setForeground(new Color(240, 248, 255));
		txtScript.setFont(UIManager.getFont("TextArea.font"));
		txtScript.setBackground(Color.GRAY);
		scrollPane_2.setViewportView(txtScript);

		panel_4 = new JPanel();
		contentPane.add(panel_4, "4, 2, right, top");
		panel_4.setLayout(new FormLayout(new ColumnSpec[] { ColumnSpec.decode("right:default"), },
				new RowSpec[] { RowSpec.decode("23px"), FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, FormSpecs.DEFAULT_ROWSPEC,
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("235px:grow"), }));

		btnRefresh = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnRefresh.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_4.add(btnRefresh, "1, 1, fill, center");
		btnRefresh.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.btnRefresh.toolTipText")); //$NON-NLS-1$

		btnAdd = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnAdd.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_4.add(btnAdd, "1, 3, fill, fill");
		// duplicate
		btnDuplicate = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnDuplicate.text")); //$NON-NLS-1$ //$NON-NLS-2$

		panel_4.add(btnDuplicate, "1, 5, fill, fill");

		btnEdit = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnEdit.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_4.add(btnEdit, "1, 7, fill, center");

		btnDelete = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnDelete.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_4.add(btnDelete, "1, 9, fill, center");
		btnDelete.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				setLogColorAndActionType(FONT_TYPE.DELETE);
				setComponentEnable(true);

			}
		});

		btnSave = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnSave.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_4.add(btnSave, "1, 11, fill, center");

		btnCancel = new JButton(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnCancel.text")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_4.add(btnCancel, "1, 13, fill, top");
		btnCancel.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				setLogColorAndActionType(FONT_TYPE.NONE);
				setComponentEnable(false);
				// clear filter
				if (txtFilter.getText().length() > 0) {
					txtFilter.setText("");
					GetListToCombo("");
				}
			}
		});
		btnSave.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				saveAction();
			}

		});
		btnEdit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				setLogColorAndActionType(FONT_TYPE.EDIT);
				setComponentEnable(true);

			}
		});
		btnAdd.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				setLogColorAndActionType(FONT_TYPE.ADD);
				setComponentEnable(true);

			}
		});
		btnRefresh.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				GetListToCombo("");
			}
		});
		btnDuplicate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setLogColorAndActionType(FONT_TYPE.DUPLICATE);
				setComponentEnable(true);

			}
		});
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.addMouseWheelListener(new MouseWheelListener() {
			@Override
			public void mouseWheelMoved(MouseWheelEvent e) {
				if (e.isControlDown() && e.getWheelRotation() > 0) {
					btnSmall.doClick();
				} else if (e.isControlDown() && e.getWheelRotation() < 0) {
					btnBig.doClick();
				} else {
					scrollPane.requestFocus();
				}
			}
		});
		contentPane.add(scrollPane, "2, 4, 3, 1, fill, fill");
		scrollPane.setBorder(new TitledBorder(null, "Logs", TitledBorder.LEFT, TitledBorder.TOP, null, null));

		txtLog = new JTextArea();

		txtLog.setWrapStyleWord(true);
		txtLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
		scrollPane.setViewportView(txtLog);
		txtLog.setForeground(new Color(0, 191, 255));
		txtLog.setBackground(new Color(105, 105, 105));
		txtLog.setEditable(false);

		panel_1 = new JPanel();
		scrollPane.setColumnHeaderView(panel_1);
		panel_1.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));

		btnDefault = new JButton("");
		btnDefault.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.btnDefault.toolTipText")); //$NON-NLS-1$
		btnDefault.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				txtLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
			}
		});
		btnDefault.setPreferredSize(new Dimension(16, 16));
		btnDefault.setIconTextGap(0);
		btnDefault.setIcon(new ImageIcon(PageConfigManager.class.getResource("/resource/Zoom To Actual Size-16.png")));
		btnDefault.setBorderPainted(false);
		btnDefault.setContentAreaFilled(false);
		panel_1.add(btnDefault);

		btnBig = new JButton("");
		btnBig.setToolTipText(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnBig.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		btnBig.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int size = txtLog.getFont().getSize();
				if (size < 24) {
					txtLog.setFont(new Font("Monospaced", Font.PLAIN, ++size));
				} else {
					txtLog.setFont(new Font("Monospaced", Font.PLAIN, 24));
				}
			}
		});
		btnBig.setPreferredSize(new Dimension(16, 16));
		btnBig.setIconTextGap(0);
		btnBig.setIcon(new ImageIcon(PageConfigManager.class.getResource("/resource/Zoom In-16.png")));
		btnBig.setBorderPainted(false);
		btnBig.setContentAreaFilled(false);
		panel_1.add(btnBig);

		btnSmall = new JButton("");
		btnSmall.setToolTipText(
				ResourceBundle.getBundle("resource.text.messages").getString("PageConfigManager.btnSmall.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		btnSmall.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int size = txtLog.getFont().getSize();
				if (size > 6) {
					txtLog.setFont(new Font("Monospaced", Font.PLAIN, --size));
				} else {
					txtLog.setFont(new Font("Monospaced", Font.PLAIN, 3));
				}
			}
		});
		btnSmall.setPreferredSize(new Dimension(16, 16));
		btnSmall.setIconTextGap(0);
		btnSmall.setIcon(new ImageIcon(PageConfigManager.class.getResource("/resource/Zoom Out-16.png")));
		btnSmall.setBorderPainted(false);
		btnSmall.setContentAreaFilled(false);
		panel_1.add(btnSmall);

		btnClearLog = new JButton("");
		btnClearLog.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				txtLog.setText("");
			}
		});
		btnClearLog.setToolTipText(ResourceBundle.getBundle("resource.text.messages") //$NON-NLS-1$
				.getString("PageConfigManager.btnClearLog.toolTipText")); //$NON-NLS-1$
		btnClearLog.setIcon(new ImageIcon(PageConfigManager.class.getResource("/resource/Delete-16-hover.png")));
		btnClearLog.setPreferredSize(new Dimension(16, 16));
		btnClearLog.setIconTextGap(0);
		btnClearLog.setContentAreaFilled(false);
		btnClearLog.setBorderPainted(false);
		panel_1.add(btnClearLog);
	}

	void GetListToCombo(String filterChain) {

		cboPageConfigList.removeAllItems();
		if (filterChain.length() < 3) {
			for (PageConfig pageConfig : Config.getAllHostConfig()) {
				cboPageConfigList.addItem(pageConfig);
			}
		} else {
			for (PageConfig pageConfig : Config.getAllHostConfig()) {
				if (pageConfig.getPageCode().contains(filterChain)) {
					cboPageConfigList.addItem(pageConfig);
				}
			}
		}
		actionType = FONT_TYPE.NONE;
	}

	void getTestAllHtml() {
		txtLog.setText("");
		if (txtHost.getText() != "" && txtPagePattern.getText() != "") {
			try {
				URL u = new URL(txtHost.getText().trim());

				if (!txtCssTestAll.getText().equals("")) {

					Document doc = Jsoup.connect(u.toString())
							.userAgent(
									"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36")
							.timeout(10 * 1000).get();
					Elements testAll = doc.select(txtCssTestAll.getText().trim());

					if (testAll != null) {
						txtLog.setText("CHILD COUNT: " + (chkTestSelectAll.isSelected() == true ? testAll.size()
								: testAll.first().childNodeSize()));
						txtLog.append("\nHTML:\n\n" + (chkTestSelectAll.isSelected() == true ? testAll.toString()
								: testAll.first().toString()));

					}

				} else {
					JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.clickTestAllBefore"));
					return;
				}

			} catch (IOException e) {

				StringBuilder sb = new StringBuilder();
				sb.append(e.getMessage() + "\n");
				for (int i = 0; i < e.getStackTrace().length; i++) {
					sb.append(e.getStackTrace()[i] + "\n");
				}

				txtLog.append("Error:\n" + sb.toString()
						+ "\n\nLưu ý nếu lỗi 3xx(là do trang bị chuyển hướng)\nhoặc 4xx là do không đủ quyền\n"
						+ "Lỗi không đủ quyền là do trang đó chặn tools :)))");
				e.printStackTrace();
			}
		} else {
			JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.inputPattenAndHostFirst"));
		}
	}

	void getTestChapterContent() {
		txtLog.setText("");
		if (txtHost.getText() != "" && txtPagePattern.getText() != "") {
			try {
				if (txtListChapter.getText().trim() == "") {
					JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.inputDivListChapterFirst"));
					return;
				}
				// get listchapter if not press
				if (eDivListChapter == null) {
					btnTestListChapter.doClick();
				}
				txtLog.setText("");

				if (eDivListChapter != null) {
					String chapter = eDivListChapter.select("a").eq(0).attr("href").toString();
					int i = 1;
					while (chapter.contains("javascript:") && !chapter.startsWith("http://")) {
						chapter = eDivListChapter.select("a").eq(i).attr("href").toString();
						i++;
					}
					Document docChapter = Jsoup.connect(chapter)
							.userAgent(
									"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36")
							.timeout(10 * 1000).get();

					txtLog.setText("Text: " + docChapter.select(txtChapterContent.getText().trim()).text());
					txtLog.append("\n\n\n--------------------------------\nContent: "
							+ docChapter.select(txtChapterContent.getText().trim()).toString());
				} else {
					txtLog.append(Messages.getGlobalString("log.notFoundChapterPlsClickTestAll") + "\n");
				}

			} catch (IOException e) {

				StringBuilder sb = new StringBuilder();
				sb.append(e.getMessage() + "\n");
				for (int i = 0; i < e.getStackTrace().length; i++) {
					sb.append(e.getStackTrace()[i] + "\n");
				}

				txtLog.append("Error:\n" + sb.toString()
						+ "\n\nLưu ý nếu lỗi 3xx(là do trang bị chuyển hướng)\nhoặc 4xx là do không đủ quyền\n"
						+ "Lỗi không đủ quyền là do trang đó chặn tools :)))");
				e.printStackTrace();
			}
		} else {
			JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.inputPattenAndHostFirst"));
		}
	}

	void getTestChapterTitle() {
		if (txtHost.getText() != "" && txtPagePattern.getText() != "") {
			try {
				if (txtListChapter.getText().trim() == "") {
					JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.inputDivListChapterFirst"));
					return;
				}
				// get listchapter if not press
				if (eDivListChapter == null) {
					btnTestListChapter.doClick();
				}
				txtLog.setText("");

				if (eDivListChapter != null) {
					String chapter = eDivListChapter.select("a").eq(0).attr("href").toString();
					int i = 1;
					while (chapter.contains("javascript:") && !chapter.startsWith("http://")) {
						chapter = eDivListChapter.select("a").eq(i).attr("href").toString();
						i++;
					}

					Document docChapter = Jsoup.connect(chapter)
							.userAgent(
									"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36")
							.timeout(10 * 1000).get();

					txtLog.setText("Title: " + docChapter.select(txtChapterTitle.getText().trim()).text());
					txtLog.append("\n\n\n--------------------------------\nContent:\n"
							+ docChapter.select(txtChapterTitle.getText().trim()).toString());
				} else {
					txtLog.append(Messages.getGlobalString("log.notFoundChapterPlsClickTestAll") + "\n");
				}

			} catch (IOException e) {

				StringBuilder sb = new StringBuilder();
				sb.append(e.getMessage() + "\n");
				for (int i = 0; i < e.getStackTrace().length; i++) {
					sb.append(e.getStackTrace()[i] + "\n");
				}

				txtLog.append("Error:\n" + sb.toString()
						+ "\n\nLưu ý nếu lỗi 3xx(là do trang bị chuyển hướng)\nhoặc 4xx là do không đủ quyền\n"
						+ "Lỗi không đủ quyền là do trang đó chặn tools :)))");
				e.printStackTrace();
			}
		} else {
			JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.inputPattenAndHostFirst"));
		}
	}

	void getTestDivListChapter() {
		txtLog.setText("");

		if (txtHost.getText() != "" && txtPagePattern.getText() != "") {
			try {
				Document doc = Jsoup.connect(txtHost.getText())
						.userAgent(
								"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36")
						.timeout(30 * 1000).get();

				eDivListChapter = null;
				if (chkForumType.isSelected()) {
					eDivListChapter = GetHtmlCsMix.getTotalPageOfForum(doc, txtHost.getText(), txtListChapter.getText(),
							txtPagePattern.getText(), new JLabel(), txtLog);

				} else if (txtListChapter.getText().trim().contains("{")) {

					String cssQueryGetListChapter = txtListChapter.getText().replaceAll("\\$([\\w\\d\\\\W\\D=\\&\\;])*",
							"");

					cssQueryGetListChapter = cssQueryGetListChapter.substring(0, cssQueryGetListChapter.indexOf("{"));

					ArrayList<String> arr = GetHtmlCss.getSpecialStringFromQuery(txtListChapter.getText());

					eDivListChapter = GetHtmlCss.getListTagAUrlSpecialCssQuery(doc, cssQueryGetListChapter, arr);
				} else if (txtListChapter.getText().trim().contains(";")) {
					eDivListChapter = doc.select(txtListChapter.getText().trim().split(";")[0]).first();
				} else {
					eDivListChapter = doc.select(txtListChapter.getText().trim()).first();
				}

				URL u = new URL(txtHost.getText().trim());

				Thread t = new Thread(new Runnable() {
					@Override
					public void run() {
						txtLog.setText(String.format(Messages.getGlobalString("txtLog.totalChapter"),
								eDivListChapter.children().size()));

						txtLog.append(String.format(Messages.getGlobalString("txtLog.listChapterLink")));
						// spect host
						String patterHost = UrlHandler.getHostFromPattern(txtListChapter.getText(), txtHost.getText());
						String newLink = "";
						for (int i = 0; i < eDivListChapter.children().size(); i++) {
							if (!eDivListChapter.select("a").eq(i).attr("href").contains("javascript:")) {
								if (chckbxngPathIsAbsoluted.isSelected()) {
									newLink = UrlHandler
											.normalizeHost(eDivListChapter.select("a").eq(i).attr("href").toString());
									txtLog.append(newLink + "\n");
									eDivListChapter.select("a").eq(i).attr("href", newLink);
								} else {

									if (txtListChapter.getText().contains(";")) {
										if (i == 0) {
											patterHost = UrlHandler.getHostFromPattern(txtListChapter.getText(),
													txtHost.getText());
										}

										newLink = UrlHandler.normalizeHostAndPath(patterHost,
												eDivListChapter.select("a").eq(i).attr("href"));
									} else {
										newLink = UrlHandler.normalizeHostAndPath(u.getHost(),
												eDivListChapter.select("a").eq(i).attr("href"));
									}
									eDivListChapter.select("a").eq(i).attr("href", newLink);
									txtLog.append(newLink + "\n");
								}
							}

							txtLog.getScrollableTracksViewportHeight();
						}

					}
				});

				t.start();

			} catch (IOException e) {

				StringBuilder sb = new StringBuilder();
				sb.append(e.getMessage() + "\n");
				for (int i = 0; i < e.getStackTrace().length; i++) {
					sb.append(e.getStackTrace()[i] + "\n");
				}

				txtLog.append("Error:\n" + sb.toString()
						+ "\n\nLưu ý nếu lỗi 3xx(là do trang bị chuyển hướng)\nhoặc 4xx là do không đủ quyền\n"
						+ "Lỗi không đủ quyền là do trang đó chặn tools :)))");
				e.printStackTrace();
			}
		} else {
			JOptionPane.showMessageDialog(null, Messages.getGlobalString("warning.inputPattenAndHostFirst"));
		}

	}

	/**
	 * btnSave Event handler
	 */
	protected void saveAction() {
		PageConfig p;
		URL u = null;
		try {
			u = new URL(txtHost.getText().trim().toLowerCase());

			switch (actionType) {
			case ADD:
			case DUPLICATE:
				p = new PageConfig();
				if (!chckboxUseForManualGET.isSelected()) {
					p.setPageCode(u.getHost().toString().toLowerCase());
					p.setUrlPageTest(u.toString().toLowerCase());
					p.setPagingPattern(txtPagePattern.getText().trim().toLowerCase());
				} else {
					try {
						p.setPageCode(u.getHost().toString().toLowerCase());
						p.setUrlPageTest(u.toString().toLowerCase());
						p.setPagingPattern("");
					} catch (Exception e1) {

						e1.printStackTrace();
					}
				}

				p.setCssQueryGetListChapter(txtListChapter.getText());
				p.setCssQueryGetChapterTitle(txtChapterTitle.getText().trim());
				p.setCssQueryGetChapterContent(txtChapterContent.getText().trim());
				p.setOverMaxSizePageCountState(
						(Enumeration.OverMaxSizePageCountState) cboPageStateWhenOver.getSelectedItem());
				p.setIsChapterLinkAsolute(chckbxngPathIsAbsoluted.isSelected());
				p.setIsManualGet(chckboxUseForManualGET.isSelected());
				p.setIsEnableChapterSign(chckbxEnableChapterSign.isSelected());
				p.setIsRevertChapterList(chckbxRevertListChapter.isSelected());
				p.setCssFilter(txtCssRemoveContent.getText());
				p.setTextGuide(txtGuide.getText());
				p.setScriptJS(txtScript.getText());
				p.setIsForumType(chkForumType.isSelected());
				p.setIsVietNameseHost(chkIsVietNamHost.isSelected());
				p.setIsUseJsoupGet(chkIsUseJsoupGet.isSelected());

				if (Config.isSupportHost(p.getPageCode()) != 0) {
					JOptionPane.showMessageDialog(null, String.format(
							Messages.getGlobalString("notify.hostAlreadyExistTryEditFunction"), p.getPageCode()));
					return;
				} else {
					Config.addHost(p);
					txtLog.append(String.format(Messages.getGlobalString("log.addedHost"), p.getPageCode()));
				}

				break;
			case EDIT:
				p = new PageConfig();
				if (!chckboxUseForManualGET.isSelected()) {
					p.setPageCode(u.getHost().toString().toLowerCase());
					p.setUrlPageTest(u.toString().toLowerCase());
					p.setPagingPattern(txtPagePattern.getText().trim().toLowerCase());
				} else {
					try {
						p.setPageCode(u.getHost().toString().toLowerCase());
						p.setUrlPageTest(u.toString().toLowerCase());
						p.setPagingPattern("");
					} catch (Exception e1) {

						e1.printStackTrace();
					}
				}
				p.setCssQueryGetListChapter(txtListChapter.getText());
				p.setCssQueryGetChapterTitle(txtChapterTitle.getText().trim());
				p.setCssQueryGetChapterContent(txtChapterContent.getText().trim());
				p.setOverMaxSizePageCountState(
						(Enumeration.OverMaxSizePageCountState) cboPageStateWhenOver.getSelectedItem());
				p.setIsChapterLinkAsolute(chckbxngPathIsAbsoluted.isSelected());
				p.setIsManualGet(chckboxUseForManualGET.isSelected());
				p.setIsEnableChapterSign(chckbxEnableChapterSign.isSelected());
				p.setIsRevertChapterList(chckbxRevertListChapter.isSelected());
				p.setCssFilter(txtCssRemoveContent.getText());
				p.setTextGuide(txtGuide.getText());
				p.setIsForumType(chkForumType.isSelected());
				p.setIsVietNameseHost(chkIsVietNamHost.isSelected());
				p.setIsUseJsoupGet(chkIsUseJsoupGet.isSelected());
				p.setScriptJS(txtScript.getText());

				Config.editHost((PageConfig) cboPageConfigList.getSelectedItem(), p);
				txtLog.append(Messages.getGlobalString("log.editedHost") + p.getPageCode());
				break;
			case DELETE:
				p = new PageConfig(u.getHost().toLowerCase());
				if (JOptionPane.showConfirmDialog(null,
						String.format(Messages.getGlobalString("question.confirmDelete"), u.getHost()),
						Messages.getGlobalString("title.delete"), JOptionPane.YES_NO_CANCEL_OPTION,
						JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION) {
					Config.deleteHostByPageCode(p.getPageCode());
					txtLog.append(String.format(Messages.getGlobalString("log.deletedHost"), p.getPageCode()));
				}
				break;
			default:
				break;
			}
		} catch (

		MalformedURLException e1) {
			e1.printStackTrace();
		}

		setLogColorAndActionType(FONT_TYPE.NONE);
		setComponentEnable(false);
		GetListToCombo("");
		// clear filter
		txtFilter.setText("");
		// update GetHtml Frame
		Main.window.getListToCombo("");
		Main.window.updateHostCount();

	}

	void setComponentEnable(Boolean b) {
		// reset tabpanel state to default tab 0
		if (!b) {
			tabbedPane.setSelectedIndex(0);
		}
		// clean control
		chckboxUseForManualGET.setSelected(false);
		chckbxEnableChapterSign.setSelected(false);
		chckbxRevertListChapter.setSelected(false);
		chkTestSelectAll.setSelected(false);
		chkForumType.setSelected(false);
		chkIsUseJsoupGet.setSelected(false);
		chkIsVietNamHost.setSelected(false);

		txtChapterContent.setText("");
		txtChapterTitle.setText("");
		txtHost.setText("");
		txtListChapter.setText("");
		txtPagePattern.setText("");
		txtCssRemoveContent.setText("");
		txtGuide.setText("");
		txtCssTestAll.setText("");
		txtScript.setText("");

		// button
		btnEdit.setEnabled(!b);
		btnDelete.setEnabled(!b);
		btnAdd.setEnabled(!b);
		btnRefresh.setEnabled(!b);
		btnDuplicate.setEnabled(!b);
		cboPageConfigList.setEnabled(!b);
		txtFilter.setEnabled(!b);

		btnCancel.setVisible(b);
		btnSave.setVisible(b);

		// control for edit
		chckboxUseForManualGET.setEnabled(b);
		chckbxngPathIsAbsoluted.setEnabled(b);
		chckbxEnableChapterSign.setEnabled(b);
		chckbxRevertListChapter.setEnabled(b);
		chkTestSelectAll.setEnabled(b);
		chkForumType.setEnabled(b);
		chkIsUseJsoupGet.setEnabled(b);
		chkIsVietNamHost.setEnabled(b);

		txtChapterContent.setEnabled(b);
		txtChapterTitle.setEnabled(b);
		txtHost.setEnabled(b);
		txtListChapter.setEnabled(b);
		txtPagePattern.setEnabled(b);
		txtGuide.setEnabled(b);
		txtScript.setEnabled(b);
		txtCssRemoveContent.setEnabled(b);
		txtCssTestAll.setEnabled(b);
		tabbedPane.setEnabled(b);

		btnTestChapterContent.setEnabled(b);
		btnTestChapterTitle.setEnabled(b);
		btnTestListChapter.setEnabled(b);
		btnTestAll.setEnabled(b);

		cboPageStateWhenOver.setEnabled(b);

		PageConfig p = (PageConfig) cboPageConfigList.getSelectedItem();
		switch (actionType) {
		case ADD:
			txtLog.append(Messages.getGlobalString("log.addNewHost"));
			txtCssRemoveContent.setText("[style];form;button;script;");

			txtHost.requestFocus();
			break;
		case EDIT:
		case DUPLICATE:
			String logMessage = String.format(Messages.getGlobalString("log.edittingHost"), p.getPageCode());
			if (actionType == FONT_TYPE.DUPLICATE) {
				logMessage = String.format(Messages.getGlobalString("log.duplicateHost"), p.getPageCode());
			}
			txtLog.append(logMessage);
			txtChapterContent.setText(p.getCssQueryGetChapterContent());
			txtChapterTitle.setText(p.getCssQueryGetChapterTitle());
			txtHost.setText(p.getUrlPageTest());
			txtListChapter.setText(p.getCssQueryGetListChapter());
			txtPagePattern.setText(p.getPagingPattern());
			txtCssRemoveContent.setText(p.getCssFilter());
			txtGuide.setText(p.getTextGuide());
			txtScript.setText(p.getScriptJS());
			cboPageStateWhenOver.setSelectedItem(p.getOverMaxSizePageCountState());
			chckbxngPathIsAbsoluted.setSelected(p.getIsChapterLinkAsolute());
			chckboxUseForManualGET.setSelected(p.getIsManualGet());
			chckbxEnableChapterSign.setSelected(p.getIsEnableChapterSign());
			chckbxRevertListChapter.setSelected(p.getIsRevertChapterList());
			chkForumType.setSelected(p.getIsForumType());
			chkIsUseJsoupGet.setSelected(p.getIsUseJsoupGet());
			chkIsVietNamHost.setSelected(p.getIsVietNameseHost());

			txtListChapter.requestFocus();
			break;
		case DELETE:
			txtChapterContent.setText(p.getCssQueryGetChapterContent());
			txtChapterTitle.setText(p.getCssQueryGetChapterTitle());
			txtHost.setText(p.getUrlPageTest());
			txtListChapter.setText(p.getCssQueryGetListChapter());
			txtCssRemoveContent.setText(p.getCssFilter());
			txtGuide.setText(p.getTextGuide());
			txtScript.setText(p.getScriptJS());
			txtPagePattern.setText(p.getPagingPattern());
			cboPageStateWhenOver.setSelectedItem(p.getOverMaxSizePageCountState());
			chckbxngPathIsAbsoluted.setSelected(p.getIsChapterLinkAsolute());
			chckbxEnableChapterSign.setSelected(p.getIsEnableChapterSign());
			chckbxRevertListChapter.setSelected(p.getIsRevertChapterList());
			chkForumType.setSelected(p.getIsForumType());
			chkIsUseJsoupGet.setSelected(p.getIsUseJsoupGet());
			chkIsVietNamHost.setSelected(p.getIsVietNameseHost());

			txtLog.append(String.format(Messages.getGlobalString("log.prepareDeleteHost"), p.getPageCode()));
			break;

		default:
			break;
		}
	}

	/**
	 * set log color and action
	 * 
	 * @param font
	 */
	void setLogColorAndActionType(FONT_TYPE font) {
		switch (font) {
		case NORMAL:
			txtLog.setForeground(Color.WHITE);
		case ADD:
			txtLog.setForeground(Color.GREEN);
			break;
		case DELETE:
			txtLog.setForeground(Color.RED);
			break;
		case EDIT:
			txtLog.setForeground(Color.ORANGE);
			break;
		case DUPLICATE:
			txtLog.setForeground(Color.GREEN);
			break;
		default:
			break;
		}
		txtLog.setText("");
		actionType = font;
	}
}
