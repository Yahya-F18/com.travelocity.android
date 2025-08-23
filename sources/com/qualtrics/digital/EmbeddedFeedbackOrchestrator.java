package com.qualtrics.digital;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.qualtrics.C19851R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
class EmbeddedFeedbackOrchestrator {
    String actionSetID;
    final ClientCallbackUtils clientCallbackUtils;
    Context context;
    String creativeID;
    String currentLangCode;
    TypedArray embeddedFeedbackStyle;
    String[] fivePointQuestionDescriptions;
    EmbeddedFeedbackCreativeQuestion followupQuestion;
    DialogC18873a followupQuestionDialog;
    EmbeddedFeedbackCreativeQuestion initialQuestion;
    DialogC18873a initialQuestionDialog;
    String interceptID;
    int[] multipleChoiceIds;
    EmbeddedFeedbackCreativeQuestion multipleChoiceQuestion;
    List<RadioButton> multipleChoiceRadioButtons;
    int noButtonWidth;
    EmbeddedFeedbackCreativeOptions options;
    EmbeddedFeedbackResponseManager responseManager;
    SiteInterceptService siteInterceptService;
    DialogC18873a thankYouMessageDialog;
    String[] thumbsDescriptions;
    int yesButtonWidth;
    int[] fivePointQuestionIconIds = {C19851R.id.extremely_unhelpful, C19851R.id.somewhat_unhelpful, C19851R.id.neither_helpful_nor_unhelpful, C19851R.id.somewhat_helpful, C19851R.id.extremely_helpful};
    int[] thumbsButtonIDs = {C19851R.id.thumbs_up, C19851R.id.thumbs_down};
    int[] textButtonIDs = {C19851R.id.yes_button, C19851R.id.no_button};
    int screenHeight = Resources.getSystem().getDisplayMetrics().heightPixels;
    int screenWidth = Resources.getSystem().getDisplayMetrics().widthPixels;

    public EmbeddedFeedbackOrchestrator(Context context, EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions, Properties properties, SiteInterceptService siteInterceptService, String str, String str2, String str3, EmbeddedFeedbackResponseManager embeddedFeedbackResponseManager) throws Resources.NotFoundException {
        this.options = embeddedFeedbackCreativeOptions;
        this.context = context;
        String string = properties.getString("Q_Language");
        this.currentLangCode = string;
        if (string == null) {
            this.currentLangCode = Locale.getDefault().toLanguageTag() != null ? Locale.getDefault().toLanguageTag() : "Default";
        }
        this.currentLangCode = this.currentLangCode.toUpperCase();
        this.fivePointQuestionDescriptions = new String[]{context.getResources().getString(C19851R.string.extremely_unhelpful), context.getResources().getString(C19851R.string.somewhat_unhelpful), context.getResources().getString(C19851R.string.neither_helpful_nor_unhelpful), context.getResources().getString(C19851R.string.somewhat_helpful), context.getResources().getString(C19851R.string.extremely_helpful)};
        this.thumbsDescriptions = new String[]{context.getResources().getString(C19851R.string.thumbs_up), context.getResources().getString(C19851R.string.thumbs_down)};
        this.responseManager = embeddedFeedbackResponseManager;
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(C19851R.array.multiple_choice_ids);
        this.multipleChoiceIds = new int[typedArrayObtainTypedArray.length()];
        for (int i14 = 0; i14 < typedArrayObtainTypedArray.length(); i14++) {
            this.multipleChoiceIds[i14] = typedArrayObtainTypedArray.getResourceId(i14, 0);
        }
        typedArrayObtainTypedArray.recycle();
        this.embeddedFeedbackStyle = context.obtainStyledAttributes(C19851R.style.Qualtrics_MobileEmbeddedFeedback_Theme, new int[]{R.attr.color, R.attr.editTextColor});
        this.siteInterceptService = siteInterceptService;
        this.actionSetID = str2;
        this.creativeID = str3;
        this.interceptID = str;
        this.clientCallbackUtils = ClientCallbackUtils.instance();
    }

    private void addEmojisToDialogView() {
        LinearLayout linearLayout = (LinearLayout) this.initialQuestionDialog.findViewById(C19851R.id.icon_view);
        for (final int i14 = 0; i14 < this.fivePointQuestionDescriptions.length; i14++) {
            ImageButton defaultEmojiButton = this.options.Questions.get(0).Appearance.Style.equals("embedded-feedback-emoji-style-default") ? getDefaultEmojiButton(linearLayout, EmbeddedFeedbackUtils.getFivePointChoiceTranslation(i14, this.fivePointQuestionDescriptions[i14], this.currentLangCode), EmbeddedFeedbackUtils.FIVE_POINT_QUESTION_OPTIONS[i14]) : getCustomEmojiButton(linearLayout, EmbeddedFeedbackUtils.getFivePointChoiceTranslation(i14, this.fivePointQuestionDescriptions[i14], this.currentLangCode), EmbeddedFeedbackUtils.FIVE_POINT_QUESTION_OPTIONS[i14]);
            defaultEmojiButton.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EmbeddedFeedbackOrchestrator.this.onInitialQuestionAnswered(i14);
                }
            });
            defaultEmojiButton.setId(this.fivePointQuestionIconIds[i14]);
            linearLayout.addView(defaultEmojiButton);
        }
        linearLayout.setGravity(17);
    }

    private void addStarsToDialogView() throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) this.initialQuestionDialog.findViewById(C19851R.id.icon_view);
        final int i14 = 0;
        while (true) {
            String[] strArr = this.fivePointQuestionDescriptions;
            if (i14 >= strArr.length) {
                linearLayout.setGravity(17);
                return;
            }
            ImageButton starButton = getStarButton(linearLayout, EmbeddedFeedbackUtils.getFivePointChoiceTranslation(i14, strArr[i14], this.currentLangCode));
            starButton.setId(this.fivePointQuestionIconIds[i14]);
            starButton.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EmbeddedFeedbackOrchestrator.this.onInitialQuestionAnswered(i14);
                }
            });
            linearLayout.addView(starButton);
            i14++;
        }
    }

    private void addThumbsToDialogView() {
        LinearLayout linearLayout = (LinearLayout) this.initialQuestionDialog.findViewById(C19851R.id.icon_view);
        linearLayout.setGravity(17);
        ImageButton imageButtonCreateThumbButton = createThumbButton(linearLayout, EmbeddedFeedbackUtils.getThumbsUpTranslation(this.thumbsDescriptions[0], this.currentLangCode), "ThumbsUp");
        imageButtonCreateThumbButton.setId(this.thumbsButtonIDs[0]);
        imageButtonCreateThumbButton.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmbeddedFeedbackOrchestrator.this.onInitialQuestionAnswered(0);
            }
        });
        linearLayout.addView(imageButtonCreateThumbButton);
        ImageButton imageButtonCreateThumbButton2 = createThumbButton(linearLayout, EmbeddedFeedbackUtils.getThumbsDownTranslation(this.thumbsDescriptions[1], this.currentLangCode), "ThumbsDown");
        imageButtonCreateThumbButton2.setId(this.thumbsButtonIDs[1]);
        imageButtonCreateThumbButton2.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmbeddedFeedbackOrchestrator.this.onInitialQuestionAnswered(1);
            }
        });
        linearLayout.addView(imageButtonCreateThumbButton2);
    }

    private void addYesNoButtonsToDialogView() {
        LinearLayout linearLayout = (LinearLayout) this.initialQuestionDialog.findViewById(C19851R.id.icon_view);
        linearLayout.setGravity(17);
        final Button buttonCreateYesNoButton = createYesNoButton(linearLayout, EmbeddedFeedbackUtils.getTranslation(this.options.Questions.get(0).Choices.get(0).Display, this.options.Translations, this.currentLangCode, "YesButtonText"));
        buttonCreateYesNoButton.setId(this.textButtonIDs[0]);
        buttonCreateYesNoButton.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmbeddedFeedbackOrchestrator.this.onInitialQuestionAnswered(0);
            }
        });
        final Button buttonCreateYesNoButton2 = createYesNoButton(linearLayout, EmbeddedFeedbackUtils.getTranslation(this.options.Questions.get(0).Choices.get(1).Display, this.options.Translations, this.currentLangCode, "NoButtonText"));
        buttonCreateYesNoButton2.setId(this.textButtonIDs[1]);
        buttonCreateYesNoButton2.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EmbeddedFeedbackOrchestrator.this.onInitialQuestionAnswered(1);
            }
        });
        buttonCreateYesNoButton.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.6
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                EmbeddedFeedbackOrchestrator.this.yesButtonWidth = buttonCreateYesNoButton.getWidth();
                buttonCreateYesNoButton.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        buttonCreateYesNoButton2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.7
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                EmbeddedFeedbackOrchestrator.this.noButtonWidth = buttonCreateYesNoButton2.getWidth();
                EmbeddedFeedbackOrchestrator embeddedFeedbackOrchestrator = EmbeddedFeedbackOrchestrator.this;
                int i14 = embeddedFeedbackOrchestrator.yesButtonWidth;
                int i15 = embeddedFeedbackOrchestrator.noButtonWidth;
                if (i14 > i15) {
                    buttonCreateYesNoButton2.setWidth(i14);
                } else {
                    buttonCreateYesNoButton.setWidth(i15);
                }
                buttonCreateYesNoButton2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        linearLayout.addView(buttonCreateYesNoButton);
        linearLayout.addView(buttonCreateYesNoButton2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeDialog(DialogC18873a dialogC18873a, boolean z14) {
        if (z14) {
            checkAndSubmitResponse();
        }
        if (dialogC18873a != null) {
            dialogC18873a.cancel();
        }
    }

    private void configureCloseButton(View view, final DialogC18873a dialogC18873a, final boolean z14) {
        ImageButton imageButton = (ImageButton) view.findViewById(C19851R.id.close_button);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmbeddedFeedbackOrchestrator.this.closeDialog(dialogC18873a, z14);
                EmbeddedFeedbackOrchestrator.this.notifyListenerOfDialogClose();
            }
        });
        imageButton.setContentDescription(EmbeddedFeedbackUtils.getCloseTranslation("Close", this.currentLangCode));
    }

    private void configureFollowupQuestionLookAndFeelViews(View view, EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion) {
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestion.QuestionText, this.options.Translations, this.currentLangCode, "FollowUpQuestionText");
        TextView textView = (TextView) view.findViewById(C19851R.id.followup_question_text);
        textView.setTypeface(null, 1);
        textView.setText(translation);
        textView.setTextColor(Color.parseColor(embeddedFeedbackCreativeQuestion.Appearance.QuestionTextColor));
        textView.setContentDescription(translation);
        textView.setVisibility(0);
        EditText editText = (EditText) view.findViewById(C19851R.id.open_text_input);
        editText.setImeOptions(6);
        editText.setRawInputType(1);
        editText.getBackground().setColorFilter(this.embeddedFeedbackStyle.getColor(0, Color.parseColor("#f5f5f5")), PorterDuff.Mode.SRC_ATOP);
        editText.setHint(translation);
        editText.setVisibility(0);
    }

    private int convertDpToPixel(float f14) {
        return DisplayUtils.convertDpToPixel(f14, this.context.getResources());
    }

    private Drawable createTextButtonDrawable(String str) {
        int color = Color.parseColor(this.options.Questions.get(0).Appearance.ButtonBorderColor);
        int color2 = Color.parseColor(this.options.Questions.get(0).Appearance.ButtonFillColor);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color2);
        gradientDrawable.setCornerRadius(convertDpToPixel(4.0f));
        gradientDrawable.setStroke(convertDpToPixel(2.0f), color);
        return gradientDrawable;
    }

    private ImageButton createThumbButton(View view, String str, String str2) {
        int color = Color.parseColor(this.options.Questions.get(0).Appearance.BorderColor);
        int color2 = Color.parseColor(this.options.Questions.get(0).Appearance.FillColor);
        Drawable[] drawableArr = new Drawable[2];
        ImageButton imageButton = new ImageButton(view.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(convertDpToPixel(52.0f), convertDpToPixel(44.0f));
        str2.getClass();
        if (str2.equals("ThumbsDown")) {
            drawableArr[0] = this.context.getResources().getDrawable(C19851R.drawable.thumbs_down_background);
            drawableArr[1] = this.context.getResources().getDrawable(C19851R.drawable.thumbs_down_border);
        } else if (str2.equals("ThumbsUp")) {
            drawableArr[0] = this.context.getResources().getDrawable(C19851R.drawable.thumbs_up_background);
            drawableArr[1] = this.context.getResources().getDrawable(C19851R.drawable.thumbs_up_border);
            layoutParams.setMargins(0, 0, convertDpToPixel(32.0f), 0);
        }
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawable.setColorFilter(color2, mode);
        drawableArr[1].setColorFilter(color, mode);
        imageButton.setContentDescription(str);
        imageButton.setImageDrawable(new LayerDrawable(drawableArr));
        imageButton.setScaleType(ImageView.ScaleType.CENTER);
        imageButton.setLayoutParams(layoutParams);
        imageButton.setBackgroundColor(-1);
        return imageButton;
    }

    private Button createYesNoButton(View view, String str) {
        int color = Color.parseColor(this.options.Questions.get(0).Appearance.ButtonTextColor);
        Button button = new Button(view.getContext());
        button.setText(str);
        button.setContentDescription(str);
        button.setTextColor(color);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = convertDpToPixel(10.0f);
        layoutParams.leftMargin = convertDpToPixel(10.0f);
        button.setTextSize(16.0f);
        button.setLayoutParams(layoutParams);
        button.setGravity(17);
        button.setPadding(convertDpToPixel(12.0f), 0, convertDpToPixel(12.0f), 0);
        button.setBackground(createTextButtonDrawable(str));
        return button;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void displayIcons() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.qualtrics.digital.EmbeddedFeedbackCreativeOptions r0 = r4.options
            java.util.List<com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion> r0 = r0.Questions
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r0 = (com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion) r0
            java.lang.String r0 = r0.Style
            r0.getClass()
            int r2 = r0.hashCode()
            r3 = -1
            switch(r2) {
                case -2138069019: goto L3b;
                case 1991005960: goto L30;
                case 2004130595: goto L25;
                case 2016643803: goto L1a;
                default: goto L18;
            }
        L18:
            r1 = r3
            goto L44
        L1a:
            java.lang.String r1 = "embedded-feedback-question-style-thumbs"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L23
            goto L18
        L23:
            r1 = 3
            goto L44
        L25:
            java.lang.String r1 = "embedded-feedback-question-style-stars"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2e
            goto L18
        L2e:
            r1 = 2
            goto L44
        L30:
            java.lang.String r1 = "embedded-feedback-question-style-emoji"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L39
            goto L18
        L39:
            r1 = 1
            goto L44
        L3b:
            java.lang.String r2 = "embedded-feedback-question-style-yes-no"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L44
            goto L18
        L44:
            switch(r1) {
                case 0: goto L59;
                case 1: goto L55;
                case 2: goto L51;
                case 3: goto L4d;
                default: goto L47;
            }
        L47:
            java.lang.String r4 = "Qualtrics: Invalid question style"
            com.qualtrics.digital.QualtricsLog.logError(r4)
            return
        L4d:
            r4.addThumbsToDialogView()
            return
        L51:
            r4.addStarsToDialogView()
            return
        L55:
            r4.addEmojisToDialogView()
            return
        L59:
            r4.addYesNoButtonsToDialogView()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.displayIcons():void");
    }

    private void displayInitialQuestion() {
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion = this.options.Questions.get(0);
        this.initialQuestion = embeddedFeedbackCreativeQuestion;
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestion.QuestionText, this.options.Translations, this.currentLangCode, "MainQuestionText");
        DialogC18873a dialogC18873a = new DialogC18873a(this.context, C19851R.style.BottomSheetDialog);
        this.initialQuestionDialog = dialogC18873a;
        dialogC18873a.setCancelable(false);
        View viewInflate = ((Activity) this.context).getLayoutInflater().inflate(C19851R.layout.embedded_feedback_initial_question, (ViewGroup) null);
        configureCloseButton(viewInflate, this.initialQuestionDialog, false);
        TextView textView = (TextView) viewInflate.findViewById(C19851R.id.question_text);
        textView.setTypeface(null, 1);
        textView.setText(translation);
        textView.setTextColor(Color.parseColor(this.options.Questions.get(0).Appearance.QuestionTextColor));
        textView.setContentDescription(translation);
        textView.setLayoutParams(getInitialQuestionLayoutParams());
        this.initialQuestionDialog.setContentView(viewInflate);
        this.initialQuestionDialog.setTitle(C19851R.string.qualtrics_dialog_text);
        viewInflate.measure(0, 0);
        if (viewInflate.getMeasuredHeight() < this.screenHeight * 0.3d) {
            viewInflate.getLayoutParams().height = (this.screenHeight * 30) / 100;
            viewInflate.requestLayout();
        }
        this.initialQuestionDialog.show();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.widget.ImageButton getCustomEmojiButton(android.view.View r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.getCustomEmojiButton(android.view.View, java.lang.String, java.lang.String):android.widget.ImageButton");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.widget.ImageButton getDefaultEmojiButton(android.view.View r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            android.widget.ImageButton r0 = new android.widget.ImageButton
            android.content.Context r4 = r4.getContext()
            r0.<init>(r4)
            r6.getClass()
            int r4 = r6.hashCode()
            r1 = 0
            r2 = -1
            switch(r4) {
                case -2097126077: goto L43;
                case -276179548: goto L38;
                case -123347653: goto L2d;
                case 215243466: goto L22;
                case 2093168363: goto L17;
                default: goto L15;
            }
        L15:
            r4 = r2
            goto L4d
        L17:
            java.lang.String r4 = "SomewhatUnhelpful"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L20
            goto L15
        L20:
            r4 = 4
            goto L4d
        L22:
            java.lang.String r4 = "ExtremelyUnhelpful"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L2b
            goto L15
        L2b:
            r4 = 3
            goto L4d
        L2d:
            java.lang.String r4 = "NeitherHelpfulNorUnhelpful"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L36
            goto L15
        L36:
            r4 = 2
            goto L4d
        L38:
            java.lang.String r4 = "SomewhatHelpful"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L41
            goto L15
        L41:
            r4 = 1
            goto L4d
        L43:
            java.lang.String r4 = "ExtremelyHelpful"
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L4c
            goto L15
        L4c:
            r4 = r1
        L4d:
            switch(r4) {
                case 0: goto L6e;
                case 1: goto L68;
                case 2: goto L62;
                case 3: goto L5c;
                case 4: goto L56;
                default: goto L50;
            }
        L50:
            java.lang.String r4 = "Invalid buttonType received for default emoji"
            com.qualtrics.digital.QualtricsLog.logError(r4)
            goto L73
        L56:
            int r4 = com.qualtrics.C19851R.drawable.somewhat_unhelpful_default_emoji
            r0.setImageResource(r4)
            goto L73
        L5c:
            int r4 = com.qualtrics.C19851R.drawable.extremely_unhelpful_default_emoji
            r0.setImageResource(r4)
            goto L73
        L62:
            int r4 = com.qualtrics.C19851R.drawable.neither_helpful_nor_unhelpful_default_emoji
            r0.setImageResource(r4)
            goto L73
        L68:
            int r4 = com.qualtrics.C19851R.drawable.somewhat_helpful_default_emoji
            r0.setImageResource(r4)
            goto L73
        L6e:
            int r4 = com.qualtrics.C19851R.drawable.extremely_helpful_default_emoji
            r0.setImageResource(r4)
        L73:
            r0.setContentDescription(r5)
            int r3 = r3.screenWidth
            int r3 = r3 * 5
            int r3 = r3 / 100
            r0.setPadding(r1, r1, r3, r1)
            r0.setBackgroundColor(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.getDefaultEmojiButton(android.view.View, java.lang.String, java.lang.String):android.widget.ImageButton");
    }

    private RadioButton getMultipleChoiceRadioButton(String str, int i14, int i15, int i16, int i17) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, convertDpToPixel(10.0f));
        RadioButton radioButton = new RadioButton(this.context);
        radioButton.setText(str);
        radioButton.setTextSize(2, 18.0f);
        radioButton.setTextColor(i14);
        radioButton.setId(i16);
        radioButton.setTag(Integer.valueOf(i17));
        radioButton.setLayoutParams(layoutParams);
        radioButton.setButtonTintList(EmbeddedFeedbackUtils.getRadioButtonColorList(i15));
        radioButton.setPadding(0, convertDpToPixel(10.0f), 0, convertDpToPixel(10.0f));
        return radioButton;
    }

    @SuppressLint({"ResourceType"})
    private EditText getOtherOptionEditText() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(convertDpToPixel(30.0f), 0, convertDpToPixel(20.0f), 0);
        EditText editText = new EditText(this.context);
        editText.setId(C19851R.id.other_option_edit_text);
        editText.setHeight(convertDpToPixel(40.0f));
        editText.setLayoutParams(layoutParams);
        editText.setEnabled(false);
        editText.setVisibility(0);
        editText.setImeOptions(6);
        editText.setRawInputType(1);
        editText.setBackgroundResource(C19851R.drawable.rounded_rectangle);
        editText.getBackground().setColorFilter(this.embeddedFeedbackStyle.getColor(0, Color.parseColor("#f5f5f5")), PorterDuff.Mode.SRC_ATOP);
        editText.setTextColor(this.embeddedFeedbackStyle.getColor(1, DefaultPolylineConfiguration.color));
        return editText;
    }

    private ImageButton getStarButton(View view, String str) throws Resources.NotFoundException {
        int color = Color.parseColor(this.options.Questions.get(0).Appearance.StarsColor);
        Drawable drawable = this.context.getResources().getDrawable(C19851R.drawable.star_fill);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawable.setColorFilter(-1, mode);
        Drawable drawable2 = this.context.getResources().getDrawable(C19851R.drawable.star_border);
        drawable2.setColorFilter(color, mode);
        ImageButton imageButton = new ImageButton(view.getContext());
        imageButton.setContentDescription(str);
        imageButton.setImageDrawable(new LayerDrawable(new Drawable[]{drawable, drawable2}));
        imageButton.setPadding(0, 0, (this.screenWidth * 5) / 100, 0);
        imageButton.setBackgroundColor(-1);
        return imageButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyListenerOfDialogClose() {
        this.clientCallbackUtils.callEmbeddedFeedbackOnCloseListener();
        Activity activity = (Activity) this.context;
        if (activity instanceof QualtricsEmbeddedFeedbackActivity) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInitialQuestionAnswered(int r10) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.onInitialQuestionAnswered(int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRadioButtonClicked(int i14, int i15, View view) {
        EditText editText = (EditText) view.findViewById(C19851R.id.other_option_edit_text);
        if (editText != null) {
            editText.setEnabled(false);
            int[] iArr = this.multipleChoiceIds;
            if (i15 == iArr[iArr.length - 1]) {
                editText.setEnabled(true);
            }
        }
        for (int i16 = 0; i16 < this.multipleChoiceRadioButtons.size(); i16++) {
            RadioButton radioButton = this.multipleChoiceRadioButtons.get(i16);
            if (radioButton.getId() == i15) {
                radioButton.setBackgroundColor(i14);
                radioButton.getBackground().setAlpha(50);
            } else {
                radioButton.setBackgroundColor(-1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void checkAndSubmitResponse() {
        /*
            r5 = this;
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r0 = r5.followupQuestion
            if (r0 == 0) goto L1f
            com.google.android.material.bottomsheet.a r0 = r5.followupQuestionDialog
            int r1 = com.qualtrics.C19851R.id.open_text_input
            android.view.View r0 = r0.findViewById(r1)
            android.widget.EditText r0 = (android.widget.EditText) r0
            com.qualtrics.digital.EmbeddedFeedbackResponseManager r1 = r5.responseManager
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r2 = r5.followupQuestion
            java.lang.String r2 = r2.SurveyQuestionId
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r1.addToResponse(r2, r0)
        L1f:
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r0 = r5.multipleChoiceQuestion
            if (r0 == 0) goto La1
            com.google.android.material.bottomsheet.a r0 = r5.followupQuestionDialog
            int r1 = com.qualtrics.C19851R.id.multiple_choice_radio_group
            android.view.View r0 = r0.findViewById(r1)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            com.google.android.material.bottomsheet.a r1 = r5.followupQuestionDialog
            int r0 = r0.getCheckedRadioButtonId()
            android.view.View r0 = r1.findViewById(r0)
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            java.lang.String r1 = "%s"
            if (r0 == 0) goto L7e
            int r2 = r0.getId()
            int[] r3 = r5.multipleChoiceIds
            int r4 = r3.length
            int r4 = r4 + (-1)
            r3 = r3[r4]
            if (r2 != r3) goto L7e
            com.google.android.material.bottomsheet.a r2 = r5.followupQuestionDialog
            int r3 = com.qualtrics.C19851R.id.other_option_edit_text
            android.view.View r2 = r2.findViewById(r3)
            android.widget.EditText r2 = (android.widget.EditText) r2
            com.qualtrics.digital.EmbeddedFeedbackResponseManager r3 = r5.responseManager
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r4 = r5.multipleChoiceQuestion
            java.lang.String r4 = r4.SurveyQuestionId
            java.lang.Object r0 = r0.getTag()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = java.lang.String.format(r1, r0)
            android.text.Editable r1 = r2.getText()
            java.lang.String r1 = r1.toString()
            r3.addMultipleChoiceTextResponse(r4, r0, r1)
            goto La1
        L7e:
            if (r0 == 0) goto La1
            com.qualtrics.digital.EmbeddedFeedbackResponseManager r2 = r5.responseManager
            com.qualtrics.digital.EmbeddedFeedbackCreativeQuestion r3 = r5.multipleChoiceQuestion
            java.lang.String r3 = r3.SurveyQuestionId
            java.lang.Object r0 = r0.getTag()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = java.lang.String.format(r1, r0)
            r2.addToResponse(r3, r0)
        La1:
            com.qualtrics.digital.EmbeddedFeedbackResponseManager r5 = r5.responseManager
            r5.postResponse()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.checkAndSubmitResponse():void");
    }

    public void configureMultipleChoiceQuestionViews(final View view, EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion) {
        String translation = EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackCreativeQuestion.QuestionText, this.options.Translations, this.currentLangCode, "MultipleChoiceQuestionText");
        int color = Color.parseColor(this.options.Questions.get(0).Appearance.QuestionTextColor);
        final int color2 = Color.parseColor(embeddedFeedbackCreativeQuestion.Appearance.RadioButtonFillColor);
        TextView textView = (TextView) view.findViewById(C19851R.id.multiple_choice_question_text);
        textView.setVisibility(0);
        textView.setTypeface(null, 1);
        textView.setText(translation);
        textView.setTextColor(color);
        textView.setContentDescription(translation);
        textView.setPadding(0, 0, 0, 10);
        List<String> activeLocalizedMultipleChoices = EmbeddedFeedbackUtils.getActiveLocalizedMultipleChoices(embeddedFeedbackCreativeQuestion, this.options.Translations, this.currentLangCode);
        this.multipleChoiceRadioButtons = new ArrayList();
        RadioGroup radioGroup = (RadioGroup) view.findViewById(C19851R.id.multiple_choice_radio_group);
        radioGroup.setPadding(18, convertDpToPixel(10.0f), 0, convertDpToPixel(EmbeddedFeedbackUtils.getRadioGroupBottomPadding(this.options.Questions)));
        radioGroup.setVisibility(0);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.10
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup2, int i14) {
                EmbeddedFeedbackOrchestrator.this.onRadioButtonClicked(color2, i14, view);
            }
        });
        int i14 = 0;
        while (i14 < activeLocalizedMultipleChoices.size()) {
            EmbeddedFeedbackOrchestrator embeddedFeedbackOrchestrator = this;
            RadioButton multipleChoiceRadioButton = embeddedFeedbackOrchestrator.getMultipleChoiceRadioButton(activeLocalizedMultipleChoices.get(i14), color, color2, this.multipleChoiceIds[i14], i14);
            embeddedFeedbackOrchestrator.multipleChoiceRadioButtons.add(multipleChoiceRadioButton);
            radioGroup.addView(multipleChoiceRadioButton);
            i14++;
            this = embeddedFeedbackOrchestrator;
        }
        EmbeddedFeedbackOrchestrator embeddedFeedbackOrchestrator2 = this;
        String translatedMultipleChoiceOtherOption = EmbeddedFeedbackUtils.getTranslatedMultipleChoiceOtherOption(embeddedFeedbackCreativeQuestion, embeddedFeedbackOrchestrator2.options.Translations, embeddedFeedbackOrchestrator2.currentLangCode);
        if (translatedMultipleChoiceOtherOption != null) {
            int[] iArr = embeddedFeedbackOrchestrator2.multipleChoiceIds;
            RadioButton multipleChoiceRadioButton2 = embeddedFeedbackOrchestrator2.getMultipleChoiceRadioButton(translatedMultipleChoiceOtherOption, color, color2, iArr[iArr.length - 1], activeLocalizedMultipleChoices.size());
            embeddedFeedbackOrchestrator2.multipleChoiceRadioButtons.add(multipleChoiceRadioButton2);
            radioGroup.addView(multipleChoiceRadioButton2);
            radioGroup.addView(embeddedFeedbackOrchestrator2.getOtherOptionEditText());
        }
    }

    public void configureSubmitButton(View view) {
        Button button = (Button) view.findViewById(C19851R.id.submit_button);
        EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions = this.options;
        EmbeddedFeedbackSubmitButtonAppearance embeddedFeedbackSubmitButtonAppearance = embeddedFeedbackCreativeOptions.SubmitButtonAppearance;
        button.setText(EmbeddedFeedbackUtils.getTranslation(embeddedFeedbackSubmitButtonAppearance.ButtonText, embeddedFeedbackCreativeOptions.Translations, this.currentLangCode, "SubmitButtonText"));
        button.setTextColor(Color.parseColor(embeddedFeedbackSubmitButtonAppearance.ButtonTextColor));
        button.setBackgroundColor(Color.parseColor(embeddedFeedbackSubmitButtonAppearance.ButtonFillColor));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.EmbeddedFeedbackOrchestrator.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmbeddedFeedbackOrchestrator.this.submitButtonPressed();
            }
        });
    }

    public void display() throws Resources.NotFoundException {
        displayInitialQuestion();
        displayIcons();
    }

    public void displayFollowupQuestion() {
        this.followupQuestion = EmbeddedFeedbackUtils.getFollowupQuestion(this.options.Questions);
        this.multipleChoiceQuestion = EmbeddedFeedbackUtils.getMultipleChoiceQuestion(this.options.Questions);
        View followupQuestionDialogView = getFollowupQuestionDialogView();
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion = this.multipleChoiceQuestion;
        if (embeddedFeedbackCreativeQuestion != null) {
            configureMultipleChoiceQuestionViews(followupQuestionDialogView, embeddedFeedbackCreativeQuestion);
        }
        configureFollowupQuestionLookAndFeelViews(followupQuestionDialogView, this.followupQuestion);
        configureSubmitButton(followupQuestionDialogView);
        this.followupQuestionDialog.setContentView(followupQuestionDialogView);
        this.followupQuestionDialog.setTitle(C19851R.string.qualtrics_dialog_text);
        followupQuestionDialogView.measure(0, 0);
        double measuredHeight = followupQuestionDialogView.getMeasuredHeight();
        if (measuredHeight < this.screenHeight * 0.3d) {
            followupQuestionDialogView.getLayoutParams().height = (this.screenHeight * 30) / 100;
            followupQuestionDialogView.requestLayout();
        }
        if (measuredHeight > this.screenHeight * 0.9d) {
            followupQuestionDialogView.getLayoutParams().height = (this.screenHeight * 90) / 100;
            followupQuestionDialogView.requestLayout();
        }
        this.followupQuestionDialog.m50182g().m50140g0(this.screenHeight);
        this.followupQuestionDialog.show();
    }

    public void displayMultipleChoiceQuestion() {
        this.multipleChoiceQuestion = EmbeddedFeedbackUtils.getMultipleChoiceQuestion(this.options.Questions);
        View followupQuestionDialogView = getFollowupQuestionDialogView();
        configureMultipleChoiceQuestionViews(followupQuestionDialogView, this.multipleChoiceQuestion);
        configureSubmitButton(followupQuestionDialogView);
        this.followupQuestionDialog.setContentView(followupQuestionDialogView);
        this.followupQuestionDialog.setTitle(C19851R.string.qualtrics_dialog_text);
        followupQuestionDialogView.measure(0, 0);
        if (followupQuestionDialogView.getMeasuredHeight() < this.screenHeight * 0.3d) {
            followupQuestionDialogView.getLayoutParams().height = (this.screenHeight * 30) / 100;
            followupQuestionDialogView.requestLayout();
        }
        this.followupQuestionDialog.m50182g().m50140g0(this.screenHeight);
        this.followupQuestionDialog.show();
    }

    public void displayThankYouMessage() {
        EmbeddedFeedbackCreativeQuestion thankYouMessage = EmbeddedFeedbackUtils.getThankYouMessage(this.options.Questions);
        this.thankYouMessageDialog = new DialogC18873a(this.context, C19851R.style.BottomSheetDialog);
        View viewInflate = ((Activity) this.context).getLayoutInflater().inflate(C19851R.layout.embedded_feedback_thank_you_message, (ViewGroup) null);
        configureCloseButton(viewInflate, this.thankYouMessageDialog, false);
        String translation = EmbeddedFeedbackUtils.getTranslation(thankYouMessage.QuestionText, this.options.Translations, this.currentLangCode, "ThankYouMessage");
        TextView textView = (TextView) viewInflate.findViewById(C19851R.id.thank_you_message);
        textView.setTypeface(null, 1);
        textView.setText(translation);
        textView.setTextColor(Color.parseColor(this.options.Questions.get(0).Appearance.QuestionTextColor));
        textView.setContentDescription(translation);
        textView.setGravity(17);
        this.thankYouMessageDialog.setContentView(viewInflate);
        this.thankYouMessageDialog.setTitle(C19851R.string.qualtrics_dialog_text);
        viewInflate.measure(0, 0);
        if (viewInflate.getMeasuredHeight() < this.screenHeight * 0.3d) {
            viewInflate.getLayoutParams().height = (this.screenHeight * 30) / 100;
            viewInflate.requestLayout();
        }
        this.thankYouMessageDialog.show();
    }

    public View getFollowupQuestionDialogView() {
        DialogC18873a dialogC18873a = new DialogC18873a(this.context, C19851R.style.BottomSheetDialog);
        this.followupQuestionDialog = dialogC18873a;
        dialogC18873a.setCancelable(false);
        View viewInflate = ((Activity) this.context).getLayoutInflater().inflate(C19851R.layout.embedded_feedback_followup_question, (ViewGroup) null);
        configureCloseButton(viewInflate, this.followupQuestionDialog, true);
        return viewInflate;
    }

    public LinearLayout.LayoutParams getInitialQuestionLayoutParams() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(convertDpToPixel(16.0f), convertDpToPixel(8.0f), convertDpToPixel(16.0f), convertDpToPixel(16.0f));
        return layoutParams;
    }

    public void submitButtonPressed() {
        closeDialog(this.followupQuestionDialog, false);
        checkAndSubmitResponse();
        if (EmbeddedFeedbackUtils.getThankYouMessage(this.options.Questions) != null) {
            displayThankYouMessage();
        } else {
            notifyListenerOfDialogClose();
        }
    }
}
