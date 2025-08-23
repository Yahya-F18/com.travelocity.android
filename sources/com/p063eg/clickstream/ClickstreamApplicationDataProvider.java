package com.p063eg.clickstream;

import com.p063eg.clickstream.schema_v4.android_application.AndroidApplication;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamApplicationDataProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/clickstream/ClickstreamApplicationDataProvider;", "Lcom/eg/clickstream/ApplicationDataProvider;", "getApplicationDataV4", "Lcom/eg/clickstream/schema_v4/android_application/AndroidApplication;", "getApplicationDataV5", "Lcom/eg/clickstream/schema_v5/android_application/AndroidApplication;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface ClickstreamApplicationDataProvider extends ApplicationDataProvider {
    @NotNull
    AndroidApplication getApplicationDataV4();

    @NotNull
    com.p063eg.clickstream.schema_v5.android_application.AndroidApplication getApplicationDataV5();
}
