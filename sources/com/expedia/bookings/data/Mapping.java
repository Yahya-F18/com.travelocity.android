package com.expedia.bookings.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxWeatherConfig.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/Mapping;", "", "weatherConditionIdRange", "Lcom/expedia/bookings/data/Range;", "severityToTags", "", "Lcom/expedia/bookings/data/SeverityToTag;", "<init>", "(Lcom/expedia/bookings/data/Range;Ljava/util/List;)V", "getWeatherConditionIdRange", "()Lcom/expedia/bookings/data/Range;", "getSeverityToTags", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Mapping {

    @NotNull
    private final List<SeverityToTag> severityToTags;

    @NotNull
    private final Range weatherConditionIdRange;

    public Mapping(@NotNull Range weatherConditionIdRange, @NotNull List<SeverityToTag> severityToTags) {
        Intrinsics.checkNotNullParameter(weatherConditionIdRange, "weatherConditionIdRange");
        Intrinsics.checkNotNullParameter(severityToTags, "severityToTags");
        this.weatherConditionIdRange = weatherConditionIdRange;
        this.severityToTags = severityToTags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Mapping copy$default(Mapping mapping, Range range, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            range = mapping.weatherConditionIdRange;
        }
        if ((i14 & 2) != 0) {
            list = mapping.severityToTags;
        }
        return mapping.copy(range, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Range getWeatherConditionIdRange() {
        return this.weatherConditionIdRange;
    }

    @NotNull
    public final List<SeverityToTag> component2() {
        return this.severityToTags;
    }

    @NotNull
    public final Mapping copy(@NotNull Range weatherConditionIdRange, @NotNull List<SeverityToTag> severityToTags) {
        Intrinsics.checkNotNullParameter(weatherConditionIdRange, "weatherConditionIdRange");
        Intrinsics.checkNotNullParameter(severityToTags, "severityToTags");
        return new Mapping(weatherConditionIdRange, severityToTags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mapping)) {
            return false;
        }
        Mapping mapping = (Mapping) other;
        return Intrinsics.m123810e(this.weatherConditionIdRange, mapping.weatherConditionIdRange) && Intrinsics.m123810e(this.severityToTags, mapping.severityToTags);
    }

    @NotNull
    public final List<SeverityToTag> getSeverityToTags() {
        return this.severityToTags;
    }

    @NotNull
    public final Range getWeatherConditionIdRange() {
        return this.weatherConditionIdRange;
    }

    public int hashCode() {
        return (this.weatherConditionIdRange.hashCode() * 31) + this.severityToTags.hashCode();
    }

    @NotNull
    public String toString() {
        return "Mapping(weatherConditionIdRange=" + this.weatherConditionIdRange + ", severityToTags=" + this.severityToTags + ")";
    }
}
