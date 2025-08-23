package ap2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\rJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lap2/j;", "", "", "startDateTime", "endDateTime", "", "durationInNights", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "I", "getDurationInNights", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PeriodAndDuration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String startDateTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String endDateTime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int durationInNights;

    public PeriodAndDuration() {
        this(null, null, 0, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    /* renamed from: b, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    /* renamed from: c, reason: from getter */
    public final int getDurationInNights() {
        return this.durationInNights;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PeriodAndDuration)) {
            return false;
        }
        PeriodAndDuration periodAndDuration = (PeriodAndDuration) other;
        return Intrinsics.m123810e(this.startDateTime, periodAndDuration.startDateTime) && Intrinsics.m123810e(this.endDateTime, periodAndDuration.endDateTime) && this.durationInNights == periodAndDuration.durationInNights;
    }

    public int hashCode() {
        String str = this.startDateTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endDateTime;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.durationInNights);
    }

    @NotNull
    public String toString() {
        return "PeriodAndDuration(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", durationInNights=" + this.durationInNights + ")";
    }

    public PeriodAndDuration(String str, String str2, int i14) {
        this.startDateTime = str;
        this.endDateTime = str2;
        this.durationInNights = i14;
    }

    public /* synthetic */ PeriodAndDuration(String str, String str2, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, (i15 & 2) != 0 ? null : str2, (i15 & 4) != 0 ? -1 : i14);
    }
}
