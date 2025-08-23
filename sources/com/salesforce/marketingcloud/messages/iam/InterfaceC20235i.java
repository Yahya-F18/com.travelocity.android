package com.salesforce.marketingcloud.messages.iam;

import android.graphics.Typeface;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.media.C20194o;

/* renamed from: com.salesforce.marketingcloud.messages.iam.i */
/* loaded from: classes11.dex */
interface InterfaceC20235i {
    boolean canDisplay(@NonNull InAppMessage inAppMessage);

    int getStatusBarColor();

    Typeface getTypeface();

    void handleMessageFinished(@NonNull InAppMessage inAppMessage, @NonNull C20236j c20236j);

    C20194o imageHandler();

    UrlHandler urlHandler();
}
