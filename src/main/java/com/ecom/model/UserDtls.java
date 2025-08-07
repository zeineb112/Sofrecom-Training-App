package com.ecom.model;

import java.util.Date;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class UserDtls {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String name;

	private String mobileNumber;

	@Column(unique = true)
	private String email;

	private String address;

	private String city;

	private String state;

	private String pincode;

	private String password;

	private String profileImage;
	private String role = "ROLE_USER";

	private Boolean isEnable = true;

	private Boolean accountNonLocked = true;

	private Integer failedAttempt = 0;  // ✅ Initialize to 0 to avoid NullPointerException

	private Date lockTime;

	private String resetToken;

	// ✅ Safe getter for isEnable
	public Boolean getIsEnable() {
		return isEnable != null ? isEnable : true;
	}

	// ✅ Safe setter for isEnable
	public void setIsEnable(Boolean isEnable) {
		this.isEnable = isEnable;
	}

	// ✅ Safe getter for accountNonLocked
	public Boolean getAccountNonLocked() {
		return accountNonLocked != null ? accountNonLocked : true;
	}

	// ✅ Safe setter for accountNonLocked
	public void setAccountNonLocked(Boolean accountNonLocked) {
		this.accountNonLocked = accountNonLocked;
	}

	// ✅ Safe getter for failedAttempt
	public Integer getFailedAttempt() {
		return failedAttempt != null ? failedAttempt : 0;
	}

	// ✅ Safe setter for failedAttempt
	public void setFailedAttempt(Integer failedAttempt) {
		this.failedAttempt = failedAttempt != null ? failedAttempt : 0;
	}
}
