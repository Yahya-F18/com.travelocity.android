package com.expedia.bookings.extensions;

import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.data.p075lx.LXOffersParams;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivityDateRangeInput;
import md0.ActivityOfferFilterInput;
import md0.ActivitySearchFiltersInput;
import md0.ContextInput;
import md0.DateInput;
import md0.EnumC47699f1;
import md0.EnumC49377n4;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.EnumC50810u1;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityOffersQuery;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import sk.AndroidActivityDetailsActivityInfoQuery;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import sk.OfferDetailsLazyQuery;

/* compiled from: LXGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0012\u001a\u00020\u0011*\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\u0014*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0018\u001a\u00020\u0017*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u0018\u001a\u00020\u0017*\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u001b\u001a\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u001c¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u001c¢\u0006\u0004\b!\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LxSearchParams;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lmf/d;", "toActivitySearchQuery", "(Lcom/expedia/bookings/data/lx/LxSearchParams;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lmf/d;", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "Lsk/i;", "toActivityDetailsBasicQuery", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lsk/i;", "Lsk/j;", "toActivityOfferComponentQuery", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lsk/j;", "", "offerId", "Lmd0/z2;", "offerFilterInput", "Lsk/k;", "toActivityOfferDetailQuery", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Ljava/lang/String;Lmd0/z2;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lsk/k;", "Lmf/c;", "toActivityReviewsSummaryQuery", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lmf/c;", "Lmf/a;", "toActivityOfferBasicQuery", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lmf/a;", "Lcom/expedia/bookings/data/lx/LXOffersParams;", "(Lcom/expedia/bookings/data/lx/LXOffersParams;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lmf/a;", "Lmf/d$d;", "", "Lmf/d$e;", "toActivityTiles", "(Lmf/d$d;)Ljava/util/List;", "toActivityMapTiles", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LXGraphQLExtensionsKt {
    @NotNull
    public static final AndroidActivityDetailsActivityInfoQuery toActivityDetailsBasicQuery(@NotNull LXInfositeParams lXInfositeParams, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lXInfositeParams, "<this>");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        ContextInput contextInput = contextInputProvider.getContextInput();
        ArrayList arrayList = new ArrayList();
        if (lXInfositeParams.getShopWithPoints()) {
            arrayList.add(EnumC49377n4.f196170m);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        return new AndroidActivityDetailsActivityInfoQuery(contextInput, lXInfositeParams.getActivityId(), companion.m146519c(lXInfositeParams.getActivityDateRangeInput()), abstractC46506w0M146519c, companion.m146519c(C41062e.m123518e(EnumC49377n4.f196169l)), companion.m146519c(lXInfositeParams.getActivityDestinationInput()), null, 64, null);
    }

    @NotNull
    public static final List<AndroidActivityResultsActivitySearchQuery.ActivityTile> toActivityMapTiles(@NotNull AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch) {
        Intrinsics.checkNotNullParameter(activitySearch, "<this>");
        List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> listM164097a = activitySearch.m164097a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM164097a) {
            if (((AndroidActivityResultsActivitySearchQuery.ActivityGroup) obj).getViewType() == EnumC50810u1.f201897g) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, ((AndroidActivityResultsActivitySearchQuery.ActivityGroup) it.next()).m164094b());
        }
        return arrayList2;
    }

    @NotNull
    public static final AndroidActivityDetailsActivityOffersQuery toActivityOfferBasicQuery(@NotNull LXInfositeParams lXInfositeParams, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lXInfositeParams, "<this>");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        List listM123530q = lXInfositeParams.getShopWithPoints() ? C41063f.m123530q(EnumC49377n4.f196169l, EnumC49377n4.f196170m) : C41062e.m123518e(EnumC49377n4.f196169l);
        ContextInput contextInput = contextInputProvider.getContextInput();
        String activityId = lXInfositeParams.getActivityId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ActivityDateRangeInput activityDateRangeInput = lXInfositeParams.getActivityDateRangeInput();
        return new AndroidActivityDetailsActivityOffersQuery(contextInput, activityId, companion.m146519c(activityDateRangeInput != null ? activityDateRangeInput.getStartDate() : null), companion.m146519c(listM123530q));
    }

    @NotNull
    public static final AndroidActivityDetailsActivityOffersComponentQuery toActivityOfferComponentQuery(@NotNull LXInfositeParams lXInfositeParams, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lXInfositeParams, "<this>");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        ContextInput contextInput = contextInputProvider.getContextInput();
        ArrayList arrayList = new ArrayList();
        if (lXInfositeParams.getShopWithPoints()) {
            arrayList.add(EnumC47699f1.f190765h);
        }
        String activityId = lXInfositeParams.getActivityId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        ActivityDateRangeInput activityDateRangeInput = lXInfositeParams.getActivityDateRangeInput();
        DateInput startDate = activityDateRangeInput != null ? activityDateRangeInput.getStartDate() : null;
        Intrinsics.m123812g(startDate);
        return new AndroidActivityDetailsActivityOffersComponentQuery(contextInput, activityId, companion.m146519c(startDate), abstractC46506w0M146519c, null, null, null, 112, null);
    }

    @NotNull
    public static final OfferDetailsLazyQuery toActivityOfferDetailQuery(@NotNull LXInfositeParams lXInfositeParams, @NotNull String offerId, @NotNull ActivityOfferFilterInput offerFilterInput, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lXInfositeParams, "<this>");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerFilterInput, "offerFilterInput");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        ContextInput contextInput = contextInputProvider.getContextInput();
        ArrayList arrayList = new ArrayList();
        if (lXInfositeParams.getShopWithPoints()) {
            arrayList.add(EnumC47699f1.f190765h);
        }
        String activityId = lXInfositeParams.getActivityId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(lXInfositeParams.getActivityDateRangeInput());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(lXInfositeParams.getActivityDestinationInput());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(arrayList);
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(offerFilterInput);
        ActivityDateRangeInput activityDateRangeInput = lXInfositeParams.getActivityDateRangeInput();
        DateInput startDate = activityDateRangeInput != null ? activityDateRangeInput.getStartDate() : null;
        Intrinsics.m123812g(startDate);
        return new OfferDetailsLazyQuery(contextInput, activityId, abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, abstractC46506w0M146519c4, offerId, startDate, null, null, 768, null);
    }

    @NotNull
    public static final AndroidActivityDetailsActivityReviewsSummaryQuery toActivityReviewsSummaryQuery(@NotNull LXInfositeParams lXInfositeParams, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lXInfositeParams, "<this>");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new AndroidActivityDetailsActivityReviewsSummaryQuery(contextInputProvider.getContextInput(), lXInfositeParams.getActivityId());
    }

    @NotNull
    public static final AndroidActivityResultsActivitySearchQuery toActivitySearchQuery(@NotNull LxSearchParams lxSearchParams, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lxSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        ContextInput contextInput = contextInputProvider.getContextInput();
        ActivityDateRangeInput activityDateRangeInput = new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toBexDateInput(lxSearchParams.getActivityEndDate()), LocalDateGraphQLExtensionKt.toBexDateInput(lxSearchParams.getActivityStartDate()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EnumC49377n4.f196165h);
        ActivitySearchFiltersInput activitySearchFiltersInput = new ActivitySearchFiltersInput(null, null, null, null, null, new AbstractC46506w0.Present(lxSearchParams.getSelections()), 31, null);
        if (lxSearchParams.getShopWithPoints()) {
            arrayList.add(EnumC49377n4.f196170m);
        }
        PaginationInput paginationInput = new PaginationInput(new AbstractC46506w0.Present(50), new AbstractC46506w0.Present(Integer.valueOf(lxSearchParams.getStartIndex())));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new AndroidActivityResultsActivitySearchQuery(contextInput, activityDateRangeInput, companion.m146519c(activitySearchFiltersInput), companion.m146519c(paginationInput), companion.m146519c(lxSearchParams.getActivityDestinationInput()), null, companion.m146519c(arrayList), companion.m146519c(C41063f.m123530q(EnumC50603t1.f201208v, EnumC50603t1.f201193g, EnumC50603t1.f201194h)), companion.m146519c(C41062e.m123518e(EnumC50008q4.f198168l)), null, null, 1568, null);
    }

    @NotNull
    public static final List<AndroidActivityResultsActivitySearchQuery.ActivityTile> toActivityTiles(@NotNull AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch) {
        Intrinsics.checkNotNullParameter(activitySearch, "<this>");
        List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> listM164097a = activitySearch.m164097a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM164097a) {
            AndroidActivityResultsActivitySearchQuery.ActivityGroup activityGroup = (AndroidActivityResultsActivitySearchQuery.ActivityGroup) obj;
            if (activityGroup.getViewType() == EnumC50810u1.f201897g || activityGroup.getViewType() == EnumC50810u1.f201898h) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, ((AndroidActivityResultsActivitySearchQuery.ActivityGroup) it.next()).m164094b());
        }
        return arrayList2;
    }

    @NotNull
    public static final AndroidActivityDetailsActivityOffersQuery toActivityOfferBasicQuery(@NotNull LXOffersParams lXOffersParams, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lXOffersParams, "<this>");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        ContextInput contextInput = contextInputProvider.getContextInput();
        String activityId = lXOffersParams.getActivityId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new AndroidActivityDetailsActivityOffersQuery(contextInput, activityId, companion.m146519c(lXOffersParams.getSelectedDate()), companion.m146519c(C41062e.m123518e(EnumC49377n4.f196169l)));
    }
}
