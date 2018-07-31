package main;

import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SpinnerNumberModel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

import org.eclipse.wb.swing.FocusTraversalOnArray;

import resource.text.Messages;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * frm show a dialog to prompt range of download chapter created by mkbyme
 * 10/11/2016
 */
public class DownloadRange extends JDialog {

	/**
	 * declare
	 */
	private static final long serialVersionUID = 1L;
	public static int start = 0;
	public static int end = 0;
	public static Boolean visiable = false;
	public static Boolean setComplete = false;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					DownloadRange frame = new DownloadRange();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public static void SetValue(int start, int end, Boolean visable) {
		DownloadRange.start = start;
		DownloadRange.end = end;
		DownloadRange.visiable = visable;
		setComplete = false;
	}

	private JPanel contentPane;

	public JSpinner spinnerEnd;

	public JSpinner spinnerStart;
	
	private JButton btnDownload ;

	/**
	 * Create the frame.
	 */
	public DownloadRange() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(DownloadRange.class.getResource("/resource/box-16.png")));
		setType(Type.POPUP);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent arg0) {
				if ((int) spinnerEnd.getValue() < (int) spinnerStart.getValue()) {
					DownloadRange.start = -1;
					int confirm = JOptionPane.showOptionDialog(null,
							Messages.getGlobalString("notify.chapterNumberEndMustBeBiggerThanStart"),
							Messages.getGlobalString("title.notice"),
							JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, new String[] {
									Messages.getGlobalString("btn.reinput"), Messages.getGlobalString("btn.skip") },
							Messages.getGlobalString("btn.skip"));
					if (confirm == JOptionPane.NO_OPTION) {
						setVisible(false);
						DownloadRange.setComplete = true;
						dispose();
					}

				} else {
					DownloadRange.start = (int) spinnerStart.getValue();
					DownloadRange.end = (int) spinnerEnd.getValue();
					setVisible(false);
					DownloadRange.setComplete = true;
				}

			}
		});
		setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
		setAlwaysOnTop(true);
		setTitle(Messages.getString("DownloadRange.this.title")); //$NON-NLS-1$
		setResizable(false);
		setBounds(100, 100, 287, 106);
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
			e2.printStackTrace();
		}
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		spinnerStart = new JSpinner();
		spinnerStart.setFocusTraversalPolicyProvider(true);
		spinnerStart.setFocusCycleRoot(true);
		spinnerStart.setModel(new SpinnerNumberModel(new Integer(1), new Integer(1), null, new Integer(1)));

		JLabel lblNewLabel = new JLabel(Messages.getString("DownloadRange.lblNewLabel.text")); //$NON-NLS-1$

		JLabel lblTo = new JLabel(Messages.getString("DownloadRange.lblTo.text")); //$NON-NLS-1$

		spinnerEnd = new JSpinner();
		spinnerEnd.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent arg0) {
				btnDownload.doClick();
			}
		});
		spinnerEnd.setFocusTraversalPolicyProvider(true);
		spinnerEnd.setFocusCycleRoot(true);
		spinnerEnd.setModel(new SpinnerNumberModel(new Integer(2), new Integer(2), null, new Integer(1)));

		btnDownload = new JButton(Messages.getString("DownloadRange.btnDownload.text")); //$NON-NLS-1$
		btnDownload.setFocusTraversalPolicyProvider(true);
		btnDownload.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				DownloadRange.setComplete = false;
				DownloadRange.start = (int) spinnerStart.getValue();
				DownloadRange.end = (int) spinnerEnd.getValue();
				Boolean isDispose = true;
				if (DownloadRange.end < DownloadRange.start) {
					JOptionPane.showMessageDialog(null,
							Messages.getGlobalString("notify.chapterNumberEndMustBeBiggerThanStart"));
					isDispose = false;
				}
				//if allow dispose
				if (isDispose) {
					DownloadRange.setComplete = true;
					setVisible(false);
					dispose();
				}
			}
		});
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup().addContainerGap()
						.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING).addComponent(lblNewLabel)
								.addComponent(lblTo))
						.addGap(25)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false).addComponent(spinnerEnd)
								.addComponent(spinnerStart, GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE))
						.addPreferredGap(ComponentPlacement.RELATED, 41, Short.MAX_VALUE).addComponent(btnDownload)));
		gl_contentPane.setVerticalGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup().addContainerGap()
						.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE).addComponent(lblNewLabel)
								.addComponent(spinnerStart, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(btnDownload))
						.addPreferredGap(ComponentPlacement.RELATED)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE).addComponent(lblTo)
								.addComponent(spinnerEnd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE))
						.addContainerGap(29, Short.MAX_VALUE)));
		contentPane.setLayout(gl_contentPane);
		contentPane.setFocusTraversalPolicy(
				new FocusTraversalOnArray(new Component[] { spinnerStart, spinnerEnd, btnDownload }));
		setFocusTraversalPolicy(
				new FocusTraversalOnArray(new Component[] { contentPane, spinnerStart, spinnerEnd, btnDownload }));

		// default when create frame
		DownloadRange.setComplete = false;
		DownloadRange.visiable = true;
	}
}
