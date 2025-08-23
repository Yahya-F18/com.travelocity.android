package xw1;

import ax1.AbstractC5659h;
import ax1.AllDestinationFilterPillData;
import ax1.C5658g;
import ax1.C5662k;
import ax1.DealGroupHeaderData;
import ax1.DealsHeaderData;
import ax1.DealsListingData;
import ax1.InterfaceC5666o;
import ax1.InterfaceC5670s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ey1.InterfaceC26106b;
import gh.DealListingResultQuery;
import java.util.ArrayList;
import java.util.List;
import kotlin.C32869u0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.QuickAccessFilterPillData;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import md0.xc0;
import org.jetbrains.annotations.NotNull;
import p319ih.DealErrorResponse;
import p319ih.DealsErrorView;
import p319ih.DealsFlightOfferCardFragment;
import p319ih.DealsGroupFragment;
import p319ih.DealsHeaderFragment;
import p319ih.DealsUnavailableCardFragment;
import p319ih.InsightsSortAndFilters;
import p813zj.ShoppingSortAndFilters;
import uz2.AbstractC76863d;
import yw1.AbstractC86245c;
import yw1.DealDiscoveryResultInput;
import yw1.DealSection;

/* compiled from: DealListingDataMapper.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lxw1/h;", "Ley1/b;", "Lgh/a$b;", "Lyw1/c;", "<init>", "()V", "remote", "d", "(Lgh/a$b;)Lyw1/c;", "Lgh/a$d;", "data", "", "Lax1/h;", "h", "(Lgh/a$d;)Ljava/util/List;", "Lkotlin/Pair;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgh/a$b;)Lkotlin/Pair;", "Lyw1/d;", PhoneLaunchActivity.TAG, "(Lgh/a$b;)Lyw1/d;", "Lax1/q;", "e", "(Lgh/a$b;)Lax1/q;", "Lyw1/f;", "g", "(Lgh/a$b;)Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw1.h */
/* loaded from: classes18.dex */
public final class C84269h implements InterfaceC26106b<DealListingResultQuery.Data, AbstractC86245c> {
    @Override // ey1.InterfaceC26106b
    @NotNull
    /* renamed from: b */
    public AbstractC76863d<AbstractC86245c> mo77404b(@NotNull AbstractC76863d<? extends DealListingResultQuery.Data> abstractC76863d) {
        return InterfaceC26106b.a.m77405a(this, abstractC76863d);
    }

    /* renamed from: c */
    public final Pair<String, String> m265193c(DealListingResultQuery.Data remote) {
        DealListingResultQuery.DealResultsWithRefinements dealResultsWithRefinements;
        DealListingResultQuery.DealsGroups dealsGroups;
        DealListingResultQuery.EgcsAnalytics egcsAnalytics;
        DealListingResultQuery.DealsGroup dealsGroup = remote.getDealsGroup();
        if (dealsGroup == null || (dealResultsWithRefinements = dealsGroup.getDealResultsWithRefinements()) == null || (dealsGroups = dealResultsWithRefinements.getDealsGroups()) == null || (egcsAnalytics = dealsGroups.getEgcsAnalytics()) == null) {
            return null;
        }
        return new Pair<>(egcsAnalytics.getEvent().getClickStreamEventFragment().getEventName(), egcsAnalytics.getPayload());
    }

    @Override // ey1.InterfaceC26106b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC86245c mo77403a(DealListingResultQuery.Data remote) {
        DealListingResultQuery.DealResultsWithRefinements dealResultsWithRefinements;
        DealListingResultQuery.DealsGroups dealsGroups;
        DealListingResultQuery.StaticInfo staticInfo;
        DealsHeaderFragment dealsHeaderFragment;
        DealsHeaderFragment.ErrorResponse errorResponse;
        DealErrorResponse dealErrorResponse;
        DealListingResultQuery.DealResultsWithRefinements dealResultsWithRefinements2;
        DealListingResultQuery.ErrorView errorView;
        DealsErrorView dealsErrorView;
        List<DealListingResultQuery.Group> listM89391b = null;
        if (remote == null) {
            return null;
        }
        DealDiscoveryResultInput dealDiscoveryResultInputM265196f = m265196f(remote);
        DealsHeaderData dealsHeaderDataM265195e = m265195e(remote);
        if (dealsHeaderDataM265195e == null) {
            return new AbstractC86245c.DataFailure(new NullPointerException("Header Failure"));
        }
        DealListingResultQuery.DealsGroup dealsGroup = remote.getDealsGroup();
        List<AbstractC5659h> listM265198h = m265198h(dealsGroup != null ? dealsGroup.getDealResultsWithRefinements() : null);
        Pair<String, String> pairM265193c = m265193c(remote);
        DealListingResultQuery.DealsGroup dealsGroup2 = remote.getDealsGroup();
        if (dealsGroup2 != null && (dealResultsWithRefinements2 = dealsGroup2.getDealResultsWithRefinements()) != null && (errorView = dealResultsWithRefinements2.getErrorView()) != null && (dealsErrorView = errorView.getDealsErrorView()) != null) {
            if (dealsErrorView.getStateType() != xc0.f206040m) {
                return new AbstractC86245c.NoDealResult(C84268g.m265191k(dealsErrorView, dealsHeaderDataM265195e, listM265198h, dealDiscoveryResultInputM265196f, pairM265193c));
            }
            return new AbstractC86245c.DataFailure(new Throwable("Error Type: Refinements Failure " + dealsErrorView.getStateType().getRawValue()));
        }
        DealListingResultQuery.DealsGroup dealsGroup3 = remote.getDealsGroup();
        if (dealsGroup3 != null && (staticInfo = dealsGroup3.getStaticInfo()) != null && (dealsHeaderFragment = staticInfo.getDealsHeaderFragment()) != null && (errorResponse = dealsHeaderFragment.getErrorResponse()) != null && (dealErrorResponse = errorResponse.getDealErrorResponse()) != null) {
            return new AbstractC86245c.DataFailure(new Throwable("Error Type: Header Failure " + dealErrorResponse.getErrorType().getRawValue()));
        }
        DealListingResultQuery.DealsGroup dealsGroup4 = remote.getDealsGroup();
        if (dealsGroup4 != null && (dealResultsWithRefinements = dealsGroup4.getDealResultsWithRefinements()) != null && (dealsGroups = dealResultsWithRefinements.getDealsGroups()) != null) {
            listM89391b = dealsGroups.m89391b();
        }
        List<DealListingResultQuery.Group> list = listM89391b;
        return (list == null || list.isEmpty()) ? new AbstractC86245c.DataFailure(new NullPointerException("No deal groups found")) : new AbstractC86245c.DealPresent(new DealsListingData(dealsHeaderDataM265195e, listM265198h, m265197g(remote), dealDiscoveryResultInputM265196f, pairM265193c));
    }

    /* renamed from: e */
    public final DealsHeaderData m265195e(DealListingResultQuery.Data remote) {
        DealListingResultQuery.StaticInfo staticInfo;
        DealsHeaderFragment dealsHeaderFragment;
        DealListingResultQuery.DealsGroup dealsGroup = remote.getDealsGroup();
        if (dealsGroup == null || (staticInfo = dealsGroup.getStaticInfo()) == null || (dealsHeaderFragment = staticInfo.getDealsHeaderFragment()) == null) {
            return null;
        }
        return C84268g.m265187g(dealsHeaderFragment);
    }

    /* renamed from: f */
    public final DealDiscoveryResultInput m265196f(DealListingResultQuery.Data remote) {
        DealListingResultQuery.DealResultsWithRefinements dealResultsWithRefinements;
        DealListingResultQuery.DealsGroup dealsGroup = remote.getDealsGroup();
        return C84268g.m265188h((dealsGroup == null || (dealResultsWithRefinements = dealsGroup.getDealResultsWithRefinements()) == null) ? null : dealResultsWithRefinements.getSearchCriteria());
    }

    /* renamed from: g */
    public final List<DealSection> m265197g(DealListingResultQuery.Data remote) {
        DealListingResultQuery.DealResultsWithRefinements dealResultsWithRefinements;
        DealListingResultQuery.DealsGroups dealsGroups;
        List<DealListingResultQuery.Group> listM89391b;
        InterfaceC5666o interfaceC5666oM265176e;
        DealListingResultQuery.DealsGroup dealsGroup = remote.getDealsGroup();
        if (dealsGroup == null || (dealResultsWithRefinements = dealsGroup.getDealResultsWithRefinements()) == null || (dealsGroups = dealResultsWithRefinements.getDealsGroups()) == null || (listM89391b = dealsGroups.m89391b()) == null) {
            return C41063f.m123527n();
        }
        List<DealListingResultQuery.Group> list = listM89391b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (DealListingResultQuery.Group group : list) {
            DealGroupHeaderData dealGroupHeaderDataM265178g = C84267f.m265178g(group.getDealsGroupFragment());
            InterfaceC5670s interfaceC5670sM265177f = C84267f.m265177f(group.getDealsGroupFragment());
            InterfaceC5670s interfaceC5670sM265179h = C84267f.m265179h(group.getDealsGroupFragment());
            List<DealsGroupFragment.Item> listM103010c = group.getDealsGroupFragment().m103010c();
            ArrayList arrayList2 = new ArrayList();
            for (DealsGroupFragment.Item item : listM103010c) {
                DealsUnavailableCardFragment dealsUnavailableCardFragment = item.getDealsUnavailableCardFragment();
                if (dealsUnavailableCardFragment == null || (interfaceC5666oM265176e = C84267f.m265180i(dealsUnavailableCardFragment)) == null) {
                    DealsFlightOfferCardFragment dealsFlightOfferCardFragment = item.getDealsFlightOfferCardFragment();
                    interfaceC5666oM265176e = dealsFlightOfferCardFragment != null ? C84267f.m265176e(dealsFlightOfferCardFragment) : null;
                }
                if (interfaceC5666oM265176e != null) {
                    arrayList2.add(interfaceC5666oM265176e);
                }
            }
            if (interfaceC5670sM265177f == null) {
                interfaceC5670sM265177f = interfaceC5670sM265179h;
            }
            arrayList.add(new DealSection(dealGroupHeaderDataM265178g, interfaceC5670sM265177f, arrayList2));
        }
        return arrayList;
    }

    /* renamed from: h */
    public final List<AbstractC5659h> m265198h(DealListingResultQuery.DealResultsWithRefinements data) {
        List<DealListingResultQuery.DealRefinement> listM89384a;
        AbstractC5659h c5662k;
        List listM97589m;
        List<InsightsSortAndFilters.QuickFilter> listM102805a;
        InsightsSortAndFilters.QuickFilter quickFilter;
        AllDestinationFilterPillData allDestinationFilterPillDataM265162a;
        ArrayList arrayList = null;
        if (data != null && (listM89384a = data.m89384a()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (DealListingResultQuery.DealRefinement dealRefinement : listM89384a) {
                InsightsSortAndFilters insightsSortAndFilters = dealRefinement.getInsightsSortAndFilters();
                if (insightsSortAndFilters == null || (listM102805a = insightsSortAndFilters.m102805a()) == null || (quickFilter = (InsightsSortAndFilters.QuickFilter) CollectionsKt.firstOrNull(listM102805a)) == null || (allDestinationFilterPillDataM265162a = C84262a.m265162a(quickFilter)) == null) {
                    ShoppingSortAndFilters shoppingSortAndFilters = dealRefinement.getShoppingSortAndFilters();
                    c5662k = (shoppingSortAndFilters == null || (listM97589m = C32869u0.m97589m(shoppingSortAndFilters, false, 1, null)) == null) ? null : new C5662k(new QuickAccessFilterPillData(listM97589m), new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null), false, 4, null);
                } else {
                    c5662k = new C5658g(allDestinationFilterPillDataM265162a);
                }
                if (c5662k != null) {
                    arrayList2.add(c5662k);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }
}
