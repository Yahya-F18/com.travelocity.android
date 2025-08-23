package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q22.FlightsCategorizedListSection;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lv22/l;", "", "", "flightsCategorizedListSectionA11yMessage", "", "Lq22/o;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFlightsCategorizedListSectionA11yMessage", "b", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsCategorizedListData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String flightsCategorizedListSectionA11yMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsCategorizedListSection> items;

    public FlightsCategorizedListData(String str, @NotNull List<FlightsCategorizedListSection> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.flightsCategorizedListSectionA11yMessage = str;
        this.items = items;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsCategorizedListSection> m242393a() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCategorizedListData)) {
            return false;
        }
        FlightsCategorizedListData flightsCategorizedListData = (FlightsCategorizedListData) other;
        return Intrinsics.m123810e(this.flightsCategorizedListSectionA11yMessage, flightsCategorizedListData.flightsCategorizedListSectionA11yMessage) && Intrinsics.m123810e(this.items, flightsCategorizedListData.items);
    }

    public int hashCode() {
        String str = this.flightsCategorizedListSectionA11yMessage;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsCategorizedListData(flightsCategorizedListSectionA11yMessage=" + this.flightsCategorizedListSectionA11yMessage + ", items=" + this.items + ")";
    }
}
