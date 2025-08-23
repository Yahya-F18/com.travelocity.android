package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchMethodData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/LaunchMethodData;", "", "method", "Lcom/expedia/bookings/androidcommon/startup/LaunchMethod;", "strippedUri", "", "<init>", "(Lcom/expedia/bookings/androidcommon/startup/LaunchMethod;Ljava/lang/String;)V", "getMethod", "()Lcom/expedia/bookings/androidcommon/startup/LaunchMethod;", "getStrippedUri", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LaunchMethodData {
    public static final int $stable = 0;

    @NotNull
    private final LaunchMethod method;
    private final String strippedUri;

    public LaunchMethodData(@NotNull LaunchMethod method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.method = method;
        this.strippedUri = str;
    }

    public static /* synthetic */ LaunchMethodData copy$default(LaunchMethodData launchMethodData, LaunchMethod launchMethod, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            launchMethod = launchMethodData.method;
        }
        if ((i14 & 2) != 0) {
            str = launchMethodData.strippedUri;
        }
        return launchMethodData.copy(launchMethod, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LaunchMethod getMethod() {
        return this.method;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStrippedUri() {
        return this.strippedUri;
    }

    @NotNull
    public final LaunchMethodData copy(@NotNull LaunchMethod method, String strippedUri) {
        Intrinsics.checkNotNullParameter(method, "method");
        return new LaunchMethodData(method, strippedUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchMethodData)) {
            return false;
        }
        LaunchMethodData launchMethodData = (LaunchMethodData) other;
        return this.method == launchMethodData.method && Intrinsics.m123810e(this.strippedUri, launchMethodData.strippedUri);
    }

    @NotNull
    public final LaunchMethod getMethod() {
        return this.method;
    }

    public final String getStrippedUri() {
        return this.strippedUri;
    }

    public int hashCode() {
        int iHashCode = this.method.hashCode() * 31;
        String str = this.strippedUri;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "LaunchMethodData(method=" + this.method + ", strippedUri=" + this.strippedUri + ")";
    }

    public /* synthetic */ LaunchMethodData(LaunchMethod launchMethod, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(launchMethod, (i14 & 2) != 0 ? null : str);
    }
}
