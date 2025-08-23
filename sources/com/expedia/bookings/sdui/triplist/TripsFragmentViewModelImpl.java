package com.expedia.bookings.sdui.triplist;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.view.AbstractC4088e0;
import androidx.view.C4083c1;
import androidx.view.C4089e1;
import androidx.view.C4097h0;
import androidx.view.C4103j0;
import androidx.view.C4117m;
import au3.C5427b;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.tracking.InAppReviewTracking;
import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.sdui.SDUIPageLoadTracking;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.SDUITripsSideEffect;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsAddToCalendarEventAttributes;
import com.expedia.bookings.data.sdui.trips.SDUITripsChangeSaveItemState;
import com.expedia.bookings.data.sdui.trips.SDUITripsResponseStatus;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.tripstore.data.CreateTripAppReviewState;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expedia.bookings.sdui.TripsViewItems;
import com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandler;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionObserver;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerDismissObserver;
import com.expedia.bookings.sdui.bottomSheet.TripsInviteActionHandler;
import com.expedia.bookings.sdui.dialog.TripsCancellationAction;
import com.expedia.bookings.sdui.dialog.TripsDialogActionHandler;
import com.expedia.bookings.sdui.dialog.TripsDialogButtonAction;
import com.expedia.bookings.sdui.dialog.TripsDialogDismissObserver;
import com.expedia.bookings.sdui.loader.TripsLoaderDialogDismissObserver;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingBreakfastUpgradeAction;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingRedirectionAction;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingUpgradesAction;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingUpgradesActionObserver;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.repo.TripsViewItemsProvider;
import com.expedia.bookings.sdui.signal.TripsSignalObservable;
import com.expedia.bookings.sdui.signal.TripsSignalProcessor;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.performance.TripsPerformanceTracker;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import hz2.C33416e;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C33745n0;
import kotlin.C33747p;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.SignalEvent;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.zy4;
import org.jetbrains.annotations.NotNull;
import p717wv.PrepareChangeCheckoutMutation;
import tv2.C74243i0;
import tv2.C74245j0;
import vj0.InterfaceC77835d;
import vx3.C78546a;
import x43.InterfaceViewOnClickListenerC81572k;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: TripsFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b4\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0082\u0003B±\u0002\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u0018\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020LH\u0082@¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020N2\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ\u001f\u0010X\u001a\u00020N2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020QH\u0002¢\u0006\u0004\bX\u0010YJ#\u0010]\u001a\u00020N2\u0006\u0010M\u001a\u00020Z2\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010a\u001a\u00020N2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020N2\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020N2\u0006\u0010g\u001a\u00020ZH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u0004\u0018\u00010Q2\u0006\u0010j\u001a\u00020QH\u0002¢\u0006\u0004\bk\u0010lJ\u001d\u0010p\u001a\u00020N2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020n0mH\u0002¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020NH\u0002¢\u0006\u0004\br\u0010sJ%\u0010w\u001a\u00020v2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020t0[2\u0006\u0010u\u001a\u00020QH\u0002¢\u0006\u0004\bw\u0010xJ\u001d\u0010y\u001a\u00020c2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020t0[H\u0002¢\u0006\u0004\by\u0010zJ \u0010\u007f\u001a\u00020N2\u0006\u0010|\u001a\u00020{2\u0006\u0010~\u001a\u00020}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J&\u0010\u0083\u0001\u001a\u00020c2\u0012\u0010\u0082\u0001\u001a\r\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0081\u00010mH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0011\u0010\u0085\u0001\u001a\u00020NH\u0002¢\u0006\u0005\b\u0085\u0001\u0010sJ'\u0010\u0087\u0001\u001a\u00020N2\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[2\u0007\u0010\u0086\u0001\u001a\u00020cH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J(\u0010\u008b\u0001\u001a\u00020N2\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008d\u0001\u001a\u00020N2\u0006\u0010`\u001a\u00020_H\u0082@¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0013\u0010\u008f\u0001\u001a\u00020NH\u0082@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001e\u0010\u0091\u0001\u001a\u00020N2\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0013\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001c\u0010\u0098\u0001\u001a\u00020N2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020NH\u0002¢\u0006\u0005\b\u009a\u0001\u0010sJ\u001c\u0010\u009b\u0001\u001a\u00020N2\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[¢\u0006\u0006\b\u009b\u0001\u0010\u0092\u0001J\u0019\u0010\u009d\u0001\u001a\u00020N2\u0007\u0010M\u001a\u00030\u009c\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J$\u0010¡\u0001\u001a\u00020N2\b\u0010 \u0001\u001a\u00030\u009f\u00012\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001a\u0010¤\u0001\u001a\u00020N2\u0007\u0010£\u0001\u001a\u00020cH\u0016¢\u0006\u0005\b¤\u0001\u0010fJ*\u0010§\u0001\u001a\u00020N2\f\u0010¥\u0001\u001a\u0007\u0012\u0002\b\u00030\u0081\u00012\b\u0010¦\u0001\u001a\u00030\u0093\u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J&\u0010«\u0001\u001a\u00020N2\b\u0010©\u0001\u001a\u00030\u0093\u00012\b\u0010ª\u0001\u001a\u00030\u0093\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J(\u0010°\u0001\u001a\u00020N2\b\u0010\u00ad\u0001\u001a\u00030\u0093\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010®\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J!\u0010³\u0001\u001a\u00020N2\u000e\u0010²\u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010mH\u0016¢\u0006\u0005\b³\u0001\u0010qJ\u0011\u0010´\u0001\u001a\u00020NH\u0016¢\u0006\u0005\b´\u0001\u0010sJ\u0011\u0010µ\u0001\u001a\u00020NH\u0016¢\u0006\u0005\bµ\u0001\u0010sJ\u0011\u0010¶\u0001\u001a\u00020NH\u0017¢\u0006\u0005\b¶\u0001\u0010sJ&\u0010¹\u0001\u001a\u00020N2\b\u0010¸\u0001\u001a\u00030·\u00012\n\u0010\\\u001a\u0006\u0012\u0002\b\u00030[¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001c\u0010½\u0001\u001a\u00020N2\b\u0010¼\u0001\u001a\u00030»\u0001H\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0011\u0010¿\u0001\u001a\u00020NH\u0016¢\u0006\u0005\b¿\u0001\u0010sJ\u001a\u0010Á\u0001\u001a\u00020N2\u0007\u0010À\u0001\u001a\u00020cH\u0016¢\u0006\u0005\bÁ\u0001\u0010fJ\u0011\u0010Â\u0001\u001a\u00020NH\u0016¢\u0006\u0005\bÂ\u0001\u0010sJ>\u0010Ç\u0001\u001a\u00020N2\u0007\u0010Ã\u0001\u001a\u00020Q2\u0007\u0010Ä\u0001\u001a\u00020Q2\u000f\u0010Å\u0001\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010m2\u0007\u0010Æ\u0001\u001a\u00020cH\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010É\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ê\u0001R\u0015\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010Ê\u0001R\u0015\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Ê\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Ë\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010Ì\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010Í\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010Î\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010Ï\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010Ð\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010Ñ\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010Ò\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010Ó\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010Ô\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010Õ\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010Ö\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010×\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010Ø\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010Ù\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010Ú\u0001R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010Û\u0001R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010Ü\u0001R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010Ý\u0001R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010Þ\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010ß\u0001R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010à\u0001R\u0015\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010á\u0001R\u0015\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010â\u0001R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010ã\u0001R\u0015\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010ä\u0001R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010å\u0001R\u0015\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010æ\u0001R\u0015\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010ç\u0001R\u0015\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010è\u0001R\u0017\u0010é\u0001\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0017\u0010ë\u0001\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ê\u0001R\u0019\u0010ì\u0001\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0019\u0010î\u0001\u001a\u00020}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001f\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010ñ\u0001R\"\u0010\\\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0[0ò\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\\\u0010ó\u0001R \u0010ô\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010t0ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010ó\u0001R%\u0010÷\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020{0ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001e\u0010ù\u0001\u001a\t\u0012\u0004\u0012\u00020}0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ø\u0001R&\u0010ú\u0001\u001a\t\u0012\u0004\u0012\u00020}0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bú\u0001\u0010ó\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R!\u0010ý\u0001\u001a\n\u0012\u0004\u0012\u00020n\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R)\u0010\u0080\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ÿ\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010ó\u0001\u001a\u0006\b\u0081\u0002\u0010ü\u0001R\u001e\u0010\u0083\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u0082\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R&\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u0085\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001f\u0010\u008c\u0002\u001a\n\u0012\u0005\u0012\u00030\u008b\u00020\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u001e\u0010\u008f\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R&\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u0091\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R'\u0010`\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0096\u00020ò\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b`\u0010ó\u0001\u001a\u0006\b\u0097\u0002\u0010ü\u0001R)\u0010\u0098\u0002\u001a\u0014\u0012\u000f\u0012\r\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0081\u00010m0ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010ó\u0001R)\u0010\u0099\u0002\u001a\u0014\u0012\u000f\u0012\r\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0081\u00010m0ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0002\u0010ñ\u0001R1\u0010\u009a\u0002\u001a\u0014\u0012\u000f\u0012\r\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0081\u00010m0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010ó\u0001\u001a\u0006\b\u009b\u0002\u0010ü\u0001R\u001e\u0010\u009c\u0002\u001a\t\u0012\u0004\u0012\u00020c0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010ø\u0001R&\u0010\u009d\u0002\u001a\t\u0012\u0004\u0012\u00020c0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010ó\u0001\u001a\u0006\b\u009d\u0002\u0010ü\u0001R/\u0010\u009f\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u00020m0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010ó\u0001\u001a\u0006\b \u0002\u0010ü\u0001R&\u0010¡\u0002\u001a\t\u0012\u0004\u0012\u00020c0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0002\u0010ó\u0001\u001a\u0006\b¢\u0002\u0010ü\u0001R\u001e\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020c0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0002\u0010ø\u0001R&\u0010¤\u0002\u001a\t\u0012\u0004\u0012\u00020c0õ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¤\u0002\u0010ø\u0001\u001a\u0006\b¥\u0002\u0010¦\u0002R\u001e\u0010§\u0002\u001a\t\u0012\u0004\u0012\u00020c0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010ø\u0001R&\u0010¨\u0002\u001a\t\u0012\u0004\u0012\u00020c0õ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¨\u0002\u0010ø\u0001\u001a\u0006\b©\u0002\u0010¦\u0002R\u001e\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020Q0ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010ó\u0001R&\u0010«\u0002\u001a\t\u0012\u0004\u0012\u00020v0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b«\u0002\u0010ó\u0001\u001a\u0006\b¬\u0002\u0010ü\u0001R'\u0010®\u0002\u001a\u0012\u0012\r\u0012\u000b \u00ad\u0002*\u0004\u0018\u00010c0c0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0002\u0010ø\u0001R&\u0010¯\u0002\u001a\t\u0012\u0004\u0012\u00020c0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¯\u0002\u0010ó\u0001\u001a\u0006\b°\u0002\u0010ü\u0001R%\u0010±\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020c0ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010ø\u0001R-\u0010²\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020c0ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b²\u0002\u0010ó\u0001\u001a\u0006\b³\u0002\u0010ü\u0001R\u001f\u0010´\u0002\u001a\n\u0012\u0005\u0012\u00030\u0093\u00010\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010\u008d\u0002R'\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030\u0093\u00010µ\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¶\u0002\u0010·\u0002\u001a\u0006\b¸\u0002\u0010¹\u0002R\u001f\u0010º\u0002\u001a\n\u0012\u0005\u0012\u00030\u0096\u00020\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0002\u0010\u008d\u0002R'\u0010»\u0002\u001a\n\u0012\u0005\u0012\u00030\u0096\u00020\u008a\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b»\u0002\u0010\u008d\u0002\u001a\u0006\b¼\u0002\u0010½\u0002R%\u0010¾\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010ø\u0001R-\u0010¿\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0002\u0010ó\u0001\u001a\u0006\bÀ\u0002\u0010ü\u0001R%\u0010Á\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0002\u0010ø\u0001R-\u0010Â\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020N0ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÂ\u0002\u0010ó\u0001\u001a\u0006\bÃ\u0002\u0010ü\u0001R&\u0010Ä\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0093\u00010ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0002\u0010ø\u0001R.\u0010Å\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0093\u00010ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÅ\u0002\u0010ó\u0001\u001a\u0006\bÆ\u0002\u0010ü\u0001R%\u0010Ç\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Z0ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010ø\u0001R-\u0010\u009d\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Z0ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010ó\u0001\u001a\u0006\bÈ\u0002\u0010ü\u0001R%\u0010É\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Z0ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0002\u0010ø\u0001R-\u0010Ê\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Z0ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÊ\u0002\u0010ó\u0001\u001a\u0006\bË\u0002\u0010ü\u0001R&\u0010Ì\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0093\u00010ö\u00010õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010ø\u0001R.\u0010Í\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0093\u00010ö\u00010ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÍ\u0002\u0010ó\u0001\u001a\u0006\bÎ\u0002\u0010ü\u0001R!\u0010Ð\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ï\u00020õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0002\u0010ø\u0001R)\u0010Ñ\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ï\u00020ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÑ\u0002\u0010ó\u0001\u001a\u0006\bÒ\u0002\u0010ü\u0001R\u001e\u0010Ó\u0002\u001a\t\u0012\u0004\u0012\u00020Q0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0002\u0010ø\u0001R&\u0010Ô\u0002\u001a\t\u0012\u0004\u0012\u00020Q0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÔ\u0002\u0010ó\u0001\u001a\u0006\bÕ\u0002\u0010ü\u0001R*\u0010Ö\u0002\u001a\u0004\u0018\u00010Q8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÖ\u0002\u0010ê\u0001\u001a\u0006\b×\u0002\u0010Ø\u0002\"\u0005\bÙ\u0002\u0010TR(\u0010Ú\u0002\u001a\u00020Q8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÚ\u0002\u0010ê\u0001\u001a\u0006\bÛ\u0002\u0010Ø\u0002\"\u0005\bÜ\u0002\u0010TR\u001e\u0010Ý\u0002\u001a\t\u0012\u0004\u0012\u00020n0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0002\u0010\u008d\u0002R&\u0010Þ\u0002\u001a\t\u0012\u0004\u0012\u00020n0µ\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÞ\u0002\u0010·\u0002\u001a\u0006\bß\u0002\u0010¹\u0002R\u001e\u0010à\u0002\u001a\t\u0012\u0004\u0012\u00020c0õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0002\u0010ø\u0001R&\u0010á\u0002\u001a\t\u0012\u0004\u0012\u00020c0ò\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bá\u0002\u0010ó\u0001\u001a\u0006\bâ\u0002\u0010ü\u0001R\u001e\u0010ã\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0002\u0010\u008d\u0002R&\u0010ä\u0002\u001a\t\u0012\u0004\u0012\u00020c0µ\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bä\u0002\u0010·\u0002\u001a\u0006\bå\u0002\u0010¹\u0002R\u001f\u0010æ\u0002\u001a\u00020c8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bæ\u0002\u0010í\u0001\u001a\u0006\bæ\u0002\u0010ç\u0002R\u001f\u0010ê\u0002\u001a\n\u0012\u0005\u0012\u00030é\u00020è\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0002\u0010ë\u0002R\u0019\u0010ì\u0002\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010í\u0001R\u0019\u0010í\u0002\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0002\u0010í\u0001R\u0019\u0010î\u0002\u001a\u00020}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010ï\u0001R\u001c\u0010ð\u0002\u001a\u0005\u0018\u00010ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u001c\u0010ò\u0002\u001a\u0005\u0018\u00010ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0002\u0010ñ\u0002R!\u0010ø\u0002\u001a\u00030ó\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bô\u0002\u0010õ\u0002\u001a\u0006\bö\u0002\u0010÷\u0002R\u001f\u0010ú\u0002\u001a\n\u0012\u0005\u0012\u00030\u008b\u00020µ\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0002\u0010¹\u0002R\u001e\u0010û\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u0091\u00028\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bû\u0002\u0010\u0095\u0002R\u001e\u0010ý\u0002\u001a\t\u0012\u0004\u0012\u00020N0µ\u00028\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bü\u0002\u0010¹\u0002R\u001e\u0010ÿ\u0002\u001a\t\u0012\u0004\u0012\u00020N0µ\u00028\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bþ\u0002\u0010¹\u0002R\u001e\u0010\u0081\u0003\u001a\t\u0012\u0004\u0012\u00020N0µ\u00028\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010¹\u0002¨\u0006\u0083\u0003"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Lcom/expedia/bookings/sdui/repo/TripsViewItemsProvider;", "tripsViewItemsProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "networkStatusProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lxs3/b;", "compositeDisposable", "dialogSubscriptions", "signalDisposables", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "tabLayoutEventProducer", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;", "tripsDrawerDismissObserver", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;", "tripsDrawerActionHandler", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;", "tripsDrawerActionObserver", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;", "tripsDialogActionHandler", "Lcom/expedia/bookings/sdui/dialog/TripsDialogDismissObserver;", "tripsDialogDismissObserver", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "tripsSnackbarViewModelFactory", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "tripsActionFactory", "Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogDismissObserver;", "tripsLoaderDialogDismissObserver", "Lcom/expedia/bookings/services/NonFatalLogger;", "exceptionLogger", "Lcom/expedia/bookings/sdui/signal/TripsSignalObservable;", "tripsSignalObservable", "Lcom/expedia/bookings/sdui/signal/TripsSignalProcessor;", "tripsSignalProcessor", "Lcom/expedia/bookings/sdui/triplist/TripBoardAppReviewFeatureChecker;", "tripBoardAppReviewFeatureChecker", "Lcom/expedia/bookings/androidcommon/tracking/InAppReviewTracking;", "inAppReviewTracking", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "tripsClickStreamTracking", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/sdui/bottomSheet/TripsAddToWalletActionHandler;", "tripsAddToWallerActionHandler", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionObserver;", "lodgingUpgradesActionObserver", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "tripsRepo", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "Lcom/expedia/performance/TripsPerformanceTracker;", "performanceTracker", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "Lcom/expedia/bookings/sdui/bottomSheet/TripsInviteActionHandler;", "tripsInviteActionHandler", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "wishlistRouter", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "offlineNetworkUtil", "<init>", "(Lcom/expedia/bookings/sdui/repo/TripsViewItemsProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lxs3/b;Lxs3/b;Lxs3/b;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;Lcom/expedia/bookings/sdui/dialog/TripsDialogDismissObserver;Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogDismissObserver;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/sdui/signal/TripsSignalObservable;Lcom/expedia/bookings/sdui/signal/TripsSignalProcessor;Lcom/expedia/bookings/sdui/triplist/TripBoardAppReviewFeatureChecker;Lcom/expedia/bookings/androidcommon/tracking/InAppReviewTracking;Landroid/content/SharedPreferences;Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/sdui/bottomSheet/TripsAddToWalletActionHandler;Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionObserver;Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/performance/TripsPerformanceTracker;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/analytics/tracking/GrowthTracking;Lcom/expedia/bookings/sdui/bottomSheet/TripsInviteActionHandler;Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;Lcom/expedia/offline/util/OfflineNetworkUtil;)V", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingBreakfastUpgradeAction;", "action", "", "upgradeBreakfast", "(Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingBreakfastUpgradeAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", TextNodeElement.JSON_PROPERTY_TEXT, "showInfoSnackbar", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "url", "handleRedirectToWeb", "(Landroid/view/View;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "result", "handleActionResult", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "toast", "showSnackbar", "(Lcom/expedia/bookings/data/sdui/SDUIToast;)V", "", "fromSwipeUp", "observeForErrorSnackbar", "(Z)V", "it", "handleTripsDrawerAction", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "refId", "parseLobInfo", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;", "entries", "handleCalendarEvent", "(Ljava/util/List;)V", "handleLodgingUpgrades", "()V", "Lcom/expedia/bookings/sdui/TripsViewItems;", "title", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "updateError", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Ljava/lang/String;)Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "updateDisplayLoading", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Z", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "analytics", "", "tabSelectedTime", "performPageLoadAnalytics", "(Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;J)V", "Lj23/d;", "items", "areItemsEmpty", "(Ljava/util/List;)Z", "showOfflineError", "refreshOnNullResponse", "handleMutationResponse", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Z)V", "Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModelImpl$LoadingType;", "loadingType", "handleLoadingState", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModelImpl$LoadingType;)V", "showToast", "(Lcom/expedia/bookings/data/sdui/SDUIToast;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleResponseError", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAppReviewDialog", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "", "getAppReviewStoredPrefs", "()I", "Lcom/expedia/bookings/itin/tripstore/data/CreateTripAppReviewState;", "prefValue", "updateAppReviewPrefs", "(Lcom/expedia/bookings/itin/tripstore/data/CreateTripAppReviewState;)V", "updateSharedPreferencesForShowingInAppReviewPrompt", "updatePriceAlertStatus", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "refresh", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Z)V", "inAModalActivity", "setIsInAModalActivity", "item", "position", "onBind", "(Lj23/d;I)V", "scrollY", "oldScrollY", "onScrollChanged", "(II)V", "viewId", "", "tag", "logTag", "(ILjava/lang/Object;)V", "stack", "handleDeepLinkStack", "onViewCreated", "onDestroyView", "onCleared", "Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "sideEffect", "handleSideEffect", "(Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "", "exception", "logNonFatalError", "(Ljava/lang/Throwable;)V", "inAppReviewTrackingTripBoardCreationImpression", "status", "setToolbarTitleState", "trackInviteToYourTripError", "tripViewId", "tripItemId", "segments", "isItemDetailsAndExperimentIsEnable", "consultBookingStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lxs3/b;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogDismissObserver;", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogDismissObserver;", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lcom/expedia/bookings/sdui/signal/TripsSignalObservable;", "Lcom/expedia/bookings/sdui/signal/TripsSignalProcessor;", "Lcom/expedia/bookings/sdui/triplist/TripBoardAppReviewFeatureChecker;", "Lcom/expedia/bookings/androidcommon/tracking/InAppReviewTracking;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsAddToWalletActionHandler;", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionObserver;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Lcom/expedia/performance/TripsPerformanceTracker;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsInviteActionHandler;", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "userHasSeenInAppReviewPromptKey", "Ljava/lang/String;", "lastInAppReviewPromptShownKey", "initialLoadComplete", "Z", "lastTrackedPageLoadTimeStamp", "J", "Landroidx/lifecycle/h0;", "Landroidx/lifecycle/h0;", "Landroidx/lifecycle/e0;", "Landroidx/lifecycle/e0;", "tripsView", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "logPageLoadAnalytics", "Landroidx/lifecycle/j0;", "_timeStamp", "timeStamp", "getTimeStamp", "()Landroidx/lifecycle/e0;", "pendingCalendarEvents", "Ljava/util/List;", "Lx43/k;", "toolbar", "getToolbar", "Ln0/i1;", "_showToolbarTitleState", "Ln0/i1;", "Ln0/d3;", "showToolbarTitleState", "Ln0/d3;", "getShowToolbarTitleState", "()Ln0/d3;", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "_inviteToTrip", "Law3/d0;", "Law3/e0;", "_shouldDetectScreenshot", "Law3/e0;", "Law3/s0;", "shouldDetectScreenshot", "Law3/s0;", "getShouldDetectScreenshot", "()Law3/s0;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "getToast", "originListItems", "_listItems", "listItems", "getListItems", "_isInAModalActivity", "isInAModalActivity", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "fab", "getFab", "displayLoading", "getDisplayLoading", "_displayMutationLoading", "displayMutationLoading", "getDisplayMutationLoading", "()Landroidx/lifecycle/j0;", "_displayFullScreenLoading", "displayFullScreenLoading", "getDisplayFullScreenLoading", "errorTitle", "displayError", "getDisplayError", "kotlin.jvm.PlatformType", "_displaySwipeUpLoading", "displaySwipeUpLoading", "getDisplaySwipeUpLoading", "_loginStateChanged", "loginStateChanged", "getLoginStateChanged", "_displaySnackbar", "Law3/i0;", "displaySnackbar", "Law3/i0;", "getDisplaySnackbar", "()Law3/i0;", "_displaySnackbarMessage", "displaySnackbarMessage", "getDisplaySnackbarMessage", "()Law3/d0;", "_collectFirstVisibleViewTag", "collectFirstVisibleViewTag", "getCollectFirstVisibleViewTag", "_collectLastVisibleViewTag", "collectLastVisibleViewTag", "getCollectLastVisibleViewTag", "_collectViewTagAtPositionIfVisible", "collectViewTagAtPositionIfVisible", "getCollectViewTagAtPositionIfVisible", "_navigate", "getNavigate", "_launchDeeplink", "launchDeeplink", "getLaunchDeeplink", "_smoothScrollToPosition", "smoothScrollToPosition", "getSmoothScrollToPosition", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "_invokeQualtrics", "invokeQualtrics", "getInvokeQualtrics", "_openWalletApp", "openWalletApp", "getOpenWalletApp", "tripShareLobInfo", "getTripShareLobInfo", "()Ljava/lang/String;", "setTripShareLobInfo", "tripShareRefIdInfo", "getTripShareRefIdInfo", "setTripShareRefIdInfo", "_addToCalendar", "addToCalendar", "getAddToCalendar", "_requestCalendarPermission", "requestCalendarPermission", "getRequestCalendarPermission", "_displayAppReviewPrompt", "displayAppReviewPrompt", "getDisplayAppReviewPrompt", "isAdaptiveLayoutExperimentVariant", "()Z", "", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionTags", "Ljava/util/Set;", "deepLinkStackHandled", "pageUsableTimeTracked", "onViewCreatedTime", "Lxv3/b2;", "tripsDrawerActionObserverJob", "Lxv3/b2;", "lodgingUpgradesObserverJob", "Lvj0/d;", "egSignalProvider$delegate", "Lkotlin/Lazy;", "getEgSignalProvider", "()Lvj0/d;", "egSignalProvider", "getInviteToTrip", "inviteToTrip", "isOnline", "getOnNetworkAvailable", "onNetworkAvailable", "getOnNetworkLost", "onNetworkLost", "getOnNetworkUnavailable", "onNetworkUnavailable", "LoadingType", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFragmentViewModelImpl extends TripsFragmentViewModel implements EGNetworkStatusProvider {
    public static final int $stable = 8;
    private final /* synthetic */ EGNetworkStatusProvider $$delegate_0;

    @NotNull
    private final InterfaceC5595d0<SDUITripsAddToCalendarEventAttributes> _addToCalendar;

    @NotNull
    private final C4103j0<Event<Unit>> _collectFirstVisibleViewTag;

    @NotNull
    private final C4103j0<Event<Unit>> _collectLastVisibleViewTag;

    @NotNull
    private final C4103j0<Event<Integer>> _collectViewTagAtPositionIfVisible;

    @NotNull
    private final InterfaceC5595d0<Boolean> _displayAppReviewPrompt;

    @NotNull
    private final C4103j0<Boolean> _displayFullScreenLoading;

    @NotNull
    private final C4103j0<Boolean> _displayMutationLoading;

    @NotNull
    private final InterfaceC5595d0<Integer> _displaySnackbar;

    @NotNull
    private final InterfaceC5595d0<SnackbarViewModel> _displaySnackbarMessage;

    @NotNull
    private final C4103j0<Boolean> _displaySwipeUpLoading;

    @NotNull
    private final InterfaceC5595d0<StateShareParams> _inviteToTrip;

    @NotNull
    private final C4103j0<SDUIPageInfo> _invokeQualtrics;

    @NotNull
    private final C4103j0<Boolean> _isInAModalActivity;

    @NotNull
    private final C4103j0<Event<TripsAction>> _launchDeeplink;

    @NotNull
    private final C4097h0<List<AbstractC36062d<?>>> _listItems;

    @NotNull
    private final C4103j0<Event<Boolean>> _loginStateChanged;

    @NotNull
    private final C4103j0<Event<TripsAction>> _navigate;

    @NotNull
    private final C4103j0<String> _openWalletApp;

    @NotNull
    private final C4103j0<Boolean> _requestCalendarPermission;

    @NotNull
    private final InterfaceC5597e0<Boolean> _shouldDetectScreenshot;

    @NotNull
    private final InterfaceC53449i1<Boolean> _showToolbarTitleState;

    @NotNull
    private final C4103j0<Event<Integer>> _smoothScrollToPosition;

    @NotNull
    private final C4103j0<Long> _timeStamp;

    @NotNull
    private final InterfaceC5605i0<SDUITripsAddToCalendarEventAttributes> addToCalendar;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final C4097h0<TripsViewArgs> args;

    @NotNull
    private final AbstractC4088e0<Event<Unit>> collectFirstVisibleViewTag;

    @NotNull
    private final AbstractC4088e0<Event<Unit>> collectLastVisibleViewTag;

    @NotNull
    private final AbstractC4088e0<Event<Integer>> collectViewTagAtPositionIfVisible;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final DateTimeSource dateTimeSource;
    private boolean deepLinkStackHandled;

    @NotNull
    private final C83961b dialogSubscriptions;

    @NotNull
    private final InterfaceC5605i0<Boolean> displayAppReviewPrompt;

    @NotNull
    private final AbstractC4088e0<DisplayError> displayError;

    @NotNull
    private final C4103j0<Boolean> displayFullScreenLoading;

    @NotNull
    private final AbstractC4088e0<Boolean> displayLoading;

    @NotNull
    private final C4103j0<Boolean> displayMutationLoading;

    @NotNull
    private final InterfaceC5605i0<Integer> displaySnackbar;

    @NotNull
    private final InterfaceC5595d0<SnackbarViewModel> displaySnackbarMessage;

    @NotNull
    private final AbstractC4088e0<Boolean> displaySwipeUpLoading;

    /* renamed from: egSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy egSignalProvider;

    @NotNull
    private final AbstractC4088e0<String> errorTitle;

    @NotNull
    private final NonFatalLogger exceptionLogger;

    @NotNull
    private final AbstractC4088e0<List<TripsFabViewModel>> fab;

    @NotNull
    private final GrowthTracking growthTracking;

    @NotNull
    private final Set<SDUIImpressionAnalytics> impressionTags;

    @NotNull
    private final InAppReviewTracking inAppReviewTracking;
    private boolean initialLoadComplete;

    @NotNull
    private final AbstractC4088e0<SDUIPageInfo> invokeQualtrics;
    private final boolean isAdaptiveLayoutExperimentVariant;

    @NotNull
    private final AbstractC4088e0<Boolean> isInAModalActivity;

    @NotNull
    private final String lastInAppReviewPromptShownKey;
    private long lastTrackedPageLoadTimeStamp;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> launchDeeplink;

    @NotNull
    private final AbstractC4088e0<List<AbstractC36062d<?>>> listItems;

    @NotNull
    private final LodgingUpgradesActionObserver lodgingUpgradesActionObserver;
    private InterfaceC84046b2 lodgingUpgradesObserverJob;

    @NotNull
    private final C4103j0<Event<SDUIPageLoadTracking>> logPageLoadAnalytics;

    @NotNull
    private final AbstractC4088e0<Event<Boolean>> loginStateChanged;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigate;

    @NotNull
    private final OfflineNetworkUtil offlineNetworkUtil;
    private long onViewCreatedTime;

    @NotNull
    private final AbstractC4088e0<String> openWalletApp;

    @NotNull
    private final AbstractC4088e0<List<AbstractC36062d<?>>> originListItems;
    private boolean pageUsableTimeTracked;
    private List<SDUITripsAddToCalendarEventAttributes> pendingCalendarEvents;

    @NotNull
    private final TripsPerformanceTracker performanceTracker;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final AbstractC4088e0<Boolean> requestCalendarPermission;

    @NotNull
    private final AbstractC4088e0<EGResult<TripsViewItems>> result;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final InterfaceC5625s0<Boolean> shouldDetectScreenshot;

    @NotNull
    private final InterfaceC53426d3<Boolean> showToolbarTitleState;

    @NotNull
    private final C83961b signalDisposables;

    @NotNull
    private final AbstractC4088e0<Event<Integer>> smoothScrollToPosition;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TabLayoutEventProducer tabLayoutEventProducer;

    @NotNull
    private final AbstractC4088e0<Long> timeStamp;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final AbstractC4088e0<SnackbarViewModel> toast;

    @NotNull
    private final AbstractC4088e0<InterfaceViewOnClickListenerC81572k> toolbar;

    @NotNull
    private final TripBoardAppReviewFeatureChecker tripBoardAppReviewFeatureChecker;
    private String tripShareLobInfo;

    @NotNull
    private String tripShareRefIdInfo;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    @NotNull
    private final TripsAddToWalletActionHandler tripsAddToWallerActionHandler;

    @NotNull
    private final TripsClickStreamTracking tripsClickStreamTracking;

    @NotNull
    private final TripsDialogActionHandler tripsDialogActionHandler;

    @NotNull
    private final TripsDialogDismissObserver tripsDialogDismissObserver;

    @NotNull
    private final TripsDrawerActionHandler tripsDrawerActionHandler;

    @NotNull
    private final TripsDrawerActionObserver tripsDrawerActionObserver;
    private InterfaceC84046b2 tripsDrawerActionObserverJob;

    @NotNull
    private final TripsDrawerDismissObserver tripsDrawerDismissObserver;

    @NotNull
    private final TripsInviteActionHandler tripsInviteActionHandler;

    @NotNull
    private final TripsLoaderDialogDismissObserver tripsLoaderDialogDismissObserver;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final SDUITripsViewRepo tripsRepo;

    @NotNull
    private final TripsSignalObservable tripsSignalObservable;

    @NotNull
    private final TripsSignalProcessor tripsSignalProcessor;

    @NotNull
    private final TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory;

    @NotNull
    private final AbstractC4088e0<TripsViewItems> tripsView;

    @NotNull
    private final String userHasSeenInAppReviewPromptKey;

    @NotNull
    private final WishlistRouter wishlistRouter;

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$3", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {317}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$3 */
    public static final class C124463 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124463(Continuation<? super C124463> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124463(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> onNetworkLost = TripsFragmentViewModelImpl.this.getOnNetworkLost();
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.3.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        tripsFragmentViewModelImpl.showOfflineError();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onNetworkLost.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124463) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$4", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {321}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$4 */
    public static final class C124474 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124474(Continuation<? super C124474> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124474(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> onNetworkUnavailable = TripsFragmentViewModelImpl.this.getOnNetworkUnavailable();
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        tripsFragmentViewModelImpl.showOfflineError();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onNetworkUnavailable.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124474) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$5", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {325}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$5 */
    public static final class C124485 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124485(Continuation<? super C124485> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124485(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<HomeScreenBottomNavItem> onTabReselected = TripsFragmentViewModelImpl.this.tabLayoutEventProducer.getOnTabReselected();
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                InterfaceC5606j<? super HomeScreenBottomNavItem> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.5.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeScreenBottomNavItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super Unit> continuation) {
                        if (homeScreenBottomNavItem == HomeScreenBottomNavItem.TRIPS && (tripsFragmentViewModelImpl.args.m18665f() instanceof TripsViewArgs.Trips)) {
                            tripsFragmentViewModelImpl._smoothScrollToPosition.mo18675p(new Event(Boxing.m123672d(0)));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onTabReselected.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124485) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$6", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {332}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$6 */
    public static final class C124496 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124496(Continuation<? super C124496> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124496(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM18717a = C4117m.m18717a(TripsFragmentViewModelImpl.this.result);
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.6.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<TripsViewItems>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<TripsViewItems> eGResult, Continuation<? super Unit> continuation) {
                        List<TripsAction> sideEffects;
                        TripsViewItems data = eGResult.getData();
                        if (data != null && (sideEffects = data.getSideEffects()) != null) {
                            TripsFragmentViewModelImpl tripsFragmentViewModelImpl2 = tripsFragmentViewModelImpl;
                            Iterator<T> it = sideEffects.iterator();
                            while (it.hasNext()) {
                                tripsFragmentViewModelImpl2.handleActionResult((TripsAction) it.next(), eGResult);
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM18717a.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C124496) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsFragmentViewModelImpl$LoadingType;", "", "<init>", "(Ljava/lang/String;I)V", "BLOCK_UI", OneKeyLoyaltyFragment.DEFAULT, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LoadingType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoadingType[] $VALUES;
        public static final LoadingType BLOCK_UI = new LoadingType("BLOCK_UI", 0);
        public static final LoadingType DEFAULT = new LoadingType(OneKeyLoyaltyFragment.DEFAULT, 1);

        private static final /* synthetic */ LoadingType[] $values() {
            return new LoadingType[]{BLOCK_UI, DEFAULT};
        }

        static {
            LoadingType[] loadingTypeArr$values = $values();
            $VALUES = loadingTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(loadingTypeArr$values);
        }

        private LoadingType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<LoadingType> getEntries() {
            return $ENTRIES;
        }

        public static LoadingType valueOf(String str) {
            return (LoadingType) Enum.valueOf(LoadingType.class, str);
        }

        public static LoadingType[] values() {
            return (LoadingType[]) $VALUES.clone();
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadingType.values().length];
            try {
                iArr[LoadingType.BLOCK_UI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$consultBookingStatus$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {870, 871, 874}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$consultBookingStatus$1 */
    public static final class C124521 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isItemDetailsAndExperimentIsEnable;
        final /* synthetic */ List<String> $segments;
        final /* synthetic */ String $tripItemId;
        final /* synthetic */ String $tripViewId;
        int label;
        final /* synthetic */ TripsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124521(boolean z14, TripsFragmentViewModelImpl tripsFragmentViewModelImpl, String str, String str2, List<String> list, Continuation<? super C124521> continuation) {
            super(2, continuation);
            this.$isItemDetailsAndExperimentIsEnable = z14;
            this.this$0 = tripsFragmentViewModelImpl;
            this.$tripViewId = str;
            this.$tripItemId = str2;
            this.$segments = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C124521(this.$isItemDetailsAndExperimentIsEnable, this.this$0, this.$tripViewId, this.$tripItemId, this.$segments, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
        
            if (r1.emit(r8, r7) != r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L23
                if (r1 == r5) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                goto L1b
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                kotlin.ResultKt.m122984b(r8)
                goto L70
            L1f:
                kotlin.ResultKt.m122984b(r8)
                goto L3f
            L23:
                kotlin.ResultKt.m122984b(r8)
                boolean r8 = r7.$isItemDetailsAndExperimentIsEnable
                if (r8 == 0) goto L5d
                com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl r8 = r7.this$0
                com.expedia.bookings.sdui.repo.SDUITripsViewRepo r8 = com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.access$getTripsRepo$p(r8)
                java.lang.String r1 = r7.$tripViewId
                java.lang.String r3 = r7.$tripItemId
                java.util.List<java.lang.String> r6 = r7.$segments
                r7.label = r5
                java.lang.Object r8 = r8.getTripStatus(r1, r3, r6, r7)
                if (r8 != r0) goto L3f
                goto L6f
            L3f:
                md0.qm3 r8 = (md0.qm3) r8
                com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl r1 = r7.this$0
                aw3.e0 r1 = com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.access$get_shouldDetectScreenshot$p(r1)
                md0.qm3 r3 = md0.qm3.f198473h
                if (r8 == r3) goto L50
                boolean r8 = r7.$isItemDetailsAndExperimentIsEnable
                if (r8 == 0) goto L50
                r2 = r5
            L50:
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r2)
                r7.label = r4
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto L70
                goto L6f
            L5d:
                com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl r8 = r7.this$0
                aw3.e0 r8 = com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.access$get_shouldDetectScreenshot$p(r8)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r2)
                r7.label = r3
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.C124521.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124521) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleActionResult$3", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {460}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleActionResult$3 */
    public static final class C124533 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124533(Continuation<? super C124533> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124533(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripsFragmentViewModelImpl.this._displayMutationLoading.mo18675p(Boxing.m123669a(false));
                TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                this.label = 1;
                if (tripsFragmentViewModelImpl.handleResponseError(this) == objM68194g) {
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
            return ((C124533) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleAppReviewDialog$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {901}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleAppReviewDialog$1 */
    public static final class C124541 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124541(Continuation<? super C124541> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124541(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = TripsFragmentViewModelImpl.this._displayAppReviewPrompt;
                Boolean boolM123669a = Boxing.m123669a(true);
                this.label = 1;
                if (interfaceC5595d0.emit(boolM123669a, this) == objM68194g) {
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
            return ((C124541) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleCalendarEvent$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {668}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleCalendarEvent$1 */
    public static final class C124551 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<SDUITripsAddToCalendarEventAttributes> $entries;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ TripsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124551(List<SDUITripsAddToCalendarEventAttributes> list, TripsFragmentViewModelImpl tripsFragmentViewModelImpl, Continuation<? super C124551> continuation) {
            super(2, continuation);
            this.$entries = list;
            this.this$0 = tripsFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C124551(this.$entries, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsFragmentViewModelImpl tripsFragmentViewModelImpl;
            Iterator it;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<SDUITripsAddToCalendarEventAttributes> list = this.$entries;
                tripsFragmentViewModelImpl = this.this$0;
                it = list.iterator();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$1;
                tripsFragmentViewModelImpl = (TripsFragmentViewModelImpl) this.L$0;
                ResultKt.m122984b(obj);
            }
            while (it.hasNext()) {
                SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes = (SDUITripsAddToCalendarEventAttributes) it.next();
                InterfaceC5595d0 interfaceC5595d0 = tripsFragmentViewModelImpl._addToCalendar;
                this.L$0 = tripsFragmentViewModelImpl;
                this.L$1 = it;
                this.label = 1;
                if (interfaceC5595d0.emit(sDUITripsAddToCalendarEventAttributes, this) == objM68194g) {
                    return objM68194g;
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124551) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleLodgingUpgrades$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {678}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleLodgingUpgrades$1 */
    public static final class C124561 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124561(Continuation<? super C124561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124561(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<LodgingUpgradesAction> action = TripsFragmentViewModelImpl.this.lodgingUpgradesActionObserver.getAction();
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                InterfaceC5606j<? super LodgingUpgradesAction> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.handleLodgingUpgrades.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LodgingUpgradesAction) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LodgingUpgradesAction lodgingUpgradesAction, Continuation<? super Unit> continuation) {
                        if (lodgingUpgradesAction instanceof LodgingBreakfastUpgradeAction) {
                            Object objUpgradeBreakfast = tripsFragmentViewModelImpl.upgradeBreakfast((LodgingBreakfastUpgradeAction) lodgingUpgradesAction, continuation);
                            return objUpgradeBreakfast == C23268a.m68194g() ? objUpgradeBreakfast : Unit.f159932a;
                        }
                        if (lodgingUpgradesAction instanceof LodgingRedirectionAction) {
                            LodgingRedirectionAction lodgingRedirectionAction = (LodgingRedirectionAction) lodgingUpgradesAction;
                            tripsFragmentViewModelImpl.handleRedirectToWeb(lodgingRedirectionAction.getView(), lodgingRedirectionAction.getCheckoutUrl());
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (action.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124561) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleMutationResponse$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {785, 790, 801, 806}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleMutationResponse$1 */
    public static final class C124571 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $refreshOnNullResponse;
        final /* synthetic */ EGResult<?> $result;
        Object L$0;
        int label;
        final /* synthetic */ TripsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124571(EGResult<?> eGResult, boolean z14, TripsFragmentViewModelImpl tripsFragmentViewModelImpl, Continuation<? super C124571> continuation) {
            super(2, continuation);
            this.$result = eGResult;
            this.$refreshOnNullResponse = z14;
            this.this$0 = tripsFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C124571(this.$result, this.$refreshOnNullResponse, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00f5, code lost:
        
            if (r1.showToast(r7, r6) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:
        
            if (r7.handleResponseError(r6) == r0) goto L59;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 272
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.C124571.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124571) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleTripsDrawerAction$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {647}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$handleTripsDrawerAction$1 */
    public static final class C124581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripsAction $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124581(TripsAction tripsAction, Continuation<? super C124581> continuation) {
            super(2, continuation);
            this.$it = tripsAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124581(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<SDUITripsView>> interfaceC5604iHandleObserved = TripsFragmentViewModelImpl.this.tripsDrawerActionHandler.handleObserved(this.$it);
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                final TripsAction tripsAction = this.$it;
                InterfaceC5606j<? super EGResult<SDUITripsView>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.handleTripsDrawerAction.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<SDUITripsView>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<SDUITripsView> eGResult, Continuation<? super Unit> continuation) {
                        tripsFragmentViewModelImpl.handleLoadingState(eGResult, LoadingType.DEFAULT);
                        tripsFragmentViewModelImpl.handleMutationResponse(eGResult, false);
                        if ((tripsAction instanceof TripsAction.SaveNewTripAction) && tripsFragmentViewModelImpl.tripBoardAppReviewFeatureChecker.isAppReviewEnabled()) {
                            tripsFragmentViewModelImpl.handleAppReviewDialog(eGResult);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iHandleObserved.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C124581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$3", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {597}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$3 */
    public static final class C124623 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: TripsFragmentViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "action", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$3$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {603, 608, 619, 619}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<TripsAction, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TripsFragmentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TripsFragmentViewModelImpl tripsFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = tripsFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(TripsAction tripsAction, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(tripsAction, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
            
                if (r2.callCreateTripInvite(r1, com.expedia.bookings.utils.Constants.PAGE_NAME_TRIP_ITEM_DETAILS, r7, r6) == r0) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00d6, code lost:
            
                if (r7.collect(r3, r6) == r0) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0102, code lost:
            
                if (r7.collect(r2, r6) == r0) goto L45;
             */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    Method dump skipped, instructions count: 264
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.C124623.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C124623(Continuation<? super C124623> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124623(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<TripsAction> action = TripsFragmentViewModelImpl.this.tripsDrawerActionObserver.getAction();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TripsFragmentViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(action, anonymousClass1, this) == objM68194g) {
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
            return ((C124623) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$4", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {636}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$4 */
    public static final class C124634 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124634(Continuation<? super C124634> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124634(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<StateShareParams> tripInviteShareData = TripsFragmentViewModelImpl.this.tripsInviteActionHandler.getTripInviteShareData();
                final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.onViewCreated.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                        if (stateShareParams.getShareParams() != null) {
                            Object objEmit = tripsFragmentViewModelImpl._inviteToTrip.emit(stateShareParams, continuation);
                            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                        }
                        TripsFragmentViewModelImpl tripsFragmentViewModelImpl2 = tripsFragmentViewModelImpl;
                        tripsFragmentViewModelImpl2.showInfoSnackbar(tripsFragmentViewModelImpl2.stringSource.fetch(C9867R.string.sdui_snackbar_error_default));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (tripInviteShareData.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124634) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showOfflineError$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {768}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showOfflineError$1 */
    public static final class C124641 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C124641(Continuation<? super C124641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124641(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (TripsFragmentViewModelImpl.this.tabLayoutEventProducer.getSelectedTab().getValue().getItem() != HomeScreenBottomNavItem.TRIPS || TripsFragmentViewModelImpl.this.offlineNetworkUtil.isTripsListOfflineUIEnabled()) {
                    return Unit.f159932a;
                }
                InterfaceC5595d0 interfaceC5595d0 = TripsFragmentViewModelImpl.this._displaySnackbar;
                Integer numM123672d = Boxing.m123672d(C9867R.string.sdui_snackbar_error_offline);
                this.label = 1;
                if (interfaceC5595d0.emit(numM123672d, this) == objM68194g) {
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
            return ((C124641) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showSnackbar$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {476}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showSnackbar$1 */
    public static final class C124651 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIToast $toast;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124651(SDUIToast sDUIToast, Continuation<? super C124651> continuation) {
            super(2, continuation);
            this.$toast = sDUIToast;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsFragmentViewModelImpl.this.new C124651(this.$toast, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                SDUIToast sDUIToast = this.$toast;
                this.label = 1;
                if (tripsFragmentViewModelImpl.showToast(sDUIToast, this) == objM68194g) {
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
            return ((C124651) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFragmentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {880}, m123677m = "showToast")
    /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showToast$1 */
    public static final class C124661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C124661(Continuation<? super C124661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsFragmentViewModelImpl.this.showToast(null, this);
        }
    }

    public TripsFragmentViewModelImpl(@NotNull TripsViewItemsProvider tripsViewItemsProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull EGNetworkStatusProvider networkStatusProvider, @NotNull StringSource stringSource, @NotNull C83961b compositeDisposable, @NotNull C83961b dialogSubscriptions, @NotNull C83961b signalDisposables, @NotNull AnalyticsLogger analyticsLogger, @NotNull TabLayoutEventProducer tabLayoutEventProducer, @NotNull TripsDrawerDismissObserver tripsDrawerDismissObserver, @NotNull TripsDrawerActionHandler tripsDrawerActionHandler, @NotNull TripsDrawerActionObserver tripsDrawerActionObserver, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsDialogActionHandler tripsDialogActionHandler, @NotNull TripsDialogDismissObserver tripsDialogDismissObserver, @NotNull TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, @NotNull TripsActionFactory tripsActionFactory, @NotNull TripsLoaderDialogDismissObserver tripsLoaderDialogDismissObserver, @NotNull NonFatalLogger exceptionLogger, @NotNull TripsSignalObservable tripsSignalObservable, @NotNull TripsSignalProcessor tripsSignalProcessor, @NotNull TripBoardAppReviewFeatureChecker tripBoardAppReviewFeatureChecker, @NotNull InAppReviewTracking inAppReviewTracking, @NotNull SharedPreferences sharedPreferences, @NotNull TripsClickStreamTracking tripsClickStreamTracking, @NotNull DateTimeSource dateTimeSource, @NotNull TripsAddToWalletActionHandler tripsAddToWallerActionHandler, @NotNull LodgingUpgradesActionObserver lodgingUpgradesActionObserver, @NotNull SDUITripsViewRepo tripsRepo, @NotNull TripsActionHandler tripsActionHandler, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull TripsPerformanceTracker performanceTracker, @NotNull TnLEvaluator tnLEvaluator, @NotNull GrowthTracking growthTracking, @NotNull TripsInviteActionHandler tripsInviteActionHandler, @NotNull WishlistRouter wishlistRouter, @NotNull OfflineNetworkUtil offlineNetworkUtil) {
        Intrinsics.checkNotNullParameter(tripsViewItemsProvider, "tripsViewItemsProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(dialogSubscriptions, "dialogSubscriptions");
        Intrinsics.checkNotNullParameter(signalDisposables, "signalDisposables");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(tabLayoutEventProducer, "tabLayoutEventProducer");
        Intrinsics.checkNotNullParameter(tripsDrawerDismissObserver, "tripsDrawerDismissObserver");
        Intrinsics.checkNotNullParameter(tripsDrawerActionHandler, "tripsDrawerActionHandler");
        Intrinsics.checkNotNullParameter(tripsDrawerActionObserver, "tripsDrawerActionObserver");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsDialogActionHandler, "tripsDialogActionHandler");
        Intrinsics.checkNotNullParameter(tripsDialogDismissObserver, "tripsDialogDismissObserver");
        Intrinsics.checkNotNullParameter(tripsSnackbarViewModelFactory, "tripsSnackbarViewModelFactory");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        Intrinsics.checkNotNullParameter(tripsLoaderDialogDismissObserver, "tripsLoaderDialogDismissObserver");
        Intrinsics.checkNotNullParameter(exceptionLogger, "exceptionLogger");
        Intrinsics.checkNotNullParameter(tripsSignalObservable, "tripsSignalObservable");
        Intrinsics.checkNotNullParameter(tripsSignalProcessor, "tripsSignalProcessor");
        Intrinsics.checkNotNullParameter(tripBoardAppReviewFeatureChecker, "tripBoardAppReviewFeatureChecker");
        Intrinsics.checkNotNullParameter(inAppReviewTracking, "inAppReviewTracking");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(tripsClickStreamTracking, "tripsClickStreamTracking");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(tripsAddToWallerActionHandler, "tripsAddToWallerActionHandler");
        Intrinsics.checkNotNullParameter(lodgingUpgradesActionObserver, "lodgingUpgradesActionObserver");
        Intrinsics.checkNotNullParameter(tripsRepo, "tripsRepo");
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(performanceTracker, "performanceTracker");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        Intrinsics.checkNotNullParameter(tripsInviteActionHandler, "tripsInviteActionHandler");
        Intrinsics.checkNotNullParameter(wishlistRouter, "wishlistRouter");
        Intrinsics.checkNotNullParameter(offlineNetworkUtil, "offlineNetworkUtil");
        this.$$delegate_0 = networkStatusProvider;
        this.stringSource = stringSource;
        this.compositeDisposable = compositeDisposable;
        this.dialogSubscriptions = dialogSubscriptions;
        this.signalDisposables = signalDisposables;
        this.analyticsLogger = analyticsLogger;
        this.tabLayoutEventProducer = tabLayoutEventProducer;
        this.tripsDrawerDismissObserver = tripsDrawerDismissObserver;
        this.tripsDrawerActionHandler = tripsDrawerActionHandler;
        this.tripsDrawerActionObserver = tripsDrawerActionObserver;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsDialogActionHandler = tripsDialogActionHandler;
        this.tripsDialogDismissObserver = tripsDialogDismissObserver;
        this.tripsSnackbarViewModelFactory = tripsSnackbarViewModelFactory;
        this.tripsActionFactory = tripsActionFactory;
        this.tripsLoaderDialogDismissObserver = tripsLoaderDialogDismissObserver;
        this.exceptionLogger = exceptionLogger;
        this.tripsSignalObservable = tripsSignalObservable;
        this.tripsSignalProcessor = tripsSignalProcessor;
        this.tripBoardAppReviewFeatureChecker = tripBoardAppReviewFeatureChecker;
        this.inAppReviewTracking = inAppReviewTracking;
        this.sharedPreferences = sharedPreferences;
        this.tripsClickStreamTracking = tripsClickStreamTracking;
        this.dateTimeSource = dateTimeSource;
        this.tripsAddToWallerActionHandler = tripsAddToWallerActionHandler;
        this.lodgingUpgradesActionObserver = lodgingUpgradesActionObserver;
        this.tripsRepo = tripsRepo;
        this.tripsActionHandler = tripsActionHandler;
        this.permissionsCheckSource = permissionsCheckSource;
        this.performanceTracker = performanceTracker;
        this.tnLEvaluator = tnLEvaluator;
        this.growthTracking = growthTracking;
        this.tripsInviteActionHandler = tripsInviteActionHandler;
        this.wishlistRouter = wishlistRouter;
        this.offlineNetworkUtil = offlineNetworkUtil;
        this.userHasSeenInAppReviewPromptKey = stringSource.fetch(C9867R.string.preference_user_has_seen_review_prompt);
        this.lastInAppReviewPromptShownKey = stringSource.fetch(C9867R.string.preference_date_last_review_prompt_shown);
        this.lastTrackedPageLoadTimeStamp = -1L;
        C4097h0<TripsViewArgs> c4097h0 = new C4097h0<>();
        this.args = c4097h0;
        final AbstractC4088e0<EGResult<TripsViewItems>> abstractC4088e0M18641c = C4083c1.m18641c(c4097h0, new TripsFragmentViewModelImpl$result$1(tripsViewItemsProvider));
        this.result = abstractC4088e0M18641c;
        AbstractC4088e0<TripsViewItems> abstractC4088e0M18640b = C4083c1.m18640b(abstractC4088e0M18641c, new Function1() { // from class: com.expedia.bookings.sdui.triplist.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl.tripsView$lambda$0((EGResult) obj);
            }
        });
        this.tripsView = abstractC4088e0M18640b;
        final C4103j0<Event<SDUIPageLoadTracking>> c4103j0 = new C4103j0<>();
        this.logPageLoadAnalytics = c4103j0;
        C4103j0<Long> c4103j02 = new C4103j0<>();
        this._timeStamp = c4103j02;
        this.timeStamp = c4103j02;
        this.toolbar = C4083c1.m18639a(C4083c1.m18640b(abstractC4088e0M18640b, new Function1() { // from class: com.expedia.bookings.sdui.triplist.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl.toolbar$lambda$1((TripsViewItems) obj);
            }
        }));
        Boolean bool = Boolean.FALSE;
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f = C53513x2.m167685f(bool, null, 2, null);
        this._showToolbarTitleState = interfaceC53449i1M167685f;
        this.showToolbarTitleState = interfaceC53449i1M167685f;
        this._inviteToTrip = C5609k0.m25715b(0, 0, null, 7, null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._shouldDetectScreenshot = interfaceC5597e0M25784a;
        this.shouldDetectScreenshot = interfaceC5597e0M25784a;
        this.toast = C4083c1.m18639a(C4083c1.m18640b(abstractC4088e0M18640b, new Function1() { // from class: com.expedia.bookings.sdui.triplist.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl.toast$lambda$2((TripsViewItems) obj);
            }
        }));
        AbstractC4088e0<List<AbstractC36062d<?>>> abstractC4088e0M18639a = C4083c1.m18639a(C4083c1.m18640b(abstractC4088e0M18640b, new Function1() { // from class: com.expedia.bookings.sdui.triplist.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl.originListItems$lambda$5(this.f49079d, (TripsViewItems) obj);
            }
        }));
        this.originListItems = abstractC4088e0M18639a;
        C4097h0<List<AbstractC36062d<?>>> c4097h02 = new C4097h0<>();
        this._listItems = c4097h02;
        this.listItems = C4083c1.m18639a(c4097h02);
        C4103j0<Boolean> c4103j03 = new C4103j0<>(bool);
        this._isInAModalActivity = c4103j03;
        this.isInAModalActivity = c4103j03;
        this.fab = C4083c1.m18639a(C4083c1.m18640b(abstractC4088e0M18640b, new Function1() { // from class: com.expedia.bookings.sdui.triplist.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl.fab$lambda$6((TripsViewItems) obj);
            }
        }));
        final AbstractC4088e0<List<AbstractC36062d<?>>> listItems = getListItems();
        final C4097h0 c4097h03 = new C4097h0();
        c4097h03.m18699q(abstractC4088e0M18641c, new C12459x5737e116(new Function1<EGResult<? extends TripsViewItems>, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$special$$inlined$combine$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EGResult<? extends TripsViewItems> eGResult) {
                m279903invoke(eGResult);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279903invoke(EGResult<? extends TripsViewItems> eGResult) {
                Object objM18665f = listItems.m18665f();
                if (objM18665f != null) {
                    c4097h03.mo18675p(eGResult);
                }
            }
        }));
        c4097h03.m18699q(listItems, new C12459x5737e116(new Function1<List<? extends AbstractC36062d<?>>, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$special$$inlined$combine$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends AbstractC36062d<?>> list) {
                m279904invoke(list);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279904invoke(List<? extends AbstractC36062d<?>> list) {
                Object objM18665f = abstractC4088e0M18641c.m18665f();
                if (objM18665f != null) {
                    c4097h03.mo18675p((EGResult) objM18665f);
                }
            }
        }));
        this.displayLoading = C4083c1.m18639a(C4083c1.m18640b(c4097h03, new TripsFragmentViewModelImpl$displayLoading$2(this)));
        C4103j0<Boolean> c4103j04 = new C4103j0<>();
        this._displayMutationLoading = c4103j04;
        this.displayMutationLoading = c4103j04;
        C4103j0<Boolean> c4103j05 = new C4103j0<>();
        this._displayFullScreenLoading = c4103j05;
        this.displayFullScreenLoading = c4103j05;
        final AbstractC4088e0<String> abstractC4088e0M18640b2 = C4083c1.m18640b(C4117m.m18719c(isOnline(), null, 0L, 3, null), new Function1() { // from class: com.expedia.bookings.sdui.triplist.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl.errorTitle$lambda$8(this.f49082d, ((Boolean) obj).booleanValue());
            }
        });
        this.errorTitle = abstractC4088e0M18640b2;
        final C4097h0 c4097h04 = new C4097h0();
        c4097h04.m18699q(abstractC4088e0M18641c, new C12459x5737e116(new Function1<EGResult<? extends TripsViewItems>, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$special$$inlined$combine$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EGResult<? extends TripsViewItems> eGResult) {
                m279905invoke(eGResult);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279905invoke(EGResult<? extends TripsViewItems> eGResult) {
                Object objM18665f = abstractC4088e0M18640b2.m18665f();
                if (objM18665f != null) {
                    TripsFragmentViewModelImpl tripsFragmentViewModelImpl = this;
                    c4097h04.mo18675p(tripsFragmentViewModelImpl.updateError(eGResult, (String) objM18665f));
                }
            }
        }));
        c4097h04.m18699q(abstractC4088e0M18640b2, new C12459x5737e116(new Function1<String, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$special$$inlined$combine$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m279906invoke(str);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279906invoke(String str) {
                Object objM18665f = abstractC4088e0M18641c.m18665f();
                if (objM18665f != null) {
                    TripsFragmentViewModelImpl tripsFragmentViewModelImpl = this;
                    c4097h04.mo18675p(tripsFragmentViewModelImpl.updateError((EGResult) objM18665f, str));
                }
            }
        }));
        this.displayError = C4083c1.m18639a(c4097h04);
        C4103j0<Boolean> c4103j06 = new C4103j0<>(bool);
        this._displaySwipeUpLoading = c4103j06;
        this.displaySwipeUpLoading = C4083c1.m18639a(c4103j06);
        C4103j0<Event<Boolean>> c4103j07 = new C4103j0<>();
        this._loginStateChanged = c4103j07;
        this.loginStateChanged = c4103j07;
        InterfaceC5595d0<Integer> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._displaySnackbar = interfaceC5595d0M25715b;
        this.displaySnackbar = interfaceC5595d0M25715b;
        InterfaceC5595d0<SnackbarViewModel> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._displaySnackbarMessage = interfaceC5595d0M25715b2;
        this.displaySnackbarMessage = interfaceC5595d0M25715b2;
        C4103j0<Event<Unit>> c4103j08 = new C4103j0<>();
        this._collectFirstVisibleViewTag = c4103j08;
        this.collectFirstVisibleViewTag = c4103j08;
        C4103j0<Event<Unit>> c4103j09 = new C4103j0<>();
        this._collectLastVisibleViewTag = c4103j09;
        this.collectLastVisibleViewTag = c4103j09;
        C4103j0<Event<Integer>> c4103j010 = new C4103j0<>();
        this._collectViewTagAtPositionIfVisible = c4103j010;
        this.collectViewTagAtPositionIfVisible = c4103j010;
        C4103j0<Event<TripsAction>> c4103j011 = new C4103j0<>();
        this._navigate = c4103j011;
        this.navigate = c4103j011;
        C4103j0<Event<TripsAction>> c4103j012 = new C4103j0<>();
        this._launchDeeplink = c4103j012;
        this.launchDeeplink = c4103j012;
        C4103j0<Event<Integer>> c4103j013 = new C4103j0<>();
        this._smoothScrollToPosition = c4103j013;
        this.smoothScrollToPosition = c4103j013;
        C4103j0<SDUIPageInfo> c4103j014 = new C4103j0<>();
        this._invokeQualtrics = c4103j014;
        this.invokeQualtrics = c4103j014;
        C4103j0<String> c4103j015 = new C4103j0<>();
        this._openWalletApp = c4103j015;
        this.openWalletApp = c4103j015;
        this.tripShareLobInfo = new String();
        this.tripShareRefIdInfo = new String();
        InterfaceC5595d0<SDUITripsAddToCalendarEventAttributes> interfaceC5595d0M25715b3 = C5609k0.m25715b(0, 0, null, 6, null);
        this._addToCalendar = interfaceC5595d0M25715b3;
        this.addToCalendar = interfaceC5595d0M25715b3;
        C4103j0<Boolean> c4103j016 = new C4103j0<>();
        this._requestCalendarPermission = c4103j016;
        this.requestCalendarPermission = c4103j016;
        InterfaceC5595d0<Boolean> interfaceC5595d0M25715b4 = C5609k0.m25715b(0, 0, null, 7, null);
        this._displayAppReviewPrompt = interfaceC5595d0M25715b4;
        this.displayAppReviewPrompt = interfaceC5595d0M25715b4;
        this.isAdaptiveLayoutExperimentVariant = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.TRIP_LIST_CARD_AND_ADAPTIVE_LAYOUT, false, 2, null);
        this.impressionTags = new LinkedHashSet();
        this.onViewCreatedTime = -1L;
        this.egSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.triplist.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsFragmentViewModelImpl.egSignalProvider_delegate$lambda$9();
            }
        });
        final AbstractC4088e0<S> abstractC4088e0M18719c = C4117m.m18719c(tabLayoutEventProducer.getSelectedTab(), null, 0L, 3, null);
        c4097h0.m18699q(c4103j0, new C12459x5737e116(new Function1<Event<? extends SDUIPageLoadTracking>, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$special$$inlined$addSources$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends SDUIPageLoadTracking> event) {
                m279901invoke(event);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279901invoke(Event<? extends SDUIPageLoadTracking> event) {
                SDUIPageLoadTracking contentIfNotHandled;
                Object objM18665f = abstractC4088e0M18719c.m18665f();
                if (objM18665f != null) {
                    SelectedTab selectedTab = (SelectedTab) objM18665f;
                    Event<? extends SDUIPageLoadTracking> event2 = event;
                    if (selectedTab.getItem() != HomeScreenBottomNavItem.TRIPS || (contentIfNotHandled = event2.getContentIfNotHandled()) == null) {
                        return;
                    }
                    this.performPageLoadAnalytics(contentIfNotHandled, selectedTab.getTimeSelected());
                }
            }
        }));
        c4097h0.m18699q(abstractC4088e0M18719c, new C12459x5737e116(new Function1<SelectedTab, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$special$$inlined$addSources$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SelectedTab selectedTab) {
                m279902invoke(selectedTab);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279902invoke(SelectedTab selectedTab) {
                SDUIPageLoadTracking sDUIPageLoadTracking;
                Object objM18665f = c4103j0.m18665f();
                if (objM18665f != null) {
                    SelectedTab selectedTab2 = selectedTab;
                    Event event = (Event) objM18665f;
                    if (selectedTab2.getItem() != HomeScreenBottomNavItem.TRIPS || (sDUIPageLoadTracking = (SDUIPageLoadTracking) event.getContentIfNotHandled()) == null) {
                        return;
                    }
                    this.performPageLoadAnalytics(sDUIPageLoadTracking, selectedTab2.getTimeSelected());
                }
            }
        }));
        c4097h02.m18699q(abstractC4088e0M18639a, new TripsFragmentViewModelImpl$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.triplist.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsFragmentViewModelImpl._init_$lambda$12(this.f49089d, (List) obj);
            }
        }));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124463(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124474(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124485(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124496(null), 3, null);
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TripsFragmentViewModelImpl.this._loginStateChanged.mo18673n(new Event(it));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = permissionsCheckSource.observeCalendarPermission().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.8

            /* compiled from: TripsFragmentViewModelImpl.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$8$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {351}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$8$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                Object L$0;
                Object L$1;
                int label;
                final /* synthetic */ TripsFragmentViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TripsFragmentViewModelImpl tripsFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = tripsFragmentViewModelImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    TripsFragmentViewModelImpl tripsFragmentViewModelImpl;
                    Iterator<T> it;
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        List list = this.this$0.pendingCalendarEvents;
                        if (list != null) {
                            tripsFragmentViewModelImpl = this.this$0;
                            it = list.iterator();
                        }
                        return Unit.f159932a;
                    }
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.L$1;
                    tripsFragmentViewModelImpl = (TripsFragmentViewModelImpl) this.L$0;
                    ResultKt.m122984b(obj);
                    while (it.hasNext()) {
                        SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes = (SDUITripsAddToCalendarEventAttributes) it.next();
                        InterfaceC5595d0 interfaceC5595d0 = tripsFragmentViewModelImpl._addToCalendar;
                        this.L$0 = tripsFragmentViewModelImpl;
                        this.L$1 = it;
                        this.label = 1;
                        if (interfaceC5595d0.emit(sDUITripsAddToCalendarEventAttributes, this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean accessGivenToCalendar) {
                Intrinsics.checkNotNullParameter(accessGivenToCalendar, "accessGivenToCalendar");
                if (accessGivenToCalendar.booleanValue()) {
                    C84086k.m264625d(C4089e1.m18680a(TripsFragmentViewModelImpl.this), null, null, new AnonymousClass1(TripsFragmentViewModelImpl.this, null), 3, null);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$12(final TripsFragmentViewModelImpl tripsFragmentViewModelImpl, List list) {
        tripsFragmentViewModelImpl._listItems.mo18675p(list);
        tripsFragmentViewModelImpl.signalDisposables.m264282e();
        InterfaceC83962c interfaceC83962cSubscribe = tripsFragmentViewModelImpl.tripsSignalObservable.getSignalSource().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(SignalEvent signalEvent) {
                Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
                List<? extends AbstractC36062d<?>> list2 = (List) this.this$0._listItems.m18665f();
                if (list2 != null) {
                    TripsFragmentViewModelImpl tripsFragmentViewModelImpl2 = this.this$0;
                    tripsFragmentViewModelImpl2._listItems.mo18675p(tripsFragmentViewModelImpl2.tripsSignalProcessor.process(signalEvent, list2));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, tripsFragmentViewModelImpl.signalDisposables);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean areItemsEmpty(List<? extends AbstractC36062d<?>> items) {
        if (items.isEmpty()) {
            return true;
        }
        if (items.size() != 1) {
            return false;
        }
        CollectionsKt.m123361v0(items);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d egSignalProvider_delegate$lambda$9() {
        return C33416e.f126056a.m99023f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String errorTitle$lambda$8(TripsFragmentViewModelImpl tripsFragmentViewModelImpl, boolean z14) {
        return tripsFragmentViewModelImpl.stringSource.fetch(z14 ? C9867R.string.error_title_default_sdui : C9867R.string.error_title_offline_sdui);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List fab$lambda$6(TripsViewItems tripsViewItems) {
        List<TripsFabViewModel> fab = tripsViewItems != null ? tripsViewItems.getFab() : null;
        return fab == null ? C41063f.m123527n() : fab;
    }

    private final int getAppReviewStoredPrefs() {
        return this.sharedPreferences.getInt(Constants.IS_TRIP_CREATED, CreateTripAppReviewState.NOT_SEEN.ordinal());
    }

    private final InterfaceC77835d getEgSignalProvider() {
        return (InterfaceC77835d) this.egSignalProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActionResult(TripsAction action, EGResult<?> result) {
        if (result instanceof EGResult.Loading) {
            this._displayMutationLoading.mo18675p(Boolean.TRUE);
            return;
        }
        if (!(result instanceof EGResult.Success)) {
            if (!(result instanceof EGResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124533(null), 3, null);
            return;
        }
        this._displayMutationLoading.mo18675p(Boolean.FALSE);
        if (action instanceof TripsAction.TripsViewAction) {
            navigate((TripsAction.TripsViewAction) action);
            return;
        }
        if (action instanceof TripsAction.AcceptInviteAndNavigateToOverviewAction) {
            Object data = ((EGResult.Success) result).getData();
            SDUITripsView sDUITripsView = data instanceof SDUITripsView ? (SDUITripsView) data : null;
            if ((sDUITripsView != null ? sDUITripsView.getStatus() : null) == SDUITripsResponseStatus.SUCCESS) {
                TripsAction.AcceptInviteAndNavigateToOverviewAction acceptInviteAndNavigateToOverviewAction = (TripsAction.AcceptInviteAndNavigateToOverviewAction) action;
                this.tripsNavigationEventProducer.navigate(new TripsAction.DeepLinkAction(new TripsViewArgs.Overview(acceptInviteAndNavigateToOverviewAction.getTripViewId(), acceptInviteAndNavigateToOverviewAction.getInviteId(), (List) null, false, (Map) null, 28, (DefaultConstructorMarker) null)));
                return;
            } else {
                TripsViewArgs tripsViewArgsM18665f = this.args.m18665f();
                if (tripsViewArgsM18665f != null) {
                    TripsFragmentViewModel.refresh$default(this, tripsViewArgsM18665f, false, 2, null);
                    return;
                }
                return;
            }
        }
        if (action instanceof TripsAction.ChangeItemDatesAction) {
            Object data2 = ((EGResult.Success) result).getData();
            Intrinsics.m123813h(data2, "null cannot be cast to non-null type com.expedia.bookings.data.sdui.SDUIToast");
            showSnackbar((SDUIToast) data2);
        } else {
            if (action instanceof TripsAction.PriceAlertAction) {
                updatePriceAlertStatus(result);
                return;
            }
            if (action instanceof TripsAction.TripsAddToWalletAction) {
                Object data3 = ((EGResult.Success) result).getData();
                Intrinsics.m123813h(data3, "null cannot be cast to non-null type com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse");
                String walletUrl = ((WalletResponse) data3).getWalletUrl();
                if (walletUrl != null) {
                    this._openWalletApp.mo18675p(walletUrl);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAppReviewDialog(EGResult<?> result) {
        if (result instanceof EGResult.Loading) {
            if (getAppReviewStoredPrefs() == CreateTripAppReviewState.NOT_SEEN.ordinal()) {
                updateAppReviewPrefs(CreateTripAppReviewState.SHOULD_BE_DISPLAYED);
            }
        } else {
            if (result instanceof EGResult.Success) {
                if (getAppReviewStoredPrefs() == CreateTripAppReviewState.SHOULD_BE_DISPLAYED.ordinal()) {
                    C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124541(null), 3, null);
                    updateAppReviewPrefs(CreateTripAppReviewState.NOT_TO_BE_DISPLAYED);
                    return;
                }
                return;
            }
            if (!(result instanceof EGResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            if (getAppReviewStoredPrefs() == CreateTripAppReviewState.SHOULD_BE_DISPLAYED.ordinal()) {
                updateAppReviewPrefs(CreateTripAppReviewState.NOT_SEEN);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCalendarEvent(List<SDUITripsAddToCalendarEventAttributes> entries) {
        boolean zHavePermissionToAccessCalendar = this.permissionsCheckSource.havePermissionToAccessCalendar();
        this._requestCalendarPermission.mo18675p(Boolean.valueOf(!zHavePermissionToAccessCalendar));
        if (zHavePermissionToAccessCalendar) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124551(entries, this, null), 3, null);
        } else {
            this.pendingCalendarEvents = entries;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadingState(EGResult<?> result, LoadingType loadingType) {
        if (result instanceof EGResult.Loading) {
            if (WhenMappings.$EnumSwitchMapping$0[loadingType.ordinal()] == 1) {
                this._displayFullScreenLoading.mo18675p(Boolean.TRUE);
                return;
            } else {
                this._displayMutationLoading.mo18675p(Boolean.TRUE);
                return;
            }
        }
        if (!(result instanceof EGResult.Success) && !(result instanceof EGResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        if (WhenMappings.$EnumSwitchMapping$0[loadingType.ordinal()] != 1) {
            this._displayMutationLoading.mo18675p(Boolean.FALSE);
        } else {
            this.tripsLoaderDialogDismissObserver.emit();
            this._displayFullScreenLoading.mo18675p(Boolean.FALSE);
        }
    }

    private final void handleLodgingUpgrades() {
        this.lodgingUpgradesObserverJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124561(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleMutationResponse(EGResult<?> result, boolean refreshOnNullResponse) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124571(result, refreshOnNullResponse, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRedirectToWeb(View view, String url) {
        TripsAction.UILink uILink = new TripsAction.UILink(new SDUIUri.Http(url, ""), false);
        try {
            TripsActionHandler tripsActionHandler = this.tripsActionHandler;
            C33747p c33747pM100229a = C33745n0.m100229a(view);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            tripsActionHandler.navigate(uILink, c33747pM100229a, context);
        } catch (IllegalStateException e14) {
            C78546a.INSTANCE.m246645k(TripsActionHandlerKt.TRIPS_ACTION_HANDLER_LOGGER).mo246638c(C5427b.m25158c(e14), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleResponseError(Continuation<? super Unit> continuation) {
        if (isOnline().getValue().booleanValue()) {
            Object objEmit = this._displaySnackbar.emit(Boxing.m123672d(C9867R.string.error_title_default_sdui), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        Object objEmit2 = this._displaySnackbar.emit(Boxing.m123672d(C9867R.string.sdui_snackbar_error_offline), continuation);
        return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTripsDrawerAction(TripsAction it) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124581(it, null), 3, null);
    }

    private final void observeForErrorSnackbar(final boolean fromSwipeUp) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C4097h0<TripsViewArgs> c4097h0 = this.args;
        AbstractC4088e0 abstractC4088e0 = this.result;
        c4097h0.m18700r(abstractC4088e0);
        c4097h0.m18699q(abstractC4088e0, new C12459x5737e116(new Function1<EGResult<? extends TripsViewItems>, Unit>() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$observeForErrorSnackbar$$inlined$safeAddSource$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EGResult<? extends TripsViewItems> eGResult) {
                m279900invoke(eGResult);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m279900invoke(EGResult<? extends TripsViewItems> eGResult) {
                int i14;
                if (eGResult != null) {
                    EGResult<? extends TripsViewItems> eGResult2 = eGResult;
                    boolean z14 = this.this$0.tabLayoutEventProducer.getSelectedTab().getValue().getItem() == HomeScreenBottomNavItem.TRIPS;
                    boolean zIsTripsListOfflineUIEnabled = this.this$0.offlineNetworkUtil.isTripsListOfflineUIEnabled();
                    if (eGResult2 instanceof EGResult.Loading) {
                        booleanRef.f160321d = true;
                        return;
                    }
                    if (eGResult2 instanceof EGResult.Success) {
                        if (booleanRef.f160321d) {
                            this.this$0.args.m18700r(this.this$0.result);
                            return;
                        }
                        return;
                    }
                    if (!(eGResult2 instanceof EGResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (booleanRef.f160321d) {
                        this.this$0.args.m18700r(this.this$0.result);
                        TripsFragmentViewModelImpl tripsFragmentViewModelImpl = this.this$0;
                        TripsViewItems tripsViewItems = (TripsViewItems) ((EGResult.Error) eGResult2).getData();
                        List<AbstractC36062d<?>> listItems = tripsViewItems != null ? tripsViewItems.getListItems() : null;
                        if (listItems == null) {
                            listItems = C41063f.m123527n();
                        }
                        if (tripsFragmentViewModelImpl.areItemsEmpty(listItems)) {
                            return;
                        }
                        if (this.this$0.isOnline().getValue().booleanValue()) {
                            i14 = C9867R.string.sdui_snackbar_error_default;
                        } else {
                            if (!fromSwipeUp) {
                                return;
                            }
                            if (z14 && zIsTripsListOfflineUIEnabled) {
                                return;
                            } else {
                                i14 = C9867R.string.sdui_snackbar_error_offline;
                            }
                        }
                        C84086k.m264625d(C4089e1.m18680a(this.this$0), null, null, new TripsFragmentViewModelImpl$observeForErrorSnackbar$1$1(z14, this.this$0, i14, null), 3, null);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List originListItems$lambda$5(TripsFragmentViewModelImpl tripsFragmentViewModelImpl, TripsViewItems tripsViewItems) {
        SDUIPageLoadTracking analytics;
        Long creationTimestamp;
        if (tripsViewItems != null && (creationTimestamp = tripsViewItems.getCreationTimestamp()) != null) {
            tripsFragmentViewModelImpl._timeStamp.mo18675p(Long.valueOf(creationTimestamp.longValue()));
        }
        if (tripsViewItems != null && (analytics = tripsViewItems.getAnalytics()) != null) {
            tripsFragmentViewModelImpl.logPageLoadAnalytics.mo18675p(new Event<>(analytics));
        }
        List<AbstractC36062d<?>> listItems = tripsViewItems != null ? tripsViewItems.getListItems() : null;
        return listItems == null ? C41063f.m123527n() : listItems;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String parseLobInfo(String refId) {
        List listSplit$default = StringsKt.split$default(refId, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
        if (listSplit$default.size() > 2) {
            return (String) listSplit$default.get(2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performPageLoadAnalytics(SDUIPageLoadTracking analytics, long tabSelectedTime) {
        Long lValueOf;
        if (this.lastTrackedPageLoadTimeStamp < analytics.getTimeStamp()) {
            this.lastTrackedPageLoadTimeStamp = analytics.getTimeStamp();
            long j14 = this.onViewCreatedTime;
            long jMax = Math.max(j14, tabSelectedTime);
            if (this.pageUsableTimeTracked || j14 <= 0) {
                lValueOf = null;
            } else {
                this.pageUsableTimeTracked = true;
                lValueOf = Long.valueOf(System.currentTimeMillis() - jMax);
            }
            AnalyticsLogger.DefaultImpls.logPageLoad$default(this.analyticsLogger, analytics, lValueOf, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInfoSnackbar(String text) {
        showSnackbar(new SDUIToast.SDUIInfoToast(null, text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOfflineError() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124641(null), 3, null);
    }

    private final void showSnackbar(SDUIToast toast) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124651(toast, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showToast(com.expedia.bookings.data.sdui.SDUIToast r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.C124661
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showToast$1 r0 = (com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.C124661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showToast$1 r0 = new com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$showToast$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.L$1
            r6 = r5
            com.expedia.bookings.data.sdui.SDUIToast r6 = (com.expedia.bookings.data.sdui.SDUIToast) r6
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl r5 = (com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl) r5
            kotlin.ResultKt.m122984b(r7)
            goto L53
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.m122984b(r7)
            aw3.d0<com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel> r7 = r5._displaySnackbarMessage
            com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory r2 = r5.tripsSnackbarViewModelFactory
            com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel r2 = r2.create(r6, r4, r4)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            com.expedia.bookings.data.sdui.SDUIAnalytics r6 = r6.getImpressionTracking()
            if (r6 == 0) goto L5f
            com.expedia.bookings.analytics.AnalyticsLogger r5 = r5.analyticsLogger
            r7 = 2
            com.expedia.bookings.analytics.AnalyticsLogger.DefaultImpls.logEvent$default(r5, r6, r4, r7, r4)
        L5f:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.showToast(com.expedia.bookings.data.sdui.SDUIToast, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnackbarViewModel toast$lambda$2(TripsViewItems tripsViewItems) {
        if (tripsViewItems != null) {
            return tripsViewItems.getToast();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceViewOnClickListenerC81572k toolbar$lambda$1(TripsViewItems tripsViewItems) {
        if (tripsViewItems != null) {
            return tripsViewItems.getTopNav();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsViewItems tripsView$lambda$0(EGResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (TripsViewItems) it.getData();
    }

    private final void updateAppReviewPrefs(CreateTripAppReviewState prefValue) {
        this.sharedPreferences.edit().putInt(Constants.IS_TRIP_CREATED, prefValue.ordinal()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.expedia.bookings.data.sdui.SDUIPageInfo] */
    public final boolean updateDisplayLoading(EGResult<TripsViewItems> result) {
        if (result instanceof EGResult.Loading) {
            if (this.initialLoadComplete) {
                TripsViewItems tripsViewItems = (TripsViewItems) ((EGResult.Loading) result).getData();
                List<AbstractC36062d<?>> listItems = tripsViewItems != null ? tripsViewItems.getListItems() : null;
                if (listItems == null) {
                    listItems = C41063f.m123527n();
                }
                if (!areItemsEmpty(listItems) || Intrinsics.m123810e(this._displaySwipeUpLoading.m18665f(), Boolean.TRUE)) {
                    return false;
                }
            }
            return true;
        }
        if (!(result instanceof EGResult.Success) && !(result instanceof EGResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        this._displaySwipeUpLoading.mo18675p(Boolean.FALSE);
        this.initialLoadComplete = true;
        C4103j0<SDUIPageInfo> c4103j0 = this._invokeQualtrics;
        TripsViewItems data = result.getData();
        c4103j0.mo18675p(result instanceof EGResult.Success ? data != null ? data.getSurveyInputInfo() : null : null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.bookings.platformfeatures.result.DisplayError updateError(com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.sdui.TripsViewItems> r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.getData()
            com.expedia.bookings.sdui.TripsViewItems r0 = (com.expedia.bookings.sdui.TripsViewItems) r0
            r1 = 0
            if (r0 == 0) goto Le
            java.util.List r0 = r0.getListItems()
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 != 0) goto L15
            java.util.List r0 = kotlin.collections.C41063f.m123527n()
        L15:
            com.expedia.bookings.tnl.TnLEvaluator r2 = r5.tnLEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r3 = com.expedia.bookings.data.tnl.TnLMVTValue.TRIPS_OFFLINE_APP_TO_AND_TID
            r4 = 1
            boolean r2 = r2.isVariant(r3, r4)
            if (r2 == 0) goto L37
            boolean r5 = r0.isEmpty()
            if (r5 == 0) goto L35
            java.lang.Object r5 = r6.getData()
            com.expedia.bookings.sdui.TripsViewItems r5 = (com.expedia.bookings.sdui.TripsViewItems) r5
            if (r5 == 0) goto L32
            x43.k r1 = r5.getTopNav()
        L32:
            if (r1 != 0) goto L35
            goto L3b
        L35:
            r4 = 0
            goto L3b
        L37:
            boolean r4 = r5.areItemsEmpty(r0)
        L3b:
            boolean r5 = r6 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
            if (r5 == 0) goto L47
            if (r4 == 0) goto L47
            com.expedia.bookings.platformfeatures.result.DisplayError$Visible r5 = new com.expedia.bookings.platformfeatures.result.DisplayError$Visible
            r5.<init>(r7)
            return r5
        L47:
            com.expedia.bookings.platformfeatures.result.DisplayError$Hidden r5 = com.expedia.bookings.platformfeatures.result.DisplayError.Hidden.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.updateError(com.expedia.bookings.platformfeatures.result.EGResult, java.lang.String):com.expedia.bookings.platformfeatures.result.DisplayError");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updatePriceAlertStatus$lambda$15(TripsFragmentViewModelImpl tripsFragmentViewModelImpl, PriceAlertActionData priceAlertActionData) {
        SDUIToast toast = priceAlertActionData.getToast();
        Intrinsics.m123813h(toast, "null cannot be cast to non-null type com.expedia.bookings.data.sdui.SDUIToast");
        tripsFragmentViewModelImpl.showSnackbar(toast);
        return Unit.f159932a;
    }

    private final void updateSharedPreferencesForShowingInAppReviewPrompt() {
        this.sharedPreferences.edit().putBoolean(this.userHasSeenInAppReviewPromptKey, true).apply();
        this.sharedPreferences.edit().putLong(this.lastInAppReviewPromptShownKey, this.dateTimeSource.now().getMillis()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object upgradeBreakfast(final LodgingBreakfastUpgradeAction lodgingBreakfastUpgradeAction, Continuation<? super Unit> continuation) {
        Object objCollect = this.tripsRepo.reservationBreakfastUpgrade(lodgingBreakfastUpgradeAction.getTripId(), lodgingBreakfastUpgradeAction.getOptions(), lodgingBreakfastUpgradeAction.getLodgingInput()).collect(new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.upgradeBreakfast.2
            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((EGResult<PrepareChangeCheckoutMutation.Data>) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(EGResult<PrepareChangeCheckoutMutation.Data> eGResult, Continuation<? super Unit> continuation2) {
                if (!(eGResult instanceof EGResult.Error)) {
                    if (eGResult instanceof EGResult.Loading) {
                        TripsFragmentViewModelImpl.this.handleLoadingState(eGResult, LoadingType.BLOCK_UI);
                    } else {
                        if (!(eGResult instanceof EGResult.Success)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        TripsFragmentViewModelImpl.this.handleLoadingState(eGResult, LoadingType.BLOCK_UI);
                        EGResult.Success success = (EGResult.Success) eGResult;
                        String checkoutUrl = ((PrepareChangeCheckoutMutation.Data) success.getData()).getPrepareChangeCheckout().getCheckoutUrl();
                        PrepareChangeCheckoutMutation.Error error = ((PrepareChangeCheckoutMutation.Data) success.getData()).getPrepareChangeCheckout().getError();
                        if (error != null) {
                            List<PrepareChangeCheckoutMutation.DisplayAnalytic> listM256123a = error.m256123a();
                            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM256123a, 10));
                            Iterator<T> it = listM256123a.iterator();
                            while (it.hasNext()) {
                                arrayList.add(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(((PrepareChangeCheckoutMutation.DisplayAnalytic) it.next()).getUisPrimeClientSideAnalytics(), SDUIEventType.IMPRESSION));
                            }
                            TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                            Iterator<T> it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                AnalyticsLogger.DefaultImpls.logEvent$default(tripsFragmentViewModelImpl.analyticsLogger, (SDUIAnalytics) it4.next(), null, 2, null);
                            }
                            TripsFragmentViewModelImpl.this.showInfoSnackbar(error.getHeading());
                        } else if (checkoutUrl != null) {
                            TripsFragmentViewModelImpl.this.handleRedirectToWeb(lodgingBreakfastUpgradeAction.getView(), checkoutUrl);
                        }
                    }
                }
                return Unit.f159932a;
            }
        }, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void consultBookingStatus(@NotNull String tripViewId, @NotNull String tripItemId, List<String> segments, boolean isItemDetailsAndExperimentIsEnable) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C124521(isItemDetailsAndExperimentIsEnable, this, tripViewId, tripItemId, segments, null), 2, null);
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC5605i0<SDUITripsAddToCalendarEventAttributes> getAddToCalendar() {
        return this.addToCalendar;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Unit>> getCollectFirstVisibleViewTag() {
        return this.collectFirstVisibleViewTag;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Unit>> getCollectLastVisibleViewTag() {
        return this.collectLastVisibleViewTag;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Integer>> getCollectViewTagAtPositionIfVisible() {
        return this.collectViewTagAtPositionIfVisible;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Boolean> getDisplayAppReviewPrompt() {
        return this.displayAppReviewPrompt;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<DisplayError> getDisplayError() {
        return this.displayError;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getDisplayLoading() {
        return this.displayLoading;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Integer> getDisplaySnackbar() {
        return this.displaySnackbar;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getDisplaySwipeUpLoading() {
        return this.displaySwipeUpLoading;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<List<TripsFabViewModel>> getFab() {
        return this.fab;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC5605i0<StateShareParams> getInviteToTrip() {
        return this._inviteToTrip;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<SDUIPageInfo> getInvokeQualtrics() {
        return this.invokeQualtrics;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<TripsAction>> getLaunchDeeplink() {
        return this.launchDeeplink;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<List<AbstractC36062d<?>>> getListItems() {
        return this.listItems;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Boolean>> getLoginStateChanged() {
        return this.loginStateChanged;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<TripsAction>> getNavigate() {
        return this.navigate;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkAvailable() {
        return this.$$delegate_0.getOnNetworkAvailable();
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkLost() {
        return this.$$delegate_0.getOnNetworkLost();
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkUnavailable() {
        return this.$$delegate_0.getOnNetworkUnavailable();
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<String> getOpenWalletApp() {
        return this.openWalletApp;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getRequestCalendarPermission() {
        return this.requestCalendarPermission;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getShouldDetectScreenshot() {
        return this.shouldDetectScreenshot;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC53426d3<Boolean> getShowToolbarTitleState() {
        return this.showToolbarTitleState;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Integer>> getSmoothScrollToPosition() {
        return this.smoothScrollToPosition;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Long> getTimeStamp() {
        return this.timeStamp;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<SnackbarViewModel> getToast() {
        return this.toast;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<InterfaceViewOnClickListenerC81572k> getToolbar() {
        return this.toolbar;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public String getTripShareLobInfo() {
        return this.tripShareLobInfo;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public String getTripShareRefIdInfo() {
        return this.tripShareRefIdInfo;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void handleDeepLinkStack(@NotNull List<? extends TripsViewArgs> stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        if (this.deepLinkStackHandled || stack.isEmpty()) {
            return;
        }
        this.deepLinkStackHandled = true;
        this._launchDeeplink.mo18675p(new Event<>(new TripsAction.TripsViewAction((TripsViewArgs) CollectionsKt.m123361v0(stack), stack.size() > 1 ? stack.subList(1, stack.size()) : C41063f.m123527n(), false, zy4.f207977h)));
    }

    public final void handleSideEffect(@NotNull SDUITripsSideEffect sideEffect, @NotNull EGResult<?> result) {
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        Intrinsics.checkNotNullParameter(result, "result");
        SDUIToast toast = sideEffect.getToast();
        if (toast != null) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new TripsFragmentViewModelImpl$handleSideEffect$1$1(this, toast, null), 3, null);
        }
        SDUITripsAction action = sideEffect.getAction();
        if (action != null) {
            handleActionResult(this.tripsActionFactory.create(action), result);
        }
        SDUITripsChangeSaveItemState changeSaveItemState = sideEffect.getChangeSaveItemState();
        if (changeSaveItemState != null) {
            getEgSignalProvider().publish(new C74245j0(new C74245j0.Payload(changeSaveItemState.getToggleState(), changeSaveItemState.getSaveItemId())));
        }
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void inAppReviewTrackingTripBoardCreationImpression() {
        updateSharedPreferencesForShowingInAppReviewPrompt();
        this.inAppReviewTracking.trackPromptShownInTripBoardCreation();
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    /* renamed from: isAdaptiveLayoutExperimentVariant, reason: from getter */
    public boolean getIsAdaptiveLayoutExperimentVariant() {
        return this.isAdaptiveLayoutExperimentVariant;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public AbstractC4088e0<Boolean> isInAModalActivity() {
        return this.isInAModalActivity;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5625s0<Boolean> isOnline() {
        return this.$$delegate_0.isOnline();
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void logNonFatalError(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.exceptionLogger.logException(exception);
    }

    @Override // com.expedia.bookings.androidcommon.utils.ViewTagLogger
    public void logTag(int viewId, Object tag) {
        if (!(tag instanceof SDUIImpressionAnalytics) || this.impressionTags.contains(tag)) {
            return;
        }
        this.impressionTags.add(tag);
        SDUIImpressionAnalytics sDUIImpressionAnalytics = (SDUIImpressionAnalytics) tag;
        AnalyticsLogger.DefaultImpls.logImpression$default(this.analyticsLogger, sDUIImpressionAnalytics, null, 2, null);
        SDUIClickstreamAnalytics clickstreamAnalytics = sDUIImpressionAnalytics.getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            this.tripsClickStreamTracking.trackTripsRecommendationModulePresented(clickstreamAnalytics);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.expedia.bookings.androidcommon.navigation.TripsAction$DeepLinkAction] */
    public final void navigate(@NotNull TripsAction.TripsViewAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.getHistoryUpdate() == zy4.f207976g) {
            action = new TripsAction.DeepLinkAction(action.getArgs());
        }
        this.tripsNavigationEventProducer.navigate(action);
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel, kotlin.InterfaceC7554s
    public void onBind(@NotNull AbstractC36062d<?> item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        this._collectViewTagAtPositionIfVisible.mo18675p(new Event<>(Integer.valueOf(position)));
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.compositeDisposable.dispose();
        this.signalDisposables.dispose();
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void onDestroyView() {
        this.dialogSubscriptions.m264282e();
        InterfaceC84046b2 interfaceC84046b2 = this.tripsDrawerActionObserverJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b22 = this.lodgingUpgradesObserverJob;
        if (interfaceC84046b22 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        }
        getEgSignalProvider().publish(new C74243i0());
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void onScrollChanged(int scrollY, int oldScrollY) {
        int i14 = scrollY - oldScrollY;
        if (i14 > 0) {
            this._collectLastVisibleViewTag.mo18675p(new Event<>(Unit.f159932a));
        } else if (i14 < 0) {
            this._collectFirstVisibleViewTag.mo18675p(new Event<>(Unit.f159932a));
        }
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void onViewCreated() {
        this.onViewCreatedTime = System.currentTimeMillis();
        InterfaceC83962c interfaceC83962cSubscribe = this.tripsDrawerDismissObserver.watch().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.onViewCreated.1
            @Override // zs3.InterfaceC88517g
            public final void accept(TripsAction tripsAction) {
                if (!TnLEvaluator.DefaultImpls.isVariant$default(TripsFragmentViewModelImpl.this.tnLEvaluator, TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2, false, 2, null)) {
                    TripsFragmentViewModelImpl tripsFragmentViewModelImpl = TripsFragmentViewModelImpl.this;
                    Intrinsics.m123812g(tripsAction);
                    tripsFragmentViewModelImpl.handleTripsDrawerAction(tripsAction);
                } else {
                    InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572kM18665f = TripsFragmentViewModelImpl.this.getToolbar().m18665f();
                    if (GenericExtensionKt.isNotNull(interfaceViewOnClickListenerC81572kM18665f != null ? interfaceViewOnClickListenerC81572kM18665f.getRightActionItem() : null)) {
                        TripsFragmentViewModelImpl tripsFragmentViewModelImpl2 = TripsFragmentViewModelImpl.this;
                        Intrinsics.m123812g(tripsAction);
                        tripsFragmentViewModelImpl2.handleTripsDrawerAction(tripsAction);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.dialogSubscriptions);
        InterfaceC83962c interfaceC83962cSubscribe2 = this.tripsDialogDismissObserver.watch().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.onViewCreated.2

            /* compiled from: TripsFragmentViewModelImpl.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$2$1", m123675f = "TripsFragmentViewModelImpl.kt", m123676l = {582}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl$onViewCreated$2$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ TripsDialogButtonAction $it;
                int label;
                final /* synthetic */ TripsFragmentViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TripsDialogButtonAction tripsDialogButtonAction, TripsFragmentViewModelImpl tripsFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$it = tripsDialogButtonAction;
                    this.this$0 = tripsFragmentViewModelImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$it, this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        if (this.$it instanceof TripsCancellationAction) {
                            this.this$0.performanceTracker.trackItemCancellation();
                        }
                        TripsDialogActionHandler tripsDialogActionHandler = this.this$0.tripsDialogActionHandler;
                        TripsDialogButtonAction tripsDialogButtonAction = this.$it;
                        Intrinsics.m123812g(tripsDialogButtonAction);
                        InterfaceC5604i<EGResult<?>> interfaceC5604iHandleObserved = tripsDialogActionHandler.handleObserved(tripsDialogButtonAction);
                        final TripsDialogButtonAction tripsDialogButtonAction2 = this.$it;
                        final TripsFragmentViewModelImpl tripsFragmentViewModelImpl = this.this$0;
                        InterfaceC5606j<? super EGResult<?>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.triplist.TripsFragmentViewModelImpl.onViewCreated.2.1.1
                            @Override // aw3.InterfaceC5606j
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((EGResult<?>) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(EGResult<?> eGResult, Continuation<? super Unit> continuation) {
                                Pair pair = tripsDialogButtonAction2 instanceof TripsCancellationAction ? new Pair(LoadingType.BLOCK_UI, Boxing.m123669a(true)) : new Pair(LoadingType.DEFAULT, Boxing.m123669a(false));
                                LoadingType loadingType = (LoadingType) pair.m122967a();
                                boolean zBooleanValue = ((Boolean) pair.m122968b()).booleanValue();
                                tripsFragmentViewModelImpl.handleLoadingState(eGResult, loadingType);
                                tripsFragmentViewModelImpl.handleMutationResponse(eGResult, zBooleanValue);
                                return Unit.f159932a;
                            }
                        };
                        this.label = 1;
                        if (interfaceC5604iHandleObserved.collect(interfaceC5606j, this) == objM68194g) {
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
            public final void accept(TripsDialogButtonAction tripsDialogButtonAction) {
                C84086k.m264625d(C4089e1.m18680a(TripsFragmentViewModelImpl.this), null, null, new AnonymousClass1(tripsDialogButtonAction, TripsFragmentViewModelImpl.this, null), 3, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.dialogSubscriptions);
        this.tripsDrawerActionObserverJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124623(null), 3, null);
        handleLodgingUpgrades();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C124634(null), 3, null);
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void refresh(@NotNull TripsViewArgs args, boolean fromSwipeUp) {
        Intrinsics.checkNotNullParameter(args, "args");
        this._displaySwipeUpLoading.mo18675p(Boolean.valueOf(fromSwipeUp));
        if (!this.initialLoadComplete || fromSwipeUp) {
            observeForErrorSnackbar(fromSwipeUp);
        }
        this.args.mo18675p(args);
        this.wishlistRouter.onRefresh();
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void setIsInAModalActivity(boolean inAModalActivity) {
        this._isInAModalActivity.mo18675p(Boolean.valueOf(inAModalActivity));
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void setToolbarTitleState(boolean status) {
        this._showToolbarTitleState.setValue(Boolean.valueOf(status));
    }

    public void setTripShareLobInfo(String str) {
        this.tripShareLobInfo = str;
    }

    public void setTripShareRefIdInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripShareRefIdInfo = str;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    public void trackInviteToYourTripError() {
        this.growthTracking.trackInviteToYourTripError();
    }

    public final void updatePriceAlertStatus(@NotNull EGResult<?> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Object data = result.getData();
        Intrinsics.m123813h(data, "null cannot be cast to non-null type com.expedia.bookings.sdui.triplist.PriceAlertActionData");
        final PriceAlertActionData priceAlertActionData = (PriceAlertActionData) data;
        if (priceAlertActionData.getDialogAction() == null) {
            SDUIToast toast = priceAlertActionData.getToast();
            Intrinsics.m123813h(toast, "null cannot be cast to non-null type com.expedia.bookings.data.sdui.SDUIToast");
            showSnackbar(toast);
        } else {
            SDUIRequestNotificationPermissionViewModel requestPermissionVM = getRequestPermissionVM();
            if (requestPermissionVM != null) {
                requestPermissionVM.requestNotificationPermission(new Function0() { // from class: com.expedia.bookings.sdui.triplist.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripsFragmentViewModelImpl.updatePriceAlertStatus$lambda$15(this.f49093d, priceAlertActionData);
                    }
                });
            }
        }
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public C4103j0<Boolean> getDisplayFullScreenLoading() {
        return this.displayFullScreenLoading;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public C4103j0<Boolean> getDisplayMutationLoading() {
        return this.displayMutationLoading;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsFragmentViewModel
    @NotNull
    public InterfaceC5595d0<SnackbarViewModel> getDisplaySnackbarMessage() {
        return this.displaySnackbarMessage;
    }
}
