package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxWeatherConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/SeverityToTag;", "", "severityRange", "Lcom/expedia/bookings/data/Range;", "lxTags", "", "<init>", "(Lcom/expedia/bookings/data/Range;Ljava/lang/String;)V", "getSeverityRange", "()Lcom/expedia/bookings/data/Range;", "getLxTags", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SeverityToTag {

    @NotNull
    private final String lxTags;

    @NotNull
    private final Range severityRange;

    public SeverityToTag(@NotNull Range severityRange, @NotNull String lxTags) {
        Intrinsics.checkNotNullParameter(severityRange, "severityRange");
        Intrinsics.checkNotNullParameter(lxTags, "lxTags");
        this.severityRange = severityRange;
        this.lxTags = lxTags;
    }

    public static /* synthetic */ SeverityToTag copy$default(SeverityToTag severityToTag, Range range, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            range = severityToTag.severityRange;
        }
        if ((i14 & 2) != 0) {
            str = severityToTag.lxTags;
        }
        return severityToTag.copy(range, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Range getSeverityRange() {
        return this.severityRange;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLxTags() {
        return this.lxTags;
    }

    @NotNull
    public final SeverityToTag copy(@NotNull Range severityRange, @NotNull String lxTags) {
        Intrinsics.checkNotNullParameter(severityRange, "severityRange");
        Intrinsics.checkNotNullParameter(lxTags, "lxTags");
        return new SeverityToTag(severityRange, lxTags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeverityToTag)) {
            return false;
        }
        SeverityToTag severityToTag = (SeverityToTag) other;
        return Intrinsics.m123810e(this.severityRange, severityToTag.severityRange) && Intrinsics.m123810e(this.lxTags, severityToTag.lxTags);
    }

    @NotNull
    public final String getLxTags() {
        return this.lxTags;
    }

    @NotNull
    public final Range getSeverityRange() {
        return this.severityRange;
    }

    public int hashCode() {
        return (this.severityRange.hashCode() * 31) + this.lxTags.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeverityToTag(severityRange=" + this.severityRange + ", lxTags=" + this.lxTags + ")";
    }
}
