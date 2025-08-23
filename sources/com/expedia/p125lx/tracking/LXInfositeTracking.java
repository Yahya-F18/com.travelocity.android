package com.expedia.p125lx.tracking;

import android.annotation.SuppressLint;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.branch.BranchEventTrackingUtils;
import com.expedia.analytics.legacy.facebook.FacebookEvents;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.Strings;
import com.expedia.p125lx.infosite.activityinfo.ActivityInfoWidgetType;
import com.expedia.p125lx.infosite.expandableinfo.ExpandableInfoWidgetType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Arrays;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC48320i0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p707wk.ActivityBadge;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: LXInfositeTracking.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b)\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u007fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J/\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0004J)\u0010&\u001a\u00020\r2\u0006\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b&\u0010'J)\u0010-\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010+H\u0017¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\r2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u0010\u0004J\u001f\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010\u0004J\u0017\u0010>\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\r2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\r2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bH\u0010GJ\u000f\u0010I\u001a\u00020\rH\u0016¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\rH\u0016¢\u0006\u0004\bJ\u0010\u0004J\u000f\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bK\u0010\u0004J\u000f\u0010L\u001a\u00020\rH\u0016¢\u0006\u0004\bL\u0010\u0004J\u0017\u0010M\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010;J\u000f\u0010N\u001a\u00020\rH\u0016¢\u0006\u0004\bN\u0010\u0004J\u0017\u0010O\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010;J#\u0010Q\u001a\u00020\r2\b\u0010P\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bQ\u0010\u000fJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010;J\u0017\u0010T\u001a\u00020\r2\u0006\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010;J\u000f\u0010U\u001a\u00020\rH\u0016¢\u0006\u0004\bU\u0010\u0004JI\u0010]\u001a\u00020\r2\b\u0010V\u001a\u0004\u0018\u00010\n2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\n2\u0006\u0010Z\u001a\u00020(2\u0006\u0010[\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\n2\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020\r2\u0006\u0010P\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b_\u0010\u000fJ\u001f\u0010`\u001a\u00020\r2\u0006\u0010P\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b`\u0010\u000fR\u0014\u0010a\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010c\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bc\u0010bR\u0014\u0010d\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bd\u0010bR\u0014\u0010e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\be\u0010bR\u0014\u0010f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bf\u0010bR\u0014\u0010g\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bg\u0010bR\u0014\u0010h\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bh\u0010bR\u0014\u0010i\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bi\u0010bR\u0014\u0010j\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bj\u0010bR\u0014\u0010k\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bk\u0010bR\u0014\u0010l\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bl\u0010bR\u0014\u0010m\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bm\u0010bR\u0014\u0010n\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bn\u0010bR\u0014\u0010o\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bo\u0010bR\u0014\u0010p\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bp\u0010bR\u0014\u0010q\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bq\u0010bR\u0014\u0010r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\br\u0010bR\u0014\u0010s\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bs\u0010bR\u0014\u0010t\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bt\u0010bR\u0014\u0010u\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u0010bR\u0014\u0010v\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bv\u0010bR\u0014\u0010w\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bw\u0010bR\u0014\u0010x\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bx\u0010bR\u0014\u0010y\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\by\u0010bR\u0014\u0010z\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bz\u0010bR\u0014\u0010{\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b{\u0010bR\u0014\u0010|\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b|\u0010bR\u0014\u0010}\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b}\u0010bR\u0014\u0010~\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b~\u0010b¨\u0006\u0080\u0001"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXInfositeTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "<init>", "()V", "Lmd0/i0;", "promoDiscountType", "Lcom/expedia/lx/tracking/LXInfositeTracking$PromoDiscountType;", "getBexActivityPromoDiscountType", "(Lmd0/i0;)Lcom/expedia/lx/tracking/LXInfositeTracking$PromoDiscountType;", "", "errorMsg", "pageName", "", "prepareErrorTracking", "(Ljava/lang/String;Ljava/lang/String;)V", "trackAppBucketing", "trackActivityWithVideo", "trackLXGalleryFullScreenVideo", "Lsk/i$b;", "bexActivityDetailsResponse", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "", "hasCampaignDeal", "isSWPApplied", "trackAppLXProductInformation", "(Lsk/i$b;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;ZZ)V", "trackLXCheckoutWebViewLoaded", "trackLinkLXChangeDate", "trackLinkLXRedemptionReadMore", "trackLinkLXRedemptionPopUpDone", "trackLinkLXPriceBreakUpOpen", "trackLinkLXPriceBreakUpClose", "trackLXFullScreenMapDisplayed", "rffr", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "selectedDate", "trackOfferLX", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "position", "totalOffersCount", "Lorg/joda/time/LocalDate;", "mSelectedDate", "trackLXOfferSectionScroll", "(IILorg/joda/time/LocalDate;)V", "Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;", "expandableInfoWidgetType", "trackLinkLXExpandableWidgetExpand", "(Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;)V", "trackLinkLXExpandableWidgetCollapse", "trackAppLXAATestInfosite", "trackLinkLXMapOpen", "trackLinkLXMapClose", "activityId", "trackOffersLoaded", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "trackLXServerError", "(Ljava/lang/String;)V", "trackLXOfferError", "trackLinkLXGalleryOpenImage", "trackLXGalleryImageScroll", "(I)V", "Lke/l;", "clientSideAnalytics", "trackLXGalleryVideoOpen", "(Lke/l;)V", "Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;", "activityInfoWidgetType", "trackLXLinkActivityInfoReadMore", "(Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;)V", "trackLXLinkActivityInfoPopUpDone", "trackStickySelectTicketClick", "trackTicketSectionViewed", "trackLinkLXMapSelectTicket", "trackLXReviewPageLoad", "trackLXReviewLoadingError", "trackLXReviewSelectTicket", "trackAppLXCreateTripFail", "rfrrId", "trackLXReviewsTap", Element.JSON_PROPERTY_KEY, "trackTicketAdd", "trackTicketRemove", "trackCleanlinessSeeMore", "lxActivityLocation", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "lxOfferSelectedDate", "selectedTicketCount", "lxActivityTitle", "regionId", "trackLXCheckoutStarted", "(Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/Money;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackLXReviewInfoIconDialogClosed", "trackLXReviewInfoIconClickedOpen", "TAG", "Ljava/lang/String;", "LX_INFOSITE_INFORMATION", "LX_INFO", "LX_STICKY_SELECT_TICKET_BUTTON", "LX_STICKY_SELECT_TICKET_BUTTON_FADE", "LX_WEB_VIEW_CHECKOUT", "LX_WEB_VIEW_CHECKOUT_REF", "APP_LX_INFOSITE", "LX_MAP_VISIBLE", "LX_MAP_OPEN", "LX_MAP_CLOSE", "LX_CHANGE_DATE", "LX_GALLERY_OPEN", "LX_GALLERY_SCROLL", "LX_INSOFITE_EXPAND", "LX_INSOFITE_COLLAPSE", "LX_MAP_SELECT_TICKET", "LX_INFOSITE_REVIEWS", "LX_REVIEWS", "LX_REVIEWS_ERROR", "LX_REVIEWS_SELECT_TICKET", "LX_CREATE_TRIP_FAIL", "LX_REVIEWS_TAP", "LX_TICKET_ADD", "LX_TICKET_REMOVE", "lxInfositeOffers", "LX_OFFER_SCROLL", "LX_ACTIVITY_WITH_VIDEO", "LX_ACTIVITY_VIDEO_FULLSCREEN", "PromoDiscountType", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXInfositeTracking extends OmnitureTracking implements LXInfositeTrackingSource {
    public static final int $stable = 0;

    @NotNull
    private static final String APP_LX_INFOSITE = "App.LX.Infosite";

    @NotNull
    public static final LXInfositeTracking INSTANCE = new LXInfositeTracking();

    @NotNull
    private static final String LX_ACTIVITY_VIDEO_FULLSCREEN = "APP.LX.IS.Media.viewvideo.fullscreen";

    @NotNull
    private static final String LX_ACTIVITY_WITH_VIDEO = "App.LX.IS.Activitywithvideo";

    @NotNull
    private static final String LX_CHANGE_DATE = "App.LX.Info.DateChange";

    @NotNull
    private static final String LX_CREATE_TRIP_FAIL = "App.LX.IS.CTRIP.FAIL";

    @NotNull
    private static final String LX_GALLERY_OPEN = "App.LX.IS.Gallery.OpenImage";

    @NotNull
    private static final String LX_GALLERY_SCROLL = "LX.IS.MEDIA.Scroll.%s";

    @NotNull
    private static final String LX_INFO = "LX Info";

    @NotNull
    private static final String LX_INFOSITE_INFORMATION = "App.LX.Infosite.Information";

    @NotNull
    private static final String LX_INFOSITE_REVIEWS = "Infosite Reviews";

    @NotNull
    private static final String LX_INSOFITE_COLLAPSE = "App.LX.Infosite.Collapse";

    @NotNull
    private static final String LX_INSOFITE_EXPAND = "App.LX.Infosite.Expand";

    @NotNull
    private static final String LX_MAP_CLOSE = "App.LX.Info.CloseMap";

    @NotNull
    private static final String LX_MAP_OPEN = "App.LX.Info.OpenMap";

    @NotNull
    private static final String LX_MAP_SELECT_TICKET = "App.LX.Maps.Ticket.Select.Sticky";

    @NotNull
    private static final String LX_MAP_VISIBLE = "App.LX.Infosite.Map";

    @NotNull
    private static final String LX_OFFER_SCROLL = "App.LX.Info.Scroll.Offer.%s";

    @NotNull
    private static final String LX_REVIEWS = "App.LX.Reviews";

    @NotNull
    private static final String LX_REVIEWS_ERROR = "App.LX.Reviews.Error";

    @NotNull
    private static final String LX_REVIEWS_SELECT_TICKET = "App.LX.Reviews.Ticket.Select.Sticky";

    @NotNull
    private static final String LX_REVIEWS_TAP = "App.LX.Infosite.ReviewsTap";

    @NotNull
    private static final String LX_STICKY_SELECT_TICKET_BUTTON = "App.LX.Ticket.Select.Sticky";

    @NotNull
    private static final String LX_STICKY_SELECT_TICKET_BUTTON_FADE = "App.LX.IS.Select-Ticket.Fade";

    @NotNull
    private static final String LX_TICKET_ADD = "App.LX.Ticket.Add.";

    @NotNull
    private static final String LX_TICKET_REMOVE = "App.LX.Ticket.Remove.";

    @NotNull
    private static final String LX_WEB_VIEW_CHECKOUT = "App.LX.Checkout.Payment";

    @NotNull
    private static final String LX_WEB_VIEW_CHECKOUT_REF = "App.LX.IS.WEBV.LOAD";

    @NotNull
    private static final String TAG = "LXInfositeTracking";

    @NotNull
    private static final String lxInfositeOffers = "App.LX.Infosite.Offers";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LXInfositeTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXInfositeTracking$PromoDiscountType;", "", "<init>", "(Ljava/lang/String;I)V", "MIP", Constants.MOD_PROMO_TYPE, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PromoDiscountType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PromoDiscountType[] $VALUES;
        public static final PromoDiscountType MIP = new PromoDiscountType("MIP", 0);
        public static final PromoDiscountType MOD = new PromoDiscountType(Constants.MOD_PROMO_TYPE, 1);
        public static final PromoDiscountType NONE = new PromoDiscountType(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

        private static final /* synthetic */ PromoDiscountType[] $values() {
            return new PromoDiscountType[]{MIP, MOD, NONE};
        }

        static {
            PromoDiscountType[] promoDiscountTypeArr$values = $values();
            $VALUES = promoDiscountTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(promoDiscountTypeArr$values);
        }

        private PromoDiscountType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<PromoDiscountType> getEntries() {
            return $ENTRIES;
        }

        public static PromoDiscountType valueOf(String str) {
            return (PromoDiscountType) Enum.valueOf(PromoDiscountType.class, str);
        }

        public static PromoDiscountType[] values() {
            return (PromoDiscountType[]) $VALUES.clone();
        }
    }

    /* compiled from: LXInfositeTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ExpandableInfoWidgetType.values().length];
            try {
                iArr[ExpandableInfoWidgetType.INCLUSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExpandableInfoWidgetType.EXCLUSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExpandableInfoWidgetType.KNOW_BEFORE_YOU_BOOK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ActivityInfoWidgetType.values().length];
            try {
                iArr2[ActivityInfoWidgetType.ABOUT_THE_ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ActivityInfoWidgetType.HIGHLIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC48320i0.values().length];
            try {
                iArr3[EnumC48320i0.f192636j.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[EnumC48320i0.f192634h.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private LXInfositeTracking() {
    }

    private final PromoDiscountType getBexActivityPromoDiscountType(EnumC48320i0 promoDiscountType) {
        int i14 = promoDiscountType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[promoDiscountType.ordinal()];
        return i14 != 1 ? i14 != 2 ? PromoDiscountType.NONE : PromoDiscountType.MIP : PromoDiscountType.MOD;
    }

    private final void prepareErrorTracking(String errorMsg, String pageName) {
        Log.m40552d(TAG, "Tracking \"" + pageName + "\" Infosite errors...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX(pageName);
        appAnalyticsInternalTrackAppLX.setProp(36, errorMsg);
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackActivityWithVideo() {
        OmnitureTracking.trackLinkLX(LX_ACTIVITY_WITH_VIDEO, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackAppBucketing() {
        Log.m40552d(TAG, "Tracking \"App.LX.Infosite.Information\" pageLoad...");
        OmnitureTracking.internalTrackAppLX("App.LX.Infosite.Information").track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackAppLXAATestInfosite() {
        Log.m40552d(TAG, "Tracking \"App.LX.Infosite.Information\" pageLoad...");
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setAppState("App.LX.Infosite.Information");
        freshTrackingObject.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackAppLXCreateTripFail(@NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Log.m40552d(TAG, "Tracking \"App.LX.Infosite.Information\" Create Trip Fail...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX("App.LX.Infosite.Information");
        appAnalyticsInternalTrackAppLX.setProp(36, errorMsg);
        appAnalyticsInternalTrackAppLX.setProp(16, LX_CREATE_TRIP_FAIL);
        appAnalyticsInternalTrackAppLX.setEvar(28, LX_CREATE_TRIP_FAIL);
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackAppLXProductInformation(@NotNull AndroidActivityDetailsActivityInfoQuery.ActivityInfo bexActivityDetailsResponse, @NotNull PageUsableData pageUsableData, boolean hasCampaignDeal, boolean isSWPApplied) {
        AndroidActivityDetailsActivityInfoQuery.Secondary p0VarM215502a;
        ActivityBadge activityBadgeM215555a;
        Intrinsics.checkNotNullParameter(bexActivityDetailsResponse, "bexActivityDetailsResponse");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Log.m40552d(TAG, "\"App.LX.Infosite.Information\" pageLoad...");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase("App.LX.Infosite.Information", pageUsableData, "local expert");
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        StringBuilder sb6 = new StringBuilder();
        List<AndroidActivityDetailsActivityInfoQuery.Availability> listM215484b = bexActivityDetailsResponse.m215484b();
        appAnalyticsCreateTrackPageLoadEventBase.setProp(4, bexActivityDetailsResponse.getLocation().getEvent().getRegion().getRegionId());
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(4, "D=c4");
        if (!listM215484b.isEmpty()) {
            Date dateM215526a = ((AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123361v0(listM215484b)).getDate().getDate();
            Date dateM215526a2 = ((AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123304G0(listM215484b)).getDate().getDate();
            OmnitureTracking.setDateValues(appAnalyticsCreateTrackPageLoadEventBase, new LocalDate(dateM215526a.getYear(), dateM215526a.getMonth(), dateM215526a.getDay()), new LocalDate(dateM215526a2.getYear(), dateM215526a2.getMonth(), dateM215526a2.getDay()));
        }
        AndroidActivityDetailsActivityInfoQuery.Badges dVarM215475a = bexActivityDetailsResponse.getActivity().getBadges();
        PromoDiscountType bexActivityPromoDiscountType = getBexActivityPromoDiscountType((dVarM215475a == null || (p0VarM215502a = dVarM215475a.getSecondary()) == null || (activityBadgeM215555a = p0VarM215502a.getActivityBadge()) == null) ? null : activityBadgeM215555a.getType());
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(sb4.toString());
        if (sb5.length() > 0) {
            appAnalyticsCreateTrackPageLoadEventBase.setEvar(43, sb5.toString());
        }
        if (hasCampaignDeal) {
            sb6.append("|App.LX.Infosite.Campaign.Deals");
        }
        appAnalyticsCreateTrackPageLoadEventBase.setProp(16, sb6.toString());
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(28, sb6.toString());
        StringBuilder sb7 = new StringBuilder("event32");
        if (bexActivityPromoDiscountType == PromoDiscountType.MOD) {
            sb7.append(",event226");
        }
        sb7.append(",event357=");
        if (CollectionUtils.isEmpty(bexActivityDetailsResponse.getGallery().m215560a())) {
            sb7.append(0);
        } else {
            sb7.append(bexActivityDetailsResponse.getGallery().m215560a().size());
        }
        if (Strings.isNotEmpty(bexActivityDetailsResponse.getActivity().getThirdPartyPartnerName())) {
            sb7.append(",event430");
        }
        if (isSWPApplied) {
            sb7.append(",event118");
        }
        String string = sb7.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(string);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackCleanlinessSeeMore() {
        OmnitureTracking.trackLinkLX("App.LX.Infosite.Cleanliness.More", LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXCheckoutStarted(String lxActivityLocation, @NotNull Money totalPrice, @NotNull String lxOfferSelectedDate, int selectedTicketCount, @NotNull String lxActivityTitle, @NotNull String regionId, @NotNull String activityId) {
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(lxOfferSelectedDate, "lxOfferSelectedDate");
        Intrinsics.checkNotNullParameter(lxActivityTitle, "lxActivityTitle");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        BranchEventTrackingUtils.trackLXDetails(lxActivityLocation, totalPrice, lxOfferSelectedDate, selectedTicketCount, lxActivityTitle, activityId);
        FacebookEvents.trackLXCheckout(activityId, lxActivityLocation == null ? "" : lxActivityLocation, regionId, totalPrice);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXCheckoutWebViewLoaded() {
        Log.m40552d(TAG, "Tracking \"App.LX.Checkout.Payment\" pageLoad...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX(LX_WEB_VIEW_CHECKOUT);
        appAnalyticsInternalTrackAppLX.setProp(16, LX_WEB_VIEW_CHECKOUT_REF);
        appAnalyticsInternalTrackAppLX.setEvar(28, LX_WEB_VIEW_CHECKOUT_REF);
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXFullScreenMapDisplayed() {
        Log.m40552d(TAG, "Tracking \"App.LX.Infosite.Map\" pageLoad...");
        OmnitureTracking.internalTrackAppLX(LX_MAP_VISIBLE).track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXGalleryFullScreenVideo() {
        OmnitureTracking.trackLinkLX(LX_ACTIVITY_VIDEO_FULLSCREEN, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXGalleryImageScroll(int position) {
        String str = String.format(LX_GALLERY_SCROLL, Arrays.copyOf(new Object[]{Integer.valueOf(position)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        OmnitureTracking.trackLinkLX(str, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXGalleryVideoOpen(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        OmnitureTracking.trackLinkLX("APP." + clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXLinkActivityInfoPopUpDone(@NotNull ActivityInfoWidgetType activityInfoWidgetType) {
        String str;
        Intrinsics.checkNotNullParameter(activityInfoWidgetType, "activityInfoWidgetType");
        int i14 = WhenMappings.$EnumSwitchMapping$1[activityInfoWidgetType.ordinal()];
        if (i14 == 1) {
            str = "App.LX.Infosite.Activitypopup.Done";
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "App.LX.Infosite.Highlightspopup.Done";
        }
        OmnitureTracking.trackLinkLX(str, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXLinkActivityInfoReadMore(@NotNull ActivityInfoWidgetType activityInfoWidgetType) {
        String str;
        Intrinsics.checkNotNullParameter(activityInfoWidgetType, "activityInfoWidgetType");
        int i14 = WhenMappings.$EnumSwitchMapping$1[activityInfoWidgetType.ordinal()];
        if (i14 == 1) {
            str = "App.LX.Infosite.ActivityDescription.ReadMore";
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "App.LX.Infosite.Highlights.ReadMore";
        }
        OmnitureTracking.trackLinkLX(str, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXOfferError(@NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        prepareErrorTracking(errorMsg, lxInfositeOffers);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    @SuppressLint({"SimpleDateFormat"})
    public void trackLXOfferSectionScroll(int position, int totalOffersCount, LocalDate mSelectedDate) {
        if (mSelectedDate != null) {
            String strLocalDateToyyyyMMddSafe = ApiDateUtils.localDateToyyyyMMddSafe(mSelectedDate);
            String str = String.format(LX_OFFER_SCROLL, Arrays.copyOf(new Object[]{Integer.valueOf(position)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            trackOfferLX(str + AgentHeaderCreator.AGENT_DIVIDER + totalOffersCount, LX_INFO, strLocalDateToyyyyMMddSafe);
        }
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXReviewInfoIconClickedOpen(@NotNull String rfrrId, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(rfrrId, "rfrrId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.trackLinkLX(rfrrId, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXReviewInfoIconDialogClosed(@NotNull String rfrrId, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(rfrrId, "rfrrId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.trackLinkLX(rfrrId, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXReviewLoadingError(@NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        OmnitureTracking.reviewLoadingError(LX_REVIEWS_ERROR, "local expert", errorMsg);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXReviewPageLoad() {
        Log.m40552d(TAG, "Tracking \"App.LX.Reviews\" pageLoad...");
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setAppState("App.LX.Reviews");
        freshTrackingObject.setEvar(2, "D=c2");
        freshTrackingObject.setProp(2, "local expert");
        freshTrackingObject.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXReviewSelectTicket() {
        OmnitureTracking.trackLinkLX(LX_REVIEWS_SELECT_TICKET, LX_INFOSITE_REVIEWS);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXReviewsTap(String rfrrId, String linkName) {
        if (rfrrId == null) {
            rfrrId = LX_REVIEWS_TAP;
        }
        if (linkName == null) {
            linkName = LX_INFO;
        }
        OmnitureTracking.trackLinkLX(rfrrId, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLXServerError(@NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        prepareErrorTracking(errorMsg, "App.LX.Infosite.Information");
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXChangeDate() {
        OmnitureTracking.trackLinkLX(LX_CHANGE_DATE, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXExpandableWidgetCollapse(@NotNull ExpandableInfoWidgetType expandableInfoWidgetType) {
        String str;
        Intrinsics.checkNotNullParameter(expandableInfoWidgetType, "expandableInfoWidgetType");
        int i14 = WhenMappings.$EnumSwitchMapping$0[expandableInfoWidgetType.ordinal()];
        if (i14 == 1) {
            str = "App.LX.Infosite.Collapse.Inclusions";
        } else if (i14 == 2) {
            str = "App.LX.Infosite.Collapse.Exclusions";
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "App.LX.Infosite.Collapse.Know Before You Book";
        }
        OmnitureTracking.trackLinkLX(str, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXExpandableWidgetExpand(@NotNull ExpandableInfoWidgetType expandableInfoWidgetType) {
        String str;
        Intrinsics.checkNotNullParameter(expandableInfoWidgetType, "expandableInfoWidgetType");
        int i14 = WhenMappings.$EnumSwitchMapping$0[expandableInfoWidgetType.ordinal()];
        if (i14 == 1) {
            str = "App.LX.Infosite.Expand.Inclusions";
        } else if (i14 == 2) {
            str = "App.LX.Infosite.Expand.Exclusions";
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "App.LX.Infosite.Expand.Know Before You Book";
        }
        OmnitureTracking.trackLinkLX(str, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXGalleryOpenImage() {
        OmnitureTracking.trackLinkLX(LX_GALLERY_OPEN, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXMapClose() {
        OmnitureTracking.trackLinkLX(LX_MAP_CLOSE, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXMapOpen() {
        OmnitureTracking.trackLinkLX(LX_MAP_OPEN, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXMapSelectTicket() {
        OmnitureTracking.trackLinkLX(LX_MAP_SELECT_TICKET, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXPriceBreakUpClose() {
        OmnitureTracking.trackLinkLX("App.LX.Infosite.Close.PriceBreakup", LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXPriceBreakUpOpen() {
        OmnitureTracking.trackLinkLX("App.LX.Infosite.Open.PriceBreakup", LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXRedemptionPopUpDone() {
        OmnitureTracking.trackLinkLX("App.LX.Infosite.Addresspopup.Done", LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackLinkLXRedemptionReadMore() {
        OmnitureTracking.trackLinkLX("App.LX.Infosite.Address.ReadMore", LX_INFO);
    }

    public final void trackOfferLX(@NotNull String rffr, String linkName, String selectedDate) {
        Intrinsics.checkNotNullParameter(rffr, "rffr");
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, rffr);
        freshTrackingObject.setProp(16, rffr);
        freshTrackingObject.setProp(6, selectedDate);
        AppAnalytics.trackLink$default(freshTrackingObject, linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackOffersLoaded(@NotNull String activityId, @NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Log.m40552d(TAG, "Tracking Offers \"App.LX.Infosite.Offers\" pageLoad...");
        AppAnalytics appAnalyticsInternalTrackAppLX = OmnitureTracking.internalTrackAppLX(lxInfositeOffers);
        appAnalyticsInternalTrackAppLX.setProducts(";LX:" + activityId + ";;");
        OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsInternalTrackAppLX, pageUsableData);
        appAnalyticsInternalTrackAppLX.track();
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackStickySelectTicketClick() {
        OmnitureTracking.trackLinkLX(LX_STICKY_SELECT_TICKET_BUTTON, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackTicketAdd(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        OmnitureTracking.trackLinkLX(LX_TICKET_ADD + key, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackTicketRemove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        OmnitureTracking.trackLinkLX(LX_TICKET_REMOVE + key, LX_INFO);
    }

    @Override // com.expedia.p125lx.tracking.LXInfositeTrackingSource
    public void trackTicketSectionViewed() {
        OmnitureTracking.trackLinkLX(LX_STICKY_SELECT_TICKET_BUTTON_FADE, LX_INFO);
    }
}
