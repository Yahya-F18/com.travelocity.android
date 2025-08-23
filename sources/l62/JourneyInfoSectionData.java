package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ll62/r;", "", "Lge/sa;", "journeyInfoAirlineName", "journeyInfoTitle", "Lke/n2;", "journeyInfoAirlineIcon", "<init>", "(Lge/sa;Lge/sa;Lke/n2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/sa;", "b", "()Lge/sa;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/n2;", "()Lke/n2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyInfoSectionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsTextWrapper journeyInfoAirlineName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsTextWrapper journeyInfoTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Mark journeyInfoAirlineIcon;

    public JourneyInfoSectionData(EgdsTextWrapper egdsTextWrapper, EgdsTextWrapper egdsTextWrapper2, Mark mark) {
        this.journeyInfoAirlineName = egdsTextWrapper;
        this.journeyInfoTitle = egdsTextWrapper2;
        this.journeyInfoAirlineIcon = mark;
    }

    /* renamed from: a, reason: from getter */
    public final Mark getJourneyInfoAirlineIcon() {
        return this.journeyInfoAirlineIcon;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsTextWrapper getJourneyInfoAirlineName() {
        return this.journeyInfoAirlineName;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsTextWrapper getJourneyInfoTitle() {
        return this.journeyInfoTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyInfoSectionData)) {
            return false;
        }
        JourneyInfoSectionData journeyInfoSectionData = (JourneyInfoSectionData) other;
        return Intrinsics.m123810e(this.journeyInfoAirlineName, journeyInfoSectionData.journeyInfoAirlineName) && Intrinsics.m123810e(this.journeyInfoTitle, journeyInfoSectionData.journeyInfoTitle) && Intrinsics.m123810e(this.journeyInfoAirlineIcon, journeyInfoSectionData.journeyInfoAirlineIcon);
    }

    public int hashCode() {
        EgdsTextWrapper egdsTextWrapper = this.journeyInfoAirlineName;
        int iHashCode = (egdsTextWrapper == null ? 0 : egdsTextWrapper.hashCode()) * 31;
        EgdsTextWrapper egdsTextWrapper2 = this.journeyInfoTitle;
        int iHashCode2 = (iHashCode + (egdsTextWrapper2 == null ? 0 : egdsTextWrapper2.hashCode())) * 31;
        Mark mark = this.journeyInfoAirlineIcon;
        return iHashCode2 + (mark != null ? mark.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JourneyInfoSectionData(journeyInfoAirlineName=" + this.journeyInfoAirlineName + ", journeyInfoTitle=" + this.journeyInfoTitle + ", journeyInfoAirlineIcon=" + this.journeyInfoAirlineIcon + ")";
    }
}
