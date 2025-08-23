package com.p063eg.clickstream.android;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import com.p063eg.clickstream.api.DeviceContextProvider;
import com.p063eg.clickstream.schema_v5.android_sdk.DeviceType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidDeviceContextProvider.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, m122960d2 = {"Lcom/eg/clickstream/android/AndroidDeviceContextProvider;", "Lcom/eg/clickstream/api/DeviceContextProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "device_os", "", "getDevice_os", "()Ljava/lang/String;", "device_os_version", "getDevice_os_version", "device_type", "Lcom/eg/clickstream/schema_v5/android_sdk/DeviceType;", "getDevice_type", "()Lcom/eg/clickstream/schema_v5/android_sdk/DeviceType;", "device_typeV4", "Lcom/eg/clickstream/schema_v4/android_sdk/DeviceType;", "getDevice_typeV4", "()Lcom/eg/clickstream/schema_v4/android_sdk/DeviceType;", "device_type_partner_tenant_v1", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "getDevice_type_partner_tenant_v1", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "getDeviceType", "getDeviceTypePartnerTenantV1", "getDeviceTypeV4", "isTablet", "", "isTabletByDiagonal", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AndroidDeviceContextProvider implements DeviceContextProvider {

    @NotNull
    private final Context context;

    @NotNull
    private final String device_os;

    @NotNull
    private final String device_os_version;

    @NotNull
    private final DeviceType device_type;

    @NotNull
    private final com.p063eg.clickstream.schema_v4.android_sdk.DeviceType device_typeV4;

    @NotNull
    private final com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.DeviceType device_type_partner_tenant_v1;

    public AndroidDeviceContextProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.device_os = "Android";
        this.device_os_version = String.valueOf(Build.VERSION.SDK_INT);
        this.device_type = getDeviceType();
        this.device_type_partner_tenant_v1 = getDeviceTypePartnerTenantV1();
        this.device_typeV4 = getDeviceTypeV4();
    }

    private final DeviceType getDeviceType() {
        return isTablet() ? DeviceType.Tablet : DeviceType.Mobile;
    }

    private final com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.DeviceType getDeviceTypePartnerTenantV1() {
        return isTablet() ? com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.DeviceType.Tablet : com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.DeviceType.Mobile;
    }

    private final com.p063eg.clickstream.schema_v4.android_sdk.DeviceType getDeviceTypeV4() {
        return isTablet() ? com.p063eg.clickstream.schema_v4.android_sdk.DeviceType.Tablet : com.p063eg.clickstream.schema_v4.android_sdk.DeviceType.Mobile;
    }

    private final boolean isTablet() {
        return (this.context.getResources().getConfiguration().screenLayout & 15) >= 3 && isTabletByDiagonal();
    }

    private final boolean isTabletByDiagonal() {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        float f14 = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f15 = displayMetrics.widthPixels / displayMetrics.xdpi;
        return ((float) Math.sqrt((double) ((f15 * f15) + (f14 * f14)))) >= 7.0f;
    }

    @Override // com.p063eg.clickstream.api.DeviceContextProvider
    @NotNull
    public String getDevice_os() {
        return this.device_os;
    }

    @Override // com.p063eg.clickstream.api.DeviceContextProvider
    @NotNull
    public String getDevice_os_version() {
        return this.device_os_version;
    }

    @Override // com.p063eg.clickstream.api.DeviceContextProvider
    @NotNull
    public DeviceType getDevice_type() {
        return this.device_type;
    }

    @Override // com.p063eg.clickstream.api.DeviceContextProvider
    @NotNull
    public com.p063eg.clickstream.schema_v4.android_sdk.DeviceType getDevice_typeV4() {
        return this.device_typeV4;
    }

    @Override // com.p063eg.clickstream.api.DeviceContextProvider
    @NotNull
    public com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk.DeviceType getDevice_type_partner_tenant_v1() {
        return this.device_type_partner_tenant_v1;
    }
}
