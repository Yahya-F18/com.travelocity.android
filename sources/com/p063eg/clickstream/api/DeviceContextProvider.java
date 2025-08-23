package com.p063eg.clickstream.api;

import com.p063eg.clickstream.schema_v5.android_sdk.DeviceType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceContextProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/eg/clickstream/api/DeviceContextProvider;", "", "device_os", "", "getDevice_os", "()Ljava/lang/String;", "device_os_version", "getDevice_os_version", "device_type", "Lcom/eg/clickstream/schema_v5/android_sdk/DeviceType;", "getDevice_type", "()Lcom/eg/clickstream/schema_v5/android_sdk/DeviceType;", "device_typeV4", "Lcom/eg/clickstream/schema_v4/android_sdk/DeviceType;", "getDevice_typeV4", "()Lcom/eg/clickstream/schema_v4/android_sdk/DeviceType;", "device_type_partner_tenant_v1", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "getDevice_type_partner_tenant_v1", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface DeviceContextProvider {
    @NotNull
    String getDevice_os();

    @NotNull
    String getDevice_os_version();

    @NotNull
    DeviceType getDevice_type();

    com.p063eg.clickstream.schema_v4.android_sdk.DeviceType getDevice_typeV4();

    com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.DeviceType getDevice_type_partner_tenant_v1();
}
