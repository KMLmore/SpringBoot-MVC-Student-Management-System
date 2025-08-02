package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name="STUDENT_DTLS")
@Entity
public class Student 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="STUDENT_ROLLNO")
	private int rollno;
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="LAST_NAME")
	private String lastName;
	
	@Column(name="USER_NAME")
	private String userName;
	
	@Column(name="EMAIL_ID")
	private String emailId;
	
	@Column(name="MOBILE_NO")
	private long mobileNo;
	
	@Column(name="PASSWORD")
	private String password;
	
	@Column(name="BIRTHDATE")
	private String birthDate;
	
	@Column(name="GENDER")
	private String gender;

	public Student() 
	{
		// TODO Auto-generated constructor stub
	}

	public Student(int rollno, String firstName, String userName, String emailId, long mobileNo, String lastName,
			String password, String birthDate, String gender) 
	{
		super();
		this.rollno = rollno;
		this.firstName = firstName;
		this.userName = userName;
		this.emailId = emailId;
		this.mobileNo = mobileNo;
		this.lastName = lastName;
		this.password = password;
		this.birthDate = birthDate;
		this.gender = gender;
	}

	public int getRollno()
	{
		return rollno;
	}

	public void setRollno(int rollno) 
	{
		this.rollno = rollno;
	}

	public String getFirstName()
	{
		return firstName;
	}

	public void setFirstName(String firstName) 
	{
		this.firstName = firstName;
	}

	public String getUserName()
	{
		return userName;
	}

	public void setUserName(String userName)
	{
		this.userName = userName;
	}

	public String getEmailId()
	{
		return emailId;
	}

	public void setEmailId(String emailId) 
	{
		this.emailId = emailId;
	}

	public long getMobileNo()
	{
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) 
	{
		this.mobileNo = mobileNo;
	}

	public String getLastName()
	{
		return lastName;
	}

	public void setLastName(String lastName) 
	{
		this.lastName = lastName;
	}

	public String getPassword() 
	{
		return password;
	}

	public void setPassword(String password) 
	{
		this.password = password;
	}

	public String getBirthDate()
	{
		return birthDate;
	}

	public void setBirthDate(String birthDate)
	{
		this.birthDate = birthDate;
	}

	public String getGender() 
	{
		return gender;
	}

	public void setGender(String gender) 
	{
		this.gender = gender;
	}
 	
	@Override
	public String toString()
	{
		return "Student [rollno=" + rollno + ", firstName=" + firstName + ", userName=" + userName + ", emailId="
				+ emailId + ", mobileNo=" + mobileNo + ", lastName=" + lastName + ", password=" + password
				+ ", birthDate=" + birthDate + ", gender=" + gender + "]";
	}

}
