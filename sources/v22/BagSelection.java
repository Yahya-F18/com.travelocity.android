package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightBaggageViewModelDataModels.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lv22/f;", "", "", "selectedJourney", "", "Lv22/n;", "journeySelectionList", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BagSelection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int selectedJourney;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneySelection> journeySelectionList;

    public BagSelection(int i14, @NotNull List<JourneySelection> journeySelectionList) {
        Intrinsics.checkNotNullParameter(journeySelectionList, "journeySelectionList");
        this.selectedJourney = i14;
        this.journeySelectionList = journeySelectionList;
    }

    @NotNull
    /* renamed from: a */
    public final List<JourneySelection> m242369a() {
        return this.journeySelectionList;
    }

    /* renamed from: b, reason: from getter */
    public final int getSelectedJourney() {
        return this.selectedJourney;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagSelection)) {
            return false;
        }
        BagSelection bagSelection = (BagSelection) other;
        return this.selectedJourney == bagSelection.selectedJourney && Intrinsics.m123810e(this.journeySelectionList, bagSelection.journeySelectionList);
    }

    public int hashCode() {
        return (Integer.hashCode(this.selectedJourney) * 31) + this.journeySelectionList.hashCode();
    }

    @NotNull
    public String toString() {
        return "BagSelection(selectedJourney=" + this.selectedJourney + ", journeySelectionList=" + this.journeySelectionList + ")";
    }
}
