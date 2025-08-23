package com.salesforce.marketingcloud.messages.iam;

import android.graphics.Typeface;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.MCKeep;

@MCKeep
/* loaded from: classes11.dex */
public interface InAppMessageManager {

    @MCKeep
    public interface EventListener {
        void didCloseMessage(@NonNull InAppMessage inAppMessage);

        void didShowMessage(@NonNull InAppMessage inAppMessage);

        boolean shouldShowMessage(@NonNull InAppMessage inAppMessage);
    }

    void setInAppMessageListener(EventListener eventListener);

    void setStatusBarColor(int i14);

    void setTypeface(Typeface typeface);

    void showMessage(@NonNull String str);
}
