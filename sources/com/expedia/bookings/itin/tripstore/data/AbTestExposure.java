package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AbTestExposure;", "", "omnitureTestString", "", "logExperimentsURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOmnitureTestString", "()Ljava/lang/String;", "getLogExperimentsURL", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AbTestExposure {
    private final String logExperimentsURL;

    @NotNull
    private final String omnitureTestString;

    public AbTestExposure(@NotNull String omnitureTestString, String str) {
        Intrinsics.checkNotNullParameter(omnitureTestString, "omnitureTestString");
        this.omnitureTestString = omnitureTestString;
        this.logExperimentsURL = str;
    }

    public static /* synthetic */ AbTestExposure copy$default(AbTestExposure abTestExposure, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = abTestExposure.omnitureTestString;
        }
        if ((i14 & 2) != 0) {
            str2 = abTestExposure.logExperimentsURL;
        }
        return abTestExposure.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getOmnitureTestString() {
        return this.omnitureTestString;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLogExperimentsURL() {
        return this.logExperimentsURL;
    }

    @NotNull
    public final AbTestExposure copy(@NotNull String omnitureTestString, String logExperimentsURL) {
        Intrinsics.checkNotNullParameter(omnitureTestString, "omnitureTestString");
        return new AbTestExposure(omnitureTestString, logExperimentsURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbTestExposure)) {
            return false;
        }
        AbTestExposure abTestExposure = (AbTestExposure) other;
        return Intrinsics.m123810e(this.omnitureTestString, abTestExposure.omnitureTestString) && Intrinsics.m123810e(this.logExperimentsURL, abTestExposure.logExperimentsURL);
    }

    public final String getLogExperimentsURL() {
        return this.logExperimentsURL;
    }

    @NotNull
    public final String getOmnitureTestString() {
        return this.omnitureTestString;
    }

    public int hashCode() {
        int iHashCode = this.omnitureTestString.hashCode() * 31;
        String str = this.logExperimentsURL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AbTestExposure(omnitureTestString=" + this.omnitureTestString + ", logExperimentsURL=" + this.logExperimentsURL + ")";
    }
}
