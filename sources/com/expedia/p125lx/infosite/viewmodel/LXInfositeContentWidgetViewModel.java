package com.expedia.p125lx.infosite.viewmodel;

import android.graphics.Point;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.data.p075lx.LazyOffersState;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.LXDetailManager;
import com.expedia.p125lx.infosite.activityinfo.viewmodel.LXActivityInfoWidgetViewModel;
import com.expedia.p125lx.infosite.amenity.viewmodel.LXAmenityWidgetViewModel;
import com.expedia.p125lx.infosite.cleanliness.LXCleanlinessSummaryVM;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel;
import com.expedia.p125lx.infosite.discount.LXDiscountWidgetViewModel;
import com.expedia.p125lx.infosite.expandableinfo.LXExpandableInfoWidgetViewModel;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel;
import com.expedia.p125lx.infosite.offer.viewmodel.LXOfferWidgetViewModel;
import com.expedia.p125lx.infosite.offer.viewmodel.OffersComponentRecyclerViewAdapterViewModel;
import com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface;
import com.expedia.p125lx.infosite.reviews.widget.ILXReviewWidgetViewModel;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import java.util.List;
import jh1.LXBadgeRating;
import kotlin.Metadata;
import kotlin.Unit;
import md0.ActivityOfferFilterInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p604sw.AndroidOneKeyLoyaltyMessagingCardQuery;
import s72.UISPrimePageIdentity;
import sk.AndroidActivityDetailsActivityInfoQuery;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;

/* compiled from: LXInfositeContentWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u0004R\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010,R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010,R\"\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020(8&@&X¦\u000e¢\u0006\f\u001a\u0004\b7\u0010,\"\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010,R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010,R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010,R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010,R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010,R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010,R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010,R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010,R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010,R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020M0(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010,R\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010,R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010,R\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010,R\u0014\u0010Y\u001a\u00020V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020^8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`R\u0014\u0010e\u001a\u00020^8&X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010`R\u0014\u0010i\u001a\u00020f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020Z8&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\\R\u0014\u0010\u007f\u001a\u00020|8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001d\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010,R\u001c\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\r0(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010,R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010,R\u001d\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010,R\u001c\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\r0(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010,R\u001c\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\t0(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010,R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0.8&X¦\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u00101R\u001c\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010,R&\u0010ª\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030§\u00010¦\u00010¥\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R&\u0010\u00ad\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030«\u00010¦\u00010¥\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010©\u0001R\u001c\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010,R\u0018\u0010³\u0001\u001a\u00030°\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u0018\u0010·\u0001\u001a\u00030´\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010»\u0001\u001a\u00030¸\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¹\u0001\u0010º\u0001R\u001d\u0010¾\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010(8&X¦\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010,R\u001d\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030¿\u00010(8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010,R\u0018\u0010Å\u0001\u001a\u00030Â\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Æ\u0001"}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", "", "", "trackLinkLXGalleryOpenImage", "()V", "", "position", "trackLXGalleryImageScroll", "(I)V", "", "offerId", "Lmd0/z2;", "offerFilterInput", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "infositeParams", "Lws3/x;", "Lcom/expedia/bookings/data/lx/LazyOffersState;", "observer", "Lxs3/c;", "applyOfferFilters", "(Ljava/lang/String;Lmd0/z2;Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;)Lxs3/c;", "getOffersList", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;)V", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "", "shouldShowFastTrackReviewOverviewEGTnL", "()Z", "shouldShowRecommendationCarousalEGTnL", "shouldShowHighlightedReviewsEGTNL", "cleanUp", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lvt3/b;", "", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "getGalleryMediaStream", "()Lvt3/b;", "galleryMediaStream", "Lvt3/a;", "Landroid/graphics/Point;", "getDisplaySizeStream", "()Lvt3/a;", "displaySizeStream", "getCurrentGalleryItemPositionStream", "currentGalleryItemPositionStream", "getMapClickedStream", "mapClickedStream", "getScrollToOffersStream", "setScrollToOffersStream", "(Lvt3/b;)V", "scrollToOffersStream", "getShowAmenityWidgetStream", "showAmenityWidgetStream", "getShowAboutActivityStream", "showAboutActivityStream", "getShowHighlightsStream", "showHighlightsStream", "getShowMapWidgetStream", "showMapWidgetStream", "getShowCleanlinessSummaryWidgetStream", "showCleanlinessSummaryWidgetStream", "getShowInclusionsStream", "showInclusionsStream", "getShowExclusionsStream", "showExclusionsStream", "getShowKnowBeforeBookStream", "showKnowBeforeBookStream", "getShowDateRangeWidgetStream", "showDateRangeWidgetStream", "Lorg/joda/time/LocalDate;", "getSelectedDateStream", "selectedDateStream", "getStickySelectTicketVisibilityStream", "stickySelectTicketVisibilityStream", "getHideLoadingStream", "hideLoadingStream", "getPageLoadStartStream", "pageLoadStartStream", "Lcom/expedia/lx/infosite/LXDetailManager;", "getLxDetailsManager", "()Lcom/expedia/lx/infosite/LXDetailManager;", "lxDetailsManager", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "getHighlightsWidgetViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "highlightsWidgetViewModel", "Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "getInclusionsWidgetViewModel", "()Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "inclusionsWidgetViewModel", "getExclusionsWidgetViewModel", "exclusionsWidgetViewModel", "getKnowBeforeBookWidgetViewModel", "knowBeforeBookWidgetViewModel", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", "getPriceWidgetViewModel", "()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", "priceWidgetViewModel", "Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "getDiscountWidgetViewModel", "()Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "discountWidgetViewModel", "Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;", "getReviewWidgetViewModel", "()Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;", "reviewWidgetViewModel", "Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModel;", "getAmenityWidgetViewModel", "()Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModel;", "amenityWidgetViewModel", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", "getMapWidgetViewModel", "()Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", "mapWidgetViewModel", "getAboutActivityWidgetViewModel", "aboutActivityWidgetViewModel", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", "getDateRangeWidgetViewModel", "()Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", "dateRangeWidgetViewModel", "Lcom/expedia/lx/infosite/offer/viewmodel/LXOfferWidgetViewModel;", "getOffersWidgetViewModel", "()Lcom/expedia/lx/infosite/offer/viewmodel/LXOfferWidgetViewModel;", "offersWidgetViewModel", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryVM;", "getCleanlinessSummaryViewModel", "()Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryVM;", "cleanlinessSummaryViewModel", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "getHeaderBannerViewModelStream", "headerBannerViewModelStream", "getSharedUIOffersComponentParamsStream", "sharedUIOffersComponentParamsStream", "getSharedUIOffersComponentErrorStream", "sharedUIOffersComponentErrorStream", "Lsk/i$m;", "getDirectFeedbackCallToActionStream", "directFeedbackCallToActionStream", "getShowReviewWidgetStream", "showReviewWidgetStream", "getPrepareCreateTripResponseStream", "prepareCreateTripResponseStream", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "getPageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "isOneKeyEnabled", "getSwpParamsUpdate", "swpParamsUpdate", "Law3/s0;", "Luz2/d;", "Lsw/b$b;", "getOneKeyMessagingCardState", "()Law3/s0;", "oneKeyMessagingCardState", "Lsw/a$b;", "getOneKeyBannerState", "oneKeyBannerState", "getShowLoadingStream", "showLoadingStream", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "getSearchParamStream", "searchParamStream", "Ljh1/d;", "getHighlightedReviewsStream", "highlightedReviewsStream", "Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "getOffersComponentRecyclerViewAdapterViewModel", "()Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "offersComponentRecyclerViewAdapterViewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXInfositeContentWidgetViewModel {

    /* compiled from: LXInfositeContentWidgetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void cleanUp(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel) {
            lXInfositeContentWidgetViewModel.getReviewWidgetViewModel().cleanUp();
            lXInfositeContentWidgetViewModel.getMapWidgetViewModel().cleanUp();
            lXInfositeContentWidgetViewModel.getDateRangeWidgetViewModel().cleanUp();
            lXInfositeContentWidgetViewModel.getCleanlinessSummaryViewModel().cleanUp();
            lXInfositeContentWidgetViewModel.getLxDetailsManager().cleanUp();
            lXInfositeContentWidgetViewModel.getCompositeDisposable().m264282e();
        }

        public static boolean shouldShowFastTrackReviewOverviewEGTnL(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel) {
            return lXInfositeContentWidgetViewModel.getLxDependencySource().getTnLEvaluator().isVariant(TnLMVTValue.LX_PDP_FASTTRACK_REVIEW_OVERVIEW, true);
        }

        public static boolean shouldShowHighlightedReviewsEGTNL(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel) {
            return TnLEvaluator.DefaultImpls.isVariant$default(lXInfositeContentWidgetViewModel.getLxDependencySource().getTnLEvaluator(), TnLMVTValue.LX_HIGHLIGHTED_REVIEWS, false, 2, null);
        }

        public static boolean shouldShowRecommendationCarousalEGTnL(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel) {
            return lXInfositeContentWidgetViewModel.getLxDependencySource().getTnLEvaluator().isVariant(TnLMVTValue.LX_RECOMMENDATION_CAROUSAL_IN_PDP, true);
        }

        public static void trackLXGalleryImageScroll(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel, int i14) {
            lXInfositeContentWidgetViewModel.getInfositeTracking().trackLXGalleryImageScroll(i14);
        }

        public static void trackLinkLXGalleryOpenImage(@NotNull LXInfositeContentWidgetViewModel lXInfositeContentWidgetViewModel) {
            lXInfositeContentWidgetViewModel.getInfositeTracking().trackLinkLXGalleryOpenImage();
        }
    }

    @NotNull
    InterfaceC83962c applyOfferFilters(@NotNull String offerId, @NotNull ActivityOfferFilterInput offerFilterInput, @NotNull LXInfositeParams infositeParams, @NotNull InterfaceC80856x<LazyOffersState> observer);

    void cleanUp();

    @NotNull
    LXActivityInfoWidgetViewModel getAboutActivityWidgetViewModel();

    @NotNull
    LXAmenityWidgetViewModel getAmenityWidgetViewModel();

    @NotNull
    LXCleanlinessSummaryVM getCleanlinessSummaryViewModel();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<Integer> getCurrentGalleryItemPositionStream();

    @NotNull
    LXDateRangeWidgetViewModel getDateRangeWidgetViewModel();

    @NotNull
    C78332b<AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink> getDirectFeedbackCallToActionStream();

    @NotNull
    LXDiscountWidgetViewModel getDiscountWidgetViewModel();

    @NotNull
    C78331a<Point> getDisplaySizeStream();

    @NotNull
    LXExpandableInfoWidgetViewModel getExclusionsWidgetViewModel();

    @NotNull
    C78332b<List<IMedia>> getGalleryMediaStream();

    @NotNull
    C78332b<UDSBannerWidgetViewModel> getHeaderBannerViewModelStream();

    @NotNull
    C78332b<Unit> getHideLoadingStream();

    @NotNull
    C78332b<LXBadgeRating> getHighlightedReviewsStream();

    @NotNull
    LXActivityInfoWidgetViewModel getHighlightsWidgetViewModel();

    @NotNull
    LXExpandableInfoWidgetViewModel getInclusionsWidgetViewModel();

    @NotNull
    LXInfositeTrackingSource getInfositeTracking();

    @NotNull
    LXExpandableInfoWidgetViewModel getKnowBeforeBookWidgetViewModel();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    LXDetailManager getLxDetailsManager();

    @NotNull
    C78332b<Unit> getMapClickedStream();

    @NotNull
    LXMapContainerViewModel getMapWidgetViewModel();

    @NotNull
    OffersComponentRecyclerViewAdapterViewModel getOffersComponentRecyclerViewAdapterViewModel();

    void getOffersList(@NotNull LXInfositeParams infositeParams);

    @NotNull
    LXOfferWidgetViewModel getOffersWidgetViewModel();

    @NotNull
    InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> getOneKeyBannerState();

    @NotNull
    InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> getOneKeyMessagingCardState();

    @NotNull
    UISPrimePageIdentity getPageIdentity();

    @NotNull
    C78332b<Unit> getPageLoadStartStream();

    @NotNull
    PageUsableData getPageUsableData();

    @NotNull
    C78332b<String> getPrepareCreateTripResponseStream();

    @NotNull
    LXPriceWidgetViewModelInterface getPriceWidgetViewModel();

    @NotNull
    ILXReviewWidgetViewModel getReviewWidgetViewModel();

    @NotNull
    C78332b<Unit> getScrollToOffersStream();

    @NotNull
    C78332b<LXInfositeParcelableParams> getSearchParamStream();

    @NotNull
    C78332b<LocalDate> getSelectedDateStream();

    @NotNull
    C78332b<Integer> getSharedUIOffersComponentErrorStream();

    @NotNull
    C78332b<LXInfositeParams> getSharedUIOffersComponentParamsStream();

    @NotNull
    C78332b<Unit> getShowAboutActivityStream();

    @NotNull
    C78332b<Unit> getShowAmenityWidgetStream();

    @NotNull
    C78332b<Unit> getShowCleanlinessSummaryWidgetStream();

    @NotNull
    C78332b<Unit> getShowDateRangeWidgetStream();

    @NotNull
    C78332b<Unit> getShowExclusionsStream();

    @NotNull
    C78332b<Unit> getShowHighlightsStream();

    @NotNull
    C78332b<Unit> getShowInclusionsStream();

    @NotNull
    C78332b<Unit> getShowKnowBeforeBookStream();

    @NotNull
    C78332b<Boolean> getShowLoadingStream();

    @NotNull
    C78332b<Unit> getShowMapWidgetStream();

    @NotNull
    C78332b<LXInfositeParams> getShowReviewWidgetStream();

    @NotNull
    C78332b<Boolean> getStickySelectTicketVisibilityStream();

    @NotNull
    StringSource getStringSource();

    @NotNull
    C78332b<Boolean> getSwpParamsUpdate();

    @NotNull
    TripsNavUtils getTripsNavUtils();

    @NotNull
    TripsNavigationEventProducer getTripsNavigationEventProducer();

    @NotNull
    TripsViewDataHandler getTripsViewDataHandler();

    @NotNull
    C78331a<Boolean> isOneKeyEnabled();

    void setScrollToOffersStream(@NotNull C78332b<Unit> c78332b);

    boolean shouldShowFastTrackReviewOverviewEGTnL();

    boolean shouldShowHighlightedReviewsEGTNL();

    boolean shouldShowRecommendationCarousalEGTnL();

    void trackLXGalleryImageScroll(int position);

    void trackLinkLXGalleryOpenImage();
}
