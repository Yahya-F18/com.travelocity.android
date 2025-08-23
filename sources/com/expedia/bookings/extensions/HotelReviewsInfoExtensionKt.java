package com.expedia.bookings.extensions;

import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.data.hotels.FilterOption;
import com.expedia.bookings.data.hotels.HeaderData;
import com.expedia.bookings.data.hotels.HotelReviewsScreenResponse;
import com.expedia.bookings.data.hotels.MoreInfo;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.ProgressBarData;
import com.expedia.bookings.data.hotels.ReviewerRating;
import com.expedia.bookings.data.hotels.ReviewsAndSortAndFilter;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.bookings.data.hotels.TranslationInfo;
import com.expedia.bookings.utils.Constants;
import cz.PropertyReview;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p476og.AndroidPropertyReviewsInfoQuery;
import p538qg.PropertyReviewSummary;
import p538qg.PropertyReviews;
import p538qg.SortAndFilterViewModel;

/* compiled from: HotelReviewsInfoExtension.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\b*\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0001*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0001*\b\u0012\u0004\u0012\u00020\u000f0\u00012\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0001*\b\u0012\u0004\u0012\u00020\u00140\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u000e\u001a\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0001*\b\u0012\u0004\u0012\u00020\u00170\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u000e\u001a\u0019\u0010\u001c\u001a\u00020\u001b*\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001f\u001a\u00020\u0011*\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Log/a$d;", "", "", "reviewDisclaimerDialogButtons", "Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "toHotelReviewScreenResponse", "(Log/a$d;Ljava/util/List;)Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "Lqg/a;", "Lcom/expedia/bookings/data/hotels/HeaderData;", "toHeaderData", "(Lqg/a;Ljava/util/List;)Lcom/expedia/bookings/data/hotels/HeaderData;", "Lqg/a$f;", "Lcom/expedia/bookings/data/hotels/ProgressBarData;", "toProgressBarData", "(Ljava/util/List;)Ljava/util/List;", "Lqg/k$a;", "hotelId", "Lcom/expedia/bookings/data/hotels/NewReview;", "toReviews", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lqg/q$b;", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "toHotelReviewsSortAndFilter", "Lqg/q$a;", "Lcom/expedia/bookings/data/hotels/FilterOption;", "toOptions", "Lqg/k;", "Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", "toHotelReviewsAndSNFResponse", "(Lqg/k;Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", "Lcz/a;", "toNewReview", "(Lcz/a;Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/NewReview;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelReviewsInfoExtensionKt {
    private static final HeaderData toHeaderData(PropertyReviewSummary propertyReviewSummary, List<String> list) {
        List listM123518e;
        PropertyReviewSummary.Link link;
        PropertyReviewSummary.Uri uri;
        PropertyReviewSummary.Link link2;
        PropertyReviewSummary.Uri uri2;
        PropertyReviewSummary.Link link3;
        PropertyReviewSummary.Uri uri3;
        PropertyReviewSummary.ReviewDisclaimerUrl reviewDisclaimerUrl = propertyReviewSummary.getReviewDisclaimerUrl();
        String value = (reviewDisclaimerUrl == null || (link3 = reviewDisclaimerUrl.getLink()) == null || (uri3 = link3.getUri()) == null) ? null : uri3.getValue();
        if (value == null || value.length() == 0) {
            listM123518e = C41062e.m123518e(new DialogButton(list.get(1), null, 2, null));
        } else {
            String str = list.get(0);
            PropertyReviewSummary.ReviewDisclaimerUrl reviewDisclaimerUrl2 = propertyReviewSummary.getReviewDisclaimerUrl();
            listM123518e = C41063f.m123530q(new DialogButton(str, (reviewDisclaimerUrl2 == null || (link2 = reviewDisclaimerUrl2.getLink()) == null || (uri2 = link2.getUri()) == null) ? null : uri2.getValue()), new DialogButton(list.get(1), null, 2, null));
        }
        List list2 = listM123518e;
        PropertyReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y = propertyReviewSummary.getOverallScoreWithDescriptionA11y();
        String value2 = overallScoreWithDescriptionA11y != null ? overallScoreWithDescriptionA11y.getValue() : null;
        PropertyReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y2 = propertyReviewSummary.getOverallScoreWithDescriptionA11y();
        String accessibilityLabel = overallScoreWithDescriptionA11y2 != null ? overallScoreWithDescriptionA11y2.getAccessibilityLabel() : null;
        PropertyReviewSummary.PropertyReviewCountDetails propertyReviewCountDetails = propertyReviewSummary.getPropertyReviewCountDetails();
        String shortDescription = propertyReviewCountDetails != null ? propertyReviewCountDetails.getShortDescription() : null;
        String reviewDisclaimer = propertyReviewSummary.getReviewDisclaimer();
        PropertyReviewSummary.ReviewDisclaimerUrl reviewDisclaimerUrl3 = propertyReviewSummary.getReviewDisclaimerUrl();
        MoreInfo moreInfo = new MoreInfo(shortDescription, reviewDisclaimer, (reviewDisclaimerUrl3 == null || (link = reviewDisclaimerUrl3.getLink()) == null || (uri = link.getUri()) == null) ? null : uri.getValue(), null, null, list2, null, 88, null);
        List<PropertyReviewSummary.ReviewSummaryDetail> listM194116f = propertyReviewSummary.m194116f();
        return new HeaderData(value2, accessibilityLabel, moreInfo, listM194116f != null ? toProgressBarData(listM194116f) : null);
    }

    @NotNull
    public static final HotelReviewsScreenResponse toHotelReviewScreenResponse(@NotNull AndroidPropertyReviewsInfoQuery.ReviewInfo dVar, @NotNull List<String> reviewDisclaimerDialogButtons) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(reviewDisclaimerDialogButtons, "reviewDisclaimerDialogButtons");
        return new HotelReviewsScreenResponse(toHeaderData(dVar.getSummary().getPropertyReviewSummary(), reviewDisclaimerDialogButtons), toReviews(dVar.getPropertyReviews().m194149a(), dVar.getSummary().getPropertyReviewSummary().getPropertyId()), dVar.getPropertyReviews().getSortAndFilter().getSortAndFilterViewModel().getAppliedFilterCount(), toHotelReviewsSortAndFilter(dVar.getPropertyReviews().getSortAndFilter().getSortAndFilterViewModel().m194169b()), (int) dVar.getSummary().getPropertyReviewSummary().getTotalCount().getRaw());
    }

    @NotNull
    public static final ReviewsAndSortAndFilter toHotelReviewsAndSNFResponse(@NotNull PropertyReviews propertyReviews, @NotNull String hotelId) {
        Intrinsics.checkNotNullParameter(propertyReviews, "<this>");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        return new ReviewsAndSortAndFilter(toReviews(propertyReviews.m194149a(), hotelId), propertyReviews.getSortAndFilter().getSortAndFilterViewModel().getAppliedFilterCount(), toHotelReviewsSortAndFilter(propertyReviews.getSortAndFilter().getSortAndFilterViewModel().m194169b()), (int) propertyReviews.getSummary().getTotalCount().getRaw());
    }

    private static final List<SortAndFilter> toHotelReviewsSortAndFilter(List<SortAndFilterViewModel.SortAndFilter> list) {
        ArrayList<SortAndFilterViewModel.SortAndFilter> arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.m123810e(((SortAndFilterViewModel.SortAndFilter) obj).getTitle(), Constants.HOTEL_FILTER_TRAVELER_TYPE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (SortAndFilterViewModel.SortAndFilter sortAndFilter : arrayList) {
            arrayList2.add(new SortAndFilter(sortAndFilter.getLabel(), sortAndFilter.getTitle(), sortAndFilter.getSelected(), toOptions(sortAndFilter.m194174b())));
        }
        return arrayList2;
    }

    @NotNull
    public static final NewReview toNewReview(@NotNull PropertyReview propertyReview, @NotNull String hotelId) {
        List<PropertyReview.Message> listM61442a;
        PropertyReview.Message message;
        Intrinsics.checkNotNullParameter(propertyReview, "<this>");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        String id4 = propertyReview.getId();
        ReviewerRating reviewerRating = new ReviewerRating(null, propertyReview.getRatingOverallLabel().getValue(), propertyReview.getRatingOverallLabel().getAccessibilityLabel(), propertyReview.getSuperlative());
        PropertyReview.ReviewAuthorAttribution reviewAuthorAttribution = propertyReview.getReviewAuthorAttribution();
        String text = reviewAuthorAttribution != null ? reviewAuthorAttribution.getText() : null;
        String submissionTimeLocalized = propertyReview.getSubmissionTimeLocalized();
        String text2 = propertyReview.getText();
        PropertyReview.ReviewFooter reviewFooter = propertyReview.getReviewFooter();
        String strValueOf = String.valueOf((reviewFooter == null || (listM61442a = reviewFooter.m61442a()) == null || (message = (PropertyReview.Message) CollectionsKt.m123365x0(listM61442a, 0)) == null) ? null : message.getText());
        PropertyReview.TranslationInfo translationInfo = propertyReview.getTranslationInfo();
        return new NewReview(hotelId, id4, reviewerRating, text, submissionTimeLocalized, text2, strValueOf, translationInfo != null ? new TranslationInfo(translationInfo.getLoadingTranslationText(), translationInfo.getOriginalReviewLocale(), translationInfo.getSeeOriginalText(), translationInfo.getTranslationCallToActionLabel()) : null, false, null, 768, null);
    }

    private static final List<FilterOption> toOptions(List<SortAndFilterViewModel.Option> list) {
        List<SortAndFilterViewModel.Option> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (SortAndFilterViewModel.Option option : list2) {
            arrayList.add(new FilterOption(option.getLabel(), option.getOptionValue(), option.getIsSelected()));
        }
        return arrayList;
    }

    private static final List<ProgressBarData> toProgressBarData(List<PropertyReviewSummary.ReviewSummaryDetail> list) {
        if (list == null) {
            return null;
        }
        List<PropertyReviewSummary.ReviewSummaryDetail> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (PropertyReviewSummary.ReviewSummaryDetail reviewSummaryDetail : list2) {
            arrayList.add(new ProgressBarData(reviewSummaryDetail.getLabel(), reviewSummaryDetail.getFormattedRatingOutOfMaxA11y().getValue(), reviewSummaryDetail.getFormattedRatingOutOfMaxA11y().getAccessibilityLabel(), reviewSummaryDetail.getRatingPercentage()));
        }
        return arrayList;
    }

    private static final List<NewReview> toReviews(List<PropertyReviews.Review> list, String str) {
        TranslationInfo translationInfo;
        String text;
        List<PropertyReview.Message> listM61442a;
        PropertyReview.Message message;
        List<PropertyReviews.Review> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            PropertyReview propertyReview = ((PropertyReviews.Review) it.next()).getPropertyReview();
            String id4 = propertyReview.getId();
            ReviewerRating reviewerRating = new ReviewerRating(null, propertyReview.getRatingOverallLabel().getValue(), propertyReview.getRatingOverallLabel().getAccessibilityLabel(), propertyReview.getSuperlative());
            PropertyReview.ReviewAuthorAttribution reviewAuthorAttribution = propertyReview.getReviewAuthorAttribution();
            if (reviewAuthorAttribution != null) {
                text = reviewAuthorAttribution.getText();
                translationInfo = null;
            } else {
                translationInfo = null;
                text = null;
            }
            String submissionTimeLocalized = propertyReview.getSubmissionTimeLocalized();
            String text2 = propertyReview.getText();
            PropertyReview.ReviewFooter reviewFooter = propertyReview.getReviewFooter();
            String strValueOf = String.valueOf((reviewFooter == null || (listM61442a = reviewFooter.m61442a()) == null || (message = (PropertyReview.Message) CollectionsKt.m123365x0(listM61442a, 0)) == null) ? translationInfo : message.getText());
            PropertyReview.TranslationInfo translationInfo2 = propertyReview.getTranslationInfo();
            if (translationInfo2 != null) {
                translationInfo = new TranslationInfo(translationInfo2.getLoadingTranslationText(), translationInfo2.getOriginalReviewLocale(), translationInfo2.getSeeOriginalText(), translationInfo2.getTranslationCallToActionLabel());
            }
            arrayList.add(new NewReview(str, id4, reviewerRating, text, submissionTimeLocalized, text2, strValueOf, translationInfo, false, null, 768, null));
        }
        return arrayList;
    }
}
