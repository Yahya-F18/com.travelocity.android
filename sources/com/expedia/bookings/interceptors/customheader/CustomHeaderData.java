package com.expedia.bookings.interceptors.customheader;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomHeaderModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;", "", "value", "", "enabled", "", "createdTimeStamp", "", "<init>", "(Ljava/lang/String;ZJ)V", "getValue", "()Ljava/lang/String;", "getEnabled", "()Z", "getCreatedTimeStamp", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CustomHeaderData {
    public static final int $stable = 0;
    private final long createdTimeStamp;
    private final boolean enabled;

    @NotNull
    private final String value;

    public CustomHeaderData(@NotNull String value, boolean z14, long j14) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.enabled = z14;
        this.createdTimeStamp = j14;
    }

    public static /* synthetic */ CustomHeaderData copy$default(CustomHeaderData customHeaderData, String str, boolean z14, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = customHeaderData.value;
        }
        if ((i14 & 2) != 0) {
            z14 = customHeaderData.enabled;
        }
        if ((i14 & 4) != 0) {
            j14 = customHeaderData.createdTimeStamp;
        }
        return customHeaderData.copy(str, z14, j14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component3, reason: from getter */
    public final long getCreatedTimeStamp() {
        return this.createdTimeStamp;
    }

    @NotNull
    public final CustomHeaderData copy(@NotNull String value, boolean enabled, long createdTimeStamp) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new CustomHeaderData(value, enabled, createdTimeStamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomHeaderData)) {
            return false;
        }
        CustomHeaderData customHeaderData = (CustomHeaderData) other;
        return Intrinsics.m123810e(this.value, customHeaderData.value) && this.enabled == customHeaderData.enabled && this.createdTimeStamp == customHeaderData.createdTimeStamp;
    }

    public final long getCreatedTimeStamp() {
        return this.createdTimeStamp;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.value.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + Long.hashCode(this.createdTimeStamp);
    }

    @NotNull
    public String toString() {
        return "CustomHeaderData(value=" + this.value + ", enabled=" + this.enabled + ", createdTimeStamp=" + this.createdTimeStamp + ")";
    }

    public /* synthetic */ CustomHeaderData(String str, boolean z14, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? 0L : j14);
    }
}
