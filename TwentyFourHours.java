package defaultpackage;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class TwentyFourHours {
	
	private JFrame formPanel;
	
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("24 Hours of Peace");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            // Create a JPanel with CardLayout
            JPanel cardPanel = new JPanel(new CardLayout());

            // Add multiple "cards" (forms) to the CardLayout
            cardPanel.add(createFormPanel("CITY OF NEWARK - 24 Hours of Peace"), "Form1");

            // Wrap the cardPanel in a JScrollPane
            JScrollPane scrollPane = new JScrollPane(cardPanel);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

            // Add action listeners to navigate between cards
//            CardLayout cardLayout = (CardLayout) cardPanel.getLayout();

            // Add components to the frame
            frame.setLayout(new BorderLayout());
            frame.add(scrollPane, BorderLayout.CENTER);

            frame.setVisible(true);
        });
        
        EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TwentyFourHours window = new TwentyFourHours();
					window.formPanel.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
    }

    // Helper method to create a sample form panel
    private static JPanel createFormPanel(String title) {
        
    	JPanel formPanel = new JPanel();
       
    	formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder(title));

        // Add some sample form fields
                
        JLabel title1 = new JLabel("Applicant Information");
        title1.setFont(new Font("Dialong", Font.BOLD, 16));
        
        JLabel licenseNumber = new JLabel(" Current Peddler License Number:");
        licenseNumber.setFont(new Font("Dialong", Font.BOLD, 11));
        JTextField license_Number = new JTextField(15); 
        license_Number.setFont(new Font("Dialong", Font.PLAIN, 11)); 
        
        JLabel statusLabel = new JLabel("");
        statusLabel.setFont(new Font("Dialong", Font.BOLD, 11));

        license_Number.addKeyListener(new KeyAdapter()
        {
			public void keyReleased(KeyEvent e)
			{
				String licenseNumber = license_Number.getText().trim();

                // Simple validation logic
                if (licenseNumber.matches("NJ-[0-9]{6}")) 
                {
                    statusLabel.setText("Valid License Number!");
                    statusLabel.setForeground(Color.GREEN);
                } 
                else 
                {
                    statusLabel.setText("Invalid License Number. Format: NJ-XXXXXX");
                    statusLabel.setForeground(Color.RED);
                }
			}
		});
        
        JLabel question = new JLabel(" Has your license been suspended or revoked?");
        question.setFont(new Font("Dialong", Font.BOLD, 11));
        
        JRadioButton yes = new JRadioButton("Yes");
        yes.setFont(new Font("Dialong", Font.PLAIN, 11));
        
        JRadioButton no = new JRadioButton("No");
        no.setFont(new Font("Dialong", Font.PLAIN, 11));

    	ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);
        
        /// TO-DO: figure out a way to make sure: if user selected "yes", appear and state reasoning: DONE
        JLabel if_yes = new JLabel(" If yes, for what reason:");
        if_yes.setFont(new Font("Dialong", Font.PLAIN, 11));
        JTextField answer = new JTextField(20);
        answer.setFont(new Font("Dialong", Font.PLAIN, 11));
        
        JLabel Label1 = new JLabel("");
        Label1.setFont(new Font("Dialong", Font.BOLD, 11));

        answer.addKeyListener(new KeyAdapter()
		 {
			 @Override
			public void keyReleased(KeyEvent e) 
			{
				String input = answer.getText();
				
				if (!input.isEmpty()) 
				{
					Label1.setText("Saved!");
					Label1.setForeground(Color.GREEN);
				} 
				else 
				{
					Label1.setText("Please enter reasoning!");
					Label1.setForeground(Color.RED);
				}
			}
			 
		 });

        /// DONE
        JLabel firstName = new JLabel(" First Name:");
        firstName.setFont(new Font("Dialog", Font.BOLD, 11));
		JTextField first_Name = new JTextField(20);
		first_Name.setFont(new Font("Dialog", Font.PLAIN, 11));
		first_Name.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel resultLabel = new JLabel("");
		resultLabel.setFont(new Font("Dialong", Font.BOLD, 11));

		first_Name.addKeyListener(new KeyAdapter()
		 {
			 @Override
			public void keyReleased(KeyEvent e) 
			{
				String input = first_Name.getText().trim();
				
				if (input.isEmpty()) 
				{
					resultLabel.setText("First name cannot be empty.");
					resultLabel.setForeground(Color.RED);
				} 
				else if(!input.matches("[a-zA-Z]+"))
				{
					resultLabel.setText("Please enter your first name!");
					resultLabel.setForeground(Color.RED);
				}
				else {
					resultLabel.setText("Saved!");
					resultLabel.setForeground(Color.GREEN);

				}
				
			}
	     });		
		
		/// DONE
		JLabel lastName = new JLabel(" Last Name:");
		lastName.setFont(new Font("Dialog", Font.BOLD, 11));
		JTextField last_Name = new JTextField(20);
		last_Name.setFont(new Font("Dialog", Font.PLAIN, 11));
		last_Name.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel resultLabel1 = new JLabel("");
		resultLabel1.setFont(new Font("Dialong", Font.BOLD, 11));
		
		last_Name.addKeyListener(new KeyAdapter()
		 {
			 @Override
			public void keyReleased(KeyEvent e) 
			{
				String input = last_Name.getText().trim();
				
				if (input.isEmpty()) 
				{
					resultLabel1.setText("Last name cannot be empty.");
					resultLabel1.setForeground(Color.RED);
				} 
				else if(!input.matches("[a-zA-Z]+"))
				{
					resultLabel1.setText("Please enter your last name!");
					resultLabel1.setForeground(Color.RED);
				}
				else {
					resultLabel1.setText("Saved!");
					resultLabel1.setForeground(Color.GREEN);
				}
				
			}
	     });

		// DONE
        JLabel email = new JLabel(" Email:");
		email.setFont(new Font("Dialog", Font.BOLD, 11));
		JTextField _email = new JTextField(20);
		_email.setFont(new Font("Dialog", Font.PLAIN, 11));
		
		JLabel resultLabel2 = new JLabel("");
		resultLabel2.setFont(new Font("Dialog", Font.BOLD, 11));
		
		_email.addKeyListener(new KeyAdapter()
		 {
			 @Override
			public void keyReleased(KeyEvent e) 
			{
				String input = _email.getText();
				
				if (isValidEmail(input)) 
				{
					resultLabel2.setText("Saved!");
					resultLabel2.setForeground(Color.GREEN);
				} 
				else if (input.isEmpty()) {
					resultLabel2.setText("Email cannot be empty.");
					resultLabel2.setForeground(Color.RED);
				}
				else 
				{
					resultLabel2.setText("Please enter your email!");
					resultLabel2.setForeground(Color.RED);
				}
			}
	     });
		
		JLabel address = new JLabel(" Address:");
		address.setFont(new Font("Dialong", Font.BOLD, 11));
		JTextField _address = new JTextField(20);
		_address.setFont(new Font("Dialong", Font.PLAIN, 11));
		
		JLabel resultLabel3 = new JLabel("");
		resultLabel3.setFont(new Font("Dialong", Font.BOLD, 11));
		_address.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				String address = _address.getText().trim();

				if (address.isEmpty()) {
					resultLabel3.setText("Address cannot be empty.");
					resultLabel3.setForeground(Color.RED);
				}  
				else {
					resultLabel3.setText("Saved!");
					resultLabel3.setForeground(Color.GREEN);
				}
			}
		});
		
		// DONE
				JLabel city = new JLabel(" City:");
				city.setFont(new Font("Dialong", Font.BOLD, 11));
				JTextField _city = new JTextField();
				_city.setFont(new Font("Dialong", Font.PLAIN, 11));
				
				JLabel resultLabel4 = new JLabel("");
				resultLabel4.setFont(new Font("Dialong", Font.BOLD, 11));

				_city.addKeyListener(new KeyAdapter() {
					@Override
					public void keyReleased(KeyEvent e) {
						String city1 = _city.getText().trim();

						if (city1.isEmpty()) {
							resultLabel4.setText("Please enter city!");
							resultLabel4.setForeground(Color.RED);
						} 
						else {
							resultLabel4.setText("Saved!");
							resultLabel4.setForeground(Color.GREEN);
						}
					}
				});
				
				// DONE
				JLabel state = new JLabel(" State:");
				state.setFont(new Font("Dialong", Font.BOLD, 11));
				JTextField _state = new JTextField();
				_state.setFont(new Font("Dialong", Font.PLAIN, 11));
				
				JLabel resultLabel5 = new JLabel("");
				resultLabel5.setFont(new Font("Dialog", Font.BOLD, 11));
				
				_state.addKeyListener(new KeyAdapter() {
					@Override
					public void keyReleased(KeyEvent e) {
						String state1 = _state.getText().trim();

						if (state1.isEmpty()) {
							resultLabel5.setText("Error: Please enter state!");
							resultLabel5.setForeground(Color.RED);
						} 
						else {
							resultLabel5.setText("Saved!");
							resultLabel5.setForeground(Color.GREEN);
						}
					}
				});
				
				// DONE
				JLabel zipCode = new JLabel(" Zip Code:");
				zipCode.setFont(new Font("Dialong", Font.BOLD, 11));
				JTextField zip_Code = new JTextField(10);
				zip_Code.setFont(new Font("Dialog", Font.PLAIN, 11));
				
				JLabel resultLabel6 = new JLabel("");
				resultLabel6.setFont(new Font("Dialog", Font.BOLD, 11));
				zip_Code.addKeyListener(new KeyAdapter()
				 {
					 @Override
					public void keyReleased(KeyEvent e) 
					{
						String input = zip_Code.getText();
						
						if (isValidZipCode(input)) 
						{
							resultLabel6.setText("Saved!");
							resultLabel6.setForeground(Color.GREEN);
						} 
						else 
						{
							resultLabel6.setText("Error: Please enter Zip Code!");
							resultLabel6.setForeground(Color.RED);
						}
					}
			     });
				
				/// DONE
				JLabel phoneNumber = new JLabel(" Telephone#" + " XXX-XXX-XXXX:");
				phoneNumber.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField phone_Number = new JTextField(12);
				phone_Number.setFont(new Font("Dialong", Font.PLAIN, 11));
				
				JLabel resultLabel7 = new JLabel("");
				resultLabel7.setFont(new Font("Dialong", Font.BOLD, 11));

				phone_Number.addKeyListener(new KeyAdapter()
				{ // this indicates the dashes of the phone number 

					@Override
					public void keyTyped (KeyEvent e)
					{
						char c = e.getKeyChar();
						String text = phone_Number.getText();
						
						if(!Character.isDigit(c) && c != '-' && c != '\b')
						{ 
							e.consume();
						}
						if(text.length() == 3 || text.length() == 7)
						{
							if(c != '-')
							{
								phone_Number.setText(text + "-");
							}
						}
						if(text.length() == 12)
						{
							e.consume();
						}
					}
				});
				
				 phone_Number.addKeyListener(new KeyAdapter()
				 {
					 @Override
					public void keyReleased(KeyEvent e) 
					{
						String input = phone_Number.getText();
						
						if (isValidPhoneNumber(input)) 
						{
							resultLabel7.setText("Saved!");
							resultLabel7.setForeground(Color.GREEN);
						} 
						else 
						{
							resultLabel7.setText("Error: Invaild Phone Number, please enter phone number!");
							resultLabel7.setForeground(Color.RED);
						}
					}
			     });
				
				 /// DONE
				 JLabel altNumber = new JLabel(" Alternate Number# XXX-XXX-XXXX:");
				altNumber.setFont(new Font("Dialong", Font.BOLD, 11));
				JTextField alt_Number = new JTextField(12);
				alt_Number.setFont(new Font("Dialong", Font.PLAIN, 11));		

				JLabel resultLabel8 = new JLabel();
				resultLabel8.setFont(new Font("Dialog", Font.BOLD, 11));

				alt_Number.addKeyListener(new KeyAdapter()
				{ // this indicates the dashes of the phone number 
					@Override
					public void keyTyped (KeyEvent e)
					{
						char c = e.getKeyChar();
						String text1 = alt_Number.getText();
						
						if(!Character.isDigit(c) && c != '-' && c != '\b')
						{
							e.consume();
						}
						if(text1.length() == 3 || text1.length() == 7)
						{
							if(c != '-')
							{
								alt_Number.setText(text1 + "-");
							}
						}
						if(text1.length() == 12)
						{
							e.consume();
						}
					}
				});

				alt_Number.addKeyListener(new KeyAdapter()
				 {
					 @Override
					public void keyReleased(KeyEvent e) 
					{
						String input = alt_Number.getText();
						
						if (isValidPhoneNumber(input)) 
						{
							resultLabel8.setText("Saved!");
							resultLabel8.setForeground(Color.GREEN);
						} 
						else 
						{
							resultLabel8.setText("Error: Invaild Phone Number, please enter phone number!");
							resultLabel8.setForeground(Color.RED);
						}
					}
			     });
				 
				// DONE
				JLabel dateOfBirth = new JLabel(" Date of Birth (MM/dd/yyyy):"); 
				dateOfBirth.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField date_of_birth = new JTextField(15);
				date_of_birth.setFont(new Font("Dialong", Font.PLAIN, 11));
		       
				JLabel resultLabel9 = new JLabel("");
		        resultLabel9.setFont(new Font("Dialog", Font.BOLD, 11));
		        
		        date_of_birth.addKeyListener(new KeyAdapter() {
		            @Override
		            public void keyReleased(KeyEvent e) {
		                String dobInput = date_of_birth.getText();
		                SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
		                dateFormat.setLenient(false); // Strict date parsing - specify whether or not date/time parsing is to be lenient 
		                // with strict date parsing, the object's format must match

		                try {
		                    // Parse the date
		                    Date dob = dateFormat.parse(dobInput);
		                    Date today = new Date();

		                    // Check if the date is in the future
		                    if (dob.after(today)) {
		                        resultLabel9.setText("Error: Date of birth cannot be in the future.");
		                        resultLabel9.setForeground(Color.RED);
		                    } 
		                    else {
		                        // Check minimum age (e.g., 18 years)
		                        long ageInMillis = today.getTime() - dob.getTime();
		                        int age = (int) (ageInMillis / (1000L * 60 * 60 * 24 * 365));
		                        if (age < 18) {
		                            resultLabel9.setText("Error: You must be at least 18 years old.");
		                            resultLabel9.setForeground(Color.RED);
		                        } 
		                        else {
		                            resultLabel9.setText("Saved!");
		                            resultLabel9.setForeground(Color.GREEN);
		                        }
		                    }
		                } 
		                catch (ParseException ex) {
		                    resultLabel9.setText("Error: Invalid date format. Use MM/dd/yyyy.");
		                    resultLabel9.setForeground(Color.RED);
		                }
		            }
		        });
				
		        // DONE
		        List<String> ethinicies = Arrays.asList("Asian", "asian", "Black", "black", "White", "white", "Hispanic",
		        "hispanic", "Native American", "native american", "Other", "other");

				JLabel race = new JLabel(" Race:");
				race.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField _race = new JTextField();
				_race.setFont(new Font("Dialong", Font.PLAIN, 11));
			
				JLabel resultLabel10 = new JLabel("");
				resultLabel10.setFont(new Font("Dialong", Font.BOLD, 11));
				
				_race.addKeyListener(new KeyAdapter() {
		            @Override
		            public void keyReleased(KeyEvent e) {
		            	
		                String input = _race.getText().trim();
		                
		                if (ethinicies.contains(input)) {
		                    resultLabel10.setText("Saved!");
		                    resultLabel10.setForeground(Color.GREEN);
		                } else {
		                    resultLabel10.setText("Error: Invaild Race. Please try again.");
		                    resultLabel10.setForeground(Color.RED);
		                }
		            }
		        });

				// DONE
				JLabel gender = new JLabel(" Gender:");
				gender.setFont(new Font("Dialog", Font.BOLD, 11));
				
				JRadioButton female = new JRadioButton("Female");
				female.setFont(new Font("Dialong", Font.PLAIN, 11));
				JRadioButton male = new JRadioButton("Male");
				male.setFont(new Font("Dialong", Font.PLAIN, 11));
				JRadioButton other = new JRadioButton("Do not wish to state");
				other.setFont(new Font("Dialog", Font.PLAIN, 11));

		    	ButtonGroup group1 = new ButtonGroup();
		    	group1.add(female);
		    	group1.add(male);
		    	group1.add(other);
		    	
		    	// fix the gender buttons - validation (check it)
		    	JLabel resultLabel11 = new JLabel("");
		    	resultLabel11.setFont(new Font("Dialog", Font.BOLD, 11));
				
		    	
//		    	nextButton.addActionListener(new ActionListener()
//		            {
//		            	public void actionPerformed(ActionEvent e)
//		            	{
//		            		 if (male.isSelected()) {
//		 	                    resultLabel11.setText("Saved!");
//		 	                	resultLabel11.setForeground(Color.GREEN);
//		 	                } 
//		 	                else if (female.isSelected()) {
//		 	                	resultLabel11.setText("Saved!");
//		 	                	resultLabel11.setForeground(Color.GREEN);
//		 	                } 
//		 	                else if (other.isSelected()) {
//		 	                	resultLabel11.setText("Saved!");
//		 	                	resultLabel11.setForeground(Color.GREEN);
//		 	                }
//		 	                else {
//		 	                	resultLabel11.setText("Error: Please select a field");
//		 	                	resultLabel11.setForeground(Color.RED);
//		 	                }
//		            	}
//		            });
		    	/// DONE
		    	List<String> hairType = Arrays.asList("Black", "black", "Blonde", "blonde", "Brown", "brown", "Ginger", "ginger", "Other", "other");
				
		    	JLabel hairColor = new JLabel(" Hair Color:");
				hairColor.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField hair_color = new JTextField();
				hair_color.setFont(new Font("Dialog", Font.PLAIN, 11));
				
				JLabel resultLabel12 = new JLabel("");
				resultLabel12.setFont(new Font("Dialong", Font.BOLD, 11));
				
				hair_color.addKeyListener(new KeyAdapter() {
		            @Override
		            public void keyReleased(KeyEvent e) {
		            	
		                String input = hair_color.getText().trim();
		                
		                if (hairType.contains(input)) {
		                    resultLabel12.setText("Saved!");
		                    resultLabel12.setForeground(Color.GREEN);
		                } 
		                else {
		                    resultLabel12.setText("Error: Invalid Hair Type. Please try again.");
		                    resultLabel12.setForeground(Color.RED);
		                }
		            }
		        }); // if other is written, use textField to indicate that (TO-DO)
				
				/// DONE
		    	List<String> eyeColorType = Arrays.asList("Black", "black", "Blue", "blue", "Brown", "brown", "Gray", "gray", "Green", "green");

				JLabel eyeColor = new JLabel(" Eye Color:");
				eyeColor.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField eye_color = new JTextField();
				eye_color.setFont(new Font("Dialog", Font.PLAIN, 11));
				
				JLabel resultLabel13 = new JLabel("");
				resultLabel13.setFont(new Font("Dialong", Font.BOLD, 11));
				
				eye_color.addKeyListener(new KeyAdapter() {
		            @Override
		            public void keyReleased(KeyEvent e) {
		            	
		                String input = eye_color.getText().trim();
		                
		                if (eyeColorType.contains(input)) {
		                    resultLabel13.setText("Saved!");
		                    resultLabel13.setForeground(Color.GREEN);
		                } 
		                else {
		                    resultLabel13.setText("Error: Invalid Eye Color Type. Please try again.");
		                    resultLabel13.setForeground(Color.RED);
		                }
		            }
		        });


				/// DONE
				JLabel height = new JLabel(" Height:");
				height.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField _height = new JTextField();
				_height.setFont(new Font("Dialog", Font.PLAIN, 11));
				
				JLabel resultLabel14 = new JLabel("");
				resultLabel14.setFont(new Font("Dialong", Font.BOLD, 11));
				
				_height.getDocument().addDocumentListener(new DocumentListener() {
		            @Override
		            public void insertUpdate(DocumentEvent e) 
		            {
		                validate();
		            }

		            @Override
		            public void removeUpdate(DocumentEvent e) 
		            {
		                validate();
		            }

		            @Override
		            public void changedUpdate(DocumentEvent e) 
		            {
		                validate();
		            }
		            
		            // Validation
		            private void validate() {
		                String text = _height.getText();
		                try {
		                    int height = Integer.parseInt(text); // gets an integer
		                    if (height > 0 && height <= 300) {
		                        resultLabel14.setText("Valid height.");
		                        resultLabel14.setForeground(Color.GREEN);
		                    } 
		                    else {
		                    	resultLabel14.setText("Height must be between 1-300 cm.");
		                    	resultLabel14.setForeground(Color.RED);
		                    }
		                } 
		                catch (NumberFormatException e) {
		                	resultLabel14.setText("Error: Invalid Input. Enter a height.");
		                	resultLabel14.setForeground(Color.RED);
		                }
		            }
		        });
				
				/// DONE
				JLabel weight = new JLabel(" Weight:");
				weight.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField _weight = new JTextField();
				_weight.setFont(new Font("Dialog", Font.PLAIN, 11));
				
				JLabel resultLabel15 = new JLabel("");
				resultLabel15.setFont(new Font("Dialog", Font.BOLD, 11));
				
				_weight.getDocument().addDocumentListener(new DocumentListener() {
		            @Override
		            public void insertUpdate(DocumentEvent e) 
		            {
		                validate();
		            }

		            @Override
		            public void removeUpdate(DocumentEvent e) 
		            {
		                validate();
		            }

		            @Override
		            public void changedUpdate(DocumentEvent e) 
		            {
		                validate();
		            }

		            private void validate() {
		                String text = _weight.getText();
		                try {
		                    int weight = Integer.parseInt(text); // gets an integer
		                    if (weight > 0 && weight <= 300) {
		                        resultLabel15.setText("Valid weight.");
		                        resultLabel15.setForeground(Color.GREEN);
		                    } 
		                    else {
		                    	resultLabel15.setText("Weight must be between 1-300 lb.");
		                    	resultLabel15.setForeground(Color.RED);
		                    }
		                } 
		                catch (NumberFormatException e) {
		                	resultLabel15.setText("Error: Invalid Input. Enter weight.");
		                	resultLabel15.setForeground(Color.RED);
		                }
		            }
		        });
				
				// DONE
				JLabel fedID = new JLabel(" Federal Tax ID#:");
				fedID.setFont(new Font("Dialong", Font.BOLD, 11));
				JTextField fed_ID = new JTextField(15);
				fed_ID.setFont(new Font("Dialong", Font.PLAIN, 11));
				
				JLabel resultLabel16 = new JLabel("");
				resultLabel16.setFont(new Font("Dialong", Font.BOLD, 11));
				
				fed_ID.addKeyListener(new KeyAdapter()
				 {
					 @Override
					public void keyReleased(KeyEvent e) 
					{
						String input = fed_ID.getText();
						
						if (isValidFedID(input)) 
						{
							resultLabel16.setText("Saved!");
							resultLabel16.setForeground(Color.GREEN);
						} 
						else 
						{
							resultLabel16.setText("Error: Please enter your Federal ID!");
							resultLabel16.setForeground(Color.RED);
						}
					}
					 
				 });
				
				// DONE
				JLabel SSN = new JLabel(" Social Security#:");
				SSN.setFont(new Font("Dialog", Font.BOLD, 11));
				JTextField socialSecurity = new JTextField(11);
				socialSecurity.setFont(new Font("Dialog", Font.PLAIN, 11));
				
				JLabel resultLabel17 = new JLabel("");
				resultLabel17.setFont(new Font("Dialong", Font.BOLD, 11));
				
				 socialSecurity.addKeyListener(new KeyAdapter()
				 {
					 public void keyReleased(KeyEvent e)
					 {
						 String ssn = socialSecurity.getText().trim();
						 
						 if(isVaildSSN(ssn))
						 {
							 resultLabel17.setText("Saved!");
							 resultLabel17.setForeground(Color.GREEN);

						 }
						 else 
						 {
							 resultLabel17.setText("Error: Please enter correct Social Security Number!");
							 resultLabel17.setForeground(Color.RED);
						 }
					 }
				 });
				 
				 
				 
				 JLabel businessInformation = new JLabel(" Business Information"); 
			     businessInformation.setFont(new Font("Dialong", Font.BOLD, 16));
			     businessInformation.setHorizontalAlignment(SwingConstants.LEFT);
			        
			        // For the business
			        JLabel typeOfBusiness = new JLabel(" Type of Business:");
			     	typeOfBusiness.setFont(new Font("Dialong", Font.BOLD, 11));
			     	
			     	JRadioButton type = new JRadioButton("Sole Proprietorship");
			     	type.setFont(new Font("Dialong", Font.PLAIN, 11));
			     	JRadioButton type1 = new JRadioButton("Corporation");
			     	type1.setFont(new Font("Dialong", Font.PLAIN, 11));
			     	JRadioButton type2 = new JRadioButton("LLC");
			     	type2.setFont(new Font("Dialong", Font.PLAIN, 11));
			     	JRadioButton type3 = new JRadioButton("Non-Profit");
			     	type3.setFont(new Font("Dialong", Font.PLAIN, 11));
			     	JRadioButton type4 = new JRadioButton("Partnership");
			     	type4.setFont(new Font("Dialong", Font.PLAIN, 11));
			     	
			     	ButtonGroup group2 = new ButtonGroup();
			        group2.add(type);
			        group2.add(type1);
			        group2.add(type2);
			        group2.add(type3);
			        group2.add(type4);
			        
			        JLabel Label2 = new JLabel("");
			    	Label2.setFont(new Font("Dialog", Font.BOLD, 11));
			    	
			     	// Business Title
			        JLabel businessTitle = new JLabel(" Legal Business Name:");
					businessTitle.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField _businessTitle = new JTextField();
					_businessTitle.setFont(new Font("Dialog", Font.PLAIN, 11));
					
					JLabel resultLabel20 = new JLabel("");
					resultLabel20.setFont(new Font("Dialong", Font.BOLD, 11));
					
					_businessTitle .addKeyListener(new KeyAdapter()	
					{
						public void keyReleased(KeyEvent e) {
							String title = _businessTitle.getText().trim();

							if (title.isEmpty()) 
							{
								resultLabel20.setText("Title cannot be empty.");
								resultLabel20.setForeground(Color.RED);
							}  
							else
							{
								resultLabel20.setText("Saved!");
								resultLabel20.setForeground(Color.GREEN);
							}
						}
					});
					
					// Second Title
					JLabel businessTitle1 = new JLabel(" Doing-Business-As Name:");
					businessTitle1.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField _businessTitle1 = new JTextField();
					_businessTitle1.setFont(new Font("Dialong", Font.PLAIN, 11));
					
					JLabel resultLabel21 = new JLabel("");
					resultLabel21.setFont(new Font("Dialong", Font.BOLD, 11));
					
					_businessTitle1 .addKeyListener(new KeyAdapter()	
					{
						@Override
						public void keyReleased(KeyEvent e) {
							
							String title = _businessTitle1.getText().trim();

							if (title.isEmpty())
							{
								resultLabel21.setText("Title cannot be empty.");
								resultLabel21.setForeground(Color.RED);
							}  
							
							else 
							{
								resultLabel21.setText("Saved!");
								resultLabel21.setForeground(Color.GREEN);
							}
						}
					});

					
					// Address
					JLabel businessAddress = new JLabel(" Address:");
					businessAddress.setFont(new Font(" Dialong", Font.BOLD, 11));
					JTextField _businessAddress = new JTextField();
					_businessAddress.setFont(new Font("Dialog", Font.PLAIN, 11));
					
					JLabel resultLabel22 = new JLabel("");
					resultLabel22.setFont(new Font("Dialong", Font.BOLD, 11));
					_businessAddress.addKeyListener(new KeyAdapter() {
						@Override
						public void keyReleased(KeyEvent e) {
							String address = _businessAddress.getText().trim();

							if (address.isEmpty()) 
							{
								resultLabel22.setText("Address cannot be empty.");
								resultLabel22.setForeground(Color.RED);
							}  
							else {
								resultLabel22.setText("Saved!");
								resultLabel22.setForeground(Color.GREEN);
							}
						}
					});
					
					// City
					JLabel businessCity = new JLabel(" City:");
					businessCity.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField _businessCity = new JTextField();
					_businessCity.setFont(new Font("Dialog", Font.PLAIN, 11));

					JLabel resultLabel23 = new JLabel("");
					resultLabel23.setFont(new Font("Dialong", Font.BOLD, 11));

					_businessCity.addKeyListener(new KeyAdapter() {
						@Override
						public void keyReleased(KeyEvent e) {

							String city = _businessCity.getText().trim();

							if (city.isEmpty()) {
								resultLabel23.setText("Please enter city!");
								resultLabel23.setForeground(Color.RED);
							} else {
								resultLabel23.setText("Saved!");
								resultLabel23.setForeground(Color.GREEN);
							}
						}
					});

					// State
					JLabel businessState = new JLabel(" State:");
					businessState.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField _businessState = new JTextField();
					_businessState.setFont(new Font("Dialog", Font.PLAIN, 11));

					JLabel resultLabel24 = new JLabel("");
					resultLabel24.setFont(new Font("Dialong", Font.BOLD, 11));

					_businessState.addKeyListener(new KeyAdapter() {
						@Override
						public void keyReleased(KeyEvent e) {
							String state = _businessState.getText().trim();

							if (state.isEmpty()) {
								resultLabel24.setText("Please enter state!");
								resultLabel24.setForeground(Color.RED);
							} else {
								resultLabel24.setText("Saved!");
								resultLabel24.setForeground(Color.GREEN);
							}
						}
					});

					// Zip Code
					JLabel businessZipCode = new JLabel(" Zip Code:");
					businessZipCode.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField _businessZipCode = new JTextField();
					_businessZipCode.setFont(new Font("Dialog", Font.PLAIN, 11));

					JLabel resultLabel25 = new JLabel("");
					resultLabel25.setFont(new Font("Dialog", Font.BOLD, 11));
					_businessZipCode.addKeyListener(new KeyAdapter() {
						@Override
						public void keyReleased(KeyEvent e) {
							String zipCode = _businessZipCode.getText();

							if (isVaildZipCode1(zipCode)) {
								resultLabel25.setText("Saved!");
								resultLabel25.setForeground(Color.GREEN);
							} else {
								resultLabel25.setText("Please enter Zip Code!");
								resultLabel25.setForeground(Color.RED);
							}
						}
					});

					// Locations - figure out a different way to use the arrays for locations.
					JLabel subject = new JLabel(" Select Locational Spot:");
					subject.setFont(new Font("Dialog", Font.BOLD, 11));
					subject.setBounds(50, 50, 100, 25);

					JLabel lospots = new JLabel(" Spots:");
					lospots.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 11));

					JCheckBox spot1 = new JCheckBox("Food Vendor 1");
					spot1.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot2 = new JCheckBox("Food Vendor 2");
					spot2.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot3 = new JCheckBox("Food Vendor 3");
					spot3.setFont(new Font("Dialong", Font.PLAIN, 11)); 
					JCheckBox spot4 = new JCheckBox("Food Vendor 4");
					spot4.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot5 = new JCheckBox("Food Vendor 5");
					spot5.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot6 = new JCheckBox("Food Vendor 6");
					spot6.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox spot7 = new JCheckBox("Food Vendor 7");
					spot7.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot8 = new JCheckBox("Food Vendor 8");
					spot8.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot9 = new JCheckBox("Food Vendor 9");
					spot9.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox spot10 = new JCheckBox("Food Vendor 10");
					spot10.setFont(new Font("Dialong", Font.PLAIN, 11));
					
					JCheckBox spot11 = new JCheckBox("Food Truck 1");
					spot11.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot12 = new JCheckBox("Food Truck 2");
					spot12.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot13 = new JCheckBox("Food Truck 3");
					spot13.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot14 = new JCheckBox("Food Truck 4");
					spot14.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot15 = new JCheckBox("Food Truck 5");
					spot15.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot16 = new JCheckBox("Food Truck 6");
					spot16.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot17 = new JCheckBox("Food Truck 7");
					spot17.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot18 = new JCheckBox("Food Truck 8");
					spot18.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox spot19 = new JCheckBox("Food Truck 9");
					spot19.setFont(new Font("Dialog", Font.PLAIN, 11));

					JLabel additional = new JLabel(" Additional Spots:");
					additional.setFont(new Font("Dialong", Font.BOLD | Font.ITALIC, 11));
					
					// Vendoring Options
					JLabel SelectVendoring = new JLabel(" Select Vendoring:");
					SelectVendoring.setFont(new Font("Dialong", Font.BOLD, 11));
					JCheckBox vendor1 = new JCheckBox("Food Truck ($125.00)");
					vendor1.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox vendor2 = new JCheckBox("Merchandise ($75.00)");
					vendor2.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox vendor3 = new JCheckBox("Ice Cream/Icee Cart ($50.00)");
					vendor3.setFont(new Font("Dialong", Font.PLAIN, 11));

					// Day Selections
					JLabel DaysVending = new JLabel(" Days Vending:");
					DaysVending.setFont(new Font("Dialog", Font.BOLD, 11));
					JCheckBox date_1 = new JCheckBox("Friday, September 5th, 2025");
					date_1.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox date_2 = new JCheckBox("Saturday, September 6th, 2025");
					date_2.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox date_3 = new JCheckBox("Both");
					date_3.setFont(new Font("Dialong", Font.PLAIN, 11));

					JLabel title2 = new JLabel(" Applicant proposes to sell:");
					title2.setFont(new Font("Dialong", Font.BOLD, 11));

					JLabel title3 = new JLabel("(please check all of the following that apply)");
					title3.setFont(new Font("Dialong", Font.ITALIC, 9));

					JCheckBox item = new JCheckBox("Hot Beverages & Bagel/Donuts");
					item.setFont(new Font("Dialog", Font.PLAIN, 11));
					JCheckBox item1 = new JCheckBox("Framed Art");
					item1.setBackground(SystemColor.menu);
					item1.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item2 = new JCheckBox("Cappuccino/Latte/Biscotti");
					item2.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item3 = new JCheckBox("Books");
					item3.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item4 = new JCheckBox("Hot Pretzel/Roasted Peanuts/Chestnuts");
					item4.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item5 = new JCheckBox("Tourist Souvenirs");
					item5.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item6 = new JCheckBox("Soup");
					item6.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item7 = new JCheckBox("Clothing/Accessories");
					item7.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item8 = new JCheckBox("Shish Kabob");
					item8.setFont(new Font("Dialong", Font.PLAIN, 11));
					JCheckBox item9 = new JCheckBox("Cold Beverages");
					item9.setFont(new Font("Dialong", Font.PLAIN, 11));
					
					JCheckBox item10 = new JCheckBox("Other:");
					item10.setFont(new Font("Dialong", Font.PLAIN, 11));
					JTextField item_10 = new JTextField();
					item_10.setFont(new Font("Dialong", Font.PLAIN, 11));

					/// make a validation for item_10 (Other) - DONE
					JLabel status = new JLabel();
					status.setFont(new Font("Dialong", Font.BOLD, 11));
					
					item_10.addKeyListener(new KeyAdapter() {
						@Override
						public void keyReleased(KeyEvent e) {
							String other = item_10.getText().trim();

							if (other.isEmpty()) {
								status.setText("Cannot be empty! Please enter item!");
								status.setForeground(Color.RED);
							} 
							else {
								status.setText("Saved!");
								status.setForeground(Color.GREEN);
							}
						}
					});

					JCheckBox item11 = new JCheckBox("Check if you will be using a generator.");
					item11.setFont(new Font("Dialong", Font.BOLD, 11));
					JCheckBox item12 = new JCheckBox("Check if you will need sound.");
					item12.setFont(new Font("Dialong", Font.BOLD, 11));

					/// Background Information
					JLabel background = new JLabel(" Background Information");
					background.setFont(new Font("Dialong", Font.BOLD, 16));

					JLabel question1 = new JLabel(" Have you ever been convicted of a crime?");
					question1.setFont(new Font("Dialong", Font.BOLD, 11));

					JRadioButton yes1 = new JRadioButton("Yes");
					yes1.setFont(new Font("Dialong", Font.PLAIN, 11));
					JRadioButton no1 = new JRadioButton("No");
					no1.setFont(new Font("Dialong", Font.PLAIN, 11));

					ButtonGroup group3 = new ButtonGroup();
					group3.add(yes1);
					group3.add(no1);

					JLabel if_yes1 = new JLabel(" If yes, give details of the disposition of each conviction:");
					if_yes1.setFont(new Font("Dialong", Font.PLAIN, 11));
					JTextField answer1 = new JTextField();
					answer1.setFont(new Font("Dialong", Font.PLAIN, 11));

					JLabel Label3 = new JLabel();
					Label3.setFont(new Font("Dialong", Font.BOLD, 11));

					answer1.addKeyListener(new KeyAdapter() {
						@Override
						public void keyReleased(KeyEvent e) {
							String input = answer1.getText(); 

							if (!input.isEmpty()) {
								Label3.setText("Saved!");
								Label3.setForeground(Color.GREEN);
							} else {
								Label3.setText("Please enter reasoning!");
								Label3.setForeground(Color.RED);
							}
						}
					});

					JLabel acknowledgement = new JLabel("Applicant Acknowledgement");
					acknowledgement.setFont(new Font("Dialong", Font.BOLD, 16));

					JLabel nameLabel = new JLabel("Signature (Print):");
					nameLabel.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField nameField = new JTextField();
					nameField.setFont(new Font("Dialong", Font.PLAIN, 11));

					JLabel dateLabel = new JLabel("Date:");
					dateLabel.setFont(new Font("Dialong", Font.BOLD, 11));
					JTextField dateField = new JTextField();
					dateField.setFont(new Font("Dialong", Font.PLAIN, 11));
					
					JLabel acknowledgmentLabel = new JLabel("", SwingConstants.CENTER);

			        JButton submitButton = new JButton("Submit");
			        
			        submitButton.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) 
						{
							String signature = nameField.getText().trim();
							String date = dateField.getText().trim();
							
							String license = license_Number.getText();
							String firstName = first_Name.getText();
							String lastName = last_Name.getText();
							String email = _email.getText(); 
							String address = _address.getText();
							String state = _state.getText();
							String city = _city.getText();
							String zipCode = zip_Code.getText();
							String phoneNumber = phone_Number.getText();
							String hairColor = hair_color.getText();
							String eyeColor = eye_color.getText();
							String height = _height.getText();
							String weight = _weight.getText();
							String fedID = fed_ID.getText();
							String SSN = socialSecurity.getText();
							
							String businessTitle = _businessTitle.getText();
							String businessTitle1 = _businessTitle1.getText();
							String businessAddress = _businessAddress.getText();
							String businessState = _businessState.getText();
							String businessCity = _businessCity.getText();
							String businessZipCode = _businessZipCode.getText();
							

								if (!signature.isEmpty() && !date.isEmpty() && !license.isEmpty() && !firstName.isEmpty() && !lastName.isEmpty() && !email.isEmpty()
									&& !address.isEmpty() && !state.isEmpty() && !city.isEmpty() && !zipCode.isEmpty() && !phoneNumber.isEmpty() && !hairColor.isEmpty() && !eyeColor.isEmpty() && 
									!height.isEmpty() && !weight.isEmpty() && !fedID.isEmpty() && !SSN.isEmpty() && !businessTitle.isEmpty() && !businessTitle1.isEmpty() 
									&& !businessAddress.isEmpty() && !businessState.isEmpty() && !businessCity.isEmpty() && !businessZipCode.isEmpty() || yes.isSelected() || no.isSelected() || female.isSelected() || male.isSelected() || other.isSelected() 
									|| yes1.isSelected() || no1.isSelected() || type.isSelected() || type1.isSelected() || type2.isSelected() || type3.isSelected() || type4.isSelected())  
								{
									acknowledgmentLabel.setText("Thank you, " + signature + "! Your application is acknowledged.");
//									acknowledgmentLabel.setText("I RESPECTFULLY MAKE APPLICATION FOR A SPECIAL EVENT VENDOR’S LICENSE IN THE CITY OF \r\n"
//											+ "NEWARK IN CONFORMITY WITH REQUIREMENTS OF CITY ORDINANCES. I CONFIRM THAT I HAVE \r\n"
//											+ "RECEIVED, READ AND AGREE TO THE GUIDELINES GOVERNING THE LICENSE FOR WHICH I AM \r\n"
//											+ "APPLYING. I CERTIFY THAT ALL INFORMATION CONTAINED IN THE APPLICATION AND IN ALL \r\n"
//											+ "MATERIALS SUBMITTED IN SUPPORT OF THE APPLICATION IS, TO THE BEST OF MY KNOWLEDGE \r\n"
//											+ "AND ABILITY, TRUE AND ACCURATE.\r\n");
									acknowledgmentLabel.setForeground(Color.GREEN);
									
									JOptionPane.showMessageDialog(formPanel, "Submitted");
								} 
									else 
									{
										acknowledgmentLabel.setText("Please fill in all fields.");
										acknowledgmentLabel.setForeground(Color.RED);
										
					                    JOptionPane.showMessageDialog(formPanel, "Please complete required fields", "Validation Error", JOptionPane.ERROR_MESSAGE);
									}
						}
					});
			        
			        JButton cancel = new JButton("Cancel");
			        
			        cancel.setFont(new Font("Dialong", Font.BOLD, 11));

					cancel.addActionListener(new ActionListener() 
					{
						public void actionPerformed(ActionEvent e) 
						{
							System.exit(0); // enables the action of cancel/exit
						}
					});
		        
		// add components

	   // Applicant Information
		formPanel.add(title1);
		
        formPanel.add(licenseNumber);
        formPanel.add(license_Number);
        formPanel.add(statusLabel);
        
        formPanel.add(question1);
        formPanel.add(yes);
        formPanel.add(no);
        
        formPanel.add(if_yes);
        formPanel.add(answer);
        formPanel.add(Label1);
        
        formPanel.add(firstName);
        formPanel.add(first_Name);
        formPanel.add(resultLabel);
        
        formPanel.add(lastName);
        formPanel.add(last_Name);
        formPanel.add(resultLabel1);
        
        formPanel.add(email);
        formPanel.add(_email);
        formPanel.add(resultLabel2);
        
        formPanel.add(address);
        formPanel.add(_address);
        formPanel.add(resultLabel3);
        
        formPanel.add(city);
        formPanel.add(_city);
        formPanel.add(resultLabel4);
        
        formPanel.add(state);
        formPanel.add(_state);
        formPanel.add(resultLabel5);
        
        formPanel.add(zipCode);
        formPanel.add(zip_Code);
        formPanel.add(resultLabel6);
        
        formPanel.add(phoneNumber);
        formPanel.add(phone_Number);
        formPanel.add(resultLabel7);
        
        formPanel.add(altNumber);
        formPanel.add(alt_Number);
        formPanel.add(resultLabel8);
        
        formPanel.add(dateOfBirth);
        formPanel.add(date_of_birth);
        formPanel.add(resultLabel9);
        
        formPanel.add(race);
        formPanel.add(_race);
        formPanel.add(resultLabel10);
        
        formPanel.add(gender);
        formPanel.add(male);
        formPanel.add(female);
        formPanel.add(other);
        formPanel.add(resultLabel11);
        
        formPanel.add(hairColor);
        formPanel.add(hair_color);
        formPanel.add(resultLabel12);
        
        formPanel.add(eyeColor);
        formPanel.add(eye_color);
        formPanel.add(resultLabel13);
        
        formPanel.add(height);
        formPanel.add(_height);
        formPanel.add(resultLabel14);
        
        formPanel.add(weight);
        formPanel.add(_weight);
        formPanel.add(resultLabel15);

        formPanel.add(fedID);
        formPanel.add(fed_ID);
        formPanel.add(resultLabel16);
        
        formPanel.add(SSN);
        formPanel.add(socialSecurity);
        formPanel.add(resultLabel17);
        
        //Business Information
        formPanel.add(businessInformation);

		formPanel.add(typeOfBusiness);
		formPanel.add(type);
		formPanel.add(type1);
		formPanel.add(type2);
		formPanel.add(type3);
		formPanel.add(type4);
		formPanel.add(Label2);

		formPanel.add(businessTitle);
		formPanel.add(_businessTitle);
		formPanel.add(resultLabel20);

		formPanel.add(businessTitle1);
		formPanel.add(_businessTitle1);
		formPanel.add(resultLabel21);

		formPanel.add(businessAddress);
		formPanel.add(_businessAddress);
		formPanel.add(resultLabel22);

		formPanel.add(businessCity);
		formPanel.add(_businessCity);
		formPanel.add(resultLabel23);

		formPanel.add(businessState);
		formPanel.add(_businessState);
		formPanel.add(resultLabel24);

		formPanel.add(businessZipCode);
		formPanel.add(_businessZipCode);
		formPanel.add(resultLabel25);
	
		formPanel.add(title2); 
		formPanel.add(title3);
		
        formPanel.add(item);
        formPanel.add(item1);
        formPanel.add(item2);
        formPanel.add(item3);
        formPanel.add(item4);
        formPanel.add(item5);
        formPanel.add(item6);
        formPanel.add(item7);
        formPanel.add(item8);
        formPanel.add(item9);
                
        formPanel.add(item10);
        formPanel.add(item_10);
        
        formPanel.add(status);
        
        formPanel.add(item11);
        formPanel.add(item12);
       
        formPanel.add(subject);
        formPanel.add(lospots);
        
        for (int i = 1; i <= 10; i++) // for loop: loops 10 times (Food Vendor) - indicates the number of spots in JCheckBox
        {
			   formPanel.add(new JCheckBox("Food Vendor " + i));
	    }
        
        for(int i = 1; i < 10; i++) // for loop: loops 9 times (Food Truck) - indicates the numbers of spotsin JCheckBox
        {
        	formPanel.add(new JCheckBox("Food Truck " + i));
        }
        
        formPanel.add(additional);
        
        for (int i = 1; i <= 86; i++) // for loop: loops 86 times - indicates the number of additional spots in JCheckBox
        {
			   formPanel.add(new JCheckBox("Spots " + i));
	    }

        formPanel.add(SelectVendoring);
        formPanel.add(vendor1);
        formPanel.add(vendor2);
        formPanel.add(vendor3);
        
        formPanel.add(DaysVending);
        formPanel.add(date_1);
        formPanel.add(date_2);
        formPanel.add(date_3);
        
        formPanel.add(background);
        
        formPanel.add(question1);
        formPanel.add(yes1);
        formPanel.add(no1);
              
        formPanel.add(if_yes1);
        formPanel.add(answer1);
        formPanel.add(Label3);
        
        // Applicant acknowledgement 
        formPanel.add(acknowledgement);
        
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        
        formPanel.add(dateLabel);
        formPanel.add(dateField);        
  
        formPanel.add(acknowledgmentLabel);
        
        formPanel.add(submitButton);
        formPanel.add(cancel);

      //  for (int i = 1; i <= 10; i++) {
            formPanel.add(new JLabel());
//            formPanel.add(new JTextField());
       // }

        return formPanel;
    }
    
    
	private static boolean isValidPhoneNumber(String phoneNumber)
	{
		// Regex for phone number format: (123-456-7890)
        String regex = "\\d{3}-\\d{3}-\\d{4}";
        
        return phoneNumber.matches(regex);
    }
	
	private static boolean isValidEmail(String email) 
	{ // email format: sammyJackson@gmail.com OR sammyJackson02@yahoo.com
	    String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
	                        "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
	    
	    return email.matches(emailRegex);
	}
	
	private static boolean isValidZipCode(String zipCode) 
	{
        // US ZIP code format: 5 digits or 5 digits-4 digits (e.g., 12345 or 12345-6789)
        String zipCodePattern = "^[0-9]{5}(?:-[0-9]{4})?$";
        
        return zipCode.matches(zipCodePattern);
    }
	
	private static boolean isVaildZipCode1(String zipCode)
	{
		// US ZIP code format: 5 digits or 5 digits-4 digits (e.g., 12345 or 12345-6789)
        String zipCodePattern = "^[0-9]{5}(?:-[0-9]{4})?$";
        
        return zipCode.matches(zipCodePattern);
	}
	
	private static boolean isVaildSSN(String ssn) 
	{ // ssn format: 123-45-6789
		String ssnRegex = "^(?!000|666|9\\d\\d)\\d{3}-(?!00)\\d{2}-(?!0000)\\d{4}$";
		
        return ssn.matches(ssnRegex);
	}
	
	private static boolean isValidFedID(String fedID) 
	{
		// Regex for employer indenification number format: (XX-XXXXXXX)
		String fedIDPattern = "\\d{2}-\\d{7}";
		
		return fedID.matches(fedIDPattern);
	} 
	
	public TwentyFourHours() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		formPanel = new JFrame();
		formPanel.setBounds(100, 100, 450, 300);
		formPanel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
