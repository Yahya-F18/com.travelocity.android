package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightBaggageViewModelDataModels.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0011\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lv22/p;", "", "", "ancillaryIndex", "", "ancillaryValue", "ancillaryToken", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getAncillaryIndex", "b", "Ljava/lang/String;", "getAncillaryValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.p, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SelectedAncillary {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int ancillaryIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String ancillaryValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String ancillaryToken;

    public SelectedAncillary(int i14, @NotNull String ancillaryValue, @NotNull String ancillaryToken) {
        Intrinsics.checkNotNullParameter(ancillaryValue, "ancillaryValue");
        Intrinsics.checkNotNullParameter(ancillaryToken, "ancillaryToken");
        this.ancillaryIndex = i14;
        this.ancillaryValue = ancillaryValue;
        this.ancillaryToken = ancillaryToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAncillaryToken() {
        return this.ancillaryToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedAncillary)) {
            return false;
        }
        SelectedAncillary selectedAncillary = (SelectedAncillary) other;
        return this.ancillaryIndex == selectedAncillary.ancillaryIndex && Intrinsics.m123810e(this.ancillaryValue, selectedAncillary.ancillaryValue) && Intrinsics.m123810e(this.ancillaryToken, selectedAncillary.ancillaryToken);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.ancillaryIndex) * 31) + this.ancillaryValue.hashCode()) * 31) + this.ancillaryToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedAncillary(ancillaryIndex=" + this.ancillaryIndex + ", ancillaryValue=" + this.ancillaryValue + ", ancillaryToken=" + this.ancillaryToken + ")";
    }
}
