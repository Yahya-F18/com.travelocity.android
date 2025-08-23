package com.expedia.flights.flightsInfoSite.presentation;

import am0.DetailsInterceptPresented;
import am0.EnumC1352d;
import am0.Event;
import am0.Experience;
import android.content.Context;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import c32.EnumC7466a;
import c32.FlightsToastData;
import cn0.EnumC8397c;
import cn0.StepReverseProgressionSelected;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInput;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputKt;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteToolbarData;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteToolbarDataKt;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase;
import com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance;
import com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions;
import com.expedia.flights.flightsInfoSite.utils.FlightsInfoSitePrefetchManager;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.ScreenType;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.legacy.utils.FlightsDataUtil;
import com.p063eg.clickstream.Tracker;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.FlightsActionHandlerOnActionData;
import h42.FlightsInfoSiteErrorModel;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l42.AbstractC42983t;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ExposureInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import md0.i91;
import md0.mc1;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsExperienceActionButton;
import p415lq.FlightsSelectionActionFragment;
import p415lq.InsuranceCriteriaFragment;
import p649up.FlightsInfoSiteMessagingCardQuery;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import q42.FlightInfoSitePriceSummaryInputParams;
import x42.AbstractC81561a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSiteViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\"\u0010 J%\u0010(\u001a\u00020'2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\"\u00100\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b2\u00103J'\u00109\u001a\u00020\u001e2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u001c2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J'\u0010@\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0004\b@\u0010AJ\u0018\u0010D\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020BH\u0096@¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001eH\u0016¢\u0006\u0004\bF\u0010+J)\u0010L\u001a\u00020\u001e2\u000e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0G2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ-\u0010S\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010H\u0012\u0006\u0012\u0004\u0018\u00010R\u0018\u00010Q2\n\u0010P\u001a\u00060Nj\u0002`OH\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020%2\u0006\u0010-\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b^\u0010_J+\u0010b\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020%2\b\u0010a\u001a\u0004\u0018\u00010`2\b\u0010!\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u001eH\u0016¢\u0006\u0004\bh\u0010+J+\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010i\u001a\u00020d2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\bk\u0010lJ!\u0010m\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\bm\u0010nJ\u000f\u0010p\u001a\u00020oH\u0016¢\u0006\u0004\bp\u0010qJ!\u0010t\u001a\u00020s2\b\u0010r\u001a\u0004\u0018\u00010\u001c2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\bt\u0010uJ!\u0010y\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020%2\b\u0010x\u001a\u0004\u0018\u00010wH\u0016¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020d2\u0006\u0010{\u001a\u00020\u001cH\u0016¢\u0006\u0004\b|\u0010}J/\u0010\u0081\u0001\u001a\u00020\u001e2\b\u0010~\u001a\u0004\u0018\u00010\u001c2\b\u0010\u007f\u001a\u0004\u0018\u00010\u001c2\u0007\u0010\u0080\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0013\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\u00020\u001e2\u0007\u0010\u0089\u0001\u001a\u00020%H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008e\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008c\u0001\u001a\u00020%H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J&\u0010\u0092\u0001\u001a\u00020\u001e2\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00012\u0006\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J*\u0010\u0096\u0001\u001a\u00020\u001e2\u000e\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010G2\u0006\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0012\u0010\u0098\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0014\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J\u0019\u0010\u009b\u0001\u001a\u00020\u001e2\u0006\u0010i\u001a\u00020dH\u0016¢\u0006\u0005\b\u009b\u0001\u0010gJ\u0012\u0010\u009c\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u0099\u0001J\u0011\u0010\u009d\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0005\b\u009d\u0001\u0010+J\u0011\u0010\u009e\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b\u009e\u0001\u0010+J\u001c\u0010¡\u0001\u001a\u00020\u001e2\b\u0010 \u0001\u001a\u00030\u009f\u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0013\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0011\u0010¦\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b¦\u0001\u0010+R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010§\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¨\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010©\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010ª\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010«\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010¬\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u00ad\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010®\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010¯\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010°\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010±\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010²\u0001R!\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030´\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020d0·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R$\u0010e\u001a\t\u0012\u0004\u0012\u00020d0º\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\be\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R \u0010¾\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¹\u0001R(\u0010¿\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010»\u0001\u001a\u0006\bÀ\u0001\u0010½\u0001R\u001f\u0010Â\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010¹\u0001R'\u0010Ã\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÃ\u0001\u0010»\u0001\u001a\u0006\bÄ\u0001\u0010½\u0001R \u0010Å\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010¹\u0001R(\u0010Æ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÆ\u0001\u0010»\u0001\u001a\u0006\bÇ\u0001\u0010½\u0001R!\u0010È\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008d\u00010·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010¹\u0001R)\u0010É\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008d\u00010º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÉ\u0001\u0010»\u0001\u001a\u0006\bÊ\u0001\u0010½\u0001R!\u0010Ì\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ë\u00010³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010¶\u0001R)\u0010Î\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ë\u00010Í\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R!\u0010Ò\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010¹\u0001R)\u0010Ó\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÓ\u0001\u0010»\u0001\u001a\u0006\bÔ\u0001\u0010½\u0001R\u001e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020%0·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010¹\u0001R&\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020%0º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÖ\u0001\u0010»\u0001\u001a\u0006\b×\u0001\u0010½\u0001R,\u0010Ø\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010w0Q0·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010¹\u0001R4\u0010Ù\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010w0Q0º\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÙ\u0001\u0010»\u0001\u001a\u0006\bÚ\u0001\u0010½\u0001R \u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020%0·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010¹\u0001R\u001e\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020d0³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010¶\u0001R&\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020d0Í\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÝ\u0001\u0010Ï\u0001\u001a\u0006\bÞ\u0001\u0010Ñ\u0001R \u0010á\u0001\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R \u0010ä\u0001\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bã\u0001\u0010à\u0001\u001a\u0006\bä\u0001\u0010â\u0001R\u0017\u0010å\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0019\u0010é\u0001\u001a\u00020w8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bé\u0001\u0010è\u0001R\u0019\u0010ê\u0001\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0017\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b>\u0010ì\u0001R\u0017\u0010?\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b?\u0010æ\u0001R8\u0010í\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0G8\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bí\u0001\u0010î\u0001\u0012\u0005\bó\u0001\u0010+\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R0\u0010ô\u0001\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bô\u0001\u0010õ\u0001\u0012\u0005\bú\u0001\u0010+\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R6\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020d0G8\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bû\u0001\u0010î\u0001\u0012\u0005\bþ\u0001\u0010+\u001a\u0006\bü\u0001\u0010ð\u0001\"\u0006\bý\u0001\u0010ò\u0001R$\u0010\u0080\u0002\u001a\u000f\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020j0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001e\u0010\u0083\u0002\u001a\t\u0012\u0004\u0012\u00020%0º\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010½\u0001¨\u0006\u0084\u0002"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModelImpl;", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "toolbarDataProvider", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteUseCase;", "flightsInfoSiteStepperUseCase", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteMessagingCardUseCase;", "flightsInfoSiteMessagingCardUseCase", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsMetaDeeplinkResolveUseCase;", "flightsMetaDeeplinkResolveUseCase", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "htmlCompat", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteChangeFlightsHelper;", "flightsInfoSiteChangeFlightsHelper", "Lcom/expedia/flights/flightsInfoSite/utils/FlightsInfoSitePrefetchManager;", "prefetchManager", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;", "flightsInfoSitePagePerformance", "<init>", "(Lcom/expedia/flights/shared/ToolbarDataProvider;Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteUseCase;Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteMessagingCardUseCase;Lcom/expedia/flights/flightsInfoSite/domain/FlightsMetaDeeplinkResolveUseCase;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteChangeFlightsHelper;Lcom/expedia/flights/flightsInfoSite/utils/FlightsInfoSitePrefetchManager;Lcom/eg/clickstream/Tracker;Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;)V", "", "insuranceContinuationToken", "", "updateTokenForTripProtection", "(Ljava/lang/String;)V", "jcidWithoutInsurance", "setJCIDWithoutInsurance", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightsSearchParams", "", "isFlightsStandalone", "Lcom/expedia/flights/shared/ToolbarData;", "getStaticToolbarTitleAndSubTitle", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Z)Lcom/expedia/flights/shared/ToolbarData;", "setUpToolbarData", "()V", "Le52/c$k;", "action", "handlePriceSummaryClick", "(Le52/c$k;)V", "configureInfoSiteLoading", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configureFlightsInfoSiteMessagingCard", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/search/params/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "journeyContinuationId", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "parsedRateDetailsMetaParams", "handlePathUsingJourneyContinuationId", "(Lcom/expedia/flights/search/params/FlightSearchParams;Ljava/lang/String;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "flightsRateDetailsFragmentDataHandler", "Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "tripType", "initializeDataInputs", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;Lcom/expedia/flights/search/FlightsSearchHandler;Ljava/lang/String;)V", "Llq/a5;", "flightsDialogFragment", "addFlightDialogData", "(Llq/a5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearFlightDialogData", "", "Lwr/k6;", "data", "Luq/i0$e;", "lastSelectedToken", "setDetailsAndFarePresentationData", "(Ljava/util/List;Luq/i0$e;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lkotlin/Pair;", "Lmd0/c81;", "getDetailsAndFarePresentationData", "(I)Lkotlin/Pair;", "checked", "Le52/c$i;", "setInsuranceCriteriaDetails", "(ZLe52/c$i;)V", "Le52/i;", "handleActionData", "()Le52/i;", "Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "newFareData", "onUpgradeFareSelected", "(Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;)V", "Llq/bg$a;", "insuranceCriteriaInput", "setPriceDropProtectionSelected", "(ZLlq/bg$a;Ljava/lang/String;)V", "Lmd0/mc1;", "currentStep", "changeCurrentStep", "(Lmd0/mc1;)V", "handleErrorActionButtonClick", "flightsStep", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "getCachedToolbarData", "(Lmd0/mc1;Lcom/expedia/bookings/data/flights/FlightSearchParams;Z)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "callFlightsInfoSiteNetworkCalls", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Z)V", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "cityName", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData$FlightInfo;", "getGrowthButtonData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData$FlightInfo;", "showErrorScreen", "Lh42/c;", "flightsInfoSiteErrorModel", "displayErrorScreen", "(ZLh42/c;)V", "step", "getCurrentFlightsStep", "(Ljava/lang/String;)Lmd0/mc1;", "searchParams", "rateDetailMetaParams", "searchMetaParams", "setSearchParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lq42/b;", "getPriceSummaryQueryInputs", "()Lq42/b;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "getFlightsDetailsQueryInputs", "()Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "shouldEmitDeeplink", "updateDeeplinkState", "(Z)V", "updateOCUCard", "Lk42/f;", "getFlightInfoSiteDetailsStepInputParams", "(Z)Lk42/f;", "Llq/u5$c;", "dialogClientAction", "handleDialogClick", "(Llq/u5$c;Ljava/lang/String;)V", "Llq/a5$d;", "event", "handleDialogPresentedAnalytics", "(Ljava/util/List;Ljava/lang/String;)V", "getJourneyContinuationId", "()Ljava/lang/String;", "getUpsellOfferToken", "updatePrefetchDone", "getTripType", "onCleared", "executePrefetchLogic", "Lx42/a;", "viewState", "manageViewState", "(Lx42/a;)V", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "getSelectedFareData", "()Lcom/expedia/flights/fdo/domain/SelectedFareData;", "trackReverseProgression", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteMessagingCardUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsMetaDeeplinkResolveUseCase;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteChangeFlightsHelper;", "Lcom/expedia/flights/flightsInfoSite/utils/FlightsInfoSitePrefetchManager;", "Lcom/eg/clickstream/Tracker;", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;", "Law3/d0;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteLoadingData;", "_flightInfoSiteLoadingData", "Law3/d0;", "Law3/e0;", "_currentStep", "Law3/e0;", "Law3/s0;", "Law3/s0;", "getCurrentStep", "()Law3/s0;", "_skipToCheckoutDialog", "skipToCheckoutDialog", "getSkipToCheckoutDialog", "Ll42/t;", "_flightsInfoSiteDetailsUiState", "flightsInfoSiteDetailsUiState", "getFlightsInfoSiteDetailsUiState", "_pdrpDialogId", "pdrpDialogId", "getPdrpDialogId", "_refreshPageContent", "refreshPageContent", "getRefreshPageContent", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsNavigationActions;", "_flightsNavigationActionFlow", "Law3/i0;", "flightsNavigationActionFlow", "Law3/i0;", "getFlightsNavigationActionFlow", "()Law3/i0;", "_refreshPriceSummary", "refreshPriceSummary", "getRefreshPriceSummary", "_shouldShowPriceSummary", "shouldShowPriceSummary", "getShouldShowPriceSummary", "_showErrorScreenFlow", "showErrorScreenFlow", "getShowErrorScreenFlow", "_onDeeplinkResolved", "_prefetchNextStep", "prefetchNextStep", "getPrefetchNextStep", "isPaddingOptimisationDnfEnabled$delegate", "Lkotlin/Lazy;", "isPaddingOptimisationDnfEnabled", "()Z", "isFlightDetailsLinkTnlEnabled$delegate", "isFlightDetailsLinkTnlEnabled", "priceSummaryDialogId", "Ljava/lang/String;", "flightsInfoSiteErrorData", "Lh42/c;", "flightsInfoSiteHardFailureData", "flightsInfoSiteDataHandler", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsDetailsAndFarePresentationData", "Ljava/util/List;", "getFlightsDetailsAndFarePresentationData", "()Ljava/util/List;", "setFlightsDetailsAndFarePresentationData", "(Ljava/util/List;)V", "getFlightsDetailsAndFarePresentationData$annotations", "lastSelectedFareData", "Luq/i0$e;", "getLastSelectedFareData", "()Luq/i0$e;", "setLastSelectedFareData", "(Luq/i0$e;)V", "getLastSelectedFareData$annotations", "prefetchSteps", "getPrefetchSteps", "setPrefetchSteps", "getPrefetchSteps$annotations", "Ljava/util/EnumMap;", "cacheToolbarData", "Ljava/util/EnumMap;", "getOnDeeplinkResolved", "onDeeplinkResolved", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteViewModelImpl extends FlightsInfoSiteViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<mc1> _currentStep;

    @NotNull
    private InterfaceC5595d0<FlightsInfoSiteLoadingData> _flightInfoSiteLoadingData;

    @NotNull
    private final InterfaceC5597e0<AbstractC42983t> _flightsInfoSiteDetailsUiState;

    @NotNull
    private final InterfaceC5595d0<FlightsNavigationActions> _flightsNavigationActionFlow;

    @NotNull
    private InterfaceC5597e0<Boolean> _onDeeplinkResolved;

    @NotNull
    private final InterfaceC5597e0<String> _pdrpDialogId;

    @NotNull
    private final InterfaceC5595d0<mc1> _prefetchNextStep;

    @NotNull
    private final InterfaceC5597e0<FlightInfoSiteDetailsStepInputParams> _refreshPageContent;

    @NotNull
    private final InterfaceC5597e0<FlightInfoSitePriceSummaryInputParams> _refreshPriceSummary;

    @NotNull
    private final InterfaceC5597e0<Boolean> _shouldShowPriceSummary;

    @NotNull
    private final InterfaceC5597e0<Pair<Boolean, FlightsInfoSiteErrorModel>> _showErrorScreenFlow;

    @NotNull
    private final InterfaceC5597e0<FlightsDialogFragment> _skipToCheckoutDialog;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final EnumMap<mc1, FlightsInfoSiteToolbarData> cacheToolbarData;

    @NotNull
    private final Tracker clickstreamTracker;

    @NotNull
    private final InterfaceC5625s0<mc1> currentStep;
    public List<FlightsDetailsAndFaresPresentation> flightsDetailsAndFarePresentationData;

    @NotNull
    private final FlightsInfoSiteChangeFlightsHelper flightsInfoSiteChangeFlightsHelper;
    private FlightsRateDetailsDataHandler flightsInfoSiteDataHandler;

    @NotNull
    private final InterfaceC5625s0<AbstractC42983t> flightsInfoSiteDetailsUiState;
    private FlightsInfoSiteErrorModel flightsInfoSiteErrorData;
    private FlightsInfoSiteErrorModel flightsInfoSiteHardFailureData;

    @NotNull
    private final FlightsInfoSiteMessagingCardUseCase flightsInfoSiteMessagingCardUseCase;

    @NotNull
    private final FlightsInfoSitePagePerformance flightsInfoSitePagePerformance;

    @NotNull
    private final FlightsInfoSiteUseCase flightsInfoSiteStepperUseCase;

    @NotNull
    private final FlightsMetaDeeplinkResolveUseCase flightsMetaDeeplinkResolveUseCase;

    @NotNull
    private final InterfaceC5605i0<FlightsNavigationActions> flightsNavigationActionFlow;

    @NotNull
    private final IHtmlCompat htmlCompat;

    /* renamed from: isFlightDetailsLinkTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightDetailsLinkTnlEnabled;

    /* renamed from: isPaddingOptimisationDnfEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPaddingOptimisationDnfEnabled;
    public FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedFareData;

    @NotNull
    private final InterfaceC5625s0<String> pdrpDialogId;

    @NotNull
    private final FlightsInfoSitePrefetchManager prefetchManager;

    @NotNull
    private final InterfaceC5605i0<mc1> prefetchNextStep;
    public List<? extends mc1> prefetchSteps;

    @NotNull
    private final String priceSummaryDialogId;

    @NotNull
    private final InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> refreshPageContent;

    @NotNull
    private final InterfaceC5625s0<FlightInfoSitePriceSummaryInputParams> refreshPriceSummary;
    private FlightsSearchHandler searchHandler;

    @NotNull
    private final InterfaceC5625s0<Boolean> shouldShowPriceSummary;

    @NotNull
    private final InterfaceC5625s0<Pair<Boolean, FlightsInfoSiteErrorModel>> showErrorScreenFlow;

    @NotNull
    private final InterfaceC5625s0<FlightsDialogFragment> skipToCheckoutDialog;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final ToolbarDataProvider toolbarDataProvider;
    private String tripType;

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[mc1.values().length];
            try {
                iArr[mc1.f195658i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mc1.f195659j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$callFlightsInfoSiteNetworkCalls$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {535}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$callFlightsInfoSiteNetworkCalls$1 */
    public static final class C145021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightSearchParams $flightsSearchParams;
        final /* synthetic */ boolean $isFlightsStandalone;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145021(FlightSearchParams flightSearchParams, boolean z14, Continuation<? super C145021> continuation) {
            super(2, continuation);
            this.$flightsSearchParams = flightSearchParams;
            this.$isFlightsStandalone = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145021(this.$flightsSearchParams, this.$isFlightsStandalone, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl = FlightsInfoSiteViewModelImpl.this;
                FlightSearchParams flightSearchParams = this.$flightsSearchParams;
                boolean z14 = this.$isFlightsStandalone;
                this.label = 1;
                if (flightsInfoSiteViewModelImpl.configureInfoSiteLoading(flightSearchParams, z14, this) == objM68194g) {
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
            return ((C145021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$clearFlightDialogData$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {190}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$clearFlightDialogData$1 */
    public static final class C145031 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C145031(Continuation<? super C145031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145031(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = FlightsInfoSiteViewModelImpl.this._skipToCheckoutDialog;
                this.label = 1;
                if (interfaceC5597e0.emit(null, this) == objM68194g) {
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
            return ((C145031) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {605, 608}, m123677m = "configureFlightsInfoSiteMessagingCard")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$1 */
    public static final class C145041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C145041(Continuation<? super C145041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightsInfoSiteViewModelImpl.this.configureFlightsInfoSiteMessagingCard(this);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$2 */
    public static final class C145052<T> implements InterfaceC5606j {
        final /* synthetic */ EGResult<InterfaceC5604i<FlightsInfoSiteMessagingCardQuery.Data>> $flightsInfoSiteMessagingCardData;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C145052(EGResult<? extends InterfaceC5604i<FlightsInfoSiteMessagingCardQuery.Data>> eGResult, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl) {
            this.$flightsInfoSiteMessagingCardData = eGResult;
            this.this$0 = flightsInfoSiteViewModelImpl;
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((FlightsInfoSiteMessagingCardQuery.Data) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
        
            if (r7.emit(r8, r0) == r1) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00b4, code lost:
        
            if (r7.emit(r8, r0) == r1) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00cc, code lost:
        
            if (r7.emit(r8, r0) == r1) goto L45;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(p649up.FlightsInfoSiteMessagingCardQuery.Data r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                Method dump skipped, instructions count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145052.emit(up.b$f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {579, 586}, m123677m = "configureInfoSiteLoading")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$1 */
    public static final class C145071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C145071(Continuation<? super C145071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightsInfoSiteViewModelImpl.this.configureInfoSiteLoading(null, false, this);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$displayErrorScreen$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {647}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$displayErrorScreen$1 */
    public static final class C145091 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsInfoSiteErrorModel $errorData;
        final /* synthetic */ boolean $showErrorScreen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145091(boolean z14, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, Continuation<? super C145091> continuation) {
            super(2, continuation);
            this.$showErrorScreen = z14;
            this.$errorData = flightsInfoSiteErrorModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145091(this.$showErrorScreen, this.$errorData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = FlightsInfoSiteViewModelImpl.this._showErrorScreenFlow;
                Pair pair = new Pair(Boxing.m123669a(this.$showErrorScreen), this.$errorData);
                this.label = 1;
                if (interfaceC5597e0.emit(pair, this) == objM68194g) {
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
            return ((C145091) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$executePrefetchLogic$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {853}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$executePrefetchLogic$1 */
    public static final class C145101 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ mc1 $nextStepToPrefetch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145101(mc1 mc1Var, Continuation<? super C145101> continuation) {
            super(1, continuation);
            this.$nextStepToPrefetch = mc1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145101(this.$nextStepToPrefetch, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = FlightsInfoSiteViewModelImpl.this._prefetchNextStep;
                mc1 mc1Var = this.$nextStepToPrefetch;
                this.label = 1;
                if (interfaceC5595d0.emit(mc1Var, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C145101) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleDialogClick$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {746}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleDialogClick$1 */
    public static final class C145121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsExperienceActionButton.ClientAction $dialogClientAction;
        final /* synthetic */ String $tripType;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145121(FlightsExperienceActionButton.ClientAction clientAction, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, String str, Continuation<? super C145121> continuation) {
            super(2, continuation);
            this.$dialogClientAction = clientAction;
            this.this$0 = flightsInfoSiteViewModelImpl;
            this.$tripType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C145121(this.$dialogClientAction, this.this$0, this.$tripType, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00f6 A[LOOP:1: B:25:0x00f0->B:27:0x00f6, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 352
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145121.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleErrorActionButtonClick$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {487}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleErrorActionButtonClick$1 */
    public static final class C145131 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C145131(Continuation<? super C145131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145131(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = FlightsInfoSiteViewModelImpl.this._flightsNavigationActionFlow;
                FlightsNavigationActions.NavigateBackFromError navigateBackFromError = FlightsNavigationActions.NavigateBackFromError.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(navigateBackFromError, this) == objM68194g) {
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
            return ((C145131) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handlePathUsingJourneyContinuationId$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {690, 695}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handlePathUsingJourneyContinuationId$1 */
    public static final class C145141 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $journeyContinuationId;
        final /* synthetic */ com.expedia.flights.search.params.FlightSearchParams $params;
        final /* synthetic */ FlightsRateDetailsMetaParams $parsedRateDetailsMetaParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145141(String str, com.expedia.flights.search.params.FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, Continuation<? super C145141> continuation) {
            super(2, continuation);
            this.$journeyContinuationId = str;
            this.$params = flightSearchParams;
            this.$parsedRateDetailsMetaParams = flightsRateDetailsMetaParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145141(this.$journeyContinuationId, this.$params, this.$parsedRateDetailsMetaParams, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L4d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L39
            L1e:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r7 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.this
                com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase r7 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$getFlightsMetaDeeplinkResolveUseCase$p(r7)
                com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs r1 = new com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs
                java.lang.String r4 = r6.$journeyContinuationId
                com.expedia.flights.search.params.FlightSearchParams r5 = r6.$params
                r1.<init>(r4, r5)
                r6.label = r3
                java.lang.Object r7 = r7.doWork2(r1, r6)
                if (r7 != r0) goto L39
                goto L4c
            L39:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handlePathUsingJourneyContinuationId$1$1 r1 = new com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handlePathUsingJourneyContinuationId$1$1
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r3 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.this
                com.expedia.flights.search.params.FlightsRateDetailsMetaParams r4 = r6.$parsedRateDetailsMetaParams
                r1.<init>()
                r6.label = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145141.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145141) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handlePriceSummaryClick$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {495, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 506, 507}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handlePriceSummaryClick$1 */
    public static final class C145151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AbstractC24049c.FlightsPriceSummaryNavigateToNextStep $action;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145151(AbstractC24049c.FlightsPriceSummaryNavigateToNextStep flightsPriceSummaryNavigateToNextStep, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, Continuation<? super C145151> continuation) {
            super(2, continuation);
            this.$action = flightsPriceSummaryNavigateToNextStep;
            this.this$0 = flightsInfoSiteViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C145151(this.$action, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d4, code lost:
        
            if (r8.emit(r3, r7) != r0) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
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
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L36
                if (r1 == r5) goto L32
                if (r1 == r4) goto L2e
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.m122984b(r8)
                goto Ld7
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                java.lang.Object r1 = r7.L$1
                lq.a5 r1 = (p415lq.FlightsDialogFragment) r1
                java.lang.Object r3 = r7.L$0
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r3 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl) r3
                kotlin.ResultKt.m122984b(r8)
                goto Lb8
            L2e:
                kotlin.ResultKt.m122984b(r8)
                goto L91
            L32:
                kotlin.ResultKt.m122984b(r8)
                goto L67
            L36:
                kotlin.ResultKt.m122984b(r8)
                e52.c$k r8 = r7.$action
                as.x0$b r8 = r8.getClientAction()
                if (r8 == 0) goto L67
                dq.a1 r8 = r8.getFlightsStepperActionFragment()
                if (r8 == 0) goto L67
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r1 = r7.this$0
                md0.mc1 r6 = r8.getNextStep()
                r1.changeCurrentStep(r6)
                aw3.d0 r1 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightsNavigationActionFlow$p(r1)
                com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$NavigateToNextStep r6 = new com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$NavigateToNextStep
                md0.mc1 r8 = r8.getNextStep()
                r6.<init>(r8)
                r7.label = r5
                java.lang.Object r8 = r1.emit(r6, r7)
                if (r8 != r0) goto L67
                goto Ld6
            L67:
                e52.c$k r8 = r7.$action
                as.x0$b r8 = r8.getClientAction()
                if (r8 == 0) goto L91
                dq.b0 r8 = r8.getFlightResourceLinkActionFragment()
                if (r8 == 0) goto L91
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r1 = r7.this$0
                aw3.d0 r1 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightsNavigationActionFlow$p(r1)
                com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$NavigateToWebCKO r5 = new com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$NavigateToWebCKO
                dq.b0$c r8 = r8.getResource()
                java.lang.String r8 = r8.getValue()
                r5.<init>(r8)
                r7.label = r4
                java.lang.Object r8 = r1.emit(r5, r7)
                if (r8 != r0) goto L91
                goto Ld6
            L91:
                e52.c$k r8 = r7.$action
                as.x0$b r8 = r8.getClientAction()
                if (r8 == 0) goto Ld7
                as.t5 r8 = r8.getFlightsTriggerDialogOrSheetAction()
                if (r8 == 0) goto Ld7
                e52.c$k r8 = r7.$action
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r1 = r7.this$0
                lq.a5 r8 = r8.getStepperDialog()
                if (r8 == 0) goto Ld7
                r7.L$0 = r1
                r7.L$1 = r8
                r7.label = r3
                java.lang.Object r3 = r1.addFlightDialogData(r8, r7)
                if (r3 != r0) goto Lb6
                goto Ld6
            Lb6:
                r3 = r1
                r1 = r8
            Lb8:
                aw3.d0 r8 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightsNavigationActionFlow$p(r3)
                com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$ShowSkipToCheckoutDialog r3 = new com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$ShowSkipToCheckoutDialog
                md0.j31 r1 = r1.getDialogId()
                java.lang.String r1 = r1.name()
                r3.<init>(r1)
                r1 = 0
                r7.L$0 = r1
                r7.L$1 = r1
                r7.label = r2
                java.lang.Object r7 = r8.emit(r3, r7)
                if (r7 != r0) goto Ld7
            Ld6:
                return r0
            Ld7:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145151.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$manageViewState$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {871, 875, 881, 886, 887}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$manageViewState$1 */
    public static final class C145161 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AbstractC81561a $viewState;
        int label;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145161(AbstractC81561a abstractC81561a, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, Continuation<? super C145161> continuation) {
            super(2, continuation);
            this.$viewState = abstractC81561a;
            this.this$0 = flightsInfoSiteViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C145161(this.$viewState, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00ae, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0108, code lost:
        
            if (r10.emit(r1, r9) != r0) goto L52;
         */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145161.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145161) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$onUpgradeFareSelected$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$onUpgradeFareSelected$1 */
    public static final class C145171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UpgradedSelectedFareData $newFareData;
        int label;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145171(UpgradedSelectedFareData upgradedSelectedFareData, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, Continuation<? super C145171> continuation) {
            super(2, continuation);
            this.$newFareData = upgradedSelectedFareData;
            this.this$0 = flightsInfoSiteViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C145171(this.$newFareData, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.$newFareData.getLastSelectedOfferToken() != null) {
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler = null;
                }
                flightsRateDetailsDataHandler.setUpsellOfferToken(this.$newFareData.getUpsellToken());
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler2 = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler2 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler2 = null;
                }
                flightsRateDetailsDataHandler2.setLastSelectedOfferToken(this.$newFareData.getLastSelectedOfferToken());
            }
            if (this.$newFareData.getInsuranceCriteria() != null) {
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler3 = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler3 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler3 = null;
                }
                flightsRateDetailsDataHandler3.setPreviousInsuranceCriteria(null);
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler4 = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler4 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler4 = null;
                }
                flightsRateDetailsDataHandler4.setInsuranceCriteria(this.$newFareData.getInsuranceCriteria());
                this.this$0.setPriceDropProtectionSelected(true, FlightsInfoSiteQueryInputKt.toInsuranceCriteria(this.$newFareData.getInsuranceCriteria()), this.$newFareData.getJcidWithoutInsurance());
            }
            String jcidWithoutInsurance = this.$newFareData.getJcidWithoutInsurance();
            if (jcidWithoutInsurance != null) {
                FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl = this.this$0;
                UpgradedSelectedFareData upgradedSelectedFareData = this.$newFareData;
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler5 = flightsInfoSiteViewModelImpl.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler5 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler5 = null;
                }
                FlightsRateDetailsDataHandler.DefaultImpls.setSelectedFare$default(flightsRateDetailsDataHandler5, jcidWithoutInsurance, "", null, 4, null);
                InsuranceCriteriaInput insuranceCriteria = upgradedSelectedFareData.getInsuranceCriteria();
                flightsInfoSiteViewModelImpl.setPriceDropProtectionSelected(true, insuranceCriteria != null ? FlightsInfoSiteQueryInputKt.toInsuranceCriteria(insuranceCriteria) : null, upgradedSelectedFareData.getJcidWithoutInsurance());
            }
            this.this$0.manageViewState(AbstractC81561a.b.f337144a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$setJCIDWithoutInsurance$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$setJCIDWithoutInsurance$1 */
    public static final class C145181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $jcidWithoutInsurance;
        int label;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145181(String str, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, Continuation<? super C145181> continuation) {
            super(2, continuation);
            this.$jcidWithoutInsurance = str;
            this.this$0 = flightsInfoSiteViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C145181(this.$jcidWithoutInsurance, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String str = this.$jcidWithoutInsurance;
            if (str != null) {
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler = null;
                }
                FlightsRateDetailsDataHandler.DefaultImpls.setSelectedFare$default(flightsRateDetailsDataHandler, str, "", null, 4, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$setPriceDropProtectionSelected$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$setPriceDropProtectionSelected$1 */
    public static final class C145191 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $checked;
        final /* synthetic */ InsuranceCriteriaFragment.InsuranceCriteria $insuranceCriteriaInput;
        final /* synthetic */ String $jcidWithoutInsurance;
        int label;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145191(boolean z14, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria, String str, Continuation<? super C145191> continuation) {
            super(2, continuation);
            this.$checked = z14;
            this.this$0 = flightsInfoSiteViewModelImpl;
            this.$insuranceCriteriaInput = insuranceCriteria;
            this.$jcidWithoutInsurance = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C145191(this.$checked, this.this$0, this.$insuranceCriteriaInput, this.$jcidWithoutInsurance, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = null;
            if (this.$checked) {
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler2 = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler2 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler2 = null;
                }
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler3 = this.this$0.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler3 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                } else {
                    flightsRateDetailsDataHandler = flightsRateDetailsDataHandler3;
                }
                flightsRateDetailsDataHandler2.setInsuranceCriteria(flightsRateDetailsDataHandler.getPreviousInsuranceCriteria());
            } else {
                InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria = this.$insuranceCriteriaInput;
                String insuranceContinuationToken = insuranceCriteria != null ? insuranceCriteria.getInsuranceContinuationToken() : null;
                if (insuranceContinuationToken == null || insuranceContinuationToken.length() == 0) {
                    FlightsRateDetailsDataHandler flightsRateDetailsDataHandler4 = this.this$0.flightsInfoSiteDataHandler;
                    if (flightsRateDetailsDataHandler4 == null) {
                        Intrinsics.m123828w("flightsInfoSiteDataHandler");
                        flightsRateDetailsDataHandler4 = null;
                    }
                    flightsRateDetailsDataHandler4.setInsuranceCriteria(null);
                } else {
                    FlightsRateDetailsDataHandler flightsRateDetailsDataHandler5 = this.this$0.flightsInfoSiteDataHandler;
                    if (flightsRateDetailsDataHandler5 == null) {
                        Intrinsics.m123828w("flightsInfoSiteDataHandler");
                        flightsRateDetailsDataHandler5 = null;
                    }
                    flightsRateDetailsDataHandler5.setInsuranceCriteria(null);
                    this.this$0.setJCIDWithoutInsurance(this.$jcidWithoutInsurance);
                    FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl = this.this$0;
                    InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria2 = this.$insuranceCriteriaInput;
                    flightsInfoSiteViewModelImpl.updateTokenForTripProtection(insuranceCriteria2 != null ? insuranceCriteria2.getInsuranceContinuationToken() : null);
                }
            }
            this.this$0.manageViewState(AbstractC81561a.c.f337145a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145191) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$setUpToolbarData$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {477}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$setUpToolbarData$1 */
    public static final class C145201 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C145201(Continuation<? super C145201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145201(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = FlightsInfoSiteViewModelImpl.this._flightInfoSiteLoadingData;
                final FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl = FlightsInfoSiteViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.setUpToolbarData.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FlightsInfoSiteLoadingData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FlightsInfoSiteLoadingData flightsInfoSiteLoadingData, Continuation<? super Unit> continuation) {
                        List<FlightsInfoSiteToolbarData> toolbarData = flightsInfoSiteLoadingData.getToolbarData();
                        if (toolbarData != null) {
                            List<FlightsInfoSiteToolbarData> list = toolbarData;
                            FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl2 = flightsInfoSiteViewModelImpl;
                            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                            for (FlightsInfoSiteToolbarData flightsInfoSiteToolbarData : list) {
                                flightsInfoSiteViewModelImpl2.cacheToolbarData.put((EnumMap) flightsInfoSiteToolbarData.getStep(), (mc1) flightsInfoSiteToolbarData);
                                arrayList.add(Unit.f159932a);
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5595d0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C145201) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$updateDeeplinkState$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {726}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$updateDeeplinkState$1 */
    public static final class C145211 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldEmitDeeplink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145211(boolean z14, Continuation<? super C145211> continuation) {
            super(2, continuation);
            this.$shouldEmitDeeplink = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145211(this.$shouldEmitDeeplink, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = FlightsInfoSiteViewModelImpl.this._onDeeplinkResolved;
                Boolean boolM123669a = Boxing.m123669a(this.$shouldEmitDeeplink);
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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
            return ((C145211) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$updatePrefetchDone$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {825}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$updatePrefetchDone$1 */
    public static final class C145221 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ mc1 $flightsStep;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145221(mc1 mc1Var, Continuation<? super C145221> continuation) {
            super(2, continuation);
            this.$flightsStep = mc1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145221(this.$flightsStep, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = FlightsInfoSiteViewModelImpl.this._prefetchNextStep;
                mc1 mc1Var = this.$flightsStep;
                this.label = 1;
                if (interfaceC5595d0.emit(mc1Var, this) == objM68194g) {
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
            return ((C145221) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$updateTokenForTripProtection$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$updateTokenForTripProtection$1 */
    public static final class C145231 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InsuranceCriteriaInput $insuranceCriteria;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145231(InsuranceCriteriaInput insuranceCriteriaInput, Continuation<? super C145231> continuation) {
            super(2, continuation);
            this.$insuranceCriteria = insuranceCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteViewModelImpl.this.new C145231(this.$insuranceCriteria, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = FlightsInfoSiteViewModelImpl.this.flightsInfoSiteDataHandler;
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler2 = null;
            if (flightsRateDetailsDataHandler == null) {
                Intrinsics.m123828w("flightsInfoSiteDataHandler");
                flightsRateDetailsDataHandler = null;
            }
            flightsRateDetailsDataHandler.setPreviousInsuranceCriteria(null);
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler3 = FlightsInfoSiteViewModelImpl.this.flightsInfoSiteDataHandler;
            if (flightsRateDetailsDataHandler3 == null) {
                Intrinsics.m123828w("flightsInfoSiteDataHandler");
            } else {
                flightsRateDetailsDataHandler2 = flightsRateDetailsDataHandler3;
            }
            flightsRateDetailsDataHandler2.setInsuranceCriteria(this.$insuranceCriteria);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145231) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsInfoSiteViewModelImpl(@NotNull ToolbarDataProvider toolbarDataProvider, @NotNull FlightsInfoSiteUseCase flightsInfoSiteStepperUseCase, @NotNull FlightsInfoSiteMessagingCardUseCase flightsInfoSiteMessagingCardUseCase, @NotNull FlightsMetaDeeplinkResolveUseCase flightsMetaDeeplinkResolveUseCase, @NotNull IHtmlCompat htmlCompat, @NotNull BrandNameSource brandNameSource, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull FlightsInfoSiteChangeFlightsHelper flightsInfoSiteChangeFlightsHelper, @NotNull FlightsInfoSitePrefetchManager prefetchManager, @NotNull Tracker clickstreamTracker, @NotNull FlightsInfoSitePagePerformance flightsInfoSitePagePerformance) {
        Intrinsics.checkNotNullParameter(toolbarDataProvider, "toolbarDataProvider");
        Intrinsics.checkNotNullParameter(flightsInfoSiteStepperUseCase, "flightsInfoSiteStepperUseCase");
        Intrinsics.checkNotNullParameter(flightsInfoSiteMessagingCardUseCase, "flightsInfoSiteMessagingCardUseCase");
        Intrinsics.checkNotNullParameter(flightsMetaDeeplinkResolveUseCase, "flightsMetaDeeplinkResolveUseCase");
        Intrinsics.checkNotNullParameter(htmlCompat, "htmlCompat");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(flightsInfoSiteChangeFlightsHelper, "flightsInfoSiteChangeFlightsHelper");
        Intrinsics.checkNotNullParameter(prefetchManager, "prefetchManager");
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        Intrinsics.checkNotNullParameter(flightsInfoSitePagePerformance, "flightsInfoSitePagePerformance");
        this.toolbarDataProvider = toolbarDataProvider;
        this.flightsInfoSiteStepperUseCase = flightsInfoSiteStepperUseCase;
        this.flightsInfoSiteMessagingCardUseCase = flightsInfoSiteMessagingCardUseCase;
        this.flightsMetaDeeplinkResolveUseCase = flightsMetaDeeplinkResolveUseCase;
        this.htmlCompat = htmlCompat;
        this.brandNameSource = brandNameSource;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.flightsInfoSiteChangeFlightsHelper = flightsInfoSiteChangeFlightsHelper;
        this.prefetchManager = prefetchManager;
        this.clickstreamTracker = clickstreamTracker;
        this.flightsInfoSitePagePerformance = flightsInfoSitePagePerformance;
        this._flightInfoSiteLoadingData = C5609k0.m25715b(0, 0, null, 7, null);
        InterfaceC5597e0<mc1> interfaceC5597e0M25784a = C5629u0.m25784a(mc1.f195658i);
        this._currentStep = interfaceC5597e0M25784a;
        this.currentStep = interfaceC5597e0M25784a;
        InterfaceC5597e0<FlightsDialogFragment> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._skipToCheckoutDialog = interfaceC5597e0M25784a2;
        this.skipToCheckoutDialog = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<AbstractC42983t> interfaceC5597e0M25784a3 = C5629u0.m25784a(AbstractC42983t.b.f171347a);
        this._flightsInfoSiteDetailsUiState = interfaceC5597e0M25784a3;
        this.flightsInfoSiteDetailsUiState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<String> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._pdrpDialogId = interfaceC5597e0M25784a4;
        this.pdrpDialogId = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5597e0<FlightInfoSiteDetailsStepInputParams> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this._refreshPageContent = interfaceC5597e0M25784a5;
        this.refreshPageContent = C5608k.m25678b(interfaceC5597e0M25784a5);
        InterfaceC5595d0<FlightsNavigationActions> interfaceC5595d0M25715b = C5609k0.m25715b(0, Integer.MAX_VALUE, null, 4, null);
        this._flightsNavigationActionFlow = interfaceC5595d0M25715b;
        this.flightsNavigationActionFlow = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC5597e0<FlightInfoSitePriceSummaryInputParams> interfaceC5597e0M25784a6 = C5629u0.m25784a(null);
        this._refreshPriceSummary = interfaceC5597e0M25784a6;
        this.refreshPriceSummary = C5608k.m25678b(interfaceC5597e0M25784a6);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a7 = C5629u0.m25784a(Boolean.TRUE);
        this._shouldShowPriceSummary = interfaceC5597e0M25784a7;
        this.shouldShowPriceSummary = C5608k.m25678b(interfaceC5597e0M25784a7);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Pair<Boolean, FlightsInfoSiteErrorModel>> interfaceC5597e0M25784a8 = C5629u0.m25784a(new Pair(bool, null));
        this._showErrorScreenFlow = interfaceC5597e0M25784a8;
        this.showErrorScreenFlow = C5608k.m25678b(interfaceC5597e0M25784a8);
        this._onDeeplinkResolved = C5629u0.m25784a(bool);
        InterfaceC5595d0<mc1> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._prefetchNextStep = interfaceC5595d0M25715b2;
        this.prefetchNextStep = C5608k.m25676a(interfaceC5595d0M25715b2);
        this.isPaddingOptimisationDnfEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsInfoSiteViewModelImpl.isPaddingOptimisationDnfEnabled_delegate$lambda$0(this.f51956d));
            }
        });
        this.isFlightDetailsLinkTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsInfoSiteViewModelImpl.isFlightDetailsLinkTnlEnabled_delegate$lambda$1(this.f51957d));
            }
        });
        this.priceSummaryDialogId = EnumC7466a.f38584e.getRawValue();
        this.cacheToolbarData = new EnumMap<>(mc1.class);
        flightsInfoSitePagePerformance.onScreenViewInit();
        setUpToolbarData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r2.collect(r4, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object configureFlightsInfoSiteMessagingCard(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145041
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$1 r0 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$1 r0 = new com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.m122984b(r7)
            goto L75
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r6 = r0.L$0
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r6 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl) r6
            kotlin.ResultKt.m122984b(r7)
            goto L5b
        L3d:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase r7 = r6.flightsInfoSiteMessagingCardUseCase
            com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler r2 = r6.flightsInfoSiteDataHandler
            if (r2 != 0) goto L4c
            java.lang.String r2 = "flightsInfoSiteDataHandler"
            kotlin.jvm.internal.Intrinsics.m123828w(r2)
            r2 = r5
        L4c:
            com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider r2 = com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputKt.toFlightsInfoSiteQueryInputProvider$default(r2, r5, r4, r5)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.execute(r2, r0)
            if (r7 != r1) goto L5b
            goto L74
        L5b:
            com.expedia.bookings.platformfeatures.result.EGResult r7 = (com.expedia.bookings.platformfeatures.result.EGResult) r7
            java.lang.Object r2 = r7.getData()
            aw3.i r2 = (aw3.InterfaceC5604i) r2
            if (r2 == 0) goto L78
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$2 r4 = new com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$2
            r4.<init>(r7, r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r2.collect(r4, r0)
            if (r6 != r1) goto L75
        L74:
            return r1
        L75:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L78:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.configureFlightsInfoSiteMessagingCard(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r7.collect(r8, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object configureInfoSiteLoading(com.expedia.bookings.data.flights.FlightSearchParams r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145071
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$1 r0 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$1 r0 = new com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.m122984b(r9)
            goto L79
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r6 = r0.L$0
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r6 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl) r6
            kotlin.ResultKt.m122984b(r9)
            goto L5f
        L3d:
            kotlin.ResultKt.m122984b(r9)
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase r9 = r6.flightsInfoSiteStepperUseCase
            com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler r2 = r6.flightsInfoSiteDataHandler
            if (r2 != 0) goto L4c
            java.lang.String r2 = "flightsInfoSiteDataHandler"
            kotlin.jvm.internal.Intrinsics.m123828w(r2)
            r2 = r3
        L4c:
            com.expedia.flights.shared.ToolbarData r7 = r6.getStaticToolbarTitleAndSubTitle(r7, r8)
            com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider r7 = com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputKt.toFlightsInfoSiteQueryInputProvider(r2, r7)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r9 = r9.execute(r7, r0)
            if (r9 != r1) goto L5f
            goto L78
        L5f:
            com.expedia.bookings.platformfeatures.result.EGResult r9 = (com.expedia.bookings.platformfeatures.result.EGResult) r9
            java.lang.Object r7 = r9.getData()
            aw3.i r7 = (aw3.InterfaceC5604i) r7
            if (r7 == 0) goto L7c
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2 r8 = new com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2
            r8.<init>(r9, r6)
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r6 = r7.collect(r8, r0)
            if (r6 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L7c:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.configureInfoSiteLoading(com.expedia.bookings.data.flights.FlightSearchParams, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final ToolbarData getStaticToolbarTitleAndSubTitle(FlightSearchParams flightsSearchParams, boolean isFlightsStandalone) {
        return this.toolbarDataProvider.getToolbarData(ScreenType.DETAILS, -1, flightsSearchParams, isFlightsStandalone);
    }

    public static /* synthetic */ ToolbarData getStaticToolbarTitleAndSubTitle$default(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, FlightSearchParams flightSearchParams, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightSearchParams = null;
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return flightsInfoSiteViewModelImpl.getStaticToolbarTitleAndSubTitle(flightSearchParams, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$10(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsToastAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlightsToastData toastData = action.getToastData();
        if (toastData != null) {
            C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$5$1$1(flightsInfoSiteViewModelImpl, toastData, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$12(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightPriceDropProtectionLinkMoreAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        String learnMoreDialogId = action.getLearnMoreDialogId();
        if (learnMoreDialogId != null) {
            C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$6$1$1(flightsInfoSiteViewModelImpl, learnMoreDialogId, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$13(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsPriceDropProtectionToggleChange action) {
        Intrinsics.checkNotNullParameter(action, "action");
        flightsInfoSiteViewModelImpl.setInsuranceCriteriaDetails(action.getChecked(), action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$14(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsDetailsLinkClick action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$8$1(flightsInfoSiteViewModelImpl, action, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$16(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.SkipToCheckoutClick action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlightsDialogFragment flightsDialogFragment = action.getFlightsDialogFragment();
        if (flightsDialogFragment != null) {
            C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$9$1$1(flightsInfoSiteViewModelImpl, flightsDialogFragment, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$17(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.PriceSummaryDetailsClick it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$10$1(flightsInfoSiteViewModelImpl, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$18(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsPriceSummaryNavigateToNextStep action) {
        Intrinsics.checkNotNullParameter(action, "action");
        flightsInfoSiteViewModelImpl.handlePriceSummaryClick(action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$21(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick flightsPriceSummaryDialogMessagingCardClick) {
        Intrinsics.checkNotNullParameter(flightsPriceSummaryDialogMessagingCardClick, "flightsPriceSummaryDialogMessagingCardClick");
        String deeplinkUrl = flightsPriceSummaryDialogMessagingCardClick.getDeeplinkUrl();
        if (deeplinkUrl != null) {
            if (StringsKt.m130339n0(deeplinkUrl)) {
                deeplinkUrl = null;
            }
            if (deeplinkUrl != null) {
                C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$12$2$1(flightsInfoSiteViewModelImpl, deeplinkUrl, null), 3, null);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$22(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsDetailsAndFareData action) {
        Intrinsics.checkNotNullParameter(action, "action");
        flightsInfoSiteViewModelImpl.setDetailsAndFarePresentationData(action.m70843c(), action.getLastSelectedOfferTokens());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$5(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsSelectionAction action, Context context) {
        String value;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        FlightsSelectionActionFragment flightsSelectionAction = action.getFlightsSelectionAction();
        if (flightsSelectionAction != null && (value = flightsSelectionAction.getValue()) != null) {
            flightsInfoSiteViewModelImpl.onUpgradeFareSelected(new UpgradedSelectedFareData(value, null, null, action.getLastSelectedOfferToken()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$6(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsClickAction flightsClickAction, Context context) {
        Intrinsics.checkNotNullParameter(flightsClickAction, "<unused var>");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        flightsInfoSiteViewModelImpl.manageViewState(AbstractC81561a.b.f337144a);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$7(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsNavigateToDetailsAndFares dnfData) {
        Intrinsics.checkNotNullParameter(dnfData, "dnfData");
        C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$3$1(flightsInfoSiteViewModelImpl, dnfData, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleActionData$lambda$8(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, AbstractC24049c.FlightsNavigateToSearchResults action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(C4089e1.m18680a(flightsInfoSiteViewModelImpl), null, null, new FlightsInfoSiteViewModelImpl$handleActionData$4$1(flightsInfoSiteViewModelImpl, action, null), 3, null);
        return Unit.f159932a;
    }

    private final void handlePathUsingJourneyContinuationId(com.expedia.flights.search.params.FlightSearchParams params, String journeyContinuationId, FlightsRateDetailsMetaParams parsedRateDetailsMetaParams) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145141(journeyContinuationId, params, parsedRateDetailsMetaParams, null), 3, null);
    }

    private final void handlePriceSummaryClick(AbstractC24049c.FlightsPriceSummaryNavigateToNextStep action) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145151(action, this, null), 3, null);
    }

    private final boolean isFlightDetailsLinkTnlEnabled() {
        return ((Boolean) this.isFlightDetailsLinkTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightDetailsLinkTnlEnabled_delegate$lambda$1(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsInfoSiteViewModelImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPaddingOptimisationDnfEnabled_delegate$lambda$0(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl) {
        return flightsInfoSiteViewModelImpl.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_DNF_SPACING_OPTIMISATION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setJCIDWithoutInsurance(String jcidWithoutInsurance) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145181(jcidWithoutInsurance, this, null), 3, null);
    }

    private final void setUpToolbarData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145201(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTokenForTripProtection(String insuranceContinuationToken) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145231(new InsuranceCriteriaInput(null, AbstractC46506w0.INSTANCE.m146519c(insuranceContinuationToken), null, null, 13, null), null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public Object addFlightDialogData(@NotNull FlightsDialogFragment flightsDialogFragment, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._skipToCheckoutDialog.emit(flightsDialogFragment, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void callFlightsInfoSiteNetworkCalls(FlightSearchParams flightsSearchParams, boolean isFlightsStandalone) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145021(flightsSearchParams, isFlightsStandalone, null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void changeCurrentStep(@NotNull mc1 currentStep) {
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        this._currentStep.setValue(currentStep);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void clearFlightDialogData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145031(null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void displayErrorScreen(boolean showErrorScreen, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel) {
        if (flightsInfoSiteErrorModel != null) {
            this.flightsInfoSiteErrorData = flightsInfoSiteErrorModel;
        }
        FlightsInfoSiteErrorModel flightsInfoSiteErrorModel2 = this.flightsInfoSiteErrorData;
        if (flightsInfoSiteErrorModel2 == null) {
            flightsInfoSiteErrorModel2 = this.flightsInfoSiteHardFailureData;
            if (flightsInfoSiteErrorModel2 == null) {
                flightsInfoSiteErrorModel2 = null;
            } else if (flightsInfoSiteErrorModel2 == null) {
                Intrinsics.m123828w("flightsInfoSiteHardFailureData");
                flightsInfoSiteErrorModel2 = null;
            }
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145091(showErrorScreen, flightsInfoSiteErrorModel2, null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void executePrefetchLogic() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this._currentStep.getValue().ordinal()];
        mc1 mc1Var = i14 != 1 ? i14 != 2 ? null : mc1.f195656g : mc1.f195659j;
        if (this.prefetchSteps == null || mc1Var == null || !getPrefetchSteps().contains(mc1Var)) {
            return;
        }
        this.prefetchManager.prefetchOnce(mc1Var.name(), new C145101(mc1Var, null));
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public FlightsInfoSiteToolbarData getCachedToolbarData(@NotNull mc1 flightsStep, FlightSearchParams flightsSearchParams, boolean isFlightsStandalone) {
        Intrinsics.checkNotNullParameter(flightsStep, "flightsStep");
        this.cacheToolbarData.put((EnumMap<mc1, FlightsInfoSiteToolbarData>) mc1.f195658i, (mc1) FlightsInfoSiteToolbarDataKt.toFlightsInfoSiteToolbarData(getStaticToolbarTitleAndSubTitle(flightsSearchParams, isFlightsStandalone)));
        return this.cacheToolbarData.get(flightsStep);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public ContextInput getContextInput() {
        BexApiContextInputProvider bexApiContextInputProvider = this.bexApiContextInputProvider;
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_TEST;
        ExposureInput exposureInput = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator2 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue2 = TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_FEATURE_GATE;
        return bexApiContextInputProvider.createContextInput(C41063f.m123530q(exposureInput, new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator2, tnLMVTValue2, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue2, false, 2, null).getExperimentId()))));
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public mc1 getCurrentFlightsStep(@NotNull String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        return StringsKt.m130301U(step, "SEATS", false, 2, null) ? mc1.f195659j : StringsKt.m130301U(step, "BAGS", false, 2, null) ? mc1.f195656g : mc1.f195658i;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<mc1> getCurrentStep() {
        return this.currentStep;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public Pair<FlightsDetailsAndFaresPresentation, FlightsOneClickFareLastSelectedTokensInput> getDetailsAndFarePresentationData(int legNumber) {
        if (this.flightsDetailsAndFarePresentationData == null || this.lastSelectedFareData == null) {
            return null;
        }
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = getFlightsDetailsAndFarePresentationData().get(legNumber);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new Pair<>(flightsDetailsAndFaresPresentation, new FlightsOneClickFareLastSelectedTokensInput(companion.m146519c(getLastSelectedFareData().getLastChangedOfferToken()), companion.m146519c(getLastSelectedFareData().getLastSelectedOfferToken())));
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public FlightInfoSiteDetailsStepInputParams getFlightInfoSiteDetailsStepInputParams(boolean updateOCUCard) {
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = this.flightsInfoSiteDataHandler;
        if (flightsRateDetailsDataHandler == null) {
            Intrinsics.m123828w("flightsInfoSiteDataHandler");
            flightsRateDetailsDataHandler = null;
        }
        return FlightsInfoSiteQueryInputKt.toFlightInfoSiteDetailsStepInputParams(FlightsInfoSiteQueryInputKt.toFlightDetailsQueryInputs(flightsRateDetailsDataHandler, i91.f192828g), getContextInput(), updateOCUCard, isFlightDetailsLinkTnlEnabled());
    }

    @NotNull
    public final List<FlightsDetailsAndFaresPresentation> getFlightsDetailsAndFarePresentationData() {
        List<FlightsDetailsAndFaresPresentation> list = this.flightsDetailsAndFarePresentationData;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("flightsDetailsAndFarePresentationData");
        return null;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public FlightsInfoSiteQueryInput getFlightsDetailsQueryInputs() {
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = this.flightsInfoSiteDataHandler;
        if (flightsRateDetailsDataHandler == null) {
            Intrinsics.m123828w("flightsInfoSiteDataHandler");
            flightsRateDetailsDataHandler = null;
        }
        return FlightsInfoSiteQueryInputKt.toFlightDetailsQueryInputs(flightsRateDetailsDataHandler, i91.f192828g);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<AbstractC42983t> getFlightsInfoSiteDetailsUiState() {
        return this.flightsInfoSiteDetailsUiState;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5605i0<FlightsNavigationActions> getFlightsNavigationActionFlow() {
        return this.flightsNavigationActionFlow;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public ShareData.FlightInfo getGrowthButtonData(String cityName, @NotNull String journeyContinuationId) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        IHtmlCompat iHtmlCompat = this.htmlCompat;
        if (cityName == null) {
            cityName = "";
        }
        String cityName2 = SuggestionStrUtils.formatCityName(iHtmlCompat.stripHtml(cityName));
        Intrinsics.checkNotNullExpressionValue(cityName2, "formatCityName(...)");
        return new ShareData.FlightInfo(cityName2, this.brandNameSource.getBrandName(), C41076s.m123584f(TuplesKt.m122991a("journeyContinuationId", journeyContinuationId)), null, 8, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public String getJourneyContinuationId() {
        FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = getFlightsDetailsQueryInputs().getFlightsDetailCriteria().m146515a();
        String journeyContinuationId = flightsDetailCriteriaInputM146515a != null ? flightsDetailCriteriaInputM146515a.getJourneyContinuationId() : null;
        return journeyContinuationId == null ? "" : journeyContinuationId;
    }

    @NotNull
    public final FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation getLastSelectedFareData() {
        FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = this.lastSelectedFareData;
        if (lastSelectedOfferTokensInformation != null) {
            return lastSelectedOfferTokensInformation;
        }
        Intrinsics.m123828w("lastSelectedFareData");
        return null;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getOnDeeplinkResolved() {
        return this._onDeeplinkResolved;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<String> getPdrpDialogId() {
        return this.pdrpDialogId;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5605i0<mc1> getPrefetchNextStep() {
        return this.prefetchNextStep;
    }

    @NotNull
    public final List<mc1> getPrefetchSteps() {
        List list = this.prefetchSteps;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("prefetchSteps");
        return null;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public FlightInfoSitePriceSummaryInputParams getPriceSummaryQueryInputs() {
        return FlightsInfoSiteQueryInputKt.toFlightsPriceSummaryQueryInput(getFlightsDetailsQueryInputs(), getContextInput(), this._currentStep.getValue());
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> getRefreshPageContent() {
        return this.refreshPageContent;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<FlightInfoSitePriceSummaryInputParams> getRefreshPriceSummary() {
        return this.refreshPriceSummary;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public SelectedFareData getSelectedFareData() {
        AbstractC46506w0<String> abstractC46506w0M148178b;
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = this.flightsInfoSiteDataHandler;
        String strM146515a = null;
        if (flightsRateDetailsDataHandler == null) {
            Intrinsics.m123828w("flightsInfoSiteDataHandler");
            flightsRateDetailsDataHandler = null;
        }
        String detailsJourneyContinuationId = flightsRateDetailsDataHandler.getDetailsJourneyContinuationId();
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler2 = this.flightsInfoSiteDataHandler;
        if (flightsRateDetailsDataHandler2 == null) {
            Intrinsics.m123828w("flightsInfoSiteDataHandler");
            flightsRateDetailsDataHandler2 = null;
        }
        String upsellOfferToken = flightsRateDetailsDataHandler2.getUpsellOfferToken();
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler3 = this.flightsInfoSiteDataHandler;
        if (flightsRateDetailsDataHandler3 == null) {
            Intrinsics.m123828w("flightsInfoSiteDataHandler");
            flightsRateDetailsDataHandler3 = null;
        }
        FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken = flightsRateDetailsDataHandler3.getLastSelectedOfferToken();
        if (lastSelectedOfferToken != null && (abstractC46506w0M148178b = lastSelectedOfferToken.m148178b()) != null) {
            strM146515a = abstractC46506w0M148178b.m146515a();
        }
        return new SelectedFareData(detailsJourneyContinuationId, upsellOfferToken, strM146515a, null, null, null, null, Constants.SWIPE_MIN_DISTANCE, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getShouldShowPriceSummary() {
        return this.shouldShowPriceSummary;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<Pair<Boolean, FlightsInfoSiteErrorModel>> getShowErrorScreenFlow() {
        return this.showErrorScreenFlow;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public InterfaceC5625s0<FlightsDialogFragment> getSkipToCheckoutDialog() {
        return this.skipToCheckoutDialog;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public String getTripType() {
        String str = this.tripType;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripType");
        return null;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public String getUpsellOfferToken() {
        AbstractC46506w0<String> abstractC46506w0M162048l;
        FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = getFlightsDetailsQueryInputs().getFlightsDetailCriteria().m146515a();
        if (flightsDetailCriteriaInputM146515a == null || (abstractC46506w0M162048l = flightsDetailCriteriaInputM146515a.m162048l()) == null) {
            return null;
        }
        return abstractC46506w0M162048l.m146515a();
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    @NotNull
    public FlightsActionHandlerOnActionData handleActionData() {
        return new FlightsActionHandlerOnActionData(null, null, null, null, new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$5(this.f51952d, (AbstractC24049c.FlightsSelectionAction) obj, (Context) obj2);
            }
        }, new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$6(this.f51961d, (AbstractC24049c.FlightsClickAction) obj, (Context) obj2);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$7(this.f51962d, (AbstractC24049c.FlightsNavigateToDetailsAndFares) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$8(this.f51963d, (AbstractC24049c.FlightsNavigateToSearchResults) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$10(this.f51964d, (AbstractC24049c.FlightsToastAction) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$12(this.f51965d, (AbstractC24049c.FlightPriceDropProtectionLinkMoreAction) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$13(this.f51966d, (AbstractC24049c.FlightsPriceDropProtectionToggleChange) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$14(this.f51953d, (AbstractC24049c.FlightsDetailsLinkClick) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$16(this.f51954d, (AbstractC24049c.SkipToCheckoutClick) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$17(this.f51955d, (AbstractC24049c.PriceSummaryDetailsClick) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$18(this.f51958d, (AbstractC24049c.FlightsPriceSummaryNavigateToNextStep) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$21(this.f51959d, (AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsInfoSiteViewModelImpl.handleActionData$lambda$22(this.f51960d, (AbstractC24049c.FlightsDetailsAndFareData) obj);
            }
        }, null, null, null, 917519, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void handleDialogClick(FlightsExperienceActionButton.ClientAction dialogClientAction, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145121(dialogClientAction, this, tripType, null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void handleDialogPresentedAnalytics(@NotNull List<FlightsDialogFragment.EgcsDisplayAnalytic> event, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightsDialogFragment.EgcsDisplayAnalytic egcsDisplayAnalytic : event) {
            this.clickstreamTracker.track(new DetailsInterceptPresented(new Event(egcsDisplayAnalytic.getEvent().getClickStreamEventFragment().getEventType(), egcsDisplayAnalytic.getEvent().getClickStreamEventFragment().getEventCategory(), egcsDisplayAnalytic.getEvent().getClickStreamEventFragment().getEventName(), egcsDisplayAnalytic.getEvent().getClickStreamEventFragment().getEventVersion(), null, 16, null), new Experience("Product Details", "Product Details Flight " + tripType, EnumC1352d.f6780e)), egcsDisplayAnalytic.getPayload());
        }
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void handleErrorActionButtonClick() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145131(null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void initializeDataInputs(@NotNull FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler, @NotNull FlightsSearchHandler searchHandler, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsFragmentDataHandler, "flightsRateDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.flightsInfoSiteDataHandler = flightsRateDetailsFragmentDataHandler;
        this.searchHandler = searchHandler;
        this.tripType = tripType;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public boolean isPaddingOptimisationDnfEnabled() {
        return ((Boolean) this.isPaddingOptimisationDnfEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void manageViewState(@NotNull AbstractC81561a viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145161(viewState, this, null), 3, null);
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler = this.flightsInfoSiteDataHandler;
        if (flightsRateDetailsDataHandler == null) {
            Intrinsics.m123828w("flightsInfoSiteDataHandler");
            flightsRateDetailsDataHandler = null;
        }
        flightsRateDetailsDataHandler.setLastSelectedOfferToken(null);
        flightsRateDetailsDataHandler.setUpsellOfferToken(null);
        flightsRateDetailsDataHandler.setInsuranceCriteria(null);
        this.prefetchManager.cancelAllPrefetches();
        this.flightsInfoSitePagePerformance.onScreenViewCleared();
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void onUpgradeFareSelected(@NotNull UpgradedSelectedFareData newFareData) {
        Intrinsics.checkNotNullParameter(newFareData, "newFareData");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145171(newFareData, this, null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void setDetailsAndFarePresentationData(@NotNull List<FlightsDetailsAndFaresPresentation> data, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedToken) {
        Intrinsics.checkNotNullParameter(data, "data");
        setFlightsDetailsAndFarePresentationData(data);
        if (lastSelectedToken != null) {
            setLastSelectedFareData(lastSelectedToken);
        }
    }

    public final void setFlightsDetailsAndFarePresentationData(@NotNull List<FlightsDetailsAndFaresPresentation> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flightsDetailsAndFarePresentationData = list;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void setInsuranceCriteriaDetails(boolean checked, @NotNull AbstractC24049c.FlightsPriceDropProtectionToggleChange action) {
        AbstractC46506w0 abstractC46506w0M146517a;
        String jcidWithoutInsurance;
        FlightsRateDetailsDataHandler flightsRateDetailsDataHandler;
        Intrinsics.checkNotNullParameter(action, "action");
        InsuranceCriteriaFragment insuranceCriteriaFragment = action.getClientActionFragment().getInsuranceCriteriaFragment();
        InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria = insuranceCriteriaFragment != null ? insuranceCriteriaFragment.getInsuranceCriteria() : null;
        InsuranceCriteriaFragment insuranceCriteriaFragment2 = action.getClientActionFragment().getInsuranceCriteriaFragment();
        if (insuranceCriteriaFragment2 != null && (jcidWithoutInsurance = insuranceCriteriaFragment2.getJcidWithoutInsurance()) != null) {
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler2 = this.flightsInfoSiteDataHandler;
            if (flightsRateDetailsDataHandler2 == null) {
                Intrinsics.m123828w("flightsInfoSiteDataHandler");
                flightsRateDetailsDataHandler = null;
            } else {
                flightsRateDetailsDataHandler = flightsRateDetailsDataHandler2;
            }
            FlightsRateDetailsDataHandler.DefaultImpls.setSelectedFare$default(flightsRateDetailsDataHandler, jcidWithoutInsurance, "", null, 4, null);
        }
        String insuranceContinuationToken = insuranceCriteria != null ? insuranceCriteria.getInsuranceContinuationToken() : null;
        if (insuranceContinuationToken == null || insuranceContinuationToken.length() == 0) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        } else {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146519c(insuranceCriteria != null ? insuranceCriteria.getInsuranceContinuationToken() : null);
        }
        AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146517a;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        InsuranceCriteriaInput insuranceCriteriaInput = new InsuranceCriteriaInput(companion.m146519c(insuranceCriteria != null ? insuranceCriteria.getFreePmpCustomerPlacement() : null), abstractC46506w0, null, companion.m146519c(insuranceCriteria != null ? insuranceCriteria.getSelectedProductId() : null), 4, null);
        if (checked) {
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler3 = this.flightsInfoSiteDataHandler;
            if (flightsRateDetailsDataHandler3 == null) {
                Intrinsics.m123828w("flightsInfoSiteDataHandler");
                flightsRateDetailsDataHandler3 = null;
            }
            flightsRateDetailsDataHandler3.setInsuranceCriteria(insuranceCriteriaInput);
            FlightsRateDetailsDataHandler flightsRateDetailsDataHandler4 = this.flightsInfoSiteDataHandler;
            if (flightsRateDetailsDataHandler4 == null) {
                Intrinsics.m123828w("flightsInfoSiteDataHandler");
                flightsRateDetailsDataHandler4 = null;
            }
            flightsRateDetailsDataHandler4.setPreviousInsuranceCriteria(insuranceCriteriaInput);
        } else {
            String insuranceContinuationToken2 = insuranceCriteria != null ? insuranceCriteria.getInsuranceContinuationToken() : null;
            if (insuranceContinuationToken2 == null || insuranceContinuationToken2.length() == 0) {
                FlightsRateDetailsDataHandler flightsRateDetailsDataHandler5 = this.flightsInfoSiteDataHandler;
                if (flightsRateDetailsDataHandler5 == null) {
                    Intrinsics.m123828w("flightsInfoSiteDataHandler");
                    flightsRateDetailsDataHandler5 = null;
                }
                flightsRateDetailsDataHandler5.setInsuranceCriteria(null);
                InsuranceCriteriaFragment insuranceCriteriaFragment3 = action.getClientActionFragment().getInsuranceCriteriaFragment();
                setJCIDWithoutInsurance(insuranceCriteriaFragment3 != null ? insuranceCriteriaFragment3.getJcidWithoutInsurance() : null);
            } else {
                updateTokenForTripProtection(insuranceCriteria != null ? insuranceCriteria.getInsuranceContinuationToken() : null);
            }
        }
        InsuranceCriteriaFragment insuranceCriteriaFragment4 = action.getClientActionFragment().getInsuranceCriteriaFragment();
        InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria2 = insuranceCriteriaFragment4 != null ? insuranceCriteriaFragment4.getInsuranceCriteria() : null;
        InsuranceCriteriaFragment insuranceCriteriaFragment5 = action.getClientActionFragment().getInsuranceCriteriaFragment();
        setPriceDropProtectionSelected(checked, insuranceCriteria2, insuranceCriteriaFragment5 != null ? insuranceCriteriaFragment5.getJcidWithoutInsurance() : null);
    }

    public final void setLastSelectedFareData(@NotNull FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
        Intrinsics.checkNotNullParameter(lastSelectedOfferTokensInformation, "<set-?>");
        this.lastSelectedFareData = lastSelectedOfferTokensInformation;
    }

    public final void setPrefetchSteps(@NotNull List<? extends mc1> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prefetchSteps = list;
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void setPriceDropProtectionSelected(boolean checked, InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteriaInput, String jcidWithoutInsurance) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145191(checked, this, insuranceCriteriaInput, jcidWithoutInsurance, null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void setSearchParams(String searchParams, String rateDetailMetaParams, @NotNull String searchMetaParams) {
        FlightsRateDetailsMetaParams flightRateDetailMetaParamsFromJSON;
        String journeyIdentifier;
        Intrinsics.checkNotNullParameter(searchMetaParams, "searchMetaParams");
        FlightsDataUtil.Companion companion = FlightsDataUtil.INSTANCE;
        com.expedia.flights.search.params.FlightSearchParams flightSearchParamsFromJSON = companion.getFlightSearchParamsFromJSON(searchParams);
        if (flightSearchParamsFromJSON == null || (flightRateDetailMetaParamsFromJSON = companion.getFlightRateDetailMetaParamsFromJSON(rateDetailMetaParams)) == null || (journeyIdentifier = flightRateDetailMetaParamsFromJSON.getJourneyIdentifier()) == null) {
            return;
        }
        handlePathUsingJourneyContinuationId(flightSearchParamsFromJSON, journeyIdentifier, flightRateDetailMetaParamsFromJSON);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void trackReverseProgression() {
        Tracker tracker = this.clickstreamTracker;
        cn0.Event event = new cn0.Event(null, null, null, null, null, 31, null);
        EnumC8397c enumC8397c = EnumC8397c.f42900e;
        String str = this.tripType;
        if (str == null) {
            Intrinsics.m123828w("tripType");
            str = null;
        }
        tracker.track(new StepReverseProgressionSelected(event, new cn0.Experience("Product Details", "Product Details Flight " + str, enumC8397c)), null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void updateDeeplinkState(boolean shouldEmitDeeplink) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145211(shouldEmitDeeplink, null), 3, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel
    public void updatePrefetchDone(@NotNull mc1 flightsStep) {
        Intrinsics.checkNotNullParameter(flightsStep, "flightsStep");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C145221(flightsStep, null), 3, null);
    }

    /* compiled from: FlightsInfoSiteViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2 */
    public static final class C145082<T> implements InterfaceC5606j {
        final /* synthetic */ EGResult<InterfaceC5604i<FlightsInfoSiteLoadingData>> $loadingResult;
        final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C145082(EGResult<? extends InterfaceC5604i<FlightsInfoSiteLoadingData>> eGResult, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl) {
            this.$loadingResult = eGResult;
            this.this$0 = flightsInfoSiteViewModelImpl;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
        
            if (r11.configureFlightsInfoSiteMessagingCard(r0) == r1) goto L30;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1
                if (r0 == 0) goto L13
                r0 = r13
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1 r0 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1 r0 = new com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1
                r0.<init>(r11, r13)
            L18:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.m122984b(r13)
                goto L99
            L2c:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L34:
                java.lang.Object r11 = r0.L$1
                r12 = r11
                com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData r12 = (com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData) r12
                java.lang.Object r11 = r0.L$0
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2 r11 = (com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145082) r11
                kotlin.ResultKt.m122984b(r13)
                goto L5d
            L41:
                kotlin.ResultKt.m122984b(r13)
                com.expedia.bookings.platformfeatures.result.EGResult<aw3.i<com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData>> r13 = r11.$loadingResult
                boolean r2 = r13 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                if (r2 == 0) goto L9c
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r13 = r11.this$0
                aw3.d0 r13 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightInfoSiteLoadingData$p(r13)
                r0.L$0 = r11
                r0.L$1 = r12
                r0.label = r4
                java.lang.Object r13 = r13.emit(r12, r0)
                if (r13 != r1) goto L5d
                goto L98
            L5d:
                h42.c r13 = r12.getFlightsInfoSiteErrorModel()
                if (r13 == 0) goto L68
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r2 = r11.this$0
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$setFlightsInfoSiteHardFailureData$p(r2, r13)
            L68:
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r13 = r11.this$0
                com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler r13 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$getFlightsInfoSiteDataHandler$p(r13)
                r2 = 0
                if (r13 != 0) goto L78
                java.lang.String r13 = "flightsInfoSiteDataHandler"
                kotlin.jvm.internal.Intrinsics.m123828w(r13)
                r5 = r2
                goto L79
            L78:
                r5 = r13
            L79:
                java.lang.String r6 = r12.getJourneyContinuationId()
                r9 = 4
                r10 = 0
                java.lang.String r7 = ""
                r8 = 0
                com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler.DefaultImpls.setSelectedFare$default(r5, r6, r7, r8, r9, r10)
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r12 = r11.this$0
                r12.updateDeeplinkState(r4)
                com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r11 = r11.this$0
                r0.L$0 = r2
                r0.L$1 = r2
                r0.label = r3
                java.lang.Object r11 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$configureFlightsInfoSiteMessagingCard(r11, r0)
                if (r11 != r1) goto L99
            L98:
                return r1
            L99:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            L9c:
                boolean r11 = r13 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                if (r11 != 0) goto Lab
                boolean r11 = r13 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                if (r11 == 0) goto La5
                goto Lab
            La5:
                kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
                r11.<init>()
                throw r11
            Lab:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.C145082.emit(com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((FlightsInfoSiteLoadingData) obj, (Continuation<? super Unit>) continuation);
        }
    }

    public static /* synthetic */ void getFlightsDetailsAndFarePresentationData$annotations() {
    }

    public static /* synthetic */ void getLastSelectedFareData$annotations() {
    }

    public static /* synthetic */ void getPrefetchSteps$annotations() {
    }
}
