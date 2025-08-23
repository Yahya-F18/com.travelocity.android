package kx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.Airport;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.HierarchyInfo;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.RegionNames;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.Suggestion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.TravelerDetailsInput;
import md0.fp3;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsSearchFormParams.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lkx1/a;", "", "Lkx1/b;", "dealsTravelers", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "originSuggestion", "<init>", "(Lkx1/b;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;)V", "Lkotlin/Function0;", "Lyw1/d;", "getDefaultSearchParams", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)Lyw1/d;", "Lq10/k1;", "it", PhoneLaunchActivity.TAG, "(Lq10/k1;)Lkx1/a;", "b", "(Lkx1/b;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;)Lkx1/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lmd0/dp3;", "e", "()Ljava/util/List;", "Lkx1/b;", "d", "()Lkx1/b;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "getOriginSuggestion", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kx1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsSearchFormParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DealsTravelers dealsTravelers;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Suggestion originSuggestion;

    /* JADX WARN: Multi-variable type inference failed */
    public DealsSearchFormParams() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static /* synthetic */ DealsSearchFormParams m133406c(DealsSearchFormParams dealsSearchFormParams, DealsTravelers dealsTravelers, Suggestion suggestion, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dealsTravelers = dealsSearchFormParams.dealsTravelers;
        }
        if ((i14 & 2) != 0) {
            suggestion = dealsSearchFormParams.originSuggestion;
        }
        return dealsSearchFormParams.m133408b(dealsTravelers, suggestion);
    }

    @NotNull
    /* renamed from: a */
    public final DealDiscoveryResultInput m133407a(@NotNull Function0<DealDiscoveryResultInput> getDefaultSearchParams) {
        RegionNames regionNames;
        RegionNames regionNames2;
        HierarchyInfo hierarchyInfo;
        Airport airport;
        HierarchyInfo hierarchyInfo2;
        Airport airport2;
        Intrinsics.checkNotNullParameter(getDefaultSearchParams, "getDefaultSearchParams");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        Suggestion suggestion = this.originSuggestion;
        String strM146515a = null;
        String airportCode = (suggestion == null || (hierarchyInfo2 = suggestion.getHierarchyInfo()) == null || (airport2 = hierarchyInfo2.getAirport()) == null) ? null : airport2.getAirportCode();
        if (airportCode == null || StringsKt.m130339n0(airportCode)) {
            Suggestion suggestion2 = this.originSuggestion;
            String fullName = (suggestion2 == null || (regionNames2 = suggestion2.getRegionNames()) == null) ? null : regionNames2.getFullName();
            if (fullName == null || StringsKt.m130339n0(fullName)) {
                strM146515a = getDefaultSearchParams.invoke().m270726d().m146515a();
            } else {
                Suggestion suggestion3 = this.originSuggestion;
                if (suggestion3 != null && (regionNames = suggestion3.getRegionNames()) != null) {
                    strM146515a = regionNames.getFullName();
                }
            }
        } else {
            Suggestion suggestion4 = this.originSuggestion;
            if (suggestion4 != null && (hierarchyInfo = suggestion4.getHierarchyInfo()) != null && (airport = hierarchyInfo.getAirport()) != null) {
                strM146515a = airport.getAirportCode();
            }
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(strM146515a);
        List<TravelerDetailsInput> listM133410e = m133410e();
        if (listM133410e == null) {
            listM133410e = getDefaultSearchParams.invoke().m270728f();
        }
        return new DealDiscoveryResultInput(abstractC46506w0M146519c, null, listM133410e, null, 10, null);
    }

    @NotNull
    /* renamed from: b */
    public final DealsSearchFormParams m133408b(DealsTravelers dealsTravelers, Suggestion originSuggestion) {
        return new DealsSearchFormParams(dealsTravelers, originSuggestion);
    }

    /* renamed from: d, reason: from getter */
    public final DealsTravelers getDealsTravelers() {
        return this.dealsTravelers;
    }

    /* renamed from: e */
    public final List<TravelerDetailsInput> m133410e() {
        DealsTravelers dealsTravelers = this.dealsTravelers;
        if (dealsTravelers == null) {
            return null;
        }
        int adults = dealsTravelers.getAdults();
        ArrayList arrayList = new ArrayList(adults);
        for (int i14 = 0; i14 < adults; i14++) {
            arrayList.add(new TravelerDetailsInput(null, fp3.f191230g, 1, null));
        }
        List<Integer> listM133414c = this.dealsTravelers.m133414c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM133414c, 10));
        Iterator<T> it = listM133414c.iterator();
        while (it.hasNext()) {
            arrayList2.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(((Number) it.next()).intValue())), fp3.f191231h));
        }
        List listV0 = CollectionsKt.m123319V0(arrayList, arrayList2);
        List<Integer> listM133415d = this.dealsTravelers.m133415d();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM133415d, 10));
        Iterator<T> it4 = listM133415d.iterator();
        while (it4.hasNext()) {
            arrayList3.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(((Number) it4.next()).intValue())), fp3.f191233j));
        }
        List listV02 = CollectionsKt.m123319V0(listV0, arrayList3);
        List<Integer> listM133416e = this.dealsTravelers.m133416e();
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM133416e, 10));
        Iterator<T> it5 = listM133416e.iterator();
        while (it5.hasNext()) {
            arrayList4.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(((Number) it5.next()).intValue())), fp3.f191232i));
        }
        return CollectionsKt.m123319V0(listV02, arrayList4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsSearchFormParams)) {
            return false;
        }
        DealsSearchFormParams dealsSearchFormParams = (DealsSearchFormParams) other;
        return Intrinsics.m123810e(this.dealsTravelers, dealsSearchFormParams.dealsTravelers) && Intrinsics.m123810e(this.originSuggestion, dealsSearchFormParams.originSuggestion);
    }

    @NotNull
    /* renamed from: f */
    public final DealsSearchFormParams m133411f(@NotNull EgdsSearchFormTravelersField it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m133406c(this, new DealsTravelers(it), null, 2, null);
    }

    public int hashCode() {
        DealsTravelers dealsTravelers = this.dealsTravelers;
        int iHashCode = (dealsTravelers == null ? 0 : dealsTravelers.hashCode()) * 31;
        Suggestion suggestion = this.originSuggestion;
        return iHashCode + (suggestion != null ? suggestion.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealsSearchFormParams(dealsTravelers=" + this.dealsTravelers + ", originSuggestion=" + this.originSuggestion + ")";
    }

    public DealsSearchFormParams(DealsTravelers dealsTravelers, Suggestion suggestion) {
        this.dealsTravelers = dealsTravelers;
        this.originSuggestion = suggestion;
    }

    public /* synthetic */ DealsSearchFormParams(DealsTravelers dealsTravelers, Suggestion suggestion, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : dealsTravelers, (i14 & 2) != 0 ? null : suggestion);
    }
}
