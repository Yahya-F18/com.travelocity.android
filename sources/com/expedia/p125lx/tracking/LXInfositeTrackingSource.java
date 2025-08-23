package com.expedia.p125lx.tracking;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.p125lx.infosite.activityinfo.ActivityInfoWidgetType;
import com.expedia.p125lx.infosite.expandableinfo.ExpandableInfoWidgetType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: LXInfositeTrackingSource.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\tH&¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH&¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\tH&¢\u0006\u0004\b\u001c\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u0011J\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010 \u001a\u00020\tH&¢\u0006\u0004\b \u0010\u0011J\u000f\u0010!\u001a\u00020\tH&¢\u0006\u0004\b!\u0010\u0011J\u000f\u0010\"\u001a\u00020\tH&¢\u0006\u0004\b\"\u0010\u0011J\u000f\u0010#\u001a\u00020\tH&¢\u0006\u0004\b#\u0010\u0011J\u000f\u0010$\u001a\u00020\tH&¢\u0006\u0004\b$\u0010\u0011J\u000f\u0010%\u001a\u00020\tH&¢\u0006\u0004\b%\u0010\u0011J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH&¢\u0006\u0004\b.\u0010\u0011J\u000f\u0010/\u001a\u00020\tH&¢\u0006\u0004\b/\u0010\u0011J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\t2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\tH&¢\u0006\u0004\b5\u0010\u0011J\u000f\u00106\u001a\u00020\tH&¢\u0006\u0004\b6\u0010\u0011J\u000f\u00107\u001a\u00020\tH&¢\u0006\u0004\b7\u0010\u0011J\u000f\u00108\u001a\u00020\tH&¢\u0006\u0004\b8\u0010\u0011J\u0017\u00109\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH&¢\u0006\u0004\b9\u0010\u001aJ\u000f\u0010:\u001a\u00020\tH&¢\u0006\u0004\b:\u0010\u0011J\u0017\u0010;\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH&¢\u0006\u0004\b;\u0010\u001aJ#\u0010>\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\f2\b\u0010=\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\t2\u0006\u0010@\u001a\u00020\fH&¢\u0006\u0004\bA\u0010\u001aJ\u0017\u0010B\u001a\u00020\t2\u0006\u0010@\u001a\u00020\fH&¢\u0006\u0004\bB\u0010\u001aJ\u000f\u0010C\u001a\u00020\tH&¢\u0006\u0004\bC\u0010\u0011JI\u0010K\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\f2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\f2\u0006\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020\t2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\fH&¢\u0006\u0004\bM\u0010?J\u001f\u0010N\u001a\u00020\t2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\fH&¢\u0006\u0004\bN\u0010?J)\u0010R\u001a\u00020\t2\u0006\u0010'\u001a\u00020&2\u0006\u0010O\u001a\u00020&2\b\u0010Q\u001a\u0004\u0018\u00010PH&¢\u0006\u0004\bR\u0010S¨\u0006T"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "", "Lsk/i$b;", "bexActivityDetailsResponse", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "", "hasCampaignDeal", "isSWPApplied", "", "trackAppLXProductInformation", "(Lsk/i$b;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;ZZ)V", "", "activityId", "trackOffersLoaded", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "trackAppBucketing", "()V", "Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;", "activityInfoWidgetType", "trackLXLinkActivityInfoReadMore", "(Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;)V", "trackLXLinkActivityInfoPopUpDone", "trackLinkLXRedemptionPopUpDone", "errorMsg", "trackLXServerError", "(Ljava/lang/String;)V", "trackLXOfferError", "trackLinkLXChangeDate", "trackLinkLXRedemptionReadMore", "trackLXCheckoutWebViewLoaded", "trackLinkLXPriceBreakUpOpen", "trackLinkLXPriceBreakUpClose", "trackLXFullScreenMapDisplayed", "trackAppLXAATestInfosite", "trackLinkLXMapOpen", "trackLinkLXMapClose", "trackLinkLXGalleryOpenImage", "", "position", "trackLXGalleryImageScroll", "(I)V", "Lke/l;", "clientSideAnalytics", "trackLXGalleryVideoOpen", "(Lke/l;)V", "trackActivityWithVideo", "trackLXGalleryFullScreenVideo", "Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;", "expandableInfoWidgetType", "trackLinkLXExpandableWidgetExpand", "(Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;)V", "trackLinkLXExpandableWidgetCollapse", "trackStickySelectTicketClick", "trackTicketSectionViewed", "trackLinkLXMapSelectTicket", "trackLXReviewPageLoad", "trackLXReviewLoadingError", "trackLXReviewSelectTicket", "trackAppLXCreateTripFail", "rfrrId", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackLXReviewsTap", "(Ljava/lang/String;Ljava/lang/String;)V", Element.JSON_PROPERTY_KEY, "trackTicketAdd", "trackTicketRemove", "trackCleanlinessSeeMore", "lxActivityLocation", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "lxOfferSelectedDate", "selectedTicketCount", "lxActivityTitle", "regionId", "trackLXCheckoutStarted", "(Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/Money;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackLXReviewInfoIconDialogClosed", "trackLXReviewInfoIconClickedOpen", "totalOffersCount", "Lorg/joda/time/LocalDate;", "mSelectedDate", "trackLXOfferSectionScroll", "(IILorg/joda/time/LocalDate;)V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LXInfositeTrackingSource {
    void trackActivityWithVideo();

    void trackAppBucketing();

    void trackAppLXAATestInfosite();

    void trackAppLXCreateTripFail(@NotNull String errorMsg);

    void trackAppLXProductInformation(@NotNull AndroidActivityDetailsActivityInfoQuery.ActivityInfo bexActivityDetailsResponse, @NotNull PageUsableData pageUsableData, boolean hasCampaignDeal, boolean isSWPApplied);

    void trackCleanlinessSeeMore();

    void trackLXCheckoutStarted(String lxActivityLocation, @NotNull Money totalPrice, @NotNull String lxOfferSelectedDate, int selectedTicketCount, @NotNull String lxActivityTitle, @NotNull String regionId, @NotNull String activityId);

    void trackLXCheckoutWebViewLoaded();

    void trackLXFullScreenMapDisplayed();

    void trackLXGalleryFullScreenVideo();

    void trackLXGalleryImageScroll(int position);

    void trackLXGalleryVideoOpen(@NotNull ClientSideAnalytics clientSideAnalytics);

    void trackLXLinkActivityInfoPopUpDone(@NotNull ActivityInfoWidgetType activityInfoWidgetType);

    void trackLXLinkActivityInfoReadMore(@NotNull ActivityInfoWidgetType activityInfoWidgetType);

    void trackLXOfferError(@NotNull String errorMsg);

    void trackLXOfferSectionScroll(int position, int totalOffersCount, LocalDate mSelectedDate);

    void trackLXReviewInfoIconClickedOpen(@NotNull String rfrrId, @NotNull String linkName);

    void trackLXReviewInfoIconDialogClosed(@NotNull String rfrrId, @NotNull String linkName);

    void trackLXReviewLoadingError(@NotNull String errorMsg);

    void trackLXReviewPageLoad();

    void trackLXReviewSelectTicket();

    void trackLXReviewsTap(String rfrrId, String linkName);

    void trackLXServerError(@NotNull String errorMsg);

    void trackLinkLXChangeDate();

    void trackLinkLXExpandableWidgetCollapse(@NotNull ExpandableInfoWidgetType expandableInfoWidgetType);

    void trackLinkLXExpandableWidgetExpand(@NotNull ExpandableInfoWidgetType expandableInfoWidgetType);

    void trackLinkLXGalleryOpenImage();

    void trackLinkLXMapClose();

    void trackLinkLXMapOpen();

    void trackLinkLXMapSelectTicket();

    void trackLinkLXPriceBreakUpClose();

    void trackLinkLXPriceBreakUpOpen();

    void trackLinkLXRedemptionPopUpDone();

    void trackLinkLXRedemptionReadMore();

    void trackOffersLoaded(@NotNull String activityId, @NotNull PageUsableData pageUsableData);

    void trackStickySelectTicketClick();

    void trackTicketAdd(@NotNull String key);

    void trackTicketRemove(@NotNull String key);

    void trackTicketSectionViewed();
}
