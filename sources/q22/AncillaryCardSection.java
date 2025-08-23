package q22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lq22/i;", "", "", "heading", "flightsCategorizedListSectionA11yMessage", "", "Lq22/o;", "flightsCategorizedListSectionItems", "additionalInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "getFlightsCategorizedListSectionA11yMessage", "Ljava/util/List;", "()Ljava/util/List;", "d", "setAdditionalInfo", "(Ljava/lang/String;)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryCardSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String flightsCategorizedListSectionA11yMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsCategorizedListSection> flightsCategorizedListSectionItems;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String additionalInfo;

    public AncillaryCardSection(String str, String str2, @NotNull List<FlightsCategorizedListSection> flightsCategorizedListSectionItems, String str3) {
        Intrinsics.checkNotNullParameter(flightsCategorizedListSectionItems, "flightsCategorizedListSectionItems");
        this.heading = str;
        this.flightsCategorizedListSectionA11yMessage = str2;
        this.flightsCategorizedListSectionItems = flightsCategorizedListSectionItems;
        this.additionalInfo = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsCategorizedListSection> m193033b() {
        return this.flightsCategorizedListSectionItems;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryCardSection)) {
            return false;
        }
        AncillaryCardSection ancillaryCardSection = (AncillaryCardSection) other;
        return Intrinsics.m123810e(this.heading, ancillaryCardSection.heading) && Intrinsics.m123810e(this.flightsCategorizedListSectionA11yMessage, ancillaryCardSection.flightsCategorizedListSectionA11yMessage) && Intrinsics.m123810e(this.flightsCategorizedListSectionItems, ancillaryCardSection.flightsCategorizedListSectionItems) && Intrinsics.m123810e(this.additionalInfo, ancillaryCardSection.additionalInfo);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.flightsCategorizedListSectionA11yMessage;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.flightsCategorizedListSectionItems.hashCode()) * 31;
        String str3 = this.additionalInfo;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AncillaryCardSection(heading=" + this.heading + ", flightsCategorizedListSectionA11yMessage=" + this.flightsCategorizedListSectionA11yMessage + ", flightsCategorizedListSectionItems=" + this.flightsCategorizedListSectionItems + ", additionalInfo=" + this.additionalInfo + ")";
    }
}
