package com.expedia.p125lx.infosite.viewmodel;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import bg.InlineNotification;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupportViewModel;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.bitmaps.VideoGalleryMedia;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.hotels.CleanlinessAndSafetyPractices;
import com.expedia.bookings.data.hotels.CleanlinessSection;
import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.data.hotels.Header;
import com.expedia.bookings.data.hotels.HeaderIcon;
import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.data.p075lx.LazyOffersState;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.services.IGraphQLLXServices;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource;
import com.expedia.p125lx.common.LXState;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.PageUsableDataConstants;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.LXDetailManager;
import com.expedia.p125lx.infosite.activityinfo.ActivityContent;
import com.expedia.p125lx.infosite.activityinfo.ActivityInfoWidgetType;
import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expedia.p125lx.infosite.activityinfo.viewmodel.LXActivityInfoWidgetViewModel;
import com.expedia.p125lx.infosite.amenity.viewmodel.LXAmenityWidgetViewModelImpl;
import com.expedia.p125lx.infosite.cleanliness.LXCleanlinessSummaryContent;
import com.expedia.p125lx.infosite.cleanliness.LXCleanlinessSummaryItemContent;
import com.expedia.p125lx.infosite.cleanliness.LXCleanlinessSummaryVM;
import com.expedia.p125lx.infosite.data.ActivityDistanceObjects;
import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModelImpl;
import com.expedia.p125lx.infosite.discount.LXDiscountWidgetViewModel;
import com.expedia.p125lx.infosite.expandableinfo.ExpandableInfo;
import com.expedia.p125lx.infosite.expandableinfo.ExpandableInfoWidgetType;
import com.expedia.p125lx.infosite.expandableinfo.IconWithDescription;
import com.expedia.p125lx.infosite.expandableinfo.LXExpandableInfoWidgetViewModel;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModelImpl;
import com.expedia.p125lx.infosite.offer.viewmodel.LXOfferWidgetViewModelImpl;
import com.expedia.p125lx.infosite.offer.viewmodel.OffersComponentRecyclerViewAdapterViewModel;
import com.expedia.p125lx.infosite.performance.LXInfositeKeyComponentsKt;
import com.expedia.p125lx.infosite.price.PriceDisplayInfo;
import com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModel;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import com.expedia.p125lx.infosite.reviews.widget.LXNewReviewWidgetViewModel;
import com.expedia.p125lx.infosite.reviews.widget.data.ActivityNewReviewRatingInfo;
import com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel;
import com.expedia.p125lx.searchresults.onekey.OneKeyBannerInteraction;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.tokens.C18515R;
import du3.C23268a;
import ge.EgdsActionDialog;
import ge.EgdsStylizedText;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh1.DetailLinkData;
import jh1.LXBadgeRating;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.Mark;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import li1.ReviewComments;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ActivityDateRangeInput;
import md0.ActivityOfferFilterInput;
import md0.EnumC47699f1;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.json.JSONException;
import org.json.JSONObject;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p604sw.AndroidOneKeyLoyaltyMessagingCardQuery;
import p707wk.ActivityLinkDialogTrigger;
import p707wk.ActivityPrice;
import p707wk.ActivitySectionGroup;
import p707wk.OffersListComponent;
import s72.UISPrimePageIdentity;
import sk.AndroidActivityDetailsActivityInfoQuery;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84082j;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: LXInfositeContentWidgetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Õ\u00022\u00020\u0001:\u0002Õ\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u001eJ'\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J5\u0010,\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\"2\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u0012012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b,\u00105JC\u0010;\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\"2\u0006\u00107\u001a\u0002062\f\u00109\u001a\b\u0012\u0004\u0012\u00020\"082\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u0012012\u0006\u00104\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020?2\u0006\u0010#\u001a\u00020\"2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ)\u0010F\u001a\u00020\u00122\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u0001082\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ%\u0010O\u001a\u00020\u00122\u0006\u0010L\u001a\u00020K2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M08H\u0002¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\u00020\u00122\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q08H\u0002¢\u0006\u0004\bS\u0010TJ\u001b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010U\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bW\u0010XJ#\u0010\\\u001a\b\u0012\u0004\u0012\u00020[082\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y08H\u0002¢\u0006\u0004\b\\\u0010]J\u001d\u0010`\u001a\u00020\u00122\f\u0010_\u001a\b\u0012\u0004\u0012\u00020^08H\u0002¢\u0006\u0004\b`\u0010TJ\u0017\u0010c\u001a\u00020\u00122\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0015\u0010g\u001a\u00020\u00122\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\u0015\u0010k\u001a\u00020\u00122\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJ5\u0010u\u001a\u00020t2\u0006\u0010m\u001a\u00020\"2\u0006\u0010o\u001a\u00020n2\u0006\u0010p\u001a\u00020'2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020r0qH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020\u00122\u0006\u0010p\u001a\u00020'H\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020\u0012H\u0000¢\u0006\u0004\by\u0010\u001eJ(\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010|\u001a\u0004\u0018\u00010{2\b\u0010~\u001a\u0004\u0018\u00010}H\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0003\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0089\u0001R\u001d\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0007\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001d\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\t\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001d\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u000b\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R-\u0010\u0095\u0001\u001a\u0013\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010\u0093\u00010\u0093\u0001018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R+\u0010\u0099\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010H0H018\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u0096\u0001\u001a\u0006\b\u009a\u0001\u0010\u0098\u0001R-\u0010\u009c\u0001\u001a\u0013\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010\u009b\u00010\u009b\u0001018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0096\u0001\u001a\u0006\b\u009d\u0001\u0010\u0098\u0001R0\u0010\u009f\u0001\u001a\u0013\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010\u009e\u00010\u009e\u0001018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0096\u0001\u001a\u0006\b \u0001\u0010\u0098\u0001R0\u0010¢\u0001\u001a\u0013\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010¡\u00010¡\u0001018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u0096\u0001\u001a\u0006\b£\u0001\u0010\u0098\u0001R:\u0010¤\u0001\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020[ \u0094\u0001*\n\u0012\u0004\u0012\u00020[\u0018\u00010808018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0096\u0001\u001a\u0006\b¥\u0001\u0010\u0098\u0001R1\u0010¨\u0001\u001a\u0014\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010§\u00010§\u00010¦\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R.\u0010¬\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010e0e018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u0096\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0098\u0001R.\u0010®\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b®\u0001\u0010\u0096\u0001\u001a\u0006\b¯\u0001\u0010\u0098\u0001R8\u0010°\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010\u0096\u0001\u001a\u0006\b±\u0001\u0010\u0098\u0001\"\u0006\b²\u0001\u0010³\u0001R.\u0010´\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b´\u0001\u0010\u0096\u0001\u001a\u0006\bµ\u0001\u0010\u0098\u0001R.\u0010¶\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010\u0096\u0001\u001a\u0006\b·\u0001\u0010\u0098\u0001R.\u0010¸\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010\u0096\u0001\u001a\u0006\b¹\u0001\u0010\u0098\u0001R.\u0010º\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bº\u0001\u0010\u0096\u0001\u001a\u0006\b»\u0001\u0010\u0098\u0001R.\u0010¼\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010\u0096\u0001\u001a\u0006\b½\u0001\u0010\u0098\u0001R.\u0010¾\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¾\u0001\u0010\u0096\u0001\u001a\u0006\b¿\u0001\u0010\u0098\u0001R.\u0010À\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÀ\u0001\u0010\u0096\u0001\u001a\u0006\bÁ\u0001\u0010\u0098\u0001R.\u0010Â\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÂ\u0001\u0010\u0096\u0001\u001a\u0006\bÃ\u0001\u0010\u0098\u0001R.\u0010Ä\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÄ\u0001\u0010\u0096\u0001\u001a\u0006\bÅ\u0001\u0010\u0098\u0001R.\u0010Æ\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010$0$018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÆ\u0001\u0010\u0096\u0001\u001a\u0006\bÇ\u0001\u0010\u0098\u0001R.\u0010È\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00040\u0004018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÈ\u0001\u0010\u0096\u0001\u001a\u0006\bÉ\u0001\u0010\u0098\u0001R.\u0010Ê\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÊ\u0001\u0010\u0096\u0001\u001a\u0006\bË\u0001\u0010\u0098\u0001R.\u0010Ì\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\u00120\u0012018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÌ\u0001\u0010\u0096\u0001\u001a\u0006\bÍ\u0001\u0010\u0098\u0001R.\u0010Î\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010\"0\"018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÎ\u0001\u0010\u0096\u0001\u001a\u0006\bÏ\u0001\u0010\u0098\u0001R.\u0010Ð\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010'0'018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÐ\u0001\u0010\u0096\u0001\u001a\u0006\bÑ\u0001\u0010\u0098\u0001R.\u0010Ò\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010e0e018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÒ\u0001\u0010\u0096\u0001\u001a\u0006\bÓ\u0001\u0010\u0098\u0001R0\u0010Õ\u0001\u001a\u0013\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010Ô\u00010Ô\u0001018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÕ\u0001\u0010\u0096\u0001\u001a\u0006\bÖ\u0001\u0010\u0098\u0001R.\u0010×\u0001\u001a\u0011\u0012\r\u0012\u000b \u0094\u0001*\u0004\u0018\u00010'0'018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b×\u0001\u0010\u0096\u0001\u001a\u0006\bØ\u0001\u0010\u0098\u0001R \u0010Ú\u0001\u001a\u00030Ù\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R!\u0010ã\u0001\u001a\u00030Þ\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R!\u0010è\u0001\u001a\u00030ä\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bå\u0001\u0010à\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R!\u0010í\u0001\u001a\u00030é\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010à\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R!\u0010ò\u0001\u001a\u00030î\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bï\u0001\u0010à\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R \u0010ö\u0001\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bó\u0001\u0010à\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R0\u0010ø\u0001\u001a\u0013\u0012\u000f\u0012\r \u0094\u0001*\u0005\u0018\u00010÷\u00010÷\u0001018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bø\u0001\u0010\u0096\u0001\u001a\u0006\bù\u0001\u0010\u0098\u0001R \u0010ü\u0001\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bú\u0001\u0010à\u0001\u001a\u0006\bû\u0001\u0010õ\u0001R \u0010\u0080\u0002\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bý\u0001\u0010à\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R \u0010\u0083\u0002\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010à\u0001\u001a\u0006\b\u0082\u0002\u0010ÿ\u0001R \u0010\u0086\u0002\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010à\u0001\u001a\u0006\b\u0085\u0002\u0010ÿ\u0001R!\u0010\u008b\u0002\u001a\u00030\u0087\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0002\u0010à\u0001\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R!\u0010\u0090\u0002\u001a\u00030\u008c\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0002\u0010à\u0001\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002R!\u0010\u0095\u0002\u001a\u00030\u0091\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010à\u0001\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002R!\u0010\u009a\u0002\u001a\u00030\u0096\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0002\u0010à\u0001\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002R \u0010\u009c\u0002\u001a\u00030\u009b\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009c\u0002\u0010\u009d\u0002\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002R \u0010¡\u0002\u001a\u00030 \u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002R \u0010¦\u0002\u001a\u00030¥\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¦\u0002\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002R \u0010«\u0002\u001a\u00030ª\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b«\u0002\u0010¬\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002R&\u0010¯\u0002\u001a\t\u0012\u0004\u0012\u00020\u00040¦\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¯\u0002\u0010©\u0001\u001a\u0006\b¯\u0002\u0010«\u0001R%\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020\u0004018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b°\u0002\u0010\u0096\u0001\u001a\u0006\b±\u0002\u0010\u0098\u0001R.\u0010µ\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030´\u00020³\u00020²\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bµ\u0002\u0010¶\u0002\u001a\u0006\b·\u0002\u0010¸\u0002R.\u0010º\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¹\u00020³\u00020²\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bº\u0002\u0010¶\u0002\u001a\u0006\b»\u0002\u0010¸\u0002R%\u0010¼\u0002\u001a\b\u0012\u0004\u0012\u00020\u0004018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¼\u0002\u0010\u0096\u0001\u001a\u0006\b½\u0002\u0010\u0098\u0001R\u0017\u0010¾\u0002\u001a\u00020\"8\u0002X\u0082D¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u0017\u0010À\u0002\u001a\u00020\"8\u0002X\u0082D¢\u0006\b\n\u0006\bÀ\u0002\u0010¿\u0002R\u0017\u0010Á\u0002\u001a\u00020\"8\u0002X\u0082D¢\u0006\b\n\u0006\bÁ\u0002\u0010¿\u0002R\u0017\u0010Â\u0002\u001a\u00020\"8\u0002X\u0082D¢\u0006\b\n\u0006\bÂ\u0002\u0010¿\u0002R\u001a\u0010Ã\u0002\u001a\u00030¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R*\u0010Ç\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Æ\u00020\u000e0Å\u00028\u0006¢\u0006\u0010\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002R\u0017\u0010p\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bp\u0010Ë\u0002R)\u0010Ì\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0Å\u00028\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010È\u0002\u001a\u0006\bÍ\u0002\u0010Ê\u0002R)\u0010Î\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0Å\u00028\u0006¢\u0006\u0010\n\u0006\bÎ\u0002\u0010È\u0002\u001a\u0006\bÏ\u0002\u0010Ê\u0002R!\u0010Ô\u0002\u001a\u00030Ð\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0002\u0010à\u0001\u001a\u0006\bÒ\u0002\u0010Ó\u0002¨\u0006Ö\u0002"}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModelImpl;", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "", "shouldShowDateRange", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;ZLcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "Lma/e;", "Lsk/i$i;", ReqResponseLog.KEY_RESPONSE, "hasOneKeyToggleStateChanged", "", "updateActivityInfo", "(Lma/e;Z)V", "Lcom/expedia/bookings/data/ApiError;", "e", "handleActivityInfoFetchError", "(Lcom/expedia/bookings/data/ApiError;)V", "Lsk/i$k0;", "Ljh1/b;", "toReviewLinkData", "(Lsk/i$k0;)Ljh1/b;", "updateOffersWithActivityInfo", "()V", "updateActivityInfoOnOneKeyStateToggle", "updateOneKeyData", "updateSearchParams", "", "id", "Lorg/joda/time/LocalDate;", "date", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "buildInfositeParams", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Z)Lcom/expedia/bookings/data/lx/LXInfositeParams;", "Lsk/i$a;", "activity", "prepareActivityInfoSection", "(Lsk/i$a;)V", "title", "Lcom/expedia/lx/infosite/activityinfo/Content;", "content", "Lvt3/b;", "showInfoStream", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "infoSectionViewModel", "(Ljava/lang/String;Lcom/expedia/lx/infosite/activityinfo/Content;Lvt3/b;Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;)V", "Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;", "itemIcon", "", "infoList", "Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "prepareExpandableInfoSection", "(Ljava/lang/String;Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;Ljava/util/List;Lvt3/b;Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;)V", "Lmf/c$k;", "reviewSummary", "Lcom/expedia/lx/infosite/reviews/widget/data/ActivityNewReviewRatingInfo;", "prepareActivityReviewRatingInfo3pEnabled", "(Ljava/lang/String;Lmf/c$k;)Lcom/expedia/lx/infosite/reviews/widget/data/ActivityNewReviewRatingInfo;", "Lsk/i$o;", "features", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "distanceIconObject", "prepareAmenitiesSection", "(Ljava/util/List;Lcom/expedia/lx/infosite/data/DistanceIconObject;)V", "Lsk/i$b;", "preparePriceDisplayInfo", "(Lsk/i$b;)V", "Lsk/i$n;", "location", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "redemptionLocations", "prepareMapSection", "(Lsk/i$n;Ljava/util/List;)V", "Lsk/i$k;", "sections", "prepareCleanlinessSummarySection", "(Ljava/util/List;)V", "detailSection", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "prepareCleanlinessDetailSection", "(Lsk/i$k;)Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "Lsk/i$x;", "mediaList", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "prepareGalleryItems", "(Ljava/util/List;)Ljava/util/List;", "Lsk/i$c;", "availabilities", "prepareDateRangeSection", "Lsk/i$d0;", "pointToRemember", "preparePointToRemember", "(Lsk/i$d0;)V", "", "displayErrorMsg", "handleError", "(I)V", "", "throwable", "handleRetrofitError", "(Ljava/lang/Throwable;)V", "offerId", "Lmd0/z2;", "offerFilterInput", "infositeParams", "Lws3/x;", "Lcom/expedia/bookings/data/lx/LazyOffersState;", "observer", "Lxs3/c;", "applyOfferFilters", "(Ljava/lang/String;Lmd0/z2;Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;)Lxs3/c;", "getOffersList", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;)V", "updateOffers$lx_release", "updateOffers", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lsk/i$b0;", "video", "Lcom/expedia/bookings/androidcommon/bitmaps/VideoGalleryMedia;", "addMediaToGallery$lx_release", "(Lke/c2;Lsk/i$b0;)Lcom/expedia/bookings/androidcommon/bitmaps/VideoGalleryMedia;", "addMediaToGallery", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Z", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lbg/a;", "kotlin.jvm.PlatformType", "prohibitionMessagingStream", "Lvt3/b;", "getProhibitionMessagingStream", "()Lvt3/b;", "bexActivityDetailsStream", "getBexActivityDetailsStream", "Lmf/c$a;", "bexActivityDetailReviewsStream", "getBexActivityDetailReviewsStream", "Ljh1/d;", "highlightedReviewsStream", "getHighlightedReviewsStream", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "headerBannerViewModelStream", "getHeaderBannerViewModelStream", "galleryMediaStream", "getGalleryMediaStream", "Lvt3/a;", "Landroid/graphics/Point;", "displaySizeStream", "Lvt3/a;", "getDisplaySizeStream", "()Lvt3/a;", "currentGalleryItemPositionStream", "getCurrentGalleryItemPositionStream", "mapClickedStream", "getMapClickedStream", "scrollToOffersStream", "getScrollToOffersStream", "setScrollToOffersStream", "(Lvt3/b;)V", "showAmenityWidgetStream", "getShowAmenityWidgetStream", "showAboutActivityStream", "getShowAboutActivityStream", "showHighlightsStream", "getShowHighlightsStream", "showMapWidgetStream", "getShowMapWidgetStream", "showCleanlinessSummaryWidgetStream", "getShowCleanlinessSummaryWidgetStream", "showInclusionsStream", "getShowInclusionsStream", "showExclusionsStream", "getShowExclusionsStream", "showKnowBeforeBookStream", "getShowKnowBeforeBookStream", "showDateRangeWidgetStream", "getShowDateRangeWidgetStream", "selectedDateStream", "getSelectedDateStream", "stickySelectTicketVisibilityStream", "getStickySelectTicketVisibilityStream", "hideLoadingStream", "getHideLoadingStream", "pageLoadStartStream", "getPageLoadStartStream", "prepareCreateTripResponseStream", "getPrepareCreateTripResponseStream", "sharedUIOffersComponentParamsStream", "getSharedUIOffersComponentParamsStream", "sharedUIOffersComponentErrorStream", "getSharedUIOffersComponentErrorStream", "Lsk/i$m;", "directFeedbackCallToActionStream", "getDirectFeedbackCallToActionStream", "showReviewWidgetStream", "getShowReviewWidgetStream", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModel;", "priceWidgetViewModel", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModel;", "getPriceWidgetViewModel", "()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModel;", "Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "discountWidgetViewModel$delegate", "Lkotlin/Lazy;", "getDiscountWidgetViewModel", "()Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "discountWidgetViewModel", "Lcom/expedia/lx/infosite/reviews/widget/LXNewReviewWidgetViewModel;", "reviewWidgetViewModel$delegate", "getReviewWidgetViewModel", "()Lcom/expedia/lx/infosite/reviews/widget/LXNewReviewWidgetViewModel;", "reviewWidgetViewModel", "Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModelImpl;", "amenityWidgetViewModel$delegate", "getAmenityWidgetViewModel", "()Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModelImpl;", "amenityWidgetViewModel", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModelImpl;", "mapWidgetViewModel$delegate", "getMapWidgetViewModel", "()Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModelImpl;", "mapWidgetViewModel", "aboutActivityWidgetViewModel$delegate", "getAboutActivityWidgetViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "aboutActivityWidgetViewModel", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "searchParamStream", "getSearchParamStream", "highlightsWidgetViewModel$delegate", "getHighlightsWidgetViewModel", "highlightsWidgetViewModel", "inclusionsWidgetViewModel$delegate", "getInclusionsWidgetViewModel", "()Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "inclusionsWidgetViewModel", "exclusionsWidgetViewModel$delegate", "getExclusionsWidgetViewModel", "exclusionsWidgetViewModel", "knowBeforeBookWidgetViewModel$delegate", "getKnowBeforeBookWidgetViewModel", "knowBeforeBookWidgetViewModel", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModelImpl;", "dateRangeWidgetViewModel$delegate", "getDateRangeWidgetViewModel", "()Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModelImpl;", "dateRangeWidgetViewModel", "Lcom/expedia/lx/infosite/offer/viewmodel/LXOfferWidgetViewModelImpl;", "offersWidgetViewModel$delegate", "getOffersWidgetViewModel", "()Lcom/expedia/lx/infosite/offer/viewmodel/LXOfferWidgetViewModelImpl;", "offersWidgetViewModel", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryVM;", "cleanlinessSummaryViewModel$delegate", "getCleanlinessSummaryViewModel", "()Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryVM;", "cleanlinessSummaryViewModel", "Lcom/expedia/lx/infosite/LXDetailManager;", "lxDetailsManager$delegate", "getLxDetailsManager", "()Lcom/expedia/lx/infosite/LXDetailManager;", "lxDetailsManager", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "getPageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "isOneKeyEnabled", "swpParamsUpdate", "getSwpParamsUpdate", "Law3/e0;", "Luz2/d;", "Lsw/b$b;", "oneKeyMessagingCardState", "Law3/e0;", "getOneKeyMessagingCardState", "()Law3/e0;", "Lsw/a$b;", "oneKeyBannerState", "getOneKeyBannerState", "showLoadingStream", "getShowLoadingStream", "inclusions", "Ljava/lang/String;", "exclusions", "knowBeforeYouBook", "highlights", "headerBannerViewModel", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "Lio/reactivex/rxjava3/observers/c;", "Lsk/j$c;", "offersListObserver", "Lio/reactivex/rxjava3/observers/c;", "getOffersListObserver", "()Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "activityInfoObserver", "getActivityInfoObserver", "activityInfoObserverOnOneKeyStateToggle", "getActivityInfoObserverOnOneKeyStateToggle", "Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "offersComponentRecyclerViewAdapterViewModel$delegate", "getOffersComponentRecyclerViewAdapterViewModel", "()Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "offersComponentRecyclerViewAdapterViewModel", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXInfositeContentWidgetViewModelImpl implements LXInfositeContentWidgetViewModel {

    @NotNull
    private static final String cleanlinessDetailSectionId = "cleanlinessSection";

    @NotNull
    private static final String cleanlinessSummarySectionId = "cleanlinessSummary";

    /* renamed from: aboutActivityWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy aboutActivityWidgetViewModel;

    @NotNull
    private final AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> activityInfoObserver;

    @NotNull
    private final AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> activityInfoObserverOnOneKeyStateToggle;

    /* renamed from: amenityWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy amenityWidgetViewModel;

    @NotNull
    private final C78332b<AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews> bexActivityDetailReviewsStream;

    @NotNull
    private final C78332b<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> bexActivityDetailsStream;

    /* renamed from: cleanlinessSummaryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cleanlinessSummaryViewModel;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Integer> currentGalleryItemPositionStream;

    /* renamed from: dateRangeWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dateRangeWidgetViewModel;

    @NotNull
    private final C78332b<AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink> directFeedbackCallToActionStream;

    /* renamed from: discountWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy discountWidgetViewModel;

    @NotNull
    private final C78331a<Point> displaySizeStream;

    @NotNull
    private final String exclusions;

    /* renamed from: exclusionsWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy exclusionsWidgetViewModel;

    @NotNull
    private final C78332b<List<IMedia>> galleryMediaStream;

    @NotNull
    private UDSBannerWidgetViewModel headerBannerViewModel;

    @NotNull
    private final C78332b<UDSBannerWidgetViewModel> headerBannerViewModelStream;

    @NotNull
    private final C78332b<Unit> hideLoadingStream;

    @NotNull
    private final C78332b<LXBadgeRating> highlightedReviewsStream;

    @NotNull
    private final String highlights;

    /* renamed from: highlightsWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy highlightsWidgetViewModel;

    @NotNull
    private final String inclusions;

    /* renamed from: inclusionsWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy inclusionsWidgetViewModel;
    private LXInfositeParams infositeParams;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    @NotNull
    private final C78331a<Boolean> isOneKeyEnabled;

    /* renamed from: knowBeforeBookWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy knowBeforeBookWidgetViewModel;

    @NotNull
    private final String knowBeforeYouBook;

    @NotNull
    private final LXDependencySource lxDependencySource;

    /* renamed from: lxDetailsManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxDetailsManager;

    @NotNull
    private final C78332b<Unit> mapClickedStream;

    /* renamed from: mapWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapWidgetViewModel;

    /* renamed from: offersComponentRecyclerViewAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy offersComponentRecyclerViewAdapterViewModel;

    @NotNull
    private final AbstractC35179c<C46469e<AndroidActivityDetailsActivityOffersComponentQuery.Data>> offersListObserver;

    /* renamed from: offersWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy offersWidgetViewModel;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyBannerState;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> oneKeyMessagingCardState;

    @NotNull
    private final C78332b<Unit> pageLoadStartStream;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final C78332b<String> prepareCreateTripResponseStream;

    @NotNull
    private final LXPriceWidgetViewModel priceWidgetViewModel;

    @NotNull
    private final C78332b<InlineNotification> prohibitionMessagingStream;

    /* renamed from: reviewWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewWidgetViewModel;

    @NotNull
    private C78332b<Unit> scrollToOffersStream;

    @NotNull
    private final C78332b<LXInfositeParcelableParams> searchParamStream;

    @NotNull
    private final C78332b<LocalDate> selectedDateStream;

    @NotNull
    private final C78332b<Integer> sharedUIOffersComponentErrorStream;

    @NotNull
    private final C78332b<LXInfositeParams> sharedUIOffersComponentParamsStream;
    private final boolean shouldShowDateRange;

    @NotNull
    private final C78332b<Unit> showAboutActivityStream;

    @NotNull
    private final C78332b<Unit> showAmenityWidgetStream;

    @NotNull
    private final C78332b<Unit> showCleanlinessSummaryWidgetStream;

    @NotNull
    private final C78332b<Unit> showDateRangeWidgetStream;

    @NotNull
    private final C78332b<Unit> showExclusionsStream;

    @NotNull
    private final C78332b<Unit> showHighlightsStream;

    @NotNull
    private final C78332b<Unit> showInclusionsStream;

    @NotNull
    private final C78332b<Unit> showKnowBeforeBookStream;

    @NotNull
    private final C78332b<Boolean> showLoadingStream;

    @NotNull
    private final C78332b<Unit> showMapWidgetStream;

    @NotNull
    private final C78332b<LXInfositeParams> showReviewWidgetStream;

    @NotNull
    private final C78332b<Boolean> stickySelectTicketVisibilityStream;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<Boolean> swpParamsUpdate;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;
    public static final int $stable = 8;

    public LXInfositeContentWidgetViewModelImpl(@NotNull LXDependencySource lxDependencySource, boolean z14, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        this.lxDependencySource = lxDependencySource;
        this.shouldShowDateRange = z14;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsNavUtils = tripsNavUtils;
        C78332b<InlineNotification> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.prohibitionMessagingStream = c78332bM246056c;
        C78332b<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.bexActivityDetailsStream = c78332bM246056c2;
        C78332b<AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.bexActivityDetailReviewsStream = c78332bM246056c3;
        C78332b<LXBadgeRating> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.highlightedReviewsStream = c78332bM246056c4;
        C78332b<UDSBannerWidgetViewModel> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.headerBannerViewModelStream = c78332bM246056c5;
        C78332b<List<IMedia>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.galleryMediaStream = c78332bM246056c6;
        C78331a<Point> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.displaySizeStream = c78331aM246046c;
        C78332b<Integer> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.currentGalleryItemPositionStream = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.mapClickedStream = c78332bM246056c8;
        C78332b<Unit> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.scrollToOffersStream = c78332bM246056c9;
        C78332b<Unit> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.showAmenityWidgetStream = c78332bM246056c10;
        C78332b<Unit> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.showAboutActivityStream = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.showHighlightsStream = c78332bM246056c12;
        C78332b<Unit> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.showMapWidgetStream = c78332bM246056c13;
        C78332b<Unit> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.showCleanlinessSummaryWidgetStream = c78332bM246056c14;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.showInclusionsStream = c78332bM246056c15;
        C78332b<Unit> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.showExclusionsStream = c78332bM246056c16;
        C78332b<Unit> c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.showKnowBeforeBookStream = c78332bM246056c17;
        C78332b<Unit> c78332bM246056c18 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c18, "create(...)");
        this.showDateRangeWidgetStream = c78332bM246056c18;
        C78332b<LocalDate> c78332bM246056c19 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c19, "create(...)");
        this.selectedDateStream = c78332bM246056c19;
        C78332b<Boolean> c78332bM246056c20 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c20, "create(...)");
        this.stickySelectTicketVisibilityStream = c78332bM246056c20;
        C78332b<Unit> c78332bM246056c21 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c21, "create(...)");
        this.hideLoadingStream = c78332bM246056c21;
        C78332b<Unit> c78332bM246056c22 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c22, "create(...)");
        this.pageLoadStartStream = c78332bM246056c22;
        C78332b<String> c78332bM246056c23 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c23, "create(...)");
        this.prepareCreateTripResponseStream = c78332bM246056c23;
        C78332b<LXInfositeParams> c78332bM246056c24 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c24, "create(...)");
        this.sharedUIOffersComponentParamsStream = c78332bM246056c24;
        C78332b<Integer> c78332bM246056c25 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c25, "create(...)");
        this.sharedUIOffersComponentErrorStream = c78332bM246056c25;
        C78332b<AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink> c78332bM246056c26 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c26, "create(...)");
        this.directFeedbackCallToActionStream = c78332bM246056c26;
        C78332b<LXInfositeParams> c78332bM246056c27 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c27, "create(...)");
        this.showReviewWidgetStream = c78332bM246056c27;
        this.priceWidgetViewModel = new LXPriceWidgetViewModel(getLxDependencySource());
        this.discountWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.discountWidgetViewModel_delegate$lambda$0(this.f53249d);
            }
        });
        this.reviewWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.reviewWidgetViewModel_delegate$lambda$1(this.f53266d);
            }
        });
        this.amenityWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.amenityWidgetViewModel_delegate$lambda$2(this.f53267d);
            }
        });
        this.mapWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.mapWidgetViewModel_delegate$lambda$3(this.f53268d);
            }
        });
        this.aboutActivityWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.aboutActivityWidgetViewModel_delegate$lambda$4(this.f53269d);
            }
        });
        C78332b<LXInfositeParcelableParams> c78332bM246056c28 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c28, "create(...)");
        this.searchParamStream = c78332bM246056c28;
        this.highlightsWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.highlightsWidgetViewModel_delegate$lambda$5(this.f53251d);
            }
        });
        this.inclusionsWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.inclusionsWidgetViewModel_delegate$lambda$6(this.f53253d);
            }
        });
        this.exclusionsWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.exclusionsWidgetViewModel_delegate$lambda$7(this.f53254d);
            }
        });
        this.knowBeforeBookWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.knowBeforeBookWidgetViewModel_delegate$lambda$8(this.f53255d);
            }
        });
        this.dateRangeWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.dateRangeWidgetViewModel_delegate$lambda$9(this.f53256d);
            }
        });
        this.offersWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.offersWidgetViewModel_delegate$lambda$10(this.f53262d);
            }
        });
        this.cleanlinessSummaryViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.cleanlinessSummaryViewModel_delegate$lambda$11(this.f53263d);
            }
        });
        this.lxDetailsManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.lxDetailsManager_delegate$lambda$12(this.f53264d);
            }
        });
        this.infositeTracking = getLxDependencySource().getLxInfositeTracking();
        this.stringSource = getLxDependencySource().getStringSource();
        this.pageUsableData = new PageUsableData();
        this.compositeDisposable = new C83961b();
        C78331a<Boolean> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.isOneKeyEnabled = c78331aM246046c2;
        C78332b<Boolean> c78332bM246056c29 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c29, "create(...)");
        this.swpParamsUpdate = c78332bM246056c29;
        this.oneKeyMessagingCardState = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this.oneKeyBannerState = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        C78332b<Boolean> c78332bM246056c30 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c30, "create(...)");
        this.showLoadingStream = c78332bM246056c30;
        this.inclusions = "inclusions";
        this.exclusions = "exclusions";
        this.knowBeforeYouBook = "knowBeforeYouBook";
        this.highlights = "highlights";
        this.headerBannerViewModel = new UDSBannerWidgetWithChromeTabsSupportViewModel();
        this.offersListObserver = new AbstractC35179c<C46469e<AndroidActivityDetailsActivityOffersComponentQuery.Data>>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$offersListObserver$1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                this.this$0.getShowLoadingStream().onNext(Boolean.FALSE);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.handleRetrofitError(error);
            }

            @Override // io.reactivex.rxjava3.observers.AbstractC35179c
            public void onStart() {
                this.this$0.getShowLoadingStream().onNext(Boolean.TRUE);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidActivityDetailsActivityOffersComponentQuery.Data> response) {
                D d14;
                AndroidActivityDetailsActivityOffersComponentQuery.ActivityInfo activityInfo;
                AndroidActivityDetailsActivityOffersComponentQuery.OffersComponent offersComponent;
                AndroidActivityDetailsActivityOffersComponentQuery.OffersListComponent offersListComponent;
                OffersListComponent offersListComponent2;
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.getShowLoadingStream().onNext(Boolean.FALSE);
                if (response.m146408a() || (d14 = response.data) == 0) {
                    this.this$0.handleError(C16007R.string.lx_error_details);
                    return;
                }
                AndroidActivityDetailsActivityOffersComponentQuery.Data data = (AndroidActivityDetailsActivityOffersComponentQuery.Data) d14;
                if (data == null || (activityInfo = data.getActivityInfo()) == null || (offersComponent = activityInfo.getOffersComponent()) == null || (offersListComponent = offersComponent.getOffersListComponent()) == null || (offersListComponent2 = offersListComponent.getOffersListComponent()) == null) {
                    return;
                }
                this.this$0.getOffersComponentRecyclerViewAdapterViewModel().getSharedUIOffersComponentResponseStream().onNext(offersListComponent2);
            }
        };
        this.activityInfoObserver = new AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$activityInfoObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl = this.this$0;
                ApiError apiError = new ApiError().getApiError(e14);
                Intrinsics.checkNotNullExpressionValue(apiError, "getApiError(...)");
                lXInfositeContentWidgetViewModelImpl.handleActivityInfoFetchError(apiError);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidActivityDetailsActivityInfoQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.updateActivityInfo(response, false);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        this.activityInfoObserverOnOneKeyStateToggle = new AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$activityInfoObserverOnOneKeyStateToggle$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl = this.this$0;
                ApiError apiError = new ApiError().getApiError(e14);
                Intrinsics.checkNotNullExpressionValue(apiError, "getApiError(...)");
                lXInfositeContentWidgetViewModelImpl.handleActivityInfoFetchError(apiError);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidActivityDetailsActivityInfoQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.updateActivityInfo(response, true);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        this.offersComponentRecyclerViewAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositeContentWidgetViewModelImpl.offersComponentRecyclerViewAdapterViewModel_delegate$lambda$14(this.f53265d);
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(InlineNotification inlineNotification) {
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl = LXInfositeContentWidgetViewModelImpl.this;
                Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory = lXInfositeContentWidgetViewModelImpl.getLxDependencySource().getUdsBannerWidgetViewModelFactory();
                Intrinsics.m123812g(inlineNotification);
                UDSBannerWidgetViewModel uDSBannerWidgetViewModelInvoke = udsBannerWidgetViewModelFactory.invoke(inlineNotification);
                uDSBannerWidgetViewModelInvoke.setLOB(xx1.f206403g);
                lXInfositeContentWidgetViewModelImpl.headerBannerViewModel = uDSBannerWidgetViewModelInvoke;
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = getPageLoadStartStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositeContentWidgetViewModelImpl.this.getPageUsableData().markPageLoadStarted(System.currentTimeMillis());
                InterfaceC72640c0 rumTrackerProvider = LXInfositeContentWidgetViewModelImpl.this.getLxDependencySource().getRumTrackerProvider();
                ScreenId screenId = ScreenId.ACTIVITIES_INFOSITE;
                rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), LXInfositeKeyComponentsKt.lxInfositeComponentIds(), null, 8, null));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        if (!shouldShowHighlightedReviewsEGTNL()) {
            InterfaceC83962c interfaceC83962cSubscribe3 = ObservableOld.INSTANCE.zip(c78332bM246056c2, c78332bM246056c3, new Function2() { // from class: com.expedia.lx.infosite.viewmodel.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LXInfositeContentWidgetViewModelImpl._init_$lambda$15((AndroidActivityDetailsActivityInfoQuery.ActivityInfo) obj, (AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews) obj2);
                }
            }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.4
                @Override // zs3.InterfaceC88517g
                public final void accept(LXInfositeContentWidgetViewModelImpl$3$1 it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    AndroidActivityDetailsActivityReviewsSummaryQuery.Summary summary = it.getActivityReviews().getSummary();
                    if (summary != null) {
                        LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl = LXInfositeContentWidgetViewModelImpl.this;
                        lXInfositeContentWidgetViewModelImpl.getReviewWidgetViewModel().getReviewRatingInfoStream().onNext(lXInfositeContentWidgetViewModelImpl.prepareActivityReviewRatingInfo3pEnabled(it.getActivityInfo().getActivity().getId(), summary));
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        }
        InterfaceC83962c interfaceC83962cSubscribe4 = getLxDetailsManager().getRedemptionLocationsWithDistance().withLatestFrom(c78332bM246056c2, (InterfaceC88513c<? super ActivityDistanceObjects, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.5

            /* compiled from: LXInfositeContentWidgetViewModelImpl.kt */
            @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"com/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModelImpl$5$1", "", "", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "redemptionLocations", "Ljava/util/List;", "getRedemptionLocations", "()Ljava/util/List;", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "distanceFeature", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "getDistanceFeature", "()Lcom/expedia/lx/infosite/data/DistanceIconObject;", "Lsk/i$b;", "kotlin.jvm.PlatformType", ReqResponseLog.KEY_RESPONSE, "Lsk/i$b;", "getResponse", "()Lsk/i$b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$5$1, reason: invalid class name */
            public static final class AnonymousClass1 {
                private final DistanceIconObject distanceFeature;
                private final List<LXRedemptionAddress> redemptionLocations;
                private final AndroidActivityDetailsActivityInfoQuery.ActivityInfo response;

                public AnonymousClass1(ActivityDistanceObjects activityDistanceObjects, AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo) {
                    this.redemptionLocations = activityDistanceObjects.getRedemptionAddresses();
                    this.distanceFeature = activityDistanceObjects.getDistanceFeature();
                    this.response = activityInfo;
                }

                public final DistanceIconObject getDistanceFeature() {
                    return this.distanceFeature;
                }

                public final List<LXRedemptionAddress> getRedemptionLocations() {
                    return this.redemptionLocations;
                }

                public final AndroidActivityDetailsActivityInfoQuery.ActivityInfo getResponse() {
                    return this.response;
                }
            }

            @Override // zs3.InterfaceC88513c
            public final AnonymousClass1 apply(ActivityDistanceObjects activityDistanceObjects, AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo) {
                return new AnonymousClass1(activityDistanceObjects, activityInfo);
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.6
            @Override // zs3.InterfaceC88517g
            public final void accept(C161645.AnonymousClass1 it) throws JSONException {
                AndroidActivityDetailsActivityInfoQuery.Date date;
                AndroidActivityDetailsActivityInfoQuery.ReviewSummary reviewSummary;
                AndroidActivityDetailsActivityInfoQuery.Trigger trigger;
                ActivityLinkDialogTrigger activityLinkDialogTrigger;
                ActivityLinkDialogTrigger.Analytics analytics;
                AndroidActivityDetailsActivityInfoQuery.Trigger trigger2;
                ActivityLinkDialogTrigger activityLinkDialogTrigger2;
                AndroidActivityDetailsActivityInfoQuery.Trigger trigger3;
                ActivityLinkDialogTrigger activityLinkDialogTrigger3;
                Intrinsics.checkNotNullParameter(it, "it");
                AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink directFeedbackLink = it.getResponse().getDirectFeedbackLink();
                if (directFeedbackLink != null) {
                    LXInfositeContentWidgetViewModelImpl.this.getDirectFeedbackCallToActionStream().onNext(directFeedbackLink);
                }
                AndroidActivityDetailsActivityInfoQuery.Activity activity = it.getResponse().getActivity();
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl = LXInfositeContentWidgetViewModelImpl.this;
                lXInfositeContentWidgetViewModelImpl.prepareActivityInfoSection(activity);
                lXInfositeContentWidgetViewModelImpl.getDiscountWidgetViewModel().prepareDiscountWidget(activity.getBadges(), it.getResponse().getOffersSummary().getLeadTicketView().getTicket().getLikelyToSellOut());
                LXInfositeParams lXInfositeParams = null;
                if (LXInfositeContentWidgetViewModelImpl.this.shouldShowHighlightedReviewsEGTNL() && (reviewSummary = it.getResponse().getActivity().getReviewSummary()) != null) {
                    LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl2 = LXInfositeContentWidgetViewModelImpl.this;
                    AndroidActivityDetailsActivityInfoQuery.ReviewCommentsDialog reviewCommentsDialog = reviewSummary.getReviewCommentsDialog();
                    C78332b<LXBadgeRating> highlightedReviewsStream = lXInfositeContentWidgetViewModelImpl2.getHighlightedReviewsStream();
                    AndroidActivityDetailsActivityInfoQuery.ReviewSuperlative reviewSuperlative = reviewSummary.getReviewSuperlative();
                    EgdsStylizedText egdsStylizedText = reviewSuperlative != null ? reviewSuperlative.getEgdsStylizedText() : null;
                    AndroidActivityDetailsActivityInfoQuery.ReviewRatingBadge reviewRatingBadge = reviewSummary.getReviewRatingBadge();
                    highlightedReviewsStream.onNext(new LXBadgeRating(reviewRatingBadge != null ? reviewRatingBadge.getEgdsStandardBadge() : null, egdsStylizedText, (reviewCommentsDialog == null || (trigger3 = reviewCommentsDialog.getTrigger()) == null || (activityLinkDialogTrigger3 = trigger3.getActivityLinkDialogTrigger()) == null) ? null : activityLinkDialogTrigger3.getLabel(), new ReviewComments(null, null, null, (reviewCommentsDialog == null || (trigger = reviewCommentsDialog.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics()), reviewCommentsDialog != null ? lXInfositeContentWidgetViewModelImpl2.toReviewLinkData(reviewCommentsDialog) : null, (reviewCommentsDialog == null || (trigger2 = reviewCommentsDialog.getTrigger()) == null || (activityLinkDialogTrigger2 = trigger2.getActivityLinkDialogTrigger()) == null) ? null : activityLinkDialogTrigger2.getAccessibility()));
                }
                LXInfositeContentWidgetViewModelImpl.this.getGalleryMediaStream().onNext(LXInfositeContentWidgetViewModelImpl.this.prepareGalleryItems(it.getResponse().getGallery().m215560a()));
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl3 = LXInfositeContentWidgetViewModelImpl.this;
                AndroidActivityDetailsActivityInfoQuery.ActivityInfo response = it.getResponse();
                Intrinsics.checkNotNullExpressionValue(response, "<get-response>(...)");
                lXInfositeContentWidgetViewModelImpl3.preparePriceDisplayInfo(response);
                LXInfositeContentWidgetViewModelImpl.this.prepareDateRangeSection(it.getResponse().m215484b());
                LXInfositeContentWidgetViewModelImpl.this.prepareAmenitiesSection(it.getResponse().getPresentation().m215509b(), it.getDistanceFeature());
                LXInfositeContentWidgetViewModelImpl.this.prepareMapSection(it.getResponse().getLocation().getEvent(), it.getRedemptionLocations());
                LXInfositeContentWidgetViewModelImpl.this.prepareCleanlinessSummarySection(it.getResponse().getPresentation().m215508a());
                List<AndroidActivityDetailsActivityInfoQuery.PointsToRemember> listM215511d = it.getResponse().getPresentation().m215511d();
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl4 = LXInfositeContentWidgetViewModelImpl.this;
                Iterator<T> it4 = listM215511d.iterator();
                while (it4.hasNext()) {
                    lXInfositeContentWidgetViewModelImpl4.preparePointToRemember((AndroidActivityDetailsActivityInfoQuery.PointsToRemember) it4.next());
                }
                LXInfositeContentWidgetViewModelImpl.this.getHeaderBannerViewModelStream().onNext(LXInfositeContentWidgetViewModelImpl.this.headerBannerViewModel);
                LXInfositeContentWidgetViewModelImpl.this.getPageUsableData().markAllViewsLoaded(System.currentTimeMillis());
                Long loadTimeInMillis = LXInfositeContentWidgetViewModelImpl.this.getPageUsableData().getLoadTimeInMillis();
                if (loadTimeInMillis != null) {
                    LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl5 = LXInfositeContentWidgetViewModelImpl.this;
                    long jLongValue = loadTimeInMillis.longValue();
                    RemoteLogger remoteLogger = lXInfositeContentWidgetViewModelImpl5.getLxDependencySource().getRemoteLogger();
                    Log.Level level = Log.Level.INFO;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("PUT", String.valueOf(jLongValue));
                    jSONObject.put("pageName", PageUsableDataConstants.LX_INFOSITE_INFORMATION);
                    Unit unit = Unit.f159932a;
                    remoteLogger.log(level, PageUsableDataConstants.LX_INFOSITE_INFORMATION, jSONObject);
                }
                LXInfositeContentWidgetViewModelImpl.this.getLxDependencySource().getRumTrackerProvider().trackEvent(new ViewUsable(ScreenId.ACTIVITIES_INFOSITE.getId(), null, 2, null));
                String id4 = it.getResponse().getActivity().getId();
                List<AndroidActivityDetailsActivityInfoQuery.Availability> listM215484b = it.getResponse().m215484b();
                List listM123527n = C41063f.m123527n();
                for (T t14 : listM215484b) {
                    if (((AndroidActivityDetailsActivityInfoQuery.Availability) t14).getIsAvailable()) {
                        if (listM123527n.isEmpty()) {
                            listM123527n = new ArrayList();
                        }
                        Intrinsics.m123813h(listM123527n, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                        TypeIntrinsics.m123874c(listM123527n).add(t14);
                    }
                }
                AndroidActivityDetailsActivityInfoQuery.Availability availability = (AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.firstOrNull(listM123527n);
                LocalDate localDate = new LocalDate((availability == null || (date = availability.getDate()) == null) ? null : date.getIsoFormat());
                boolean z15 = it.getResponse().getPresentation().getLoyaltyPointsValue() != null;
                LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl6 = LXInfositeContentWidgetViewModelImpl.this;
                lXInfositeContentWidgetViewModelImpl6.infositeParams = lXInfositeContentWidgetViewModelImpl6.buildInfositeParams(id4, localDate, z15);
                C78332b<LXInfositeParams> showReviewWidgetStream = LXInfositeContentWidgetViewModelImpl.this.getShowReviewWidgetStream();
                LXInfositeParams lXInfositeParams2 = LXInfositeContentWidgetViewModelImpl.this.infositeParams;
                if (lXInfositeParams2 == null) {
                    Intrinsics.m123828w("infositeParams");
                    lXInfositeParams2 = null;
                }
                showReviewWidgetStream.onNext(lXInfositeParams2);
                C78332b<LXInfositeParams> sharedUIOffersComponentParamsStream = LXInfositeContentWidgetViewModelImpl.this.getSharedUIOffersComponentParamsStream();
                LXInfositeParams lXInfositeParams3 = LXInfositeContentWidgetViewModelImpl.this.infositeParams;
                if (lXInfositeParams3 == null) {
                    Intrinsics.m123828w("infositeParams");
                } else {
                    lXInfositeParams = lXInfositeParams3;
                }
                sharedUIOffersComponentParamsStream.onNext(lXInfositeParams);
                C78332b<LocalDate> selectedDateStream = LXInfositeContentWidgetViewModelImpl.this.getSelectedDateStream();
                final LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl7 = LXInfositeContentWidgetViewModelImpl.this;
                InterfaceC83962c interfaceC83962cSubscribe5 = selectedDateStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.6.7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(LocalDate localDate2) {
                        LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl8 = lXInfositeContentWidgetViewModelImpl7;
                        LXInfositeParams lXInfositeParams4 = lXInfositeContentWidgetViewModelImpl8.infositeParams;
                        if (lXInfositeParams4 == null) {
                            Intrinsics.m123828w("infositeParams");
                            lXInfositeParams4 = null;
                        }
                        Intrinsics.m123812g(localDate2);
                        lXInfositeContentWidgetViewModelImpl8.infositeParams = LXInfositeParams.copy$default(lXInfositeParams4, null, false, null, new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(localDate2), LocalDateGraphQLExtensionKt.toDateInput(localDate2)), 7, null);
                        lXInfositeContentWidgetViewModelImpl7.updateOffers$lx_release();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, LXInfositeContentWidgetViewModelImpl.this.getCompositeDisposable());
                C78332b<Boolean> swpParamsUpdate = LXInfositeContentWidgetViewModelImpl.this.getSwpParamsUpdate();
                final LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl8 = LXInfositeContentWidgetViewModelImpl.this;
                InterfaceC83962c interfaceC83962cSubscribe6 = swpParamsUpdate.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.6.8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        LXInfositeParams lXInfositeParams4;
                        LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl9 = lXInfositeContentWidgetViewModelImpl8;
                        LXInfositeParams lXInfositeParams5 = lXInfositeContentWidgetViewModelImpl9.infositeParams;
                        LXInfositeParams lXInfositeParams6 = null;
                        if (lXInfositeParams5 == null) {
                            Intrinsics.m123828w("infositeParams");
                            lXInfositeParams4 = null;
                        } else {
                            lXInfositeParams4 = lXInfositeParams5;
                        }
                        Intrinsics.m123812g(bool);
                        lXInfositeContentWidgetViewModelImpl9.infositeParams = LXInfositeParams.copy$default(lXInfositeParams4, null, bool.booleanValue(), null, null, 13, null);
                        C78332b<LXInfositeParams> sharedUIOffersComponentParamsStream2 = lXInfositeContentWidgetViewModelImpl8.getSharedUIOffersComponentParamsStream();
                        LXInfositeParams lXInfositeParams7 = lXInfositeContentWidgetViewModelImpl8.infositeParams;
                        if (lXInfositeParams7 == null) {
                            Intrinsics.m123828w("infositeParams");
                        } else {
                            lXInfositeParams6 = lXInfositeParams7;
                        }
                        sharedUIOffersComponentParamsStream2.onNext(lXInfositeParams6);
                        lXInfositeContentWidgetViewModelImpl8.getLxDependencySource().getSwpApplied().onNext(OneKeyBannerInteraction.OneKeyStateToggled.INSTANCE);
                        lXInfositeContentWidgetViewModelImpl8.updateActivityInfoOnOneKeyStateToggle();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, LXInfositeContentWidgetViewModelImpl.this.getCompositeDisposable());
                AbstractC80849q<Boolean> abstractC80849qFilter = LXInfositeContentWidgetViewModelImpl.this.getLxDependencySource().getUserLoginStateChangeListener().getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.6.9
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Boolean isLoggedIn) {
                        Intrinsics.checkNotNullParameter(isLoggedIn, "isLoggedIn");
                        return isLoggedIn.booleanValue();
                    }
                });
                final LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl9 = LXInfositeContentWidgetViewModelImpl.this;
                InterfaceC83962c interfaceC83962cSubscribe7 = abstractC80849qFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.6.10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean it5) {
                        Intrinsics.checkNotNullParameter(it5, "it");
                        LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl10 = lXInfositeContentWidgetViewModelImpl9;
                        LXInfositeParams lXInfositeParams4 = lXInfositeContentWidgetViewModelImpl10.infositeParams;
                        if (lXInfositeParams4 == null) {
                            Intrinsics.m123828w("infositeParams");
                            lXInfositeParams4 = null;
                        }
                        lXInfositeContentWidgetViewModelImpl10.infositeParams = LXInfositeParams.copy$default(lXInfositeParams4, null, true, null, null, 13, null);
                        lXInfositeContentWidgetViewModelImpl9.updateOneKeyData();
                        lXInfositeContentWidgetViewModelImpl9.updateOffersWithActivityInfo();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, LXInfositeContentWidgetViewModelImpl.this.getCompositeDisposable());
                LXInfositeContentWidgetViewModelImpl.this.updateOneKeyData();
                LXInfositeContentWidgetViewModelImpl.this.getHideLoadingStream().onNext(Unit.f159932a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe5 = getMapClickedStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositeContentWidgetViewModelImpl.this.getInfositeTracking().trackLinkLXMapOpen();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, getCompositeDisposable());
        isOneKeyEnabled().onNext(Boolean.valueOf(TnLEvaluator.DefaultImpls.isVariant$default(getLxDependencySource().getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXInfositeContentWidgetViewModelImpl$3$1 _init_$lambda$15(AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo, AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews activityReviews) {
        return new LXInfositeContentWidgetViewModelImpl$3$1(activityInfo, activityReviews);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXActivityInfoWidgetViewModel aboutActivityWidgetViewModel_delegate$lambda$4(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXActivityInfoWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getLxDependencySource(), ActivityInfoWidgetType.ABOUT_THE_ACTIVITY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean addMediaToGallery$lambda$33(sk.AndroidActivityDetailsActivityInfoQuery.OnVideo r3, final com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl r4, android.view.View r5, android.view.MotionEvent r6) {
        /*
            int r0 = r6.getAction()
            r1 = 1
            if (r0 == 0) goto L18
            if (r0 == r1) goto Ld
            r2 = 2
            if (r0 == r2) goto L18
            goto L34
        Ld:
            android.view.ViewParent r3 = r5.getParent()
            r3.requestDisallowInterceptTouchEvent(r1)
            r5.performClick()
            goto L34
        L18:
            if (r3 == 0) goto L2d
            sk.i$c0 r3 = r3.getPlayPauseAnalytics()
            if (r3 == 0) goto L2d
            ke.l r3 = r3.getClientSideAnalytics()
            if (r3 == 0) goto L2d
            com.expedia.lx.tracking.LXInfositeTrackingSource r0 = r4.getInfositeTracking()
            r0.trackLXGalleryVideoOpen(r3)
        L2d:
            android.view.ViewParent r3 = r5.getParent()
            r3.requestDisallowInterceptTouchEvent(r1)
        L34:
            com.expedia.lx.infosite.viewmodel.i r3 = new com.expedia.lx.infosite.viewmodel.i
            r3.<init>()
            r5.setOnSystemUiVisibilityChangeListener(r3)
            r5.onTouchEvent(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.addMediaToGallery$lambda$33(sk.i$b0, com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addMediaToGallery$lambda$33$lambda$32(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl, int i14) {
        if ((i14 & 4) == 4) {
            lXInfositeContentWidgetViewModelImpl.getInfositeTracking().trackLXGalleryFullScreenVideo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXAmenityWidgetViewModelImpl amenityWidgetViewModel_delegate$lambda$2(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXAmenityWidgetViewModelImpl(lXInfositeContentWidgetViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXInfositeParams buildInfositeParams(String id4, LocalDate date, boolean shopWithPoints) {
        return new LXInfositeParams(id4, shopWithPoints, null, new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(date), LocalDateGraphQLExtensionKt.toDateInput(date)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXCleanlinessSummaryVM cleanlinessSummaryViewModel_delegate$lambda$11(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXCleanlinessSummaryVM(lXInfositeContentWidgetViewModelImpl.getLxDependencySource().getStringSource(), lXInfositeContentWidgetViewModelImpl.getInfositeTracking());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXDateRangeWidgetViewModelImpl dateRangeWidgetViewModel_delegate$lambda$9(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXDateRangeWidgetViewModelImpl(lXInfositeContentWidgetViewModelImpl.getInfositeTracking());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXDiscountWidgetViewModel discountWidgetViewModel_delegate$lambda$0(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXDiscountWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXExpandableInfoWidgetViewModel exclusionsWidgetViewModel_delegate$lambda$7(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXExpandableInfoWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getInfositeTracking(), ExpandableInfoWidgetType.EXCLUSION, lXInfositeContentWidgetViewModelImpl.getLxDependencySource().getStringSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActivityInfoFetchError(ApiError e14) {
        getOffersWidgetViewModel().getErrorViewModel().offerErrorHandler(e14);
        getOffersWidgetViewModel().getErrorViewModel().getRetryButtonClicked().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.handleActivityInfoFetchError.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositeContentWidgetViewModelImpl.this.updateOffersWithActivityInfo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXActivityInfoWidgetViewModel highlightsWidgetViewModel_delegate$lambda$5(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXActivityInfoWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getLxDependencySource(), ActivityInfoWidgetType.HIGHLIGHTS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXExpandableInfoWidgetViewModel inclusionsWidgetViewModel_delegate$lambda$6(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXExpandableInfoWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getInfositeTracking(), ExpandableInfoWidgetType.INCLUSION, lXInfositeContentWidgetViewModelImpl.getLxDependencySource().getStringSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXExpandableInfoWidgetViewModel knowBeforeBookWidgetViewModel_delegate$lambda$8(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXExpandableInfoWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getInfositeTracking(), ExpandableInfoWidgetType.KNOW_BEFORE_YOU_BOOK, lXInfositeContentWidgetViewModelImpl.getLxDependencySource().getStringSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXDetailManager lxDetailsManager_delegate$lambda$12(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXDetailManager(lXInfositeContentWidgetViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXMapContainerViewModelImpl mapWidgetViewModel_delegate$lambda$3(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXMapContainerViewModelImpl(lXInfositeContentWidgetViewModelImpl.getLxDependencySource(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OffersComponentRecyclerViewAdapterViewModel offersComponentRecyclerViewAdapterViewModel_delegate$lambda$14(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new OffersComponentRecyclerViewAdapterViewModel(lXInfositeContentWidgetViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXOfferWidgetViewModelImpl offersWidgetViewModel_delegate$lambda$10(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXOfferWidgetViewModelImpl(lXInfositeContentWidgetViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareActivityInfoSection(AndroidActivityDetailsActivityInfoQuery.Activity activity) {
        String description = activity.getDescription();
        if (description == null || StringsKt.m130339n0(description)) {
            return;
        }
        prepareActivityInfoSection(getStringSource().fetch(C16007R.string.lx_about_activity), new Content.DescriptiveInfo(description), getShowAboutActivityStream(), getAboutActivityWidgetViewModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivityNewReviewRatingInfo prepareActivityReviewRatingInfo3pEnabled(String id4, AndroidActivityDetailsActivityReviewsSummaryQuery.Summary reviewSummary) {
        List<DialogButton> dialogButtons$lx_release;
        String accessibility;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityLinkDialogTrigger.Analytics analytics;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger trigger2;
        ActivityLinkDialogTrigger activityLinkDialogTrigger2;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger1 trigger3;
        ActivityLinkDialogTrigger activityLinkDialogTrigger3;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Dialog dialog;
        EgdsActionDialog egdsActionDialog;
        EgdsActionDialog.CloseAnalytics closeAnalytics;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger1 trigger4;
        ActivityLinkDialogTrigger activityLinkDialogTrigger4;
        ActivityLinkDialogTrigger.Analytics analytics2;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger1 trigger5;
        ActivityLinkDialogTrigger activityLinkDialogTrigger5;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Dialog dialog2;
        EgdsActionDialog egdsActionDialog2;
        EgdsActionDialog.Footer footer;
        List<EgdsActionDialog.Button> listM87943a;
        ArrayList arrayList;
        List<AndroidActivityDetailsActivityReviewsSummaryQuery.DialogAction> listM164065c;
        List<AndroidActivityDetailsActivityReviewsSummaryQuery.Content> listM164063a;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Content content;
        AndroidActivityDetailsActivityReviewsSummaryQuery.OnEGDSParagraph onEGDSParagraph;
        String strValueOf = String.valueOf(reviewSummary.getReviewRatingMessage());
        AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer = reviewSummary.getDisclaimer();
        ClientSideAnalytics clientSideAnalytics = null;
        String strValueOf2 = String.valueOf((disclaimer == null || (listM164063a = disclaimer.m164063a()) == null || (content = listM164063a.get(0)) == null || (onEGDSParagraph = content.getOnEGDSParagraph()) == null) ? null : onEGDSParagraph.getText());
        AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer2 = reviewSummary.getDisclaimer();
        if (disclaimer2 == null || (dialog2 = disclaimer2.getDialog()) == null || (egdsActionDialog2 = dialog2.getEgdsActionDialog()) == null || (footer = egdsActionDialog2.getFooter()) == null || (listM87943a = footer.m87943a()) == null) {
            dialogButtons$lx_release = null;
        } else {
            LXUtils lXUtils = LXUtils.INSTANCE;
            AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer3 = reviewSummary.getDisclaimer();
            if (disclaimer3 == null || (listM164065c = disclaimer3.m164065c()) == null) {
                arrayList = null;
            } else {
                List<AndroidActivityDetailsActivityReviewsSummaryQuery.DialogAction> list = listM164065c;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    AndroidActivityDetailsActivityReviewsSummaryQuery.OnActivityLinkClickAction onActivityLinkClickAction = ((AndroidActivityDetailsActivityReviewsSummaryQuery.DialogAction) it.next()).getOnActivityLinkClickAction();
                    arrayList.add(onActivityLinkClickAction != null ? onActivityLinkClickAction.getLinkTagUrl() : null);
                }
            }
            dialogButtons$lx_release = lXUtils.toDialogButtons$lx_release(listM87943a, arrayList);
        }
        AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer4 = reviewSummary.getDisclaimer();
        String strValueOf3 = String.valueOf((disclaimer4 == null || (trigger5 = disclaimer4.getTrigger()) == null || (activityLinkDialogTrigger5 = trigger5.getActivityLinkDialogTrigger()) == null) ? null : activityLinkDialogTrigger5.getLabel());
        AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer5 = reviewSummary.getDisclaimer();
        ClientSideAnalytics clientSideAnalytics2 = (disclaimer5 == null || (trigger4 = disclaimer5.getTrigger()) == null || (activityLinkDialogTrigger4 = trigger4.getActivityLinkDialogTrigger()) == null || (analytics2 = activityLinkDialogTrigger4.getAnalytics()) == null) ? null : analytics2.getClientSideAnalytics();
        AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer6 = reviewSummary.getDisclaimer();
        ClientSideAnalytics clientSideAnalytics3 = (disclaimer6 == null || (dialog = disclaimer6.getDialog()) == null || (egdsActionDialog = dialog.getEgdsActionDialog()) == null || (closeAnalytics = egdsActionDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics();
        AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer disclaimer7 = reviewSummary.getDisclaimer();
        if (disclaimer7 == null || (trigger3 = disclaimer7.getTrigger()) == null || (activityLinkDialogTrigger3 = trigger3.getActivityLinkDialogTrigger()) == null || (accessibility = activityLinkDialogTrigger3.getAccessibility()) == null) {
            accessibility = "";
        }
        String str = accessibility;
        AndroidActivityDetailsActivityReviewsSummaryQuery.ReviewCommentsDialog reviewCommentsDialog = reviewSummary.getReviewCommentsDialog();
        String label = (reviewCommentsDialog == null || (trigger2 = reviewCommentsDialog.getTrigger()) == null || (activityLinkDialogTrigger2 = trigger2.getActivityLinkDialogTrigger()) == null) ? null : activityLinkDialogTrigger2.getLabel();
        AndroidActivityDetailsActivityReviewsSummaryQuery.ReviewCommentsDialog reviewCommentsDialog2 = reviewSummary.getReviewCommentsDialog();
        if (reviewCommentsDialog2 != null && (trigger = reviewCommentsDialog2.getTrigger()) != null && (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) != null && (analytics = activityLinkDialogTrigger.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new ActivityNewReviewRatingInfo(id4, strValueOf, strValueOf2, dialogButtons$lx_release, strValueOf3, clientSideAnalytics2, clientSideAnalytics3, str, label, clientSideAnalytics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareAmenitiesSection(List<AndroidActivityDetailsActivityInfoQuery.Feature> features, DistanceIconObject distanceIconObject) {
        ArrayList arrayList;
        List<AndroidActivityDetailsActivityInfoQuery.Feature> list = features;
        if ((list == null || list.isEmpty()) && distanceIconObject == null) {
            return;
        }
        getShowAmenityWidgetStream().onNext(Unit.f159932a);
        LXAmenityWidgetViewModelImpl amenityWidgetViewModel = getAmenityWidgetViewModel();
        if (features != null) {
            List<AndroidActivityDetailsActivityInfoQuery.Feature> list2 = features;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((AndroidActivityDetailsActivityInfoQuery.Feature) it.next()).getActivityIcon());
            }
        } else {
            arrayList = null;
        }
        amenityWidgetViewModel.prepareAmenities(arrayList, distanceIconObject);
    }

    private final CleanlinessAndSafetyPractices prepareCleanlinessDetailSection(AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup detailSection) {
        if (detailSection == null) {
            return null;
        }
        ActivitySectionGroup activitySectionGroup = detailSection.getActivitySectionGroup();
        String heading = activitySectionGroup.getHeading();
        List<ActivitySectionGroup.Section> listM251626d = activitySectionGroup.m251626d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM251626d, 10));
        for (ActivitySectionGroup.Section section : listM251626d) {
            ActivitySectionGroup.HeadingGraphic headingGraphic = section.getHeadingGraphic();
            Icon icon = headingGraphic != null ? headingGraphic.getIcon() : null;
            ActivitySectionGroup.HeadingGraphic headingGraphic2 = section.getHeadingGraphic();
            Mark mark = headingGraphic2 != null ? headingGraphic2.getMark() : null;
            Header header = new Header(section.getHeading(), new HeaderIcon(icon != null ? icon.getId() : mark != null ? mark.getToken() : ""));
            List<ActivitySectionGroup.StructuredItem> listM251639d = section.m251639d();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM251639d, 10));
            Iterator<T> it = listM251639d.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ActivitySectionGroup.StructuredItem) it.next()).getLabel());
            }
            arrayList.add(new CleanlinessSection.DataSection(header, arrayList2));
        }
        List listT1 = CollectionsKt.m123358t1(arrayList);
        listT1.add(new CleanlinessSection.FooterSection(activitySectionGroup.getFooter()));
        return new CleanlinessAndSafetyPractices(heading, listT1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareCleanlinessSummarySection(List<AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup> sections) {
        Object next;
        Object next2;
        String label;
        Icon icon;
        List<AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup> list = sections;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m123810e(cleanlinessSummarySectionId, ((AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup) next).getActivitySectionGroup().getSectionRef())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup detailsSectionGroup = (AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup) next;
        Iterator<T> it4 = list.iterator();
        while (true) {
            if (it4.hasNext()) {
                next2 = it4.next();
                if (Intrinsics.m123810e(cleanlinessDetailSectionId, ((AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup) next2).getActivitySectionGroup().getSectionRef())) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup detailsSectionGroup2 = (AndroidActivityDetailsActivityInfoQuery.DetailsSectionGroup) next2;
        if (detailsSectionGroup == null || detailsSectionGroup.getActivitySectionGroup().m251626d().isEmpty()) {
            return;
        }
        CleanlinessAndSafetyPractices cleanlinessAndSafetyPracticesPrepareCleanlinessDetailSection = prepareCleanlinessDetailSection(detailsSectionGroup2);
        getShowCleanlinessSummaryWidgetStream().onNext(Unit.f159932a);
        ActivitySectionGroup.Section section = detailsSectionGroup.getActivitySectionGroup().m251626d().get(0);
        C78332b<LXCleanlinessSummaryContent> cleanlinessSummaryContent = getCleanlinessSummaryViewModel().getCleanlinessSummaryContent();
        String heading = section.getHeading();
        ActivitySectionGroup.SectionRefLink sectionRefLink = section.getSectionRefLink();
        if (sectionRefLink == null || (label = sectionRefLink.getLabel()) == null) {
            label = "";
        }
        List<ActivitySectionGroup.StructuredItem> listM251639d = section.m251639d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM251639d, 10));
        for (ActivitySectionGroup.StructuredItem structuredItem : listM251639d) {
            NamedDrawableFinder namedDrawableFinder = getLxDependencySource().getNamedDrawableFinder();
            ActivitySectionGroup.Icon_temp icon_temp = structuredItem.getIcon_temp();
            Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName((icon_temp == null || (icon = icon_temp.getIcon()) == null) ? null : icon.getId());
            arrayList.add(new LXCleanlinessSummaryItemContent(iconDrawableIdFromName != null ? iconDrawableIdFromName.intValue() : 0, structuredItem.getLabel()));
        }
        cleanlinessSummaryContent.onNext(new LXCleanlinessSummaryContent(heading, label, CollectionsKt.m123352q1(arrayList), cleanlinessAndSafetyPracticesPrepareCleanlinessDetailSection));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareDateRangeSection(List<AndroidActivityDetailsActivityInfoQuery.Availability> availabilities) {
        if (availabilities.isEmpty()) {
            return;
        }
        getShowDateRangeWidgetStream().onNext(Unit.f159932a);
        getDateRangeWidgetViewModel().getAvailabilityStream().onNext(availabilities);
        getDateRangeWidgetViewModel().getBuildOffersStream().subscribe(getSelectedDateStream());
    }

    private final void prepareExpandableInfoSection(String title, IconWithDescription itemIcon, List<String> infoList, C78332b<Unit> showInfoStream, LXExpandableInfoWidgetViewModel infoSectionViewModel) {
        showInfoStream.onNext(Unit.f159932a);
        infoSectionViewModel.getExpandableInfoStream().onNext(new ExpandableInfo(title, infoList, itemIcon));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<IMedia> prepareGalleryItems(List<AndroidActivityDetailsActivityInfoQuery.Media> mediaList) {
        ArrayList arrayList = new ArrayList();
        for (AndroidActivityDetailsActivityInfoQuery.Media media : mediaList) {
            Image image = media.getImage();
            AndroidActivityDetailsActivityInfoQuery.OnVideo onVideo = getLxDependencySource().getTnLEvaluator().isVariant(TnLMVTValue.LX_ADD_VIDEOS_IN_GALLERY, true) ? media.getOnVideo() : null;
            if (onVideo != null) {
                getInfositeTracking().trackActivityWithVideo();
            }
            VideoGalleryMedia videoGalleryMediaAddMediaToGallery$lx_release = addMediaToGallery$lx_release(image, onVideo);
            if (videoGalleryMediaAddMediaToGallery$lx_release != null) {
                arrayList.add(videoGalleryMediaAddMediaToGallery$lx_release);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareMapSection(AndroidActivityDetailsActivityInfoQuery.Event location, List<LXRedemptionAddress> redemptionLocations) {
        getShowMapWidgetStream().onNext(Unit.f159932a);
        getMapWidgetViewModel().prepareMapSection(location, redemptionLocations);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void preparePointToRemember(AndroidActivityDetailsActivityInfoQuery.PointsToRemember pointToRemember) {
        if (pointToRemember.m215504b().isEmpty()) {
            return;
        }
        String key = pointToRemember.getKey();
        if (Intrinsics.m123810e(key, this.highlights)) {
            prepareActivityInfoSection(pointToRemember.getHeading(), new Content.EnlistedInfo(pointToRemember.m215504b(), null, 2, null), getShowHighlightsStream(), getHighlightsWidgetViewModel());
            return;
        }
        if (Intrinsics.m123810e(key, this.inclusions)) {
            prepareExpandableInfoSection(pointToRemember.getHeading(), new IconWithDescription(C18515R.drawable.icon__check, C16007R.string.included_content_description, C18515R.color.text__positive__text_color), pointToRemember.m215504b(), getShowInclusionsStream(), getInclusionsWidgetViewModel());
        } else if (Intrinsics.m123810e(key, this.exclusions)) {
            prepareExpandableInfoSection(pointToRemember.getHeading(), new IconWithDescription(C18515R.drawable.icon__close, C16007R.string.excluded_content_description, C18515R.color.text__negative__text_color), pointToRemember.m215504b(), getShowExclusionsStream(), getExclusionsWidgetViewModel());
        } else if (Intrinsics.m123810e(key, this.knowBeforeYouBook)) {
            prepareExpandableInfoSection(pointToRemember.getHeading(), new IconWithDescription(0, 0, 0, 7, null), pointToRemember.m215504b(), getShowKnowBeforeBookStream(), getKnowBeforeBookWidgetViewModel());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void preparePriceDisplayInfo(AndroidActivityDetailsActivityInfoQuery.ActivityInfo response) {
        AndroidActivityDetailsActivityInfoQuery.LeadTicketView leadTicketView = response.getOffersSummary().getLeadTicketView();
        LXPriceWidgetViewModel priceWidgetViewModel = getPriceWidgetViewModel();
        String title = response.getPresentation().getTitle();
        AndroidActivityDetailsActivityInfoQuery.Price price = leadTicketView.getTicket().getPrice();
        ActivityPrice activityPrice = price != null ? price.getActivityPrice() : null;
        String label = leadTicketView.getTicket().getLabel();
        List<String> listM215564a = leadTicketView.m215564a();
        AndroidActivityDetailsActivityInfoQuery.LoyaltyPoints loyaltyPoints = response.getLoyaltyPoints();
        priceWidgetViewModel.displayInfo(new PriceDisplayInfo(title, activityPrice, label, listM215564a, loyaltyPoints != null ? loyaltyPoints.getMessage() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXNewReviewWidgetViewModel reviewWidgetViewModel_delegate$lambda$1(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) {
        return new LXNewReviewWidgetViewModel(lXInfositeContentWidgetViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailLinkData toReviewLinkData(AndroidActivityDetailsActivityInfoQuery.ReviewCommentsDialog reviewCommentsDialog) {
        ActivityLinkDialogTrigger activityLinkDialogTrigger = reviewCommentsDialog.getTrigger().getActivityLinkDialogTrigger();
        if (activityLinkDialogTrigger == null) {
            return null;
        }
        String label = activityLinkDialogTrigger.getLabel();
        ActivityLinkDialogTrigger.LinkGraphic linkGraphic = activityLinkDialogTrigger.getLinkGraphic();
        return new DetailLinkData(activityLinkDialogTrigger.getAccessibility(), label, linkGraphic != null ? linkGraphic.getIcon() : null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateActivityInfo(C46469e<AndroidActivityDetailsActivityInfoQuery.Data> response, boolean hasOneKeyToggleStateChanged) {
        AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo;
        AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo2;
        if (!response.m146408a()) {
            AndroidActivityDetailsActivityInfoQuery.Data data = (AndroidActivityDetailsActivityInfoQuery.Data) response.data;
            if (((data == null || (activityInfo2 = data.getActivityInfo()) == null) ? null : activityInfo2.getPresentation()) != null) {
                AndroidActivityDetailsActivityInfoQuery.Data data2 = (AndroidActivityDetailsActivityInfoQuery.Data) response.data;
                if (data2 == null || (activityInfo = data2.getActivityInfo()) == null) {
                    return;
                }
                getOffersWidgetViewModel().setActivityPresentation(activityInfo.getPresentation());
                preparePriceDisplayInfo(activityInfo);
                if (hasOneKeyToggleStateChanged) {
                    return;
                }
                updateOffers$lx_release();
                return;
            }
        }
        handleActivityInfoFetchError(new ApiError(ApiError.Code.INFO_ERROR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateActivityInfoOnOneKeyStateToggle() {
        IGraphQLLXServices graphQLLXServices = getLxDependencySource().getGraphQLLXServices();
        LXInfositeParams lXInfositeParams = this.infositeParams;
        if (lXInfositeParams == null) {
            Intrinsics.m123828w("infositeParams");
            lXInfositeParams = null;
        }
        DisposableExtensionsKt.addTo(graphQLLXServices.activityInfo(lXInfositeParams, this.activityInfoObserverOnOneKeyStateToggle, this.shouldShowDateRange), getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateOffersWithActivityInfo() {
        IGraphQLLXServices graphQLLXServices = getLxDependencySource().getGraphQLLXServices();
        LXInfositeParams lXInfositeParams = this.infositeParams;
        if (lXInfositeParams == null) {
            Intrinsics.m123828w("infositeParams");
            lXInfositeParams = null;
        }
        DisposableExtensionsKt.addTo(graphQLLXServices.activityInfo(lXInfositeParams, this.activityInfoObserver, this.shouldShowDateRange), getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateOneKeyData() {
        LXInfositeParams lXInfositeParams = null;
        if (TnLEvaluator.DefaultImpls.isVariant$default(getLxDependencySource().getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            LXOneKeyLoyaltyDataSource oneKeyDataSource = getLxDependencySource().getOneKeyDataSource();
            zl2 zl2Var = zl2.f207715k;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            LXInfositeParams lXInfositeParams2 = this.infositeParams;
            if (lXInfositeParams2 == null) {
                Intrinsics.m123828w("infositeParams");
            } else {
                lXInfositeParams = lXInfositeParams2;
            }
            InterfaceC83962c interfaceC83962cSubscribe = oneKeyDataSource.oneKeyBanner(zl2Var, companion.m146518b(Boolean.valueOf(lXInfositeParams.getShopWithPoints()))).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.lx.infosite.viewmodel.g
                @Override // zs3.InterfaceC88511a
                public final void run() throws InterruptedException {
                    LXInfositeContentWidgetViewModelImpl.updateOneKeyData$lambda$17(this.f53257d);
                }
            }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.updateOneKeyData.2

                /* compiled from: LXInfositeContentWidgetViewModelImpl.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$updateOneKeyData$2$1", m123675f = "LXInfositeContentWidgetViewModelImpl.kt", m123676l = {512}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$updateOneKeyData$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> $it;
                    int label;
                    final /* synthetic */ LXInfositeContentWidgetViewModelImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl, AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863d, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = lXInfositeContentWidgetViewModelImpl;
                        this.$it = abstractC76863d;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$it, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.label;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyBannerState = this.this$0.getOneKeyBannerState();
                            AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863d = this.$it;
                            Intrinsics.m123812g(abstractC76863d);
                            this.label = 1;
                            if (oneKeyBannerState.emit(abstractC76863d, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                @Override // zs3.InterfaceC88517g
                public final void accept(AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> it) throws InterruptedException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    C84082j.m264621b(null, new AnonymousClass1(LXInfositeContentWidgetViewModelImpl.this, it, null), 1, null);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
            InterfaceC83962c interfaceC83962cSubscribe2 = getLxDependencySource().getOneKeyDataSource().oneKeyMessagingCard(zl2Var).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.lx.infosite.viewmodel.h
                @Override // zs3.InterfaceC88511a
                public final void run() throws InterruptedException {
                    LXInfositeContentWidgetViewModelImpl.updateOneKeyData$lambda$18(this.f53258d);
                }
            }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl.updateOneKeyData.4

                /* compiled from: LXInfositeContentWidgetViewModelImpl.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$updateOneKeyData$4$1", m123675f = "LXInfositeContentWidgetViewModelImpl.kt", m123676l = {529}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.lx.infosite.viewmodel.LXInfositeContentWidgetViewModelImpl$updateOneKeyData$4$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> $it;
                    int label;
                    final /* synthetic */ LXInfositeContentWidgetViewModelImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl, AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> abstractC76863d, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = lXInfositeContentWidgetViewModelImpl;
                        this.$it = abstractC76863d;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$it, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.label;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> oneKeyMessagingCardState = this.this$0.getOneKeyMessagingCardState();
                            AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> abstractC76863d = this.$it;
                            Intrinsics.m123812g(abstractC76863d);
                            this.label = 1;
                            if (oneKeyMessagingCardState.emit(abstractC76863d, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                @Override // zs3.InterfaceC88517g
                public final void accept(AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> it) throws InterruptedException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    C84082j.m264621b(null, new AnonymousClass1(LXInfositeContentWidgetViewModelImpl.this, it, null), 1, null);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateOneKeyData$lambda$17(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) throws InterruptedException {
        if (lXInfositeContentWidgetViewModelImpl.getOneKeyBannerState().getValue() instanceof AbstractC76863d.Loading) {
            C84082j.m264621b(null, new LXInfositeContentWidgetViewModelImpl$updateOneKeyData$1$1(lXInfositeContentWidgetViewModelImpl, null), 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateOneKeyData$lambda$18(LXInfositeContentWidgetViewModelImpl lXInfositeContentWidgetViewModelImpl) throws InterruptedException {
        if (lXInfositeContentWidgetViewModelImpl.getOneKeyMessagingCardState().getValue() instanceof AbstractC76863d.Loading) {
            C84082j.m264621b(null, new LXInfositeContentWidgetViewModelImpl$updateOneKeyData$3$1(lXInfositeContentWidgetViewModelImpl, null), 1, null);
        }
    }

    private final void updateSearchParams() {
        if (getLxDependencySource().getLxState().searchParams != null) {
            LXState lxState = getLxDependencySource().getLxState();
            LxSearchParams searchParams = getLxDependencySource().getLxState().searchParams;
            Intrinsics.checkNotNullExpressionValue(searchParams, "searchParams");
            LxSearchParams.Builder builder = new LxSearchParams.Builder(searchParams);
            LXInfositeParams lXInfositeParams = this.infositeParams;
            if (lXInfositeParams == null) {
                Intrinsics.m123828w("infositeParams");
                lXInfositeParams = null;
            }
            lxState.searchParams = builder.hasShopWithPoints(lXInfositeParams.getShopWithPoints()).build();
        }
    }

    public final VideoGalleryMedia addMediaToGallery$lx_release(Image image, final AndroidActivityDetailsActivityInfoQuery.OnVideo video) {
        AndroidActivityDetailsActivityInfoQuery.Thumbnail thumbnail;
        AndroidActivityDetailsActivityInfoQuery.VideoUrl videoUrl;
        String strM120543g;
        if (image == null && video == null) {
            return null;
        }
        return new VideoGalleryMedia((image == null || (strM120543g = image.m120543g()) == null) ? null : C41062e.m123518e(strM120543g), image != null ? image.m120541e() : null, 0, false, (video == null || (videoUrl = video.getVideoUrl()) == null) ? null : videoUrl.getUri(), (video == null || (thumbnail = video.getThumbnail()) == null) ? null : thumbnail.toString(), video != null ? video.getDescription() : null, new View.OnTouchListener() { // from class: com.expedia.lx.infosite.viewmodel.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LXInfositeContentWidgetViewModelImpl.addMediaToGallery$lambda$33(video, this, view, motionEvent);
            }
        }, 12, null);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public InterfaceC83962c applyOfferFilters(@NotNull String offerId, @NotNull ActivityOfferFilterInput offerFilterInput, @NotNull LXInfositeParams infositeParams, @NotNull InterfaceC80856x<LazyOffersState> observer) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerFilterInput, "offerFilterInput");
        Intrinsics.checkNotNullParameter(infositeParams, "infositeParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        return getLxDependencySource().getGraphQLLXServices().activityOfferDetail(offerId, offerFilterInput, infositeParams, observer);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public void cleanUp() {
        LXInfositeContentWidgetViewModel.DefaultImpls.cleanUp(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXActivityInfoWidgetViewModel getAboutActivityWidgetViewModel() {
        return (LXActivityInfoWidgetViewModel) this.aboutActivityWidgetViewModel.getValue();
    }

    @NotNull
    public final AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> getActivityInfoObserver() {
        return this.activityInfoObserver;
    }

    @NotNull
    public final AbstractC35179c<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> getActivityInfoObserverOnOneKeyStateToggle() {
        return this.activityInfoObserverOnOneKeyStateToggle;
    }

    @NotNull
    public final C78332b<AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews> getBexActivityDetailReviewsStream() {
        return this.bexActivityDetailReviewsStream;
    }

    @NotNull
    public final C78332b<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> getBexActivityDetailsStream() {
        return this.bexActivityDetailsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXCleanlinessSummaryVM getCleanlinessSummaryViewModel() {
        return (LXCleanlinessSummaryVM) this.cleanlinessSummaryViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Integer> getCurrentGalleryItemPositionStream() {
        return this.currentGalleryItemPositionStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink> getDirectFeedbackCallToActionStream() {
        return this.directFeedbackCallToActionStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXDiscountWidgetViewModel getDiscountWidgetViewModel() {
        return (LXDiscountWidgetViewModel) this.discountWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78331a<Point> getDisplaySizeStream() {
        return this.displaySizeStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXExpandableInfoWidgetViewModel getExclusionsWidgetViewModel() {
        return (LXExpandableInfoWidgetViewModel) this.exclusionsWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<List<IMedia>> getGalleryMediaStream() {
        return this.galleryMediaStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<UDSBannerWidgetViewModel> getHeaderBannerViewModelStream() {
        return this.headerBannerViewModelStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getHideLoadingStream() {
        return this.hideLoadingStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<LXBadgeRating> getHighlightedReviewsStream() {
        return this.highlightedReviewsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXActivityInfoWidgetViewModel getHighlightsWidgetViewModel() {
        return (LXActivityInfoWidgetViewModel) this.highlightsWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXExpandableInfoWidgetViewModel getInclusionsWidgetViewModel() {
        return (LXExpandableInfoWidgetViewModel) this.inclusionsWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXInfositeTrackingSource getInfositeTracking() {
        return this.infositeTracking;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXExpandableInfoWidgetViewModel getKnowBeforeBookWidgetViewModel() {
        return (LXExpandableInfoWidgetViewModel) this.knowBeforeBookWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXDetailManager getLxDetailsManager() {
        return (LXDetailManager) this.lxDetailsManager.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getMapClickedStream() {
        return this.mapClickedStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public OffersComponentRecyclerViewAdapterViewModel getOffersComponentRecyclerViewAdapterViewModel() {
        return (OffersComponentRecyclerViewAdapterViewModel) this.offersComponentRecyclerViewAdapterViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public void getOffersList(@NotNull LXInfositeParams infositeParams) {
        Intrinsics.checkNotNullParameter(infositeParams, "infositeParams");
        ArrayList arrayList = new ArrayList();
        if (infositeParams.getShopWithPoints()) {
            arrayList.add(EnumC47699f1.f190765h);
        }
        getLxDependencySource().getGraphQLLXServices().activityOffersComponent(infositeParams, this.offersListObserver);
    }

    @NotNull
    public final AbstractC35179c<C46469e<AndroidActivityDetailsActivityOffersComponentQuery.Data>> getOffersListObserver() {
        return this.offersListObserver;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public UISPrimePageIdentity getPageIdentity() {
        return new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.DETAILS.getValue(), UISConstants.UISPrimeProductType.ACTIVITY.getValue(), PageUsableDataConstants.LX_INFOSITE_INFORMATION);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getPageLoadStartStream() {
        return this.pageLoadStartStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public PageUsableData getPageUsableData() {
        return this.pageUsableData;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<String> getPrepareCreateTripResponseStream() {
        return this.prepareCreateTripResponseStream;
    }

    @NotNull
    public final C78332b<InlineNotification> getProhibitionMessagingStream() {
        return this.prohibitionMessagingStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getScrollToOffersStream() {
        return this.scrollToOffersStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<LXInfositeParcelableParams> getSearchParamStream() {
        return this.searchParamStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<LocalDate> getSelectedDateStream() {
        return this.selectedDateStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Integer> getSharedUIOffersComponentErrorStream() {
        return this.sharedUIOffersComponentErrorStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<LXInfositeParams> getSharedUIOffersComponentParamsStream() {
        return this.sharedUIOffersComponentParamsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowAboutActivityStream() {
        return this.showAboutActivityStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowAmenityWidgetStream() {
        return this.showAmenityWidgetStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowCleanlinessSummaryWidgetStream() {
        return this.showCleanlinessSummaryWidgetStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowDateRangeWidgetStream() {
        return this.showDateRangeWidgetStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowExclusionsStream() {
        return this.showExclusionsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowHighlightsStream() {
        return this.showHighlightsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowInclusionsStream() {
        return this.showInclusionsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowKnowBeforeBookStream() {
        return this.showKnowBeforeBookStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Boolean> getShowLoadingStream() {
        return this.showLoadingStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Unit> getShowMapWidgetStream() {
        return this.showMapWidgetStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<LXInfositeParams> getShowReviewWidgetStream() {
        return this.showReviewWidgetStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Boolean> getStickySelectTicketVisibilityStream() {
        return this.stickySelectTicketVisibilityStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public StringSource getStringSource() {
        return this.stringSource;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78332b<Boolean> getSwpParamsUpdate() {
        return this.swpParamsUpdate;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public TripsNavigationEventProducer getTripsNavigationEventProducer() {
        return this.tripsNavigationEventProducer;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    public final void handleError(int displayErrorMsg) {
        getSharedUIOffersComponentErrorStream().onNext(Integer.valueOf(displayErrorMsg));
    }

    public final void handleRetrofitError(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        handleError(new ApiError().getApiError(throwable).getErrorCode() == ApiError.Code.NO_INTERNET ? C10001R.string.error_no_internet : C16007R.string.lx_error_details);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public C78331a<Boolean> isOneKeyEnabled() {
        return this.isOneKeyEnabled;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public void setScrollToOffersStream(@NotNull C78332b<Unit> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.scrollToOffersStream = c78332b;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public boolean shouldShowFastTrackReviewOverviewEGTnL() {
        return LXInfositeContentWidgetViewModel.DefaultImpls.shouldShowFastTrackReviewOverviewEGTnL(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public boolean shouldShowHighlightedReviewsEGTNL() {
        return LXInfositeContentWidgetViewModel.DefaultImpls.shouldShowHighlightedReviewsEGTNL(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public boolean shouldShowRecommendationCarousalEGTnL() {
        return LXInfositeContentWidgetViewModel.DefaultImpls.shouldShowRecommendationCarousalEGTnL(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public void trackLXGalleryImageScroll(int i14) {
        LXInfositeContentWidgetViewModel.DefaultImpls.trackLXGalleryImageScroll(this, i14);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    public void trackLinkLXGalleryOpenImage() {
        LXInfositeContentWidgetViewModel.DefaultImpls.trackLinkLXGalleryOpenImage(this);
    }

    public final void updateOffers$lx_release() {
        updateSearchParams();
        C78332b<LXInfositeParams> sharedUIOffersComponentParamsStream = getSharedUIOffersComponentParamsStream();
        LXInfositeParams lXInfositeParams = this.infositeParams;
        if (lXInfositeParams == null) {
            Intrinsics.m123828w("infositeParams");
            lXInfositeParams = null;
        }
        sharedUIOffersComponentParamsStream.onNext(lXInfositeParams);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXAmenityWidgetViewModelImpl getAmenityWidgetViewModel() {
        return (LXAmenityWidgetViewModelImpl) this.amenityWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXDateRangeWidgetViewModelImpl getDateRangeWidgetViewModel() {
        return (LXDateRangeWidgetViewModelImpl) this.dateRangeWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXMapContainerViewModelImpl getMapWidgetViewModel() {
        return (LXMapContainerViewModelImpl) this.mapWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXOfferWidgetViewModelImpl getOffersWidgetViewModel() {
        return (LXOfferWidgetViewModelImpl) this.offersWidgetViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> getOneKeyBannerState() {
        return this.oneKeyBannerState;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> getOneKeyMessagingCardState() {
        return this.oneKeyMessagingCardState;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXPriceWidgetViewModel getPriceWidgetViewModel() {
        return this.priceWidgetViewModel;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositeContentWidgetViewModel
    @NotNull
    public LXNewReviewWidgetViewModel getReviewWidgetViewModel() {
        return (LXNewReviewWidgetViewModel) this.reviewWidgetViewModel.getValue();
    }

    private final void prepareActivityInfoSection(String title, Content content, C78332b<Unit> showInfoStream, LXActivityInfoWidgetViewModel infoSectionViewModel) {
        showInfoStream.onNext(Unit.f159932a);
        infoSectionViewModel.getActivityInfoStream().onNext(new ActivityContent(title, content, 3, getStringSource().fetch(C16007R.string.button_see_all)));
    }
}
