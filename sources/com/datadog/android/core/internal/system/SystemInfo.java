package com.datadog.android.core.internal.system;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemInfo.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\nB/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Lcom/datadog/android/core/internal/system/a;", "", "", "batteryFullOrCharging", "", "batteryLevel", "powerSaveMode", "onExternalPowerSource", "<init>", "(ZIZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZIZZ)Lcom/datadog/android/core/internal/system/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "I", "d", PhoneLaunchActivity.TAG, "e", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: com.datadog.android.core.internal.system.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SystemInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean batteryFullOrCharging;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int batteryLevel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean powerSaveMode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean onExternalPowerSource;

    /* compiled from: SystemInfo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/datadog/android/core/internal/system/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "i", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: com.datadog.android.core.internal.system.a$a */
    public enum a {
        UNKNOWN,
        CHARGING,
        DISCHARGING,
        NOT_CHARGING,
        FULL;


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* compiled from: SystemInfo.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/datadog/android/core/internal/system/a$a$a;", "", "<init>", "()V", "", "status", "Lcom/datadog/android/core/internal/system/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lcom/datadog/android/core/internal/system/a$a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: com.datadog.android.core.internal.system.a$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final a m35485a(int status) {
                return status != 2 ? status != 3 ? status != 4 ? status != 5 ? a.UNKNOWN : a.FULL : a.NOT_CHARGING : a.DISCHARGING : a.CHARGING;
            }

            public Companion() {
            }
        }
    }

    public SystemInfo() {
        this(false, 0, false, false, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SystemInfo m35478b(SystemInfo systemInfo, boolean z14, int i14, boolean z15, boolean z16, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            z14 = systemInfo.batteryFullOrCharging;
        }
        if ((i15 & 2) != 0) {
            i14 = systemInfo.batteryLevel;
        }
        if ((i15 & 4) != 0) {
            z15 = systemInfo.powerSaveMode;
        }
        if ((i15 & 8) != 0) {
            z16 = systemInfo.onExternalPowerSource;
        }
        return systemInfo.m35479a(z14, i14, z15, z16);
    }

    @NotNull
    /* renamed from: a */
    public final SystemInfo m35479a(boolean batteryFullOrCharging, int batteryLevel, boolean powerSaveMode, boolean onExternalPowerSource) {
        return new SystemInfo(batteryFullOrCharging, batteryLevel, powerSaveMode, onExternalPowerSource);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getBatteryFullOrCharging() {
        return this.batteryFullOrCharging;
    }

    /* renamed from: d, reason: from getter */
    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getOnExternalPowerSource() {
        return this.onExternalPowerSource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemInfo)) {
            return false;
        }
        SystemInfo systemInfo = (SystemInfo) other;
        return this.batteryFullOrCharging == systemInfo.batteryFullOrCharging && this.batteryLevel == systemInfo.batteryLevel && this.powerSaveMode == systemInfo.powerSaveMode && this.onExternalPowerSource == systemInfo.onExternalPowerSource;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getPowerSaveMode() {
        return this.powerSaveMode;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.batteryFullOrCharging) * 31) + Integer.hashCode(this.batteryLevel)) * 31) + Boolean.hashCode(this.powerSaveMode)) * 31) + Boolean.hashCode(this.onExternalPowerSource);
    }

    @NotNull
    public String toString() {
        return "SystemInfo(batteryFullOrCharging=" + this.batteryFullOrCharging + ", batteryLevel=" + this.batteryLevel + ", powerSaveMode=" + this.powerSaveMode + ", onExternalPowerSource=" + this.onExternalPowerSource + ")";
    }

    public SystemInfo(boolean z14, int i14, boolean z15, boolean z16) {
        this.batteryFullOrCharging = z14;
        this.batteryLevel = i14;
        this.powerSaveMode = z15;
        this.onExternalPowerSource = z16;
    }

    public /* synthetic */ SystemInfo(boolean z14, int i14, boolean z15, boolean z16, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? -1 : i14, (i15 & 4) != 0 ? false : z15, (i15 & 8) != 0 ? false : z16);
    }
}
