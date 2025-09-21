import java.util.Scanner;
class  swiggy
{
	static	Scanner sc = new Scanner(System.in);
	public static void main(String[] args)throws Exception 
	{
		System.out.println("Welcome to swiggy.....");
		System.out.println("HOTELS \n1.Bhuhari\n2.A2B\n3.Amma Canteen");
		System.out.print("select the hotel: ");
		int hotel=sc.nextInt();///user hotel selection
		System.out.println("\t\t\t\tProcessing.....");
		Thread.sleep(3000);
		switch(hotel){
			case 1->///buhari
				{
				System.out.println("\t\t\t\twelcome to Bhuhari.....");
				System.out.println("\t\t\t\t***********************");
				System.out.println("\t\t\t\tMENU :-- \n\t\t\t\t1.mutton biriyani-(Rs.280)\n\t\t\t\t2.chicken-(Rs.250)\n\t\t\t\t3.prawn biriyani-(Rs.200)");
				System.out.println("\t\t\t\t***********************");
				System.out.print("select the food: ");///food selection
				int food = sc.nextInt();
				System.out.println("\t\t\t\tprocessing......");
				Thread.sleep(4000);
				switch(food){
					case 1 ->//mutton biriyani
						{
							System.out.println("\t\t\t\tselected mutton biriyani");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 380;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
					case 2 ->//chicken biriyani
						   {
							System.out.println("\t\t\t\tselected chicken biriyani");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 280;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
					 case 3->//prawn biriyani
						{
							System.out.println("\t\t\t\tselected prawn biriyani");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 210;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
				}
			    }
			case 2->///A2B
				{
				System.out.println("\t\t\t\twelcome to A2B.....");
				System.out.println("\t\t\t\t***********************");
				System.out.println("\t\t\t\tMENU :-- \n\t\t\t\t1.VEG biriyani-(Rs.280)\n\t\t\t\t2.VEG FRIED RICE-(Rs.250)\n\t\t\t\t3.NOODELS-(Rs.200)");
				System.out.println("\t\t\t\t***********************");
				System.out.print("select the food: ");///food selection
				int food = sc.nextInt();
				System.out.println("\t\t\t\tprocessing......");
				Thread.sleep(4000);
				switch(food){
					case 1 ->//VEG BIRIYANI
						{
							System.out.println("\t\t\t\tselected VEG biriyani");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 280;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
					case 2 ->//VEG FRIED RICE
						   {
							System.out.println("\t\t\t\tselected VEG FRIED RICE");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 250;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
					 case 3->//NOODLES
						{
							System.out.println("\t\t\t\tselected NOODELS");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 200;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
				}
			    }
			case 3->///AMMA canteen
				{
				System.out.println("\t\t\t\twelcome to Amma Canteen.....");
				System.out.println("\t\t\t\t***********************");
				System.out.println("\t\t\t\tMENU :-- \n\t\t\t\t1.meals-(Rs.100)\n\t\t\t\t2.tomato rice-(Rs.80)\n\t\t\t\t3.birinji-(Rs.110)");
				System.out.println("\t\t\t\t***********************");
				System.out.print("select the food: ");///food selection
				int food = sc.nextInt();
				System.out.println("\t\t\t\tprocessing......");
				Thread.sleep(4000);
				switch(food){
					case 1 ->//meals
						{
							System.out.println("\t\t\t\t meals");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 100;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
					case 2 ->//tomato rice
						   {
							System.out.println("\t\t\t\tselected TOMATO RICE");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 80;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
					 case 3->//Birinji
						{
							System.out.println("\t\t\t\tselected Birinji");
							System.out.print("\t\t\t\tQuantity : ");
							int count = sc.nextInt();///quantity of food
							System.out.println("\t\t\t\tprocessing.....");
							Thread.sleep(3000);
							int total_bill = count * 100;///total bill
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("\t\t\t\t total_bill: "+total_bill);///diplay bill amount
							System.out.println("\t\t\t\t--------------------------");
							System.out.println("order confirmation \n1.yes \n2.no");
							System.out.print("order proceed: ");
							int order = sc.nextInt();///order confirmation asking to user 
							System.out.println("processing......");
							Thread.sleep(3000);
							switch(order){
								case 1 ->///yes
									{
									System.out.println("\t\t\t\t***********************");
									System.out.println("\t\t\t\torder confirmed");
									System.out.println("\t\t\t\t***********************");
									System.out.println("payment page \n1.gpay\n2.phonepay");///display payment option
									System.out.print("select the payment method: ");///payment method asking for the user
									int pay = sc.nextInt();
									System.out.println("\t\t\t\tprocessing.....");
							        Thread.sleep(3000);
									if (pay==1)///gpay
									{
										System.out.println("you have selected gpay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
										
										
									}
									else if(pay==2)///phonepay
									{
										System.out.println("you have selected phonepay");
										System.out.print("enter user amount :");
										int user_amount = sc.nextInt();//enter amount to pay
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_amount==total_bill)//checking amount is matched
										{
										int sys_otp = (int)(Math.random()*9999+9999);///otp generated
										System.out.println("sys_otp is :"+sys_otp);//display otp
										System.out.print("user_otp: ");//asking user otp
										int user_otp = sc.nextInt();
										System.out.println("\t\t\t\tprocessing.....");
							            Thread.sleep(3000);
										if(user_otp==sys_otp)//checking otp match
											{
												System.out.println("\t\t\t\t********************************");
												System.out.println("\t\t\t\tyour order placed sucessfully");
												System.out.println("\t\t\t\t********************************");
											}
										else//your order is failed"
											{
												System.out.println("*******************");
												System.out.println("your order is failed");
												System.out.println("*******************");
											}
										
										}
										else//not matching
											{
												System.out.println("bill amount is wrong ");
											}
									}
									else 
										{
											System.out.println("invalid");
										}
								    }
								case 2 ->//no
									{
										System.out.println("\t\t\torder cancelled");
									}
							}
							
						}
				}
			    }
			default->
				{
					System.out.println("invalid hotel");
				}
			
		}
		
	}
}
