package main;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.Insets;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.AbstractAction;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.UndoableEditEvent;
import javax.swing.event.UndoableEditListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.Document;
import javax.swing.undo.CannotRedoException;
import javax.swing.undo.CannotUndoException;
import javax.swing.undo.UndoManager;

import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;

import mkgethtml.Config;
import mkgethtml.Enumeration.EnumConfigKey;
import models.PageConfig;
import thread.TManual;

public class ManualGetUI extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JProgressBar progressBar = new JProgressBar();
	JButton btnDownload = new JButton(
			ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnDownload.text")); //$NON-NLS-1$ //$NON-NLS-2$
	JButton btnCancel = new JButton(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnCancel.text")); //$NON-NLS-1$ //$NON-NLS-2$
	JLabel lblStatus = new JLabel(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.lblNone.text")); //$NON-NLS-1$ //$NON-NLS-2$
	JTextArea txtInput;
	JTextArea txtLog;
	JComboBox<PageConfig> comboBox;
	JButton btnResume;
	TManual threadMannualGet;
	JPopupMenu popupMenu;
	JButton btnHelp;
	PageConfig p;
	JCheckBox chckbxDownloadWithSelected;
	CopyRightInfo cri;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManualGetUI frame = new ManualGetUI();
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
	public ManualGetUI() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent arg0) {
				if (!btnDownload.isEnabled()) {
					int confirm = JOptionPane.showOptionDialog(null, "Đang tải, có muốn thoát", "Đang tải",
							JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[] { "Yes", "No" },
							"No");
					if (confirm == JOptionPane.YES_OPTION) {
						threadMannualGet.cancel();
						arg0.getWindow().dispose();
					}

				} else {
					arg0.getWindow().dispose();
				}
			}
		});
		initlize();
	}

	public ManualGetUI(String pageCode) {
		initlize();
		PageConfig check = new PageConfig(pageCode.toLowerCase().trim());
		int size = comboBox.getItemCount();
		for (int i = 0; i < size; i++) {
			if (comboBox.getItemAt(i).equals(check)) {
				comboBox.setSelectedIndex(i);
				break;
			}
		}
	}

	void initlize() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					popupMenu.show(e.getComponent(), e.getX(), e.getY());
				}
			}
		});
		Locale.setDefault(new Locale(Config.get(EnumConfigKey.LANGUAGE).toString()));

		setIconImage(Toolkit.getDefaultToolkit().getImage(ManualGetUI.class.getResource("/resource/box-16.png")));
		setTitle(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.this.title")); //$NON-NLS-1$ //$NON-NLS-2$
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}

		setBounds(100, 100, 691, 522);

		popupMenu = new JPopupMenu();
		addPopup(this, popupMenu);

		JMenuItem mntmPasteHtml = new JMenuItem(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.mntmPasteHtml.text")); //$NON-NLS-1$ //$NON-NLS-2$
		mntmPasteHtml.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {

					txtInput.setText(Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor)
							.toString());
				} catch (HeadlessException | UnsupportedFlavorException | IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		mntmPasteHtml.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Paste-16.png")));
		popupMenu.add(mntmPasteHtml);

		JMenuItem mntmDownload = new JMenuItem(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.mntmDownload.text")); //$NON-NLS-1$ //$NON-NLS-2$
		mntmDownload.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnDownload.doClick();
			}
		});

		JSeparator separator = new JSeparator();
		popupMenu.add(separator);
		mntmDownload.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Down-16.png")));
		popupMenu.add(mntmDownload);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null,
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.panel.borderTitle"), //$NON-NLS-1$ //$NON-NLS-2$
				TitledBorder.LEADING, TitledBorder.TOP, null, null));

		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null,
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.panel_1.borderTitle"),
				TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_1.setLayout(new GridLayout(0, 1, 0, 0));

		JScrollPane scrollPane = new JScrollPane();
		panel_1.add(scrollPane);

		txtLog = new JTextArea();
		txtLog.setFont(new Font("SansSerif", Font.PLAIN, 11));
		txtLog.setEditable(false);
		txtLog.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
		txtLog.setBackground(Color.GRAY);
		txtLog.setForeground(new Color(0, 255, 0));
		txtLog.setLineWrap(true);
		scrollPane.setViewportView(txtLog);
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addComponent(panel, GroupLayout.DEFAULT_SIZE, 665, Short.MAX_VALUE)
				.addComponent(panel_1, GroupLayout.DEFAULT_SIZE, 665, Short.MAX_VALUE));
		gl_contentPane.setVerticalGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_contentPane.createSequentialGroup()
						.addComponent(panel, GroupLayout.DEFAULT_SIZE, 382, Short.MAX_VALUE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(panel_1, GroupLayout.PREFERRED_SIZE, 137, GroupLayout.PREFERRED_SIZE)));

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1
				.setBorder(new TitledBorder(null, "HTML (CTRL+V)", TitledBorder.LEFT, TitledBorder.TOP, null, null));

		comboBox = new JComboBox<PageConfig>();
		comboBox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				p = (PageConfig) comboBox.getSelectedItem();
				btnHelp.setText(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnHelp.text") + "\""
						+ p.getPageCode() + "\"");
			}
		});

		JLabel lblHost = new JLabel(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.lblHost.text")); //$NON-NLS-1$ //$NON-NLS-2$

		btnResume = new JButton(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnResumeretry.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnResume.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				threadMannualGet.start();
				btnResume.setEnabled(false);
			}
		});
		btnResume.setEnabled(false);

		btnHelp = new JButton(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnHelp.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnHelp.setHorizontalAlignment(SwingConstants.LEFT);
		btnHelp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				JOptionPane.showMessageDialog(null, p.getTextGuide(),
						ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnHelp.text")
								+ p.getPageCode(),
						JOptionPane.INFORMATION_MESSAGE);
			}
		});
		btnHelp.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/help-desk-icon.png")));
		btnHelp.setBorder(null);
		btnHelp.setContentAreaFilled(false);

		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"),
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.panel_2.borderTitle"),
				TitledBorder.LEFT, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel_2.setLayout(new GridLayout(2, 2, 0, 0));

		chckbxDownloadWithSelected = new JCheckBox(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.chckbxDownloadWithSelected.text"));
		chckbxDownloadWithSelected.setToolTipText(ResourceBundle.getBundle("main.messages") //$NON-NLS-1$
				.getString("ManualGetUI.chckbxDownloadWithSelected.toolTipText")); //$NON-NLS-1$
		panel_2.add(chckbxDownloadWithSelected);

		JCheckBox chckbxAddEbookInfo = new JCheckBox(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.chckbxAddebookinfo.text")); //$NON-NLS-1$ //$NON-NLS-2$
		chckbxAddEbookInfo.setToolTipText(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.chckbxAddEbookInfo.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		chckbxAddEbookInfo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (txtInput.getText().trim().equals("")) {
					JOptionPane.showMessageDialog(null, "Nhập nội dung HTML trước");
					txtInput.requestFocus();
				} else if (chckbxAddEbookInfo.isSelected()) {
					cri = new CopyRightInfo(btnDownload);
					cri.setVisible(true);
				}
				chckbxAddEbookInfo.setSelected(false);
			}
		});
		panel_2.add(chckbxAddEbookInfo);
		chckbxAddEbookInfo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent arg0) {
				if (arg0.isPopupTrigger()) {
					popupMenu.show(arg0.getComponent(), arg0.getX(), arg0.getY());
				}
			}
		});
		chckbxDownloadWithSelected.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					popupMenu.show(e.getComponent(), e.getX(), e.getY());
				}
			}
		});
		btnDownload.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (txtInput.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Hãy nhập nội dung trang HTML");
					return;
				}
				JFileChooser jfc = new JFileChooser();
				FileNameExtensionFilter filter = new FileNameExtensionFilter("Tệp tin HTML (*.html,*.htm)", "htm",
						"html");
				jfc.setDialogTitle("Chọn đường dẫn lưu tệp tin.");
				jfc.setCurrentDirectory(File.listRoots()[1]);
				String defaultFileName = "";
				if (txtInput.getText().contains("<title>")) {
					int i1 = txtInput.getText().indexOf("<title>");
					int i2 = txtInput.getText().indexOf("</title>");
					defaultFileName = txtInput.getText().substring(i1 + 7, i2);
					defaultFileName = defaultFileName.replaceAll("[\\|\\\\\\/\\;\\:\\\"\\*\\<\\>\\?]+", " ");
				}
				if (defaultFileName != "")
					jfc.setSelectedFile(new File(File.listRoots()[1] + File.separator + defaultFileName));
				jfc.setFileFilter(filter);

				if (jfc.showSaveDialog(null) != JFileChooser.APPROVE_OPTION)
					return;
				String fileName = jfc.getSelectedFile().getPath();
				if (!fileName.toLowerCase().contains(".html"))
					fileName += ".html";
				txtLog.setText("");

				// Download Options
				// Download Range
				if (chckbxDownloadWithSelected.isSelected()) {
					DownloadRange.visiable = true;
					chckbxDownloadWithSelected.setSelected(false);
				}

				threadMannualGet = new TManual(btnCancel, btnDownload, btnResume, txtInput.getText(), fileName,
						lblStatus, txtLog, progressBar, (PageConfig) comboBox.getSelectedItem(),
						cri != null ? cri.ebookInfo : "");

				threadMannualGet.start();
			}
		});
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				threadMannualGet.cancel();
				btnResume.setEnabled(true);
			}
		});

		txtInput = new JTextArea();
		txtInput.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					popupMenu.show(e.getComponent(), e.getX(), e.getY());
				}
			}
		});
		txtInput.setWrapStyleWord(true);
		txtInput.setLineWrap(true);
		txtInput.setFont(new Font("SansSerif", Font.PLAIN, 11));
		txtInput.setBackground(Color.WHITE);
		txtInput.setForeground(SystemColor.textHighlight);

		// Undo,Redo
		final UndoManager undo = new UndoManager();
		Document doc = txtInput.getDocument();
		doc.addUndoableEditListener(new UndoableEditListener() {
			public void undoableEditHappened(UndoableEditEvent evt) {
				undo.addEdit(evt.getEdit());
			}
		});

		txtInput.getActionMap().put("Undo", new AbstractAction("Undo") {
			private static final long serialVersionUID = 1L;

			public void actionPerformed(ActionEvent evt) {
				try {
					if (undo.canUndo()) {
						undo.undo();
					}
				} catch (CannotUndoException e) {
				}
			}
		});

		txtInput.getInputMap().put(KeyStroke.getKeyStroke("control Z"), "Undo");

		txtInput.getActionMap().put("Redo", new AbstractAction("Redo") {

			private static final long serialVersionUID = 1L;

			public void actionPerformed(ActionEvent evt) {
				try {
					if (undo.canRedo()) {
						undo.redo();
					}
				} catch (CannotRedoException e) {
				}
			}
		});

		txtInput.getInputMap().put(KeyStroke.getKeyStroke("control R"), "Redo");

		scrollPane_1.setViewportView(txtInput);

		JPanel panel_5 = new JPanel();
		FlowLayout flowLayout_1 = (FlowLayout) panel_5.getLayout();
		flowLayout_1.setAlignment(FlowLayout.LEFT);
		flowLayout_1.setVgap(1);
		flowLayout_1.setHgap(1);
		scrollPane_1.setColumnHeaderView(panel_5);

		JButton btnSearchReplace = new JButton(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnSearchReplace.text"));
		btnSearchReplace.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FindAndReplace far = new FindAndReplace(txtInput);
				far.setVisible(true);
			}
		});
		btnSearchReplace.setToolTipText(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnSearchReplace.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		btnSearchReplace.setBorderPainted(false);
		btnSearchReplace.setMargin(new Insets(1, 1, 1, 1));
		btnSearchReplace.setContentAreaFilled(false);
		btnSearchReplace.setActionCommand(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnSearchReplace.actionCommand")); //$NON-NLS-1$ //$NON-NLS-2$
		btnSearchReplace.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Find and Replace-16.png")));
		panel_5.add(btnSearchReplace);

		JButton btnUndo = new JButton(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnUndo.text_1")); //$NON-NLS-1$ //$NON-NLS-2$
		btnUndo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (undo.canUndo())
					undo.undo();
			}
		});
		btnUndo.setMargin(new Insets(1, 1, 1, 1));
		btnUndo.setContentAreaFilled(false);
		btnUndo.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Undo-16.png")));
		btnUndo.setToolTipText(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnUndo.toolTipText_1")); //$NON-NLS-1$ //$NON-NLS-2$
		panel_5.add(btnUndo);

		JButton btnRedo = new JButton(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnRedi.text"));
		btnRedo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (undo.canRedo())
					undo.redo();
			}
		});
		btnRedo.setToolTipText(ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnRedo.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		btnRedo.setMargin(new Insets(1, 1, 1, 1));
		btnRedo.setContentAreaFilled(false);
		btnRedo.setBorderPainted(false);
		btnRedo.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Redo-16.png")));
		panel_5.add(btnRedo);

		JButton btnPasteLink = new JButton(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnPasteLink.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnPasteLink.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {

					String link = Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor)
							.toString();
					if (link.length() < 2000) {
						txtInput.append("<a href=\"" + link + "\">Paste Link</a>\r\n");
					}

				} catch (HeadlessException | UnsupportedFlavorException | IOException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnPasteLink.setToolTipText(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnPasteLink.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		btnPasteLink.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Link-16.png")));
		btnPasteLink.setMargin(new Insets(1, 1, 1, 1));
		btnPasteLink.setContentAreaFilled(false);
		panel_5.add(btnPasteLink);

		JButton btnCleanText = new JButton(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnCleanText.text")); //$NON-NLS-1$ //$NON-NLS-2$
		btnCleanText.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				txtInput.setText("");
				txtInput.requestFocus();

			}
		});
		btnCleanText.setToolTipText(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.btnCleanText.toolTipText")); //$NON-NLS-1$ //$NON-NLS-2$
		btnCleanText.setIcon(new ImageIcon(ManualGetUI.class.getResource("/resource/Erase-16.png")));
		btnCleanText.setMargin(new Insets(1, 1, 1, 1));
		btnCleanText.setContentAreaFilled(false);
		panel_5.add(btnCleanText);
		panel.setLayout(new FormLayout(
				new ColumnSpec[] { ColumnSpec.decode("2dlu"), ColumnSpec.decode("60px"), ColumnSpec.decode("2dlu"),
						ColumnSpec.decode("442px:grow"), FormSpecs.RELATED_GAP_COLSPEC, ColumnSpec.decode("112px"), },
				new RowSpec[] { FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("69px"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("125px:grow"),
						FormSpecs.LABEL_COMPONENT_GAP_ROWSPEC, RowSpec.decode("23px"), FormSpecs.RELATED_GAP_ROWSPEC,
						RowSpec.decode("23px"), }));
		panel.add(lblHost, "2, 2, center, center");
		panel.add(panel_2, "4, 6, left, top");
		panel.add(btnResume, "6, 6, fill, top");
		panel.add(comboBox, "4, 2, fill, center");
		panel.add(btnHelp, "4, 4, fill, center");
		panel.add(btnCancel, "6, 4, fill, top");
		panel.add(btnDownload, "6, 2, fill, top");
		panel.add(scrollPane_1, "2, 8, 5, 1, fill, fill");

		JLabel lblNewLabel = new JLabel(
				ResourceBundle.getBundle("main.messages").getString("ManualGetUI.lblNewLabel.text"));
		panel.add(lblNewLabel, "2, 10");
		panel.add(lblStatus, "4, 10");
		panel.add(progressBar, "2, 12, 5, 1, fill, fill");
		contentPane.setLayout(gl_contentPane);
		enableForm(true);
		getListToCombo();
	}

	void enableForm(Boolean b) {
		btnDownload.setEnabled(b);
		btnCancel.setEnabled(!b);
	}

	/*
	 * Load pageconfig from pageconfig.xml to combobox
	 */
	void getListToCombo() {

		comboBox.removeAllItems();
		ArrayList<PageConfig> list = Config.getAll();
		for (PageConfig pageConfig : list) {
			if (pageConfig.getIsManualGet())
				comboBox.addItem(pageConfig);
		}
	}

	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}

			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}

			private void showMenu(MouseEvent e) {
				popup.show(e.getComponent(), e.getX(), e.getY());
			}
		});
	}
}
