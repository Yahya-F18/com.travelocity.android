package w43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTimelinePeriod.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lw43/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "date", "b", "dateLabel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "timelineLabel", "Lw43/l;", "Lw43/l;", "()Lw43/l;", "state", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w43.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGTimelinePeriod {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String date;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String dateLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String timelineLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC78871l state;

    /* renamed from: a, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* renamed from: b, reason: from getter */
    public final String getDateLabel() {
        return this.dateLabel;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC78871l getState() {
        return this.state;
    }

    /* renamed from: d, reason: from getter */
    public final String getTimelineLabel() {
        return this.timelineLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGTimelinePeriod)) {
            return false;
        }
        EGTimelinePeriod eGTimelinePeriod = (EGTimelinePeriod) other;
        return Intrinsics.m123810e(this.date, eGTimelinePeriod.date) && Intrinsics.m123810e(this.dateLabel, eGTimelinePeriod.dateLabel) && Intrinsics.m123810e(this.timelineLabel, eGTimelinePeriod.timelineLabel) && this.state == eGTimelinePeriod.state;
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dateLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.timelineLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        EnumC78871l enumC78871l = this.state;
        return iHashCode3 + (enumC78871l != null ? enumC78871l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGTimelinePeriod(date=" + this.date + ", dateLabel=" + this.dateLabel + ", timelineLabel=" + this.timelineLabel + ", state=" + this.state + ")";
    }
}
