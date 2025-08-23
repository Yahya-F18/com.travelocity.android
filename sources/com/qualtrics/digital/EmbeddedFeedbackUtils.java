package com.qualtrics.digital;

import android.R;
import android.content.res.ColorStateList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
class EmbeddedFeedbackUtils {
    static final int BORDER_CORNER_RADIUS = 4;
    static final int BORDER_WIDTH = 2;
    static final int BUTTON_BORDER_MARGIN = 10;
    static final int BUTTON_FONT_SIZE = 16;
    static final int BUTTON_PADDING = 12;
    static final int CUSTOM_EMOJI_BORDER = 40;
    static final String EMBEDDED_FEEDBACK_BACKGROUND_COLOR = "#f5f5f5";
    static final String END_QUESTIONS_TAG = "End";
    static final String FOLLOW_UP_QUESTION_KEY = "FollowUpQuestionText";
    static final String MAIN_QUESTION_KEY = "MainQuestionText";
    static final int MAIN_QUESTION_PADDING = 16;
    static final int MAIN_QUESTION_TOP_PADDING = 8;
    static final String MULTIPLE_CHOICE_KEY_PREFIX = "MultipleChoiceChoicesText_";
    static final int MULTIPLE_CHOICE_OTHER_OPTION_HEIGHT = 40;
    static final int MULTIPLE_CHOICE_OTHER_OPTION_LEFT_PADDING = 30;
    static final int MULTIPLE_CHOICE_OTHER_OPTION_RIGHT_PADDING = 20;
    static final String MULTIPLE_CHOICE_OTHER_TEXT_KEY = "MultipleChoiceOtherText";
    static final int MULTIPLE_CHOICE_PADDING = 10;
    static final int MULTIPLE_CHOICE_QUESTION_BOTTOM_PADDING = 10;
    static final String MULTIPLE_CHOICE_QUESTION_KEY = "MultipleChoiceQuestionText";
    static final int MULTIPLE_CHOICE_RADIO_GROUP_LEFT_MARGIN = 18;
    static final int MULTIPLE_CHOICE_RADIO_GROUP_TOP_MARGIN = 10;
    static final int MULTIPLE_CHOICE_TEXT_SIZE = 18;
    static final int MULTIPLE_CHOICE_TOP_PADDING = 10;
    static final String NO_BUTTON_KEY = "NoButtonText";
    static final String QUESTION_FORMAT_DISPLAY_TEXT = "embedded-feedback-question-format-display-text";
    static final String QUESTION_FORMAT_MULTIPLE_CHOICE = "embedded-feedback-question-format-multiple-choice";
    static final String QUESTION_FORMAT_OPEN_TEXT = "embedded-feedback-question-format-open-text";
    static final String QUESTION_ID_FOLLOW_UP_QUESTION = "embedded-feedback-question-id-follow-up-question";
    static final String QUESTION_ID_MULTIPLE_CHOICE = "embedded-feedback-question-id-multiple-choice-question";
    static final String QUESTION_ID_THANK_YOU_MESSAGE = "embedded-feedback-question-id-thank-you-message";
    static final String QUESTION_STYLE_CUSTOM = "embedded-feedback-emoji-style-custom";
    static final String QUESTION_STYLE_DEFAULT = "embedded-feedback-emoji-style-default";
    static final String QUESTION_STYLE_EMOJI = "embedded-feedback-question-style-emoji";
    static final String QUESTION_STYLE_STARS = "embedded-feedback-question-style-stars";
    static final String QUESTION_STYLE_THUMBS = "embedded-feedback-question-style-thumbs";
    static final String QUESTION_STYLE_YES_NO = "embedded-feedback-question-style-yes-no";
    static final String SUBMIT_BUTTON_TEXT_KEY = "SubmitButtonText";
    static final String THANK_YOU_KEY = "ThankYouMessage";
    static final String THUMBS_DOWN = "ThumbsDown";
    static final String THUMBS_UP = "ThumbsUp";
    static final int THUMB_HEIGHT = 44;
    static final int THUMB_WIDTH = 52;
    static final String YES_BUTTON_KEY = "YesButtonText";
    static final String EXTREMELY_UNHELPFUL = "ExtremelyUnhelpful";
    static final String SOMEWHAT_UNHELPFUL = "SomewhatUnhelpful";
    static final String NEITHER_HELPFUL_NOR_UNHELPFUL = "NeitherHelpfulNorUnhelpful";
    static final String SOMEWHAT_HELPFUL = "SomewhatHelpful";
    static final String EXTREMELY_HELPFUL = "ExtremelyHelpful";
    static final String[] FIVE_POINT_QUESTION_OPTIONS = {EXTREMELY_UNHELPFUL, SOMEWHAT_UNHELPFUL, NEITHER_HELPFUL_NOR_UNHELPFUL, SOMEWHAT_HELPFUL, EXTREMELY_HELPFUL};

    public static List<String> getActiveLocalizedMultipleChoices(EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion, Map<String, Map<String, String>> map, String str) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        while (i14 < embeddedFeedbackCreativeQuestion.Choices.size()) {
            EmbeddedFeedbackChoice embeddedFeedbackChoice = embeddedFeedbackCreativeQuestion.Choices.get(i14);
            i14++;
            String str2 = String.format("%s%s", MULTIPLE_CHOICE_KEY_PREFIX, Integer.valueOf(i14));
            if (embeddedFeedbackChoice.Active && !embeddedFeedbackChoice.CId.equals("Other")) {
                arrayList.add(getTranslation(embeddedFeedbackChoice.Display, map, str, str2));
            }
        }
        return arrayList;
    }

    public static String getCloseTranslation(String str, String str2) {
        Map<String, String> map = EmbeddedFeedbackAccessibilityConstants.CLOSE_LANGUAGES;
        return map.containsKey(str2) ? map.get(str2) : str;
    }

    public static String getFivePointChoiceTranslation(int i14, String str, String str2) {
        if (i14 == 0) {
            Map<String, String> map = EmbeddedFeedbackAccessibilityConstants.ExtremelyUnhelpful_LANGUAGES;
            if (map.containsKey(str2)) {
                return map.get(str2);
            }
        } else if (i14 == 1) {
            Map<String, String> map2 = EmbeddedFeedbackAccessibilityConstants.SomewhatUnhelpful_LANGUAGES;
            if (map2.containsKey(str2)) {
                return map2.get(str2);
            }
        } else if (i14 == 2) {
            Map<String, String> map3 = EmbeddedFeedbackAccessibilityConstants.NeitherHelpfulNorUnhelpful_LANGUAGES;
            if (map3.containsKey(str2)) {
                return map3.get(str2);
            }
        } else if (i14 == 3) {
            Map<String, String> map4 = EmbeddedFeedbackAccessibilityConstants.SomewhatHelpful_LANGUAGES;
            if (map4.containsKey(str2)) {
                return map4.get(str2);
            }
        } else if (i14 == 4) {
            Map<String, String> map5 = EmbeddedFeedbackAccessibilityConstants.ExtremelyHelpful_LANGUAGES;
            if (map5.containsKey(str2)) {
                return map5.get(str2);
            }
        }
        return str;
    }

    public static EmbeddedFeedbackCreativeQuestion getFollowupQuestion(List<EmbeddedFeedbackCreativeQuestion> list) {
        for (EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion : list) {
            if (embeddedFeedbackCreativeQuestion.Format.equals(QUESTION_FORMAT_OPEN_TEXT)) {
                return embeddedFeedbackCreativeQuestion;
            }
        }
        return null;
    }

    public static EmbeddedFeedbackCreativeQuestion getMultipleChoiceQuestion(List<EmbeddedFeedbackCreativeQuestion> list) {
        for (EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion : list) {
            if (embeddedFeedbackCreativeQuestion.Format.equals(QUESTION_FORMAT_MULTIPLE_CHOICE)) {
                return embeddedFeedbackCreativeQuestion;
            }
        }
        return null;
    }

    public static ColorStateList getRadioButtonColorList(int i14) {
        return new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{-12303292, i14});
    }

    public static int getRadioGroupBottomPadding(List<EmbeddedFeedbackCreativeQuestion> list) {
        return getFollowupQuestion(list) == null ? 20 : 40;
    }

    public static EmbeddedFeedbackCreativeQuestion getThankYouMessage(List<EmbeddedFeedbackCreativeQuestion> list) {
        for (EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion : list) {
            if (embeddedFeedbackCreativeQuestion.Format.equals(QUESTION_FORMAT_DISPLAY_TEXT)) {
                return embeddedFeedbackCreativeQuestion;
            }
        }
        return null;
    }

    public static String getThumbsDownTranslation(String str, String str2) {
        Map<String, String> map = EmbeddedFeedbackAccessibilityConstants.THUMBS_DOWN_LANGUAGES;
        return map.containsKey(str2) ? map.get(str2) : str;
    }

    public static String getThumbsUpTranslation(String str, String str2) {
        return EmbeddedFeedbackAccessibilityConstants.THUMBS_UP_LANGUAGES.containsKey(str2) ? EmbeddedFeedbackAccessibilityConstants.THUMBS_UP_LANGUAGES.get(str2) : str;
    }

    public static String getTranslatedMultipleChoiceOtherOption(EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion, Map<String, Map<String, String>> map, String str) {
        if (!embeddedFeedbackCreativeQuestion.Choices.get(r0.size() - 1).CId.equals("Other")) {
            return null;
        }
        if (!embeddedFeedbackCreativeQuestion.Choices.get(r0.size() - 1).Active) {
            return null;
        }
        return getTranslation(embeddedFeedbackCreativeQuestion.Choices.get(r2.size() - 1).Display, map, str, MULTIPLE_CHOICE_OTHER_TEXT_KEY);
    }

    public static String getTranslation(String str, Map<String, Map<String, String>> map, String str2, String str3) {
        try {
            Map<String, String> map2 = map.get(str2);
            if (map2 != null && map2.get("A") != null && Boolean.parseBoolean(map2.get("A")) && map2.get(str3) != null) {
                return map2.get(str3);
            }
        } catch (Exception unused) {
        }
        return str;
    }
}
