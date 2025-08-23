package com.affirm.android;

import androidx.annotation.NonNull;
import com.affirm.android.exception.AffirmException;

/* loaded from: classes12.dex */
public interface HtmlPromotionCallbackV2 {
    void onFailure(@NonNull AffirmException affirmException);

    void onSuccess(HtmlPromotion htmlPromotion);
}
