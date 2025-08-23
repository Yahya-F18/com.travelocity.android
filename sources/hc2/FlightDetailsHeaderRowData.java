package hc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSStandardMessagingCardFragment;

/* compiled from: FlightDetailsHeaderRowData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Lhc2/b;", "", "Lhc2/a;", "header", "Lwr/x0;", "disclaimer", "Lhc2/i;", "popnoteContents", "Lhc2/k;", "overlayData", "<init>", "(Lhc2/a;Lwr/x0;Lhc2/i;Lhc2/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhc2/a;", "b", "()Lhc2/a;", "Lwr/x0;", "()Lwr/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhc2/i;", "d", "()Lhc2/i;", "Lhc2/k;", "()Lhc2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hc2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDetailsHeaderRowData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightDetailsCardHeader header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSStandardMessagingCardFragment disclaimer;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightDetailsPopnoteContents popnoteContents;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingJoinListContainerOverlayData overlayData;

    public FlightDetailsHeaderRowData(@NotNull FlightDetailsCardHeader header, EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment, FlightDetailsPopnoteContents flightDetailsPopnoteContents, @NotNull ShoppingJoinListContainerOverlayData overlayData) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        this.header = header;
        this.disclaimer = eGDSStandardMessagingCardFragment;
        this.popnoteContents = flightDetailsPopnoteContents;
        this.overlayData = overlayData;
    }

    /* renamed from: a, reason: from getter */
    public final EGDSStandardMessagingCardFragment getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightDetailsCardHeader getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ShoppingJoinListContainerOverlayData getOverlayData() {
        return this.overlayData;
    }

    /* renamed from: d, reason: from getter */
    public final FlightDetailsPopnoteContents getPopnoteContents() {
        return this.popnoteContents;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsHeaderRowData)) {
            return false;
        }
        FlightDetailsHeaderRowData flightDetailsHeaderRowData = (FlightDetailsHeaderRowData) other;
        return Intrinsics.m123810e(this.header, flightDetailsHeaderRowData.header) && Intrinsics.m123810e(this.disclaimer, flightDetailsHeaderRowData.disclaimer) && Intrinsics.m123810e(this.popnoteContents, flightDetailsHeaderRowData.popnoteContents) && Intrinsics.m123810e(this.overlayData, flightDetailsHeaderRowData.overlayData);
    }

    public int hashCode() {
        int iHashCode = this.header.hashCode() * 31;
        EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment = this.disclaimer;
        int iHashCode2 = (iHashCode + (eGDSStandardMessagingCardFragment == null ? 0 : eGDSStandardMessagingCardFragment.hashCode())) * 31;
        FlightDetailsPopnoteContents flightDetailsPopnoteContents = this.popnoteContents;
        return ((iHashCode2 + (flightDetailsPopnoteContents != null ? flightDetailsPopnoteContents.hashCode() : 0)) * 31) + this.overlayData.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightDetailsHeaderRowData(header=" + this.header + ", disclaimer=" + this.disclaimer + ", popnoteContents=" + this.popnoteContents + ", overlayData=" + this.overlayData + ")";
    }
}
