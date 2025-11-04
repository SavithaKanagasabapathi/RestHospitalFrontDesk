package com.admassessment.resthospitalfrontdesk.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Specialist {

	@Column(name = "type")
	private String type;

	@Id
	@Column(name = "name")
	private String name;

	@Column(name = "available_day")
	private String availableDay;

	@Column(name = "available_time")
	private String availableTime;

	@Column(name = "is_available")
	private String isAvailable;

	@Column(name = "hospital_id")
	private int hospitalId;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAvailableDay() {
		return availableDay;
	}

	public void setAvailableDay(String availableDay) {
		this.availableDay = availableDay;
	}

	public String getAvailableTime() {
		return availableTime;
	}

	public void setAvailableTime(String availableTime) {
		this.availableTime = availableTime;
	}

	public String getIsAvailable() {
		return isAvailable;
	}

	public void setIsAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}

	public int getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}

	@Override
	public String toString() {
		return "Specialist [type=" + type + ", name=" + name + ", availableDay=" + availableDay + ", availableTime="
				+ availableTime + ", isAvailable=" + isAvailable + ", hospitalId=" + hospitalId + ", getType()="
				+ getType() + ", getName()=" + getName() + ", getAvailableDay()=" + getAvailableDay()
				+ ", getAvailableTime()=" + getAvailableTime() + ", getIsAvailable()=" + getIsAvailable()
				+ ", getHospitalId()=" + getHospitalId() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	public Specialist(String type, String name, String availableDay, String availableTime, String isAvailable,
			int hospitalId) {
		super();
		this.type = type;
		this.name = name;
		this.availableDay = availableDay;
		this.availableTime = availableTime;
		this.isAvailable = isAvailable;
		this.hospitalId = hospitalId;
	}

	public Specialist() {
		super();
	}

}
