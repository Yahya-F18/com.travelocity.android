package com.affirm.android;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p034b3.C5939h;

/* loaded from: classes12.dex */
public class AffirmPromotionButton extends FrameLayout {
    private AffirmColor affirmColor;
    private AffirmLogoType affirmLogoType;
    private int affirmTextColor;
    private int affirmTextFont;
    private float affirmTextSize;
    private boolean htmlStyling;
    private String message;
    private PromotionButton promotionButton;
    private PromotionWebView promotionWebView;
    private String remoteCssUrl;
    private String typefaceDeclaration;

    public AffirmPromotionButton(@NonNull Context context) {
        this(context, null);
    }

    private void buildPromotionButtonIfNeeded() {
        if (this.promotionButton == null) {
            PromotionButton promotionButton = new PromotionButton(getContext());
            this.promotionButton = promotionButton;
            promotionButton.setAffirmTextSize(this.affirmTextSize);
            this.promotionButton.setAffirmTextColor(this.affirmTextColor);
            this.promotionButton.setTypeface(this.affirmTextFont > 0 ? C5939h.m26625g(getContext(), this.affirmTextFont) : Typeface.SERIF);
            this.promotionButton.setAffirmColor(this.affirmColor);
            this.promotionButton.setAffirmLogoType(this.affirmLogoType);
        }
    }

    private void init(@NonNull Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8555R.styleable.AffirmPromotionButton);
        int i14 = typedArrayObtainStyledAttributes.getInt(C8555R.styleable.AffirmPromotionButton_affirmLogoType, AffirmLogoType.AFFIRM_DISPLAY_TYPE_LOGO.getOrdinal());
        int i15 = typedArrayObtainStyledAttributes.getInt(C8555R.styleable.AffirmPromotionButton_affirmColor, AffirmColor.AFFIRM_COLOR_TYPE_BLUE.getOrdinal());
        this.affirmTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8555R.styleable.AffirmPromotionButton_affirmTextSize, getResources().getDimensionPixelSize(C8555R.dimen.affirm_promotion_size));
        this.affirmTextColor = typedArrayObtainStyledAttributes.getResourceId(C8555R.styleable.AffirmPromotionButton_affirmTextColor, android.R.color.black);
        this.affirmTextFont = typedArrayObtainStyledAttributes.getResourceId(C8555R.styleable.AffirmPromotionButton_affirmTextFont, 0);
        this.htmlStyling = typedArrayObtainStyledAttributes.getBoolean(C8555R.styleable.AffirmPromotionButton_htmlStyling, false);
        this.affirmLogoType = AffirmLogoType.getAffirmLogoType(i14);
        this.affirmColor = AffirmColor.getAffirmColor(i15);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void configWithHtmlStyling() {
        configWithHtmlStyling(null);
    }

    public void configWithLocalStyling(@NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType) {
        configWithLocalStyling(affirmColor, affirmLogoType, null);
    }

    public void destroy() {
        PromotionWebView promotionWebView = this.promotionWebView;
        if (promotionWebView != null) {
            promotionWebView.destroyWebView();
            this.promotionWebView = null;
        }
    }

    public AffirmColor getAffirmColor() {
        return this.affirmColor;
    }

    public AffirmLogoType getAffirmLogoType() {
        return this.affirmLogoType;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.message);
    }

    public boolean isHtmlStyle() {
        return this.htmlStyling;
    }

    @Deprecated
    public void setAffirmColor(@NonNull AffirmColor affirmColor) {
        this.affirmColor = affirmColor;
        buildPromotionButtonIfNeeded();
        this.promotionButton.setAffirmColor(affirmColor);
    }

    @Deprecated
    public void setAffirmLogoType(@NonNull AffirmLogoType affirmLogoType) {
        this.affirmLogoType = affirmLogoType;
        buildPromotionButtonIfNeeded();
        this.promotionButton.setAffirmLogoType(affirmLogoType);
    }

    public void setLabel(@NonNull String str, @NonNull String str2) {
        this.message = str;
        removeAllViews();
        if (this.htmlStyling) {
            addView(this.promotionWebView);
            this.promotionWebView.loadWebData(str, this.remoteCssUrl, this.typefaceDeclaration);
            this.promotionWebView.setContentDescription(str2);
        } else {
            buildPromotionButtonIfNeeded();
            addView(this.promotionButton);
            PromotionButton promotionButton = this.promotionButton;
            promotionButton.setText(promotionButton.updateSpan(str));
            this.promotionButton.setContentDescription(str2);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        PromotionWebView promotionWebView = this.promotionWebView;
        if (promotionWebView != null) {
            promotionWebView.setWebViewClickListener(onClickListener);
        }
    }

    public AffirmPromotionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void configWithHtmlStyling(String str) {
        configWithHtmlStyling(str, null);
    }

    public void configWithLocalStyling(@NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType, Typeface typeface) {
        configWithLocalStyling(affirmColor, affirmLogoType, typeface, android.R.color.black, C8555R.dimen.affirm_progressbar_dimen);
    }

    public AffirmPromotionButton(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        init(context, attributeSet);
    }

    public void configWithHtmlStyling(String str, String str2) {
        this.htmlStyling = true;
        this.remoteCssUrl = str;
        this.typefaceDeclaration = str2;
        this.promotionWebView = new PromotionWebView(getContext());
    }

    public void configWithLocalStyling(@NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType, Typeface typeface, int i14) {
        configWithLocalStyling(affirmColor, affirmLogoType, typeface, i14, C8555R.dimen.affirm_progressbar_dimen);
    }

    public void configWithLocalStyling(@NonNull AffirmColor affirmColor, @NonNull AffirmLogoType affirmLogoType, Typeface typeface, int i14, int i15) {
        this.htmlStyling = false;
        this.affirmColor = affirmColor;
        this.affirmLogoType = affirmLogoType;
        PromotionButton promotionButton = new PromotionButton(getContext());
        this.promotionButton = promotionButton;
        promotionButton.setAffirmColor(affirmColor);
        this.promotionButton.setAffirmLogoType(affirmLogoType);
        this.promotionButton.setTypeface(typeface);
        this.promotionButton.setAffirmTextColor(i14);
        this.promotionButton.setAffirmTextSize(getResources().getDimensionPixelSize(i15));
    }
}
