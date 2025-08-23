package com.affirm.android;

import androidx.annotation.NonNull;
import com.affirm.android.exception.AffirmException;

@Deprecated
/* loaded from: classes12.dex */
public interface HtmlPromotionCallback {
    void onFailure(@NonNull AffirmException affirmException);

    void onSuccess(String str, boolean z14);
}
