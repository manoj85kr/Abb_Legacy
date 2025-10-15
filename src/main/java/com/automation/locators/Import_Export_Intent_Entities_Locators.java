package com.automation.locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Import_Export_Intent_Entities_Locators {

	public static final String sampleFileLink = "//span[contains(text(),'Sample')]";

	public static final String sampleFileDownloadSuccessMessage = "//*[contains(text(),'Sample file downloaded successfully.')]";

	public static final String importExportFileUpload = "//input[@type='file'][contains(@accept,'.zip')]";

	public static final String importExportFileUploadSuccessModal = "//*[contains(text(),'Please click on')]";

	public static final String importExportFileUploadProgressBar = "//*[contains(text(),'Your files is being securely uploaded')]";

	public static final String importExportFileUploadSuccessModalContinueButton = "//span[contains(text(),'Continue')]";

	public static final String listElementImportExportFileUploadIntentSize = "//*[@data-testid='ai-autobot-cardtitle']";

	public static final String listElementEntitiesTabIntentRelatedEntities = "//*[@data-testid='intent-related-entity-testid']";

	public static final String importExportFileInvalidIntentValidEntities = "//*[contains(text(),'Intents should exist or created before respective entities are created')]";

	public static final String entitiesIntentRelatedEntities = "//*[@data-testid='entity-global-entities-testid']";

	public static final String listElementEntitiesIntentRelatedEntities = "//*[contains(text(),'%s')]/parent::div/parent::div/parent::div/parent::div/div/div/div/div[1]/div/div/div";

	public static final String listElementEntitiesIntentRelatedEntitiesSample = "//*[contains(text(),'Sample_26')]";

	public static final String listElementEntitiesIntentRelatedEntitiesRoot = "//*[contains(text(),'Bello_26')]";

	public static final String listElementEntitiesIntentRelatedEntitiesRegex = "//*[contains(text(),'[BELO]')]";

	public static final String workspaceIntentDescription = "//*[@data-testid='intent-description-input']";

	public static final String workspaceEntitiesDescription = "//*[@data-testid='entity-description-input']";

	public static final String backButtonIcon = "//*[@data-testid='autobot-icontitle-back-icon-testId']";

	public static final String unsavedChanges = "//*[contains(text(),'You have unsaved changes')]";

	public static final String unsavedChangesYesButton = "//button/span[contains(text(),'Yes')]";

	public static final String unsavedChangesNoButton = "//button/span[contains(text(),'No')]";

	public static final String listElementEntitiesInIntentRelatedEntitiesExpand = "//*[@data-testid='intent-related-entity-testid']";

	public static final String editSettingsButton = "//*[contains(text(),'Edit Settings')]";

	public static final String entitiesInIntentRelated = "//span[contains(text(), '%s')]/*";

	public static final String importExportFileMoreLimitExceeded = "//*[contains(text(),'Maximum limit for Intent/Entity upload is exceeded.')]";

	public static final String importExportFileMoreThan20LimitExceeded = "//*[contains(text(),'Maximum limit for Intent/Entity upload is exceeded.')]";

	public static final String importExportFileEmptyErrorMessage = "//*[contains(text(),'Intent and Entity config file is missing/not in expected format')]";

	public static final String messageInPopUp = "//*[contains(text(),'%s')]";

	public static final String import_Export_Intent_related_Entities = "//*[@data-testid='intent-related-entity-testid']";

	public static final String descriptionEntity = "//*[contains(text(),'%s')]";

	public static final String importExportFAQFileUploadErrorMessage = "//span[contains(text(),'FAQ/Product Search, Q&A are system generated Intents and cannot be created/updated')]";

	public static final String importExportPrice_RangeFileUploadErrorMessage = "//div[@class='styles_error_container__l0ueD']//span";

	public static final String importExportFileExportButton = "//button/span[contains(text(),'Export')]";

	public static final String importExport_Export_Success_Message = "//*[contains(text(),'Intents and Entities exported successfully')]";

}
