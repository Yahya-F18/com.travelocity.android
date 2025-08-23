package v52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsShoppingTimeLine;

/* compiled from: FlightsSecondarySectionContentData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lv52/a;", "", "Lv52/g;", "shoppingTextSection", "Lwr/bd;", "shoppingTimeLine", "<init>", "(Lv52/g;Lwr/bd;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv52/g;", "()Lv52/g;", "b", "Lwr/bd;", "()Lwr/bd;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v52.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSecondarySectionContentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final StableFlightsShoppingTextSectionContent shoppingTextSection;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsShoppingTimeLine shoppingTimeLine;

    public FlightsSecondarySectionContentData(StableFlightsShoppingTextSectionContent stableFlightsShoppingTextSectionContent, FlightsShoppingTimeLine flightsShoppingTimeLine) {
        this.shoppingTextSection = stableFlightsShoppingTextSectionContent;
        this.shoppingTimeLine = flightsShoppingTimeLine;
    }

    /* renamed from: a, reason: from getter */
    public final StableFlightsShoppingTextSectionContent getShoppingTextSection() {
        return this.shoppingTextSection;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsShoppingTimeLine getShoppingTimeLine() {
        return this.shoppingTimeLine;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSecondarySectionContentData)) {
            return false;
        }
        FlightsSecondarySectionContentData flightsSecondarySectionContentData = (FlightsSecondarySectionContentData) other;
        return Intrinsics.m123810e(this.shoppingTextSection, flightsSecondarySectionContentData.shoppingTextSection) && Intrinsics.m123810e(this.shoppingTimeLine, flightsSecondarySectionContentData.shoppingTimeLine);
    }

    public int hashCode() {
        StableFlightsShoppingTextSectionContent stableFlightsShoppingTextSectionContent = this.shoppingTextSection;
        int iHashCode = (stableFlightsShoppingTextSectionContent == null ? 0 : stableFlightsShoppingTextSectionContent.hashCode()) * 31;
        FlightsShoppingTimeLine flightsShoppingTimeLine = this.shoppingTimeLine;
        return iHashCode + (flightsShoppingTimeLine != null ? flightsShoppingTimeLine.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsSecondarySectionContentData(shoppingTextSection=" + this.shoppingTextSection + ", shoppingTimeLine=" + this.shoppingTimeLine + ")";
    }
}
