package libraryManagement;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JTextArea;

// Custom Exception Classes
class EmptyFieldException extends Exception {
	public EmptyFieldException(String message) {
		super(message);
	}
}

class InvalidRollNumberException extends Exception {
	public InvalidRollNumberException(String message) {
		super(message);
	}
}

class InvalidDateException extends Exception {
	public InvalidDateException(String message) {
		super(message);
	}
}

class NullSelectionException extends Exception {
	public NullSelectionException(String message) {
		super(message);
	}
}

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameText;
	private JTextField rollNoText;
	private JTextField titleText;
	private JTextField issueText;
	private JTextField returnText;
	private JTextArea remarksArea;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Main() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 837, 520);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("Student Name");
		lblNewLabel_1.setBounds(88, 38, 118, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel = new JLabel("Roll Number");
		lblNewLabel.setBounds(88, 63, 118, 14);
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_2 = new JLabel("Book Title");
		lblNewLabel_2.setBounds(88, 88, 118, 14);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Book Category");
		lblNewLabel_3.setBounds(88, 120, 118, 14);
		contentPane.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Issue Date");
		lblNewLabel_4.setBounds(88, 145, 118, 14);
		contentPane.add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("Return Date");
		lblNewLabel_5.setBounds(88, 176, 118, 14);
		contentPane.add(lblNewLabel_5);

		JLabel lblNewLabel_6 = new JLabel("Book Type");
		lblNewLabel_6.setBounds(88, 210, 118, 14);
		contentPane.add(lblNewLabel_6);

		JLabel remarksLabel = new JLabel("Remarks");
		remarksLabel.setBounds(88, 250, 118, 14);
		contentPane.add(remarksLabel);

		nameText = new JTextField();
		nameText.setBounds(227, 35, 206, 20);
		contentPane.add(nameText);
		nameText.setColumns(10);

		rollNoText = new JTextField();
		rollNoText.setColumns(10);
		rollNoText.setBounds(227, 60, 206, 20);
		contentPane.add(rollNoText);

		titleText = new JTextField();
		titleText.setBounds(227, 85, 206, 20);
		contentPane.add(titleText);
		titleText.setColumns(10);

		JComboBox<String> categories = new JComboBox<String>();
		categories.setModel(new DefaultComboBoxModel<String>(
				new String[] { "Select Category", "Programming", "AI", "Databases", "Networking", "Other" }));
		categories.setBounds(227, 116, 206, 22);
		contentPane.add(categories);

		issueText = new JTextField();
		issueText.setBounds(227, 145, 206, 20);
		contentPane.add(issueText);
		issueText.setColumns(10);

		returnText = new JTextField();
		returnText.setBounds(227, 173, 206, 20);
		contentPane.add(returnText);
		returnText.setColumns(10);

		JRadioButton oldRadio = new JRadioButton("Old");
		oldRadio.setBounds(227, 206, 109, 23);
		contentPane.add(oldRadio);

		JRadioButton newRadio = new JRadioButton("New");
		newRadio.setBounds(374, 206, 109, 23);
		contentPane.add(newRadio);

		ButtonGroup typeGroup = new ButtonGroup();

		typeGroup.add(oldRadio);
		typeGroup.add(newRadio);

		remarksArea = new JTextArea();
		remarksArea.setLineWrap(true);
		remarksArea.setWrapStyleWord(true);

		JScrollPane scrollPane = new JScrollPane(remarksArea);
		scrollPane.setBounds(227, 250, 206, 60);
		contentPane.add(scrollPane);

		JButton issueBtn = new JButton("Issue Book");
		issueBtn.setBounds(227, 350, 120, 23);
		contentPane.add(issueBtn);

		// Issue functionality with Exception Handling
		issueBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				try {

					String name = nameText.getText().trim();
					String roll = rollNoText.getText().trim();
					String title = titleText.getText().trim();
					String issueDateText = issueText.getText().trim();
					String returnDateText = returnText.getText().trim();

					// Empty Field Exception
					if (name.isEmpty() || roll.isEmpty() || title.isEmpty()
							|| issueDateText.isEmpty() || returnDateText.isEmpty()) {

						throw new EmptyFieldException("Required fields cannot be empty!");
					}

					// Invalid Roll Number Exception
					if (!roll.matches("\\d+")) {
						throw new InvalidRollNumberException(
								"Roll Number must contain numbers only!");
					}

					// NumberFormatException
					int rollNumber = Integer.parseInt(roll);

					// Null Selection Exception
					if (categories.getSelectedIndex() == 0) {
						throw new NullSelectionException(
								"Please select a Book Category!");
					}

					if (!oldRadio.isSelected() && !newRadio.isSelected()) {
						throw new NullSelectionException(
								"Please select a Book Type!");
					}

					// Date Validation
					LocalDate issueDate = LocalDate.parse(issueDateText);
					LocalDate returnDate = LocalDate.parse(returnDateText);

					// Invalid Date Exception
					if (returnDate.isBefore(issueDate)) {
						throw new InvalidDateException(
								"Return Date cannot be earlier than Issue Date!");
					}

					JOptionPane.showMessageDialog(null,
							"Book Issued Successfully!\n"
									+ "Roll Number: " + rollNumber);

				}

				catch (EmptyFieldException ex) {
					JOptionPane.showMessageDialog(null,
							ex.getMessage(),
							"Empty Field Error",
							JOptionPane.ERROR_MESSAGE);
				}

				catch (InvalidRollNumberException ex) {
					JOptionPane.showMessageDialog(null,
							ex.getMessage(),
							"Invalid Roll Number",
							JOptionPane.ERROR_MESSAGE);
				}

				catch (InvalidDateException ex) {
					JOptionPane.showMessageDialog(null,
							ex.getMessage(),
							"Date Error",
							JOptionPane.ERROR_MESSAGE);
				}

				catch (NullSelectionException ex) {
					JOptionPane.showMessageDialog(null,
							ex.getMessage(),
							"Selection Error",
							JOptionPane.ERROR_MESSAGE);
				}

				catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,
							"Invalid numeric input!",
							"Number Format Error",
							JOptionPane.ERROR_MESSAGE);
				}

				catch (DateTimeParseException ex) {
					JOptionPane.showMessageDialog(null,
							"Invalid date format!\nUse format: YYYY-MM-DD",
							"Date Format Error",
							JOptionPane.ERROR_MESSAGE);
				}

				catch (Exception ex) {
					JOptionPane.showMessageDialog(null,
							"Unexpected Error: " + ex.getMessage(),
							"Error",
							JOptionPane.ERROR_MESSAGE);
				}

				finally {
					JOptionPane.showMessageDialog(null,
							"Operation Completed");
				}
			}
		});

		JButton resetBtn = new JButton("Reset");
		resetBtn.setBounds(370, 350, 89, 23);
		contentPane.add(resetBtn);

		// Reset functionality
		resetBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nameText.setText("");
				rollNoText.setText("");
				titleText.setText("");
				categories.setSelectedIndex(0);
				typeGroup.clearSelection();
				issueText.setText("");
				returnText.setText("");
				remarksArea.setText("");
			}
		});

		JButton exitBtn = new JButton("Exit");
		exitBtn.setBounds(490, 350, 89, 23);
		contentPane.add(exitBtn);

		// Exit functionality
		exitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

	}
}