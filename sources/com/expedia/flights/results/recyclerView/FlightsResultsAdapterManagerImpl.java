package com.expedia.flights.results.recyclerView;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.data.FlightsBRLResultState;
import com.expedia.flights.data.PackageCrossSellState;
import com.expedia.flights.data.StepIndicatorState;
import com.expedia.flights.network.data.FlightsResultsBanner;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModelImpl;
import com.expedia.flights.results.recyclerView.dataModels.FlightsBargainFareListingViewHolderData;
import com.expedia.flights.results.recyclerView.dataModels.FlightsStandardFareListingViewHolderData;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSCIndexMapper;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.search.params.FlightsSponsoredContentType;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.FlightsResultsViewTypes;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import j62.NearbyAirportsCardData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k62.NearbyAirportsSheetData;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import md0.b41;
import md0.t91;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p415lq.FlightsHeaderListing;
import p43.PriceLockUp;
import p43.StepIndicatorData;
import p714wr.FlightsBargainFareOffer;
import p714wr.FlightsCarryOverFiltersCard;
import p714wr.FlightsCrossSellMessage;
import p714wr.FlightsListingMessagingCard;
import p714wr.FlightsSponsoredContentAd;
import p714wr.FlightsStandardOffer;
import p813zj.InsurtechPrimingCardListing;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: FlightsResultsAdapterManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010\u001cJ\u000f\u0010+\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010\u0019J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u001cJ\"\u00101\u001a\u0004\u0018\u0001002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u0002002\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b5\u0010'J\u0017\u00106\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b6\u0010'J\u000f\u00107\u001a\u00020\"H\u0016¢\u0006\u0004\b7\u0010$J\u000f\u00108\u001a\u00020\u0017H\u0016¢\u0006\u0004\b8\u0010\u0019J\u0017\u0010:\u001a\u00020\u00172\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b:\u0010)J\u0017\u0010;\u001a\u00020\u00172\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b;\u0010)J\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020\"0<H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0017H\u0016¢\u0006\u0004\b?\u0010\u0019J\u000f\u0010@\u001a\u00020\u0017H\u0016¢\u0006\u0004\b@\u0010\u0019J\u001f\u0010C\u001a\u00020\u00172\u0006\u0010A\u001a\u00020-2\u0006\u0010B\u001a\u00020\u000fH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0017H\u0016¢\u0006\u0004\bE\u0010\u0019J\u000f\u0010F\u001a\u00020\u0017H\u0016¢\u0006\u0004\bF\u0010\u0019J\u001d\u0010I\u001a\u00020\u00172\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00170GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00172\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\u00020\u00172\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0<H\u0016¢\u0006\u0004\bS\u0010TJ\u0011\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010S\u001a\u00020\u00172\u0006\u0010X\u001a\u00020UH\u0016¢\u0006\u0004\bS\u0010YJ\u0017\u0010\\\u001a\u00020\u00172\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]J\u001b\u0010`\u001a\u00020\u00172\n\u0010_\u001a\u00060\"j\u0002`^H\u0016¢\u0006\u0004\b`\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010gR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010hR(\u0010l\u001a\u0010\u0012\f\u0012\n k*\u0004\u0018\u00010j0j0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR4\u0010r\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020q k*\n\u0012\u0004\u0012\u00020q\u0018\u00010p0p0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010m\u001a\u0004\bs\u0010oRL\u0010w\u001a4\u00120\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020v0t k*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020v0t\u0018\u00010p0p0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010m\u001a\u0004\bx\u0010oR(\u0010z\u001a\u0010\u0012\f\u0012\n k*\u0004\u0018\u00010y0y0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bz\u0010m\u001a\u0004\b{\u0010oR$\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010}0|8\u0016X\u0096\u0004¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R5\u0010\u0089\u0001\u001a \u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000f0\u0087\u0001j\u000f\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000f`\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R\u001c\u0010\u001e\u001a\t\u0012\u0004\u0012\u00020\u000f0\u008f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0090\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R'\u0010\u0095\u0001\u001a\u0010\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020v\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010¥\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0019\u0010§\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¦\u0001R\u0017\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b[\u0010¨\u0001R\u001f\u0010«\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0005\b«\u0001\u0010\u001cR\u001f\u0010\u00ad\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¬\u0001\u0010ª\u0001\u001a\u0005\b\u00ad\u0001\u0010\u001cR!\u0010²\u0001\u001a\u00030®\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010ª\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001a\u0010´\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\"\u0010_\u001a\u00060\"j\u0002`^8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¶\u0001\u0010ª\u0001\u001a\u0005\b·\u0001\u0010$R.\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010G8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\bH\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0005\b»\u0001\u0010JR\u0019\u0010¼\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¦\u0001R\u0019\u0010½\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¦\u0001R\u0019\u0010¾\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¦\u0001R\u0019\u0010¿\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¦\u0001R\u0019\u0010À\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¦\u0001R\u0019\u0010Á\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010¦\u0001R\u0019\u0010Â\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¦\u0001R'\u0010Å\u0001\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0005\u0012\u00030Ä\u00010Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0016\u0010Ê\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010\u001cR\u0016\u0010Ë\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u001cR\u0016\u0010Í\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u0010$R\u0016\u0010Ï\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010$R\u0016\u0010Ñ\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010$R\u0016\u0010Ó\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010$R\u0016\u0010Õ\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010$R\u0016\u0010×\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0001\u0010$R\u0016\u0010Ù\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010\u001cR\u0016\u0010Û\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010\u001cR\u001f\u0010Þ\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ü\u0001\u0018\u00010<8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010>¨\u0006ß\u0001"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapterManagerImpl;", "Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapterManager;", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "resultsTrackingProvider", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "customerNotificationTracking", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "sharedViewModel", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "priceAlertTracking", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lvt3/a;", "", "upsellSliceMonitor", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "pageIdentityProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "<init>", "(Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/tnl/TnLEvaluator;Lvt3/a;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "", "initFlexSearchCount", "()V", "initCrossSellCardCount", "shouldShowManagedBannerAndNotPackagesFlow", "()Z", "isLoggedIn", "shouldShowManagedBanner", "(Z)Z", "isOneKeyExperimentEnabledForEMBanner", "onDataReceived", "", "getOfferCount", "()I", "position", "getListingResultIndex", "(I)I", "updateLastSeenOffer", "(I)V", "isStepIndicatorDataAvailable", "trackAllDisplayedCards", "checkFlexVisibility", "", "offerId", "isBargainFare", "", "getDataForOfferId", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataForIndex", "(I)Ljava/lang/Object;", "getViewType", "getSectionPosition", "getTotalCount", "setupPriceAlertStatusSubscription", "numberOfListItemsNeeded", "setupOneKeyLoyaltyCardCount", "setupPriceInsightsCardCount", "", "getDataViewTypeList", "()Ljava/util/List;", "removeFlexSearchComponent", "addFlexSearchComponent", Element.JSON_PROPERTY_KEY, "isExpanded", "toggleExpandElements", "(Ljava/lang/String;Z)V", "setupBookingServicingCard", "dispose", "Lkotlin/Function0;", "onQuickFilterLoaded", "setupQuickFilter", "(Lkotlin/jvm/functions/Function0;)V", "shouldShowQualtricsSurvey", "(I)Z", "Lcom/expedia/flights/data/FlightsBRLResultState;", "data", "setFlightsBRLResultData", "(Lcom/expedia/flights/data/FlightsBRLResultState;)V", "Lwr/cf$x;", "onViewedAnalyticsList", "sendImpression", "(Ljava/util/List;)V", "Llq/q2;", "getBestSortDisplayedAnalyticsData", "()Llq/q2;", "flightsAnalytics", "(Llq/q2;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setFlightsNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lvt3/a;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "Lvt3/b;", "Lcom/expedia/flights/search/params/FlightsSearch;", "kotlin.jvm.PlatformType", "dataSubject", "Lvt3/b;", "getDataSubject", "()Lvt3/b;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lp43/c;", "stepIndicatorDataSubject", "getStepIndicatorDataSubject", "Lkotlin/Pair;", "Lj62/a;", "Lk62/b;", "packagesNearbyAirportsDataSubject", "getPackagesNearbyAirportsDataSubject", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotificationDataSubject", "getCustomerNotificationDataSubject", "Law3/e0;", "Lcom/expedia/flights/search/params/FlightSCIndexMapper;", "sponsoredContentFlightsBRLPlacement", "Law3/e0;", "getSponsoredContentFlightsBRLPlacement", "()Law3/e0;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "expandedListings", "Ljava/util/HashMap;", "", "dataViewTypeList", "Ljava/util/List;", "dataSectionList", "Ln0/i1;", "Ln0/i1;", "flightSearchData", "Lcom/expedia/flights/search/params/FlightsSearch;", "stepIndicatorData", "Lp43/c;", "nearbyAirportsCardData", "Lkotlin/Pair;", "flightsBRLData", "Lcom/expedia/flights/data/FlightsBRLResultState;", "Lcom/expedia/flights/data/PackageCrossSellState;", "packageCrossSellState", "Lcom/expedia/flights/data/PackageCrossSellState;", "Lcom/expedia/flights/data/StepIndicatorState;", "stepIndicatorState", "Lcom/expedia/flights/data/StepIndicatorState;", "customerNotificationData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "lastSeenOffer", "Ljava/lang/Integer;", "showFlex", "Z", "bookingServicingCardCount", "I", "quickFilterCount", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "isOneKeyLoyaltyFeatureToggleEnabled$delegate", "Lkotlin/Lazy;", "isOneKeyLoyaltyFeatureToggleEnabled", "isFlightsBRLEnabled$delegate", "isFlightsBRLEnabled", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking$delegate", "getResultsTracking", "()Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking", "", "legNumberSetter", "Ljava/lang/Number;", "legNumber$delegate", "getLegNumber", "Lkotlin/jvm/functions/Function0;", "getOnQuickFilterLoaded", "()Lkotlin/jvm/functions/Function0;", "setOnQuickFilterLoaded", "stepIndicatorCount", "priceAlertCount", "priceInsightsCardItemCount", "oneKeyLoyaltyCardItemCount", "flexSearchCount", "crossSellCardCount", "loadingSpinnerCount", "", "Lcom/expedia/flights/results/recyclerView/dataModels/FlightsStandardFareListingViewHolderData;", "standardFareListingResult", "Ljava/util/Map;", "Lcom/expedia/flights/results/recyclerView/dataModels/FlightsBargainFareListingViewHolderData;", "bargainOfferData", "Lcom/expedia/flights/results/recyclerView/dataModels/FlightsBargainFareListingViewHolderData;", "isFlightsFlexGridV2AuthEnabled", "isFlightsFlexGridV2AndOKUnAuthEnabled", "getPageSubTitleCount", "pageSubTitleCount", "getPageTitleCount", "pageTitleCount", "getNearbyAirportsCardCount", "nearbyAirportsCardCount", "getInstallmentPriceCount", "installmentPriceCount", "getBannerCount", "bannerCount", "getCustomerNotificationCount", "customerNotificationCount", "getRepositionOneKeyBanner", "repositionOneKeyBanner", "getShowOneKeyBannerOnTop", "showOneKeyBannerOnTop", "Lro/c$o;", "getListingResult", "listingResult", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsResultsAdapterManagerImpl implements FlightsResultsAdapterManager {
    public static final int $stable = 8;
    private FlightsBargainFareListingViewHolderData bargainOfferData;
    private int bookingServicingCardCount;

    @NotNull
    private final C83961b compositeDisposable;
    private int crossSellCardCount;
    private CustomerNotificationsData customerNotificationData;

    @NotNull
    private final C78332b<CustomerNotificationsData> customerNotificationDataSubject;

    @NotNull
    private final CustomerNotificationTracking customerNotificationTracking;

    @NotNull
    private final List<Integer> dataSectionList;

    @NotNull
    private final C78332b<FlightsSearch> dataSubject;

    @NotNull
    private final List<Integer> dataViewTypeList;

    @NotNull
    private final HashMap<String, Boolean> expandedListings;
    private int flexSearchCount;
    private FlightsSearch flightSearchData;

    @NotNull
    private FlightsBRLResultState flightsBRLData;

    /* renamed from: isFlightsBRLEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightsBRLEnabled;

    /* renamed from: isOneKeyLoyaltyFeatureToggleEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOneKeyLoyaltyFeatureToggleEnabled;
    private Integer lastSeenOffer;

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legNumber;
    private Number legNumberSetter;
    private int loadingSpinnerCount;
    private FlightsNavigationSource navigationSource;
    private Pair<NearbyAirportsCardData, NearbyAirportsSheetData> nearbyAirportsCardData;
    private Function0<Unit> onQuickFilterLoaded;
    private int oneKeyLoyaltyCardItemCount;

    @NotNull
    private PackageCrossSellState packageCrossSellState;

    @NotNull
    private final C78332b<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> packagesNearbyAirportsDataSubject;

    @NotNull
    private final FlightsPageIdentityProvider pageIdentityProvider;
    private int priceAlertCount;

    @NotNull
    private final FlightsPriceAlertTracking priceAlertTracking;
    private int priceInsightsCardItemCount;
    private int quickFilterCount;

    /* renamed from: resultsTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resultsTracking;

    @NotNull
    private final FlightsResultsTrackingProvider resultsTrackingProvider;

    @NotNull
    private final FlightsSharedViewModel sharedViewModel;

    @NotNull
    private final InterfaceC53449i1<Boolean> shouldShowManagedBanner;
    private boolean showFlex;

    @NotNull
    private final InterfaceC5597e0<FlightSCIndexMapper> sponsoredContentFlightsBRLPlacement;

    @NotNull
    private final Map<String, FlightsStandardFareListingViewHolderData> standardFareListingResult;
    private int stepIndicatorCount;
    private StepIndicatorData stepIndicatorData;

    @NotNull
    private final C78332b<EGResult<StepIndicatorData>> stepIndicatorDataSubject;

    @NotNull
    private StepIndicatorState stepIndicatorState;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final C78331a<Boolean> upsellSliceMonitor;

    @NotNull
    private final UserState userState;

    /* compiled from: FlightsResultsAdapterManagerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lma/m0;", "<anonymous>", "(Lxv3/o0;)Lma/m0;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl$getDataForOfferId$2", m123675f = "FlightsResultsAdapterManagerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl$getDataForOfferId$2 */
    public static final class C149552 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC46486m0>, Object> {
        final /* synthetic */ boolean $isBargainFare;
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C149552(boolean z14, String str, Continuation<? super C149552> continuation) {
            super(2, continuation);
            this.$isBargainFare = z14;
            this.$offerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsResultsAdapterManagerImpl.this.new C149552(this.$isBargainFare, this.$offerId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List listingResult = FlightsResultsAdapterManagerImpl.this.getListingResult();
            if (listingResult == null) {
                return null;
            }
            boolean z14 = this.$isBargainFare;
            String str = this.$offerId;
            if (z14) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listingResult) {
                    if (((AndroidFlightsResultsFlightsSearchQuery.Listing) obj2).getFlightsBargainFareOffer() != null) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((AndroidFlightsResultsFlightsSearchQuery.Listing) it.next()).getFlightsBargainFareOffer());
                }
                return (InterfaceC46486m0) CollectionsKt.firstOrNull(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listingResult) {
                FlightsStandardOffer flightsStandardOffer = ((AndroidFlightsResultsFlightsSearchQuery.Listing) obj3).getFlightsStandardOffer();
                if (Intrinsics.m123810e(flightsStandardOffer != null ? flightsStandardOffer.getOfferIdentifier() : null, str)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((AndroidFlightsResultsFlightsSearchQuery.Listing) it4.next()).getFlightsStandardOffer());
            }
            return (InterfaceC46486m0) CollectionsKt.firstOrNull(arrayList4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC46486m0> continuation) {
            return ((C149552) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsResultsAdapterManagerImpl(@NotNull FlightsResultsTrackingProvider resultsTrackingProvider, @NotNull CustomerNotificationTracking customerNotificationTracking, @NotNull FlightsSharedViewModel sharedViewModel, @NotNull FlightsPriceAlertTracking priceAlertTracking, @NotNull UserState userState, @NotNull TnLEvaluator tnLEvaluator, @NotNull C78331a<Boolean> upsellSliceMonitor, @NotNull FlightsPageIdentityProvider pageIdentityProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(resultsTrackingProvider, "resultsTrackingProvider");
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "customerNotificationTracking");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(priceAlertTracking, "priceAlertTracking");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(upsellSliceMonitor, "upsellSliceMonitor");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        this.resultsTrackingProvider = resultsTrackingProvider;
        this.customerNotificationTracking = customerNotificationTracking;
        this.sharedViewModel = sharedViewModel;
        this.priceAlertTracking = priceAlertTracking;
        this.userState = userState;
        this.tnLEvaluator = tnLEvaluator;
        this.upsellSliceMonitor = upsellSliceMonitor;
        this.pageIdentityProvider = pageIdentityProvider;
        C78332b<FlightsSearch> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dataSubject = c78332bM246056c;
        C78332b<EGResult<StepIndicatorData>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.stepIndicatorDataSubject = c78332bM246056c2;
        C78332b<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.packagesNearbyAirportsDataSubject = c78332bM246056c3;
        C78332b<CustomerNotificationsData> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.customerNotificationDataSubject = c78332bM246056c4;
        this.sponsoredContentFlightsBRLPlacement = C5629u0.m25784a(null);
        this.compositeDisposable = new C83961b();
        this.expandedListings = new HashMap<>();
        this.dataViewTypeList = new ArrayList();
        this.dataSectionList = new ArrayList();
        this.shouldShowManagedBanner = C53513x2.m167685f(Boolean.valueOf(shouldShowManagedBanner(userState.isUserAuthenticated())), null, 2, null);
        this.flightsBRLData = new FlightsBRLResultState(null, null, null, 6, null);
        this.packageCrossSellState = new PackageCrossSellState(null);
        this.stepIndicatorState = StepIndicatorState.Loading.INSTANCE;
        this.showFlex = true;
        this.isOneKeyLoyaltyFeatureToggleEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsResultsAdapterManagerImpl.isOneKeyLoyaltyFeatureToggleEnabled_delegate$lambda$0(this.f52207d));
            }
        });
        this.isFlightsBRLEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsResultsAdapterManagerImpl.isFlightsBRLEnabled_delegate$lambda$1(this.f52208d));
            }
        });
        this.resultsTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsAdapterManagerImpl.resultsTracking_delegate$lambda$2(this.f52209d);
            }
        });
        this.legNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(FlightsResultsAdapterManagerImpl.legNumber_delegate$lambda$3(this.f52210d));
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isUserAuthenticated) {
                Intrinsics.checkNotNullParameter(isUserAuthenticated, "isUserAuthenticated");
                if (isUserAuthenticated.booleanValue()) {
                    FlightsResultsAdapterManagerImpl.this.shouldShowManagedBanner.setValue(Boolean.valueOf(FlightsResultsAdapterManagerImpl.this.shouldShowManagedBanner(isUserAuthenticated.booleanValue())));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, new C83961b());
        InterfaceC83962c interfaceC83962cSubscribe2 = getDataSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightsSearch flightsSearch) {
                FlightsResultsAdapterManagerImpl.this.flightSearchData = flightsSearch;
                FlightsResultsAdapterManagerImpl.this.loadingSpinnerCount = !flightsSearch.getSliceInfo().isLastSlice() ? 1 : 0;
                FlightsResultsAdapterManagerImpl.this.initFlexSearchCount();
                FlightsResultsAdapterManagerImpl.this.initCrossSellCardCount();
                FlightsResultsAdapterManagerImpl.this.trackAllDisplayedCards();
                FlightsResultsAdapterManagerImpl.this.onDataReceived();
                FlightsResultsAdapterManagerImpl.this.upsellSliceMonitor.onNext(Boolean.valueOf(flightsSearch.getSliceInfo().getLastSliceReceived() == b41.f188338l));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe3 = getStepIndicatorDataSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.3
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<StepIndicatorData> eGResult) {
                if (eGResult instanceof EGResult.Success) {
                    EGResult.Success success = (EGResult.Success) eGResult;
                    FlightsResultsAdapterManagerImpl.this.stepIndicatorData = (StepIndicatorData) success.getData();
                    if (!((StepIndicatorData) success.getData()).m186023c().isEmpty() || GenericExtensionKt.isNotNull(((StepIndicatorData) success.getData()).getPriceLockUp())) {
                        FlightsResultsAdapterManagerImpl.this.stepIndicatorCount = 1;
                        FlightsResultsAdapterManagerImpl.this.stepIndicatorState = new StepIndicatorState.Success((StepIndicatorData) success.getData());
                    } else {
                        boolean zIsPackagesFlow = FlightsResultsAdapterManagerImpl.this.sharedViewModel.getSearchHandler().isPackagesFlow(FlightsResultsAdapterManagerImpl.this.getLegNumber());
                        FlightsResultsAdapterManagerImpl.this.stepIndicatorCount = 0;
                        FlightsResultsAdapterManagerImpl.this.stepIndicatorState = zIsPackagesFlow ? new StepIndicatorState.Success((StepIndicatorData) success.getData()) : new StepIndicatorState.Error(new Throwable("Empty Step Indicator Data"));
                    }
                } else if (eGResult instanceof EGResult.Error) {
                    FlightsResultsAdapterManagerImpl.this.stepIndicatorState = new StepIndicatorState.Error(((EGResult.Error) eGResult).getThrowable());
                    FlightsResultsAdapterManagerImpl.this.stepIndicatorCount = 0;
                } else {
                    FlightsResultsAdapterManagerImpl.this.stepIndicatorState = StepIndicatorState.Loading.INSTANCE;
                    FlightsResultsAdapterManagerImpl.this.stepIndicatorCount = 1;
                }
                FlightsResultsAdapterManagerImpl.this.onDataReceived();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe4 = getPackagesNearbyAirportsDataSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.4
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>> eGResult) {
                if (eGResult instanceof EGResult.Success) {
                    FlightsResultsAdapterManagerImpl.this.nearbyAirportsCardData = (Pair) ((EGResult.Success) eGResult).getData();
                    FlightsResultsAdapterManagerImpl.this.onDataReceived();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe5 = getCustomerNotificationDataSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.5
            @Override // zs3.InterfaceC88517g
            public final void accept(CustomerNotificationsData customerNotificationsData) {
                FlightsResultsAdapterManagerImpl.this.customerNotificationData = customerNotificationsData;
                FlightsResultsAdapterManagerImpl.this.onDataReceived();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, getCompositeDisposable());
        this.standardFareListingResult = new LinkedHashMap();
    }

    private final boolean checkFlexVisibility() {
        if (!this.showFlex || isFlightsFlexGridV2AuthEnabled() || isFlightsFlexGridV2AndOKUnAuthEnabled()) {
            return false;
        }
        FlightSearchParams searchParams = this.sharedViewModel.getSearchParams();
        return (searchParams != null ? searchParams.getTripType() : null) == FlightSearchParams.TripType.ONE_WAY;
    }

    private final int getBannerCount() {
        FlightsSearch flightsSearch = this.flightSearchData;
        List<AndroidFlightsResultsFlightsSearchQuery.Banner> banners = flightsSearch != null ? flightsSearch.getBanners() : null;
        return ((banners == null || banners.isEmpty()) ? 1 : 0) ^ 1;
    }

    private final int getCustomerNotificationCount() {
        CustomerNotificationsData customerNotificationsData = this.customerNotificationData;
        String body = customerNotificationsData != null ? customerNotificationsData.getBody() : null;
        return ((body == null || body.length() == 0) ? 1 : 0) ^ 1;
    }

    private final int getInstallmentPriceCount() {
        PriceLockUp priceLockUp;
        AndroidMultiItemStepIndicatorQuery.InstallmentPlan installmentPlan;
        StepIndicatorData stepIndicatorData = this.stepIndicatorData;
        String totalPrice = (stepIndicatorData == null || (priceLockUp = stepIndicatorData.getPriceLockUp()) == null || (installmentPlan = priceLockUp.getInstallmentPlan()) == null) ? null : installmentPlan.getTotalPrice();
        return ((totalPrice == null || totalPrice.length() == 0) ? 1 : 0) ^ 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getLegNumber() {
        return ((Number) this.legNumber.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AndroidFlightsResultsFlightsSearchQuery.Listing> getListingResult() {
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult;
        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listM206222e;
        FlightsSearch flightsSearch = this.flightSearchData;
        ArrayList arrayList = null;
        if (flightsSearch != null && (listingResult = flightsSearch.getListingResult()) != null && (onFlightsLoadedListingResult = listingResult.getOnFlightsLoadedListingResult()) != null && (listM206222e = onFlightsLoadedListingResult.m206222e()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listM206222e) {
                AndroidFlightsResultsFlightsSearchQuery.Listing listing = (AndroidFlightsResultsFlightsSearchQuery.Listing) obj;
                if (listing.getFlightsStandardOffer() != null || listing.getFlightsBargainFareOffer() != null || listing.getFlightsListingMessagingCard() != null || listing.getFlightsCarryOverFiltersCard() != null || listing.getInsurtechPrimingCardListing() != null || listing.getFlightsSponsoredContentAd() != null || listing.getFlightsHeaderListing() != null || ((listing.getFlightsCrossSellMessage() != null && this.crossSellCardCount > 0) || ((listing.getOnFlightsManagedBannerListing() != null && shouldShowManagedBannerAndNotPackagesFlow()) || (listing.getOnFlightsOneKeyBannerListing() != null && isOneKeyLoyaltyFeatureToggleEnabled() && !getShowOneKeyBannerOnTop() && !shouldShowManagedBannerAndNotPackagesFlow())))) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    private final int getListingResultIndex(int position) {
        int pageTitleCount = (((((((((((position - getPageTitleCount()) - getPageSubTitleCount()) - getCustomerNotificationCount()) - getBannerCount()) - this.stepIndicatorCount) - getInstallmentPriceCount()) - this.flexSearchCount) - this.priceInsightsCardItemCount) - (getShowOneKeyBannerOnTop() ? this.oneKeyLoyaltyCardItemCount : 0)) - this.bookingServicingCardCount) - this.quickFilterCount) - getNearbyAirportsCardCount();
        int iIndexOf = this.dataViewTypeList.indexOf(Integer.valueOf(FlightsResultsViewTypes.PriceAlert.ordinal()));
        return (iIndexOf == -1 || position <= iIndexOf) ? pageTitleCount : pageTitleCount - 1;
    }

    private final int getNearbyAirportsCardCount() {
        return this.nearbyAirportsCardData == null ? 0 : 1;
    }

    private final int getOfferCount() {
        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult = getListingResult();
        if (listingResult == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listingResult) {
            AndroidFlightsResultsFlightsSearchQuery.Listing listing = (AndroidFlightsResultsFlightsSearchQuery.Listing) obj;
            if (listing.getFlightsStandardOffer() != null || listing.getFlightsBargainFareOffer() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    private final int getPageSubTitleCount() {
        FlightsSearch flightsSearch = this.flightSearchData;
        return (flightsSearch != null ? flightsSearch.getPageSubTitle() : null) == null ? 0 : 1;
    }

    private final int getPageTitleCount() {
        AndroidFlightsResultsFlightsSearchQuery.PageTitle pageTitle;
        AndroidFlightsResultsFlightsSearchQuery.Title title;
        if (this.sharedViewModel.isFlightsStandalone()) {
            return 0;
        }
        FlightsSearch flightsSearch = this.flightSearchData;
        String shortMessage = (flightsSearch == null || (pageTitle = flightsSearch.getPageTitle()) == null || (title = pageTitle.getTitle()) == null) ? null : title.getShortMessage();
        return (shortMessage == null || shortMessage.length() == 0 || isStepIndicatorDataAvailable()) ? 0 : 1;
    }

    private final boolean getRepositionOneKeyBanner() {
        return !this.sharedViewModel.getSearchHandler().isPackagesFlow(getLegNumber()) && ((this.userState.isUserAuthenticated() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_REPOSITION_ONE_KEY_AUTH_USERS, false, 2, null)) || (!this.userState.isUserAuthenticated() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, false, 2, null)));
    }

    private final FlightsResultsTracking getResultsTracking() {
        return (FlightsResultsTracking) this.resultsTracking.getValue();
    }

    private final boolean getShowOneKeyBannerOnTop() {
        List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> flightsSearchListingHeader;
        AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader flightsSearchListingHeader2;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsSearchListingHeaderContent onFlightsSearchListingHeaderContent;
        if (!getRepositionOneKeyBanner()) {
            return true;
        }
        FlightsSearch flightsSearch = this.flightSearchData;
        return ((flightsSearch == null || (flightsSearchListingHeader = flightsSearch.getFlightsSearchListingHeader()) == null || (flightsSearchListingHeader2 = (AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader) CollectionsKt.firstOrNull(flightsSearchListingHeader)) == null || (onFlightsSearchListingHeaderContent = flightsSearchListingHeader2.getOnFlightsSearchListingHeaderContent()) == null) ? null : onFlightsSearchListingHeaderContent.getType()) == t91.f201399g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initCrossSellCardCount() {
        int i14 = 0;
        if (!this.sharedViewModel.getSearchHandler().isPackagesFlow(getLegNumber()) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_CROSS_SELL_BANNER_FEATURE_GATE, false, 2, null)) {
            i14 = 1;
        }
        this.crossSellCardCount = i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initFlexSearchCount() {
        this.flexSearchCount = checkFlexVisibility() ? 1 : 0;
    }

    private final boolean isFlightsBRLEnabled() {
        return ((Boolean) this.isFlightsBRLEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightsBRLEnabled_delegate$lambda$1(FlightsResultsAdapterManagerImpl flightsResultsAdapterManagerImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsResultsAdapterManagerImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_BRL, false, 2, null);
    }

    private final boolean isFlightsFlexGridV2AndOKUnAuthEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, false, 2, null) && !this.userState.isUserAuthenticated();
    }

    private final boolean isFlightsFlexGridV2AuthEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_AUTH_GLOBAL, false, 2, null);
    }

    private final boolean isOneKeyExperimentEnabledForEMBanner() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ONE_KEY_ANONYMOUS_BEX_ANDROID, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, false, 2, null);
    }

    private final boolean isOneKeyLoyaltyFeatureToggleEnabled() {
        return ((Boolean) this.isOneKeyLoyaltyFeatureToggleEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOneKeyLoyaltyFeatureToggleEnabled_delegate$lambda$0(FlightsResultsAdapterManagerImpl flightsResultsAdapterManagerImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsResultsAdapterManagerImpl.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
    }

    private final boolean isStepIndicatorDataAvailable() {
        return !(this.stepIndicatorState instanceof StepIndicatorState.Error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int legNumber_delegate$lambda$3(FlightsResultsAdapterManagerImpl flightsResultsAdapterManagerImpl) {
        Number number = flightsResultsAdapterManagerImpl.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return number.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDataReceived() {
        int i14;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing;
        FlightsSponsoredContentAd flightsSponsoredContentAd;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing2;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing3;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing4;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing5;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing6;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing7;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing8;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing9;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing10;
        FlightsListingMessagingCard flightsListingMessagingCard;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing11;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing12;
        FlightsBargainFareOffer flightsBargainFareOffer;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing13;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing14;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing15;
        FlightsStandardOffer flightsStandardOffer;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing16;
        FlightsStandardOffer flightsStandardOffer2;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing17;
        AndroidFlightsResultsFlightsSearchQuery.Listing listing18;
        FlightsStandardOffer flightsStandardOffer3;
        this.dataViewTypeList.clear();
        this.dataSectionList.clear();
        this.bargainOfferData = null;
        if (this.priceInsightsCardItemCount > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.PriceInsightsCard.ordinal()));
            this.dataSectionList.add(0);
        }
        if (getCustomerNotificationCount() > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.CustomerNotification.ordinal()));
            this.dataSectionList.add(0);
        }
        if (getBannerCount() > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.Banner.ordinal()));
            this.dataSectionList.add(0);
        }
        if (getNearbyAirportsCardCount() > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.NearbyAirportsCard.ordinal()));
            this.dataSectionList.add(0);
        }
        if (this.stepIndicatorCount > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.StepIndicator.ordinal()));
            this.dataSectionList.add(0);
        }
        if (this.bookingServicingCardCount > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.BookingServicingCard.ordinal()));
            this.dataSectionList.add(0);
        }
        if (getInstallmentPriceCount() > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.KlarnaBanner.ordinal()));
            this.dataSectionList.add(0);
        }
        if (getPageTitleCount() > 0 && !isStepIndicatorDataAvailable() && this.sharedViewModel.isPackagesFlow()) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.ResultPageTitle.ordinal()));
            this.dataSectionList.add(0);
        }
        if (this.quickFilterCount > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.QuickFilter.ordinal()));
            this.dataSectionList.add(1);
            i14 = 1;
        } else {
            i14 = 0;
        }
        if (getShowOneKeyBannerOnTop() && this.oneKeyLoyaltyCardItemCount > 0) {
            if (this.sharedViewModel.getSearchHandler().isPackagesFlow(getLegNumber())) {
                this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.OneKeyLoyaltyCard.ordinal()));
                this.dataSectionList.add(Integer.valueOf(i14));
            } else {
                this.dataViewTypeList.add(0, Integer.valueOf(FlightsResultsViewTypes.OneKeyLoyaltyCard.ordinal()));
                this.dataSectionList.add(0, 0);
            }
        }
        if (this.flexSearchCount > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.FlexSearch.ordinal()));
            this.dataSectionList.add(Integer.valueOf(i14));
        }
        if (getPageSubTitleCount() > 0) {
            if (this.sharedViewModel.isFlightsStandalone()) {
                this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.ResultSubTitleReducedSize.ordinal()));
            } else {
                this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.ResultSubTitle.ordinal()));
            }
            this.dataSectionList.add(Integer.valueOf(i14));
        }
        int size = this.dataViewTypeList.size();
        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult = getListingResult();
        int size2 = listingResult != null ? listingResult.size() : 0;
        for (int i15 = 0; i15 < size2; i15++) {
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult2 = getListingResult();
            String strValueOf = String.valueOf((listingResult2 == null || (listing18 = listingResult2.get(i15)) == null || (flightsStandardOffer3 = listing18.getFlightsStandardOffer()) == null) ? null : Integer.valueOf(flightsStandardOffer3.hashCode()));
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult3 = getListingResult();
            if (((listingResult3 == null || (listing17 = listingResult3.get(i15)) == null) ? null : listing17.getFlightsStandardOffer()) != null) {
                List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult4 = getListingResult();
                if (((listingResult4 == null || (listing16 = listingResult4.get(i15)) == null || (flightsStandardOffer2 = listing16.getFlightsStandardOffer()) == null) ? null : flightsStandardOffer2.getSponsoredAirline()) != null) {
                    this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.SponsoredResultListing.ordinal()));
                } else {
                    this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.ResultListing.ordinal()));
                }
                this.dataSectionList.add(Integer.valueOf(i14));
                List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult5 = getListingResult();
                if (listingResult5 != null && (listing15 = listingResult5.get(i15)) != null && (flightsStandardOffer = listing15.getFlightsStandardOffer()) != null) {
                    Map<String, FlightsStandardFareListingViewHolderData> map = this.standardFareListingResult;
                    Boolean bool = this.expandedListings.get(strValueOf);
                    map.put(strValueOf, new FlightsStandardFareListingViewHolderData(flightsStandardOffer, bool != null ? bool.booleanValue() : false, null, null, 12, null));
                }
            } else {
                List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult6 = getListingResult();
                if (((listingResult6 == null || (listing14 = listingResult6.get(i15)) == null) ? null : listing14.getFlightsBargainFareOffer()) != null) {
                    List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult7 = getListingResult();
                    if (listingResult7 != null && (listing12 = listingResult7.get(i15)) != null && (flightsBargainFareOffer = listing12.getFlightsBargainFareOffer()) != null) {
                        FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = this.bargainOfferData;
                        if (!Intrinsics.m123810e(flightsBargainFareListingViewHolderData != null ? flightsBargainFareListingViewHolderData.getFlightsBargainFareOffer() : null, flightsBargainFareOffer)) {
                            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult8 = getListingResult();
                            FlightsBargainFareOffer flightsBargainFareOffer2 = (listingResult8 == null || (listing13 = listingResult8.get(i15)) == null) ? null : listing13.getFlightsBargainFareOffer();
                            Intrinsics.m123812g(flightsBargainFareOffer2);
                            Boolean bool2 = this.expandedListings.get(strValueOf);
                            this.bargainOfferData = new FlightsBargainFareListingViewHolderData(flightsBargainFareOffer2, bool2 != null ? bool2.booleanValue() : false, null, 4, null);
                        }
                    }
                    this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.BargainFare.ordinal()));
                    this.dataSectionList.add(Integer.valueOf(i14));
                } else {
                    List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult9 = getListingResult();
                    if (((listingResult9 == null || (listing11 = listingResult9.get(i15)) == null) ? null : listing11.getFlightsListingMessagingCard()) != null) {
                        this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.ListingMessage.ordinal()));
                        this.dataSectionList.add(Integer.valueOf(i14));
                        FlightsResultsTracking resultsTracking = getResultsTracking();
                        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult10 = getListingResult();
                        resultsTracking.trackImpression((listingResult10 == null || (listing10 = listingResult10.get(i15)) == null || (flightsListingMessagingCard = listing10.getFlightsListingMessagingCard()) == null) ? null : flightsListingMessagingCard.m254509a());
                    } else {
                        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult11 = getListingResult();
                        if (((listingResult11 == null || (listing9 = listingResult11.get(i15)) == null) ? null : listing9.getFlightsCarryOverFiltersCard()) != null) {
                            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.CarryOverFilter.ordinal()));
                            this.dataSectionList.add(Integer.valueOf(i14));
                        } else {
                            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult12 = getListingResult();
                            if (((listingResult12 == null || (listing8 = listingResult12.get(i15)) == null) ? null : listing8.getInsurtechPrimingCardListing()) != null) {
                                this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.InsurtechPrimingCard.ordinal()));
                                this.dataSectionList.add(Integer.valueOf(i14));
                            } else {
                                List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult13 = getListingResult();
                                if (((listingResult13 == null || (listing7 = listingResult13.get(i15)) == null) ? null : listing7.getOnFlightsManagedBannerListing()) != null) {
                                    this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.ManagedBanner.ordinal()));
                                    this.dataSectionList.add(Integer.valueOf(i14));
                                } else {
                                    List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult14 = getListingResult();
                                    if (((listingResult14 == null || (listing6 = listingResult14.get(i15)) == null) ? null : listing6.getOnFlightsOneKeyBannerListing()) == null || this.oneKeyLoyaltyCardItemCount <= 0 || !getRepositionOneKeyBanner()) {
                                        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult15 = getListingResult();
                                        if (((listingResult15 == null || (listing5 = listingResult15.get(i15)) == null) ? null : listing5.getFlightsHeaderListing()) != null) {
                                            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.FlightsHeaderListing.ordinal()));
                                            this.dataSectionList.add(Integer.valueOf(i14));
                                        } else {
                                            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult16 = getListingResult();
                                            if (((listingResult16 == null || (listing4 = listingResult16.get(i15)) == null) ? null : listing4.getFlightsCrossSellMessage()) == null || this.crossSellCardCount <= 0) {
                                                List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult17 = getListingResult();
                                                if (((listingResult17 == null || (listing2 = listingResult17.get(i15)) == null) ? null : listing2.getFlightsSponsoredContentAd()) != null) {
                                                    this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.FlightsBRLSponsoredContent.ordinal()));
                                                    this.dataSectionList.add(Integer.valueOf(i14));
                                                    List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult18 = getListingResult();
                                                    FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement = (listingResult18 == null || (listing = listingResult18.get(i15)) == null || (flightsSponsoredContentAd = listing.getFlightsSponsoredContentAd()) == null) ? null : flightsSponsoredContentAd.getSponsoredContentPlacement();
                                                    if (sponsoredContentPlacement != null && getSponsoredContentFlightsBRLPlacement().getValue() == null && isFlightsBRLEnabled()) {
                                                        getSponsoredContentFlightsBRLPlacement().setValue(new FlightSCIndexMapper(this.dataViewTypeList.size() - 1, FlightsSponsoredContentType.BRL, sponsoredContentPlacement));
                                                    }
                                                }
                                            } else {
                                                this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.PackageCrossSellCard.ordinal()));
                                                this.dataSectionList.add(Integer.valueOf(i14));
                                                PackageCrossSellState packageCrossSellState = this.packageCrossSellState;
                                                List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult19 = getListingResult();
                                                FlightsCrossSellMessage flightsCrossSellMessage = (listingResult19 == null || (listing3 = listingResult19.get(i15)) == null) ? null : listing3.getFlightsCrossSellMessage();
                                                Intrinsics.m123812g(flightsCrossSellMessage);
                                                this.packageCrossSellState = packageCrossSellState.copy(flightsCrossSellMessage);
                                            }
                                        }
                                    } else {
                                        this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.OneKeyLoyaltyCard.ordinal()));
                                        this.dataSectionList.add(Integer.valueOf(i14));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.priceAlertCount > 0) {
            if (getOfferCount() >= 3) {
                this.dataViewTypeList.add(size + 3, Integer.valueOf(FlightsResultsViewTypes.PriceAlert.ordinal()));
                this.dataSectionList.add(Integer.valueOf(i14));
            } else {
                this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.PriceAlert.ordinal()));
                this.dataSectionList.add(Integer.valueOf(i14));
            }
        }
        if (this.loadingSpinnerCount > 0) {
            this.dataViewTypeList.add(Integer.valueOf(FlightsResultsViewTypes.LoadingSpinner.ordinal()));
            this.dataSectionList.add(Integer.valueOf(i14));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsResultsTracking resultsTracking_delegate$lambda$2(FlightsResultsAdapterManagerImpl flightsResultsAdapterManagerImpl) {
        return flightsResultsAdapterManagerImpl.resultsTrackingProvider.provide(flightsResultsAdapterManagerImpl.getLegNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowManagedBanner(boolean isLoggedIn) {
        if (isLoggedIn) {
            return false;
        }
        return isOneKeyExperimentEnabledForEMBanner() ? TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ANDROID_UNAUTH_ONEKEY_TRAFFIC_MIGRATION_TO_EM_FSR_TOGGLE, false, 2, null) : TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ANDROID_UNAUTH_SIGNIN_MANAGED_BANNER_FSR_TOGGLE, false, 2, null);
    }

    private final boolean shouldShowManagedBannerAndNotPackagesFlow() {
        return this.shouldShowManagedBanner.getValue().booleanValue() && !this.sharedViewModel.getSearchHandler().isPackagesFlow(getLegNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackAllDisplayedCards() {
        if (getCustomerNotificationCount() == 1) {
            this.customerNotificationTracking.trackImpression(this.customerNotificationData, this.pageIdentityProvider.getResultsPageIdentity(getLegNumber()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateLastSeenOffer(int r3) {
        /*
            r2 = this;
            int r3 = r2.getListingResultIndex(r3)
            java.lang.Integer r0 = r2.lastSeenOffer
            if (r0 == 0) goto L17
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.m123813h(r0, r1)
            int r0 = r0.intValue()
            if (r3 <= r0) goto L14
            goto L17
        L14:
            java.lang.Integer r3 = r2.lastSeenOffer
            goto L1b
        L17:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L1b:
            r2.lastSeenOffer = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.updateLastSeenOffer(int):void");
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void addFlexSearchComponent() {
        this.showFlex = true;
        initFlexSearchCount();
        onDataReceived();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void dispose() {
        getCompositeDisposable().dispose();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public FlightsAnalytics getBestSortDisplayedAnalyticsData() {
        AndroidFlightsResultsFlightsSearchQuery.FlightsListingsAnalytics flightsListingsAnalytics;
        AndroidFlightsResultsFlightsSearchQuery.BestSortDisplayedAnalytics bestSortDisplayedAnalytics;
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult;
        FlightsSearch flightsSearch = this.flightSearchData;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult = (flightsSearch == null || (listingResult = flightsSearch.getListingResult()) == null) ? null : listingResult.getOnFlightsLoadedListingResult();
        if (onFlightsLoadedListingResult == null || (flightsListingsAnalytics = onFlightsLoadedListingResult.getFlightsListingsAnalytics()) == null || (bestSortDisplayedAnalytics = flightsListingsAnalytics.getBestSortDisplayedAnalytics()) == null) {
            return null;
        }
        return bestSortDisplayedAnalytics.getFlightsAnalytics();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public C78332b<CustomerNotificationsData> getCustomerNotificationDataSubject() {
        return this.customerNotificationDataSubject;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public Object getDataForIndex(int position) {
        AndroidFlightsResultsFlightsSearchQuery.Listing listing;
        FlightsStandardOffer flightsStandardOffer;
        AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle pageSubTitle;
        PriceLockUp priceLockUp;
        AndroidMultiItemStepIndicatorQuery.InstallmentPlan installmentPlan;
        List<AndroidFlightsResultsFlightsSearchQuery.Banner> banners;
        AndroidFlightsResultsFlightsSearchQuery.Banner banner;
        if (position >= this.dataViewTypeList.size()) {
            return new Object();
        }
        int iIntValue = this.dataViewTypeList.get(position).intValue();
        Integer numValueOf = null;
        flightsResultsBanner = null;
        flightsResultsBanner = null;
        FlightsResultsBanner flightsResultsBanner = null;
        totalPrice = null;
        totalPrice = null;
        String totalPrice = null;
        FlightsNavigationSource flightsNavigationSource = null;
        listM206177a = null;
        List<AndroidFlightsResultsFlightsSearchQuery.Item> listM206177a = null;
        numValueOf = null;
        numValueOf = null;
        if (iIntValue == FlightsResultsViewTypes.ResultListing.ordinal() || iIntValue == FlightsResultsViewTypes.SponsoredResultListing.ordinal()) {
            updateLastSeenOffer(position);
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult = getListingResult();
            if (listingResult != null && (listing = listingResult.get(getListingResultIndex(position))) != null && (flightsStandardOffer = listing.getFlightsStandardOffer()) != null) {
                numValueOf = Integer.valueOf(flightsStandardOffer.hashCode());
            }
            String strValueOf = String.valueOf(numValueOf);
            FlightsStandardFareListingViewHolderData flightsStandardFareListingViewHolderData = this.standardFareListingResult.get(strValueOf);
            if (flightsStandardFareListingViewHolderData == null) {
                return new Object();
            }
            Boolean bool = this.expandedListings.get(strValueOf);
            flightsStandardFareListingViewHolderData.setExpanded(bool != null ? bool.booleanValue() : false);
            return flightsStandardFareListingViewHolderData;
        }
        if (iIntValue == FlightsResultsViewTypes.NearbyAirportsCard.ordinal()) {
            Pair<NearbyAirportsCardData, NearbyAirportsSheetData> pair = this.nearbyAirportsCardData;
            Intrinsics.m123812g(pair);
            return pair;
        }
        if (iIntValue == FlightsResultsViewTypes.ListingMessage.ordinal()) {
            updateLastSeenOffer(position);
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult2 = getListingResult();
            Intrinsics.m123812g(listingResult2);
            FlightsListingMessagingCard flightsListingMessagingCard = listingResult2.get(getListingResultIndex(position)).getFlightsListingMessagingCard();
            Intrinsics.m123812g(flightsListingMessagingCard);
            return flightsListingMessagingCard;
        }
        if (iIntValue == FlightsResultsViewTypes.CarryOverFilter.ordinal()) {
            updateLastSeenOffer(position);
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult3 = getListingResult();
            Intrinsics.m123812g(listingResult3);
            FlightsCarryOverFiltersCard flightsCarryOverFiltersCard = listingResult3.get(getListingResultIndex(position)).getFlightsCarryOverFiltersCard();
            Intrinsics.m123812g(flightsCarryOverFiltersCard);
            return flightsCarryOverFiltersCard;
        }
        if (iIntValue == FlightsResultsViewTypes.BargainFare.ordinal()) {
            updateLastSeenOffer(position);
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult4 = getListingResult();
            Intrinsics.m123812g(listingResult4);
            String strValueOf2 = String.valueOf(listingResult4.get(getListingResultIndex(position)).getFlightsBargainFareOffer());
            FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = this.bargainOfferData;
            Intrinsics.m123812g(flightsBargainFareListingViewHolderData);
            Boolean bool2 = this.expandedListings.get(strValueOf2);
            flightsBargainFareListingViewHolderData.setExpanded(bool2 != null ? bool2.booleanValue() : false);
            return flightsBargainFareListingViewHolderData;
        }
        if (iIntValue == FlightsResultsViewTypes.CustomerNotification.ordinal()) {
            CustomerNotificationsData customerNotificationsData = this.customerNotificationData;
            Intrinsics.m123812g(customerNotificationsData);
            return customerNotificationsData;
        }
        if (iIntValue == FlightsResultsViewTypes.Banner.ordinal()) {
            FlightsSearch flightsSearch = this.flightSearchData;
            if (flightsSearch != null && (banners = flightsSearch.getBanners()) != null && (banner = banners.get(0)) != null) {
                flightsResultsBanner = FlightsSearchGraphQLExtensionsKt.toFlightsResultsBanner(banner);
            }
            Intrinsics.m123812g(flightsResultsBanner);
            return flightsResultsBanner;
        }
        if (iIntValue == FlightsResultsViewTypes.StepIndicator.ordinal()) {
            return this.stepIndicatorState;
        }
        if (iIntValue == FlightsResultsViewTypes.KlarnaBanner.ordinal()) {
            StepIndicatorData stepIndicatorData = this.stepIndicatorData;
            if (stepIndicatorData != null && (priceLockUp = stepIndicatorData.getPriceLockUp()) != null && (installmentPlan = priceLockUp.getInstallmentPlan()) != null) {
                totalPrice = installmentPlan.getTotalPrice();
            }
            return totalPrice == null ? "" : totalPrice;
        }
        if (iIntValue == FlightsResultsViewTypes.ResultPageTitle.ordinal()) {
            FlightsSearch flightsSearch2 = this.flightSearchData;
            Intrinsics.m123812g(flightsSearch2);
            AndroidFlightsResultsFlightsSearchQuery.PageTitle pageTitle = flightsSearch2.getPageTitle();
            Intrinsics.m123812g(pageTitle);
            String shortMessage = pageTitle.getTitle().getShortMessage();
            return shortMessage == null ? "" : shortMessage;
        }
        if (iIntValue == FlightsResultsViewTypes.ResultSubTitle.ordinal() || iIntValue == FlightsResultsViewTypes.ResultSubTitleReducedSize.ordinal()) {
            FlightsSearch flightsSearch3 = this.flightSearchData;
            if (flightsSearch3 != null && (pageSubTitle = flightsSearch3.getPageSubTitle()) != null) {
                listM206177a = pageSubTitle.m206177a();
            }
            return listM206177a == null ? C41063f.m123527n() : listM206177a;
        }
        if (iIntValue == FlightsResultsViewTypes.QuickFilter.ordinal()) {
            FlightsSearchHandler searchHandler = this.sharedViewModel.getSearchHandler();
            int legNumber = getLegNumber();
            FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
            if (flightsNavigationSource2 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                flightsNavigationSource = flightsNavigationSource2;
            }
            return new FlightsQuickFilterViewModelImpl(searchHandler, legNumber, flightsNavigationSource);
        }
        if (iIntValue == FlightsResultsViewTypes.InsurtechPrimingCard.ordinal()) {
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult5 = getListingResult();
            Intrinsics.m123812g(listingResult5);
            InsurtechPrimingCardListing insurtechPrimingCardListing = listingResult5.get(getListingResultIndex(position)).getInsurtechPrimingCardListing();
            Intrinsics.m123812g(insurtechPrimingCardListing);
            return insurtechPrimingCardListing;
        }
        if (iIntValue == FlightsResultsViewTypes.BookingServicingCard.ordinal() || iIntValue == FlightsResultsViewTypes.FlexSearch.ordinal() || iIntValue == FlightsResultsViewTypes.LoadingSpinner.ordinal() || iIntValue == FlightsResultsViewTypes.OneKeyLoyaltyCard.ordinal() || iIntValue == FlightsResultsViewTypes.ManagedBanner.ordinal() || iIntValue == FlightsResultsViewTypes.PriceAlert.ordinal() || iIntValue == FlightsResultsViewTypes.PriceInsightsCard.ordinal()) {
            return new Object();
        }
        if (iIntValue == FlightsResultsViewTypes.PackageCrossSellCard.ordinal()) {
            return this.packageCrossSellState;
        }
        if (iIntValue == FlightsResultsViewTypes.FlightsBRLSponsoredContent.ordinal()) {
            return this.flightsBRLData;
        }
        if (iIntValue != FlightsResultsViewTypes.FlightsHeaderListing.ordinal()) {
            throw new RuntimeException("ViewType not supported/recognised");
        }
        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult6 = getListingResult();
        Intrinsics.m123812g(listingResult6);
        FlightsHeaderListing flightsHeaderListing = listingResult6.get(getListingResultIndex(position)).getFlightsHeaderListing();
        Intrinsics.m123812g(flightsHeaderListing);
        return flightsHeaderListing;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public Object getDataForOfferId(@NotNull String str, boolean z14, @NotNull Continuation<Object> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new C149552(z14, str, null), continuation);
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public C78332b<FlightsSearch> getDataSubject() {
        return this.dataSubject;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public List<Integer> getDataViewTypeList() {
        return this.dataViewTypeList;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public Function0<Unit> getOnQuickFilterLoaded() {
        return this.onQuickFilterLoaded;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public C78332b<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> getPackagesNearbyAirportsDataSubject() {
        return this.packagesNearbyAirportsDataSubject;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public int getSectionPosition(int position) {
        return this.dataSectionList.get(position).intValue();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public InterfaceC5597e0<FlightSCIndexMapper> getSponsoredContentFlightsBRLPlacement() {
        return this.sponsoredContentFlightsBRLPlacement;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    @NotNull
    public C78332b<EGResult<StepIndicatorData>> getStepIndicatorDataSubject() {
        return this.stepIndicatorDataSubject;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public int getTotalCount() {
        int i14 = getShowOneKeyBannerOnTop() ? this.oneKeyLoyaltyCardItemCount : 0;
        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult = getListingResult();
        return (listingResult != null ? listingResult.size() : 0) + getPageTitleCount() + getPageSubTitleCount() + getCustomerNotificationCount() + getBannerCount() + this.stepIndicatorCount + getInstallmentPriceCount() + this.priceAlertCount + this.flexSearchCount + this.priceInsightsCardItemCount + i14 + this.loadingSpinnerCount + this.bookingServicingCardCount + this.quickFilterCount + getNearbyAirportsCardCount();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public int getViewType(int position) {
        return this.dataViewTypeList.get(position).intValue();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void removeFlexSearchComponent() {
        this.flexSearchCount = 0;
        this.showFlex = false;
        onDataReceived();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void sendImpression(@NotNull List<FlightsStandardOffer.OnViewedAnalyticsList> onViewedAnalyticsList) {
        Intrinsics.checkNotNullParameter(onViewedAnalyticsList, "onViewedAnalyticsList");
        List<FlightsStandardOffer.OnViewedAnalyticsList> list = onViewedAnalyticsList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            getResultsTracking().trackImpression(((FlightsStandardOffer.OnViewedAnalyticsList) it.next()).getFlightsAnalytics());
            arrayList.add(Unit.f159932a);
        }
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setFlightsBRLResultData(@NotNull FlightsBRLResultState data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.flightsBRLData = data;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setFlightsNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setLegNumber(int legNumber) {
        this.legNumberSetter = Integer.valueOf(legNumber);
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setOnQuickFilterLoaded(Function0<Unit> function0) {
        this.onQuickFilterLoaded = function0;
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setupBookingServicingCard() {
        this.bookingServicingCardCount = 1;
        onDataReceived();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setupOneKeyLoyaltyCardCount(int numberOfListItemsNeeded) {
        this.oneKeyLoyaltyCardItemCount = numberOfListItemsNeeded;
        onDataReceived();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setupPriceAlertStatusSubscription() {
        InterfaceC83962c interfaceC83962cSubscribe = this.sharedViewModel.getSearchHandler().getTrackPriceStatusSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.setupPriceAlertStatusSubscription.1
            /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
            @Override // zs3.InterfaceC88517g
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(kotlin.Pair<java.lang.Boolean, java.lang.Boolean> r3) {
                /*
                    r2 = this;
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl r0 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.this
                    int r1 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.access$getLegNumber(r0)
                    boolean r1 = com.expedia.flights.results.LegNumberKt.isFirstLeg(r1)
                    if (r1 == 0) goto L2a
                    java.lang.Object r3 = r3.m122970e()
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    if (r3 == 0) goto L2a
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl r3 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.this
                    com.expedia.flights.search.params.FlightsSearch r3 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.access$getFlightSearchData$p(r3)
                    if (r3 == 0) goto L25
                    ro.c$c r3 = r3.getCheapestListingInfo()
                    goto L26
                L25:
                    r3 = 0
                L26:
                    if (r3 == 0) goto L2a
                    r3 = 1
                    goto L2b
                L2a:
                    r3 = 0
                L2b:
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.access$setPriceAlertCount$p(r0, r3)
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl r3 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.this
                    int r3 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.access$getPriceAlertCount$p(r3)
                    if (r3 <= 0) goto L3f
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl r3 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.this
                    com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking r3 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.access$getPriceAlertTracking$p(r3)
                    r3.trackPriceAlertAvailable()
                L3f:
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl r2 = com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.this
                    com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.access$onDataReceived(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl.C149561.accept(kotlin.Pair):void");
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setupPriceInsightsCardCount(int numberOfListItemsNeeded) {
        this.priceInsightsCardItemCount = numberOfListItemsNeeded;
        onDataReceived();
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void setupQuickFilter(@NotNull Function0<Unit> onQuickFilterLoaded) {
        Intrinsics.checkNotNullParameter(onQuickFilterLoaded, "onQuickFilterLoaded");
        this.quickFilterCount = 1;
        onDataReceived();
        setOnQuickFilterLoaded(onQuickFilterLoaded);
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public boolean shouldShowQualtricsSurvey(int position) {
        int totalCount = getTotalCount();
        List<AndroidFlightsResultsFlightsSearchQuery.Listing> listingResult = getListingResult();
        return (position - (totalCount - (listingResult != null ? listingResult.size() : 0)) >= 9) && (((((float) position) - (((float) getTotalCount()) * 0.2f)) > 0.0f ? 1 : ((((float) position) - (((float) getTotalCount()) * 0.2f)) == 0.0f ? 0 : -1)) >= 0);
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void toggleExpandElements(@NotNull String key, boolean isExpanded) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.expandedListings.put(key, Boolean.valueOf(isExpanded));
    }

    @Override // com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager
    public void sendImpression(@NotNull FlightsAnalytics flightsAnalytics) {
        Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
        getResultsTracking().trackImpression(flightsAnalytics);
    }
}
