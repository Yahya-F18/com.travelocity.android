package com.expedia.cars.data.search;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import p579rl.CarsSearchResultsQuery;
import p813zj.ShoppingContext;

/* compiled from: CarSearchResultsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lrl/g$q;", "Lrl/f$m;", "toLegacyData", "(Lrl/g$q;)Lrl/f$m;", "Lrl/f$i;", "Lzj/w4$a;", "toMultiItemData", "(Lrl/f$i;)Lzj/w4$a;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchResultsMapperKt {
    @NotNull
    public static final C65668f.Data toLegacyData(@NotNull CarsSearchResultsQuery.Data data) {
        ArrayList arrayList;
        C65668f.CarSearchResults carSearchResults;
        C65668f.CarsErrorContent carsErrorContent;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C65668f.Summary summary;
        C65668f.ShoppingContext shoppingContext;
        Intrinsics.checkNotNullParameter(data, "<this>");
        List<CarsSearchResultsQuery.CarRecommendationContent> listM205796a = data.getCarSearchOrRecommendations().m205796a();
        int i14 = 10;
        if (listM205796a != null) {
            List<CarsSearchResultsQuery.CarRecommendationContent> list = listM205796a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (CarsSearchResultsQuery.CarRecommendationContent carRecommendationContent : list) {
                arrayList.add(new C65668f.CarRecommendationContent(carRecommendationContent.get__typename(), carRecommendationContent.getCarRecommendation()));
            }
        } else {
            arrayList = null;
        }
        CarsSearchResultsQuery.CarSearchResults carSearchResults2 = data.getCarSearchOrRecommendations().getCarSearchResults();
        if (carSearchResults2 != null) {
            String str = carSearchResults2.get__typename();
            CarsSearchResultsQuery.Map map = carSearchResults2.getMap();
            C65668f.Map map2 = map != null ? new C65668f.Map(map.get__typename(), map.getCarMap()) : null;
            C65668f.CarsShoppingContext carsShoppingContext = new C65668f.CarsShoppingContext(carSearchResults2.getCarsShoppingContext().getSearchId());
            List<CarsSearchResultsQuery.AppliedSortAndFilter> listM205779a = carSearchResults2.getCarAppliedSortAndFilters().m205779a();
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM205779a, 10));
            for (CarsSearchResultsQuery.AppliedSortAndFilter appliedSortAndFilter : listM205779a) {
                arrayList4.add(new C65668f.AppliedSortAndFilter(new C65668f.CrossIcon(appliedSortAndFilter.getCrossIcon().get__typename(), appliedSortAndFilter.getCrossIcon().getIcon()), new C65668f.Analytics(appliedSortAndFilter.getAnalytics().get__typename(), appliedSortAndFilter.getAnalytics().getClientSideAnalytics()), appliedSortAndFilter.getId(), appliedSortAndFilter.getText(), appliedSortAndFilter.getValue()));
            }
            C65668f.CarAppliedSortAndFilters carAppliedSortAndFilters = new C65668f.CarAppliedSortAndFilters(arrayList4);
            C65668f.MakeModelDisclaimer makeModelDisclaimer = new C65668f.MakeModelDisclaimer(carSearchResults2.getMakeModelDisclaimer().get__typename(), carSearchResults2.getMakeModelDisclaimer().getCarPhrase());
            CarsSearchResultsQuery.RecommendedSortDisclaimer recommendedSortDisclaimer = carSearchResults2.getRecommendedSortDisclaimer();
            C65668f.RecommendedSortDisclaimer recommendedSortDisclaimer2 = recommendedSortDisclaimer != null ? new C65668f.RecommendedSortDisclaimer(recommendedSortDisclaimer.get__typename(), recommendedSortDisclaimer.getCarPhrase()) : null;
            CarsSearchResultsQuery.ShareFeedbackAction shareFeedbackAction = carSearchResults2.getShareFeedbackAction();
            C65668f.ShareFeedbackAction shareFeedbackAction2 = shareFeedbackAction != null ? new C65668f.ShareFeedbackAction(shareFeedbackAction.get__typename(), shareFeedbackAction.getCarShareFeedbackAction()) : null;
            C65668f.RecommendedSortExplanation recommendedSortExplanation = new C65668f.RecommendedSortExplanation(carSearchResults2.get__typename(), carSearchResults2.getRecommendedSortExplanation().getCarDisclaimerDialog());
            String pageTitle = carSearchResults2.getSummary().getPageTitle();
            List<List<CarsSearchResultsQuery.DynamicTitle>> listM205785b = carSearchResults2.getSummary().m205785b();
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(listM205785b, 10));
            Iterator<T> it = listM205785b.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                CarsSearchResultsQuery.CarSearchResults carSearchResults3 = carSearchResults2;
                ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list2, i14));
                for (Iterator it4 = list2.iterator(); it4.hasNext(); it4 = it4) {
                    CarsSearchResultsQuery.DynamicTitle dynamicTitle = (CarsSearchResultsQuery.DynamicTitle) it4.next();
                    arrayList6.add(new C65668f.DynamicTitle(dynamicTitle.get__typename(), dynamicTitle.getCarPhrase()));
                }
                arrayList5.add(arrayList6);
                i14 = 10;
                carSearchResults2 = carSearchResults3;
            }
            CarsSearchResultsQuery.CarSearchResults carSearchResults4 = carSearchResults2;
            List<CarsSearchResultsQuery.CarRecommendation> listM205784a = carSearchResults4.getSummary().m205784a();
            if (listM205784a != null) {
                List<CarsSearchResultsQuery.CarRecommendation> list3 = listM205784a;
                arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
                for (CarsSearchResultsQuery.CarRecommendation carRecommendation : list3) {
                    arrayList2.add(carRecommendation != null ? new C65668f.CarRecommendation(carRecommendation.get__typename(), carRecommendation.getCarRecommendation()) : null);
                }
            } else {
                arrayList2 = null;
            }
            C65668f.Summary summary2 = new C65668f.Summary(pageTitle, arrayList5, arrayList2);
            List<CarsSearchResultsQuery.LoyaltyInfo> listM205804f = carSearchResults4.m205804f();
            if (listM205804f != null) {
                List<CarsSearchResultsQuery.LoyaltyInfo> list4 = listM205804f;
                ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list4, 10));
                for (CarsSearchResultsQuery.LoyaltyInfo loyaltyInfo : list4) {
                    arrayList7.add(new C65668f.LoyaltyInfo(loyaltyInfo.get__typename(), loyaltyInfo.getCarPhrase()));
                }
                arrayList3 = arrayList7;
            } else {
                arrayList3 = null;
            }
            C65668f.CarRentalLocations carRentalLocations = new C65668f.CarRentalLocations(carSearchResults4.getCarRentalLocations().get__typename(), carSearchResults4.getCarRentalLocations().getCarSearchLocations());
            Boolean isCaliforniaUser = carSearchResults4.getIsCaliforniaUser();
            C65668f.SaleBannerInfo saleBannerInfo = new C65668f.SaleBannerInfo(carSearchResults4.getSaleBannerInfo().getIsSaleBannerApplicableForGuestUser());
            C65668f.SortAndFilter sortAndFilter = new C65668f.SortAndFilter(carSearchResults4.getSortAndFilter().get__typename(), carSearchResults4.getSortAndFilter().getShoppingSortAndFilters());
            CarsSearchResultsQuery.ShoppingContext shoppingContext2 = carSearchResults4.getShoppingContext();
            if (shoppingContext2 != null) {
                summary = summary2;
                shoppingContext = new C65668f.ShoppingContext(shoppingContext2.get__typename(), shoppingContext2.getShoppingContext());
            } else {
                summary = summary2;
                shoppingContext = null;
            }
            CarsSearchResultsQuery.MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage = carSearchResults4.getMultiItemPickUpDropOffMessage();
            carSearchResults = new C65668f.CarSearchResults(str, isCaliforniaUser, saleBannerInfo, map2, carsShoppingContext, carAppliedSortAndFilters, makeModelDisclaimer, recommendedSortDisclaimer2, shareFeedbackAction2, recommendedSortExplanation, summary, arrayList3, carRentalLocations, sortAndFilter, shoppingContext, multiItemPickUpDropOffMessage != null ? new C65668f.MultiItemPickUpDropOffMessage(multiItemPickUpDropOffMessage.get__typename(), multiItemPickUpDropOffMessage.getMultiItemPickUpDropOffMessage()) : null);
        } else {
            carSearchResults = null;
        }
        CarsSearchResultsQuery.CarsErrorContent carsErrorContent2 = data.getCarSearchOrRecommendations().getCarsErrorContent();
        if (carsErrorContent2 != null) {
            C65668f.Analytics1 analytics1 = new C65668f.Analytics1("", carsErrorContent2.getAnalytics().getCarAnalytics());
            String errorEventName = carsErrorContent2.getErrorEventName();
            String heading = carsErrorContent2.getHeading();
            String subText = carsErrorContent2.getSubText();
            CarsSearchResultsQuery.Icon icon = carsErrorContent2.getIcon();
            C65668f.Icon icon2 = icon != null ? new C65668f.Icon("", icon.getIcon()) : null;
            CarsSearchResultsQuery.ResetButtonAction resetButtonAction = carsErrorContent2.getResetButtonAction();
            carsErrorContent = new C65668f.CarsErrorContent(analytics1, errorEventName, heading, subText, icon2, resetButtonAction != null ? new C65668f.ResetButtonAction("", resetButtonAction.getUiPrimaryButton()) : null);
        } else {
            carsErrorContent = null;
        }
        return new C65668f.Data(new C65668f.CarSearchOrRecommendations(arrayList, carSearchResults, carsErrorContent));
    }

    public static final ShoppingContext.MultiItem toMultiItemData(@NotNull C65668f.CarSearchResults carSearchResults) {
        ShoppingContext shoppingContext;
        Intrinsics.checkNotNullParameter(carSearchResults, "<this>");
        C65668f.ShoppingContext shoppingContext2 = carSearchResults.getShoppingContext();
        if (shoppingContext2 == null || (shoppingContext = shoppingContext2.getShoppingContext()) == null) {
            return null;
        }
        return shoppingContext.getMultiItem();
    }
}
