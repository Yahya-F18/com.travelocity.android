package com.expedia.flights.rateDetails;

import android.annotation.SuppressLint;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import c32.EnumC7468c;
import com.expedia.analytics.RemoteLoggerExtensionsKt;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorItemData;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapterImpl;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.data.Location;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.CleanlinessLabel;
import com.expedia.bookings.data.flights.CleanlinessPractices;
import com.expedia.bookings.data.flights.CovidHygiene;
import com.expedia.bookings.data.flights.CovidHygieneInfo;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.C14424R;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase;
import com.expedia.flights.network.ancillary.domain.FlightsAncillarySeatMapUseCase;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import com.expedia.flights.network.data.FlightDetailsCard;
import com.expedia.flights.network.details.FlightsRateDetailsRepository;
import com.expedia.flights.network.extensions.FlightsRateDetailsGraphqlExtensions;
import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import com.expedia.flights.pricedrop.data.PriceDropProtectionCardMapper;
import com.expedia.flights.pricedrop.data.PriceDropProtectionDialogMapper;
import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryData;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillarySelectionDataKt;
import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingUseCase;
import com.expedia.flights.search.FlightSearchParamsGraphQLParser;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.search.utils.FlightSearchFragmentJourneyHelper;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.OfferType;
import com.expedia.flights.shared.Screen;
import com.expedia.flights.shared.ScreenType;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.statemanagers.RateDetailsErrorHandler;
import com.expedia.flights.shared.tracking.MergeTraces;
import com.expedia.legacy.data.FlightSearchLeg;
import com.expedia.legacy.network.extensions.FlightsGraphQLExtensions;
import com.expedia.legacy.utils.FlightsDataUtil;
import cr.BaggageAncillaryDetailsLoadedQuery;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import e52.AbstractC24049c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.ExposureInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.FlightsSearchContextInput;
import md0.GraphQLPairInput;
import md0.InsuranceCriteriaInput;
import md0.MoneyInput;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import md0.af2;
import md0.d01;
import md0.fx1;
import md0.i91;
import md0.j31;
import md0.p01;
import md0.ud1;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p415lq.ErrorMessaging;
import p415lq.FlightsAction;
import p415lq.FlightsAirlineAmenityGroup;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsFareChoiceInformation;
import p415lq.FlightsInformationResponse;
import p415lq.FlightsJourneySearchCriteria;
import p415lq.FlightsPlacard;
import p415lq.FlightsPriceSummary;
import p415lq.FlightsTextSection;
import p415lq.InsuranceCriteriaFragment;
import p43.EnumC59477f;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.StepIndicatorData;
import p517pq.ChangeFlightDialogFragment;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadingQuery;
import p573rf.FlightsDetailsJourneySearchCriteriaQuery;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p714wr.FareDetailsFragment;
import p714wr.FareJourneySummaryFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import p714wr.FlightsToggle;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p809zf.InlineNotificationQuery;
import p813zj.ShoppingContext;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import tf.FlightsSelectedJourneyMetadata;
import tf.FlightsUiComponentsMetadata;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: FlightsRateDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000à\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\b\u0017\u0018\u00002\u00020\u0001BÙ\u0003\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\b\u0001\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013\u0012\u0016\b\u0001\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00140\u0013\u0012\u0016\b\u0001\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00140\u0013\u0012\u000e\b\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013\u0012\u000e\b\u0001\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013\u0012\u001a\b\u0001\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d0\u0013\u0012\u000e\b\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0013\u0012\u000e\b\u0001\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0010\u0012\u000e\b\u0001\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0010\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u000e\b\u0001\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0010\u0012\u0006\u00105\u001a\u000204\u0012$\b\u0001\u0010:\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010806\u0012\b\b\u0001\u0010<\u001a\u00020;\u0012\b\b\u0001\u0010=\u001a\u00020;\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\b\b\u0001\u0010O\u001a\u00020N\u0012\b\u0010Q\u001a\u0004\u0018\u00010P¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020TH\u0002¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020TH\u0002¢\u0006\u0004\bX\u0010VJ\u000f\u0010Y\u001a\u00020TH\u0002¢\u0006\u0004\bY\u0010VJ\u000f\u0010Z\u001a\u00020TH\u0002¢\u0006\u0004\bZ\u0010VJ\u001b\u0010_\u001a\u00020^2\n\u0010]\u001a\u00060[j\u0002`\\H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u000202H\u0002¢\u0006\u0004\ba\u0010bJ+\u0010g\u001a\u00020T2\n\u0010]\u001a\u00060[j\u0002`\\2\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010l\u001a\u00020k2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010q\u001a\u00020p2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH\u0002¢\u0006\u0004\bw\u0010xJ\u001f\u0010}\u001a\b\u0012\u0004\u0012\u00020|0{2\b\u0010z\u001a\u0004\u0018\u00010yH\u0002¢\u0006\u0004\b}\u0010~J'\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0\u00140{2\b\u0010z\u001a\u0004\u0018\u00010yH\u0002¢\u0006\u0005\b\u0080\u0001\u0010~J\u0011\u0010\u0081\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b\u0081\u0001\u0010VJ\u001d\u0010\u0083\u0001\u001a\u00020T2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0011\u0010\u0085\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b\u0085\u0001\u0010VJ\u0011\u0010\u0086\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b\u0086\u0001\u0010VJ\u0011\u0010\u0087\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b\u0087\u0001\u0010VJ\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b\u008b\u0001\u0010VJ.\u0010\u0090\u0001\u001a\u00020T2\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u001e2\u0007\u0010\u008f\u0001\u001a\u00020yH\u0003¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001f\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00012\b\u0010\u0092\u0001\u001a\u00030\u008c\u0001H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001a\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u0001*\u00030\u008c\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001a\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u0001*\u00030\u008c\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u0098\u0001J\u001e\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0096\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001b\u0010\u009e\u0001\u001a\u00020T2\u0007\u0010d\u001a\u00030\u009d\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0014\u0010 \u0001\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b¢\u0001\u0010VJ6\u0010£\u0001\u001a\u00020T2\"\u0010:\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010806H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0012\u0010¥\u0001\u001a\u00020\bH\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001f\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00012\b\u0010¨\u0001\u001a\u00030§\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0013\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J.\u0010¯\u0001\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010808H\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0015\u0010²\u0001\u001a\u0005\u0018\u00010±\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0013\u0010´\u0001\u001a\u00030±\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010³\u0001J\u0013\u0010µ\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\bµ\u0001\u0010\u008a\u0001J'\u0010¸\u0001\u001a\u00030\u0088\u00012\u0006\u0010]\u001a\u00020[2\n\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001H\u0016¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u0011\u0010º\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bº\u0001\u0010VJ\u0011\u0010»\u0001\u001a\u00020TH\u0016¢\u0006\u0005\b»\u0001\u0010VJ\u0011\u0010¼\u0001\u001a\u00020TH\u0016¢\u0006\u0005\b¼\u0001\u0010VJ\u0015\u0010½\u0001\u001a\u0005\u0018\u00010±\u0001H\u0016¢\u0006\u0006\b½\u0001\u0010³\u0001J!\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00012\n\u0010]\u001a\u00060[j\u0002`\\H\u0016¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u0012\u0010Á\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0006\bÁ\u0001\u0010¡\u0001J\u0011\u0010Â\u0001\u001a\u00020TH\u0014¢\u0006\u0005\bÂ\u0001\u0010VJ&\u0010Ã\u0001\u001a\u00020T2\n\u0010]\u001a\u00060[j\u0002`\\2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001c\u0010Æ\u0001\u001a\u00020T2\b\u0010Å\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J \u0010È\u0001\u001a\u0004\u0018\u00010\"2\n\u0010]\u001a\u00060[j\u0002`\\H\u0016¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u0012\u0010Ê\u0001\u001a\u00020[H\u0016¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0019\u0010Í\u0001\u001a\t\u0012\u0005\u0012\u00030Ì\u00010\u0014H\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J,\u0010Ï\u0001\u001a\u001c\u0012\u0004\u0012\u00020k\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d\u0018\u00010\u001dH\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0015\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u0001H\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0011\u0010Ô\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bÔ\u0001\u0010VJ\u0015\u0010Õ\u0001\u001a\u0005\u0018\u00010Ñ\u0001H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ó\u0001J\u0013\u0010×\u0001\u001a\u00030Ö\u0001H\u0016¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0015\u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u0001H\u0016¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u001b\u0010Ý\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ü\u00010{H\u0016¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u001b\u0010à\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ß\u00010{H\u0016¢\u0006\u0006\bà\u0001\u0010Þ\u0001J\u001b\u0010â\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010á\u00010\u0014H\u0016¢\u0006\u0006\bâ\u0001\u0010Î\u0001J\u0019\u0010ä\u0001\u001a\t\u0012\u0005\u0012\u00030ã\u00010{H\u0016¢\u0006\u0006\bä\u0001\u0010Þ\u0001J\u0013\u0010æ\u0001\u001a\u00030å\u0001H\u0016¢\u0006\u0006\bæ\u0001\u0010ç\u0001J&\u0010ë\u0001\u001a\u00020T2\b\u0010é\u0001\u001a\u00030è\u00012\b\u0010ê\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0013\u0010í\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\bí\u0001\u0010\u008a\u0001J\u0011\u0010î\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bî\u0001\u0010VJ4\u0010ò\u0001\u001a\u00020T2\t\u0010ï\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010ð\u0001\u001a\u0004\u0018\u00010\u001e2\n\u0010¨\u0001\u001a\u0005\u0018\u00010ñ\u0001H\u0016¢\u0006\u0006\bò\u0001\u0010ó\u0001J&\u0010ö\u0001\u001a\u00020T2\b\u0010õ\u0001\u001a\u00030ô\u00012\b\u0010¨\u0001\u001a\u00030ñ\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u001a\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010ø\u0001H\u0016¢\u0006\u0006\bú\u0001\u0010û\u0001J\u001a\u0010ü\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010ø\u0001H\u0016¢\u0006\u0006\bü\u0001\u0010û\u0001J(\u0010\u0080\u0002\u001a\u00020T2\b\u0010ý\u0001\u001a\u00030\u0088\u00012\n\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u0001H\u0016¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u0011\u0010\u0082\u0002\u001a\u00020TH\u0007¢\u0006\u0005\b\u0082\u0002\u0010VJ'\u0010\u0085\u0002\u001a\u00020T2\t\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0084\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\u001f\u0010\u0088\u0002\u001a\u0005\u0018\u00010ô\u00012\b\u0010\u0087\u0002\u001a\u00030ñ\u0001H\u0016¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J\u0011\u0010\u008a\u0002\u001a\u00020TH\u0016¢\u0006\u0005\b\u008a\u0002\u0010VJ&\u0010\u008d\u0002\u001a\u00020T2\b\u0010\u008c\u0002\u001a\u00030\u008b\u00022\b\u0010\u0087\u0002\u001a\u00030ñ\u0001H\u0016¢\u0006\u0006\b\u008d\u0002\u0010\u008e\u0002J\u0012\u0010\u008f\u0002\u001a\u00020\u001eH\u0016¢\u0006\u0006\b\u008f\u0002\u0010¡\u0001J0\u0010\u0092\u0002\u001a\u0014\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u0002\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u00020\u001d2\n\u0010]\u001a\u00060[j\u0002`\\H\u0016¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002J$\u0010\u0096\u0002\u001a\u00020T2\u0006\u0010]\u001a\u00020[2\b\u0010\u0095\u0002\u001a\u00030\u0094\u0002H\u0016¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002J\u0011\u0010\u0098\u0002\u001a\u00020TH\u0016¢\u0006\u0005\b\u0098\u0002\u0010VJ\u0014\u0010\u0099\u0002\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0006\b\u0099\u0002\u0010¡\u0001J\u0013\u0010\u009a\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u009a\u0002\u0010\u008a\u0001J\u0013\u0010\u009b\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u009b\u0002\u0010\u008a\u0001J\u0013\u0010\u009c\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u009c\u0002\u0010\u008a\u0001J\u0013\u0010\u009d\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u009d\u0002\u0010\u008a\u0001J\u0013\u0010\u009f\u0002\u001a\u00030\u009e\u0002H\u0016¢\u0006\u0006\b\u009f\u0002\u0010 \u0002J\u0013\u0010¡\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b¡\u0002\u0010\u008a\u0001J1\u0010¤\u0002\u001a\u00020T2\u0007\u0010\u0092\u0001\u001a\u00020\u001e2\t\u0010¢\u0002\u001a\u0004\u0018\u00010\u001e2\t\u0010£\u0002\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0006\b¤\u0002\u0010¥\u0002J9\u0010¨\u0002\u001a\u0016\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030§\u00020\u0014\u0012\u0004\u0012\u00020T0¦\u00022\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u008f\u0001\u001a\u00020yH\u0007¢\u0006\u0006\b¨\u0002\u0010©\u0002J'\u0010ª\u0002\u001a\u00020T2\b\u0010\u0092\u0001\u001a\u00030\u008c\u00012\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010yH\u0007¢\u0006\u0006\bª\u0002\u0010«\u0002J\u0013\u0010¬\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b¬\u0002\u0010\u008a\u0001J\u001b\u0010\u00ad\u0002\u001a\u00020T2\u0007\u0010d\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\b\u00ad\u0002\u0010\u009f\u0001J\u001d\u0010¯\u0002\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010®\u0002\u0018\u00010\u0014H\u0016¢\u0006\u0006\b¯\u0002\u0010Î\u0001J\u0013\u0010°\u0002\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b°\u0002\u0010\u008a\u0001J0\u0010´\u0002\u001a\u00020T2\u0010\u0010±\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00020\u00142\n\u0010³\u0002\u001a\u0005\u0018\u00010²\u0002H\u0016¢\u0006\u0006\b´\u0002\u0010µ\u0002J\u001c\u0010¸\u0002\u001a\u00020T2\b\u0010·\u0002\u001a\u00030¶\u0002H\u0016¢\u0006\u0006\b¸\u0002\u0010¹\u0002J\u0015\u0010»\u0002\u001a\u0005\u0018\u00010º\u0002H\u0016¢\u0006\u0006\b»\u0002\u0010¼\u0002R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010½\u0002R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¾\u0002R\u001d\u0010\u0007\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u000f\n\u0005\b\u0007\u0010¿\u0002\u001a\u0006\bÀ\u0002\u0010Á\u0002R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Â\u0002R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ã\u0002R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Ä\u0002R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Å\u0002R\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010Æ\u0002R!\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010Ç\u0002R#\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010Ç\u0002R#\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010Ç\u0002R\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010Ç\u0002R\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010Ç\u0002R'\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d0\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010Ç\u0002R\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010Ç\u0002R\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010Æ\u0002R \u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00108\u0006¢\u0006\u000f\n\u0005\b%\u0010Æ\u0002\u001a\u0006\bÈ\u0002\u0010É\u0002R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010Ê\u0002R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010Ë\u0002R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010Ì\u0002R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010Í\u0002R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010Î\u0002R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010Ï\u0002R\u001b\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010Æ\u0002R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010Ð\u0002R1\u0010:\u001a\u001e\u0012\u0004\u0012\u000207\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u000108068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010Ñ\u0002R\u0015\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010Ò\u0002R\u0015\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010Ò\u0002R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010Ó\u0002R\u0015\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010Ô\u0002R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010Õ\u0002R\u0017\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010Ö\u0002R\u0017\u0010G\u001a\u0004\u0018\u00010F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010×\u0002R\u0015\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010Ø\u0002R\u0015\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010Ù\u0002R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010Ú\u0002R\u0015\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010Û\u0002R)\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bQ\u0010Ü\u0002\u001a\u0006\bÝ\u0002\u0010Þ\u0002\"\u0006\bß\u0002\u0010à\u0002R\u001d\u0010â\u0002\u001a\u00030á\u00028\u0006¢\u0006\u0010\n\u0006\bâ\u0002\u0010ã\u0002\u001a\u0006\bä\u0002\u0010å\u0002RB\u0010é\u0002\u001a-\u0012)\u0012'\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00110ç\u0002 è\u0002*\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00110ç\u0002\u0018\u00010æ\u00020æ\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0002\u0010Ç\u0002RD\u0010ë\u0002\u001a/\u0012+\u0012)\u0012\f\u0012\n\u0012\u0005\u0012\u00030ê\u00020ç\u0002 è\u0002*\u0013\u0012\f\u0012\n\u0012\u0005\u0012\u00030ê\u00020ç\u0002\u0018\u00010æ\u00020æ\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0002\u0010Ç\u0002R.\u0010ì\u0002\u001a\u0011\u0012\r\u0012\u000b è\u0002*\u0004\u0018\u00010T0T0\u00138\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bì\u0002\u0010Ç\u0002\u001a\u0006\bí\u0002\u0010î\u0002R'\u0010ð\u0002\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010ï\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bð\u0002\u0010ñ\u0002\u001a\u0006\bò\u0002\u0010ó\u0002R\u001a\u0010õ\u0002\u001a\u00030ô\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bõ\u0002\u0010ö\u0002R9\u0010÷\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b÷\u0002\u0010ø\u0002\u0012\u0005\bü\u0002\u0010V\u001a\u0006\bù\u0002\u0010Î\u0001\"\u0006\bú\u0002\u0010û\u0002R1\u0010ý\u0002\u001a\u00030²\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bý\u0002\u0010þ\u0002\u0012\u0005\b\u0083\u0003\u0010V\u001a\u0006\bÿ\u0002\u0010\u0080\u0003\"\u0006\b\u0081\u0003\u0010\u0082\u0003R\u001c\u0010\u0085\u0003\u001a\u0005\u0018\u00010\u0084\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0003\u0010\u0086\u0003R\u001b\u0010\u0087\u0003\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0003\u0010\u0088\u0003R\u001a\u0010\u0089\u0003\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0003\u0010\u008a\u0003R\"\u0010\u008b\u0003\u001a\u000b\u0012\u0005\u0012\u00030§\u0001\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0003\u0010ø\u0002R\u001f\u0010\u008d\u0003\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u008c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0003\u0010\u008e\u0003R#\u0010\u008f\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010\u008c\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0003\u0010\u008e\u0003R!\u0010\u0091\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0003\u0010ñ\u0002R)\u0010\u0093\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00030\u0092\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0093\u0003\u0010\u0094\u0003\u001a\u0006\b\u0095\u0003\u0010\u0096\u0003R \u0010\u0097\u0003\u001a\u00030\u0088\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0097\u0003\u0010\u008a\u0003\u001a\u0006\b\u0098\u0003\u0010\u008a\u0001R\u001f\u0010\u009a\u0003\u001a\n\u0012\u0005\u0012\u00030\u0099\u00030\u008c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0003\u0010\u008e\u0003R\u001f\u0010\u009b\u0003\u001a\n\u0012\u0005\u0012\u00030\u0099\u00030\u008c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u008e\u0003R&\u0010\u009d\u0003\u001a\t\u0012\u0005\u0012\u00030\u009c\u00030\u00138\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0003\u0010Ç\u0002\u001a\u0006\b\u009e\u0003\u0010î\u0002R\u001f\u0010\u009f\u0003\u001a\n\u0012\u0005\u0012\u00030ù\u00010\u008c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0003\u0010\u008e\u0003R\u001f\u0010 \u0003\u001a\n\u0012\u0005\u0012\u00030ù\u00010\u008c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0003\u0010\u008e\u0003R\u001c\u0010¢\u0003\u001a\u0005\u0018\u00010¡\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0003\u0010£\u0003R!\u0010¤\u0003\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u008c\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0003\u0010\u008e\u0003R-\u0010¥\u0003\u001a\u0010\u0012\u0005\u0012\u00030è\u0001\u0012\u0005\u0012\u00030\u0088\u0001068\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¥\u0003\u0010Ñ\u0002\u001a\u0006\b¦\u0003\u0010°\u0001R!\u0010©\u0003\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b§\u0003\u0010¨\u0003\u001a\u0006\b©\u0003\u0010\u008a\u0001R!\u0010«\u0003\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0003\u0010¨\u0003\u001a\u0006\b«\u0003\u0010\u008a\u0001R!\u0010\u00ad\u0003\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¬\u0003\u0010¨\u0003\u001a\u0006\b\u00ad\u0003\u0010\u008a\u0001R!\u0010¯\u0003\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0003\u0010¨\u0003\u001a\u0006\b¯\u0003\u0010\u008a\u0001R\u001a\u0010°\u0002\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0002\u0010\u008a\u0003R\u0019\u0010\u0083\u0002\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010°\u0003R*\u0010±\u0003\u001a\u00030\u0088\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0003\u0010\u008a\u0003\u001a\u0006\b²\u0003\u0010\u008a\u0001\"\u0006\b³\u0003\u0010Ç\u0001R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010°\u0003R\u001c\u0010´\u0003\u001a\u0005\u0018\u00010º\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0003\u0010µ\u0003R\u001a\u0010·\u0002\u001a\u00030¶\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0002\u0010¶\u0003R(\u0010º\u0003\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010ø\u00018VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\b·\u0003\u0010û\u0001*\u0006\b¸\u0003\u0010¹\u0003R!\u0010¼\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010ø\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b»\u0003\u0010û\u0001R(\u0010¿\u0003\u001a\n\u0012\u0005\u0012\u00030\u0099\u00030ø\u00018VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\b½\u0003\u0010û\u0001*\u0006\b¾\u0003\u0010¹\u0003R(\u0010Â\u0003\u001a\n\u0012\u0005\u0012\u00030\u0099\u00030ø\u00018VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\bÀ\u0003\u0010û\u0001*\u0006\bÁ\u0003\u0010¹\u0003R\u001f\u0010Ä\u0003\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010ø\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÃ\u0003\u0010û\u0001¨\u0006Å\u0003"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModelImpl;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModel;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;", "flightsRateDetailsRepository", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "htmlCompat", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lvt3/a;", "Lrf/b$b;", "rateDetailsDataSubject", "Lvt3/b;", "", "Lcom/expedia/flights/network/data/FlightDetailsCard;", "flightsDetailsCardResponseSubject", "Llq/pc;", "flightsBannerSubject", "messagingCardResponseSubject", "freeCancellationCardSubject", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotificationsDataSubject", "Lkotlin/Pair;", "", "splitTicketMessagingCardDataSubject", "Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "brandPoliciesDataSubject", "Lwr/ee$f;", "changeFlightsPopUpDataSubject", "Lcom/expedia/flights/pricedrop/data/PdrpSelectedState;", "priceDropProtectionSelectedSubject", "Lcom/expedia/flights/shared/statemanagers/RateDetailsErrorHandler;", "rateDetailsErrorHandler", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "toolbarDataProvider", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "flightsCustomerNotificationsRepository", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapterImpl;", "stepIndicatorAdapter", "Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "flightSearchParamsGraphQLParser", "Lmd0/ef2;", "notificationOptionalContextInputSubject", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "mergeTraces", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "flightsRateDetailsExtensionsData", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "flightsSeatDataHandler", "flightsBaggageDataHandler", "Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;", "deepLinkTraceIdProvider", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillarySeatMapUseCase;", "flightsAncillarySeatMapUseCase", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;", "flightsAncillaryBaggageUseCase", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;", "flightsJourneyContinuationIdGraphqlRepo", "Lcom/expedia/flights/search/utils/FlightSearchFragmentJourneyHelper;", "flightSearchFragmentJourneyHelper", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "insurtechShoppingUseCase", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lvt3/a;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/a;Lvt3/a;Lcom/expedia/flights/shared/statemanagers/RateDetailsErrorHandler;Lcom/expedia/flights/shared/ToolbarDataProvider;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapterImpl;Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;Lvt3/a;Lcom/expedia/flights/shared/tracking/MergeTraces;Ljava/util/Map;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;Lcom/expedia/flights/network/ancillary/domain/FlightsAncillarySeatMapUseCase;Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;Lcom/expedia/flights/search/utils/FlightSearchFragmentJourneyHelper;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;)V", "", "handleFlightDetailsResponseLoaded", "()V", "handleFlightDetailsResponseLoading", "showBaggageAncillary", "showSeatsAncillary", "passUpdatedDataToChildWidgets", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lwr/ee;", "getSelectedJourneyReview", "(I)Lwr/ee;", "getOptionalContextWithRegionId", "()Lmd0/ef2;", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$FlightsStepIndicatorItemAction;", "action", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "stepIndicatorTracking", "handleStepIndicatorAction", "(ILcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$FlightsStepIndicatorItemAction;Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;)V", "Llq/t7$h;", "hygienePresentationNode", "Lcom/expedia/bookings/data/flights/CovidHygieneInfo;", "mapHygienePresentationNode", "(Llq/t7$h;)Lcom/expedia/bookings/data/flights/CovidHygieneInfo;", "Lmd0/i91;", "queryState", "Lcom/expedia/flights/rateDetails/FlightDetailQueryParams;", "getFlightRateDetailsQueryParams", "(Lmd0/i91;)Lcom/expedia/flights/rateDetails/FlightDetailQueryParams;", "Lrf/b;", "getFlightRateDetailsLoadedQuery", "()Lrf/b;", "Lrf/c;", "getFlightRateDetailsLoadingQuery", "()Lrf/c;", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "metaParams", "Lma/w0;", "Lmd0/uc2;", "createMoneyInput", "(Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)Lma/w0;", "Lmd0/df1;", "getQueryParams", "initializeKeyComponents", "jcidWithoutInsurance", "setJCIDWithoutInsurance", "(Ljava/lang/String;)V", "updateSeatAncillaryCheckOutDialogData", "callBaggageAncillaryDetailsData", "callSeatMapAncillaryDetailsData", "", "isFromMetaDeeplink", "()Z", "reportRunningExperiments", "Lcom/expedia/flights/search/params/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "journeyContinuationId", "parsedRateDetailsMetaParams", "handlePathUsingJourneyContinuationId", "(Lcom/expedia/flights/search/params/FlightSearchParams;Ljava/lang/String;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "searchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "convertToFormParams", "(Lcom/expedia/flights/search/params/FlightSearchParams;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lcom/expedia/bookings/data/SuggestionV4;", "getDepartureSuggestion", "(Lcom/expedia/flights/search/params/FlightSearchParams;)Lcom/expedia/bookings/data/SuggestionV4;", "getArrivalSuggestion", "airportCode", "airportCodeToSuggestion", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "Le52/c$h;", "makeFlightSearchCall", "(Le52/c$h;)V", "getDeeplinkResponseTraceId", "()Ljava/lang/String;", "clearDeeplinkResponseTraceId", "setDeeplinkResponseTraceId", "(Ljava/util/Map;)V", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lmd0/p01;", "type", "Lq22/p;", "getCachedData", "(Lmd0/p01;)Lq22/p;", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarTitleAndSubTitle", "()Lcom/expedia/flights/shared/ToolbarData;", "getExtensionsData", "()Ljava/util/Map;", "", "getRateDetailsOpenedAccessibilityString", "()Ljava/lang/CharSequence;", "getCityName", "isFlightsStandalone", "Lpq/e;", "changeFlightDialog", "shouldShowChangeFlightPopup", "(ILpq/e;)Z", "fireFlightsRateDetailsCall", "fireStepIndicatorCall", "fireCustomerNotificationsCall", "getHeader", "Lwr/j1$c;", "getFareSummary", "(I)Lwr/j1$c;", "resultJourneyContinuationId", "onCleared", "handleStepIndicatorChangeFlight", "(ILcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;)V", "selected", "setPriceDropProtectionSelected", "(Z)V", "getChangeFlightPopUpData", "(I)Lwr/ee$f;", "getTotalLegs", "()I", "Lp43/d;", "getStepIndicatorSteps", "()Ljava/util/List;", "getCovidHygienePresentation", "()Lkotlin/Pair;", "Lwr/pg;", "getCovidWidgetTrackingData", "()Lwr/pg;", "updateStepIndicatorJCIDOnBackPress", "getBrandPoliciesTrackingData", "Lcom/expedia/flights/shared/OfferType;", "getSelectedOfferType", "()Lcom/expedia/flights/shared/OfferType;", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "getPriceDropProtectionDialog", "()Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "Lmd0/v21;", "getFlightsDetailComponentsCriteria", "()Lma/w0;", "Lmd0/x21;", "getFlightsDetailCriteriaInput", "Lwr/ee$j;", "getFlightsLoadingHeaders", "Lmd0/hq1;", "getInsuranceCriteria", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "getSelectedFareData", "()Lcom/expedia/flights/fdo/domain/SelectedFareData;", "Lc32/c;", CarsTestingTags.CHECKBOX_COMPONENT, "value", "markKeyComponentsLoaded", "(Lc32/c;Z)V", "shouldMarkKeyComponentsLoaded", "markPageLoadStarted", "id", "error", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "setAncillaryResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lro/b$e;", "ancillaryDetails", "setAncillaryDetails", "(Lro/b$e;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Landroidx/lifecycle/e0;", "Llq/a5;", "getSeatAncillaryCheckOutDialogData", "()Landroidx/lifecycle/e0;", "getBaggageAncillaryCheckOutDialogData", "isPdrpEnabled", "Llq/t7$k;", "placementCard", "updateInsuranceCriteria", "(ZLlq/t7$k;)V", "updateTokenForTripProtection", "insuranceContinuationToken", "tripProtectionEnabled", "setInsuranceCriteriaDetails", "(Ljava/lang/String;Z)V", "flightsAncillaryType", "getAncillaryDetails", "(Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)Lro/b$e;", "onFareChanged", "Lmd0/d01;", "flightsAncillaryDisplayAction", "checkDisplayAction", "(Lmd0/d01;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "getTripType", "Lwr/k6;", "Lmd0/c81;", "getDetailsAndFarePresentationData", "(I)Lkotlin/Pair;", "Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "newFareData", "onUpgradeFareSelected", "(ILcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;)V", "resetPdrpOnBackPress", "getObid", "isOneClickFareUpgradeEnabled", "isRefundabilityAsAnAddonEnabled", "isFlightDetailsLinkEnabled", "isFlightPriceDisplayEnabled", "Lmd0/u40;", "getFlightRateDetailsTnLEvaluationData", "()Lmd0/u40;", "isPerceivedLatencyTnlEnabled", "rateDetailMetaParams", "searchMetaParams", "setSearchParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lrf/e$e;", "processFlightsRateDetailSearchContextFlightsDetailData", "(Lcom/expedia/flights/search/params/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)Lkotlin/jvm/functions/Function1;", "processSearchParams", "(Lcom/expedia/flights/search/params/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "isFISDeeplinkDirectLaunchEnabled", "handleJourneySummaryChangeFlightAction", "Lcom/expedia/flights/rateDetails/JourneyDetails;", "getCachedJourneySummary", "isMetaDeeplinkResolved", "data", "Luq/i0$e;", "lastSelectedToken", "setDetailsAndFarePresentationData", "(Ljava/util/List;Luq/i0$e;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "", "getSupplyOverhead", "()Ljava/lang/Long;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "getFlightsSharedViewModel$flights_release", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lvt3/a;", "Lvt3/b;", "getPriceDropProtectionSelectedSubject", "()Lvt3/a;", "Lcom/expedia/flights/shared/statemanagers/RateDetailsErrorHandler;", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapterImpl;", "Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "Ljava/util/Map;", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillarySeatMapUseCase;", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;", "Lcom/expedia/flights/search/utils/FlightSearchFragmentJourneyHelper;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "getInsurtechShoppingUseCase", "()Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "setInsurtechShoppingUseCase", "(Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lma/e;", "kotlin.jvm.PlatformType", "flightsRateDetailsLoadedResponseSubject", "Lrf/c$b;", "flightsRateDetailsLoadingResponseSubject", "flightsRateDetailsResponseReceived", "getFlightsRateDetailsResponseReceived", "()Lvt3/b;", "Law3/e0;", "flightsRateDetailsLoadingReceived", "Law3/e0;", "getFlightsRateDetailsLoadingReceived", "()Law3/e0;", "Llq/t7;", "flightsRateDetailsResponse", "Llq/t7;", "flightsDetailsAndFarePresentationData", "Ljava/util/List;", "getFlightsDetailsAndFarePresentationData", "setFlightsDetailsAndFarePresentationData", "(Ljava/util/List;)V", "getFlightsDetailsAndFarePresentationData$annotations", "lastSelectedFareData", "Luq/i0$e;", "getLastSelectedFareData", "()Luq/i0$e;", "setLastSelectedFareData", "(Luq/i0$e;)V", "getLastSelectedFareData$annotations", "Lp43/c;", "stepIndicatorData", "Lp43/c;", "customerNotificationsData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "resultReceived", "Z", "flightsSupportedAncillaries", "Landroidx/lifecycle/j0;", "_showRateDetailProgress", "Landroidx/lifecycle/j0;", "_priceDropProtectionData", "Llq/hd$q;", "_priceSummaryDialogDataState", "Law3/s0;", "priceSummaryDialogDataState", "Law3/s0;", "getPriceSummaryDialogDataState", "()Law3/s0;", "showShare", "getShowShare", "Lcom/expedia/flights/rateDetails/FlightsAncillaryCardInput;", "_seatAncillaryCriteriaInput", "_baggageAncillaryCriteriaInput", "Llq/hd;", "flightPriceSummarySubject", "getFlightPriceSummarySubject", "seatsAncillaryFlightsDialogFragment", "baggageAncillaryFlightsDialogFragment", "Lmd0/fx1;", "flightsJourneyPlaybackExperience", "Lmd0/fx1;", "_onDeeplink", "pageUsableKeyComponents", "getPageUsableKeyComponents", "isFISDeeplinkDirectLaunchTnlEnabled$delegate", "Lkotlin/Lazy;", "isFISDeeplinkDirectLaunchTnlEnabled", "isRefundabilityAsAnAddonTnlEnabled$delegate", "isRefundabilityAsAnAddonTnlEnabled", "isFlightDetailsLinkTnlEnabled$delegate", "isFlightDetailsLinkTnlEnabled", "isPriceDisplayTnlEnabled$delegate", "isPriceDisplayTnlEnabled", "Ljava/lang/String;", "pdrpEnabled", "getPdrpEnabled", "setPdrpEnabled", "supplyOverhead", "Ljava/lang/Long;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getShowRateDetailProgress", "getShowRateDetailProgress$delegate", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModelImpl;)Ljava/lang/Object;", "showRateDetailProgress", "getPriceDropProtectionData", "priceDropProtectionData", "getSeatAncillaryCriteriaInput", "getSeatAncillaryCriteriaInput$delegate", "seatAncillaryCriteriaInput", "getBaggageAncillaryCriteriaInput", "getBaggageAncillaryCriteriaInput$delegate", "baggageAncillaryCriteriaInput", "getOnDeeplinkResolved", "onDeeplinkResolved", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class FlightsRateDetailsViewModelImpl extends FlightsRateDetailsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<FlightsAncillaryCardInput> _baggageAncillaryCriteriaInput;

    @NotNull
    private C4103j0<Boolean> _onDeeplink;

    @NotNull
    private C4103j0<FlightsInformationResponse.PlacementCard> _priceDropProtectionData;

    @NotNull
    private final InterfaceC5597e0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> _priceSummaryDialogDataState;

    @NotNull
    private final C4103j0<FlightsAncillaryCardInput> _seatAncillaryCriteriaInput;

    @NotNull
    private final C4103j0<Boolean> _showRateDetailProgress;

    @NotNull
    private final AccessibilityProvider accessibilityProvider;

    @NotNull
    private final C4103j0<FlightsDialogFragment> baggageAncillaryFlightsDialogFragment;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final C78332b<BrandPoliciesData> brandPoliciesDataSubject;

    @NotNull
    private final C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> changeFlightsPopUpDataSubject;

    @NotNull
    private final C83961b compositeDisposable;
    private CustomerNotificationsData customerNotificationsData;

    @NotNull
    private final C78332b<CustomerNotificationsData> customerNotificationsDataSubject;

    @NotNull
    private final DeeplinkTraceIdProvider deepLinkTraceIdProvider;

    @NotNull
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final C78332b<FlightsPriceSummary> flightPriceSummarySubject;

    @NotNull
    private final FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper;

    @NotNull
    private final FlightSearchParamsGraphQLParser flightSearchParamsGraphQLParser;

    @NotNull
    private final FlightsAncillaryBaggageUseCase flightsAncillaryBaggageUseCase;

    @NotNull
    private final FlightsAncillarySeatMapUseCase flightsAncillarySeatMapUseCase;

    @NotNull
    private final FlightsAncillaryDataHandler flightsBaggageDataHandler;

    @NotNull
    private final C78332b<List<FlightsPlacard>> flightsBannerSubject;

    @NotNull
    private final FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository;
    public List<FlightsDetailsAndFaresPresentation> flightsDetailsAndFarePresentationData;

    @NotNull
    private final C78332b<List<FlightDetailsCard>> flightsDetailsCardResponseSubject;

    @NotNull
    private final IFlightsJourneyContinuationIdGraphqlRepo flightsJourneyContinuationIdGraphqlRepo;
    private fx1 flightsJourneyPlaybackExperience;

    @NotNull
    private final Map<Component, Map<String, Object>> flightsRateDetailsExtensionsData;

    @NotNull
    private final C78332b<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>> flightsRateDetailsLoadedResponseSubject;

    @NotNull
    private final InterfaceC5597e0<Boolean> flightsRateDetailsLoadingReceived;

    @NotNull
    private final C78332b<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>> flightsRateDetailsLoadingResponseSubject;

    @NotNull
    private final FlightsRateDetailsRepository flightsRateDetailsRepository;
    private FlightsInformationResponse flightsRateDetailsResponse;

    @NotNull
    private final C78332b<Unit> flightsRateDetailsResponseReceived;

    @NotNull
    private final FlightsAncillaryDataHandler flightsSeatDataHandler;

    @NotNull
    private final FlightsSharedViewModel flightsSharedViewModel;
    private List<? extends p01> flightsSupportedAncillaries;

    @NotNull
    private final C78332b<FlightsPlacard> freeCancellationCardSubject;

    @NotNull
    private final IHtmlCompat htmlCompat;

    @NotNull
    private String insuranceContinuationToken;
    private InsurtechShoppingUseCase insurtechShoppingUseCase;

    /* renamed from: isFISDeeplinkDirectLaunchTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFISDeeplinkDirectLaunchTnlEnabled;

    /* renamed from: isFlightDetailsLinkTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightDetailsLinkTnlEnabled;
    private boolean isMetaDeeplinkResolved;

    /* renamed from: isPriceDisplayTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPriceDisplayTnlEnabled;

    /* renamed from: isRefundabilityAsAnAddonTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isRefundabilityAsAnAddonTnlEnabled;
    private String jcidWithoutInsurance;
    public FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedFareData;

    @NotNull
    private final MergeTraces mergeTraces;

    @NotNull
    private final C78332b<List<FlightsPlacard>> messagingCardResponseSubject;
    private FlightsNavigationSource navigationSource;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> notificationOptionalContextInputSubject;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final Map<EnumC7468c, Boolean> pageUsableKeyComponents;
    private boolean pdrpEnabled;

    @NotNull
    private final C78331a<PdrpSelectedState> priceDropProtectionSelectedSubject;

    @NotNull
    private final InterfaceC5625s0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> priceSummaryDialogDataState;

    @NotNull
    private final C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> rateDetailsDataSubject;

    @NotNull
    private final RateDetailsErrorHandler rateDetailsErrorHandler;
    private final RemoteLogger remoteLogger;
    private boolean resultReceived;

    @NotNull
    private final C4103j0<FlightsDialogFragment> seatsAncillaryFlightsDialogFragment;
    private final boolean showShare;

    @NotNull
    private final C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject;

    @NotNull
    private final StepIndicatorResponseAdapterImpl stepIndicatorAdapter;
    private StepIndicatorData stepIndicatorData;

    @NotNull
    private final StepIndicatorRepository stepIndicatorRepository;

    @NotNull
    private final StringSource stringSource;
    private Long supplyOverhead;

    @NotNull
    private TnLEvaluator tnLEvaluator;

    @NotNull
    private final ToolbarDataProvider toolbarDataProvider;

    /* compiled from: FlightsRateDetailsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightsConstants.FlightsAncillaryType.values().length];
            try {
                iArr[FlightsConstants.FlightsAncillaryType.SEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightsConstants.FlightsAncillaryType.BAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: FlightsRateDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callBaggageAncillaryDetailsData$1", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {1095, 1103}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callBaggageAncillaryDetailsData$1 */
    public static final class C146591 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsAncillaryCriteriaInput $ancillaryInput;
        int label;

        /* compiled from: FlightsRateDetailsViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lcr/b$e;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callBaggageAncillaryDetailsData$1$1", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callBaggageAncillaryDetailsData$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FlightsRateDetailsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightsRateDetailsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.flightsBaggageDataHandler.setBaggageDetailsLoadedQueryData((AbstractC76863d) this.L$0);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C146591(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Continuation<? super C146591> continuation) {
            super(2, continuation);
            this.$ancillaryInput = flightsAncillaryCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsViewModelImpl.this.new C146591(this.$ancillaryInput, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r12, r1, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L60
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L4d
            L1e:
                kotlin.ResultKt.m122984b(r12)
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl r12 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.this
                com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase r12 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.access$getFlightsAncillaryBaggageUseCase$p(r12)
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl r1 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.this
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r1 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.access$getBexApiContextInputProvider$p(r1)
                md0.u40 r5 = r1.getContextInput()
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                md0.i91 r4 = md0.i91.f192828g
                ma.w0 r7 = r1.m146519c(r4)
                cr.b r4 = new cr.b
                md0.b01 r6 = r11.$ancillaryInput
                r9 = 8
                r10 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r11.label = r3
                java.lang.Object r12 = r12.doWork2(r4, r11)
                if (r12 != r0) goto L4d
                goto L5f
            L4d:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callBaggageAncillaryDetailsData$1$1 r1 = new com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callBaggageAncillaryDetailsData$1$1
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl r3 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.this
                r4 = 0
                r1.<init>(r3, r4)
                r11.label = r2
                java.lang.Object r11 = aw3.C5608k.m25696k(r12, r1, r11)
                if (r11 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.C146591.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C146591) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsRateDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callSeatMapAncillaryDetailsData$1", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {1112, 1120}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callSeatMapAncillaryDetailsData$1 */
    public static final class C146601 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsAncillaryCriteriaInput $ancillaryInput;
        int label;

        /* compiled from: FlightsRateDetailsViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lyr/b$c;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callSeatMapAncillaryDetailsData$1$1", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callSeatMapAncillaryDetailsData$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FlightsRateDetailsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightsRateDetailsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.flightsSeatDataHandler.setSeatMapDetailsLoadedQueryData((AbstractC76863d) this.L$0);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C146601(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Continuation<? super C146601> continuation) {
            super(2, continuation);
            this.$ancillaryInput = flightsAncillaryCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsViewModelImpl.this.new C146601(this.$ancillaryInput, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r12, r1, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L5f
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L4c
            L1e:
                kotlin.ResultKt.m122984b(r12)
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl r12 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.this
                com.expedia.flights.network.ancillary.domain.FlightsAncillarySeatMapUseCase r12 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.access$getFlightsAncillarySeatMapUseCase$p(r12)
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl r1 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.this
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r1 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.access$getBexApiContextInputProvider$p(r1)
                md0.u40 r5 = r1.getContextInput()
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                md0.i91 r4 = md0.i91.f192828g
                ma.w0 r8 = r1.m146519c(r4)
                yr.b r4 = new yr.b
                md0.b01 r6 = r11.$ancillaryInput
                r9 = 4
                r10 = 0
                r7 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r11.label = r3
                java.lang.Object r12 = r12.doWork2(r4, r11)
                if (r12 != r0) goto L4c
                goto L5e
            L4c:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callSeatMapAncillaryDetailsData$1$1 r1 = new com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$callSeatMapAncillaryDetailsData$1$1
                com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl r3 = com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.this
                r4 = 0
                r1.<init>(r3, r4)
                r11.label = r2
                java.lang.Object r11 = aw3.C5608k.m25696k(r12, r1, r11)
                if (r11 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.C146601.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C146601) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsRateDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$showBaggageAncillary$1", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$showBaggageAncillary$1 */
    public static final class C146701 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C146701(Continuation<? super C146701> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsViewModelImpl.this.new C146701(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsAncillaryData ancillaryData = FlightsRateDetailsViewModelImpl.this.flightsBaggageDataHandler.getAncillaryData();
            FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl = FlightsRateDetailsViewModelImpl.this;
            C4103j0 c4103j0 = flightsRateDetailsViewModelImpl._baggageAncillaryCriteriaInput;
            p01 p01Var = p01.f197415h;
            String journeyContinuationId = ancillaryData.getJourneyContinuationId();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            c4103j0.mo18675p(new FlightsAncillaryCardInput(new FlightsAncillaryCriteriaInput(null, companion.m146519c(ancillaryData.getAncillaryId()), null, null, p01Var, null, null, journeyContinuationId, companion.m146519c(ancillaryData.getSelectedOfferToken()), 109, null), flightsRateDetailsViewModelImpl.flightsBaggageDataHandler.getInlineErrorMessage()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C146701) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsRateDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$showSeatsAncillary$1", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$showSeatsAncillary$1 */
    public static final class C146711 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C146711(Continuation<? super C146711> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsViewModelImpl.this.new C146711(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsAncillaryData ancillaryData = FlightsRateDetailsViewModelImpl.this.flightsSeatDataHandler.getAncillaryData();
            FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl = FlightsRateDetailsViewModelImpl.this;
            C4103j0 c4103j0 = flightsRateDetailsViewModelImpl._seatAncillaryCriteriaInput;
            p01 p01Var = p01.f197417j;
            String journeyContinuationId = ancillaryData.getJourneyContinuationId();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            c4103j0.mo18675p(new FlightsAncillaryCardInput(new FlightsAncillaryCriteriaInput(null, companion.m146519c(ancillaryData.getAncillaryId()), null, null, p01Var, null, null, journeyContinuationId, companion.m146519c(ancillaryData.getSelectedOfferToken()), 109, null), flightsRateDetailsViewModelImpl.flightsSeatDataHandler.getInlineErrorMessage()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C146711) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsRateDetailsViewModelImpl(@NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull FlightsRateDetailsRepository flightsRateDetailsRepository, @NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull AccessibilityProvider accessibilityProvider, @NotNull StringSource stringSource, @NotNull IHtmlCompat htmlCompat, @NotNull ExtensionProvider extensionProvider, @NotNull C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> rateDetailsDataSubject, @NotNull C78332b<List<FlightDetailsCard>> flightsDetailsCardResponseSubject, @NotNull C78332b<List<FlightsPlacard>> flightsBannerSubject, @NotNull C78332b<List<FlightsPlacard>> messagingCardResponseSubject, @NotNull C78332b<FlightsPlacard> freeCancellationCardSubject, @NotNull C78332b<CustomerNotificationsData> customerNotificationsDataSubject, @NotNull C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject, @NotNull C78332b<BrandPoliciesData> brandPoliciesDataSubject, @NotNull C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> changeFlightsPopUpDataSubject, @NotNull C78331a<PdrpSelectedState> priceDropProtectionSelectedSubject, @NotNull RateDetailsErrorHandler rateDetailsErrorHandler, @NotNull ToolbarDataProvider toolbarDataProvider, @NotNull StepIndicatorRepository stepIndicatorRepository, @NotNull FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository, @NotNull StepIndicatorResponseAdapterImpl stepIndicatorAdapter, @NotNull FlightSearchParamsGraphQLParser flightSearchParamsGraphQLParser, @NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextInputSubject, @NotNull MergeTraces mergeTraces, @NotNull Map<Component, Map<String, Object>> flightsRateDetailsExtensionsData, @NotNull FlightsAncillaryDataHandler flightsSeatDataHandler, @NotNull FlightsAncillaryDataHandler flightsBaggageDataHandler, @NotNull DeeplinkTraceIdProvider deepLinkTraceIdProvider, @NotNull FlightsAncillarySeatMapUseCase flightsAncillarySeatMapUseCase, @NotNull FlightsAncillaryBaggageUseCase flightsAncillaryBaggageUseCase, @NotNull TnLEvaluator tnLEvaluator, RemoteLogger remoteLogger, @NotNull IFetchResources fetchResources, @NotNull IFlightsJourneyContinuationIdGraphqlRepo flightsJourneyContinuationIdGraphqlRepo, @NotNull FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper, @NotNull UISPrimeData.PageIdentity pageIdentity, InsurtechShoppingUseCase insurtechShoppingUseCase) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(flightsRateDetailsRepository, "flightsRateDetailsRepository");
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(htmlCompat, "htmlCompat");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(rateDetailsDataSubject, "rateDetailsDataSubject");
        Intrinsics.checkNotNullParameter(flightsDetailsCardResponseSubject, "flightsDetailsCardResponseSubject");
        Intrinsics.checkNotNullParameter(flightsBannerSubject, "flightsBannerSubject");
        Intrinsics.checkNotNullParameter(messagingCardResponseSubject, "messagingCardResponseSubject");
        Intrinsics.checkNotNullParameter(freeCancellationCardSubject, "freeCancellationCardSubject");
        Intrinsics.checkNotNullParameter(customerNotificationsDataSubject, "customerNotificationsDataSubject");
        Intrinsics.checkNotNullParameter(splitTicketMessagingCardDataSubject, "splitTicketMessagingCardDataSubject");
        Intrinsics.checkNotNullParameter(brandPoliciesDataSubject, "brandPoliciesDataSubject");
        Intrinsics.checkNotNullParameter(changeFlightsPopUpDataSubject, "changeFlightsPopUpDataSubject");
        Intrinsics.checkNotNullParameter(priceDropProtectionSelectedSubject, "priceDropProtectionSelectedSubject");
        Intrinsics.checkNotNullParameter(rateDetailsErrorHandler, "rateDetailsErrorHandler");
        Intrinsics.checkNotNullParameter(toolbarDataProvider, "toolbarDataProvider");
        Intrinsics.checkNotNullParameter(stepIndicatorRepository, "stepIndicatorRepository");
        Intrinsics.checkNotNullParameter(flightsCustomerNotificationsRepository, "flightsCustomerNotificationsRepository");
        Intrinsics.checkNotNullParameter(stepIndicatorAdapter, "stepIndicatorAdapter");
        Intrinsics.checkNotNullParameter(flightSearchParamsGraphQLParser, "flightSearchParamsGraphQLParser");
        Intrinsics.checkNotNullParameter(notificationOptionalContextInputSubject, "notificationOptionalContextInputSubject");
        Intrinsics.checkNotNullParameter(mergeTraces, "mergeTraces");
        Intrinsics.checkNotNullParameter(flightsRateDetailsExtensionsData, "flightsRateDetailsExtensionsData");
        Intrinsics.checkNotNullParameter(flightsSeatDataHandler, "flightsSeatDataHandler");
        Intrinsics.checkNotNullParameter(flightsBaggageDataHandler, "flightsBaggageDataHandler");
        Intrinsics.checkNotNullParameter(deepLinkTraceIdProvider, "deepLinkTraceIdProvider");
        Intrinsics.checkNotNullParameter(flightsAncillarySeatMapUseCase, "flightsAncillarySeatMapUseCase");
        Intrinsics.checkNotNullParameter(flightsAncillaryBaggageUseCase, "flightsAncillaryBaggageUseCase");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(flightsJourneyContinuationIdGraphqlRepo, "flightsJourneyContinuationIdGraphqlRepo");
        Intrinsics.checkNotNullParameter(flightSearchFragmentJourneyHelper, "flightSearchFragmentJourneyHelper");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.flightsRateDetailsRepository = flightsRateDetailsRepository;
        this.flightsSharedViewModel = flightsSharedViewModel;
        this.accessibilityProvider = accessibilityProvider;
        this.stringSource = stringSource;
        this.htmlCompat = htmlCompat;
        this.extensionProvider = extensionProvider;
        this.rateDetailsDataSubject = rateDetailsDataSubject;
        this.flightsDetailsCardResponseSubject = flightsDetailsCardResponseSubject;
        this.flightsBannerSubject = flightsBannerSubject;
        this.messagingCardResponseSubject = messagingCardResponseSubject;
        this.freeCancellationCardSubject = freeCancellationCardSubject;
        this.customerNotificationsDataSubject = customerNotificationsDataSubject;
        this.splitTicketMessagingCardDataSubject = splitTicketMessagingCardDataSubject;
        this.brandPoliciesDataSubject = brandPoliciesDataSubject;
        this.changeFlightsPopUpDataSubject = changeFlightsPopUpDataSubject;
        this.priceDropProtectionSelectedSubject = priceDropProtectionSelectedSubject;
        this.rateDetailsErrorHandler = rateDetailsErrorHandler;
        this.toolbarDataProvider = toolbarDataProvider;
        this.stepIndicatorRepository = stepIndicatorRepository;
        this.flightsCustomerNotificationsRepository = flightsCustomerNotificationsRepository;
        this.stepIndicatorAdapter = stepIndicatorAdapter;
        this.flightSearchParamsGraphQLParser = flightSearchParamsGraphQLParser;
        this.notificationOptionalContextInputSubject = notificationOptionalContextInputSubject;
        this.mergeTraces = mergeTraces;
        this.flightsRateDetailsExtensionsData = flightsRateDetailsExtensionsData;
        this.flightsSeatDataHandler = flightsSeatDataHandler;
        this.flightsBaggageDataHandler = flightsBaggageDataHandler;
        this.deepLinkTraceIdProvider = deepLinkTraceIdProvider;
        this.flightsAncillarySeatMapUseCase = flightsAncillarySeatMapUseCase;
        this.flightsAncillaryBaggageUseCase = flightsAncillaryBaggageUseCase;
        this.tnLEvaluator = tnLEvaluator;
        this.remoteLogger = remoteLogger;
        this.fetchResources = fetchResources;
        this.flightsJourneyContinuationIdGraphqlRepo = flightsJourneyContinuationIdGraphqlRepo;
        this.flightSearchFragmentJourneyHelper = flightSearchFragmentJourneyHelper;
        this.pageIdentity = pageIdentity;
        this.insurtechShoppingUseCase = insurtechShoppingUseCase;
        this.compositeDisposable = new C83961b();
        C78332b<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.flightsRateDetailsLoadedResponseSubject = c78332bM246056c;
        C78332b<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.flightsRateDetailsLoadingResponseSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.flightsRateDetailsResponseReceived = c78332bM246056c3;
        this.flightsRateDetailsLoadingReceived = C5629u0.m25784a(Boolean.FALSE);
        this._showRateDetailProgress = new C4103j0<>();
        this._priceDropProtectionData = new C4103j0<>();
        InterfaceC5597e0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._priceSummaryDialogDataState = interfaceC5597e0M25784a;
        this.priceSummaryDialogDataState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.showShare = this.tnLEvaluator.isVariant(TnLMVTValue.ANDROID_FLIGHT_INFOSITE_SHARING, true);
        this._seatAncillaryCriteriaInput = new C4103j0<>();
        this._baggageAncillaryCriteriaInput = new C4103j0<>();
        C78332b<FlightsPriceSummary> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.flightPriceSummarySubject = c78332bM246056c4;
        this.seatsAncillaryFlightsDialogFragment = new C4103j0<>();
        this.baggageAncillaryFlightsDialogFragment = new C4103j0<>();
        this._onDeeplink = new C4103j0<>();
        this.pageUsableKeyComponents = new LinkedHashMap();
        this.isFISDeeplinkDirectLaunchTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsViewModelImpl.isFISDeeplinkDirectLaunchTnlEnabled_delegate$lambda$0(this.f52087d));
            }
        });
        this.isRefundabilityAsAnAddonTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsViewModelImpl.isRefundabilityAsAnAddonTnlEnabled_delegate$lambda$1(this.f52097d));
            }
        });
        this.isFlightDetailsLinkTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsViewModelImpl.isFlightDetailsLinkTnlEnabled_delegate$lambda$2(this.f52099d));
            }
        });
        this.isPriceDisplayTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsViewModelImpl.isPriceDisplayTnlEnabled_delegate$lambda$3(this.f52101d));
            }
        });
        this.insuranceContinuationToken = "";
        handleFlightDetailsResponseLoaded();
        handleFlightDetailsResponseLoading();
        reportRunningExperiments();
        this.supplyOverhead = null;
    }

    private final SuggestionV4 airportCodeToSuggestion(String airportCode) {
        return FlightsDataUtil.INSTANCE.getSuggestionFromDeeplinkLocation(airportCode);
    }

    private final void callBaggageAncillaryDetailsData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C146591(FlightsRateDetailsViewModelImplKt.getAncillaryDataQueryParams(p01.f197415h, this.flightsBaggageDataHandler), null), 3, null);
    }

    private final void callSeatMapAncillaryDetailsData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C146601(FlightsRateDetailsViewModelImplKt.getAncillaryDataQueryParams(p01.f197417j, this.flightsSeatDataHandler), null), 3, null);
    }

    private final void clearDeeplinkResponseTraceId() {
        this.deepLinkTraceIdProvider.clear();
    }

    private final FlightSearchParams convertToFormParams(com.expedia.flights.search.params.FlightSearchParams searchParams) {
        FlightSearchParams.Builder builder = new FlightSearchParams.Builder(this.fetchResources.mo279873int(C14424R.integer.calendar_max_duration_range_flight), this.fetchResources.mo279873int(C14424R.integer.calendar_max_duration_range_flight));
        List<FlightSearchLeg> queryLegs = searchParams.getQueryLegs();
        Intrinsics.checkNotNullExpressionValue(queryLegs, "getQueryLegs(...)");
        ArrayList<FlightSearchLeg> arrayList = new ArrayList();
        for (Object obj : queryLegs) {
            FlightSearchLeg flightSearchLeg = (FlightSearchLeg) obj;
            if (flightSearchLeg.getArrivalLocation() != null && flightSearchLeg.getDepartureLocation() != null && flightSearchLeg.getDepartureDate() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (FlightSearchLeg flightSearchLeg2 : arrayList) {
            String destinationId = flightSearchLeg2.getArrivalLocation().getDestinationId();
            Intrinsics.checkNotNullExpressionValue(destinationId, "getDestinationId(...)");
            SuggestionV4 suggestionV4AirportCodeToSuggestion = airportCodeToSuggestion(destinationId);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion);
            String destinationId2 = flightSearchLeg2.getDepartureLocation().getDestinationId();
            Intrinsics.checkNotNullExpressionValue(destinationId2, "getDestinationId(...)");
            SuggestionV4 suggestionV4AirportCodeToSuggestion2 = airportCodeToSuggestion(destinationId2);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion2);
            LocalDate departureDate = flightSearchLeg2.getDepartureDate();
            Intrinsics.checkNotNullExpressionValue(departureDate, "getDepartureDate(...)");
            arrayList2.add(new FlightMultiDestinationSearchParam(suggestionV4AirportCodeToSuggestion, suggestionV4AirportCodeToSuggestion2, departureDate));
        }
        FlightSearchParams.Builder builderTrips = builder.trips(arrayList2);
        FlightSearchParams.TripType tripType = searchParams.getTripType();
        if (tripType == null) {
            tripType = (searchParams.getDepartureDate() == null || searchParams.getReturnDate() != null) ? FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.ONE_WAY;
        }
        BaseSearchParams.Builder builderAdults = builderTrips.tripType(tripType).flightCabinClass(searchParams.getFlightCabinClass()).infantSeatingInLap(searchParams.getInfantSeatingInLap()).startDate(searchParams.getDepartureDate()).endDate(searchParams.getReturnDate()).origin(getDepartureSuggestion(searchParams)).destination(getArrivalSuggestion(searchParams)).adults(searchParams.getNumAdults());
        List<ChildTraveler> children = searchParams.getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
        List<ChildTraveler> list = children;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((ChildTraveler) it.next()).getAge()));
        }
        BaseSearchParams.Builder builderChildren = builderAdults.children(CollectionsKt.m123352q1(arrayList3));
        if (!builderChildren.areRequiredParamsFilled() || !builderChildren.hasValidDateDuration()) {
            return null;
        }
        BaseSearchParams baseSearchParamsBuild = builderChildren.build();
        Intrinsics.m123813h(baseSearchParamsBuild, "null cannot be cast to non-null type com.expedia.bookings.data.flights.FlightSearchParams");
        return (FlightSearchParams) baseSearchParamsBuild;
    }

    private final AbstractC46506w0<MoneyInput> createMoneyInput(FlightsRateDetailsMetaParams metaParams) {
        if ((metaParams != null ? metaParams.getPrice() : null) == null || metaParams.getCurrencyCode() == null) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        Intrinsics.m123812g(metaParams.getPrice());
        return new AbstractC46506w0.Present(new MoneyInput(r1.floatValue(), new AbstractC46506w0.Present(metaParams.getCurrencyCode())));
    }

    private final SuggestionV4 getArrivalSuggestion(com.expedia.flights.search.params.FlightSearchParams flightSearchParams) {
        String destinationId;
        Location arrivalLocation = flightSearchParams.getArrivalLocation();
        if (arrivalLocation == null || (destinationId = arrivalLocation.getDestinationId()) == null) {
            return null;
        }
        return airportCodeToSuggestion(destinationId);
    }

    private final String getDeeplinkResponseTraceId() {
        return this.deepLinkTraceIdProvider.getFISTraceId();
    }

    private final SuggestionV4 getDepartureSuggestion(com.expedia.flights.search.params.FlightSearchParams flightSearchParams) {
        String destinationId;
        Location departureLocation = flightSearchParams.getDepartureLocation();
        if (departureLocation == null || (destinationId = departureLocation.getDestinationId()) == null) {
            return null;
        }
        return airportCodeToSuggestion(destinationId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AndroidFlightsRateDetailFlightsDetailLoadedQuery getFlightRateDetailsLoadedQuery() {
        FlightDetailQueryParams flightRateDetailsQueryParams = getFlightRateDetailsQueryParams(i91.f192828g);
        BexApiContextInputProvider bexApiContextInputProvider = this.bexApiContextInputProvider;
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST;
        return new AndroidFlightsRateDetailFlightsDetailLoadedQuery(bexApiContextInputProvider.createContextInput(C41062e.m123518e(new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue, false, 2, null).getExperimentId())))), flightRateDetailsQueryParams.getQueryState(), flightRateDetailsQueryParams.getFlightsDetailCriteria(), flightRateDetailsQueryParams.getFlightsDetailComponentsCriteria(), getInsuranceCriteria(), null, null, this.tnLEvaluator.isVariant(tnLMVTValue, true), 96, null);
    }

    private final AndroidFlightsRateDetailFlightsDetailLoadingQuery getFlightRateDetailsLoadingQuery() {
        FlightDetailQueryParams flightRateDetailsQueryParams = getFlightRateDetailsQueryParams(i91.f192829h);
        return new AndroidFlightsRateDetailFlightsDetailLoadingQuery(this.bexApiContextInputProvider.getContextInput(), flightRateDetailsQueryParams.getQueryState(), isFromMetaDeeplink() ? AbstractC46506w0.INSTANCE.m146517a() : flightRateDetailsQueryParams.getFlightsDetailCriteria(), flightRateDetailsQueryParams.getFlightsDetailComponentsCriteria(), getInsuranceCriteria());
    }

    private final FlightDetailQueryParams getFlightRateDetailsQueryParams(i91 queryState) {
        ud1 tripType;
        String journeyIdentifier;
        FlightSearchParams flightSearchParams = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightSearchParams();
        FlightsRateDetailsMetaParams flightMetaParams = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightMetaParams();
        String detailsJourneyContinuationId = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getDetailsJourneyContinuationId();
        String originalBookingId = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getOriginalBookingId();
        if (flightSearchParams == null || flightMetaParams == null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            return new FlightDetailQueryParams(new AbstractC46506w0.Present(queryState), new AbstractC46506w0.Present(new FlightsDetailCriteriaInput(companion.m146517a(), null, null, null, null, detailsJourneyContinuationId, null, companion.m146519c(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getLastSelectedOfferToken()), companion.m146519c(originalBookingId), companion.m146519c(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getUpsellOfferToken()), 94, null)), null, 4, null);
        }
        FlightSearchParams.TripType tripType2 = flightSearchParams.getTripType();
        if (tripType2 == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202150h;
        }
        ud1 ud1Var = tripType;
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        FlightsSearchContextInput flightsSearchContextInput = new FlightsSearchContextInput(null, null, companion2.m146519c(originalBookingId), null, null, null, ud1Var, 59, null);
        List<FlightsJourneyCriteriaInput> journeyCriteria = flightSearchParams.getJourneyCriteria();
        String journeyIdentifier2 = flightMetaParams.getJourneyIdentifier();
        if (journeyIdentifier2 == null) {
            journeyIdentifier2 = "";
        }
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = new FlightsDetailComponentsCriteriaInput(flightsSearchContextInput, journeyCriteria, journeyIdentifier2, createMoneyInput(flightMetaParams), getQueryParams(flightMetaParams), companion2.m146519c(flightSearchParams.getSearchPreferences()), flightSearchParams.getTravelerDetails(), null, 128, null);
        FlightsRateDetailsMetaParams flightMetaParams2 = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightMetaParams();
        if (flightMetaParams2 == null || (journeyIdentifier = flightMetaParams2.getJourneyIdentifier()) == null) {
            return new FlightDetailQueryParams(new AbstractC46506w0.Present(queryState), null, new AbstractC46506w0.Present(flightsDetailComponentsCriteriaInput), 2, null);
        }
        return new FlightDetailQueryParams(new AbstractC46506w0.Present(queryState), new AbstractC46506w0.Present(new FlightsDetailCriteriaInput(companion2.m146517a(), null, null, null, null, journeyIdentifier, null, companion2.m146519c(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getLastSelectedOfferToken()), companion2.m146519c(originalBookingId), companion2.m146519c(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getUpsellOfferToken()), 94, null)), new AbstractC46506w0.Present(flightsDetailComponentsCriteriaInput));
    }

    private final NotificationOptionalContextInput getOptionalContextWithRegionId() {
        String str;
        AbstractC46506w0 abstractC46506w0M146517a;
        SuggestionV4 arrivalAirport;
        FlightSearchParams flightSearchParams = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightRateDetailsCachedData().getFlightSearchParams();
        if (flightSearchParams == null || (arrivalAirport = flightSearchParams.getArrivalAirport()) == null || (str = arrivalAirport.gaiaId) == null) {
            str = "";
        }
        if (flightSearchParams != null) {
            return new NotificationOptionalContextInput(null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(this.flightSearchParamsGraphQLParser.getJourneyCriteriaListForFlightResults(flightSearchParams)), null, null, null, null, null, null, null, 8159, null);
        }
        if (str.length() > 0) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            abstractC46506w0M146517a = companion.m146519c(C41062e.m123518e(new NotificationOptionalContextJourneyCriteriaInput(null, null, companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(null, null, companion.m146519c(str), 3, null)), null, null, null, null, null, null, 507, null)));
        } else {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        return new NotificationOptionalContextInput(null, null, null, null, null, abstractC46506w0M146517a, null, null, null, null, null, null, null, 8159, null);
    }

    private final AbstractC46506w0<List<GraphQLPairInput>> getQueryParams(FlightsRateDetailsMetaParams metaParams) {
        List<Pair<String, String>> queryParams;
        ArrayList arrayList = new ArrayList();
        if (metaParams != null && (queryParams = metaParams.getQueryParams()) != null) {
            Iterator<T> it = queryParams.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(new GraphQLPairInput((String) pair.m122970e(), (String) pair.m122971f()));
            }
        }
        return new AbstractC46506w0.Present(arrayList);
    }

    private final FlightsStandardFareSelectedJourneyDetails getSelectedJourneyReview(int legNumber) {
        FlightsInformationResponse.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail;
        FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        List<FlightsInformationResponse.FlightsSelectedJourneyDetail> listM141739d = flightsInformationResponse.m141739d();
        if (listM141739d == null || (flightsSelectedJourneyDetail = listM141739d.get(legNumber)) == null || (flightsStandardFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails()) == null) {
            throw new IllegalStateException("Could not get Selected Journey Review");
        }
        return flightsStandardFareSelectedJourneyDetails;
    }

    private final void handleFlightDetailsResponseLoaded() {
        InterfaceC83962c interfaceC83962cSubscribe = this.flightsRateDetailsLoadedResponseSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.handleFlightDetailsResponseLoaded.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> result) {
                FlightsRateDetailsViewModelImpl.this._showRateDetailProgress.mo18673n(Boolean.FALSE);
                FlightsNavigationSource flightsNavigationSource = null;
                FlightsNavigationSource flightsNavigationSource2 = null;
                FlightsNavigationSource flightsNavigationSource3 = null;
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Error) {
                        FlightsRateDetailsViewModelImpl.this.rateDetailsErrorHandler.setErrorData(Screen.RATE_DETAILS, null, (Map) FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData.get(Component.RateDetails.INSTANCE));
                        FlightsNavigationSource flightsNavigationSource4 = FlightsRateDetailsViewModelImpl.this.navigationSource;
                        if (flightsNavigationSource4 == null) {
                            Intrinsics.m123828w("navigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource4;
                        }
                        flightsNavigationSource.navigateFromRateDetailsToError();
                        return;
                    }
                    return;
                }
                Result.Success success = (Result.Success) result;
                AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data data = (AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data) ((C46469e) success.getData()).data;
                Map map = FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData;
                Component.RateDetails rateDetails = Component.RateDetails.INSTANCE;
                map.put(rateDetails, ((C46469e) success.getData()).extensions);
                if (data == null) {
                    FlightsRateDetailsViewModelImpl.this.rateDetailsErrorHandler.setErrorData(Screen.RATE_DETAILS, null, (Map) FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData.get(rateDetails));
                    FlightsNavigationSource flightsNavigationSource5 = FlightsRateDetailsViewModelImpl.this.navigationSource;
                    if (flightsNavigationSource5 == null) {
                        Intrinsics.m123828w("navigationSource");
                    } else {
                        flightsNavigationSource2 = flightsNavigationSource5;
                    }
                    flightsNavigationSource2.navigateFromRateDetailsToError();
                    return;
                }
                if (data.getFlightsDetail().getFlightsInformationResponse().getPriceSummary() == null) {
                    RateDetailsErrorHandler rateDetailsErrorHandler = FlightsRateDetailsViewModelImpl.this.rateDetailsErrorHandler;
                    Screen screen = Screen.RATE_DETAILS;
                    FlightsInformationResponse.ServerErrorMessaging serverErrorMessaging = data.getFlightsDetail().getFlightsInformationResponse().getServerErrorMessaging();
                    rateDetailsErrorHandler.setErrorData(screen, serverErrorMessaging != null ? serverErrorMessaging.getErrorMessaging() : null, (Map) FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData.get(rateDetails));
                    FlightsNavigationSource flightsNavigationSource6 = FlightsRateDetailsViewModelImpl.this.navigationSource;
                    if (flightsNavigationSource6 == null) {
                        Intrinsics.m123828w("navigationSource");
                    } else {
                        flightsNavigationSource3 = flightsNavigationSource6;
                    }
                    flightsNavigationSource3.navigateFromRateDetailsToError();
                    return;
                }
                FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl = FlightsRateDetailsViewModelImpl.this;
                flightsRateDetailsViewModelImpl.setDeeplinkResponseTraceId(flightsRateDetailsViewModelImpl.flightsRateDetailsExtensionsData);
                FlightsRateDetailsViewModelImpl.this.resultReceived = true;
                FlightsRateDetailsViewModelImpl.this.flightsRateDetailsResponse = data.getFlightsDetail().getFlightsInformationResponse();
                FlightsRateDetailsViewModelImpl.this.rateDetailsDataSubject.onNext(data);
                FlightsRateDetailsViewModelImpl.this.passUpdatedDataToChildWidgets();
                FlightsRateDetailsViewModelImpl.this.updateSeatAncillaryCheckOutDialogData();
                FlightsRateDetailsViewModelImpl.this.getFlightsRateDetailsResponseReceived().onNext(Unit.f159932a);
                FlightsInformationResponse.ServerErrorMessaging serverErrorMessaging2 = data.getFlightsDetail().getFlightsInformationResponse().getServerErrorMessaging();
                ErrorMessaging errorMessaging = serverErrorMessaging2 != null ? serverErrorMessaging2.getErrorMessaging() : null;
                FlightsRateDetailsViewModelImpl.this.rateDetailsErrorHandler.resetRateDetailsErrorRetryCount();
                FlightsRateDetailsViewModelImpl.this.rateDetailsErrorHandler.setErrorData(Screen.RATE_DETAILS, errorMessaging, (Map) FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData.get(rateDetails));
                FlightsRateDetailsViewModelImpl.this.mergeTraces.trackMergeTraces(FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData, FlightsRateDetailsViewModelImpl.this.pageIdentity);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void handleFlightDetailsResponseLoading() {
        InterfaceC83962c interfaceC83962cSubscribe = this.flightsRateDetailsLoadingResponseSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.handleFlightDetailsResponseLoading.1

            /* compiled from: FlightsRateDetailsViewModelImpl.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$handleFlightDetailsResponseLoading$1$2", m123675f = "FlightsRateDetailsViewModelImpl.kt", m123676l = {369}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl$handleFlightDetailsResponseLoading$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ FlightsRateDetailsViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = flightsRateDetailsViewModelImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5597e0<Boolean> flightsRateDetailsLoadingReceived = this.this$0.getFlightsRateDetailsLoadingReceived();
                        Boolean boolM123669a = Boxing.m123669a(true);
                        this.label = 1;
                        if (flightsRateDetailsLoadingReceived.emit(boolM123669a, this) == objM68194g) {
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
                    return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>> result) {
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsDetail flightsDetail;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.OnFlightsInformationResponse onFlightsInformationResponse;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsDetail flightsDetail2;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.OnFlightsInformationResponse onFlightsInformationResponse2;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata2;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsDetail flightsDetail3;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.OnFlightsInformationResponse onFlightsInformationResponse3;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata3;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.SelectedJourneyMetadata selectedJourneyMetadata;
                FlightsSelectedJourneyMetadata flightsSelectedJourneyMetadata;
                String journeyContinuationId;
                FlightsRateDetailsMetaParams flightMetaParams;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsDetail flightsDetail4;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.OnFlightsInformationResponse onFlightsInformationResponse4;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata4;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.UiComponentsMetadata uiComponentsMetadata;
                FlightsUiComponentsMetadata flightsUiComponentsMetadata;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsDetail flightsDetail5;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.OnFlightsInformationResponse onFlightsInformationResponse5;
                AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata5;
                if (result instanceof Result.Success) {
                    FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl = FlightsRateDetailsViewModelImpl.this;
                    Result.Success success = (Result.Success) result;
                    AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data data = (AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data) ((C46469e) success.getData()).data;
                    flightsRateDetailsViewModelImpl.flightsSupportedAncillaries = (data == null || (flightsDetail5 = data.getFlightsDetail()) == null || (onFlightsInformationResponse5 = flightsDetail5.getOnFlightsInformationResponse()) == null || (flightsClientMetadata5 = onFlightsInformationResponse5.getFlightsClientMetadata()) == null) ? null : FlightsAncillarySelectionDataKt.getSupportedAncillaries(flightsClientMetadata5);
                    FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl2 = FlightsRateDetailsViewModelImpl.this;
                    AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data data2 = (AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data) ((C46469e) success.getData()).data;
                    flightsRateDetailsViewModelImpl2.flightsJourneyPlaybackExperience = (data2 == null || (flightsDetail4 = data2.getFlightsDetail()) == null || (onFlightsInformationResponse4 = flightsDetail4.getOnFlightsInformationResponse()) == null || (flightsClientMetadata4 = onFlightsInformationResponse4.getFlightsClientMetadata()) == null || (uiComponentsMetadata = flightsClientMetadata4.getUiComponentsMetadata()) == null || (flightsUiComponentsMetadata = uiComponentsMetadata.getFlightsUiComponentsMetadata()) == null) ? null : flightsUiComponentsMetadata.getFlightsJourneyPlaybackExperience();
                    if (FlightsRateDetailsViewModelImpl.this.isFromMetaDeeplink()) {
                        AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data data3 = (AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data) ((C46469e) success.getData()).data;
                        if (data3 != null && (flightsDetail3 = data3.getFlightsDetail()) != null && (onFlightsInformationResponse3 = flightsDetail3.getOnFlightsInformationResponse()) != null && (flightsClientMetadata3 = onFlightsInformationResponse3.getFlightsClientMetadata()) != null && (selectedJourneyMetadata = flightsClientMetadata3.getSelectedJourneyMetadata()) != null && (flightsSelectedJourneyMetadata = selectedJourneyMetadata.getFlightsSelectedJourneyMetadata()) != null && (journeyContinuationId = flightsSelectedJourneyMetadata.getJourneyContinuationId()) != null && (flightMetaParams = FlightsRateDetailsViewModelImpl.this.getFlightsSharedViewModel().getFlightsRateDetailsFragmentDataHandler().getFlightMetaParams()) != null) {
                            flightMetaParams.setJourneyIdentifier(journeyContinuationId);
                        }
                        FlightsRateDetailsViewModelImpl.this.isMetaDeeplinkResolved = true;
                        FlightsRateDetailsViewModelImpl.this.flightsRateDetailsRepository.flightsRateDetailsLoaded(FlightsRateDetailsViewModelImpl.this.getFlightRateDetailsLoadedQuery(), FlightsRateDetailsViewModelImpl.this.flightsRateDetailsLoadedResponseSubject);
                    }
                    AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data data4 = (AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data) ((C46469e) success.getData()).data;
                    if (data4 != null && (flightsDetail2 = data4.getFlightsDetail()) != null && (onFlightsInformationResponse2 = flightsDetail2.getOnFlightsInformationResponse()) != null && (flightsClientMetadata2 = onFlightsInformationResponse2.getFlightsClientMetadata()) != null && FlightsAncillarySelectionDataKt.isSeatSupported(flightsClientMetadata2)) {
                        FlightsRateDetailsViewModelImpl.this.showSeatsAncillary();
                    }
                    AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data data5 = (AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data) ((C46469e) success.getData()).data;
                    if (data5 != null && (flightsDetail = data5.getFlightsDetail()) != null && (onFlightsInformationResponse = flightsDetail.getOnFlightsInformationResponse()) != null && (flightsClientMetadata = onFlightsInformationResponse.getFlightsClientMetadata()) != null && FlightsAncillarySelectionDataKt.isBagsV2Supported(flightsClientMetadata)) {
                        FlightsRateDetailsViewModelImpl.this.showBaggageAncillary();
                    }
                    C84086k.m264625d(C4089e1.m18680a(FlightsRateDetailsViewModelImpl.this), null, null, new AnonymousClass2(FlightsRateDetailsViewModelImpl.this, null), 3, null);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @SuppressLint({"CheckResult"})
    private final void handlePathUsingJourneyContinuationId(com.expedia.flights.search.params.FlightSearchParams params, String journeyContinuationId, FlightsRateDetailsMetaParams parsedRateDetailsMetaParams) {
        AbstractC80849q<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>> flightsSelectedJourneyDetails = this.flightsJourneyContinuationIdGraphqlRepo.getFlightsSelectedJourneyDetails(journeyContinuationId);
        final Function1<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>, Unit> function1ProcessFlightsRateDetailSearchContextFlightsDetailData = processFlightsRateDetailSearchContextFlightsDetailData(params, parsedRateDetailsMetaParams);
        flightsSelectedJourneyDetails.subscribe(new InterfaceC88517g(function1ProcessFlightsRateDetailSearchContextFlightsDetailData) { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImplKt$sam$io_reactivex_rxjava3_functions_Consumer$0
            private final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1ProcessFlightsRateDetailSearchContextFlightsDetailData, "function");
                this.function = function1ProcessFlightsRateDetailSearchContextFlightsDetailData;
            }

            @Override // zs3.InterfaceC88517g
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.handlePathUsingJourneyContinuationId.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Log.m40556e("handlePathUsingJourneyContinuationId", "Error with journeyContinuationIdGraphqlService" + it.getMessage());
            }
        });
    }

    private final void handleStepIndicatorAction(int legNumber, ResultsTemplateActions.FlightsStepIndicatorItemAction action, StepIndicatorTracking stepIndicatorTracking) throws Throwable {
        FlightsSearchHandler.doFlightSearch$default(this.flightsSharedViewModel.getSearchHandler(), legNumber, action.getStepIndicatorJCID(), action.getStepIndicatorJCID(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, (String) null, (InsuranceCriteriaInput) null, this.flightsSharedViewModel.getSearchHandler().getObid(), 64, (Object) null);
        Set<Analytics.Click> analytics = action.getAnalytics();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(analytics, 10));
        for (Analytics.Click click : analytics) {
            arrayList.add(new Pair<>(click.getReferrerId(), click.getLinkName()));
        }
        stepIndicatorTracking.trackClick(arrayList);
    }

    private final void initializeKeyComponents() {
        if (isOneClickFareUpgradeEnabled()) {
            Map<EnumC7468c, Boolean> pageUsableKeyComponents = getPageUsableKeyComponents();
            EnumC7468c enumC7468c = EnumC7468c.f38592e;
            Boolean bool = Boolean.FALSE;
            pageUsableKeyComponents.put(enumC7468c, bool);
            getPageUsableKeyComponents().put(EnumC7468c.f38593f, bool);
        }
        getPageUsableKeyComponents().put(EnumC7468c.f38594g, Boolean.FALSE);
    }

    private final boolean isFISDeeplinkDirectLaunchTnlEnabled() {
        return ((Boolean) this.isFISDeeplinkDirectLaunchTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFISDeeplinkDirectLaunchTnlEnabled_delegate$lambda$0(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsRateDetailsViewModelImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_FIS_DEEPLINK_DIRECT_LAUNCH_TEST, false, 2, null);
    }

    private final boolean isFlightDetailsLinkTnlEnabled() {
        return ((Boolean) this.isFlightDetailsLinkTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightDetailsLinkTnlEnabled_delegate$lambda$2(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsRateDetailsViewModelImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFromMetaDeeplink() {
        if (!this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().isMetaDeepLink()) {
            return false;
        }
        FlightsRateDetailsMetaParams flightMetaParams = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightMetaParams();
        String piid = flightMetaParams != null ? flightMetaParams.getPiid() : null;
        return (piid == null || piid.length() == 0) ? false : true;
    }

    private final boolean isPriceDisplayTnlEnabled() {
        return ((Boolean) this.isPriceDisplayTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPriceDisplayTnlEnabled_delegate$lambda$3(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsRateDetailsViewModelImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_PRICE_LOCKUP, false, 2, null);
    }

    private final boolean isRefundabilityAsAnAddonTnlEnabled() {
        return ((Boolean) this.isRefundabilityAsAnAddonTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isRefundabilityAsAnAddonTnlEnabled_delegate$lambda$1(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsRateDetailsViewModelImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_REFUNDABILITY_AS_AN_ADDON_FEATURE_GATE, false, 2, null) && TnLEvaluator.DefaultImpls.isVariant$default(flightsRateDetailsViewModelImpl.tnLEvaluator, TnLMVTValue.FLIGHTS_REFUNDABILITY_AS_AN_ADDON_TEST, false, 2, null);
    }

    private final void makeFlightSearchCall(AbstractC24049c.FlightsNavigateToSearchResults action) throws Throwable {
        FlightsAction.StepIndicator stepIndicator;
        FlightsAction.JourneySearchCriteria journeySearchCriteria;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        FlightsSearchHandler searchHandler = this.flightsSharedViewModel.getSearchHandler();
        int legIndex = action.getLegIndex();
        FlightsAction flightsNavigateToSearchResults = action.getFlightsNavigateToSearchResults();
        String journeyContinuationId = null;
        String journeysContinuationId = (flightsNavigateToSearchResults == null || (journeySearchCriteria = flightsNavigateToSearchResults.getJourneySearchCriteria()) == null || (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) == null || (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) == null) ? null : flightsSearchContext.getJourneysContinuationId();
        FlightsAction flightsNavigateToSearchResults2 = action.getFlightsNavigateToSearchResults();
        if (flightsNavigateToSearchResults2 != null && (stepIndicator = flightsNavigateToSearchResults2.getStepIndicator()) != null) {
            journeyContinuationId = stepIndicator.getJourneyContinuationId();
        }
        FlightsSearchHandler.doFlightSearch$default(searchHandler, legIndex, journeysContinuationId, journeyContinuationId, (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, (String) null, (InsuranceCriteriaInput) null, this.flightsSharedViewModel.getSearchHandler().getObid(), 64, (Object) null);
    }

    private final CovidHygieneInfo mapHygienePresentationNode(FlightsInformationResponse.HygieneAmenitiesPresentation hygienePresentationNode) {
        ArrayList arrayList;
        List<FlightsInformationResponse.AirlineAmenityGroup> listM141761a = hygienePresentationNode.m141761a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM141761a, 10));
        for (FlightsInformationResponse.AirlineAmenityGroup airlineAmenityGroup : listM141761a) {
            String headerText = airlineAmenityGroup.getFlightsAirlineAmenityGroup().getHeaderText();
            List<FlightsAirlineAmenityGroup.Amenity> listM141170a = airlineAmenityGroup.getFlightsAirlineAmenityGroup().m141170a();
            if (listM141170a != null) {
                List<FlightsAirlineAmenityGroup.Amenity> list = listM141170a;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (FlightsAirlineAmenityGroup.Amenity amenity : list) {
                    arrayList.add(new CleanlinessPractices(new CleanlinessLabel(amenity.getLabel(), amenity.getIcon().getId()), amenity.getSubLabel(), amenity.getAccessibility()));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new CovidHygiene(headerText, arrayList));
        }
        return new CovidHygieneInfo(arrayList2, hygienePresentationNode.getDisclaimerMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void passUpdatedDataToChildWidgets() {
        FlightsPriceSummary flightsPriceSummary;
        C78332b<List<FlightDetailsCard>> c78332b = this.flightsDetailsCardResponseSubject;
        FlightsRateDetailsGraphqlExtensions flightsRateDetailsGraphqlExtensions = FlightsRateDetailsGraphqlExtensions.INSTANCE;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        FlightsInformationResponse flightsInformationResponse2 = null;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        c78332b.onNext(flightsRateDetailsGraphqlExtensions.toDetailsCardData(flightsInformationResponse));
        FlightsInformationResponse flightsInformationResponse3 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse3 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse3 = null;
        }
        FlightsInformationResponse.PriceSummary priceSummary = flightsInformationResponse3.getPriceSummary();
        if (priceSummary != null && (flightsPriceSummary = priceSummary.getFlightsPriceSummary()) != null) {
            getFlightPriceSummarySubject().onNext(flightsPriceSummary);
        }
        FlightsInformationResponse flightsInformationResponse4 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse4 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse4 = null;
        }
        List<FlightsPlacard> bannerData = flightsRateDetailsGraphqlExtensions.toBannerData(flightsInformationResponse4);
        if (bannerData != null) {
            this.flightsBannerSubject.onNext(bannerData);
        }
        FlightsInformationResponse flightsInformationResponse5 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse5 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse5 = null;
        }
        List<FlightsPlacard> messagingCardsData = flightsRateDetailsGraphqlExtensions.toMessagingCardsData(flightsInformationResponse5);
        if (messagingCardsData != null) {
            this.messagingCardResponseSubject.onNext(messagingCardsData);
        }
        FlightsInformationResponse flightsInformationResponse6 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse6 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse6 = null;
        }
        FlightsPlacard flightsPlacardInfo = flightsRateDetailsGraphqlExtensions.toFlightsPlacardInfo(flightsInformationResponse6);
        if (flightsPlacardInfo != null) {
            this.freeCancellationCardSubject.onNext(flightsPlacardInfo);
        }
        FlightsInformationResponse flightsInformationResponse7 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse7 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse7 = null;
        }
        Pair<String, String> splitTicketMessagingInfo = flightsRateDetailsGraphqlExtensions.toSplitTicketMessagingInfo(flightsInformationResponse7);
        if (splitTicketMessagingInfo != null) {
            this.splitTicketMessagingCardDataSubject.onNext(splitTicketMessagingInfo);
        }
        CustomerNotificationsData customerNotificationsData = this.customerNotificationsData;
        if (customerNotificationsData != null) {
            this.customerNotificationsDataSubject.onNext(customerNotificationsData);
        }
        C78332b<BrandPoliciesData> c78332b2 = this.brandPoliciesDataSubject;
        FlightsInformationResponse flightsInformationResponse8 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse8 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse8 = null;
        }
        c78332b2.onNext(flightsRateDetailsGraphqlExtensions.toBrandPoliciesData(flightsInformationResponse8));
        C4103j0<FlightsInformationResponse.PlacementCard> c4103j0 = this._priceDropProtectionData;
        FlightsInformationResponse flightsInformationResponse9 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse9 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse9 = null;
        }
        c4103j0.mo18673n(flightsRateDetailsGraphqlExtensions.toPriceDropProtectionCard(flightsInformationResponse9));
        InterfaceC5597e0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> interfaceC5597e0 = this._priceSummaryDialogDataState;
        FlightsInformationResponse flightsInformationResponse10 = this.flightsRateDetailsResponse;
        if (flightsInformationResponse10 == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
        } else {
            flightsInformationResponse2 = flightsInformationResponse10;
        }
        interfaceC5597e0.setValue(flightsRateDetailsGraphqlExtensions.toFlightsLoadedPriceSummary(flightsInformationResponse2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processFlightsRateDetailSearchContextFlightsDetailData$lambda$31(FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl, com.expedia.flights.search.params.FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        flightsRateDetailsViewModelImpl.processSearchParams(flightsRateDetailsViewModelImpl.flightSearchFragmentJourneyHelper.getFlightSearchParamsForDeepLink(flightSearchParams, it), flightsRateDetailsMetaParams);
        return Unit.f159932a;
    }

    private final void reportRunningExperiments() {
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(remoteLogger, this.tnLEvaluator, TnLMVTValue.FLIGHTS_FIS_SEAT_SELECTION);
        }
        RemoteLogger remoteLogger2 = this.remoteLogger;
        if (remoteLogger2 != null) {
            RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(remoteLogger2, this.tnLEvaluator, TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_TEST);
        }
        RemoteLogger remoteLogger3 = this.remoteLogger;
        if (remoteLogger3 != null) {
            RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(remoteLogger3, this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDeeplinkResponseTraceId(Map<Component, Map<String, Object>> flightsRateDetailsExtensionsData) {
        String deeplinkResponseTraceId = getDeeplinkResponseTraceId();
        if (deeplinkResponseTraceId != null) {
            if (StringsKt.m130339n0(deeplinkResponseTraceId)) {
                deeplinkResponseTraceId = null;
            }
            if (deeplinkResponseTraceId != null) {
                flightsRateDetailsExtensionsData.put(Component.DeeplinkTraceID.INSTANCE, C41077t.m123592l(TuplesKt.m122991a("analytics", C41063f.m123521h(C41077t.m123592l(TuplesKt.m122991a(ReqResponseLog.KEY_TRACE_ID, deeplinkResponseTraceId), TuplesKt.m122991a("applicationName", FlightsConstants.BEX_API_FLIGHTS))))));
                clearDeeplinkResponseTraceId();
            }
        }
    }

    private final void setJCIDWithoutInsurance(String jcidWithoutInsurance) {
        if (jcidWithoutInsurance != null) {
            FlightsRateDetailsDataHandler.DefaultImpls.setSelectedFare$default(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler(), jcidWithoutInsurance, this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getStepIndicatorJourneyContinuationId(), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBaggageAncillary() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C146701(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSeatsAncillary() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C146711(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSeatAncillaryCheckOutDialogData() {
        ArrayList arrayList;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        ArrayList arrayList2 = null;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        FlightsInformationResponse.PriceSummary priceSummary = flightsInformationResponse.getPriceSummary();
        List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> ancillaryDialogData = priceSummary != null ? FlightsRateDetailsGraphqlExtensions.INSTANCE.toAncillaryDialogData(priceSummary) : null;
        if (ancillaryDialogData != null) {
            arrayList = new ArrayList();
            for (Object obj : ancillaryDialogData) {
                if (((FlightsPriceSummary.FlightsAncillaryAlertDialogList) obj).getFlightsDialogFragment().getDialogId() == j31.f193352M) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.seatsAncillaryFlightsDialogFragment.mo18675p(((FlightsPriceSummary.FlightsAncillaryAlertDialogList) CollectionsKt.m123361v0(arrayList)).getFlightsDialogFragment());
        }
        if (ancillaryDialogData != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : ancillaryDialogData) {
                if (((FlightsPriceSummary.FlightsAncillaryAlertDialogList) obj2).getFlightsDialogFragment().getDialogId() == j31.f193374m) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        this.baggageAncillaryFlightsDialogFragment.mo18675p(((FlightsPriceSummary.FlightsAncillaryAlertDialogList) CollectionsKt.m123361v0(arrayList2)).getFlightsDialogFragment());
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void checkDisplayAction(@NotNull d01 flightsAncillaryDisplayAction, @NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDisplayAction, "flightsAncillaryDisplayAction");
        Intrinsics.checkNotNullParameter(flightsAncillaryType, "flightsAncillaryType");
        this.flightsBaggageDataHandler.setBaggageDetailsLoadedQueryData(null);
        this.flightsSeatDataHandler.setSeatMapDetailsLoadedQueryData(null);
        if (flightsAncillaryDisplayAction == d01.f189530h) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[flightsAncillaryType.ordinal()];
            if (i14 == 1) {
                callSeatMapAncillaryDetailsData();
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                callBaggageAncillaryDetailsData();
            }
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void fireCustomerNotificationsCall() {
        NotificationOptionalContextInput optionalContextWithRegionId = getOptionalContextWithRegionId();
        this.notificationOptionalContextInputSubject.onNext(optionalContextWithRegionId);
        InterfaceC83962c interfaceC83962cSubscribe = this.flightsCustomerNotificationsRepository.customerNotifications(Integer.MAX_VALUE, new InlineNotificationQuery(this.bexApiContextInputProvider.getContextInput(), zl2.f207715k, xx1.f206406j, af2.f187794g, optionalContextWithRegionId, null, 32, null), Constants.FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE).filter(new InterfaceC88527q() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.fireCustomerNotificationsCall.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Pair<Integer, ? extends EGResult<CustomerNotificationsData>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.m122970e().intValue() == Integer.MAX_VALUE && !it.m122971f().isErrorAndEmpty();
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.fireCustomerNotificationsCall.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<CustomerNotificationsData> apply(Pair<Integer, ? extends EGResult<CustomerNotificationsData>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.m122971f();
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.fireCustomerNotificationsCall.3
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<CustomerNotificationsData> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl = FlightsRateDetailsViewModelImpl.this;
                CustomerNotificationsData data = it.getData();
                Intrinsics.m123813h(data, "null cannot be cast to non-null type com.expedia.flights.shared.customerNotifications.CustomerNotificationsData");
                flightsRateDetailsViewModelImpl.customerNotificationsData = data;
                Map map = FlightsRateDetailsViewModelImpl.this.flightsRateDetailsExtensionsData;
                Component.CustomerNotification customerNotification = Component.CustomerNotification.INSTANCE;
                CustomerNotificationsData data2 = it.getData();
                map.put(customerNotification, data2 != null ? data2.getExtensions() : null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void fireFlightsRateDetailsCall() {
        this._showRateDetailProgress.mo18673n(Boolean.TRUE);
        if (isFromMetaDeeplink()) {
            this.flightsRateDetailsRepository.flightsRateDetailsLoading(getFlightRateDetailsLoadingQuery(), this.flightsRateDetailsLoadingResponseSubject);
            return;
        }
        this.flightsRateDetailsRepository.flightsRateDetailsLoaded(getFlightRateDetailsLoadedQuery(), this.flightsRateDetailsLoadedResponseSubject);
        List<? extends p01> list = this.flightsSupportedAncillaries;
        if (list == null) {
            this.flightsRateDetailsRepository.flightsRateDetailsLoading(getFlightRateDetailsLoadingQuery(), this.flightsRateDetailsLoadingResponseSubject);
            return;
        }
        if (FlightsAncillarySelectionDataKt.isSeatSupported(list)) {
            showSeatsAncillary();
        }
        if (FlightsAncillarySelectionDataKt.isBagsV2Supported(list)) {
            showBaggageAncillary();
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void fireStepIndicatorCall() {
        if (this.flightsSharedViewModel.isPackagesFlow()) {
            InterfaceC83962c interfaceC83962cSubscribe = StepIndicatorRepository.DefaultImpls.stepIndicator$default(this.stepIndicatorRepository, Integer.MAX_VALUE, Constants.FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE, new AbstractC46506w0.Present(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getStepIndicatorJourneyContinuationId()), null, null, AbstractC46506w0.INSTANCE.m146519c(this.flightsSharedViewModel.getSearchHandler().getObid()), 24, null).filter(new InterfaceC88527q() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.fireStepIndicatorCall.1
                @Override // zs3.InterfaceC88527q
                public final boolean test(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.m122970e().intValue() != Integer.MAX_VALUE) {
                        return false;
                    }
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data = it.m122971f().getData();
                    return (data != null ? (AndroidMultiItemStepIndicatorQuery.Data) data.data : null) != null;
                }
            }).mapOptional(new InterfaceC88525o() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.fireStepIndicatorCall.2
                @Override // zs3.InterfaceC88525o
                public final Optional<? extends StepIndicatorData> apply(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> it) {
                    StepIndicatorData mapped$default;
                    Intrinsics.checkNotNullParameter(it, "it");
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data = it.m122971f().getData();
                    if (data != null) {
                        FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl = FlightsRateDetailsViewModelImpl.this;
                        Map map = flightsRateDetailsViewModelImpl.flightsRateDetailsExtensionsData;
                        Component.StepIndicator stepIndicator = Component.StepIndicator.INSTANCE;
                        map.put(stepIndicator, data.extensions);
                        mapped$default = StepIndicatorResponseAdapter.DefaultImpls.toMapped$default(flightsRateDetailsViewModelImpl.stepIndicatorAdapter, data, flightsRateDetailsViewModelImpl.extensionProvider.getExtension(stepIndicator), false, 4, null);
                    } else {
                        mapped$default = null;
                    }
                    return Optional.ofNullable(mapped$default);
                }
            }).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl.fireStepIndicatorCall.3
                @Override // zs3.InterfaceC88517g
                public final void accept(StepIndicatorData it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    FlightsRateDetailsViewModelImpl.this.stepIndicatorData = it;
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AccessibilityProvider getAccessibilityProvider() {
        return this.accessibilityProvider;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails(@NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType) {
        Intrinsics.checkNotNullParameter(flightsAncillaryType, "flightsAncillaryType");
        return WhenMappings.$EnumSwitchMapping$0[flightsAncillaryType.ordinal()] == 1 ? this.flightsSeatDataHandler.getAncillaryDetails() : this.flightsBaggageDataHandler.getAncillaryDetails();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryCheckOutDialogData() {
        return this.baggageAncillaryFlightsDialogFragment;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<FlightsAncillaryCardInput> getBaggageAncillaryCriteriaInput() {
        return this._baggageAncillaryCriteriaInput;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public FlightsToggle getBrandPoliciesTrackingData() {
        FlightsTextSection flightsTextSection;
        FlightsTextSection.DisplayAction displayAction;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        FlightsInformationResponse.BrandPolicies brandPolicies = flightsInformationResponse.getBrandPolicies();
        if (brandPolicies == null || (flightsTextSection = brandPolicies.getFlightsTextSection()) == null || (displayAction = flightsTextSection.getDisplayAction()) == null) {
            return null;
        }
        return displayAction.getFlightsToggle();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public PreLoadAncillaryCardSection getCachedData(@NotNull p01 type) {
        JourneyDetails[] journeyDetails;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.flightsSharedViewModel.getSearchHandler().isPerceivedLatencyFlowEnabled(0) || (journeyDetails = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightRateDetailsCachedData().getJourneyDetails()) == null) {
            return null;
        }
        return FlightsRateDetailsGraphqlExtensions.INSTANCE.toPreLoadedAncillaryInfo(journeyDetails, type);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public List<JourneyDetails> getCachedJourneySummary() {
        JourneyDetails[] journeyDetails;
        if (!this.flightsSharedViewModel.getSearchHandler().isPerceivedLatencyFlowEnabled(0) || (journeyDetails = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightRateDetailsCachedData().getJourneyDetails()) == null) {
            return null;
        }
        return ArraysKt___ArraysKt.m123250c1(journeyDetails);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog getChangeFlightPopUpData(int legNumber) {
        return getSelectedJourneyReview(legNumber).getChangeFlightDialog();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public CharSequence getCityName() {
        String str;
        SuggestionV4 destination;
        SuggestionV4.RegionNames regionNames;
        IHtmlCompat iHtmlCompat = this.htmlCompat;
        FlightSearchParams searchParams = this.flightsSharedViewModel.getSearchHandler().getSearchParams();
        if (searchParams == null || (destination = searchParams.getDestination()) == null || (regionNames = destination.regionNames) == null || (str = regionNames.displayName) == null) {
            str = "";
        }
        String cityName = SuggestionStrUtils.formatCityName(iHtmlCompat.stripHtml(str));
        Intrinsics.checkNotNullExpressionValue(cityName, "formatCityName(...)");
        return cityName;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public Pair<CovidHygieneInfo, Pair<String, String>> getCovidHygienePresentation() {
        String action;
        FlightsTextSection flightsTextSection;
        FlightsTextSection.DisplayAction displayAction;
        FlightsToggle flightsToggle;
        FlightsToggle.ExpandActionable expandActionable;
        String action2;
        FlightsTextSection flightsTextSection2;
        FlightsTextSection.DisplayAction displayAction2;
        FlightsToggle flightsToggle2;
        FlightsToggle.CollapseActionable collapseActionable;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        FlightsInformationResponse.HygieneAmenitiesPresentation hygieneAmenitiesPresentation = flightsInformationResponse.getHygieneAmenitiesPresentation();
        if (hygieneAmenitiesPresentation == null) {
            return null;
        }
        CovidHygieneInfo covidHygieneInfoMapHygienePresentationNode = mapHygienePresentationNode(hygieneAmenitiesPresentation);
        FlightsInformationResponse.AmenitiesAction amenitiesAction = hygieneAmenitiesPresentation.getAmenitiesAction();
        String str = "";
        if (amenitiesAction == null || (flightsTextSection2 = amenitiesAction.getFlightsTextSection()) == null || (displayAction2 = flightsTextSection2.getDisplayAction()) == null || (flightsToggle2 = displayAction2.getFlightsToggle()) == null || (collapseActionable = flightsToggle2.getCollapseActionable()) == null || (action = collapseActionable.getAction()) == null) {
            action = "";
        }
        FlightsInformationResponse.AmenitiesAction amenitiesAction2 = hygieneAmenitiesPresentation.getAmenitiesAction();
        if (amenitiesAction2 != null && (flightsTextSection = amenitiesAction2.getFlightsTextSection()) != null && (displayAction = flightsTextSection.getDisplayAction()) != null && (flightsToggle = displayAction.getFlightsToggle()) != null && (expandActionable = flightsToggle.getExpandActionable()) != null && (action2 = expandActionable.getAction()) != null) {
            str = action2;
        }
        return new Pair<>(covidHygieneInfoMapHygienePresentationNode, new Pair(action, str));
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public FlightsToggle getCovidWidgetTrackingData() {
        FlightsInformationResponse.AmenitiesAction amenitiesAction;
        FlightsTextSection flightsTextSection;
        FlightsTextSection.DisplayAction displayAction;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        FlightsInformationResponse.HygieneAmenitiesPresentation hygieneAmenitiesPresentation = flightsInformationResponse.getHygieneAmenitiesPresentation();
        if (hygieneAmenitiesPresentation == null || (amenitiesAction = hygieneAmenitiesPresentation.getAmenitiesAction()) == null || (flightsTextSection = amenitiesAction.getFlightsTextSection()) == null || (displayAction = flightsTextSection.getDisplayAction()) == null) {
            return null;
        }
        return displayAction.getFlightsToggle();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public Pair<FlightsDetailsAndFaresPresentation, FlightsOneClickFareLastSelectedTokensInput> getDetailsAndFarePresentationData(int legNumber) {
        if (this.flightsDetailsAndFarePresentationData == null || this.lastSelectedFareData == null) {
            return new Pair<>(null, null);
        }
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = getFlightsDetailsAndFarePresentationData().get(legNumber);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new Pair<>(flightsDetailsAndFaresPresentation, new FlightsOneClickFareLastSelectedTokensInput(companion.m146519c(getLastSelectedFareData().getLastChangedOfferToken()), companion.m146519c(getLastSelectedFareData().getLastSelectedOfferToken())));
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public Map<Component, Map<String, Object>> getExtensionsData() {
        return this.flightsRateDetailsExtensionsData;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public FareDetailsFragment.FareSummary getFareSummary(int legNumber) {
        return getSelectedJourneyReview(legNumber).getFareDetails().getFareDetailsFragment().getFareSummary();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public C78332b<FlightsPriceSummary> getFlightPriceSummarySubject() {
        return this.flightPriceSummarySubject;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public ContextInput getFlightRateDetailsTnLEvaluationData() {
        BexApiContextInputProvider bexApiContextInputProvider = this.bexApiContextInputProvider;
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.FLIGHTS_REFUNDABILITY_AS_AN_ADDON_TEST;
        ExposureInput exposureInput = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator2 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue2 = TnLMVTValue.FLIGHTS_REFUNDABILITY_AS_AN_ADDON_FEATURE_GATE;
        ExposureInput exposureInput2 = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator2, tnLMVTValue2, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue2, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator3 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue3 = TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST;
        return bexApiContextInputProvider.createContextInput(C41063f.m123530q(exposureInput, exposureInput2, new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator3, tnLMVTValue3, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue3, false, 2, null).getExperimentId()))));
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC46506w0<FlightsDetailComponentsCriteriaInput> getFlightsDetailComponentsCriteria() {
        return getFlightRateDetailsLoadedQuery().m204397c();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC46506w0<FlightsDetailCriteriaInput> getFlightsDetailCriteriaInput() {
        return getFlightRateDetailsLoadedQuery().m204398d();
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

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public List<FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders> getFlightsLoadingHeaders() {
        FlightsRateDetailsGraphqlExtensions flightsRateDetailsGraphqlExtensions = FlightsRateDetailsGraphqlExtensions.INSTANCE;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        List<FlightDetailsCard> detailsCardData = flightsRateDetailsGraphqlExtensions.toDetailsCardData(flightsInformationResponse);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(detailsCardData, 10));
        Iterator<T> it = detailsCardData.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightDetailsCard) it.next()).getJourneyHeaders());
        }
        return arrayList;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public InterfaceC5597e0<Boolean> getFlightsRateDetailsLoadingReceived() {
        return this.flightsRateDetailsLoadingReceived;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C78332b<Unit> getFlightsRateDetailsResponseReceived() {
        return this.flightsRateDetailsResponseReceived;
    }

    @NotNull
    /* renamed from: getFlightsSharedViewModel$flights_release, reason: from getter */
    public final FlightsSharedViewModel getFlightsSharedViewModel() {
        return this.flightsSharedViewModel;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public CharSequence getHeader() {
        FlightsInformationResponse.Title title;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse == null) {
            Intrinsics.m123828w("flightsRateDetailsResponse");
            flightsInformationResponse = null;
        }
        FlightsInformationResponse.PageTitle pageTitle = flightsInformationResponse.getPageTitle();
        if (pageTitle == null || (title = pageTitle.getTitle()) == null) {
            return null;
        }
        return title.getShortMessage();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC46506w0<InsuranceCriteriaInput> getInsuranceCriteria() {
        return AbstractC46506w0.INSTANCE.m146519c(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getInsuranceCriteria());
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public final InsurtechShoppingUseCase getInsurtechShoppingUseCase() {
        return this.insurtechShoppingUseCase;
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

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public String getObid() {
        return this.flightsSharedViewModel.getSearchHandler().getObid();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getOnDeeplinkResolved() {
        return this._onDeeplink;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public Map<EnumC7468c, Boolean> getPageUsableKeyComponents() {
        return this.pageUsableKeyComponents;
    }

    public final boolean getPdrpEnabled() {
        return this.pdrpEnabled;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<FlightsInformationResponse.PlacementCard> getPriceDropProtectionData() {
        return this._priceDropProtectionData;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public PriceDropProtectionInfoDialog getPriceDropProtectionDialog() {
        FareJourneySummaryFragment fareJourneySummaryFragment;
        FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation flightsSelectedJourneyAvailableFaresInformation;
        FareJourneySummaryFragment.FareChoiceInformation fareChoiceInformation;
        FlightsFareChoiceInformation flightsFareChoiceInformation;
        List<FlightsFareChoiceInformation.PriceMatchPromiseDialog> listM140396f;
        Object next;
        FareDetailsFragment.FareSummary fareSummary = getFareSummary(0);
        if (fareSummary != null && (fareJourneySummaryFragment = fareSummary.getFareJourneySummaryFragment()) != null && (flightsSelectedJourneyAvailableFaresInformation = fareJourneySummaryFragment.getFlightsSelectedJourneyAvailableFaresInformation()) != null && (fareChoiceInformation = flightsSelectedJourneyAvailableFaresInformation.getFareChoiceInformation()) != null && (flightsFareChoiceInformation = fareChoiceInformation.getFlightsFareChoiceInformation()) != null && (listM140396f = flightsFareChoiceInformation.m140396f()) != null) {
            Iterator<T> it = listM140396f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((FlightsFareChoiceInformation.PriceMatchPromiseDialog) next).getPriceDropProtectionDialog().getDialogId().getRawValue(), FlightsConstants.PMP_DIALOG_ID)) {
                    break;
                }
            }
            FlightsFareChoiceInformation.PriceMatchPromiseDialog priceMatchPromiseDialog = (FlightsFareChoiceInformation.PriceMatchPromiseDialog) next;
            if (priceMatchPromiseDialog != null) {
                return PriceDropProtectionDialogMapper.INSTANCE.toPriceDropProtectionDialog$flights_release(priceMatchPromiseDialog);
            }
        }
        return null;
    }

    @NotNull
    public final C78331a<PdrpSelectedState> getPriceDropProtectionSelectedSubject() {
        return this.priceDropProtectionSelectedSubject;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public InterfaceC5625s0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> getPriceSummaryDialogDataState() {
        return this.priceSummaryDialogDataState;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public CharSequence getRateDetailsOpenedAccessibilityString() {
        return this.stringSource.fetchWithPhrase(C14424R.string.rate_details_open_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("city", getCityName())));
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<FlightsDialogFragment> getSeatAncillaryCheckOutDialogData() {
        return this.seatsAncillaryFlightsDialogFragment;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<FlightsAncillaryCardInput> getSeatAncillaryCriteriaInput() {
        return this._seatAncillaryCriteriaInput;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public SelectedFareData getSelectedFareData() {
        AbstractC46506w0<String> abstractC46506w0M148178b;
        String strResultJourneyContinuationId = resultJourneyContinuationId();
        String upsellOfferToken = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getUpsellOfferToken();
        FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getLastSelectedOfferToken();
        return new SelectedFareData(strResultJourneyContinuationId, upsellOfferToken, (lastSelectedOfferToken == null || (abstractC46506w0M148178b = lastSelectedOfferToken.m148178b()) == null) ? null : abstractC46506w0M148178b.m146515a(), null, null, null, null, Constants.SWIPE_MIN_DISTANCE, null);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public OfferType getSelectedOfferType() {
        return this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getOfferType();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getShowRateDetailProgress() {
        return this._showRateDetailProgress;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean getShowShare() {
        return this.showShare;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public List<InterfaceViewOnClickListenerC59475d> getStepIndicatorSteps() {
        List<InterfaceViewOnClickListenerC59475d> listM186023c;
        StepIndicatorData stepIndicatorData = this.stepIndicatorData;
        return (stepIndicatorData == null || (listM186023c = stepIndicatorData.m186023c()) == null) ? C41063f.m123527n() : listM186023c;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public Long getSupplyOverhead() {
        FlightsPriceSummary flightsPriceSummary;
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary;
        FlightsPriceSummary.ResponseMetric responseMetric;
        String value;
        FlightsInformationResponse flightsInformationResponse = this.flightsRateDetailsResponse;
        if (flightsInformationResponse != null) {
            if (flightsInformationResponse == null) {
                Intrinsics.m123828w("flightsRateDetailsResponse");
                flightsInformationResponse = null;
            }
            FlightsInformationResponse.PriceSummary priceSummary = flightsInformationResponse.getPriceSummary();
            if (priceSummary != null && (flightsPriceSummary = priceSummary.getFlightsPriceSummary()) != null && (onFlightsLoadedPriceSummary = flightsPriceSummary.getOnFlightsLoadedPriceSummary()) != null && (responseMetric = onFlightsLoadedPriceSummary.getResponseMetric()) != null && (value = responseMetric.getValue()) != null) {
                this.supplyOverhead = Long.valueOf(Long.parseLong(value));
            }
        }
        return this.supplyOverhead;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public ToolbarData getToolbarTitleAndSubTitle() {
        return this.toolbarDataProvider.getToolbarData(ScreenType.DETAILS, -1, this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightRateDetailsCachedData().getFlightSearchParams(), this.flightsSharedViewModel.isFlightsStandalone());
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public int getTotalLegs() {
        return this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getNumberOfLegs();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public String getTripType() {
        return this.flightsSharedViewModel.getTripType();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void handleJourneySummaryChangeFlightAction(@NotNull AbstractC24049c.FlightsNavigateToSearchResults action) throws Throwable {
        FlightsAction.ShoppingContext shoppingContext;
        ShoppingContext shoppingContext2;
        ShoppingContext.MultiItem multiItem;
        FlightsAction.JourneySearchCriteria journeySearchCriteria;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        Intrinsics.checkNotNullParameter(action, "action");
        FlightsNavigationSource flightsNavigationSource = null;
        id = null;
        id = null;
        id = null;
        String id4 = null;
        FlightsNavigationSource flightsNavigationSource2 = null;
        if (this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().isMetaDeepLink()) {
            FlightsNavigationSource flightsNavigationSource3 = this.navigationSource;
            if (flightsNavigationSource3 == null) {
                Intrinsics.m123828w("navigationSource");
                flightsNavigationSource3 = null;
            }
            flightsNavigationSource3.handleChangeFlightForFISMetaDeepLink(action.getLegIndex());
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setFlightMetaParams(null);
            if (action.getFlightsNavigateToSearchResults() != null) {
                makeFlightSearchCall(action);
                return;
            }
            return;
        }
        FlightsAction flightsNavigateToSearchResults = action.getFlightsNavigateToSearchResults();
        if ((flightsNavigateToSearchResults != null ? flightsNavigateToSearchResults.getShoppingContext() : null) != null) {
            FlightsNavigationSource flightsNavigationSource4 = this.navigationSource;
            if (flightsNavigationSource4 == null) {
                Intrinsics.m123828w("navigationSource");
                flightsNavigationSource4 = null;
            }
            int legIndex = action.getLegIndex();
            FlightsAction flightsNavigateToSearchResults2 = action.getFlightsNavigateToSearchResults();
            String journeysContinuationId = (flightsNavigateToSearchResults2 == null || (journeySearchCriteria = flightsNavigateToSearchResults2.getJourneySearchCriteria()) == null || (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) == null || (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) == null) ? null : flightsSearchContext.getJourneysContinuationId();
            FlightsAction flightsNavigateToSearchResults3 = action.getFlightsNavigateToSearchResults();
            if (flightsNavigateToSearchResults3 != null && (shoppingContext = flightsNavigateToSearchResults3.getShoppingContext()) != null && (shoppingContext2 = shoppingContext.getShoppingContext()) != null && (multiItem = shoppingContext2.getMultiItem()) != null) {
                id4 = multiItem.getId();
            }
            flightsNavigationSource4.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(legIndex, journeysContinuationId, id4, null, EnumC59477f.f236303e, C41081x.m123629e()));
            return;
        }
        if (this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getOriginalBookingId() != null) {
            FlightsNavigationSource flightsNavigationSource5 = this.navigationSource;
            if (flightsNavigationSource5 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                flightsNavigationSource2 = flightsNavigationSource5;
            }
            flightsNavigationSource2.navigateToSearch();
            return;
        }
        FlightsNavigationSource flightsNavigationSource6 = this.navigationSource;
        if (flightsNavigationSource6 == null) {
            Intrinsics.m123828w("navigationSource");
        } else {
            flightsNavigationSource = flightsNavigationSource6;
        }
        flightsNavigationSource.handleChangeFlight(action.getLegIndex());
        if (action.getFlightsNavigateToSearchResults() != null) {
            makeFlightSearchCall(action);
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void handleStepIndicatorChangeFlight(int legNumber, @NotNull StepIndicatorTracking stepIndicatorTracking) throws Throwable {
        Intrinsics.checkNotNullParameter(stepIndicatorTracking, "stepIndicatorTracking");
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.handleChangeFlight(legNumber);
        StepIndicatorData stepIndicatorData = this.stepIndicatorData;
        if (stepIndicatorData != null) {
            InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d = stepIndicatorData.m186023c().get(legNumber);
            if (interfaceViewOnClickListenerC59475d instanceof ResultTemplateStepIndicatorItemData) {
                ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData = (ResultTemplateStepIndicatorItemData) interfaceViewOnClickListenerC59475d;
                if (resultTemplateStepIndicatorItemData.getAction() != null) {
                    ResultsTemplateActions action = resultTemplateStepIndicatorItemData.getAction();
                    if (action instanceof ResultsTemplateActions.FlightsStepIndicatorItemAction) {
                        handleStepIndicatorAction(legNumber, (ResultsTemplateActions.FlightsStepIndicatorItemAction) action, stepIndicatorTracking);
                    }
                }
            }
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isFISDeeplinkDirectLaunchEnabled() {
        return isFISDeeplinkDirectLaunchTnlEnabled();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isFlightDetailsLinkEnabled() {
        return isFlightDetailsLinkTnlEnabled();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isFlightPriceDisplayEnabled() {
        return isPriceDisplayTnlEnabled();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isFlightsStandalone() {
        return this.flightsSharedViewModel.isFlightsStandalone();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isMetaDeeplinkResolved() {
        return !isFromMetaDeeplink() || this.isMetaDeeplinkResolved;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isOneClickFareUpgradeEnabled() {
        return this.flightsJourneyPlaybackExperience == fx1.f191344g;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isPerceivedLatencyTnlEnabled() {
        return this.flightsSharedViewModel.getSearchHandler().isPerceivedLatencyFlowEnabled(0);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean isRefundabilityAsAnAddonEnabled() {
        return isRefundabilityAsAnAddonTnlEnabled();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void markKeyComponentsLoaded(@NotNull EnumC7468c component, boolean value) {
        Intrinsics.checkNotNullParameter(component, "component");
        getPageUsableKeyComponents().put(component, Boolean.valueOf(value));
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void markPageLoadStarted() {
        initializeKeyComponents();
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        resetPdrpOnBackPress();
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setUpsellOfferToken(null);
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setLastSelectedOfferToken(null);
        this.compositeDisposable.dispose();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void onFareChanged() {
        this.flightsSupportedAncillaries = null;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void onUpgradeFareSelected(int legNumber, @NotNull UpgradedSelectedFareData newFareData) {
        Intrinsics.checkNotNullParameter(newFareData, "newFareData");
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setUpsellOfferToken(newFareData.getUpsellToken());
        if (newFareData.getLastSelectedOfferToken() != null) {
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setLastSelectedOfferToken(newFareData.getLastSelectedOfferToken());
            this.flightsSeatDataHandler.getUpgradedSelectedFareDataFlow().mo25601h(newFareData);
            this.flightsBaggageDataHandler.getUpgradedSelectedFareDataFlow().mo25601h(newFareData);
        }
        if (newFareData.getInsuranceCriteria() != null) {
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setInsuranceCriteria(newFareData.getInsuranceCriteria());
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setPreviousInsuranceCriteria(newFareData.getInsuranceCriteria());
            setPriceDropProtectionSelected(true);
        }
        String jcidWithoutInsurance = newFareData.getJcidWithoutInsurance();
        if (jcidWithoutInsurance != null) {
            FlightsRateDetailsDataHandler.DefaultImpls.setSelectedFare$default(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler(), jcidWithoutInsurance, this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getStepIndicatorJourneyContinuationId(), null, 4, null);
            setPriceDropProtectionSelected(false);
        }
        fireFlightsRateDetailsCall();
    }

    @NotNull
    public final Function1<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>, Unit> processFlightsRateDetailSearchContextFlightsDetailData(@NotNull final com.expedia.flights.search.params.FlightSearchParams params, @NotNull final FlightsRateDetailsMetaParams parsedRateDetailsMetaParams) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(parsedRateDetailsMetaParams, "parsedRateDetailsMetaParams");
        return new Function1() { // from class: com.expedia.flights.rateDetails.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsViewModelImpl.processFlightsRateDetailSearchContextFlightsDetailData$lambda$31(this.f52127d, params, parsedRateDetailsMetaParams, (List) obj);
            }
        };
    }

    public final void processSearchParams(@NotNull com.expedia.flights.search.params.FlightSearchParams searchParams, FlightsRateDetailsMetaParams parsedRateDetailsMetaParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        FlightSearchParams flightSearchParamsConvertToFormParams = convertToFormParams(searchParams);
        if (flightSearchParamsConvertToFormParams != null) {
            if (parsedRateDetailsMetaParams != null) {
                this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setFlightsSearchParams(flightSearchParamsConvertToFormParams, parsedRateDetailsMetaParams);
            }
            this.flightsSharedViewModel.getSearchHandler().setParsedSearchParams(flightSearchParamsConvertToFormParams);
        }
        this._onDeeplink.mo18675p(Boolean.TRUE);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void resetPdrpOnBackPress() {
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().clearInsuranceCriteria();
        this.priceDropProtectionSelectedSubject.onNext(PdrpSelectedState.NOT_SELECTED);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    @NotNull
    public String resultJourneyContinuationId() {
        return this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getDetailsJourneyContinuationId();
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void setAncillaryDetails(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails, @NotNull FlightsConstants.FlightsAncillaryType type) {
        Intrinsics.checkNotNullParameter(ancillaryDetails, "ancillaryDetails");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == FlightsConstants.FlightsAncillaryType.SEAT) {
            this.flightsSeatDataHandler.setAncillaryDetails(ancillaryDetails);
        } else if (type == FlightsConstants.FlightsAncillaryType.BAG) {
            this.flightsBaggageDataHandler.setAncillaryDetails(ancillaryDetails);
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void setAncillaryResult(String id4, String error, FlightsConstants.FlightsAncillaryType type) {
        if (type == FlightsConstants.FlightsAncillaryType.SEAT) {
            this.flightsSeatDataHandler.setAncillaryId(id4);
            this.flightsSeatDataHandler.setInlineErrorMessage(error);
        } else if (type == FlightsConstants.FlightsAncillaryType.BAG) {
            this.flightsBaggageDataHandler.setAncillaryId(id4);
            this.flightsBaggageDataHandler.setInlineErrorMessage(error);
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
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

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void setInsuranceCriteriaDetails(String insuranceContinuationToken, boolean tripProtectionEnabled) {
        if (insuranceContinuationToken != null) {
            this.insuranceContinuationToken = insuranceContinuationToken;
        } else {
            this.insuranceContinuationToken = "";
        }
        if (!this.pdrpEnabled) {
            updateTokenForTripProtection();
            return;
        }
        AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria = getInsuranceCriteria();
        FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler();
        InsuranceCriteriaInput insuranceCriteriaInputM146515a = insuranceCriteria.m146515a();
        flightsRateDetailsFragmentDataHandler.setInsuranceCriteria(insuranceCriteriaInputM146515a != null ? InsuranceCriteriaInput.m151191b(insuranceCriteriaInputM146515a, null, AbstractC46506w0.INSTANCE.m146519c(insuranceContinuationToken), null, null, 13, null) : null);
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setPreviousInsuranceCriteria(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getInsuranceCriteria());
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setPreviousInsuranceCriteria(this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getInsuranceCriteria());
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public final void setInsurtechShoppingUseCase(InsurtechShoppingUseCase insurtechShoppingUseCase) {
        this.insurtechShoppingUseCase = insurtechShoppingUseCase;
    }

    public final void setLastSelectedFareData(@NotNull FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
        Intrinsics.checkNotNullParameter(lastSelectedOfferTokensInformation, "<set-?>");
        this.lastSelectedFareData = lastSelectedOfferTokensInformation;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void setNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }

    public final void setPdrpEnabled(boolean z14) {
        this.pdrpEnabled = z14;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void setPriceDropProtectionSelected(boolean selected) {
        if (selected) {
            this.priceDropProtectionSelectedSubject.onNext(PdrpSelectedState.SELECTED_GLOBAL);
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().restoreInsuranceCriteria();
        } else if (this.insuranceContinuationToken.length() == 0) {
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().clearInsuranceCriteria();
            this.priceDropProtectionSelectedSubject.onNext(PdrpSelectedState.NOT_SELECTED);
        } else {
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().clearInsuranceCriteria();
            setJCIDWithoutInsurance(this.jcidWithoutInsurance);
            updateTokenForTripProtection();
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void setSearchParams(@NotNull String searchParams, String rateDetailMetaParams, String searchMetaParams) {
        FlightsRateDetailsMetaParams flightRateDetailMetaParamsFromJSON;
        String journeyIdentifier;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        FlightsDataUtil.Companion companion = FlightsDataUtil.INSTANCE;
        com.expedia.flights.search.params.FlightSearchParams flightSearchParamsFromJSON = companion.getFlightSearchParamsFromJSON(searchParams);
        if (flightSearchParamsFromJSON == null || (flightRateDetailMetaParamsFromJSON = companion.getFlightRateDetailMetaParamsFromJSON(rateDetailMetaParams)) == null || (journeyIdentifier = flightRateDetailMetaParamsFromJSON.getJourneyIdentifier()) == null) {
            return;
        }
        handlePathUsingJourneyContinuationId(flightSearchParamsFromJSON, journeyIdentifier, flightRateDetailMetaParamsFromJSON);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean shouldMarkKeyComponentsLoaded() {
        Collection<Boolean> collectionValues = getPageUsableKeyComponents().values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (!((Boolean) it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public boolean shouldShowChangeFlightPopup(int legNumber, ChangeFlightDialogFragment changeFlightDialog) {
        boolean z14 = legNumber + 1 == getTotalLegs();
        if (!this.flightsSharedViewModel.getAlreadyShownChangeFlightPopUp() && !z14) {
            Object dialogData = FlightsGraphQLExtensions.INSTANCE.toDialogData(changeFlightDialog);
            if (dialogData == null) {
                dialogData = getChangeFlightPopUpData(legNumber);
            }
            if (dialogData != null) {
                FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog changeFlightPopUpData = getChangeFlightPopUpData(legNumber);
                if (changeFlightPopUpData != null) {
                    this.changeFlightsPopUpDataSubject.onNext(changeFlightPopUpData);
                }
                this.flightsSharedViewModel.setAlreadyShownChangeFlightPopUp(true);
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void updateInsuranceCriteria(boolean isPdrpEnabled, FlightsInformationResponse.PlacementCard placementCard) {
        InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria$flights_release = placementCard != null ? PriceDropProtectionCardMapper.INSTANCE.toInsuranceCriteria$flights_release(placementCard) : null;
        this.jcidWithoutInsurance = placementCard != null ? PriceDropProtectionCardMapper.INSTANCE.toJcidWithoutInsurance$flights_release(placementCard) : null;
        this.pdrpEnabled = isPdrpEnabled;
        AbstractC46506w0 abstractC46506w0M146519c = this.insuranceContinuationToken.length() > 0 ? AbstractC46506w0.INSTANCE.m146519c(this.insuranceContinuationToken) : AbstractC46506w0.INSTANCE.m146517a();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        InsuranceCriteriaInput insuranceCriteriaInput = new InsuranceCriteriaInput(companion.m146519c(insuranceCriteria$flights_release != null ? insuranceCriteria$flights_release.getFreePmpCustomerPlacement() : null), abstractC46506w0M146519c, null, companion.m146519c(insuranceCriteria$flights_release != null ? insuranceCriteria$flights_release.getSelectedProductId() : null), 4, null);
        if (isPdrpEnabled) {
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setInsuranceCriteria(insuranceCriteriaInput);
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setPreviousInsuranceCriteria(insuranceCriteriaInput);
        } else if (this.insuranceContinuationToken.length() > 0) {
            updateTokenForTripProtection();
        } else {
            this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().clearInsuranceCriteria();
            setJCIDWithoutInsurance(placementCard != null ? PriceDropProtectionCardMapper.INSTANCE.toJcidWithoutInsurance$flights_release(placementCard) : null);
        }
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsViewModel
    public void updateStepIndicatorJCIDOnBackPress() {
        if (getTotalLegs() - 1 >= 0) {
            this.flightsSharedViewModel.getSearchHandler().setStepIndicatorJCID(getTotalLegs() - 1, null);
        }
    }

    public final void updateTokenForTripProtection() {
        InsuranceCriteriaInput insuranceCriteriaInput = new InsuranceCriteriaInput(null, AbstractC46506w0.INSTANCE.m146519c(this.insuranceContinuationToken), null, null, 13, null);
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setInsuranceCriteria(insuranceCriteriaInput);
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setPreviousInsuranceCriteria(insuranceCriteriaInput);
    }

    public static /* synthetic */ void getFlightsDetailsAndFarePresentationData$annotations() {
    }

    public static /* synthetic */ void getLastSelectedFareData$annotations() {
    }
}
