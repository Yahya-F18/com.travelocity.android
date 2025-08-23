package com.expedia.p125lx.searchresults.viewmodel;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.data.p075lx.DistanceUnit;
import com.expedia.bookings.data.p075lx.LXDistanceInfo;
import com.expedia.bookings.data.p075lx.LocationType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.reviews.viewmodel.ReviewDisclaimerPopUpViewModel;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.discountbadge.LXBadgeViewModel;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import java.util.List;
import jh1.LXBadgeRating;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p475of.Activity;
import vt3.C78332b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: ActivityViewHolderViewModel.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0004\u009f\u0001 \u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0014¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010&J\r\u0010)\u001a\u00020\u0014¢\u0006\u0004\b)\u0010&J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u00103R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b4\u00103R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b5\u00103R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b9\u00108R%\u0010<\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010:0:0\u00068\u0006¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b=\u00103R%\u0010>\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u00103R%\u0010@\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u00103R%\u0010B\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\bB\u00101\u001a\u0004\bC\u00103R%\u0010D\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000b0\u000b0\u00068\u0006¢\u0006\f\n\u0004\bD\u00101\u001a\u0004\bE\u00103R1\u0010H\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020G ;*\n\u0012\u0004\u0012\u00020G\u0018\u00010F0F0\u00068\u0006¢\u0006\f\n\u0004\bH\u00101\u001a\u0004\bI\u00103R%\u0010K\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010J0J0\u00068\u0006¢\u0006\f\n\u0004\bK\u00101\u001a\u0004\bL\u00103R%\u0010M\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\bM\u00101\u001a\u0004\bN\u00103R%\u0010O\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\bO\u00101\u001a\u0004\bP\u00103R%\u0010Q\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\bQ\u00101\u001a\u0004\bR\u00103R1\u0010S\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 ;*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010F0F0\u00068\u0006¢\u0006\f\n\u0004\bS\u00101\u001a\u0004\bT\u00103R%\u0010U\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00140\u00140\u00068\u0006¢\u0006\f\n\u0004\bU\u00101\u001a\u0004\bV\u00103R%\u0010X\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010W0W0\u00068\u0006¢\u0006\f\n\u0004\bX\u00101\u001a\u0004\bY\u00103R%\u0010Z\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\bZ\u00101\u001a\u0004\b[\u00103R%\u0010\\\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00140\u00140\u00068\u0006¢\u0006\f\n\u0004\b\\\u00101\u001a\u0004\b]\u00103R%\u0010^\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b^\u00101\u001a\u0004\b\u001f\u00103R%\u0010\"\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u00101\u001a\u0004\b_\u00103R%\u0010`\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b`\u00101\u001a\u0004\ba\u00103R%\u0010c\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010b0b0\u00068\u0006¢\u0006\f\n\u0004\bc\u00101\u001a\u0004\bd\u00103R%\u0010e\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\be\u00101\u001a\u0004\bf\u00103R1\u0010h\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020g ;*\n\u0012\u0004\u0012\u00020g\u0018\u00010F0F0\u00068\u0006¢\u0006\f\n\u0004\bh\u00101\u001a\u0004\bi\u00103R%\u0010j\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000b0\u000b0\u00068\u0006¢\u0006\f\n\u0004\bj\u00101\u001a\u0004\bk\u00103R%\u0010l\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u000b0\u000b0\u00068\u0006¢\u0006\f\n\u0004\bl\u00101\u001a\u0004\bm\u00103R%\u0010n\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\bn\u00101\u001a\u0004\bo\u00103R\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR$\u0010t\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR$\u0010z\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010u\u001a\u0004\b{\u0010w\"\u0004\b|\u0010yR1\u0010~\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 ;*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010}0}0\u00068\u0006¢\u0006\f\n\u0004\b~\u00101\u001a\u0004\b\u007f\u00103R(\u0010\u0080\u0001\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010u\u001a\u0005\b\u0081\u0001\u0010w\"\u0005\b\u0082\u0001\u0010yR(\u0010\u0083\u0001\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010u\u001a\u0005\b\u0084\u0001\u0010w\"\u0005\b\u0085\u0001\u0010yR'\u0010\u0086\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010-\"\u0005\b,\u0010\u0089\u0001R(\u0010\u008a\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008a\u0001\u0010\u0087\u0001\u001a\u0005\b\u008b\u0001\u0010-\"\u0006\b\u008c\u0001\u0010\u0089\u0001R \u0010\u0091\u0001\u001a\u00020W8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010\u0096\u0001\u001a\u00030\u0092\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001f\u0010\u0097\u0001\u001a\u00020W8\u0006X\u0086D¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u0090\u0001R \u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u00101\u001a\u0005\b\u009b\u0001\u00103R-\u0010\u009d\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020W0\u009c\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u00101\u001a\u0005\b\u009e\u0001\u00103¨\u0006¡\u0001"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "Lvt3/b;", "", "selectedActivityStream", "Lkb2/k2;", "showSnackbarSubject", "", "showLoaderSubject", "Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;", "primaryBadgeViewModel", "secondaryBadgeViewModel", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/lx/common/LXHelperSource;Lvt3/b;Lvt3/b;Lvt3/b;Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;)V", "Lcom/expedia/bookings/data/lx/LocationType;", "locationType", "", "setDistanceIcon", "(Lcom/expedia/bookings/data/lx/LocationType;)V", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "distanceInfo", "setDistanceText", "(Lcom/expedia/bookings/data/lx/LXDistanceInfo;)V", "setDistanceTextContDesc", "(Lcom/expedia/bookings/data/lx/LXDistanceInfo;)Ljava/lang/String;", "Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel$ActivityInfoContentDesc;", "activityInfoContentDesc", "getActivityItemContentDesc", "(Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel$ActivityInfoContentDesc;)Ljava/lang/String;", "Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel$ActivityPriceContentDesc;", "activityPriceContentDesc", "getActivityPriceDesc", "(Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel$ActivityPriceContentDesc;)Ljava/lang/String;", "lxReviewInfoIconClicked", "()V", "lxReviewInfoIconDialogClosed", "lxPriceInfoIconClickedOpen", "lxPriceInfoIconDialogClosed", "isHighlightedReviewsEnabled", "()Z", "setReviewInfoIconContDesc", "()Ljava/lang/String;", "setPriceInfoIconContDesc", "Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/lx/common/LXHelperSource;", "Lvt3/b;", "getSelectedActivityStream", "()Lvt3/b;", "getShowSnackbarSubject", "getShowLoaderSubject", "Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;", "getPrimaryBadgeViewModel", "()Lcom/expedia/lx/common/discountbadge/LXBadgeViewModel;", "getSecondaryBadgeViewModel", "Lcom/expedia/lx/searchresults/LXAdapterItem$ActivityItemBEX;", "kotlin.jvm.PlatformType", "activityInfoStream", "getActivityInfoStream", "activityTitleStream", "getActivityTitleStream", "activityImageStream", "getActivityImageStream", "durationStream", "getDurationStream", "durationSectionVisibilityStream", "getDurationSectionVisibilityStream", "", "Lof/a$a;", "ratingStream", "getRatingStream", "Ljh1/d;", "highLightedReviewStream", "getHighLightedReviewStream", "vbpLowestPriceStream", "getVbpLowestPriceStream", "strikeOutPriceStream", "getStrikeOutPriceStream", "activityPriceStream", "getActivityPriceStream", "ticketTypeStream", "getTicketTypeStream", "itemViewClickStream", "getItemViewClickStream", "", "distanceIconStream", "getDistanceIconStream", "distanceTextStream", "getDistanceTextStream", "textPriceSubject", "getTextPriceSubject", "activityItemContentDesc", "getActivityPriceContentDesc", "activityRatingContentDesc", "getActivityRatingContentDesc", "Lkb2/s1;", "activitySaveItemStream", "getActivitySaveItemStream", "reviewInfoIconText", "getReviewInfoIconText", "Lcom/expedia/bookings/data/hotels/DialogButton;", "reviewActionDialogButtonsStream", "getReviewActionDialogButtonsStream", "showBottomReviewContainerWithDisclaimer", "getShowBottomReviewContainerWithDisclaimer", "showBottomReviewContainerWithoutDisclaimer", "getShowBottomReviewContainerWithoutDisclaimer", "bottomContainerRatingStream", "getBottomContainerRatingStream", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lke/l;", "infoIconDialogOpenAnalytics", "Lke/l;", "getInfoIconDialogOpenAnalytics", "()Lke/l;", "setInfoIconDialogOpenAnalytics", "(Lke/l;)V", "infoIconCloseDialogAnalytics", "getInfoIconCloseDialogAnalytics", "setInfoIconCloseDialogAnalytics", "Lcom/expedia/util/Optional;", "showStrikeThroughPriceInfoTrigger", "getShowStrikeThroughPriceInfoTrigger", "priceInfoIconDialogOpenAnalytics", "getPriceInfoIconDialogOpenAnalytics", "setPriceInfoIconDialogOpenAnalytics", "priceInfoIconCloseDialogAnalytics", "getPriceInfoIconCloseDialogAnalytics", "setPriceInfoIconCloseDialogAnalytics", "reviewInfoIconContDesc", "Ljava/lang/String;", "getReviewInfoIconContDesc", "(Ljava/lang/String;)V", "priceDisclaimerIconContDesc", "getPriceDisclaimerIconContDesc", "setPriceDisclaimerIconContDesc", "stpTextSize$delegate", "Lkotlin/Lazy;", "getStpTextSize", "()I", "stpTextSize", "Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "reviewDisclaimerPopUpViewModel$delegate", "getReviewDisclaimerPopUpViewModel", "()Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "reviewDisclaimerPopUpViewModel", "typeFaceByStyle", "I", "getTypeFaceByStyle", "freeCancellationStream", "getFreeCancellationStream", "Lkotlin/Pair;", "freeCancellationStyle", "getFreeCancellationStyle", "ActivityInfoContentDesc", "ActivityPriceContentDesc", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ActivityViewHolderViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> activityImageStream;

    @NotNull
    private final C78332b<LXAdapterItem.ActivityItemBEX> activityInfoStream;

    @NotNull
    private final C78332b<String> activityItemContentDesc;

    @NotNull
    private final C78332b<String> activityPriceContentDesc;

    @NotNull
    private final C78332b<String> activityPriceStream;

    @NotNull
    private final C78332b<String> activityRatingContentDesc;

    @NotNull
    private final C78332b<TripsSaveItemVM> activitySaveItemStream;

    @NotNull
    private final C78332b<String> activityTitleStream;

    @NotNull
    private final C78332b<String> bottomContainerRatingStream;

    @NotNull
    private final C78332b<Integer> distanceIconStream;

    @NotNull
    private final C78332b<String> distanceTextStream;

    @NotNull
    private final C78332b<Boolean> durationSectionVisibilityStream;

    @NotNull
    private final C78332b<String> durationStream;

    @NotNull
    private final C78332b<String> freeCancellationStream;

    @NotNull
    private final C78332b<Pair<Integer, Integer>> freeCancellationStyle;

    @NotNull
    private final C78332b<LXBadgeRating> highLightedReviewStream;
    private ClientSideAnalytics infoIconCloseDialogAnalytics;
    private ClientSideAnalytics infoIconDialogOpenAnalytics;

    @NotNull
    private final C78332b<Unit> itemViewClickStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final LXHelperSource lxHelper;

    @NotNull
    private String priceDisclaimerIconContDesc;
    private ClientSideAnalytics priceInfoIconCloseDialogAnalytics;
    private ClientSideAnalytics priceInfoIconDialogOpenAnalytics;

    @NotNull
    private final LXBadgeViewModel primaryBadgeViewModel;

    @NotNull
    private final C78332b<List<Activity.AverageScorePhrasePart>> ratingStream;

    @NotNull
    private final C78332b<List<DialogButton>> reviewActionDialogButtonsStream;

    /* renamed from: reviewDisclaimerPopUpViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewDisclaimerPopUpViewModel;

    @NotNull
    private String reviewInfoIconContDesc;

    @NotNull
    private final C78332b<String> reviewInfoIconText;

    @NotNull
    private final LXBadgeViewModel secondaryBadgeViewModel;

    @NotNull
    private final C78332b<String> selectedActivityStream;

    @NotNull
    private final C78332b<Boolean> showBottomReviewContainerWithDisclaimer;

    @NotNull
    private final C78332b<Boolean> showBottomReviewContainerWithoutDisclaimer;

    @NotNull
    private final C78332b<Boolean> showLoaderSubject;

    @NotNull
    private final C78332b<TripsViewData> showSnackbarSubject;

    @NotNull
    private final C78332b<Optional<String>> showStrikeThroughPriceInfoTrigger;

    /* renamed from: stpTextSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy stpTextSize;

    @NotNull
    private final C78332b<String> strikeOutPriceStream;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<Unit> textPriceSubject;

    @NotNull
    private final C78332b<List<String>> ticketTypeStream;
    private final int typeFaceByStyle;

    @NotNull
    private final C78332b<String> vbpLowestPriceStream;

    /* compiled from: ActivityViewHolderViewModel.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J£\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u0006;"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel$ActivityInfoContentDesc;", "", "activityName", "", "secondaryBadgeText", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "strikeOutPrice", "activityPrice", "rating", "ratingSuperlativeString", "reviewsText", "ticketType", "", "distanceInfo", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "primaryBadgeText", "vbpLowestPrice", "reviewInfoIconText", "freeCancellation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/lx/LXDistanceInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivityName", "()Ljava/lang/String;", "getSecondaryBadgeText", "getDuration", "getStrikeOutPrice", "getActivityPrice", "getRating", "getRatingSuperlativeString", "getReviewsText", "getTicketType", "()Ljava/util/List;", "getDistanceInfo", "()Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "getPrimaryBadgeText", "getVbpLowestPrice", "getReviewInfoIconText", "getFreeCancellation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActivityInfoContentDesc {

        @NotNull
        private final String activityName;

        @NotNull
        private final String activityPrice;
        private final LXDistanceInfo distanceInfo;

        @NotNull
        private final String duration;
        private final String freeCancellation;
        private final String primaryBadgeText;

        @NotNull
        private final String rating;

        @NotNull
        private final String ratingSuperlativeString;

        @NotNull
        private final String reviewInfoIconText;

        @NotNull
        private final String reviewsText;
        private final String secondaryBadgeText;

        @NotNull
        private final String strikeOutPrice;

        @NotNull
        private final List<String> ticketType;

        @NotNull
        private final String vbpLowestPrice;

        public ActivityInfoContentDesc(@NotNull String activityName, String str, @NotNull String duration, @NotNull String strikeOutPrice, @NotNull String activityPrice, @NotNull String rating, @NotNull String ratingSuperlativeString, @NotNull String reviewsText, @NotNull List<String> ticketType, LXDistanceInfo lXDistanceInfo, String str2, @NotNull String vbpLowestPrice, @NotNull String reviewInfoIconText, String str3) {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(strikeOutPrice, "strikeOutPrice");
            Intrinsics.checkNotNullParameter(activityPrice, "activityPrice");
            Intrinsics.checkNotNullParameter(rating, "rating");
            Intrinsics.checkNotNullParameter(ratingSuperlativeString, "ratingSuperlativeString");
            Intrinsics.checkNotNullParameter(reviewsText, "reviewsText");
            Intrinsics.checkNotNullParameter(ticketType, "ticketType");
            Intrinsics.checkNotNullParameter(vbpLowestPrice, "vbpLowestPrice");
            Intrinsics.checkNotNullParameter(reviewInfoIconText, "reviewInfoIconText");
            this.activityName = activityName;
            this.secondaryBadgeText = str;
            this.duration = duration;
            this.strikeOutPrice = strikeOutPrice;
            this.activityPrice = activityPrice;
            this.rating = rating;
            this.ratingSuperlativeString = ratingSuperlativeString;
            this.reviewsText = reviewsText;
            this.ticketType = ticketType;
            this.distanceInfo = lXDistanceInfo;
            this.primaryBadgeText = str2;
            this.vbpLowestPrice = vbpLowestPrice;
            this.reviewInfoIconText = reviewInfoIconText;
            this.freeCancellation = str3;
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getActivityName() {
            return this.activityName;
        }

        /* renamed from: component10, reason: from getter */
        public final LXDistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        /* renamed from: component11, reason: from getter */
        public final String getPrimaryBadgeText() {
            return this.primaryBadgeText;
        }

        @NotNull
        /* renamed from: component12, reason: from getter */
        public final String getVbpLowestPrice() {
            return this.vbpLowestPrice;
        }

        @NotNull
        /* renamed from: component13, reason: from getter */
        public final String getReviewInfoIconText() {
            return this.reviewInfoIconText;
        }

        /* renamed from: component14, reason: from getter */
        public final String getFreeCancellation() {
            return this.freeCancellation;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSecondaryBadgeText() {
            return this.secondaryBadgeText;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getStrikeOutPrice() {
            return this.strikeOutPrice;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getActivityPrice() {
            return this.activityPrice;
        }

        @NotNull
        /* renamed from: component6, reason: from getter */
        public final String getRating() {
            return this.rating;
        }

        @NotNull
        /* renamed from: component7, reason: from getter */
        public final String getRatingSuperlativeString() {
            return this.ratingSuperlativeString;
        }

        @NotNull
        /* renamed from: component8, reason: from getter */
        public final String getReviewsText() {
            return this.reviewsText;
        }

        @NotNull
        public final List<String> component9() {
            return this.ticketType;
        }

        @NotNull
        public final ActivityInfoContentDesc copy(@NotNull String activityName, String secondaryBadgeText, @NotNull String duration, @NotNull String strikeOutPrice, @NotNull String activityPrice, @NotNull String rating, @NotNull String ratingSuperlativeString, @NotNull String reviewsText, @NotNull List<String> ticketType, LXDistanceInfo distanceInfo, String primaryBadgeText, @NotNull String vbpLowestPrice, @NotNull String reviewInfoIconText, String freeCancellation) {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(strikeOutPrice, "strikeOutPrice");
            Intrinsics.checkNotNullParameter(activityPrice, "activityPrice");
            Intrinsics.checkNotNullParameter(rating, "rating");
            Intrinsics.checkNotNullParameter(ratingSuperlativeString, "ratingSuperlativeString");
            Intrinsics.checkNotNullParameter(reviewsText, "reviewsText");
            Intrinsics.checkNotNullParameter(ticketType, "ticketType");
            Intrinsics.checkNotNullParameter(vbpLowestPrice, "vbpLowestPrice");
            Intrinsics.checkNotNullParameter(reviewInfoIconText, "reviewInfoIconText");
            return new ActivityInfoContentDesc(activityName, secondaryBadgeText, duration, strikeOutPrice, activityPrice, rating, ratingSuperlativeString, reviewsText, ticketType, distanceInfo, primaryBadgeText, vbpLowestPrice, reviewInfoIconText, freeCancellation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityInfoContentDesc)) {
                return false;
            }
            ActivityInfoContentDesc activityInfoContentDesc = (ActivityInfoContentDesc) other;
            return Intrinsics.m123810e(this.activityName, activityInfoContentDesc.activityName) && Intrinsics.m123810e(this.secondaryBadgeText, activityInfoContentDesc.secondaryBadgeText) && Intrinsics.m123810e(this.duration, activityInfoContentDesc.duration) && Intrinsics.m123810e(this.strikeOutPrice, activityInfoContentDesc.strikeOutPrice) && Intrinsics.m123810e(this.activityPrice, activityInfoContentDesc.activityPrice) && Intrinsics.m123810e(this.rating, activityInfoContentDesc.rating) && Intrinsics.m123810e(this.ratingSuperlativeString, activityInfoContentDesc.ratingSuperlativeString) && Intrinsics.m123810e(this.reviewsText, activityInfoContentDesc.reviewsText) && Intrinsics.m123810e(this.ticketType, activityInfoContentDesc.ticketType) && Intrinsics.m123810e(this.distanceInfo, activityInfoContentDesc.distanceInfo) && Intrinsics.m123810e(this.primaryBadgeText, activityInfoContentDesc.primaryBadgeText) && Intrinsics.m123810e(this.vbpLowestPrice, activityInfoContentDesc.vbpLowestPrice) && Intrinsics.m123810e(this.reviewInfoIconText, activityInfoContentDesc.reviewInfoIconText) && Intrinsics.m123810e(this.freeCancellation, activityInfoContentDesc.freeCancellation);
        }

        @NotNull
        public final String getActivityName() {
            return this.activityName;
        }

        @NotNull
        public final String getActivityPrice() {
            return this.activityPrice;
        }

        public final LXDistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        @NotNull
        public final String getDuration() {
            return this.duration;
        }

        public final String getFreeCancellation() {
            return this.freeCancellation;
        }

        public final String getPrimaryBadgeText() {
            return this.primaryBadgeText;
        }

        @NotNull
        public final String getRating() {
            return this.rating;
        }

        @NotNull
        public final String getRatingSuperlativeString() {
            return this.ratingSuperlativeString;
        }

        @NotNull
        public final String getReviewInfoIconText() {
            return this.reviewInfoIconText;
        }

        @NotNull
        public final String getReviewsText() {
            return this.reviewsText;
        }

        public final String getSecondaryBadgeText() {
            return this.secondaryBadgeText;
        }

        @NotNull
        public final String getStrikeOutPrice() {
            return this.strikeOutPrice;
        }

        @NotNull
        public final List<String> getTicketType() {
            return this.ticketType;
        }

        @NotNull
        public final String getVbpLowestPrice() {
            return this.vbpLowestPrice;
        }

        public int hashCode() {
            int iHashCode = this.activityName.hashCode() * 31;
            String str = this.secondaryBadgeText;
            int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.duration.hashCode()) * 31) + this.strikeOutPrice.hashCode()) * 31) + this.activityPrice.hashCode()) * 31) + this.rating.hashCode()) * 31) + this.ratingSuperlativeString.hashCode()) * 31) + this.reviewsText.hashCode()) * 31) + this.ticketType.hashCode()) * 31;
            LXDistanceInfo lXDistanceInfo = this.distanceInfo;
            int iHashCode3 = (iHashCode2 + (lXDistanceInfo == null ? 0 : lXDistanceInfo.hashCode())) * 31;
            String str2 = this.primaryBadgeText;
            int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.vbpLowestPrice.hashCode()) * 31) + this.reviewInfoIconText.hashCode()) * 31;
            String str3 = this.freeCancellation;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityInfoContentDesc(activityName=" + this.activityName + ", secondaryBadgeText=" + this.secondaryBadgeText + ", duration=" + this.duration + ", strikeOutPrice=" + this.strikeOutPrice + ", activityPrice=" + this.activityPrice + ", rating=" + this.rating + ", ratingSuperlativeString=" + this.ratingSuperlativeString + ", reviewsText=" + this.reviewsText + ", ticketType=" + this.ticketType + ", distanceInfo=" + this.distanceInfo + ", primaryBadgeText=" + this.primaryBadgeText + ", vbpLowestPrice=" + this.vbpLowestPrice + ", reviewInfoIconText=" + this.reviewInfoIconText + ", freeCancellation=" + this.freeCancellation + ")";
        }
    }

    /* compiled from: ActivityViewHolderViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/ActivityViewHolderViewModel$ActivityPriceContentDesc;", "", "strikeOutPrice", "", "activityPrice", "ticketType", "", "vbpLowestPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getStrikeOutPrice", "()Ljava/lang/String;", "getActivityPrice", "getTicketType", "()Ljava/util/List;", "getVbpLowestPrice", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActivityPriceContentDesc {

        @NotNull
        private final String activityPrice;

        @NotNull
        private final String strikeOutPrice;

        @NotNull
        private final List<String> ticketType;

        @NotNull
        private final String vbpLowestPrice;

        public ActivityPriceContentDesc(@NotNull String strikeOutPrice, @NotNull String activityPrice, @NotNull List<String> ticketType, @NotNull String vbpLowestPrice) {
            Intrinsics.checkNotNullParameter(strikeOutPrice, "strikeOutPrice");
            Intrinsics.checkNotNullParameter(activityPrice, "activityPrice");
            Intrinsics.checkNotNullParameter(ticketType, "ticketType");
            Intrinsics.checkNotNullParameter(vbpLowestPrice, "vbpLowestPrice");
            this.strikeOutPrice = strikeOutPrice;
            this.activityPrice = activityPrice;
            this.ticketType = ticketType;
            this.vbpLowestPrice = vbpLowestPrice;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ActivityPriceContentDesc copy$default(ActivityPriceContentDesc activityPriceContentDesc, String str, String str2, List list, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = activityPriceContentDesc.strikeOutPrice;
            }
            if ((i14 & 2) != 0) {
                str2 = activityPriceContentDesc.activityPrice;
            }
            if ((i14 & 4) != 0) {
                list = activityPriceContentDesc.ticketType;
            }
            if ((i14 & 8) != 0) {
                str3 = activityPriceContentDesc.vbpLowestPrice;
            }
            return activityPriceContentDesc.copy(str, str2, list, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getStrikeOutPrice() {
            return this.strikeOutPrice;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getActivityPrice() {
            return this.activityPrice;
        }

        @NotNull
        public final List<String> component3() {
            return this.ticketType;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getVbpLowestPrice() {
            return this.vbpLowestPrice;
        }

        @NotNull
        public final ActivityPriceContentDesc copy(@NotNull String strikeOutPrice, @NotNull String activityPrice, @NotNull List<String> ticketType, @NotNull String vbpLowestPrice) {
            Intrinsics.checkNotNullParameter(strikeOutPrice, "strikeOutPrice");
            Intrinsics.checkNotNullParameter(activityPrice, "activityPrice");
            Intrinsics.checkNotNullParameter(ticketType, "ticketType");
            Intrinsics.checkNotNullParameter(vbpLowestPrice, "vbpLowestPrice");
            return new ActivityPriceContentDesc(strikeOutPrice, activityPrice, ticketType, vbpLowestPrice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityPriceContentDesc)) {
                return false;
            }
            ActivityPriceContentDesc activityPriceContentDesc = (ActivityPriceContentDesc) other;
            return Intrinsics.m123810e(this.strikeOutPrice, activityPriceContentDesc.strikeOutPrice) && Intrinsics.m123810e(this.activityPrice, activityPriceContentDesc.activityPrice) && Intrinsics.m123810e(this.ticketType, activityPriceContentDesc.ticketType) && Intrinsics.m123810e(this.vbpLowestPrice, activityPriceContentDesc.vbpLowestPrice);
        }

        @NotNull
        public final String getActivityPrice() {
            return this.activityPrice;
        }

        @NotNull
        public final String getStrikeOutPrice() {
            return this.strikeOutPrice;
        }

        @NotNull
        public final List<String> getTicketType() {
            return this.ticketType;
        }

        @NotNull
        public final String getVbpLowestPrice() {
            return this.vbpLowestPrice;
        }

        public int hashCode() {
            return (((((this.strikeOutPrice.hashCode() * 31) + this.activityPrice.hashCode()) * 31) + this.ticketType.hashCode()) * 31) + this.vbpLowestPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityPriceContentDesc(strikeOutPrice=" + this.strikeOutPrice + ", activityPrice=" + this.activityPrice + ", ticketType=" + this.ticketType + ", vbpLowestPrice=" + this.vbpLowestPrice + ")";
        }
    }

    /* compiled from: ActivityViewHolderViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LocationType.values().length];
            try {
                iArr[LocationType.ITIN_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationType.USER_LOCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DistanceUnit.values().length];
            try {
                iArr2[DistanceUnit.KILOMETERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DistanceUnit.MILES.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ActivityViewHolderViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull LXHelperSource lxHelper, @NotNull C78332b<String> selectedActivityStream, @NotNull C78332b<TripsViewData> showSnackbarSubject, @NotNull C78332b<Boolean> showLoaderSubject, @NotNull LXBadgeViewModel primaryBadgeViewModel, @NotNull LXBadgeViewModel secondaryBadgeViewModel) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(lxHelper, "lxHelper");
        Intrinsics.checkNotNullParameter(selectedActivityStream, "selectedActivityStream");
        Intrinsics.checkNotNullParameter(showSnackbarSubject, "showSnackbarSubject");
        Intrinsics.checkNotNullParameter(showLoaderSubject, "showLoaderSubject");
        Intrinsics.checkNotNullParameter(primaryBadgeViewModel, "primaryBadgeViewModel");
        Intrinsics.checkNotNullParameter(secondaryBadgeViewModel, "secondaryBadgeViewModel");
        this.lxDependencySource = lxDependencySource;
        this.lxHelper = lxHelper;
        this.selectedActivityStream = selectedActivityStream;
        this.showSnackbarSubject = showSnackbarSubject;
        this.showLoaderSubject = showLoaderSubject;
        this.primaryBadgeViewModel = primaryBadgeViewModel;
        this.secondaryBadgeViewModel = secondaryBadgeViewModel;
        C78332b<LXAdapterItem.ActivityItemBEX> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.activityInfoStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.activityTitleStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.activityImageStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.durationStream = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.durationSectionVisibilityStream = c78332bM246056c5;
        C78332b<List<Activity.AverageScorePhrasePart>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.ratingStream = c78332bM246056c6;
        C78332b<LXBadgeRating> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.highLightedReviewStream = c78332bM246056c7;
        C78332b<String> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.vbpLowestPriceStream = c78332bM246056c8;
        C78332b<String> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.strikeOutPriceStream = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.activityPriceStream = c78332bM246056c10;
        C78332b<List<String>> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.ticketTypeStream = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.itemViewClickStream = c78332bM246056c12;
        C78332b<Integer> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.distanceIconStream = c78332bM246056c13;
        C78332b<String> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.distanceTextStream = c78332bM246056c14;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.textPriceSubject = c78332bM246056c15;
        C78332b<String> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.activityItemContentDesc = c78332bM246056c16;
        C78332b<String> c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.activityPriceContentDesc = c78332bM246056c17;
        C78332b<String> c78332bM246056c18 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c18, "create(...)");
        this.activityRatingContentDesc = c78332bM246056c18;
        C78332b<TripsSaveItemVM> c78332bM246056c19 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c19, "create(...)");
        this.activitySaveItemStream = c78332bM246056c19;
        C78332b<String> c78332bM246056c20 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c20, "create(...)");
        this.reviewInfoIconText = c78332bM246056c20;
        C78332b<List<DialogButton>> c78332bM246056c21 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c21, "create(...)");
        this.reviewActionDialogButtonsStream = c78332bM246056c21;
        C78332b<Boolean> c78332bM246056c22 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c22, "create(...)");
        this.showBottomReviewContainerWithDisclaimer = c78332bM246056c22;
        C78332b<Boolean> c78332bM246056c23 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c23, "create(...)");
        this.showBottomReviewContainerWithoutDisclaimer = c78332bM246056c23;
        C78332b<String> c78332bM246056c24 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c24, "create(...)");
        this.bottomContainerRatingStream = c78332bM246056c24;
        this.stringSource = lxDependencySource.getStringSource();
        C78332b<Optional<String>> c78332bM246056c25 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c25, "create(...)");
        this.showStrikeThroughPriceInfoTrigger = c78332bM246056c25;
        this.reviewInfoIconContDesc = "";
        this.priceDisclaimerIconContDesc = "";
        this.stpTextSize = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ActivityViewHolderViewModel.stpTextSize_delegate$lambda$0(this.f53366d));
            }
        });
        this.reviewDisclaimerPopUpViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityViewHolderViewModel.reviewDisclaimerPopUpViewModel_delegate$lambda$1();
            }
        });
        this.typeFaceByStyle = 1;
        C78332b<String> c78332bM246056c26 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c26, "create(...)");
        this.freeCancellationStream = c78332bM246056c26;
        C78332b<Pair<Integer, Integer>> c78332bM246056c27 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c27, "create(...)");
        this.freeCancellationStyle = c78332bM246056c27;
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.ActivityViewHolderViewModel.1
            /* JADX WARN: Removed duplicated region for block: B:134:0x026c  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x029d  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x02ae  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x02ba  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x02de  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x02e5  */
            /* JADX WARN: Removed duplicated region for block: B:156:0x0301  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x0308  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0357  */
            /* JADX WARN: Removed duplicated region for block: B:166:0x0368  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x0379  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x03b1  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x03b6  */
            /* JADX WARN: Removed duplicated region for block: B:175:0x03b9  */
            /* JADX WARN: Removed duplicated region for block: B:176:0x03c2  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x03f5  */
            /* JADX WARN: Removed duplicated region for block: B:186:0x0421  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0426  */
            @Override // zs3.InterfaceC88517g
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(com.expedia.p125lx.searchresults.LXAdapterItem.ActivityItemBEX r32) {
                /*
                    Method dump skipped, instructions count: 1219
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.p125lx.searchresults.viewmodel.ActivityViewHolderViewModel.C163011.accept(com.expedia.lx.searchresults.LXAdapterItem$ActivityItemBEX):void");
            }
        }, new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.ActivityViewHolderViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        c78332bM246056c12.withLatestFrom(c78332bM246056c, (InterfaceC88513c<? super Unit, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.ActivityViewHolderViewModel.3
            @Override // zs3.InterfaceC88513c
            public final Activity apply(Unit unit, LXAdapterItem.ActivityItemBEX activityItemBEX) {
                return activityItemBEX.getActivityInfo();
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.ActivityViewHolderViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Activity it) {
                Activity.ClickAnalytics clickAnalytics;
                Intrinsics.checkNotNullParameter(it, "it");
                ActivityViewHolderViewModel.this.getSelectedActivityStream().onNext(it.getId());
                Activity.ClickAction clickAction = it.getClickAction();
                ActivityViewHolderViewModel.this.lxDependencySource.getLxResultsTracking().trackLXClick((clickAction == null || (clickAnalytics = clickAction.getClickAnalytics()) == null) ? null : clickAnalytics.getClientSideAnalytics());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getActivityPriceDesc(ActivityPriceContentDesc activityPriceContentDesc) {
        StringBuilder sb4 = new StringBuilder();
        boolean zN0 = StringsKt.m130339n0(activityPriceContentDesc.getVbpLowestPrice());
        boolean z14 = !zN0;
        LXUtils lXUtils = LXUtils.INSTANCE;
        StringSource stringSource = this.stringSource;
        String strikeOutPrice = activityPriceContentDesc.getStrikeOutPrice();
        String activityPrice = activityPriceContentDesc.getActivityPrice();
        String str = (String) CollectionsKt.m123365x0(activityPriceContentDesc.getTicketType(), 1);
        if (str == null) {
            str = "";
        }
        sb4.append(lXUtils.getPriceContDesc(stringSource, activityPrice, strikeOutPrice, str, z14) + ", ");
        if (!zN0) {
            sb4.append(String.valueOf(activityPriceContentDesc.getVbpLowestPrice()));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReviewDisclaimerPopUpViewModel reviewDisclaimerPopUpViewModel_delegate$lambda$1() {
        return new ReviewDisclaimerPopUpViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDistanceIcon(LocationType locationType) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[locationType.ordinal()];
        if (i14 == 1) {
            this.distanceIconStream.onNext(Integer.valueOf(C18515R.drawable.icon__lob_hotels));
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.distanceIconStream.onNext(Integer.valueOf(C16007R.drawable.map_marker_gray));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDistanceText(LXDistanceInfo distanceInfo) {
        int i14;
        int i15 = WhenMappings.$EnumSwitchMapping$1[distanceInfo.getDistanceUnit().ordinal()];
        if (i15 == 1) {
            i14 = C16007R.string.distance_km_TEMPLATE;
        } else {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i14 = C16007R.string.distance_mi_TEMPLATE;
        }
        this.distanceTextStream.onNext(this.stringSource.template(i14).put("distance", String.valueOf(distanceInfo.getDistance())).format().toString());
    }

    private final String setDistanceTextContDesc(LXDistanceInfo distanceInfo) {
        int i14;
        int i15;
        int i16 = WhenMappings.$EnumSwitchMapping$1[distanceInfo.getDistanceUnit().ordinal()];
        if (i16 == 1) {
            i14 = C16007R.plurals.distance_kilometers_TEMPLATE;
        } else {
            if (i16 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i14 = C16007R.plurals.distance_miles_TEMPLATE;
        }
        int i17 = WhenMappings.$EnumSwitchMapping$0[distanceInfo.getSource().ordinal()];
        if (i17 == 1) {
            i15 = C16007R.string.distance_from_hotel_TEMPLATE;
        } else {
            if (i17 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i15 = C16007R.string.distance_from_your_location_TEMPLATE;
        }
        return this.stringSource.template(i15).put("distance", this.stringSource.template(i14, LXUtils.INSTANCE.getDistanceQuantity(distanceInfo.getDistance())).put("distance", String.valueOf(distanceInfo.getDistance())).format().toString()).format().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int stpTextSize_delegate$lambda$0(ActivityViewHolderViewModel activityViewHolderViewModel) {
        return activityViewHolderViewModel.lxDependencySource.getFetchResources().dimenPixelSize(C18515R.dimen.font__size__300);
    }

    @NotNull
    public final C78332b<String> getActivityImageStream() {
        return this.activityImageStream;
    }

    @NotNull
    public final C78332b<LXAdapterItem.ActivityItemBEX> getActivityInfoStream() {
        return this.activityInfoStream;
    }

    @NotNull
    public final C78332b<String> getActivityItemContentDesc() {
        return this.activityItemContentDesc;
    }

    @NotNull
    public final C78332b<String> getActivityPriceContentDesc() {
        return this.activityPriceContentDesc;
    }

    @NotNull
    public final C78332b<String> getActivityPriceStream() {
        return this.activityPriceStream;
    }

    @NotNull
    public final C78332b<String> getActivityRatingContentDesc() {
        return this.activityRatingContentDesc;
    }

    @NotNull
    public final C78332b<TripsSaveItemVM> getActivitySaveItemStream() {
        return this.activitySaveItemStream;
    }

    @NotNull
    public final C78332b<String> getActivityTitleStream() {
        return this.activityTitleStream;
    }

    @NotNull
    public final C78332b<String> getBottomContainerRatingStream() {
        return this.bottomContainerRatingStream;
    }

    @NotNull
    public final C78332b<Integer> getDistanceIconStream() {
        return this.distanceIconStream;
    }

    @NotNull
    public final C78332b<String> getDistanceTextStream() {
        return this.distanceTextStream;
    }

    @NotNull
    public final C78332b<Boolean> getDurationSectionVisibilityStream() {
        return this.durationSectionVisibilityStream;
    }

    @NotNull
    public final C78332b<String> getDurationStream() {
        return this.durationStream;
    }

    @NotNull
    public final C78332b<String> getFreeCancellationStream() {
        return this.freeCancellationStream;
    }

    @NotNull
    public final C78332b<Pair<Integer, Integer>> getFreeCancellationStyle() {
        return this.freeCancellationStyle;
    }

    @NotNull
    public final C78332b<LXBadgeRating> getHighLightedReviewStream() {
        return this.highLightedReviewStream;
    }

    public final ClientSideAnalytics getInfoIconCloseDialogAnalytics() {
        return this.infoIconCloseDialogAnalytics;
    }

    public final ClientSideAnalytics getInfoIconDialogOpenAnalytics() {
        return this.infoIconDialogOpenAnalytics;
    }

    @NotNull
    public final C78332b<Unit> getItemViewClickStream() {
        return this.itemViewClickStream;
    }

    @NotNull
    public final String getPriceDisclaimerIconContDesc() {
        return this.priceDisclaimerIconContDesc;
    }

    public final ClientSideAnalytics getPriceInfoIconCloseDialogAnalytics() {
        return this.priceInfoIconCloseDialogAnalytics;
    }

    public final ClientSideAnalytics getPriceInfoIconDialogOpenAnalytics() {
        return this.priceInfoIconDialogOpenAnalytics;
    }

    @NotNull
    public final LXBadgeViewModel getPrimaryBadgeViewModel() {
        return this.primaryBadgeViewModel;
    }

    @NotNull
    public final C78332b<List<Activity.AverageScorePhrasePart>> getRatingStream() {
        return this.ratingStream;
    }

    @NotNull
    public final C78332b<List<DialogButton>> getReviewActionDialogButtonsStream() {
        return this.reviewActionDialogButtonsStream;
    }

    @NotNull
    public final ReviewDisclaimerPopUpViewModel getReviewDisclaimerPopUpViewModel() {
        return (ReviewDisclaimerPopUpViewModel) this.reviewDisclaimerPopUpViewModel.getValue();
    }

    @NotNull
    public final String getReviewInfoIconContDesc() {
        return this.reviewInfoIconContDesc;
    }

    @NotNull
    public final C78332b<String> getReviewInfoIconText() {
        return this.reviewInfoIconText;
    }

    @NotNull
    public final LXBadgeViewModel getSecondaryBadgeViewModel() {
        return this.secondaryBadgeViewModel;
    }

    @NotNull
    public final C78332b<String> getSelectedActivityStream() {
        return this.selectedActivityStream;
    }

    @NotNull
    public final C78332b<Boolean> getShowBottomReviewContainerWithDisclaimer() {
        return this.showBottomReviewContainerWithDisclaimer;
    }

    @NotNull
    public final C78332b<Boolean> getShowBottomReviewContainerWithoutDisclaimer() {
        return this.showBottomReviewContainerWithoutDisclaimer;
    }

    @NotNull
    public final C78332b<Boolean> getShowLoaderSubject() {
        return this.showLoaderSubject;
    }

    @NotNull
    public final C78332b<TripsViewData> getShowSnackbarSubject() {
        return this.showSnackbarSubject;
    }

    @NotNull
    public final C78332b<Optional<String>> getShowStrikeThroughPriceInfoTrigger() {
        return this.showStrikeThroughPriceInfoTrigger;
    }

    public final int getStpTextSize() {
        return ((Number) this.stpTextSize.getValue()).intValue();
    }

    @NotNull
    public final C78332b<String> getStrikeOutPriceStream() {
        return this.strikeOutPriceStream;
    }

    @NotNull
    public final C78332b<Unit> getTextPriceSubject() {
        return this.textPriceSubject;
    }

    @NotNull
    public final C78332b<List<String>> getTicketTypeStream() {
        return this.ticketTypeStream;
    }

    public final int getTypeFaceByStyle() {
        return this.typeFaceByStyle;
    }

    @NotNull
    public final C78332b<String> getVbpLowestPriceStream() {
        return this.vbpLowestPriceStream;
    }

    public final boolean isHighlightedReviewsEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.lxDependencySource.getTnLEvaluator(), TnLMVTValue.LX_HIGHLIGHTED_REVIEWS, false, 2, null);
    }

    public final void lxPriceInfoIconClickedOpen() {
        ClientSideAnalytics clientSideAnalytics = this.priceInfoIconDialogOpenAnalytics;
        if (clientSideAnalytics != null) {
            this.lxDependencySource.getLxResultsTracking().trackLXClick(clientSideAnalytics);
        }
    }

    public final void lxPriceInfoIconDialogClosed() {
        ClientSideAnalytics clientSideAnalytics = this.priceInfoIconCloseDialogAnalytics;
        if (clientSideAnalytics != null) {
            this.lxDependencySource.getLxResultsTracking().trackLXClick(clientSideAnalytics);
        }
    }

    public final void lxReviewInfoIconClicked() {
        ClientSideAnalytics clientSideAnalytics = this.infoIconDialogOpenAnalytics;
        if (clientSideAnalytics != null) {
            this.lxDependencySource.getLxResultsTracking().trackLXReviewInfoIconClickedOpen(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
        }
    }

    public final void lxReviewInfoIconDialogClosed() {
        ClientSideAnalytics clientSideAnalytics = this.infoIconCloseDialogAnalytics;
        if (clientSideAnalytics != null) {
            this.lxDependencySource.getLxResultsTracking().trackLXReviewInfoIconDialogClosed(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
        }
    }

    public final void setInfoIconCloseDialogAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.infoIconCloseDialogAnalytics = clientSideAnalytics;
    }

    public final void setInfoIconDialogOpenAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.infoIconDialogOpenAnalytics = clientSideAnalytics;
    }

    public final void setPriceDisclaimerIconContDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.priceDisclaimerIconContDesc = str;
    }

    public final void setPriceInfoIconCloseDialogAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.priceInfoIconCloseDialogAnalytics = clientSideAnalytics;
    }

    @NotNull
    public final String setPriceInfoIconContDesc() {
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", this.priceDisclaimerIconContDesc).format().toString();
    }

    public final void setPriceInfoIconDialogOpenAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.priceInfoIconDialogOpenAnalytics = clientSideAnalytics;
    }

    public final void setReviewInfoIconContDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reviewInfoIconContDesc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getActivityItemContentDesc(ActivityInfoContentDesc activityInfoContentDesc) {
        StringBuilder sb4 = new StringBuilder();
        String primaryBadgeText = activityInfoContentDesc.getPrimaryBadgeText();
        if (primaryBadgeText != null) {
            sb4.append(primaryBadgeText + ", ");
        }
        sb4.append(activityInfoContentDesc.getActivityName() + ", ");
        String secondaryBadgeText = activityInfoContentDesc.getSecondaryBadgeText();
        if (secondaryBadgeText != null) {
            sb4.append(secondaryBadgeText + ", ");
        }
        if (!StringsKt.m130339n0(activityInfoContentDesc.getDuration())) {
            sb4.append(activityInfoContentDesc.getDuration() + ", ");
        }
        if (activityInfoContentDesc.getDistanceInfo() != null) {
            sb4.append(setDistanceTextContDesc(activityInfoContentDesc.getDistanceInfo()) + ", ");
        }
        boolean zN0 = StringsKt.m130339n0(activityInfoContentDesc.getVbpLowestPrice());
        boolean z14 = !zN0;
        LXUtils lXUtils = LXUtils.INSTANCE;
        StringSource stringSource = this.stringSource;
        String strikeOutPrice = activityInfoContentDesc.getStrikeOutPrice();
        String activityPrice = activityInfoContentDesc.getActivityPrice();
        String str = (String) CollectionsKt.m123365x0(activityInfoContentDesc.getTicketType(), 1);
        if (str == null) {
            str = "";
        }
        sb4.append(lXUtils.getPriceContDesc(stringSource, activityPrice, strikeOutPrice, str, z14) + ", ");
        if (!zN0) {
            sb4.append(activityInfoContentDesc.getVbpLowestPrice() + ", ");
        }
        if (!StringsKt.m130339n0(activityInfoContentDesc.getRating())) {
            sb4.append(activityInfoContentDesc.getRating() + activityInfoContentDesc.getRatingSuperlativeString() + ", ");
        }
        if (!StringsKt.m130339n0(activityInfoContentDesc.getReviewsText())) {
            sb4.append(activityInfoContentDesc.getReviewsText() + ". ");
        }
        if (!StringsKt.m130339n0(activityInfoContentDesc.getReviewInfoIconText())) {
            sb4.append(activityInfoContentDesc.getReviewInfoIconText() + " ");
        }
        sb4.append(this.stringSource.fetch(C10001R.string.accessibility_cont_desc_role_button));
        String freeCancellation = activityInfoContentDesc.getFreeCancellation();
        if (freeCancellation != null && freeCancellation.length() != 0) {
            sb4.append(". " + activityInfoContentDesc.getFreeCancellation());
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String setReviewInfoIconContDesc() {
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", this.reviewInfoIconContDesc).format().toString();
    }

    public /* synthetic */ ActivityViewHolderViewModel(LXDependencySource lXDependencySource, LXHelperSource lXHelperSource, C78332b c78332b, C78332b c78332b2, C78332b c78332b3, LXBadgeViewModel lXBadgeViewModel, LXBadgeViewModel lXBadgeViewModel2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lXDependencySource, lXHelperSource, c78332b, c78332b2, c78332b3, (i14 & 32) != 0 ? new LXBadgeViewModel(lXDependencySource.getNamedDrawableFinder()) : lXBadgeViewModel, (i14 & 64) != 0 ? new LXBadgeViewModel(lXDependencySource.getNamedDrawableFinder()) : lXBadgeViewModel2);
    }
}
