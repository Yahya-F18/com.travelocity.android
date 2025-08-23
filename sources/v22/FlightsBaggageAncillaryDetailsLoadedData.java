package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o22.AbstractC56850a;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010\r¨\u0006!"}, m122960d2 = {"Lv22/j;", "", "Lv22/k;", "baggageWrapper", "Lv22/i;", "section", "Lo22/a;", "footer", "", "offerIdentifier", "<init>", "(Lv22/k;Lv22/i;Lo22/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv22/k;", "getBaggageWrapper", "()Lv22/k;", "b", "Lv22/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv22/i;", "Lo22/a;", "()Lo22/a;", "d", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsBaggageAncillaryDetailsLoadedData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsBaggageAncillaryWrapperData baggageWrapper;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsBaggageAncillaryDetailsContentData section;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC56850a footer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String offerIdentifier;

    public FlightsBaggageAncillaryDetailsLoadedData(@NotNull FlightsBaggageAncillaryWrapperData baggageWrapper, @NotNull FlightsBaggageAncillaryDetailsContentData section, @NotNull AbstractC56850a footer, String str) {
        Intrinsics.checkNotNullParameter(baggageWrapper, "baggageWrapper");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.baggageWrapper = baggageWrapper;
        this.section = section;
        this.footer = footer;
        this.offerIdentifier = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC56850a getFooter() {
        return this.footer;
    }

    /* renamed from: b, reason: from getter */
    public final String getOfferIdentifier() {
        return this.offerIdentifier;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsBaggageAncillaryDetailsContentData getSection() {
        return this.section;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageAncillaryDetailsLoadedData)) {
            return false;
        }
        FlightsBaggageAncillaryDetailsLoadedData flightsBaggageAncillaryDetailsLoadedData = (FlightsBaggageAncillaryDetailsLoadedData) other;
        return Intrinsics.m123810e(this.baggageWrapper, flightsBaggageAncillaryDetailsLoadedData.baggageWrapper) && Intrinsics.m123810e(this.section, flightsBaggageAncillaryDetailsLoadedData.section) && Intrinsics.m123810e(this.footer, flightsBaggageAncillaryDetailsLoadedData.footer) && Intrinsics.m123810e(this.offerIdentifier, flightsBaggageAncillaryDetailsLoadedData.offerIdentifier);
    }

    public int hashCode() {
        int iHashCode = ((((this.baggageWrapper.hashCode() * 31) + this.section.hashCode()) * 31) + this.footer.hashCode()) * 31;
        String str = this.offerIdentifier;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageAncillaryDetailsLoadedData(baggageWrapper=" + this.baggageWrapper + ", section=" + this.section + ", footer=" + this.footer + ", offerIdentifier=" + this.offerIdentifier + ")";
    }
}
