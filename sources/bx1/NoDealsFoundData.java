package bx1;

import ax1.AbstractC5659h;
import ax1.DealsHeaderData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import md0.xc0;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: NoDealsFoundData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b&\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b\"\u0010*¨\u0006+"}, m122960d2 = {"Lbx1/d;", "", "Lax1/q;", "dealsHeader", "Lmd0/xc0;", "stateType", "", "Lax1/h;", OTUXParamsKeys.OT_UX_FILTER_LIST, "Lbx1/c;", "noDealSection", "Lyw1/d;", "dealSearchCriteriaInput", "Lkotlin/Pair;", "", "displayAnalytics", "<init>", "(Lax1/q;Lmd0/xc0;Ljava/util/List;Ljava/util/List;Lyw1/d;Lkotlin/Pair;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lax1/q;", "b", "()Lax1/q;", "Lmd0/xc0;", PhoneLaunchActivity.TAG, "()Lmd0/xc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "e", "Lyw1/d;", "()Lyw1/d;", "Lkotlin/Pair;", "()Lkotlin/Pair;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bx1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NoDealsFoundData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsHeaderData dealsHeader;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final xc0 stateType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC5659h> filterList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<NoDealResultData> noDealSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DealDiscoveryResultInput dealSearchCriteriaInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Pair<String, String> displayAnalytics;

    /* JADX WARN: Multi-variable type inference failed */
    public NoDealsFoundData(@NotNull DealsHeaderData dealsHeader, @NotNull xc0 stateType, @NotNull List<? extends AbstractC5659h> filterList, @NotNull List<NoDealResultData> noDealSection, DealDiscoveryResultInput dealDiscoveryResultInput, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(dealsHeader, "dealsHeader");
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        Intrinsics.checkNotNullParameter(noDealSection, "noDealSection");
        this.dealsHeader = dealsHeader;
        this.stateType = stateType;
        this.filterList = filterList;
        this.noDealSection = noDealSection;
        this.dealSearchCriteriaInput = dealDiscoveryResultInput;
        this.displayAnalytics = pair;
    }

    /* renamed from: a, reason: from getter */
    public final DealDiscoveryResultInput getDealSearchCriteriaInput() {
        return this.dealSearchCriteriaInput;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealsHeaderData getDealsHeader() {
        return this.dealsHeader;
    }

    /* renamed from: c */
    public final Pair<String, String> m30434c() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final List<AbstractC5659h> m30435d() {
        return this.filterList;
    }

    @NotNull
    /* renamed from: e */
    public final List<NoDealResultData> m30436e() {
        return this.noDealSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoDealsFoundData)) {
            return false;
        }
        NoDealsFoundData noDealsFoundData = (NoDealsFoundData) other;
        return Intrinsics.m123810e(this.dealsHeader, noDealsFoundData.dealsHeader) && this.stateType == noDealsFoundData.stateType && Intrinsics.m123810e(this.filterList, noDealsFoundData.filterList) && Intrinsics.m123810e(this.noDealSection, noDealsFoundData.noDealSection) && Intrinsics.m123810e(this.dealSearchCriteriaInput, noDealsFoundData.dealSearchCriteriaInput) && Intrinsics.m123810e(this.displayAnalytics, noDealsFoundData.displayAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final xc0 getStateType() {
        return this.stateType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.dealsHeader.hashCode() * 31) + this.stateType.hashCode()) * 31) + this.filterList.hashCode()) * 31) + this.noDealSection.hashCode()) * 31;
        DealDiscoveryResultInput dealDiscoveryResultInput = this.dealSearchCriteriaInput;
        int iHashCode2 = (iHashCode + (dealDiscoveryResultInput == null ? 0 : dealDiscoveryResultInput.hashCode())) * 31;
        Pair<String, String> pair = this.displayAnalytics;
        return iHashCode2 + (pair != null ? pair.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NoDealsFoundData(dealsHeader=" + this.dealsHeader + ", stateType=" + this.stateType + ", filterList=" + this.filterList + ", noDealSection=" + this.noDealSection + ", dealSearchCriteriaInput=" + this.dealSearchCriteriaInput + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
