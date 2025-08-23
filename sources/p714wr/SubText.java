package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsEgdsStylizedText;

/* compiled from: FlightsOfferPriceSection.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lwr/fb;", "", "", "__typename", "Llq/m5;", "flightsEgdsStylizedText", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Llq/m5;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Llq/m5;", "()Llq/m5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.fb, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class SubText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsEgdsStylizedText flightsEgdsStylizedText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextWrapper egdsTextWrapper;

    public SubText(@NotNull String __typename, FlightsEgdsStylizedText flightsEgdsStylizedText, @NotNull EgdsTextWrapper egdsTextWrapper) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
        this.__typename = __typename;
        this.flightsEgdsStylizedText = flightsEgdsStylizedText;
        this.egdsTextWrapper = egdsTextWrapper;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EgdsTextWrapper getEgdsTextWrapper() {
        return this.egdsTextWrapper;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsEgdsStylizedText getFlightsEgdsStylizedText() {
        return this.flightsEgdsStylizedText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubText)) {
            return false;
        }
        SubText subText = (SubText) other;
        return Intrinsics.m123810e(this.__typename, subText.__typename) && Intrinsics.m123810e(this.flightsEgdsStylizedText, subText.flightsEgdsStylizedText) && Intrinsics.m123810e(this.egdsTextWrapper, subText.egdsTextWrapper);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        FlightsEgdsStylizedText flightsEgdsStylizedText = this.flightsEgdsStylizedText;
        return ((iHashCode + (flightsEgdsStylizedText == null ? 0 : flightsEgdsStylizedText.hashCode())) * 31) + this.egdsTextWrapper.hashCode();
    }

    @NotNull
    public String toString() {
        return "SubText(__typename=" + this.__typename + ", flightsEgdsStylizedText=" + this.flightsEgdsStylizedText + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
    }
}
