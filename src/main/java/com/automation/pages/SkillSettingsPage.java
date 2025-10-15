package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.utils.PropertyManager;
import com.aventstack.extentreports.ExtentTest;

public class SkillSettingsPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public SkillSettingsPage(WebDriver driver) {
		super(driver);
	}
	
	public String chooseProject(String projectName) {
		return "//div[contains(text(),'" + projectName + "')]";
	}

	public WebElement containsValues(String val) {
		WebElement We = driver.findElement(By.xpath("//*[contains(text(),'" + val + "')]"));
		return We;
	}

	public String workspaceSelector(String name) {
		return "//ul/li[@data-testid='workspace-option-" + name + "']";
	}

	public String contentTagSelector(String name) {
		return "//ul/li[@data-testid='category-option-" + name + "']";
	}

	public boolean To_verify_user_able_to_view_the_Skills_in_the_Skill_Listing_Page() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Settings_icon_in_the_created_skills_in_the_Skill_Listing_Page() {
		return false;
	}

	public boolean To_verify_user_able_to_validate_the_Skills_settings_Icon_matching_with_the_Figma() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Settings_icon_in_the_Skills_in_listing_page() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Settings_Side_Hug_is_appears_upon_clicking() {
		return false;
	}

	public boolean To_verify_user_able_to_close_the_appeared_side_hug_on_clicking_on_the_Close_button() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_Settings_icon_in_the_skills_listing_page_opens_the_Side_hug_again() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Inherit_Agent_Settings_lable_and_Toggle_button_in_the_Side_Hug() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_each_skill_settings_inherit_agent_level_setitings_by_Default() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Inherit_Agent_Settings_Toggle_button_is_in_enabled_and_Toggle_button_is_ON() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_same_settings_in_the_AI_agent_is_reflected_in_the_Inherit_the_agent_level_settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Inherit_Agent_Setting_sub_text_below_as_To_apply_agent_settings_on_your_skill() {
		return false;
	}

	public boolean To_verify_user_able_to_turn_off_the_toggle_button_() {
		return false;
	}

	public boolean To_verify_user_able_to_update_the_settings_upon_turn_off_the_toggle_button() {
		return false;
	}

	public boolean To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Model_dropdown() {
		return false;
	}

	public boolean To_verify_user_able_to_select_the_Model_from_dropdown_values() {
		return false;
	}

	public boolean To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Max_token_Slider() {
		return false;
	}

	public boolean To_verify_user_able_to_slide_the_Max_token_Slider_from_Zero_to_Max_Values_of_2048() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_text_as_Sets_the_maximum_length_of_the_response_higher_values_allow_longer_responses_() {
		return false;
	}

	public boolean To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Temp_Slider() {
		return false;
	}

	public boolean To_verify_user_able_to_slide_the_Temp_Slider_from_Zero_to_Max_Values_of_10() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box_for_Temperature() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_text_as_Adjusts_randomness_in_text_generation_Higher_values_produce_more_creative_outputs_Its_generally_recommended_to_alter_this_or_Topp_but_not_both_() {
		return false;
	}

	public boolean To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Top_P() {
		return false;
	}

	public boolean To_verify_user_able_to_slide_the_Top_P_Slider_from_Zero_to_Max_Values_of_10() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box_for_Top_P() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_text_as_Controls_diversity_in_generation_Lower_values_make_output_more_focused_by_limiting_choices_It_s_generally_recommended_to_alter_this_or_temperature_but_not_both_is_visible_for_Top_P() {
		return false;
	}

	public boolean To_verify_user_able_to_update_the_Time_out_Reponse_in_the_fields() {
		return false;
	}

	public boolean To_verify_user_able_to_view_save_button_is_in_enabled_state_when_settings_are_modified() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Save_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_success_message_on_click_on_save_button_as_Your_skill_XXXXXXX_settings_have_been_saved() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_customized_settings_is_updated_properly_in_the_side_hug() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_customized_settings_is_updated_properly_in_the_side_hug_when_toggle_is_OFF() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Agent_settings_when_the_toggle_Button_is_ON() {
		return false;
	}

	public boolean To_Verify_if_user_clicks_on_the_toggle_button_ON_after_updating_the_Custom_settings_its_will_pick_the_Agent_settings() {
		return false;
	}

	public boolean To_verify_if_user_clicks_on_the_toggle_button_OFF_then_it_will_pick_the_existing_Custom_settings() {
		return false;
	}

	public boolean To_verify_user_unable_to_update_the_settings_once_the_Toggle_button_is_in_ON_and_the_fields_in_the_side_hug_should_be_disabled() {
		return false;
	}

	public boolean To_Verify_updated_Agent_Settings_will_be_applied_to_the_Skills_where_Toggle_is_ON() {
		return false;
	}

	public boolean To_Verify_updated_Agent_Settings_will_not_be_applied_to_the_Skills_where_Toggle_is_OFF() {
		return false;
	}

	public boolean To_verify_user_able_to_view_I_button_near_the_toggle_button() {
		return false;
	}

	public boolean To_verify_user_able_to_mouse_hover_on_the_i_button() {
		return false;
	}

	public boolean To_verify_it_will_shows_the_Model_Temp_TopP_Max_Token_Timeout_Response_values_from_default_setting_when_toggle_button_is_ON() {
		return false;
	}

	public boolean To_verify_user_mouse_hover_on_i_button_after_toggle_button_is_OFF_it_should_show_the_Model_Temp_Top_P_Max_Token_Timeout_Response_values_from_Custom_setting() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Confirmation_Model_for_Unsaved_Changes_when_user_click_on_the_X_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_prompt_as_You_have_unsaved_settings_and_SubText_as_Any_unsaved_settings_will_be_lost_Do_you_want_to_save_before_closing() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_two_buttons_as_Yes_and_No_in_the_unsaved_changes_confirmation() {
		return false;
	}

	public boolean To_verify_if_user_clicks_on_the_No_Button_prompt_will_be_closed_and_Side_hug_will_be_displayed_with_the_existing_changes_as_it_is() {
		return false;
	}

	public boolean To_verify_if_user_clicks_on_the_Yes_Button_prompt_will_be_closed_and_Changes_will_be_lost() {
		return false;
	}

	public boolean To_verify_user_able_override_custom_settings_by_toggling_ON() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_prompt_with_message_as_Custom_Settings_are_already_live() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_sub_text_in_the_prompt_as_Do_you_wish_to_inherit_agent_settings_for_your_skill() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_button_as_No_and_Yes_button() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_No_button_the_prompt_closes_and_Custom_settings_will_not_be_changed() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_Yes_button_the_prompt_closes_and_Custom_settings_will_changed_to_Inherit_Settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_view_the_i_button_with_the_Inherit_settings_changes() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save_button_will_be_in_disabled_state_when_toggle_button_is_in_ON() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_settings_will_be_available_for_preview_only_if_toggle_button_is_in_ON() {
		return false;
	}

	public boolean To_verify_user_will_not_be_able_to_edit_the_settings_when_toggle_is_ON() {
		return false;
	}

	public boolean To_verify_user_able_to_turn_off_setting_toggle_button_to_edit_the_settings_() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_saved_changes_properly_with_updated_settings() {
		return false;
	}

	public boolean To_verify_user_view_the_Save_button_is_in_Disabled_State_for_New_and_Returning_user() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save_button_enabled_when_toggle_is_Off() {
		return false;
	}

	public boolean To_verify_user_able_to_do_changes_in_the_settings_when_toggle_is_Off() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Audit_the_skill_setting_Updated_in_the_Workspace_Audit() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Training_Details_Column_with_the_settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Training_Details_Column_with_Skill_Settings_Updated_when_custom_setting_are_saved() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Training_Details_Column_with_Skill_Settings_Inherited_when_custom_setting_are_saved() {
		return false;
	}

	public boolean To_verify_updated_Setting_for_Inherit_is_properly_updated_in_the_yml_file_in_prompt_editor() {
		return false;
	}

	public boolean To_verify_updated_Setting_for_custom_is_properly_updated_in_the_yml_file_in_prompt_editor() {
		return false;
	}

	public boolean To_verify_Bot_Response_Properly_for_the_Custom_Settings_Skill_() {
		return false;
	}

	public boolean To_Verify_Bot_response_properly_for_the_Inherit_settings_skill() {
		return false;
	}

	public boolean To_verify_Bot_response_based_on_the_settings_in_inference() {
		return false;
	}

	public boolean To_verify_Bot_response_based_on_the_whatsapp_configurations() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Skill_Knowledge_Selection_from_tool_listing_UI() {
		return false;
	}

	public boolean To_verify_user_able_to_click_the_Skill_Knowledge_Selection_from_tool_listing_UI() {
		return false;
	}

	public boolean To_verify_user_able_to_View__Click_on_the_Skill_Knowledge_Selection_available_for_generic_domain() {
		return false;
	}

	public boolean To_verify_user_able_to_View__Click_on_the_Skill_Knowledge_Selection_available_for_commerce_domain() {
		return false;
	}

	public boolean To_verify_user_able_to_enter_and_view_the_FAQ_system_tool()

	{
		return false;
	}

	public boolean To_verify_user_able_to_enter_and_view_the_FAQ_system_tool_in_any_fields_in_the_skills_page()

	{
		return false;
	}

	public boolean To_verify_user_able_to_view_the_added_tools_in_the_speciifed_field() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_created_content_tag_if_user_selects_only_for_Getfaqanswercontenttag() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_tags_inform_of_menu_dropdown_as_in_the_Figma() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_created_content_tag_in_the_content_tab_in_the_menu_dropdown_when_user_selects_only_for_Getfaqanswercontenttag() {
		return false;
	}

	public boolean To_verify_user_able_to_choose_the_content_tags_from_the_dropdown() {
		return false;
	}

	public boolean To_verify_user_will_not_be_able_to_view_the_content_tags_for_other_FAQ_system_tools() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_FAQ_system_tool_() {
		return false;
	}

	public boolean To_verify_user_able_to_get_answer_user_queries_using_FAQ_system_tools() {
		return false;
	}

	public boolean To_verify_user_able_to_get_answer_from_all_content_tags_using_Getfaqanswer() {
		return false;
	}

	public boolean To_verify_user_able_to_view_FAQ_answer_generated_by_Getfaqanswer() {
		return false;
	}

	public boolean To_verify_user_able_to_get_answer_from_specified_content_tags_using_Getfaqanswercontenttag() {
		return false;
	}

	public boolean To_verify_user_able_to_view_FAQ_answer_from_specified_content_tags_using_Getfaqanswercontenttag() {
		return false;
	}

	public boolean To_verify_user_able_to_get_context_from_specified_content_tags_using_Getcontextdata_will_refer_all_content_tags() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_context_from_specified_content_tags_using_Getcontextdata_will_refer_all_content_tags() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_tags_format_when_selecting_Getfaqanswercontenttag__as_per_the_FIgma() {
		return false;
	}

	public boolean To_verify_user_able_to_select_the_specific_tags_on_selecting_the_Getfaqanswercontenttag() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_selected_content_tag_after_the_tool_as_Getfaqanswercontenttag_Debit__Here_Debit_is_the_tag_name() {
		return false;
	}

	public boolean To_verify_user_able_to_select_all_the_content_tag_he_can_choose_Getfaqanswer_to_refer_all_the_tags() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_context_from_specified_content_tags_using_Get_context_data_will_refer_all_content_tags() {
		return false;
	}

	public boolean To_verify_user_able_to_view_available_content_tags_in_tool_listing_UI_for_Getfaqanswercontenttag_tool() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Tool__associated_tag_should_be_added_in_the_required_format_in_skill_instructions_as_per_FIgma() {
		return false;
	}

	public boolean To_verify_Agent_to_refer_all_specific_tags_based_on_tool_selection_while_answering_user_queries() {
		return false;
	}

	public boolean To_verify_user_able_to_select_the_multiple_content_tag_using_the_Getfaqanswercontenttag_tool_in_the_same_field_multiple_times_But_Multi_selection_is_not_available() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Tool_Name_and_Description_on_pressing()

	{
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Tool_Name_and_Description_as_it_is_while_creation_of_Tool_Name_and_Description() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_label_as_System_for_the_System_tools() {
		return false;
	}

	public boolean To_verify_user_will_not_be_able_to_view_the_label_as_System_for_nonsystem_tool() {
		return false;
	}

	public boolean To_verify_user_able_to_view_system_tool_tag_as_per_Figma() {
		return false;
	}

	public boolean To_verify_user_asks_question_is_not_referred_to_the_specific_selected_Content_Tag_Then_Bot_should_respond_as_I_dont_know_the_answer() {
		return false;
	}

	public boolean To_verify_user_asks_questions_which_is_relevant_to_the_training_data_and_user_chooses_the_relevant_content_tag_Then_Bot_should_respond_FAQ_answer_from_All_specific_content_tag_Agent_to_fetch() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Text_box_is_appearing_to_add_prompt_in_the_skills_page() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_prompt_text_box_in_single_text_box_or_Multiple_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_text_box_type_is_appearing_based_on_the_Data_type() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_single_text_box_appears_when_data_type_is_string() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Multiple_text_box_appears_when_data_type_is_List() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Multiple_text_box_when_data_type_is_list_type_in_engagement_rules() {
		return false;
	}

	public boolean To_verify_user_able_to_view_single_text_box_with_Clear_Prompts_and_Save_Button() {
		return false;
	}

	public boolean To_verify_user_will_not_able_to_view_add_or_Delete_rows_option_for_Single_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Add_and_Delete_rows_Options_for_Multiple_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Add_and_Delete_rows_will_be_available_in_the_list_data_type() {
		return false;
	}

	public boolean To_verify_user_able_to_save_skill_instructions_using_the_multiple_text_box_modal() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_saved_instructions_in_the_skills_engagement_rules_() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_serial_number_for_the_saved_instructions_in_the_skill_engagement_rules() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Add_button_in_the_List_type_text_box_() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Add_button_() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_new_Text_box_is_appears_in_the_prompt() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Delete_button_next_to_the_newly_created_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_serial_number_against_the_newly_created_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_scrolling_options_to_view_all_the_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_add_more_than_10_rows_() {
		return false;
	}

	public boolean To_verify_user_will_be_able_to_add_more_than_10_rows() {
		return false;
	}

	public boolean To_verify_Add_button_will_be_enabled_when_it_reaches_10_rows() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save_and_Clear_prompt_buttons() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_Save_button() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Clear_prompts_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Data_is_cleared_when_click_on_the_clear_prompts() {
		return false;
	}

	public boolean To_verify_user_unable_to_save_the_prompt_if_the_content_is_empty() {
		return false;
	}

	public boolean To_verify_user_able_to_enter_the_content_in_the_text_box() {
		return false;
	}

	public boolean To_verify_user_should_not_be_able_to_add_more_than_5000_character_limit() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_error_message_as_Max_5000_Character_limit_is_exceeded_if_exceeds_the_character_limit() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save_and_Add_button_is_in_disabled_status_if_the_error_message_is_appears() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_X_icon_on_the_Modal() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_X_button() {
		return false;
	}

	public boolean To_verify_user_able_to_close_the_prompt_on_click() {
		return false;
	}

	public boolean To_verify_New_returning_user_able_to_view_the_Clear_Prompt_will_be_active_if_any_content_is_present_in_the_text_box() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Clear_Prompt_to_clear_the_data() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Clear_Prompt_button_is_disabled_status_when_there_is_no_data_() {
		return false;
	}

	public boolean To_verify_once_the_data_is_entered_again_Clear_propmt_will_be_active() {
		return false;
	}

	public boolean To_verify_New_returning_user_able_to_view_the_Save_Button_will_be_disabled() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save_Button_will_be_active_once_any_changes_updates_are_done_in_the_text_box() {
		return false;
	}

	public boolean To_verify_data_is_saved_properly() {
		return false;
	}

	public boolean To_verify_user_able_to_add_text_box_when_data_type_returned_is_list() {
		return false;
	}

	public boolean To_verify_user_able_to_delete_text_box_when_data_type_returned_is_list() {
		return false;
	}

	public boolean To_verify_user_not_able_to_add_text_box_when_data_type_returned_is_String() {
		return false;
	}

	public boolean To_verify_user_not_able_to_delete_text_box_when_data_type_returned_is_String() {
		return false;
	}

	public boolean To_verify_user_able_to_view_skill_instructions_in_the_skill_creation_screen_should_be_visible_along_with_the_serial_number() {
		return false;
	}

	public boolean To_verify_user_able_to_add_Max_10_rows__in_a_single_text_box_without_scroll() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Agent_settings_inside_Workspace_Settings_tab() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Agent_settings_only_in_the_Dev_mode() {
		return false;
	}

	public boolean To_verify_user_unable_to_view_the_agent_settings_in_the_Non_dev_mode() {
		return false;
	}

	public boolean To_Verify_user_able_to_view_the_settings_tab() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Workspace_and_Agent_sub_tab_under_settings_Main_Tab() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Cancel_and_Save_Train_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Cancel_and_Save_Train_button_visible_in_both_the_tabs() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Cancel_and_Save_Train_button_in_static_bar_() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Cancel_and_Save_Train_button_in_static_bar_at_the_bottom_of_screen() {
		return false;
	}

	public boolean To_verify_user_able_to_add_the_configurations_in_the_settings_tab() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_cancel_button_enabled() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_cancel_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Unsaved_confirmation_modal_appears() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Unsaved_confirmation_modal_with_Yes_and_No_button() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_Yes_buton_it_will_reset_the_configuration_changes_to_the_original_state() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_No_buton_it_will_navigate_to_the_settings_page_again_with_recent_chages_so_that_user_can_click_on_save_to_proceed_the_settings_savings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Unsaved_confirmation_modal_appears_when_user_switch_to_other_tabs_without_savings() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_Yes_buton_it_will_reset_the_configuration_changes_and_navigates_to_the_tab() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_No_buton_it_will_navigate_to_the_settings_page_again_with__so_that_user_can_click_on_save_to_proceed_the_settings_savings() {
		return false;
	}

	public boolean To_verify_this_changes_will_be_applicable_for_both_the_tabs() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save__Train_button_is_enabled_when_updating_the_settings_in_workspace_settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save_Train_button_is_enabled_when_updating_the_import_intent_entity_file_in_workspace_settings() {
		return false;
	}

	public boolean To_verify_if_new_user_returning_naviagte_to_the_settings__Save__Train_button_will_be_disbaled_untill_there_is_some_changes_happening() {
		return false;
	}

	public boolean To_verify_user_will_not_able_to_view_the_edit_settings_button_() {
		return false;
	}

	public boolean To_verify_Edit_functionality_is_not_required_as_by_default_user_will_be_able_to_change_the_settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Agent_settings_tab_in_disabled_if_no_AI_agent_is_confgured() {
		return false;
	}

	public boolean To_verify_user_able_to_hover_over_the_agent_tab_if_it_disabled_it_shows_message_as_Please_configure_the_AI_agent_to_view_Agent_settings() {
		return false;
	}

	public boolean To_verify_Agent_settings_tab_will_be_enabled_once_the_AI_agents_is_configured() {
		return false;
	}

	public boolean To_Verify_user_able_to_view_the_Cancel_and_Save__Train_button_is_in_disabled_state_by_Default() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Cancel_and_Save__Train_button_is_in_enabled_state_when_user_updates_the_settings() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Save__Train_it_should_save_the_data_properly() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Save__Train_and_Cancel_button_is_in_disabled_state_once_user_saves_the_data() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Green_toast_message_when_save__train_is_successful() {
		return false;
	}

	public boolean To_verify_its_applicable_for_both_the_tabs() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_message_as_Workspace_settings_successfully_updated_for_Workspace_Settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_message_as_Agent_settings_successfully_updated_for_Agent_Settings() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Merged_settings_option_only_if_projects_has_Dev_mode_where_AI_agent_is_enabled() {
		return false;
	}

	public boolean To_verify_user_unable_to_view_the_Merged_settings_option_if_projects_does_not_have_Dev_mode_where_AI_agent_is_not_enabled() {
		return false;
	}

	public boolean To_verify_Toast_message_on_success_of_settings_updation() {
		return false;
	}

	public boolean To_verify_Toast_message_on_success_of_settings_training() {
		return false;
	}

	public boolean To_verify_Toast_message_on_failure_of_settings_updation() {
		return false;
	}

	public boolean To_verify_Toast_message_on_failure_of_settings_training() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Confirmation_modal_to_appear_when_user_make_changes_but_clicks_on_Cancel_or_tries_to_move_away_from_the_settings_sub_tab() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Agent_Settings_tab_will_remain_in_disabled_state_if_no_AI_agent_is_configured() {
		return false;
	}

	public boolean To_verify_system_able_to_validate_the_user_provided_tool_name__Schema_tool_name_should_be_same() {
		return false;
	}

	public boolean To_verify_user_provided_tool_name_and_the_schema_tool_name_is_different_then_it_should_display_a_modal_with_header_name_as_Action_Required() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_sub_text_as_For_better_accuracy_its_mandatory_that_tool_name_in_tool_schema_should_be_same_as_user_provided_tool_name_in_the_modal() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_modal_with_Tool_Name_Details_section_with_User_provided_label_with_the_tool_name_provided_by_user() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_modal_with_Tool_Name_Details_section_with_Schema_label_with_the_tool_name_generate_by_Schema() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_message_as_Would_you_like_to_use_name_provided_in_the_schema_as_the_final_tool_name_in_the_modal() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_additional_text_as_Note_Please_click_on_X_icon_to_close_the_modal_if_you_wish_to_update_names_manually() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Yes_button_in_the_Modal() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_X_button_in_the_Modal() {
		return false;
	}

	public boolean To_verify_user_able_to_Click_the_Yes_button_in_the_Modal() {
		return false;
	}

	public boolean To_verify_user_able_to_view_user_provided_tool_name_will_be_replaced_with_schema_tool_name_on_click_on_the_Yes_button() {
		return false;
	}

	public boolean To_verify_user_clicks_on_the_X_in_the_modal_User_can_update_the_name_manually_in_the_schema_tool_name() {
		return false;
	}

	public boolean To_verify_validation_modal_should_appear_when_user_clicks_on_the_generate_tool_code_button() {
		return false;
	}

	public boolean To_verify_until_the_name_should_be_matched_between_user_and_schema_tool_name_untill_then_it_should_display_the_modal() {
		return false;
	}

	public boolean To_verify_until_name_is_not_matching_it_will_not_generate_the_tool_code_() {
		return false;
	}

	public boolean To_verify_if_the_user_name_and_schema_tool_name_is_matching_then_validation_modal_will_not_appear_and_tool_code_generation_will_progress() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_validation_check_upon_click_on_the_generate_tool_code_button() {
		return false;
	}

	public boolean To_verify_user_able_to_click_Yes_to_proceed_on_the_modal_then_user_provided_name_should_get_automatically_updated_with_schema_name() {
		return false;
	}

	public boolean To_verify_user_able_to_view_modal_will_close_and_updated_names_will_be_visible_in_the_UI() {
		return false;
	}

	public boolean To_verify_user_able_to_update_names_manually_upon_clicking_on_X_on_the_modal() {
		return false;
	}

	public boolean To_verify_user_will_not_able_to_view_the_validation_modal_when_both_name_are_same_then_validation_will_pass() {
		return false;
	}

	public boolean To_verify_Validation_will_be_pass_only_when_user_provided_and_schema_tool_name_is_same() {
		return false;
	}

	public boolean To_verify_basic__advanced_scraper_options_for_website_training() {
		return false;
	}

	public boolean To_verify_basic__advanced_scraper_options_for_website_training_will_be_available_for_all_Projects_Dev_NonDev() {
		return false;
	}

	public boolean To_verify_user_able_to_scrap_simple_websites_using_basic_scraper_options() {
		return false;
	}

	public boolean To_verify_user_able_to_scrap_complex_websites_using_advanced_scraper_options() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_Text_in_the_I_button_Scraper_label() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_text_on_hover_the_i_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_message_as_When_to_use_Basic_Recommended_when_there_is_a_simple_website_Use_it_for_first_time_training_If_training_is_failing_repeatedly_or_accuracy_is_less_then_only_move_to_AdvancedAdvanced_Recommended_for_more_complex_websites_JS_enabled__dynamic_content() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_changes_available_in_the_Workspace_Audit() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_record_in_the_Workspace_Audit_and__on_click_side_hug_appears() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_WebSite_Scraper_field_below_Website_links_in_side_hug() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Module_name_as_Content() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Scrapping_Type_in_the_Website_Scraper_field_in_the_side_hug() {
		return false;
	}

	public boolean To_verify_if_user_choose_Scraper_as_Basic__In_workspace_audit_it_displayed_as_Basic() {
		return false;
	}

	public boolean To_verify_if_user_choose_Scraper_as_Advanced__In_workspace_audit_it_displayed_as_Advanced() {
		return false;
	}

	public boolean To_verify_user_able_to_use_Advanced_option_which_uses_firecrawl_scraper_for_all_the_URL_added_for_training() {
		return false;
	}

	public boolean To_verify_user_able_to_use_complex_urls_to_train_using_Advanced_options() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_side_hug_when_user_clicks_on_the_record_in_workspace_Audit() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Module_as_Content() {
		return false;
	}

	public boolean To_verify_user_able_to_view_a_new_field_as_WebSite_Scraper() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Advance_Pdf_Parser_options() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Advance_Pdf_Parser_options_are_Basic_and_Advanced() {
		return false;
	}

	public boolean To_verify_user_able_to_use_the_options_for_PDF_parsing() {
		return false;
	}

	public boolean To_verify_user_able_to_train_the_pdf_using_these_parsing_option() {
		return false;
	}

	public boolean To_verify_user_able_to_use_pdf_parser_by_default_with_basic_option() {
		return false;
	}

	public boolean To_verify_user_able_to_view_prompt_appears_when_uploading_the_pdf() {
		return false;
	}

	public boolean To_verify_user_able_to_view_checkbox_with_Multiselect_in_the_advanced_column_if_pdf_requires_advanced_parsing() {
		return false;
	}

	public boolean To_verify_user_able_to_view_checkbox_with_SelectAll_in_the_advanced_column_if_pdf_requires_advanced_parsing() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Multiselect_in_the_advanced_column_if_pdf_requires_advanced_parsing() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_checkbox_with_SelectAll_in_the_advanced_column_if_pdf_requires_advanced_parsing() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_message_as_Select_the_Advanced_option_for_PDFs_containing_images_and_tabular_data_as_this_may_increase_training_time_and_incur_additional_LLM_cost() {
		return false;
	}

	public boolean To_verify_user_can_select_the_checkbox_when_user_wants_to_go_for_advanced_PDF_parser() {
		return false;
	}

	public boolean To_verify_user_can_go_for_basic_pdf_parser_if_user_not_clicks_on_the_Checkbox() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the__Advanced_selection_will_not_be_present_for_other_format_like_csv_text() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_advanced_selection_will_be_only_for_the_PDF_format() {
		return false;
	}

	public boolean To_verify_user_able_to_view_Submit_button_in_Upload_UI() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_features_enabled_for_all_project_like_Dev_or_NonDev() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_X_on_the_prompt_and_Click_on_the_X_button() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Prompt_for_unsaved_changes_when_user_made_changes_in_the_prompt() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_cancel_will_stay_on_the_prompt() {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_Confirm_will_close_the_prompt_() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_helper_message_as_Default_Parsing_option_for_all_the_pdf_files_is_Basic_Simple_pdfs_which_contains_some_images_and_mainly_text_can_be_easily_parsed_without_Advanced_option_Use_Advanced_option_only_when_PDF_contains_lots_of_images_and_nested_tabular_data_High_training_time_as_compared_to_Basic() {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Advanced_parser_to_be_available_for_pdf_format_only() {
		return false;
	}

	public boolean To_veruify_user_able_to_parsed_the_Pdf_with_advanced_option_when_checkbox_is_selected_in_Advanced_column() {
		return false;
	}

	public boolean To_veruify_user_able_to_parsed_the_Pdf_with_basic_option_current_implementation_when_checkbox_is_not_selected_in_Advanced_column() {
		return false;
	}
}
