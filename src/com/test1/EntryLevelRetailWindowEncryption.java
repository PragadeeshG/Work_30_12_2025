package com.test1;

public class EntryLevelRetailWindowEncryption {
	private long entryEncryptionId;
	private String encryptionProfileName;
	private String algorithmName;
	private long keyLengthBits;
	private String encryptionMode;
	private String paddingScheme;
	private String supportedChannels;
	private String isHardwareBacked;
	private long keyRotationDays;
	private String dataClassification;
	private String complianceStandard;
	private String status;
	private String lastRotatedString;

	public EntryLevelRetailWindowEncryption() {

	}

	public EntryLevelRetailWindowEncryption(long entryEncryptionId, String encryptionProfileName, String algorithmName,
			long keyLengthBits, String encryptionMode, String paddingScheme, String supportedChannels,
			String isHardwareBacked, long keyRotationDays, String dataClassification, String complianceStandard,
			String status, String lastRotatedString) {
		super();
		this.entryEncryptionId = entryEncryptionId;
		this.encryptionProfileName = encryptionProfileName;
		this.algorithmName = algorithmName;
		this.keyLengthBits = keyLengthBits;
		this.encryptionMode = encryptionMode;
		this.paddingScheme = paddingScheme;
		this.supportedChannels = supportedChannels;
		this.isHardwareBacked = isHardwareBacked;
		this.keyRotationDays = keyRotationDays;
		this.dataClassification = dataClassification;
		this.complianceStandard = complianceStandard;
		this.status = status;
		this.lastRotatedString = lastRotatedString;
	}

	public long getEntryEncryptionId() {
		return entryEncryptionId;
	}

	public void setEntryEncryptionId(long entryEncryptionId) {
		this.entryEncryptionId = entryEncryptionId;
	}

	public String getEncryptionProfileName() {
		return encryptionProfileName;
	}

	public void setEncryptionProfileName(String encryptionProfileName) {
		this.encryptionProfileName = encryptionProfileName;
	}

	public String getAlgorithmName() {
		return algorithmName;
	}

	public void setAlgorithmName(String algorithmName) {
		this.algorithmName = algorithmName;
	}

	public long getKeyLengthBits() {
		return keyLengthBits;
	}

	public void setKeyLengthBits(long keyLengthBits) {
		this.keyLengthBits = keyLengthBits;
	}

	public String getEncryptionMode() {
		return encryptionMode;
	}

	public void setEncryptionMode(String encryptionMode) {
		this.encryptionMode = encryptionMode;
	}

	public String getPaddingScheme() {
		return paddingScheme;
	}

	public void setPaddingScheme(String paddingScheme) {
		this.paddingScheme = paddingScheme;
	}

	public String getSupportedChannels() {
		return supportedChannels;
	}

	public void setSupportedChannels(String supportedChannels) {
		this.supportedChannels = supportedChannels;
	}

	public String getIsHardwareBacked() {
		return isHardwareBacked;
	}

	public void setIsHardwareBacked(String isHardwareBacked) {
		this.isHardwareBacked = isHardwareBacked;
	}

	public long getKeyRotationDays() {
		return keyRotationDays;
	}

	public void setKeyRotationDays(long keyRotationDays) {
		this.keyRotationDays = keyRotationDays;
	}

	public String getDataClassification() {
		return dataClassification;
	}

	public void setDataClassification(String dataClassification) {
		this.dataClassification = dataClassification;
	}

	public String getComplianceStandard() {
		return complianceStandard;
	}

	public void setComplianceStandard(String complianceStandard) {
		this.complianceStandard = complianceStandard;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getLastRotatedString() {
		return lastRotatedString;
	}

	public void setLastRotatedString(String lastRotatedString) {
		this.lastRotatedString = lastRotatedString;
	}

}
