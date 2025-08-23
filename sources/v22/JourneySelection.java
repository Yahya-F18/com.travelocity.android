package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: FlightBaggageViewModelDataModels.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lv22/n;", "", "", "journeyIndex", "Ln0/i1;", "Lw1/a;", "applySameAncillaryCheck", "", "Lv22/q;", "ancillariesPerTraveler", "<init>", "(ILn0/i1;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ln0/i1;", "()Ln0/i1;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneySelection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int journeyIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> applySameAncillaryCheck;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerAncillary> ancillariesPerTraveler;

    public JourneySelection(int i14, @NotNull InterfaceC53449i1<EnumC78664a> applySameAncillaryCheck, @NotNull List<TravelerAncillary> ancillariesPerTraveler) {
        Intrinsics.checkNotNullParameter(applySameAncillaryCheck, "applySameAncillaryCheck");
        Intrinsics.checkNotNullParameter(ancillariesPerTraveler, "ancillariesPerTraveler");
        this.journeyIndex = i14;
        this.applySameAncillaryCheck = applySameAncillaryCheck;
        this.ancillariesPerTraveler = ancillariesPerTraveler;
    }

    @NotNull
    /* renamed from: a */
    public final List<TravelerAncillary> m242401a() {
        return this.ancillariesPerTraveler;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<EnumC78664a> m242402b() {
        return this.applySameAncillaryCheck;
    }

    /* renamed from: c, reason: from getter */
    public final int getJourneyIndex() {
        return this.journeyIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySelection)) {
            return false;
        }
        JourneySelection journeySelection = (JourneySelection) other;
        return this.journeyIndex == journeySelection.journeyIndex && Intrinsics.m123810e(this.applySameAncillaryCheck, journeySelection.applySameAncillaryCheck) && Intrinsics.m123810e(this.ancillariesPerTraveler, journeySelection.ancillariesPerTraveler);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.journeyIndex) * 31) + this.applySameAncillaryCheck.hashCode()) * 31) + this.ancillariesPerTraveler.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneySelection(journeyIndex=" + this.journeyIndex + ", applySameAncillaryCheck=" + this.applySameAncillaryCheck + ", ancillariesPerTraveler=" + this.ancillariesPerTraveler + ")";
    }
}
