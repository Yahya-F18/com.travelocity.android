package com.affirm.android;

import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import p005a3.C0149a;

/* loaded from: classes12.dex */
class PromotionButton extends AppCompatButton {
    private AffirmColor affirmColor;
    private AffirmLogoType affirmLogoType;

    public PromotionButton(@NonNull Context context) {
        this(context, null);
    }

    public void setAffirmColor(AffirmColor affirmColor) {
        this.affirmColor = affirmColor;
    }

    public void setAffirmLogoType(AffirmLogoType affirmLogoType) {
        this.affirmLogoType = affirmLogoType;
    }

    public void setAffirmTextColor(int i14) {
        setTextColor(C0149a.getColor(getContext(), i14));
    }

    public void setAffirmTextSize(float f14) {
        setTextSize(0, f14);
    }

    public SpannableString updateSpan(@NonNull String str) {
        return AffirmUtils.createSpannableForText(str, getTextSize(), this.affirmLogoType, this.affirmColor, getContext());
    }

    public PromotionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromotionButton(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
    }
}
