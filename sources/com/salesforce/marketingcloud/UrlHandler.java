package com.salesforce.marketingcloud;

import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@MCKeep
/* loaded from: classes11.dex */
public interface UrlHandler {

    @NonNull
    public static final String ACTION = "action";

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.salesforce.marketingcloud.UrlHandler$a */
    public @interface InterfaceC20060a {
    }

    PendingIntent handleUrl(@NonNull Context context, @NonNull String str, @NonNull String str2);
}
