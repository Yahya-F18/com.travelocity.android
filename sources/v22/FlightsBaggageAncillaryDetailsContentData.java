package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr.BaggageAncillaryDetailsLoadedQuery;
import er.FlightsAncillarySelectFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lv22/i;", "", "Ler/o;", "journeySelect", "", "Lv22/m;", "journeyAncillaryDetails", "Lcr/b$g;", "flightsAncillaryDialogs", "<init>", "(Ler/o;Ljava/util/List;Lcr/b$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ler/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ler/o;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lcr/b$g;", "()Lcr/b$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsBaggageAncillaryDetailsContentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsAncillarySelectFragment journeySelect;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<JourneyAncillaryContentData> journeyAncillaryDetails;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialogs;

    public FlightsBaggageAncillaryDetailsContentData(FlightsAncillarySelectFragment c25507o, List<JourneyAncillaryContentData> list, BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog gVar) {
        this.journeySelect = c25507o;
        this.journeyAncillaryDetails = list;
        this.flightsAncillaryDialogs = gVar;
    }

    /* renamed from: a, reason: from getter */
    public final BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog getFlightsAncillaryDialogs() {
        return this.flightsAncillaryDialogs;
    }

    /* renamed from: b */
    public final List<JourneyAncillaryContentData> m242388b() {
        return this.journeyAncillaryDetails;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsAncillarySelectFragment getJourneySelect() {
        return this.journeySelect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageAncillaryDetailsContentData)) {
            return false;
        }
        FlightsBaggageAncillaryDetailsContentData flightsBaggageAncillaryDetailsContentData = (FlightsBaggageAncillaryDetailsContentData) other;
        return Intrinsics.m123810e(this.journeySelect, flightsBaggageAncillaryDetailsContentData.journeySelect) && Intrinsics.m123810e(this.journeyAncillaryDetails, flightsBaggageAncillaryDetailsContentData.journeyAncillaryDetails) && Intrinsics.m123810e(this.flightsAncillaryDialogs, flightsBaggageAncillaryDetailsContentData.flightsAncillaryDialogs);
    }

    public int hashCode() {
        FlightsAncillarySelectFragment c25507o = this.journeySelect;
        int iHashCode = (c25507o == null ? 0 : c25507o.hashCode()) * 31;
        List<JourneyAncillaryContentData> list = this.journeyAncillaryDetails;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog gVar = this.flightsAncillaryDialogs;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageAncillaryDetailsContentData(journeySelect=" + this.journeySelect + ", journeyAncillaryDetails=" + this.journeyAncillaryDetails + ", flightsAncillaryDialogs=" + this.flightsAncillaryDialogs + ")";
    }
}
