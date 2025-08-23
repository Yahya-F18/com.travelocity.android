package com.p063eg.clickstream.api;

import com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.AndroidSdk;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SdkContextProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/api/SdkContextProvider;", "", "getAndroidSdkDataPartnerTenantV1", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/AndroidSdk;", "getAndroidSdkDataV4", "Lcom/eg/clickstream/schema_v4/android_sdk/AndroidSdk;", "getAndroidSdkDataV5", "Lcom/eg/clickstream/schema_v5/android_sdk/AndroidSdk;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface SdkContextProvider {
    @NotNull
    AndroidSdk getAndroidSdkDataPartnerTenantV1();

    @NotNull
    com.p063eg.clickstream.schema_v4.android_sdk.AndroidSdk getAndroidSdkDataV4();

    @NotNull
    com.p063eg.clickstream.schema_v5.android_sdk.AndroidSdk getAndroidSdkDataV5();
}
