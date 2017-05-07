package main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EmptyBorder;

public class JExceptionDialog extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	String error = "";
	JTextArea txtText;
	private JTextArea txtText_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			JExceptionDialog dialog = new JExceptionDialog();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */

	public JExceptionDialog(String err) {
		this.error = err;
		init();
	}

	public JExceptionDialog() {
		setType(Type.POPUP);
		setAlwaysOnTop(true);

		init();
	}

	private void init() {
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e2) {
		}
		setIconImage(Toolkit.getDefaultToolkit().getImage(JExceptionDialog.class.getResource("/resource/box-32.png")));
		setTitle("Lỗi");
		setBounds(100, 100, 600, 396);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JLabel lblNewLabel = new JLabel("Hãy gửi lỗi cho Dev để bạn có thể được sử dụng tốt nhất, cảm ơn.");

		JScrollPane scrollPane = new JScrollPane();
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(gl_contentPanel
				.createParallelGroup(Alignment.LEADING).addGroup(gl_contentPanel.createSequentialGroup()
						.addComponent(lblNewLabel).addContainerGap(107, Short.MAX_VALUE))
				.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 424, Short.MAX_VALUE));
		gl_contentPanel.setVerticalGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup().addComponent(lblNewLabel)
						.addPreferredGap(ComponentPlacement.RELATED).addComponent(scrollPane, GroupLayout.DEFAULT_SIZE,
								198, Short.MAX_VALUE)));

		txtText_1 = new JTextArea();
		txtText_1.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		txtText_1.setForeground(Color.RED);
		txtText_1.setEditable(false);
		txtText_1.setText("Đã có lỗi xảy ra, hãy copy vào gửi lên bài đăng để báo với Dev\n"
				+ "-----------------------------------------------\n\n" + error);
		scrollPane.setViewportView(txtText_1);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnOK = new JButton("Sao chép & Đăng lỗi");
				btnOK.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent arg0) {
						java.awt.Toolkit.getDefaultToolkit().getSystemClipboard()
								.setContents(new StringSelection("[COLOR=\"#FF0000\"]"+error+"[/COLOR]"), null);
						try {
							java.awt.Desktop.getDesktop()
									.browse(new URI("http://forum.truyencv.com/newreply.php?p=29792&noquote=1"));
						} catch (IOException | URISyntaxException e) {
							e.printStackTrace();
						}
						setVisible(false);
						dispose();
					}
				});
				btnOK.setActionCommand("OK");
				buttonPane.add(btnOK);
				getRootPane().setDefaultButton(btnOK);
			}
			{
				JButton btnSkip = new JButton("Bỏ Qua");
				btnSkip.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						setVisible(false);
						dispose();
					}
				});
				btnSkip.setActionCommand("Cancel");
				buttonPane.add(btnSkip);
			}
		}

	}
}
