package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightBaggageViewModelDataModels.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lv22/q;", "", "", "travelerIndex", "", "travelerIdentifier", "", "Lv22/a;", "ancillaryOptions", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TravelerAncillary {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int travelerIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelerIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AncillaryOption> ancillaryOptions;

    public TravelerAncillary(int i14, @NotNull String travelerIdentifier, @NotNull List<AncillaryOption> ancillaryOptions) {
        Intrinsics.checkNotNullParameter(travelerIdentifier, "travelerIdentifier");
        Intrinsics.checkNotNullParameter(ancillaryOptions, "ancillaryOptions");
        this.travelerIndex = i14;
        this.travelerIdentifier = travelerIdentifier;
        this.ancillaryOptions = ancillaryOptions;
    }

    @NotNull
    /* renamed from: a */
    public final List<AncillaryOption> m242408a() {
        return this.ancillaryOptions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTravelerIdentifier() {
        return this.travelerIdentifier;
    }

    /* renamed from: c, reason: from getter */
    public final int getTravelerIndex() {
        return this.travelerIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerAncillary)) {
            return false;
        }
        TravelerAncillary travelerAncillary = (TravelerAncillary) other;
        return this.travelerIndex == travelerAncillary.travelerIndex && Intrinsics.m123810e(this.travelerIdentifier, travelerAncillary.travelerIdentifier) && Intrinsics.m123810e(this.ancillaryOptions, travelerAncillary.ancillaryOptions);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.travelerIndex) * 31) + this.travelerIdentifier.hashCode()) * 31) + this.ancillaryOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerAncillary(travelerIndex=" + this.travelerIndex + ", travelerIdentifier=" + this.travelerIdentifier + ", ancillaryOptions=" + this.ancillaryOptions + ")";
    }
}
