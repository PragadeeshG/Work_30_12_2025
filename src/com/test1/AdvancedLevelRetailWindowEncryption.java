package com.test1;

public class AdvancedLevelRetailWindowEncryption {
	private long advancedEncryptionId;
	private String encryptionProfileName;
	private String algorithmSuite;
	private long minimumKeyLengthBits;
	private String keyManagementSystem;
	private String encryptionPolicyType;
	private String tokenizationEnabled;
	private String fieldLevelEncryption;
	private String envelopeEncryptionEnabled;
	private String keyVaultLocation;
	private String auditLoggingEnabled;
	private String rotationScheduleCron;
	private String complianceFramework;
	private String status;

	public AdvancedLevelRetailWindowEncryption() {

	}

	public AdvancedLevelRetailWindowEncryption(long advancedEncryptionId, String encryptionProfileName,
			String algorithmSuite, long minimumKeyLengthBits, String keyManagementSystem, String encryptionPolicyType,
			String tokenizationEnabled, String fieldLevelEncryption, String envelopeEncryptionEnabled,
			String keyVaultLocation, String auditLoggingEnabled, String rotationScheduleCron,
			String complianceFramework, String status) {
		super();
		this.advancedEncryptionId = advancedEncryptionId;
		this.encryptionProfileName = encryptionProfileName;
		this.algorithmSuite = algorithmSuite;
		this.minimumKeyLengthBits = minimumKeyLengthBits;
		this.keyManagementSystem = keyManagementSystem;
		this.encryptionPolicyType = encryptionPolicyType;
		this.tokenizationEnabled = tokenizationEnabled;
		this.fieldLevelEncryption = fieldLevelEncryption;
		this.envelopeEncryptionEnabled = envelopeEncryptionEnabled;
		this.keyVaultLocation = keyVaultLocation;
		this.auditLoggingEnabled = auditLoggingEnabled;
		this.rotationScheduleCron = rotationScheduleCron;
		this.complianceFramework = complianceFramework;
		this.status = status;
	}

	public long getAdvancedEncryptionId() {
		return advancedEncryptionId;
	}

	public void setAdvancedEncryptionId(long advancedEncryptionId) {
		this.advancedEncryptionId = advancedEncryptionId;
	}

	public String getEncryptionProfileName() {
		return encryptionProfileName;
	}

	public void setEncryptionProfileName(String encryptionProfileName) {
		this.encryptionProfileName = encryptionProfileName;
	}

	public String getAlgorithmSuite() {
		return algorithmSuite;
	}

	public void setAlgorithmSuite(String algorithmSuite) {
		this.algorithmSuite = algorithmSuite;
	}

	public long getMinimumKeyLengthBits() {
		return minimumKeyLengthBits;
	}

	public void setMinimumKeyLengthBits(long minimumKeyLengthBits) {
		this.minimumKeyLengthBits = minimumKeyLengthBits;
	}

	public String getKeyManagementSystem() {
		return keyManagementSystem;
	}

	public void setKeyManagementSystem(String keyManagementSystem) {
		this.keyManagementSystem = keyManagementSystem;
	}

	public String getEncryptionPolicyType() {
		return encryptionPolicyType;
	}

	public void setEncryptionPolicyType(String encryptionPolicyType) {
		this.encryptionPolicyType = encryptionPolicyType;
	}

	public String getTokenizationEnabled() {
		return tokenizationEnabled;
	}

	public void setTokenizationEnabled(String tokenizationEnabled) {
		this.tokenizationEnabled = tokenizationEnabled;
	}

	public String getFieldLevelEncryption() {
		return fieldLevelEncryption;
	}

	public void setFieldLevelEncryption(String fieldLevelEncryption) {
		this.fieldLevelEncryption = fieldLevelEncryption;
	}

	public String getEnvelopeEncryptionEnabled() {
		return envelopeEncryptionEnabled;
	}

	public void setEnvelopeEncryptionEnabled(String envelopeEncryptionEnabled) {
		this.envelopeEncryptionEnabled = envelopeEncryptionEnabled;
	}

	public String getKeyVaultLocation() {
		return keyVaultLocation;
	}

	public void setKeyVaultLocation(String keyVaultLocation) {
		this.keyVaultLocation = keyVaultLocation;
	}

	public String getAuditLoggingEnabled() {
		return auditLoggingEnabled;
	}

	public void setAuditLoggingEnabled(String auditLoggingEnabled) {
		this.auditLoggingEnabled = auditLoggingEnabled;
	}

	public String getRotationScheduleCron() {
		return rotationScheduleCron;
	}

	public void setRotationScheduleCron(String rotationScheduleCron) {
		this.rotationScheduleCron = rotationScheduleCron;
	}

	public String getComplianceFramework() {
		return complianceFramework;
	}

	public void setComplianceFramework(String complianceFramework) {
		this.complianceFramework = complianceFramework;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
