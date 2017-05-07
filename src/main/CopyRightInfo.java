package main;

import java.awt.Component;
import java.awt.EventQueue;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EtchedBorder;

import org.eclipse.wb.swing.FocusTraversalOnArray;

import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;

import mkgethtml.Config;
import mkgethtml.Enumeration.EnumConfigKey;
import utils.CommonValue;

public class CopyRightInfo extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4908021877809214828L;
	private JPanel contentPane;
	private JTextField txtEbookCreator;
	private JTextField txtConverter;
	private JTextField txtSource;
	private JTextPane txtInfo;
	public String ebookInfo;
	private JTextField txtAuthor;
	private JTextField txtName;
	private JTextField txtStatus;
	private JButton btnDownloadInit;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CopyRightInfo frame = new CopyRightInfo();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CopyRightInfo() {
		init();
	}

	public CopyRightInfo(JButton btnDownload) {
		init();
		btnDownloadInit = btnDownload;
		this.ebookInfo = "";
	}

	void init() {
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		Locale.setDefault(new Locale(Config.get(EnumConfigKey.LANGUAGE).toString()));
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent arg0) {

				txtEbookCreator.setText(Config.get(EnumConfigKey.EBOOKCREATOR).toString());
				txtConverter.setText(Config.get(EnumConfigKey.CONVERTER).toString());
				txtSource.setText(Config.get(EnumConfigKey.SOURCE).toString());
				txtAuthor.setText(Config.get(EnumConfigKey.AUTHOR).toString());
				txtName.setText(Config.get(EnumConfigKey.EBOOKNAME).toString());
				txtStatus.setText(Config.get(EnumConfigKey.STATUS).toString());
				txtInfo.setText(Config.get(EnumConfigKey.INFO).toString());

				txtEbookCreator.setFocusable(true);
			}
		});
		setTitle(ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.this.title")); //$NON-NLS-1$ //$NON-NLS-2$
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 487, 349);
		contentPane = new JPanel();
		contentPane.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		setContentPane(contentPane);

		JScrollPane scrollPane = new JScrollPane();

		JLabel lblEbookCreator = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblEbookCreator.text")); //$NON-NLS-1$ //$NON-NLS-2$

		JLabel lblConverter = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblConverter.text")); //$NON-NLS-1$ //$NON-NLS-2$

		JLabel lblSource = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblSource.text")); //$NON-NLS-1$ //$NON-NLS-2$

		txtEbookCreator = new JTextField();
		txtEbookCreator.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent arg0) {
				txtEbookCreator.selectAll();
			}
		});
		txtEbookCreator.setColumns(10);

		txtConverter = new JTextField();
		txtConverter.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtConverter.selectAll();
			}
		});
		txtConverter.setColumns(10);

		txtSource = new JTextField();
		txtSource.setColumns(10);
		txtSource.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtSource.selectAll();
			}
		});

		JButton btnDownload = new JButton(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.btnDownload.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnDownload.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				ebookInfo = CommonValue.getEbookInfoOpen();

				if (!txtEbookCreator.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookCreatorHTML(txtEbookCreator.getText());
				}
				if (!txtConverter.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookConverterHTML(txtConverter.getText());
				}
				if (!txtSource.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookSourceHTML(txtSource.getText());
				}
				if (!txtAuthor.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookAuthorHTML(txtAuthor.getText());
				}
				if (!txtName.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookStoryNameHTML(txtName.getText());
				}
				if (!txtStatus.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookStatusHTML(txtStatus.getText());
				}
				if (!txtInfo.getText().isEmpty()) {
					ebookInfo += CommonValue.getEbookDescriptionHTML(txtInfo.getText());
				}

				ebookInfo += CommonValue.getEbookInfoClose();
				setVisible(false);
				btnDownloadInit.doClick();
			}
		});

		JButton btnSave = new JButton(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.btnSave.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Config.put(EnumConfigKey.EBOOKCREATOR,txtEbookCreator.getText());
				Config.put(EnumConfigKey.CONVERTER,txtConverter.getText());
				Config.put(EnumConfigKey.SOURCE,txtSource.getText());
				Config.put(EnumConfigKey.AUTHOR,txtAuthor.getText());
				Config.put(EnumConfigKey.EBOOKNAME,txtName.getText());
				Config.put(EnumConfigKey.STATUS,txtStatus.getText());
				Config.put(EnumConfigKey.INFO,txtInfo.getText());
				Config.saveConfig();

				btnDownload.doClick();
			}
		});

		JLabel lblIntro = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblIntro.text")); //$NON-NLS-1$ //$NON-NLS-2$

		JLabel lblAuthor = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblAuthor.text")); //$NON-NLS-1$ //$NON-NLS-2$

		JLabel lblName = new JLabel(ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblName.text")); //$NON-NLS-1$ //$NON-NLS-2$

		JLabel lblStatus = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblStatus.text")); //$NON-NLS-1$ //$NON-NLS-2$

		txtAuthor = new JTextField();
		txtAuthor.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtAuthor.selectAll();
			}
		});
		txtAuthor.setText("");
		txtAuthor.setColumns(10);

		txtName = new JTextField();
		txtName.setText("");
		txtName.setColumns(10);
		txtName.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtAuthor.selectAll();
			}
		});

		txtStatus = new JTextField();
		txtStatus.setText("");
		txtStatus.setColumns(10);
		txtStatus.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtStatus.selectAll();
			}
		});

		JLabel lblcanBeHtml = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.lblcanBeHtml.text")); //$NON-NLS-1$ //$NON-NLS-2$
		lblcanBeHtml.setForeground(SystemColor.textHighlight);

		txtInfo = new JTextPane();
		txtInfo.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				txtInfo.selectAll();
			}
		});

		scrollPane.setViewportView(txtInfo);
		contentPane.setLayout(new FormLayout(
				new ColumnSpec[] { ColumnSpec.decode("2dlu"), ColumnSpec.decode("79px"), ColumnSpec.decode("2dlu"),
						ColumnSpec.decode("238px:grow"), ColumnSpec.decode("2dlu"), ColumnSpec.decode("135px"), },
				new RowSpec[] { FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("20px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("20px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("20px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("20px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("14px"), RowSpec.decode("70px"),
						RowSpec.decode("57px:grow"), FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("14px"), }));

		JButton btnClean = new JButton(
				ResourceBundle.getBundle("main.messages").getString("CopyRightInfo.btnClean.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnClean.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtConverter.setText("");
				txtSource.setText("");
				txtInfo.setText("");
				txtAuthor.setText("");
				txtName.setText("");
				txtStatus.setText("");

			}
		});
		contentPane.add(btnClean, "6, 6, fill, bottom");
		setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[] { txtEbookCreator, txtConverter, txtSource,
				txtAuthor, txtName, txtStatus, txtInfo, btnDownload, btnSave, btnClean }));
		contentPane.add(lblcanBeHtml, "2, 18, 3, 1, left, top");
		contentPane.add(lblEbookCreator, "2, 2, right, center");
		contentPane.add(lblConverter, "2, 4, right, center");
		contentPane.add(lblSource, "2, 6, right, center");
		contentPane.add(lblAuthor, "2, 8, right, center");
		contentPane.add(lblStatus, "2, 12, right, center");
		contentPane.add(lblName, "2, 10, right, center");
		contentPane.add(lblIntro, "2, 14, right, top");
		contentPane.add(scrollPane, "4, 14, 1, 3, fill, fill");
		contentPane.add(txtStatus, "4, 12, fill, top");
		contentPane.add(txtName, "4, 10, fill, top");
		contentPane.add(txtAuthor, "4, 8, fill, top");
		contentPane.add(txtSource, "4, 6, fill, top");
		contentPane.add(txtConverter, "4, 4, fill, center");
		contentPane.add(txtEbookCreator, "4, 2, fill, center");
		contentPane.add(btnDownload, "6, 2, fill, top");
		contentPane.add(btnSave, "6, 4, fill, top");
	}
}
