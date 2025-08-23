package com.expedia.flights.rateDetails;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2840y1;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4083c1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.C90394k1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import c32.EnumC7466a;
import c32.EnumC7468c;
import c32.FlightsToastData;
import c52.FlightDetailsSheetData;
import com.egcomponents.stepIndicator.StepIndicatorWidget;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.UDSExpandoListener;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.flights.CovidHygieneInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.C14424R;
import com.expedia.flights.databinding.FlightsRateDetailsFragmentBinding;
import com.expedia.flights.details.oneClickFareUpgrade.FlightsOneClickFareUpgradeCardItem;
import com.expedia.flights.details.oneClickFareUpgrade.FlightsOneClickFareUpgradeComposer;
import com.expedia.flights.details.refundability.FlightsRefundabilityCardItem;
import com.expedia.flights.details.refundability.FlightsRefundabilityFareUpgradeComposer;
import com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerCardItem;
import com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerComposer;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.detailsAndFares.view.DetailsAndFaresWrapperKt;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.pricedrop.data.PriceDropProtectionCardMapper;
import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.pricedrop.data.PriceDropProtectionMessagingCard;
import com.expedia.flights.pricedrop.data.PriceDropProtectionToggleCard;
import com.expedia.flights.rateDetails.FlightsRateDetailsFragment;
import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM;
import com.expedia.flights.rateDetails.detailsAndFares.DetailsAndFaresRateDetailsVM;
import com.expedia.flights.rateDetails.detailsView.ChangeFlight;
import com.expedia.flights.rateDetails.detailsView.ChangeFlightManager;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardComposer;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingCardItem;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingUseCase;
import com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM;
import com.expedia.flights.rateDetails.messagingcard.SplitTicketMessagingCard;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.rateDetails.performance.FlightRateDetailsKeyComponents;
import com.expedia.flights.rateDetails.priceSummary.FlightsPriceSummaryDialogWrapperKt;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager;
import com.expedia.flights.rateDetails.template.Block;
import com.expedia.flights.rateDetails.template.BlockComposer;
import com.expedia.flights.rateDetails.template.BlockViewType;
import com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expedia.flights.share.ShareToolbarExtensionKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.accessibility.ViewType;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.flights.survey.FlightsQualtricsConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18515R;
import db3.C21575f;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.C24071j0;
import e52.C24080m0;
import e52.FlightsActionHandlerOnActionData;
import e52.InterfaceC24057e1;
import fw3.C28469j;
import h52.FareCardPaddingConfig;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.OneClickFareUpgradeDataHelper;
import m92.C46434d0;
import m92.InsurtechShoppingResponseModel;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import md0.d01;
import md0.f81;
import md0.j31;
import n43.C53689h;
import n43.InterfaceC53684c;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p415lq.FlightsAnalytics;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsInformationResponse;
import p415lq.FlightsPlacard;
import p415lq.FlightsPriceSummary;
import p415lq.FlightsSelectionActionFragment;
import p43.InterfaceViewOnClickListenerC59475d;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsToggle;
import p760y0.SnapshotStateMap;
import p92.C59779a;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import sb3.EnumC68193r;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import uz2.EnumC76865f;
import vt3.C78332b;
import wz2.EnumC81214a;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: FlightsRateDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000¸\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J!\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010+J\u001f\u00101\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u0010\u001bJ\u0017\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b:\u00109J'\u0010A\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00052\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u00020\u00052\b\b\u0002\u0010J\u001a\u00020\rH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0005H\u0002¢\u0006\u0004\bM\u0010\u0004J\u000f\u0010N\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010\u0004J\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0019\u0010U\u001a\u00020\u00052\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bU\u0010VJ+\u0010Z\u001a\u00020Y2\u0006\u00107\u001a\u0002062\b\u0010X\u001a\u0004\u0018\u00010W2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b`\u0010_J\u0017\u0010a\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\ba\u0010bJ9\u0010h\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010c2\b\b\u0002\u0010e\u001a\u00020\u001f2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010f¢\u0006\u0004\bh\u0010iJ!\u0010k\u001a\u00020\u00052\u0006\u0010j\u001a\u00020Y2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0005H\u0016¢\u0006\u0004\bm\u0010\u0004J\u000f\u0010n\u001a\u00020\u0005H\u0016¢\u0006\u0004\bn\u0010\u0004J\u000f\u0010o\u001a\u00020\rH\u0016¢\u0006\u0004\bo\u0010\u000fJ\u001f\u0010p\u001a\u00020\u00052\u0006\u00107\u001a\u0002062\b\b\u0002\u0010J\u001a\u00020\r¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020\u00052\u0006\u0010s\u001a\u00020rH\u0007¢\u0006\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R1\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bÄ\u0001\u0010Å\u0001\u0012\u0005\bÊ\u0001\u0010\u0004\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001RA\u0010Î\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010Í\u00010Ì\u00010Ë\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bÎ\u0001\u0010Ï\u0001\u0012\u0005\bÔ\u0001\u0010\u0004\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R*\u0010Ö\u0001\u001a\u00030Õ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R*\u0010Ý\u0001\u001a\u00030Ü\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R*\u0010ä\u0001\u001a\u00030ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R*\u0010ë\u0001\u001a\u00030ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R!\u0010ö\u0001\u001a\u00030ñ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R!\u0010û\u0001\u001a\u00030÷\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bø\u0001\u0010ó\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R8\u0010þ\u0001\u001a\u0005\u0018\u00010ü\u00012\n\u0010ý\u0001\u001a\u0005\u0018\u00010ü\u00018\u0006@GX\u0086\u000e¢\u0006\u0018\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002\"\u0006\b\u0082\u0002\u0010\u0083\u0002R*\u0010\u0085\u0002\u001a\u00030\u0084\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0002\u0010\u0086\u0002\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002\"\u0006\b\u0089\u0002\u0010\u008a\u0002R*\u0010\u008c\u0002\u001a\u00030\u008b\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R*\u0010\u0093\u0002\u001a\u00030\u0092\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0002\u0010\u0094\u0002\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R*\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R*\u0010¡\u0002\u001a\u00030 \u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002R*\u0010¨\u0002\u001a\u00030§\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R>\u0010°\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030¯\u00020®\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b°\u0002\u0010±\u0002\u0012\u0005\b¶\u0002\u0010\u0004\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R*\u0010¸\u0002\u001a\u00030·\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010»\u0002\"\u0006\b¼\u0002\u0010½\u0002R1\u0010¿\u0002\u001a\u00030¾\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b¿\u0002\u0010À\u0002\u0012\u0005\bÅ\u0002\u0010\u0004\u001a\u0006\bÁ\u0002\u0010Â\u0002\"\u0006\bÃ\u0002\u0010Ä\u0002R8\u0010Æ\u0002\u001a\n\u0012\u0005\u0012\u00030Í\u00010Ë\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bÆ\u0002\u0010Ï\u0001\u0012\u0005\bÉ\u0002\u0010\u0004\u001a\u0006\bÇ\u0002\u0010Ñ\u0001\"\u0006\bÈ\u0002\u0010Ó\u0001R*\u0010Ë\u0002\u001a\u00030Ê\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0002\u0010Ì\u0002\u001a\u0006\bÍ\u0002\u0010Î\u0002\"\u0006\bÏ\u0002\u0010Ð\u0002R*\u0010Ò\u0002\u001a\u00030Ñ\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÒ\u0002\u0010Ó\u0002\u001a\u0006\bÔ\u0002\u0010Õ\u0002\"\u0006\bÖ\u0002\u0010×\u0002R8\u0010Ù\u0002\u001a\n\u0012\u0005\u0012\u00030Ø\u00020Ë\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bÙ\u0002\u0010Ï\u0001\u0012\u0005\bÜ\u0002\u0010\u0004\u001a\u0006\bÚ\u0002\u0010Ñ\u0001\"\u0006\bÛ\u0002\u0010Ó\u0001RD\u0010Þ\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180Ý\u00020Ë\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bÞ\u0002\u0010Ï\u0001\u0012\u0005\bá\u0002\u0010\u0004\u001a\u0006\bß\u0002\u0010Ñ\u0001\"\u0006\bà\u0002\u0010Ó\u0001R*\u0010ã\u0002\u001a\u00030â\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bã\u0002\u0010ä\u0002\u001a\u0006\bå\u0002\u0010æ\u0002\"\u0006\bç\u0002\u0010è\u0002R*\u0010ê\u0002\u001a\u00030é\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bê\u0002\u0010ë\u0002\u001a\u0006\bì\u0002\u0010í\u0002\"\u0006\bî\u0002\u0010ï\u0002R\u001a\u0010ñ\u0002\u001a\u00030ð\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bñ\u0002\u0010ò\u0002R\u001f\u0010ô\u0002\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bó\u0002\u0010ó\u0001\u001a\u0005\bô\u0002\u0010\u000fR\u001c\u0010ö\u0002\u001a\u0005\u0018\u00010õ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0002\u0010÷\u0002R\u001c\u0010ù\u0002\u001a\u0005\u0018\u00010ø\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0002\u0010ú\u0002R>\u0010þ\u0002\u001a'\u0012\u0007\u0012\u0005\u0018\u00010ü\u0002\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010ý\u00020û\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0002\u0010ÿ\u0002R>\u0010\u0080\u0003\u001a'\u0012\u0007\u0012\u0005\u0018\u00010ü\u0002\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010ý\u00020û\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0003\u0010ÿ\u0002R\u0017\u0010\u0081\u0003\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0003\u0010\u0082\u0003R\u0019\u0010\u0083\u0003\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0003\u0010\u0084\u0003R\u001b\u0010\u0085\u0003\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0003\u0010\u0086\u0003R\u001b\u0010\u0087\u0003\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0003\u0010\u0086\u0003R\u0019\u0010\u0088\u0003\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0003\u0010\u0084\u0003R\u001b\u0010\u0089\u0003\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0003\u0010\u0086\u0003R\u001b\u0010\u008a\u0003\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0003\u0010\u0086\u0003R(\u0010\u008b\u0003\u001a\u0011\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0003\u0010\u008c\u0003R.\u0010\u008d\u0003\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\b\u008d\u0003\u0010\u0084\u0003\u0012\u0005\b\u0090\u0003\u0010\u0004\u001a\u0005\b\u008e\u0003\u0010\u000f\"\u0005\b\u008f\u0003\u0010LR!\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\t\u0010\u0091\u0003R;\u0010\u0096\u0003\u001a$\u0012\u0005\u0012\u00030\u0093\u0003\u0012\u0005\u0012\u00030\u0094\u00030\u0092\u0003j\u0011\u0012\u0005\u0012\u00030\u0093\u0003\u0012\u0005\u0012\u00030\u0094\u0003`\u0095\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0003\u0010\u0097\u0003R7\u0010\u0098\u0003\u001a \u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020=0\u0092\u0003j\u000f\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020=`\u0095\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0003\u0010\u0097\u0003R!\u0010\u009d\u0003\u001a\u00030\u0099\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0003\u0010ó\u0001\u001a\u0006\b\u009b\u0003\u0010\u009c\u0003R\u0019\u0010\u009e\u0003\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0003\u0010\u0084\u0003R\u0019\u0010\u009f\u0003\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0003\u0010\u0084\u0003R\u0018\u0010¡\u0003\u001a\u00030 \u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0003\u0010¢\u0003R\u0018\u0010¤\u0003\u001a\u00030£\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0003\u0010¥\u0003R\u0018\u0010¨\u0003\u001a\u00030õ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b¦\u0003\u0010§\u0003¨\u0006©\u0003"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "", "refreshCompose", "setUpBlockComposer", "Lkotlin/Function0;", "onDeeplinkComplete", "initWhenDeeplinkCompletes", "(Lkotlin/jvm/functions/Function0;)V", "shouldTriggerDUETSurvey", "", "isAncillaryViewVisible", "()Z", "addQualtricsProperties", "", "supplyOverhead", "markTotalPageLoadTime", "(Ljava/lang/Long;)V", "observeUpgradeFareSelectedFlow", "setPriceSummaryDialogView", "setupSignInSignOutObserver", "", "checkoutButtonUri", "checkoutHandler", "(Ljava/lang/String;)V", "observeAncillaryDialogData", "observeAncillaryData", "callFlightsRateDetails", "", FlightsConstants.LEG_NUMBER, CancelUrlParams.obid, "onStepIndicatorClick", "(ILjava/lang/String;)V", "setupLegDetailsContainer", "covidWidgetSetup", "covidExpandoListenerForTracking", "setupPriceDropProtectionCard", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "setupToolbar", "(Lcom/expedia/android/design/component/UDSToolbar;)V", "showShareButton", "Llq/a5;", "dialog", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "ancillaryType", "createAncillaryCkoDialog", "(Llq/a5;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "setupDetailsAndFaresComposeView", "dialogId", "setPdrpInsurTechDialogView", "Landroid/view/LayoutInflater;", "inflater", "createInsurtechShopping", "(Landroid/view/LayoutInflater;)V", "createRAAOComponent", "Lcom/expedia/flights/rateDetails/template/Block;", "model", "Lcom/expedia/flights/rateDetails/messagingcard/ComposeStateRetentionWrapper;", "wrapper", "Landroid/widget/FrameLayout;", "containerLayout", "inflateOCUComponents", "(Lcom/expedia/flights/rateDetails/template/Block;Lcom/expedia/flights/rateDetails/messagingcard/ComposeStateRetentionWrapper;Landroid/widget/FrameLayout;)V", "Ll62/w;", "getOneClickFareUpgradeDataHelper", "()Ll62/w;", "Lc32/c;", "it", "setScrollPosition", "(Lc32/c;)V", "refreshRAAOComponent", "updateOCUWidgets", "(Z)V", "updateRAAOComponent", "redirectToErrorPageOnOCUFailure", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lro/b$e;", "ancillaryDetails", "openSeatSelectionPage", "(Lro/b$e;)V", "openBagSelectionPage", "openFareChoicePage", "(I)V", "Lwr/k6;", "upgradeData", "fareScrollIndex", "Lmd0/c81;", "selectedTokensInput", "displayDetailsAndFares", "(ILwr/k6;ILmd0/c81;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "onDestroyView", "onBackPressed", "createOneClickFareUpgradeCard", "(Landroid/view/LayoutInflater;Z)V", "Lc32/d;", "actionToast", "showFISToast", "(Lc32/d;)V", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "getPageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "setPageUsableData", "(Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtricsSurvey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getQualtricsSurvey", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setQualtricsSurvey", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "rateDetailsTracking", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "getRateDetailsTracking", "()Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "setRateDetailsTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;)V", "Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;", "getStepIndicatorTracking", "()Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;", "setStepIndicatorTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;)V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "setNamedDrawableFinder", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "getFetchResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "setFetchResources", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;)V", "Le52/e1;", "flightsLinkLauncherImpl", "Le52/e1;", "getFlightsLinkLauncherImpl", "()Le52/e1;", "setFlightsLinkLauncherImpl", "(Le52/e1;)V", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "dialogStateProvider", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "getDialogStateProvider", "()Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "setDialogStateProvider", "(Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;)V", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "setBrandNameSource", "(Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "growthShareViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "getGrowthShareViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "setGrowthShareViewModel", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;)V", "getGrowthShareViewModel$annotations", "Lvt3/b;", "", "Llq/pc;", "flightsBannerSubject", "Lvt3/b;", "getFlightsBannerSubject", "()Lvt3/b;", "setFlightsBannerSubject", "(Lvt3/b;)V", "getFlightsBannerSubject$annotations", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "messagingCardsVM", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "getMessagingCardsVM", "()Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "setMessagingCardsVM", "(Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;)V", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "messagingCardTracking", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "getMessagingCardTracking", "()Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "setMessagingCardTracking", "(Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModel;", "flightsRateDetailsViewModel$delegate", "Lkotlin/Lazy;", "getFlightsRateDetailsViewModel", "()Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModel;", "flightsRateDetailsViewModel", "Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;", "detailsAndFaresViewModel$delegate", "getDetailsAndFaresViewModel", "()Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;", "detailsAndFaresViewModel", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "value", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "getRemoteLogger", "()Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "setRemoteLogger", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)V", "Ltj0/c0;", "rumTrackerProvider", "Ltj0/c0;", "getRumTrackerProvider", "()Ltj0/c0;", "setRumTrackerProvider", "(Ltj0/c0;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;", "flightRateDetailsKeyComponents", "Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;", "getFlightRateDetailsKeyComponents", "()Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;", "setFlightRateDetailsKeyComponents", "(Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "flightsNavigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getFlightsNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setFlightsNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "customerNotificationBannerVM", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "getCustomerNotificationBannerVM", "()Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "setCustomerNotificationBannerVM", "(Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;)V", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "chromeTabsHelper", "Lkotlin/jvm/functions/Function1;", "getChromeTabsHelper", "()Lkotlin/jvm/functions/Function1;", "setChromeTabsHelper", "(Lkotlin/jvm/functions/Function1;)V", "getChromeTabsHelper$annotations", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "customerNotificationTracking", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "getCustomerNotificationTracking", "()Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "setCustomerNotificationTracking", "(Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;)V", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "getPageIdentity", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "setPageIdentity", "(Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "getPageIdentity$annotations", "freeCancellationCardSubject", "getFreeCancellationCardSubject", "setFreeCancellationCardSubject", "getFreeCancellationCardSubject$annotations", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "flightsRateDetailsBottomPriceSummaryManager", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "getFlightsRateDetailsBottomPriceSummaryManager", "()Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "setFlightsRateDetailsBottomPriceSummaryManager", "(Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;)V", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "setAccessibilityProvider", "(Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;)V", "Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "brandPoliciesDataSubject", "getBrandPoliciesDataSubject", "setBrandPoliciesDataSubject", "getBrandPoliciesDataSubject$annotations", "Lkotlin/Pair;", "splitTicketMessagingCardDataSubject", "getSplitTicketMessagingCardDataSubject", "setSplitTicketMessagingCardDataSubject", "getSplitTicketMessagingCardDataSubject$annotations", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "changeFlightManager", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "getChangeFlightManager", "()Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "setChangeFlightManager", "(Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;)V", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "udsDialogHelper", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "getUdsDialogHelper", "()Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "setUdsDialogHelper", "(Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "isPaddingOptimisationDnfEnabled$delegate", "isPaddingOptimisationDnfEnabled", "Lcom/expedia/flights/databinding/FlightsRateDetailsFragmentBinding;", "_binding", "Lcom/expedia/flights/databinding/FlightsRateDetailsFragmentBinding;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "shareButton", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "Lkotlin/Triple;", "Lmd0/j31;", "Ly0/x;", "seatsPopUp", "Lkotlin/Triple;", "baggagePopUp", "priceSummaryDialogId", "Ljava/lang/String;", "searchParamsHandled", "Z", "flightsPdpToggle", "Ljava/lang/Boolean;", "isFareUpgradeFromDnF", "shouldToastDnF", "isOCUUpgradedFromRAAO", "isShouldRefreshRaaoFromDnf", "ocuScrollPosition", "Lkotlin/Pair;", "shouldShowErrorForOCUFailure", "getShouldShowErrorForOCUFailure", "setShouldShowErrorForOCUFailure", "getShouldShowErrorForOCUFailure$annotations", "Lkotlin/jvm/functions/Function0;", "Ljava/util/HashMap;", "Lcom/expedia/flights/rateDetails/template/BlockViewType;", "Lcom/expedia/flights/rateDetails/template/BlockComposer;", "Lkotlin/collections/HashMap;", "flightsBlockViewMap", "Ljava/util/HashMap;", "flightsCardToRefresh", "Lp92/a;", "insurtechQueryDialogViewModel$delegate", "getInsurtechQueryDialogViewModel", "()Lp92/a;", "insurtechQueryDialogViewModel", "trackPageUsableData", "refreshSnackBarView", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Landroidx/core/widget/NestedScrollView$d;", "scrollListener", "Landroidx/core/widget/NestedScrollView$d;", "getBinding", "()Lcom/expedia/flights/databinding/FlightsRateDetailsFragmentBinding;", "binding", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsRateDetailsFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    private FlightsRateDetailsFragmentBinding _binding;
    public AccessibilityProvider accessibilityProvider;

    @NotNull
    private Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> baggagePopUp;
    public BrandNameSource brandNameSource;
    public C78332b<BrandPoliciesData> brandPoliciesDataSubject;
    public BuildConfigProvider buildConfigProvider;
    public ChangeFlightManager changeFlightManager;
    public Function1<String, ChromeTabsHelper> chromeTabsHelper;

    @NotNull
    private final C83961b compositeDisposable;
    public CustomerNotificationBannerVM customerNotificationBannerVM;
    public CustomerNotificationTracking customerNotificationTracking;

    /* renamed from: detailsAndFaresViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailsAndFaresViewModel;
    public FlightsDialogStateProvider dialogStateProvider;
    public FetchResources fetchResources;
    public FlightRateDetailsKeyComponents flightRateDetailsKeyComponents;
    public C78332b<List<FlightsPlacard>> flightsBannerSubject;

    @NotNull
    private HashMap<BlockViewType, BlockComposer> flightsBlockViewMap;

    @NotNull
    private HashMap<Block, ComposeStateRetentionWrapper> flightsCardToRefresh;
    public InterfaceC24057e1 flightsLinkLauncherImpl;
    public FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;
    private Boolean flightsPdpToggle;
    public FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager;

    /* renamed from: flightsRateDetailsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightsRateDetailsViewModel;
    public C78332b<FlightsPlacard> freeCancellationCardSubject;
    public GrowthShareViewModel growthShareViewModel;

    /* renamed from: insurtechQueryDialogViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy insurtechQueryDialogViewModel;
    private Boolean isFareUpgradeFromDnF;
    private Boolean isOCUUpgradedFromRAAO;

    /* renamed from: isPaddingOptimisationDnfEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPaddingOptimisationDnfEnabled;
    private Boolean isShouldRefreshRaaoFromDnf;
    public FlightsMessagingCardTracking messagingCardTracking;
    public FlightsRateDetailsMessagingCardsVM messagingCardsVM;
    public NamedDrawableFinder namedDrawableFinder;
    private FlightsNavigationSource navigationSource;
    private Pair<Integer, Integer> ocuScrollPosition;
    private Function0<Unit> onDeeplinkComplete;
    public UISPrimeData.PageIdentity pageIdentity;
    public PageUsableData pageUsableData;

    @NotNull
    private final String priceSummaryDialogId;
    public QualtricsSurvey qualtricsSurvey;
    public FlightsRateDetailsTracking rateDetailsTracking;
    private boolean refreshSnackBarView;
    private RemoteLogger remoteLogger;
    public InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final NestedScrollView.InterfaceC3769d scrollListener;
    private boolean searchParamsHandled;

    @NotNull
    private Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> seatsPopUp;
    private GrowthShareButton shareButton;
    private boolean shouldShowErrorForOCUFailure;
    private boolean shouldToastDnF;
    public SignInLauncher signInLauncher;
    public C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject;
    public FlightRateDetailsStepIndicatorTracking stepIndicatorTracking;
    public TnLEvaluator tnLEvaluator;
    private boolean trackPageUsableData;
    public UDSDialogHelper udsDialogHelper;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    public UserState userState;
    public FlightViewModelFactory viewModelFactory;

    /* compiled from: FlightsRateDetailsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$getOneClickFareUpgradeDataHelper$1 */
    public /* synthetic */ class C146481 extends FunctionReferenceImpl implements Function1<AbstractC24049c.FlightsNavigateToSearchResults, Unit> {
        public C146481(Object obj) {
            super(1, obj, FlightsRateDetailsViewModel.class, "handleJourneySummaryChangeFlightAction", "handleJourneySummaryChangeFlightAction(Lcom/eg/shareduicomponents/flights/internal/FlightsAction$FlightsNavigateToSearchResults;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC24049c.FlightsNavigateToSearchResults flightsNavigateToSearchResults) {
            invoke2(flightsNavigateToSearchResults);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AbstractC24049c.FlightsNavigateToSearchResults p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((FlightsRateDetailsViewModel) this.receiver).handleJourneySummaryChangeFlightAction(p04);
        }
    }

    /* compiled from: FlightsRateDetailsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$getOneClickFareUpgradeDataHelper$6 */
    public /* synthetic */ class C146496 extends FunctionReferenceImpl implements Function2<List<? extends FlightsDetailsAndFaresPresentation>, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation, Unit> {
        public C146496(Object obj) {
            super(2, obj, FlightsRateDetailsViewModel.class, "setDetailsAndFarePresentationData", "setDetailsAndFarePresentationData(Ljava/util/List;Lcom/bex/graphqlmodels/spinner/flights/oneclickfareupgrade/fragment/FlightsOneClickFareUpgradeLoadedFragment$LastSelectedOfferTokensInformation;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends FlightsDetailsAndFaresPresentation> list, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
            invoke2((List<FlightsDetailsAndFaresPresentation>) list, lastSelectedOfferTokensInformation);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<FlightsDetailsAndFaresPresentation> p04, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((FlightsRateDetailsViewModel) this.receiver).setDetailsAndFarePresentationData(p04, lastSelectedOfferTokensInformation);
        }
    }

    /* compiled from: FlightsRateDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsFragment$observeUpgradeFareSelectedFlow$1", m123675f = "FlightsRateDetailsFragment.kt", m123676l = {576}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$observeUpgradeFareSelectedFlow$1 */
    public static final class C146501 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightsRateDetailsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsFragment$observeUpgradeFareSelectedFlow$1$1", m123675f = "FlightsRateDetailsFragment.kt", m123676l = {577}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$observeUpgradeFareSelectedFlow$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightsRateDetailsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightsRateDetailsFragment flightsRateDetailsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightsRateDetailsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5595d0<Pair<Integer, UpgradedSelectedFareData>> upgradeFareSelectedFlow = this.this$0.getDetailsAndFaresViewModel().getUpgradeFareSelectedFlow();
                    final FlightsRateDetailsFragment flightsRateDetailsFragment = this.this$0;
                    InterfaceC5606j<? super Pair<Integer, UpgradedSelectedFareData>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.observeUpgradeFareSelectedFlow.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Pair<Integer, UpgradedSelectedFareData>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Pair<Integer, UpgradedSelectedFareData> pair, Continuation<? super Unit> continuation) {
                            flightsRateDetailsFragment.getFlightsRateDetailsViewModel().onUpgradeFareSelected(pair.m122970e().intValue(), pair.m122971f());
                            flightsRateDetailsFragment.isFareUpgradeFromDnF = Boxing.m123669a(true);
                            flightsRateDetailsFragment.shouldToastDnF = true;
                            FlightsRateDetailsFragment.updateOCUWidgets$default(flightsRateDetailsFragment, false, 1, null);
                            flightsRateDetailsFragment.getBinding().messagingCardContainer.refreshCompose();
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (upgradeFareSelectedFlow.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C146501(Continuation<? super C146501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsFragment.this.new C146501(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightsRateDetailsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightsRateDetailsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C146501) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsRateDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsFragment$onCreateView$3", m123675f = "FlightsRateDetailsFragment.kt", m123676l = {442}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$onCreateView$3 */
    public static final class C146513 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LayoutInflater $inflater;
        int label;

        /* compiled from: FlightsRateDetailsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsFragment$onCreateView$3$1", m123675f = "FlightsRateDetailsFragment.kt", m123676l = {444}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$onCreateView$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ LayoutInflater $inflater;
            int label;
            final /* synthetic */ FlightsRateDetailsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightsRateDetailsFragment flightsRateDetailsFragment, LayoutInflater layoutInflater, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightsRateDetailsFragment;
                this.$inflater = layoutInflater;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$inflater, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0 interfaceC5625s0M25678b = C5608k.m25678b(this.this$0.getFlightsRateDetailsViewModel().getFlightsRateDetailsLoadingReceived());
                    final FlightsRateDetailsFragment flightsRateDetailsFragment = this.this$0;
                    final LayoutInflater layoutInflater = this.$inflater;
                    InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.onCreateView.3.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                            if (z14) {
                                if (flightsRateDetailsFragment.getFlightsRateDetailsViewModel().isOneClickFareUpgradeEnabled()) {
                                    FlightsRateDetailsFragment.createOneClickFareUpgradeCard$default(flightsRateDetailsFragment, layoutInflater, false, 2, null);
                                } else {
                                    SplitTicketMessagingCard.setup$default(flightsRateDetailsFragment.getBinding().splitTicketMessagingCard, flightsRateDetailsFragment.getSplitTicketMessagingCardDataSubject(), false, 2, null);
                                }
                                flightsRateDetailsFragment.setupLegDetailsContainer();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC5625s0M25678b.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C146513(LayoutInflater layoutInflater, Continuation<? super C146513> continuation) {
            super(2, continuation);
            this.$inflater = layoutInflater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsFragment.this.new C146513(this.$inflater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightsRateDetailsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightsRateDetailsFragment.this, this.$inflater, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C146513) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsRateDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setupSignInSignOutObserver$1", m123675f = "FlightsRateDetailsFragment.kt", m123676l = {623}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setupSignInSignOutObserver$1 */
    public static final class C146571 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C146571(Continuation<? super C146571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsRateDetailsFragment.this.new C146571(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(FlightsRateDetailsFragment.this.getUserLoginStateChangeListener().getUserLoginStateChanged()));
                final FlightsRateDetailsFragment flightsRateDetailsFragment = FlightsRateDetailsFragment.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupSignInSignOutObserver.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Boolean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                        if (bool.booleanValue() && flightsRateDetailsFragment.isAdded()) {
                            flightsRateDetailsFragment.getFlightsRateDetailsViewModel().fireFlightsRateDetailsCall();
                            C24080m0 c24080m0 = C24080m0.f85030a;
                            c24080m0.m70968a(flightsRateDetailsFragment.priceSummaryDialogId, flightsRateDetailsFragment.getDialogStateProvider().getDialogState());
                            String dialogId = flightsRateDetailsFragment.getDetailsAndFaresViewModel().getDialogId();
                            if (dialogId != null) {
                                c24080m0.m70968a(dialogId, flightsRateDetailsFragment.getDialogStateProvider().getDialogState());
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C146571) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsRateDetailsFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.flights.rateDetails.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f52147d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159891f;
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.flightsRateDetailsViewModel = C4030r0.m18440b(this, Reflection.m123839c(FlightsRateDetailsViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, function0);
        Function0 function04 = new Function0() { // from class: com.expedia.flights.rateDetails.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f52148d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a2 = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function05.invoke();
            }
        });
        this.detailsAndFaresViewModel = C4030r0.m18440b(this, Reflection.m123839c(DetailsAndFaresRateDetailsVM.class), new Function0<C4098h1>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a2).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function06 = function03;
                if (function06 != null && (abstractC78835a = (AbstractC78835a) function06.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a2);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, function04);
        this.isPaddingOptimisationDnfEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsFragment.isPaddingOptimisationDnfEnabled_delegate$lambda$2(this.f52028d));
            }
        });
        Boolean bool = Boolean.TRUE;
        this.seatsPopUp = new Triple<>(null, bool, null);
        this.baggagePopUp = new Triple<>(null, bool, null);
        this.priceSummaryDialogId = EnumC7466a.f38584e.getRawValue();
        this.flightsBlockViewMap = new HashMap<>();
        this.flightsCardToRefresh = new HashMap<>();
        final Function0<Fragment> function06 = new Function0<Fragment>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a3 = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function06.invoke();
            }
        });
        this.insurtechQueryDialogViewModel = C4030r0.m18440b(this, Reflection.m123839c(C59779a.class), new Function0<C4098h1>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$13
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a3).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function07 = function03;
                if (function07 != null && (abstractC78835a = (AbstractC78835a) function07.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a3);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$special$$inlined$viewModels$default$15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                C4095g1.c defaultViewModelProviderFactory;
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a3);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return (interfaceC4121o == null || (defaultViewModelProviderFactory = interfaceC4121o.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.trackPageUsableData = true;
        this.compositeDisposable = new C83961b();
        this.scrollListener = new NestedScrollView.InterfaceC3769d() { // from class: com.expedia.flights.rateDetails.b0
            @Override // androidx.core.widget.NestedScrollView.InterfaceC3769d
            /* renamed from: a */
            public final void mo15991a(NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
                FlightsRateDetailsFragment.scrollListener$lambda$12(this.f52036a, nestedScrollView, i14, i15, i16, i17);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addQualtricsProperties() {
        QualtricsSurvey qualtricsSurvey = getQualtricsSurvey();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Pair pair = new Pair(QualtricsProperty.SURVEY.getKey(), FlightsQualtricsConstants.VALUE_SURVEY_FIS);
        Pair pair2 = new Pair(QualtricsProperty.VIEW.getKey(), FlightsQualtricsConstants.VALUE_VIEW_FIS);
        Pair pair3 = new Pair(QualtricsProperty.APP.getKey(), getBuildConfigProvider().getFlavor());
        Pair pair4 = new Pair(QualtricsProperty.LOB.getKey(), "flights");
        String key = QualtricsProperty.LOYALTY.getKey();
        String loyaltyTierName = getUserState().getLoyaltyTierName();
        if (loyaltyTierName == null) {
            loyaltyTierName = "";
        }
        qualtricsSurvey.addQualtricsProperties(contextRequireContext, C41063f.m123530q(pair, pair2, pair3, pair4, new Pair(key, loyaltyTierName)));
    }

    private final void callFlightsRateDetails() {
        getFlightsRateDetailsViewModel().fireFlightsRateDetailsCall();
    }

    private final void checkoutHandler(String checkoutButtonUri) {
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = this.seatsPopUp.m122990f();
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f2 = this.baggagePopUp.m122990f();
        boolean zBooleanValue = getFlightsRateDetailsViewModel().getAncillaryDetails(FlightsConstants.FlightsAncillaryType.SEAT) != null ? this.seatsPopUp.m122989e().booleanValue() : false;
        boolean zBooleanValue2 = getFlightsRateDetailsViewModel().getAncillaryDetails(FlightsConstants.FlightsAncillaryType.BAG) != null ? this.baggagePopUp.m122989e().booleanValue() : false;
        FlightsNavigationSource flightsNavigationSource = null;
        if (this.seatsPopUp.m122988d() != null && zBooleanValue && snapshotStateMapM122990f != null) {
            C24080m0 c24080m0 = C24080m0.f85030a;
            j31 j31VarM122988d = this.seatsPopUp.m122988d();
            c24080m0.m70970c(String.valueOf(j31VarM122988d != null ? j31VarM122988d.name() : null), snapshotStateMapM122990f);
        } else if (this.baggagePopUp.m122988d() != null && zBooleanValue2 && snapshotStateMapM122990f2 != null) {
            C24080m0 c24080m02 = C24080m0.f85030a;
            j31 j31VarM122988d2 = this.baggagePopUp.m122988d();
            c24080m02.m70970c(String.valueOf(j31VarM122988d2 != null ? j31VarM122988d2.name() : null), snapshotStateMapM122990f2);
        } else {
            FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
            if (flightsNavigationSource2 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                flightsNavigationSource = flightsNavigationSource2;
            }
            flightsNavigationSource.navigateToWebCKO(checkoutButtonUri);
        }
    }

    private final void covidExpandoListenerForTracking() {
        getBinding().covidExpandoCard.setExpandoListener(new UDSExpandoListener() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.covidExpandoListenerForTracking.1
            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onCollapseClick() {
                FlightsToggle.CollapseActionable collapseActionable;
                FlightsToggle.Analytics1 analytics;
                FlightsAnalytics flightsAnalytics;
                List<Pair<String, String>> analytics2;
                FlightsToggle covidWidgetTrackingData = FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().getCovidWidgetTrackingData();
                if (covidWidgetTrackingData == null || (collapseActionable = covidWidgetTrackingData.getCollapseActionable()) == null || (analytics = collapseActionable.getAnalytics()) == null || (flightsAnalytics = analytics.getFlightsAnalytics()) == null || (analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(flightsAnalytics)) == null) {
                    return;
                }
                FlightsRateDetailsFragment.this.getRateDetailsTracking().trackClickEvent(analytics2);
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onExpandClick() {
                FlightsToggle.ExpandActionable expandActionable;
                FlightsToggle.Analytics analytics;
                FlightsAnalytics flightsAnalytics;
                List<Pair<String, String>> analytics2;
                FlightsToggle covidWidgetTrackingData = FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().getCovidWidgetTrackingData();
                if (covidWidgetTrackingData == null || (expandActionable = covidWidgetTrackingData.getExpandActionable()) == null || (analytics = expandActionable.getAnalytics()) == null || (flightsAnalytics = analytics.getFlightsAnalytics()) == null || (analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(flightsAnalytics)) == null) {
                    return;
                }
                FlightsRateDetailsFragment.this.getRateDetailsTracking().trackClickEvent(analytics2);
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onCollapsed() {
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onExpanded() {
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onUpdate(float animatedFraction) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void covidWidgetSetup() throws Resources.NotFoundException {
        Pair<CovidHygieneInfo, Pair<String, String>> covidHygienePresentation = getFlightsRateDetailsViewModel().getCovidHygienePresentation();
        if (covidHygienePresentation != null) {
            CovidHygieneInfo covidHygieneInfoM122970e = covidHygienePresentation.m122970e();
            Pair<String, String> pairM122971f = covidHygienePresentation.m122971f();
            getBinding().covidExpandoCard.setExpandText(pairM122971f.m122970e());
            getBinding().covidExpandoCard.setCollapseText(pairM122971f.m122971f());
            getBinding().covidExpandoCard.setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(C18515R.dimen.sizing__6x);
            int paddingTop = getBinding().covidExpandoCard.getHeaderView().getPaddingTop();
            getBinding().covidExpandoCard.getHeaderView().setPadding(dimensionPixelSize, paddingTop, paddingTop, paddingTop);
            getBinding().flightRDCovid.setup(getNamedDrawableFinder(), covidHygieneInfoM122970e);
            getBinding().covidExpandoCard.setUpdatedExpandedHeight(-10);
            covidExpandoListenerForTracking();
        }
    }

    private final void createAncillaryCkoDialog(final FlightsDialogFragment dialog, final FlightsConstants.FlightsAncillaryType ancillaryType) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        getBinding().checkoutDialog.addView(composeView);
        composeView.setContent(C76975c.m241306c(551431867, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(551431867, i14, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.<anonymous> (FlightsRateDetailsFragment.kt:976)");
                }
                interfaceC3048a.mo12271u(-1817290507);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C24080m0.f85030a.m70969b();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
                interfaceC3048a.mo12262r();
                FlightsConstants.FlightsAncillaryType flightsAncillaryType = ancillaryType;
                FlightsConstants.FlightsAncillaryType flightsAncillaryType2 = FlightsConstants.FlightsAncillaryType.SEAT;
                if (flightsAncillaryType == flightsAncillaryType2) {
                    FlightsRateDetailsFragment flightsRateDetailsFragment = this;
                    flightsRateDetailsFragment.seatsPopUp = new Triple(flightsRateDetailsFragment.seatsPopUp.m122988d(), this.seatsPopUp.m122989e(), snapshotStateMap);
                } else {
                    FlightsRateDetailsFragment flightsRateDetailsFragment2 = this;
                    flightsRateDetailsFragment2.baggagePopUp = new Triple(flightsRateDetailsFragment2.baggagePopUp.m122988d(), this.baggagePopUp.m122989e(), snapshotStateMap);
                }
                final C24064h c24064h = new C24064h((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), this.getFlightsLinkLauncherImpl(), null, null, 4, null);
                final FlightsRateDetailsFragment flightsRateDetailsFragment3 = this;
                final FlightsDialogFragment flightsDialogFragment = dialog;
                kotlin.Function0.m31514c(C76975c.m241308e(1950514598, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.2.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1950514598, i15, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:988)");
                        }
                        FlightsRateDetailsTracking rateDetailsTracking = flightsRateDetailsFragment3.getRateDetailsTracking();
                        final FlightsDialogFragment flightsDialogFragment2 = flightsDialogFragment;
                        final SnapshotStateMap<String, Boolean> snapshotStateMap2 = snapshotStateMap;
                        final C24064h c24064h2 = c24064h;
                        C66903q.m209707F(rateDetailsTracking, C76975c.m241308e(1181777466, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.2.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1181777466, i16, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:989)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final FlightsDialogFragment flightsDialogFragment3 = flightsDialogFragment2;
                                final SnapshotStateMap<String, Boolean> snapshotStateMap3 = snapshotStateMap2;
                                final C24064h c24064h3 = c24064h2;
                                c33416e.m99020b(C76975c.m241308e(1060660626, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.2.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(1060660626, i17, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.createAncillaryCkoDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:990)");
                                        }
                                        C24071j0.m70943x(flightsDialogFragment3, snapshotStateMap3, c24064h3, Boolean.TRUE, null, null, interfaceC3048a4, (C24064h.f84918e << 6) | 3120, 48);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (ancillaryType == flightsAncillaryType2) {
                    if (Intrinsics.m123810e(snapshotStateMap.get("SEAT_SELECTION_DIALOG"), Boolean.TRUE)) {
                        AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails = this.getFlightsRateDetailsViewModel().getAncillaryDetails(ancillaryType);
                        if (ancillaryDetails != null) {
                            this.openSeatSelectionPage(ancillaryDetails);
                        }
                        snapshotStateMap.put("SEAT_SELECTION_DIALOG", Boolean.FALSE);
                    }
                } else if (Intrinsics.m123810e(snapshotStateMap.get("PAID_BAGS_DIALOG"), Boolean.TRUE)) {
                    AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails2 = this.getFlightsRateDetailsViewModel().getAncillaryDetails(ancillaryType);
                    if (ancillaryDetails2 != null) {
                        this.openBagSelectionPage(ancillaryDetails2);
                    }
                    snapshotStateMap.put("PAID_BAGS_DIALOG", Boolean.FALSE);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void createInsurtechShopping(LayoutInflater inflater) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.INSURTECH_FLIGHTS_UPFUNNEL_SHOPPING_ANDROID, false, 2, null)) {
            getBinding().insurtechShoppingContainer.removeAllViews();
            View viewInflate = inflater.inflate(C14424R.layout.flights_rate_details_compose_placeholder, (ViewGroup) getBinding().getRoot(), false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper");
            ComposeStateRetentionWrapper composeStateRetentionWrapper = (ComposeStateRetentionWrapper) viewInflate;
            InsurtechShoppingUseCase insurtechShoppingUseCase = getFlightsRateDetailsViewModel().getInsurtechShoppingUseCase();
            InsurtechShoppingCardItem insurtechShoppingCardItem = new InsurtechShoppingCardItem(null, insurtechShoppingUseCase != null ? InsurtechShoppingUseCase.getInsurtechInputParams$default(insurtechShoppingUseCase, null, null, null, 7, null) : null, new Function1() { // from class: com.expedia.flights.rateDetails.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlightsRateDetailsFragment.createInsurtechShopping$lambda$59(this.f52077d, (InsurtechShoppingResponseModel) obj);
                }
            }, 1, null);
            ComposeStateRetentionWrapper.setContent$default(composeStateRetentionWrapper, insurtechShoppingCardItem, this.flightsBlockViewMap.get(insurtechShoppingCardItem.getBlockViewType()), null, null, null, 28, null);
            this.flightsCardToRefresh.put(insurtechShoppingCardItem, composeStateRetentionWrapper);
            getBinding().insurtechShoppingContainer.addView(composeStateRetentionWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createInsurtechShopping$lambda$59(FlightsRateDetailsFragment flightsRateDetailsFragment, InsurtechShoppingResponseModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().setInsuranceCriteriaDetails(it.getInsuranceContinuationtoken(), true);
        flightsRateDetailsFragment.callFlightsRateDetails();
        return Unit.f159932a;
    }

    public static /* synthetic */ void createOneClickFareUpgradeCard$default(FlightsRateDetailsFragment flightsRateDetailsFragment, LayoutInflater layoutInflater, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        flightsRateDetailsFragment.createOneClickFareUpgradeCard(layoutInflater, z14);
    }

    private final void createRAAOComponent(LayoutInflater inflater) {
        OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper = getOneClickFareUpgradeDataHelper();
        if (getFlightsRateDetailsViewModel().isRefundabilityAsAnAddonEnabled()) {
            FlightsRefundabilityCardItem flightsRefundabilityCardItem = new FlightsRefundabilityCardItem(null, oneClickFareUpgradeDataHelper, 1, null);
            View viewInflate = inflater.inflate(C14424R.layout.flights_rate_details_compose_placeholder, (ViewGroup) getBinding().getRoot(), false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper");
            FrameLayout refundabilityFareUpgradeCard = getBinding().refundabilityFareUpgradeCard;
            Intrinsics.checkNotNullExpressionValue(refundabilityFareUpgradeCard, "refundabilityFareUpgradeCard");
            inflateOCUComponents(flightsRefundabilityCardItem, (ComposeStateRetentionWrapper) viewInflate, refundabilityFareUpgradeCard);
        }
    }

    public static /* synthetic */ void displayDetailsAndFares$default(FlightsRateDetailsFragment flightsRateDetailsFragment, int i14, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            flightsDetailsAndFaresPresentation = null;
        }
        if ((i16 & 4) != 0) {
            i15 = 0;
        }
        if ((i16 & 8) != 0) {
            flightsOneClickFareLastSelectedTokensInput = null;
        }
        flightsRateDetailsFragment.displayDetailsAndFares(i14, flightsDetailsAndFaresPresentation, i15, flightsOneClickFareLastSelectedTokensInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsRateDetailsFragmentBinding getBinding() {
        FlightsRateDetailsFragmentBinding flightsRateDetailsFragmentBinding = this._binding;
        Intrinsics.m123812g(flightsRateDetailsFragmentBinding);
        return flightsRateDetailsFragmentBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailsAndFaresRateDetailsVM getDetailsAndFaresViewModel() {
        return (DetailsAndFaresRateDetailsVM) this.detailsAndFaresViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsRateDetailsViewModel getFlightsRateDetailsViewModel() {
        return (FlightsRateDetailsViewModel) this.flightsRateDetailsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C59779a getInsurtechQueryDialogViewModel() {
        return (C59779a) this.insurtechQueryDialogViewModel.getValue();
    }

    private final OneClickFareUpgradeDataHelper getOneClickFareUpgradeDataHelper() {
        ArrayList arrayList;
        AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteriaInput = getFlightsRateDetailsViewModel().getFlightsDetailCriteriaInput();
        AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria = getFlightsRateDetailsViewModel().getFlightsDetailComponentsCriteria();
        AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria = getFlightsRateDetailsViewModel().getInsuranceCriteria();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C24064h c24064h = new C24064h(contextRequireContext, getFlightsLinkLauncherImpl(), getRateDetailsTracking().getTracking(), new FlightsActionHandlerOnActionData(null, null, null, null, new Function2() { // from class: com.expedia.flights.rateDetails.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$63(this.f52079d, (AbstractC24049c.FlightsSelectionAction) obj, (Context) obj2);
            }
        }, null, new Function1() { // from class: com.expedia.flights.rateDetails.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$64(this.f52086d, (AbstractC24049c.FlightsNavigateToDetailsAndFares) obj);
            }
        }, new C146481(getFlightsRateDetailsViewModel()), new Function1() { // from class: com.expedia.flights.rateDetails.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$66(this.f52096d, (AbstractC24049c.FlightsToastAction) obj);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, 1048111, null));
        List<JourneyDetails> cachedJourneySummary = getFlightsRateDetailsViewModel().getCachedJourneySummary();
        if (cachedJourneySummary != null) {
            List<JourneyDetails> list = cachedJourneySummary;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (JourneyDetails journeyDetails : list) {
                arrayList2.add(journeyDetails != null ? FlightsRateDetailsCachedDataKt.toPreloadedCache(journeyDetails, getTnLEvaluator()) : null);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ContextInput flightRateDetailsTnLEvaluationData = getFlightsRateDetailsViewModel().getFlightRateDetailsTnLEvaluationData();
        Boolean bool = this.isOCUUpgradedFromRAAO;
        return new OneClickFareUpgradeDataHelper(c24064h, flightsDetailComponentsCriteria, flightsDetailCriteriaInput, null, insuranceCriteria, arrayList, new Function0() { // from class: com.expedia.flights.rateDetails.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$69(this.f52098d));
            }
        }, new Function0() { // from class: com.expedia.flights.rateDetails.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$70(this.f52100d));
            }
        }, new Function0() { // from class: com.expedia.flights.rateDetails.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$71(this.f52126d);
            }
        }, new Function1() { // from class: com.expedia.flights.rateDetails.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$72(this.f52130d, (EnumC7468c) obj);
            }
        }, flightRateDetailsTnLEvaluationData, bool != null ? bool.booleanValue() : false, getFlightsRateDetailsViewModel().isFlightDetailsLinkEnabled(), new Function1() { // from class: com.expedia.flights.rateDetails.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$74(this.f52131d, (FlightDetailsSheetData) obj);
            }
        }, new C146496(getFlightsRateDetailsViewModel()), new Function0() { // from class: com.expedia.flights.rateDetails.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsRateDetailsFragment.getOneClickFareUpgradeDataHelper$lambda$76(this.f52137d));
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOneClickFareUpgradeDataHelper$lambda$63(FlightsRateDetailsFragment flightsRateDetailsFragment, AbstractC24049c.FlightsSelectionAction action, Context context) {
        String value;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Integer legIndex = action.getLegIndex();
        if (legIndex != null) {
            int iIntValue = legIndex.intValue();
            FlightsSelectionActionFragment flightsSelectionAction = action.getFlightsSelectionAction();
            if (flightsSelectionAction != null && (value = flightsSelectionAction.getValue()) != null) {
                flightsRateDetailsFragment.getFlightsRateDetailsViewModel().onUpgradeFareSelected(iIntValue, new UpgradedSelectedFareData(value, null, null, action.getLastSelectedOfferToken()));
                NestedScrollView nestedScrollView = flightsRateDetailsFragment.getBinding().scrollableDetailsContainer;
                flightsRateDetailsFragment.ocuScrollPosition = TuplesKt.m122991a(Integer.valueOf(nestedScrollView.getScrollX()), Integer.valueOf(nestedScrollView.getScrollY()));
                if (action.getFareUpgradeCardType() == f81.f190919h) {
                    flightsRateDetailsFragment.isOCUUpgradedFromRAAO = Boolean.TRUE;
                    updateOCUWidgets$default(flightsRateDetailsFragment, false, 1, null);
                } else {
                    flightsRateDetailsFragment.updateRAAOComponent();
                }
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOneClickFareUpgradeDataHelper$lambda$64(FlightsRateDetailsFragment flightsRateDetailsFragment, AbstractC24049c.FlightsNavigateToDetailsAndFares dnfData) {
        Intrinsics.checkNotNullParameter(dnfData, "dnfData");
        flightsRateDetailsFragment.isShouldRefreshRaaoFromDnf = Boolean.TRUE;
        flightsRateDetailsFragment.displayDetailsAndFares(dnfData.getLegIndex(), dnfData.getDetailsAndFaresPresentation(), dnfData.getFareScrollIndex(), dnfData.getSelectedTokensInput());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOneClickFareUpgradeDataHelper$lambda$66(FlightsRateDetailsFragment flightsRateDetailsFragment, AbstractC24049c.FlightsToastAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlightsToastData toastData = action.getToastData();
        if (toastData != null) {
            flightsRateDetailsFragment.showFISToast(toastData);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getOneClickFareUpgradeDataHelper$lambda$69(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        List listM123530q = C41063f.m123530q(flightsRateDetailsFragment.flightsPdpToggle, flightsRateDetailsFragment.isOCUUpgradedFromRAAO, flightsRateDetailsFragment.isFareUpgradeFromDnF);
        if ((listM123530q instanceof Collection) && listM123530q.isEmpty()) {
            return false;
        }
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e((Boolean) it.next(), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getOneClickFareUpgradeDataHelper$lambda$70(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        return Intrinsics.m123810e(flightsRateDetailsFragment.isShouldRefreshRaaoFromDnf, Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOneClickFareUpgradeDataHelper$lambda$71(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        flightsRateDetailsFragment.shouldShowErrorForOCUFailure = true;
        if (Intrinsics.m123810e(flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getShowRateDetailProgress().m18665f(), Boolean.FALSE)) {
            flightsRateDetailsFragment.redirectToErrorPageOnOCUFailure();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOneClickFareUpgradeDataHelper$lambda$72(FlightsRateDetailsFragment flightsRateDetailsFragment, EnumC7468c it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().markKeyComponentsLoaded(it, true);
        if (it == EnumC7468c.f38593f) {
            flightsRateDetailsFragment.isOCUUpgradedFromRAAO = Boolean.FALSE;
        }
        flightsRateDetailsFragment.markTotalPageLoadTime(flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getSupplyOverhead());
        flightsRateDetailsFragment.setScrollPosition(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOneClickFareUpgradeDataHelper$lambda$74(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightDetailsSheetData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FlightsRateDetailsViewModel flightsRateDetailsViewModel = flightsRateDetailsFragment.getFlightsRateDetailsViewModel();
        FlightsNavigationSource flightsNavigationSource = flightsRateDetailsFragment.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateToJourneySummaryDetailFragment(flightsRateDetailsViewModel.getSelectedFareData(), data.getToolbarData(), flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getTripType(), data.getSelectedId());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getOneClickFareUpgradeDataHelper$lambda$76(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        boolean z14 = flightsRateDetailsFragment.shouldToastDnF;
        flightsRateDetailsFragment.shouldToastDnF = false;
        return z14;
    }

    private final void inflateOCUComponents(Block model, ComposeStateRetentionWrapper wrapper, FrameLayout containerLayout) {
        containerLayout.removeAllViews();
        ComposeStateRetentionWrapper.setContent$default(wrapper, model, this.flightsBlockViewMap.get(model.getBlockViewType()), null, null, null, 28, null);
        this.flightsCardToRefresh.put(model, wrapper);
        containerLayout.addView(wrapper);
    }

    private final void initWhenDeeplinkCompletes(Function0<Unit> onDeeplinkComplete) {
        if (this.searchParamsHandled) {
            onDeeplinkComplete.invoke();
        } else {
            this.onDeeplinkComplete = onDeeplinkComplete;
        }
    }

    private final boolean isAncillaryViewVisible() {
        Rect rect = new Rect();
        getBinding().scrollableDetailsContainer.getDrawingRect(rect);
        float y14 = getBinding().bagAncillary.getY();
        return ((float) rect.top) < y14 && ((float) rect.bottom) > ((float) getBinding().bagAncillary.getHeight()) + y14;
    }

    private final boolean isPaddingOptimisationDnfEnabled() {
        return ((Boolean) this.isPaddingOptimisationDnfEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPaddingOptimisationDnfEnabled_delegate$lambda$2(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        return flightsRateDetailsFragment.getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_DNF_SPACING_OPTIMISATION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markTotalPageLoadTime(Long supplyOverhead) throws JSONException {
        if (getFlightsRateDetailsViewModel().shouldMarkKeyComponentsLoaded() && this.trackPageUsableData) {
            PageUsableData.markAllViewsLoaded$default(getPageUsableData(), 0L, 1, null);
            Long loadTimeInMillis = getPageUsableData().getLoadTimeInMillis();
            if (loadTimeInMillis != null) {
                long jLongValue = loadTimeInMillis.longValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trip_type", getFlightsRateDetailsViewModel().getTripType());
                jSONObject.put("put", jLongValue);
                jSONObject.put("pageName", getPageIdentity().getPageIdentifier());
                if (supplyOverhead != null) {
                    long jLongValue2 = supplyOverhead.longValue();
                    jSONObject.put("so", jLongValue2);
                    jSONObject.put("nso", jLongValue - jLongValue2);
                }
                RemoteLogger remoteLogger = this.remoteLogger;
                if (remoteLogger != null) {
                    remoteLogger.log(Log.Level.INFO, "page_usable", jSONObject);
                }
            }
            getRateDetailsTracking().trackPageUsableTime();
            getRumTrackerProvider().trackEvent(new ViewUsable(ScreenId.FLIGHTS_INFOSITE.getId(), null, 2, null));
            this.trackPageUsableData = false;
        }
    }

    private final void observeAncillaryData() {
        getFlightsRateDetailsViewModel().getSeatAncillaryCriteriaInput().m18669j(getViewLifecycleOwner(), new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryData$lambda$23(this.f52080d, (FlightsAncillaryCardInput) obj);
            }
        }));
        getFlightsRateDetailsViewModel().getBaggageAncillaryCriteriaInput().m18669j(getViewLifecycleOwner(), new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryData$lambda$27(this.f52035d, (FlightsAncillaryCardInput) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryData$lambda$23(final FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsAncillaryCardInput flightsAncillaryCardInput) {
        flightsRateDetailsFragment.getBinding().seatAncillary.setContent(flightsAncillaryCardInput.getFlightsAncillaryCriteriaInput(), flightsRateDetailsFragment.getRateDetailsTracking(), flightsAncillaryCardInput.getInlineErrorMessage(), new FlightsRateDetailsFragment$observeAncillaryData$1$1(flightsRateDetailsFragment), new FlightsRateDetailsFragment$observeAncillaryData$1$2(flightsRateDetailsFragment), new Function1() { // from class: com.expedia.flights.rateDetails.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryData$lambda$23$lambda$21(this.f52068d, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.rateDetails.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryData$lambda$23$lambda$22(this.f52078d, (d01) obj);
            }
        }, flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getCachedData(flightsAncillaryCardInput.getFlightsAncillaryCriteriaInput().getAncillaryType()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryData$lambda$23$lambda$21(FlightsRateDetailsFragment flightsRateDetailsFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data seatAncillaryDetails) {
        Intrinsics.checkNotNullParameter(seatAncillaryDetails, "seatAncillaryDetails");
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().setAncillaryDetails(seatAncillaryDetails, FlightsConstants.FlightsAncillaryType.SEAT);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryData$lambda$23$lambda$22(FlightsRateDetailsFragment flightsRateDetailsFragment, d01 flightsAncillaryDisplayAction) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDisplayAction, "flightsAncillaryDisplayAction");
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().checkDisplayAction(flightsAncillaryDisplayAction, FlightsConstants.FlightsAncillaryType.SEAT);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryData$lambda$27(final FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsAncillaryCardInput flightsAncillaryCardInput) {
        flightsRateDetailsFragment.getBinding().bagAncillary.setContent(flightsAncillaryCardInput.getFlightsAncillaryCriteriaInput(), flightsRateDetailsFragment.getRateDetailsTracking(), flightsAncillaryCardInput.getInlineErrorMessage(), new FlightsRateDetailsFragment$observeAncillaryData$2$1(flightsRateDetailsFragment), new FlightsRateDetailsFragment$observeAncillaryData$2$2(flightsRateDetailsFragment), new Function1() { // from class: com.expedia.flights.rateDetails.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryData$lambda$27$lambda$25(this.f52043d, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        }, new Function1() { // from class: com.expedia.flights.rateDetails.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryData$lambda$27$lambda$26(this.f52052d, (d01) obj);
            }
        }, flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getCachedData(flightsAncillaryCardInput.getFlightsAncillaryCriteriaInput().getAncillaryType()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryData$lambda$27$lambda$25(FlightsRateDetailsFragment flightsRateDetailsFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data bagAncillaryDetails) {
        Intrinsics.checkNotNullParameter(bagAncillaryDetails, "bagAncillaryDetails");
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().setAncillaryDetails(bagAncillaryDetails, FlightsConstants.FlightsAncillaryType.BAG);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryData$lambda$27$lambda$26(FlightsRateDetailsFragment flightsRateDetailsFragment, d01 flightsAncillaryDisplayAction) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDisplayAction, "flightsAncillaryDisplayAction");
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().checkDisplayAction(flightsAncillaryDisplayAction, FlightsConstants.FlightsAncillaryType.BAG);
        return Unit.f159932a;
    }

    private final void observeAncillaryDialogData() {
        getBinding().checkoutDialog.removeAllViews();
        getFlightsRateDetailsViewModel().getSeatAncillaryCheckOutDialogData().m18669j(getViewLifecycleOwner(), new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryDialogData$lambda$19(this.f52064d, (FlightsDialogFragment) obj);
            }
        }));
        getFlightsRateDetailsViewModel().getBaggageAncillaryCheckOutDialogData().m18669j(getViewLifecycleOwner(), new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.observeAncillaryDialogData$lambda$20(this.f52066d, (FlightsDialogFragment) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryDialogData$lambda$19(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsDialogFragment flightsDialogFragment) {
        flightsRateDetailsFragment.seatsPopUp = new Triple<>(flightsDialogFragment.getDialogId(), flightsRateDetailsFragment.seatsPopUp.m122989e(), flightsRateDetailsFragment.seatsPopUp.m122990f());
        Intrinsics.m123812g(flightsDialogFragment);
        flightsRateDetailsFragment.createAncillaryCkoDialog(flightsDialogFragment, FlightsConstants.FlightsAncillaryType.SEAT);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryDialogData$lambda$20(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsDialogFragment flightsDialogFragment) {
        flightsRateDetailsFragment.baggagePopUp = new Triple<>(flightsDialogFragment.getDialogId(), flightsRateDetailsFragment.baggagePopUp.m122989e(), flightsRateDetailsFragment.baggagePopUp.m122990f());
        Intrinsics.m123812g(flightsDialogFragment);
        flightsRateDetailsFragment.createAncillaryCkoDialog(flightsDialogFragment, FlightsConstants.FlightsAncillaryType.BAG);
        return Unit.f159932a;
    }

    private final void observeUpgradeFareSelectedFlow() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C146501(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(FlightsRateDetailsFragment flightsRateDetailsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            flightsRateDetailsFragment.searchParamsHandled = true;
            flightsRateDetailsFragment.callFlightsRateDetails();
            Function0<Unit> function0 = flightsRateDetailsFragment.onDeeplinkComplete;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(FlightsRateDetailsFragment flightsRateDetailsFragment, String str, Bundle bundle) {
        Object serializable;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Build.VERSION.SDK_INT >= 33) {
            serializable = bundle.getSerializable(FlightsConstants.FLIGHTS_RATE_DETAILS_RESULT_KEY, FlightsConstants.FlightsRateDetailsResult.class);
        } else {
            Object serializable2 = bundle.getSerializable(FlightsConstants.FLIGHTS_RATE_DETAILS_RESULT_KEY);
            if (!(serializable2 instanceof FlightsConstants.FlightsRateDetailsResult)) {
                serializable2 = null;
            }
            serializable = (FlightsConstants.FlightsRateDetailsResult) serializable2;
        }
        if (((FlightsConstants.FlightsRateDetailsResult) serializable) == FlightsConstants.FlightsRateDetailsResult.NETWORK_REFRESH) {
            flightsRateDetailsFragment.getFlightsRateDetailsViewModel().onFareChanged();
            flightsRateDetailsFragment.callFlightsRateDetails();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5(FlightsRateDetailsFragment flightsRateDetailsFragment, String str, Bundle bundle) {
        Object serializable;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FlightsRateDetailsViewModel flightsRateDetailsViewModel = flightsRateDetailsFragment.getFlightsRateDetailsViewModel();
        String string = bundle.getString(FlightsConstants.FLIGHTS_ANCILLARY_ID);
        String string2 = bundle.getString(FlightsConstants.FLIGHTS_ANCILLARY_ERROR);
        if (Build.VERSION.SDK_INT >= 33) {
            serializable = bundle.getSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE, FlightsConstants.FlightsAncillaryType.class);
        } else {
            Object serializable2 = bundle.getSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE);
            if (!(serializable2 instanceof FlightsConstants.FlightsAncillaryType)) {
                serializable2 = null;
            }
            serializable = (FlightsConstants.FlightsAncillaryType) serializable2;
        }
        flightsRateDetailsViewModel.setAncillaryResult(string, string2, (FlightsConstants.FlightsAncillaryType) serializable);
        flightsRateDetailsFragment.callFlightsRateDetails();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10(final FlightsRateDetailsFragment flightsRateDetailsFragment) {
        flightsRateDetailsFragment.getBinding().bannerContainer.setup(flightsRateDetailsFragment.getFlightsBannerSubject(), flightsRateDetailsFragment.getRateDetailsTracking(), flightsRateDetailsFragment.getNamedDrawableFinder());
        FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards = flightsRateDetailsFragment.getBinding().messagingCardContainer;
        FlightsNavigationSource flightsNavigationSource = flightsRateDetailsFragment.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsRateDetailsMessagingCards.setup(flightsNavigationSource, flightsRateDetailsFragment.getSignInLauncher(), flightsRateDetailsFragment.getMessagingCardsVM(), flightsRateDetailsFragment.getNamedDrawableFinder(), flightsRateDetailsFragment.getMessagingCardTracking(), flightsRateDetailsFragment.getChromeTabsHelper());
        flightsRateDetailsFragment.getBinding().customerNotificationBanner.setup(flightsRateDetailsFragment.getCustomerNotificationBannerVM(), flightsRateDetailsFragment.getChromeTabsHelper(), flightsRateDetailsFragment.getCustomerNotificationTracking(), flightsRateDetailsFragment.getPageIdentity());
        flightsRateDetailsFragment.getBinding().freeCancellationMessagingCard.setup(flightsRateDetailsFragment.getNamedDrawableFinder(), flightsRateDetailsFragment.getFreeCancellationCardSubject());
        flightsRateDetailsFragment.getBinding().bottomPriceContainer.setUp(flightsRateDetailsFragment.getFlightsRateDetailsBottomPriceSummaryManager(), flightsRateDetailsFragment.getRateDetailsTracking(), flightsRateDetailsFragment.getAccessibilityProvider(), flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getCompositeDisposable(), flightsRateDetailsFragment.getFlightsRateDetailsViewModel().isFlightPriceDisplayEnabled(), new Function1() { // from class: com.expedia.flights.rateDetails.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.onCreateView$lambda$10$lambda$8(this.f52065d, (String) obj);
            }
        }, new Function0() { // from class: com.expedia.flights.rateDetails.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsFragment.onCreateView$lambda$10$lambda$9(this.f52067d);
            }
        });
        flightsRateDetailsFragment.getBinding().brandPoliciesWidget.setup(flightsRateDetailsFragment.getBrandPoliciesDataSubject(), flightsRateDetailsFragment.getRateDetailsTracking());
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().fireStepIndicatorCall();
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().fireCustomerNotificationsCall();
        flightsRateDetailsFragment.setUpBlockComposer();
        if (flightsRateDetailsFragment.getFlightsRateDetailsViewModel().isFlightsStandalone()) {
            flightsRateDetailsFragment.getBinding().headerHolder.setVisibility(8);
        }
        if (flightsRateDetailsFragment.getFlightsRateDetailsViewModel().isPerceivedLatencyTnlEnabled()) {
            flightsRateDetailsFragment.getBinding().changeFeeBannerLoading.getRoot().setVisibility(0);
        }
        UDSToolbar toolbar = flightsRateDetailsFragment.getBinding().toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        flightsRateDetailsFragment.setupToolbar(toolbar);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$8(FlightsRateDetailsFragment flightsRateDetailsFragment, String checkoutButtonUri) {
        Intrinsics.checkNotNullParameter(checkoutButtonUri, "checkoutButtonUri");
        flightsRateDetailsFragment.checkoutHandler(checkoutButtonUri);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$10$lambda$9(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        C24080m0.f85030a.m70971d(flightsRateDetailsFragment.priceSummaryDialogId, flightsRateDetailsFragment.getDialogStateProvider().getDialogState());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$11(FlightsRateDetailsFragment flightsRateDetailsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            flightsRateDetailsFragment.getBinding().bottomPriceContainer.showProgressState(flightsRateDetailsFragment.getFlightsRateDetailsViewModel().isPerceivedLatencyTnlEnabled(), flightsRateDetailsFragment.getFlightsRateDetailsViewModel().isFlightPriceDisplayEnabled());
        } else {
            flightsRateDetailsFragment.redirectToErrorPageOnOCUFailure();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStepIndicatorClick(int legNumber, String obid) {
        if (!getFlightsRateDetailsViewModel().shouldShowChangeFlightPopup(legNumber, null) || getContext() == null || obid != null) {
            getFlightsRateDetailsViewModel().handleStepIndicatorChangeFlight(legNumber, getStepIndicatorTracking());
            return;
        }
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.content.Context");
        new ChangeFlight(context, null).setup(getChangeFlightManager(), getUdsDialogHelper(), legNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$47(ViewType viewType, FlightsRateDetailsFragment flightsRateDetailsFragment) {
        ViewType.ListItem listItem = (ViewType.ListItem) viewType;
        if (listItem.getId() == null) {
            View childAt = flightsRateDetailsFragment.getBinding().legDetailsContainer.getChildAt(listItem.getPosition());
            if (childAt != null) {
                childAt.sendAccessibilityEvent(8);
                return;
            }
            return;
        }
        View childAt2 = flightsRateDetailsFragment.getBinding().legDetailsContainer.getChildAt(listItem.getPosition());
        View viewFindViewById = childAt2 != null ? childAt2.findViewById(listItem.getId().intValue()) : null;
        if (viewFindViewById != null) {
            ViewExtensionsKt.setAccessibilityHoverFocus(viewFindViewById);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$48(FlightsRateDetailsFragment flightsRateDetailsFragment, ViewType viewType) {
        View viewFindViewById = flightsRateDetailsFragment.getBinding().getRoot().findViewById(((ViewType.Widget) viewType).getId());
        Intrinsics.m123812g(viewFindViewById);
        com.expedia.android.design.extensions.ViewExtensionsKt.setFocusForView(viewFindViewById);
    }

    public static /* synthetic */ void openFareChoicePage$default(FlightsRateDetailsFragment flightsRateDetailsFragment, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        flightsRateDetailsFragment.openFareChoicePage(i14);
    }

    private final void redirectToErrorPageOnOCUFailure() {
        FlightsNavigationSource flightsNavigationSource;
        if (!this.shouldShowErrorForOCUFailure || (flightsNavigationSource = this.navigationSource) == null) {
            return;
        }
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromRateDetailsToError();
        this.shouldShowErrorForOCUFailure = false;
    }

    private final void refreshCompose() {
        for (Map.Entry<Block, ComposeStateRetentionWrapper> entry : this.flightsCardToRefresh.entrySet()) {
            Block key = entry.getKey();
            ComposeStateRetentionWrapper.setContent$default(entry.getValue(), key, this.flightsBlockViewMap.get(key.getBlockViewType()), null, null, null, 28, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollListener$lambda$12(FlightsRateDetailsFragment flightsRateDetailsFragment, NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
        flightsRateDetailsFragment.shouldTriggerDUETSurvey();
    }

    private final void setPdrpInsurTechDialogView(final String dialogId) {
        View viewById = getBinding().getRoot().getViewById(C14424R.id.pdrp_insurtech_dialog_compose_view);
        if (viewById != null) {
            getBinding().getRoot().removeView(viewById);
        }
        ConstraintLayout root = getBinding().getRoot();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setId(C14424R.id.pdrp_insurtech_dialog_compose_view);
        composeView.setContent(C76975c.m241306c(-142714823, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setPdrpInsurTechDialogView$2$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-142714823, i14, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPdrpInsurTechDialogView.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1066)");
                }
                final FlightsRateDetailsFragment flightsRateDetailsFragment = this.this$0;
                final String str = dialogId;
                kotlin.Function0.m31514c(C76975c.m241308e(-144731996, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setPdrpInsurTechDialogView$2$1$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-144731996, i15, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPdrpInsurTechDialogView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1067)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsRateDetailsFragment flightsRateDetailsFragment2 = flightsRateDetailsFragment;
                        final String str2 = str;
                        c33416e.m99020b(C76975c.m241308e(1016169036, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPdrpInsurTechDialogView.2.1.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1016169036, i16, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPdrpInsurTechDialogView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1068)");
                                }
                                FlightsRateDetailsTracking rateDetailsTracking = flightsRateDetailsFragment2.getRateDetailsTracking();
                                final String str3 = str2;
                                final FlightsRateDetailsFragment flightsRateDetailsFragment3 = flightsRateDetailsFragment2;
                                C66903q.m209707F(rateDetailsTracking, C76975c.m241308e(702941152, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPdrpInsurTechDialogView.2.1.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(702941152, i17, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPdrpInsurTechDialogView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1069)");
                                        }
                                        C46434d0.m146245f(str3, null, null, EnumC81214a.f335355e, EnumC76865f.f311915g, flightsRateDetailsFragment3.getInsurtechQueryDialogViewModel(), interfaceC3048a4, (C59779a.f237485f << 15) | 27648, 6);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        root.addView(composeView);
    }

    private final void setPriceSummaryDialogView() {
        View viewById = getBinding().getRoot().getViewById(C14424R.id.price_summary_dialog_compose_view);
        if (viewById != null) {
            getBinding().getRoot().removeView(viewById);
        }
        ConstraintLayout root = getBinding().getRoot();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setId(C14424R.id.price_summary_dialog_compose_view);
        composeView.setContent(C76975c.m241306c(-897565364, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setPriceSummaryDialogView$2$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-897565364, i14, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPriceSummaryDialogView.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:598)");
                }
                final FlightsRateDetailsFragment flightsRateDetailsFragment = this.this$0;
                kotlin.Function0.m31514c(C76975c.m241308e(1794168641, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setPriceSummaryDialogView$2$1$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1794168641, i15, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPriceSummaryDialogView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:599)");
                        }
                        interfaceC3048a2.mo12271u(-15102541);
                        FlightsRateDetailsFragment flightsRateDetailsFragment2 = flightsRateDetailsFragment;
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = flightsRateDetailsFragment2.getDialogStateProvider().getDialogState();
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
                        interfaceC3048a2.mo12262r();
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsRateDetailsFragment flightsRateDetailsFragment3 = flightsRateDetailsFragment;
                        c33416e.m99020b(C76975c.m241308e(-37621095, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPriceSummaryDialogView.2.1.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-37621095, i16, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPriceSummaryDialogView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:601)");
                                }
                                FlightsRateDetailsTracking rateDetailsTracking = flightsRateDetailsFragment3.getRateDetailsTracking();
                                final FlightsRateDetailsFragment flightsRateDetailsFragment4 = flightsRateDetailsFragment3;
                                final SnapshotStateMap<String, Boolean> snapshotStateMap2 = snapshotStateMap;
                                C66903q.m209707F(rateDetailsTracking, C76975c.m241308e(457165701, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPriceSummaryDialogView.2.1.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(457165701, i17, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setPriceSummaryDialogView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:602)");
                                        }
                                        FlightsPriceSummaryDialogWrapperKt.FlightsPriceSummaryDialogWrapper(flightsRateDetailsFragment4.getFlightsRateDetailsViewModel().getPriceSummaryDialogDataState(), flightsRateDetailsFragment4.priceSummaryDialogId, snapshotStateMap2, flightsRateDetailsFragment4.getFlightsLinkLauncherImpl(), interfaceC3048a4, 384);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        root.addView(composeView);
    }

    private final void setScrollPosition(EnumC7468c it) {
        Pair<Integer, Integer> pair;
        if (it != EnumC7468c.f38593f || (pair = this.ocuScrollPosition) == null) {
            return;
        }
        getBinding().scrollableDetailsContainer.scrollTo(pair.m122970e().intValue(), pair.m122971f().intValue());
        this.ocuScrollPosition = null;
    }

    private final void setUpBlockComposer() {
        this.flightsBlockViewMap.put(BlockViewType.ONECLICKFAREUPGRADE, new FlightsOneClickFareUpgradeComposer());
        this.flightsBlockViewMap.put(BlockViewType.REFUNDABILITY, new FlightsRefundabilityFareUpgradeComposer());
        this.flightsBlockViewMap.put(BlockViewType.SPLITTICKETBANNER, new FlightsSplitTicketBannerComposer());
        InsurtechShoppingUseCase insurtechShoppingUseCase = getFlightsRateDetailsViewModel().getInsurtechShoppingUseCase();
        if (insurtechShoppingUseCase != null) {
            this.flightsBlockViewMap.put(BlockViewType.INSURETECHSHOPPING, new InsurtechShoppingCardComposer(insurtechShoppingUseCase));
        }
    }

    private final void setupDetailsAndFaresComposeView() {
        final FareCardPaddingConfig fareCardPaddingConfig;
        View viewById = getBinding().getRoot().getViewById(C14424R.id.details_and_fares_dialog_compose_view);
        if (viewById != null) {
            getBinding().getRoot().removeView(viewById);
        }
        if (isPaddingOptimisationDnfEnabled()) {
            int i14 = C18515R.dimen.spacing__2x;
            fareCardPaddingConfig = new FareCardPaddingConfig(i14, C18515R.dimen.spacing__4x, i14);
        } else {
            fareCardPaddingConfig = null;
        }
        ConstraintLayout root = getBinding().getRoot();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        C90394k1.m18713b(composeView, C90394k1.m18712a(composeView));
        composeView.setId(C14424R.id.details_and_fares_dialog_compose_view);
        composeView.setContent(C76975c.m241306c(-586787068, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setupDetailsAndFaresComposeView$2$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-586787068, i15, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1040)");
                }
                final FlightsRateDetailsFragment flightsRateDetailsFragment = this.this$0;
                final FareCardPaddingConfig fareCardPaddingConfig2 = fareCardPaddingConfig;
                kotlin.Function0.m31514c(C76975c.m241308e(-1556683463, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$setupDetailsAndFaresComposeView$2$1$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1556683463, i16, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1041)");
                        }
                        interfaceC3048a2.mo12271u(1067655755);
                        FlightsRateDetailsFragment flightsRateDetailsFragment2 = flightsRateDetailsFragment;
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = flightsRateDetailsFragment2.getDialogStateProvider().getDialogState();
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
                        interfaceC3048a2.mo12262r();
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsRateDetailsFragment flightsRateDetailsFragment3 = flightsRateDetailsFragment;
                        final FareCardPaddingConfig fareCardPaddingConfig3 = fareCardPaddingConfig2;
                        c33416e.m99020b(C76975c.m241308e(-1934877039, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupDetailsAndFaresComposeView.2.1.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                                if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1934877039, i17, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1043)");
                                }
                                FlightsRateDetailsTracking rateDetailsTracking = flightsRateDetailsFragment3.getRateDetailsTracking();
                                final FlightsRateDetailsFragment flightsRateDetailsFragment4 = flightsRateDetailsFragment3;
                                final SnapshotStateMap<String, Boolean> snapshotStateMap2 = snapshotStateMap;
                                final FareCardPaddingConfig fareCardPaddingConfig4 = fareCardPaddingConfig3;
                                C66903q.m209707F(rateDetailsTracking, C76975c.m241308e(-559507843, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupDetailsAndFaresComposeView.2.1.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i18) {
                                        if ((i18 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(-559507843, i18, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1044)");
                                        }
                                        DetailsAndFaresWrapperKt.DetailsAndFaresWrapper(flightsRateDetailsFragment4.getDetailsAndFaresViewModel(), snapshotStateMap2, flightsRateDetailsFragment4.getFlightsLinkLauncherImpl(), null, fareCardPaddingConfig4, null, interfaceC3048a4, (FareCardPaddingConfig.f117529d << 12) | 48, 40);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        root.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupLegDetailsContainer() {
        getBinding().legDetailsContainer.removeAllViews();
        if (!getFlightsRateDetailsViewModel().isOneClickFareUpgradeEnabled()) {
            getBinding().legDetailsContainer.setVisibility(0);
            getBinding().oneClickFareUpgradeCard.setVisibility(8);
            getBinding().refundabilityFareUpgradeCard.setVisibility(8);
            getBinding().splitTicketMessagingCardComposeContainer.setVisibility(8);
            return;
        }
        getBinding().legDetailsContainer.setVisibility(8);
        getBinding().oneClickFareUpgradeCard.setVisibility(0);
        getBinding().splitTicketMessagingCardComposeContainer.setVisibility(0);
        if (getFlightsRateDetailsViewModel().isRefundabilityAsAnAddonEnabled()) {
            return;
        }
        getBinding().refundabilityFareUpgradeCard.setVisibility(8);
    }

    private final void setupPriceDropProtectionCard() {
        C4083c1.m18639a(getFlightsRateDetailsViewModel().getPriceDropProtectionData()).m18669j(getViewLifecycleOwner(), new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.setupPriceDropProtectionCard$lambda$46(this.f52027d, (FlightsInformationResponse.PlacementCard) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPriceDropProtectionCard$lambda$46(final FlightsRateDetailsFragment flightsRateDetailsFragment, final FlightsInformationResponse.PlacementCard placementCard) throws Resources.NotFoundException {
        List<Pair<String, String>> displayAnalytics;
        String dialogId;
        PriceDropProtectionCardMapper priceDropProtectionCardMapper = PriceDropProtectionCardMapper.INSTANCE;
        final PriceDropProtectionToggleCard priceDropProtectionCard$flights_release = priceDropProtectionCardMapper.toPriceDropProtectionCard$flights_release(placementCard);
        if (priceDropProtectionCard$flights_release != null && (dialogId = priceDropProtectionCard$flights_release.getDialogId()) != null) {
            flightsRateDetailsFragment.setPdrpInsurTechDialogView(dialogId);
        }
        com.expedia.flights.pricedrop.view.PriceDropProtectionToggleCard priceDropProtectionToggleCard = flightsRateDetailsFragment.getBinding().priceDropProtectionToggleCard;
        priceDropProtectionToggleCard.setup(flightsRateDetailsFragment.getNamedDrawableFinder(), priceDropProtectionCard$flights_release);
        priceDropProtectionToggleCard.setOnSwitchToggle(new Function1() { // from class: com.expedia.flights.rateDetails.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.setupPriceDropProtectionCard$lambda$46$lambda$39$lambda$33(this.f52081d, placementCard, priceDropProtectionCard$flights_release, ((Boolean) obj).booleanValue());
            }
        });
        priceDropProtectionToggleCard.setOnLearnMoreClicked(new Function0() { // from class: com.expedia.flights.rateDetails.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsFragment.setupPriceDropProtectionCard$lambda$46$lambda$39$lambda$38(priceDropProtectionCard$flights_release, flightsRateDetailsFragment);
            }
        });
        if (priceDropProtectionCard$flights_release != null && (displayAnalytics = priceDropProtectionCard$flights_release.getDisplayAnalytics()) != null) {
            flightsRateDetailsFragment.getRateDetailsTracking().trackPriceDropProtectionImpression(displayAnalytics);
        }
        final PriceDropProtectionMessagingCard messagingCard$flights_release = priceDropProtectionCardMapper.toMessagingCard$flights_release(placementCard);
        if (messagingCard$flights_release != null) {
            String dialogId2 = messagingCard$flights_release.getDialogId();
            if (dialogId2 != null) {
                flightsRateDetailsFragment.setPdrpInsurTechDialogView(dialogId2);
                flightsRateDetailsFragment.getBinding().priceDropProtectionLoyaltyCard.setContent(messagingCard$flights_release, new Function0() { // from class: com.expedia.flights.rateDetails.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsRateDetailsFragment.m43239xf1ac4f68(this.f52058d, priceDropProtectionCard$flights_release);
                    }
                });
            } else {
                flightsRateDetailsFragment.getBinding().priceDropProtectionLoyaltyCard.setContent(messagingCard$flights_release, new Function0() { // from class: com.expedia.flights.rateDetails.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsRateDetailsFragment.setupPriceDropProtectionCard$lambda$46$lambda$45$lambda$44(this.f52061d, messagingCard$flights_release);
                    }
                });
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPriceDropProtectionCard$lambda$46$lambda$39$lambda$33(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsInformationResponse.PlacementCard placementCard, PriceDropProtectionToggleCard priceDropProtectionToggleCard, boolean z14) {
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().updateInsuranceCriteria(z14, placementCard);
        flightsRateDetailsFragment.getFlightsRateDetailsViewModel().setPriceDropProtectionSelected(z14);
        flightsRateDetailsFragment.flightsPdpToggle = Boolean.TRUE;
        flightsRateDetailsFragment.callFlightsRateDetails();
        LayoutInflater layoutInflater = flightsRateDetailsFragment.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        createOneClickFareUpgradeCard$default(flightsRateDetailsFragment, layoutInflater, false, 2, null);
        flightsRateDetailsFragment.refreshCompose();
        if (priceDropProtectionToggleCard != null) {
            flightsRateDetailsFragment.getRateDetailsTracking().trackPriceDropProtectionSwitch(z14, priceDropProtectionToggleCard);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPriceDropProtectionCard$lambda$46$lambda$39$lambda$38(PriceDropProtectionToggleCard priceDropProtectionToggleCard, FlightsRateDetailsFragment flightsRateDetailsFragment) {
        List<Pair<String, String>> learnMoreClickAnalytics;
        if (priceDropProtectionToggleCard == null || priceDropProtectionToggleCard.getDialogId() == null) {
            PriceDropProtectionInfoDialog priceDropProtectionDialog = flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getPriceDropProtectionDialog();
            if (priceDropProtectionDialog != null) {
                FlightsNavigationSource flightsNavigationSource = flightsRateDetailsFragment.navigationSource;
                if (flightsNavigationSource == null) {
                    Intrinsics.m123828w("navigationSource");
                    flightsNavigationSource = null;
                }
                flightsNavigationSource.navigateFromRateDetailsToPdrpInfo(priceDropProtectionDialog);
                if (priceDropProtectionToggleCard != null && (learnMoreClickAnalytics = priceDropProtectionToggleCard.getLearnMoreClickAnalytics()) != null) {
                    flightsRateDetailsFragment.getRateDetailsTracking().trackPriceDropProtectionLearnMoreClick(learnMoreClickAnalytics);
                }
            }
        } else {
            flightsRateDetailsFragment.getInsurtechQueryDialogViewModel().m186884q3();
            List<Pair<String, String>> learnMoreClickAnalytics2 = priceDropProtectionToggleCard.getLearnMoreClickAnalytics();
            if (learnMoreClickAnalytics2 != null) {
                flightsRateDetailsFragment.getRateDetailsTracking().trackPriceDropProtectionLearnMoreClick(learnMoreClickAnalytics2);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setupPriceDropProtectionCard$lambda$46$lambda$45$lambda$43$lambda$42 */
    public static final Unit m43239xf1ac4f68(FlightsRateDetailsFragment flightsRateDetailsFragment, PriceDropProtectionToggleCard priceDropProtectionToggleCard) {
        List<Pair<String, String>> learnMoreClickAnalytics;
        flightsRateDetailsFragment.getInsurtechQueryDialogViewModel().m186884q3();
        if (priceDropProtectionToggleCard != null && (learnMoreClickAnalytics = priceDropProtectionToggleCard.getLearnMoreClickAnalytics()) != null) {
            flightsRateDetailsFragment.getRateDetailsTracking().trackPriceDropProtectionLearnMoreClick(learnMoreClickAnalytics);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPriceDropProtectionCard$lambda$46$lambda$45$lambda$44(FlightsRateDetailsFragment flightsRateDetailsFragment, PriceDropProtectionMessagingCard priceDropProtectionMessagingCard) {
        FlightsRateDetailsHelper flightsRateDetailsHelper = FlightsRateDetailsHelper.INSTANCE;
        FlightsRateDetailsViewModel flightsRateDetailsViewModel = flightsRateDetailsFragment.getFlightsRateDetailsViewModel();
        FlightsNavigationSource flightsNavigationSource = flightsRateDetailsFragment.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsRateDetailsHelper.navigateToPriceDropProtectionDialog(flightsRateDetailsViewModel, flightsNavigationSource, flightsRateDetailsFragment.getRateDetailsTracking(), priceDropProtectionMessagingCard);
        return Unit.f159932a;
    }

    private final void setupSignInSignOutObserver() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C146571(null), 3, null);
    }

    private final void setupToolbar(UDSToolbar toolbar) {
        ToolbarData toolbarTitleAndSubTitle = getFlightsRateDetailsViewModel().getToolbarTitleAndSubTitle();
        String title = toolbarTitleAndSubTitle.getTitle();
        String subtitle = toolbarTitleAndSubTitle.getSubtitle();
        toolbar.setToolbarTitle(title);
        toolbar.setToolbarSubtitle(subtitle);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.rateDetails.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlightsRateDetailsFragment.setupToolbar$lambda$49(this.f52063d, view);
            }
        });
        if (getFlightsRateDetailsViewModel().getShowShare()) {
            getGrowthShareViewModel().getDeepLinkParams().put("journeyContinuationId", getFlightsRateDetailsViewModel().resultJourneyContinuationId());
            GrowthShareButton growthShareButton = this.shareButton;
            if (growthShareButton != null) {
                growthShareButton.removeAllViews();
            }
            View viewInflate = View.inflate(getContext(), C10001R.layout.growth_share_button, null);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.GrowthShareButton");
            GrowthShareButton growthShareButton2 = (GrowthShareButton) viewInflate;
            this.shareButton = growthShareButton2;
            if (growthShareButton2 != null) {
                ShareToolbarExtensionKt.addShareToolbar(toolbar, getFlightsRateDetailsViewModel().getCityName().toString(), getBrandNameSource().getBrandName(), getGrowthShareViewModel(), growthShareButton2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$49(FlightsRateDetailsFragment flightsRateDetailsFragment, View view) {
        flightsRateDetailsFragment.requireActivity().onBackPressed();
    }

    private final void shouldTriggerDUETSurvey() {
        if (isAncillaryViewVisible()) {
            QualtricsSurvey qualtricsSurvey = getQualtricsSurvey();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            qualtricsSurvey.showSurvey(contextRequireContext, FlightsQualtricsConstants.FIS_SURVEY_ID, FlightsQualtricsConstants.FIS_INTERCEPT_ID);
            getBinding().scrollableDetailsContainer.setOnScrollChangeListener((NestedScrollView.InterfaceC3769d) null);
        }
    }

    private final void showShareButton(UDSToolbar toolbar) {
        if (getFlightsRateDetailsViewModel().getShowShare()) {
            getGrowthShareViewModel().updateScreenState(ShareScreenState.FLIGHT_INFO);
            getGrowthShareViewModel().setupSubscribe();
            GrowthShareButton growthShareButton = this.shareButton;
            if (growthShareButton != null) {
                ShareToolbarExtensionKt.attachShareButton(toolbar, getGrowthShareViewModel(), growthShareButton);
            }
        }
    }

    private final void updateOCUWidgets(boolean refreshRAAOComponent) {
        if (getFlightsRateDetailsViewModel().isOneClickFareUpgradeEnabled()) {
            NestedScrollView nestedScrollView = getBinding().scrollableDetailsContainer;
            this.ocuScrollPosition = TuplesKt.m122991a(Integer.valueOf(nestedScrollView.getScrollX()), Integer.valueOf(nestedScrollView.getScrollY()));
            LayoutInflater layoutInflater = getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
            createOneClickFareUpgradeCard(layoutInflater, refreshRAAOComponent);
        }
    }

    public static /* synthetic */ void updateOCUWidgets$default(FlightsRateDetailsFragment flightsRateDetailsFragment, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        flightsRateDetailsFragment.updateOCUWidgets(z14);
    }

    private final void updateRAAOComponent() {
        if (getFlightsRateDetailsViewModel().isRefundabilityAsAnAddonEnabled()) {
            LayoutInflater layoutInflater = getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
            createRAAOComponent(layoutInflater);
        }
    }

    public final void createOneClickFareUpgradeCard(@NotNull LayoutInflater inflater, boolean refreshRAAOComponent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getFlightsRateDetailsViewModel().isMetaDeeplinkResolved()) {
            OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper = getOneClickFareUpgradeDataHelper();
            FlightsOneClickFareUpgradeCardItem flightsOneClickFareUpgradeCardItem = new FlightsOneClickFareUpgradeCardItem(null, oneClickFareUpgradeDataHelper, 1, null);
            View viewInflate = inflater.inflate(C14424R.layout.flights_rate_details_compose_placeholder, (ViewGroup) getBinding().getRoot(), false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper");
            FrameLayout oneClickFareUpgradeCard = getBinding().oneClickFareUpgradeCard;
            Intrinsics.checkNotNullExpressionValue(oneClickFareUpgradeCard, "oneClickFareUpgradeCard");
            inflateOCUComponents(flightsOneClickFareUpgradeCardItem, (ComposeStateRetentionWrapper) viewInflate, oneClickFareUpgradeCard);
            if (refreshRAAOComponent) {
                createRAAOComponent(inflater);
            }
            FlightsSplitTicketBannerCardItem flightsSplitTicketBannerCardItem = new FlightsSplitTicketBannerCardItem(null, oneClickFareUpgradeDataHelper, 1, null);
            View viewInflate2 = inflater.inflate(C14424R.layout.flights_rate_details_compose_placeholder, (ViewGroup) getBinding().getRoot(), false);
            Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper");
            FrameLayout splitTicketMessagingCardComposeContainer = getBinding().splitTicketMessagingCardComposeContainer;
            Intrinsics.checkNotNullExpressionValue(splitTicketMessagingCardComposeContainer, "splitTicketMessagingCardComposeContainer");
            inflateOCUComponents(flightsSplitTicketBannerCardItem, (ComposeStateRetentionWrapper) viewInflate2, splitTicketMessagingCardComposeContainer);
            this.flightsPdpToggle = Boolean.FALSE;
        }
    }

    public final void displayDetailsAndFares(int legNumber, FlightsDetailsAndFaresPresentation upgradeData, int fareScrollIndex, FlightsOneClickFareLastSelectedTokensInput selectedTokensInput) {
        Pair<FlightsDetailsAndFaresPresentation, FlightsOneClickFareLastSelectedTokensInput> detailsAndFarePresentationData = getFlightsRateDetailsViewModel().getDetailsAndFarePresentationData(legNumber);
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentationM122967a = detailsAndFarePresentationData.m122967a();
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInputM122968b = detailsAndFarePresentationData.m122968b();
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = upgradeData == null ? flightsDetailsAndFaresPresentationM122967a : upgradeData;
        if (flightsDetailsAndFaresPresentation != null) {
            DetailsAndFaresViewModel.setPresentationData$default(getDetailsAndFaresViewModel(), flightsDetailsAndFaresPresentation, legNumber, false, fareScrollIndex, selectedTokensInput == null ? flightsOneClickFareLastSelectedTokensInputM122968b : selectedTokensInput, null, false, 96, null);
            C24080m0.f85030a.m70970c(DetailsAndFaresExtensionsKt.getDialogIdString$default(flightsDetailsAndFaresPresentation, false, 1, null), getDialogStateProvider().getDialogState());
        }
    }

    @NotNull
    public final AccessibilityProvider getAccessibilityProvider() {
        AccessibilityProvider accessibilityProvider = this.accessibilityProvider;
        if (accessibilityProvider != null) {
            return accessibilityProvider;
        }
        Intrinsics.m123828w("accessibilityProvider");
        return null;
    }

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        BrandNameSource brandNameSource = this.brandNameSource;
        if (brandNameSource != null) {
            return brandNameSource;
        }
        Intrinsics.m123828w("brandNameSource");
        return null;
    }

    @NotNull
    public final C78332b<BrandPoliciesData> getBrandPoliciesDataSubject() {
        C78332b<BrandPoliciesData> c78332b = this.brandPoliciesDataSubject;
        if (c78332b != null) {
            return c78332b;
        }
        Intrinsics.m123828w("brandPoliciesDataSubject");
        return null;
    }

    @NotNull
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider != null) {
            return buildConfigProvider;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final ChangeFlightManager getChangeFlightManager() {
        ChangeFlightManager changeFlightManager = this.changeFlightManager;
        if (changeFlightManager != null) {
            return changeFlightManager;
        }
        Intrinsics.m123828w("changeFlightManager");
        return null;
    }

    @NotNull
    public final Function1<String, ChromeTabsHelper> getChromeTabsHelper() {
        Function1<String, ChromeTabsHelper> function1 = this.chromeTabsHelper;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.m123828w("chromeTabsHelper");
        return null;
    }

    @NotNull
    public final CustomerNotificationBannerVM getCustomerNotificationBannerVM() {
        CustomerNotificationBannerVM customerNotificationBannerVM = this.customerNotificationBannerVM;
        if (customerNotificationBannerVM != null) {
            return customerNotificationBannerVM;
        }
        Intrinsics.m123828w("customerNotificationBannerVM");
        return null;
    }

    @NotNull
    public final CustomerNotificationTracking getCustomerNotificationTracking() {
        CustomerNotificationTracking customerNotificationTracking = this.customerNotificationTracking;
        if (customerNotificationTracking != null) {
            return customerNotificationTracking;
        }
        Intrinsics.m123828w("customerNotificationTracking");
        return null;
    }

    @NotNull
    public final FlightsDialogStateProvider getDialogStateProvider() {
        FlightsDialogStateProvider flightsDialogStateProvider = this.dialogStateProvider;
        if (flightsDialogStateProvider != null) {
            return flightsDialogStateProvider;
        }
        Intrinsics.m123828w("dialogStateProvider");
        return null;
    }

    @NotNull
    public final FetchResources getFetchResources() {
        FetchResources fetchResources = this.fetchResources;
        if (fetchResources != null) {
            return fetchResources;
        }
        Intrinsics.m123828w("fetchResources");
        return null;
    }

    @NotNull
    public final FlightRateDetailsKeyComponents getFlightRateDetailsKeyComponents() {
        FlightRateDetailsKeyComponents flightRateDetailsKeyComponents = this.flightRateDetailsKeyComponents;
        if (flightRateDetailsKeyComponents != null) {
            return flightRateDetailsKeyComponents;
        }
        Intrinsics.m123828w("flightRateDetailsKeyComponents");
        return null;
    }

    @NotNull
    public final C78332b<List<FlightsPlacard>> getFlightsBannerSubject() {
        C78332b<List<FlightsPlacard>> c78332b = this.flightsBannerSubject;
        if (c78332b != null) {
            return c78332b;
        }
        Intrinsics.m123828w("flightsBannerSubject");
        return null;
    }

    @NotNull
    public final InterfaceC24057e1 getFlightsLinkLauncherImpl() {
        InterfaceC24057e1 interfaceC24057e1 = this.flightsLinkLauncherImpl;
        if (interfaceC24057e1 != null) {
            return interfaceC24057e1;
        }
        Intrinsics.m123828w("flightsLinkLauncherImpl");
        return null;
    }

    @NotNull
    public final FlightsNavigationSourceProviderFactory getFlightsNavigationSourceProviderFactory() {
        FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory = this.flightsNavigationSourceProviderFactory;
        if (flightsNavigationSourceProviderFactory != null) {
            return flightsNavigationSourceProviderFactory;
        }
        Intrinsics.m123828w("flightsNavigationSourceProviderFactory");
        return null;
    }

    @NotNull
    public final FlightsRateDetailsBottomPriceSummaryManager getFlightsRateDetailsBottomPriceSummaryManager() {
        FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager = this.flightsRateDetailsBottomPriceSummaryManager;
        if (flightsRateDetailsBottomPriceSummaryManager != null) {
            return flightsRateDetailsBottomPriceSummaryManager;
        }
        Intrinsics.m123828w("flightsRateDetailsBottomPriceSummaryManager");
        return null;
    }

    @NotNull
    public final C78332b<FlightsPlacard> getFreeCancellationCardSubject() {
        C78332b<FlightsPlacard> c78332b = this.freeCancellationCardSubject;
        if (c78332b != null) {
            return c78332b;
        }
        Intrinsics.m123828w("freeCancellationCardSubject");
        return null;
    }

    @NotNull
    public final GrowthShareViewModel getGrowthShareViewModel() {
        GrowthShareViewModel growthShareViewModel = this.growthShareViewModel;
        if (growthShareViewModel != null) {
            return growthShareViewModel;
        }
        Intrinsics.m123828w("growthShareViewModel");
        return null;
    }

    @NotNull
    public final FlightsMessagingCardTracking getMessagingCardTracking() {
        FlightsMessagingCardTracking flightsMessagingCardTracking = this.messagingCardTracking;
        if (flightsMessagingCardTracking != null) {
            return flightsMessagingCardTracking;
        }
        Intrinsics.m123828w("messagingCardTracking");
        return null;
    }

    @NotNull
    public final FlightsRateDetailsMessagingCardsVM getMessagingCardsVM() {
        FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM = this.messagingCardsVM;
        if (flightsRateDetailsMessagingCardsVM != null) {
            return flightsRateDetailsMessagingCardsVM;
        }
        Intrinsics.m123828w("messagingCardsVM");
        return null;
    }

    @NotNull
    public final NamedDrawableFinder getNamedDrawableFinder() {
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        if (namedDrawableFinder != null) {
            return namedDrawableFinder;
        }
        Intrinsics.m123828w("namedDrawableFinder");
        return null;
    }

    @NotNull
    public final UISPrimeData.PageIdentity getPageIdentity() {
        UISPrimeData.PageIdentity pageIdentity = this.pageIdentity;
        if (pageIdentity != null) {
            return pageIdentity;
        }
        Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
        return null;
    }

    @NotNull
    public final PageUsableData getPageUsableData() {
        PageUsableData pageUsableData = this.pageUsableData;
        if (pageUsableData != null) {
            return pageUsableData;
        }
        Intrinsics.m123828w("pageUsableData");
        return null;
    }

    @NotNull
    public final QualtricsSurvey getQualtricsSurvey() {
        QualtricsSurvey qualtricsSurvey = this.qualtricsSurvey;
        if (qualtricsSurvey != null) {
            return qualtricsSurvey;
        }
        Intrinsics.m123828w("qualtricsSurvey");
        return null;
    }

    @NotNull
    public final FlightsRateDetailsTracking getRateDetailsTracking() {
        FlightsRateDetailsTracking flightsRateDetailsTracking = this.rateDetailsTracking;
        if (flightsRateDetailsTracking != null) {
            return flightsRateDetailsTracking;
        }
        Intrinsics.m123828w("rateDetailsTracking");
        return null;
    }

    public final RemoteLogger getRemoteLogger() {
        return this.remoteLogger;
    }

    @NotNull
    public final InterfaceC72640c0 getRumTrackerProvider() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        if (interfaceC72640c0 != null) {
            return interfaceC72640c0;
        }
        Intrinsics.m123828w("rumTrackerProvider");
        return null;
    }

    public final boolean getShouldShowErrorForOCUFailure() {
        return this.shouldShowErrorForOCUFailure;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final C78332b<Pair<String, String>> getSplitTicketMessagingCardDataSubject() {
        C78332b<Pair<String, String>> c78332b = this.splitTicketMessagingCardDataSubject;
        if (c78332b != null) {
            return c78332b;
        }
        Intrinsics.m123828w("splitTicketMessagingCardDataSubject");
        return null;
    }

    @NotNull
    public final FlightRateDetailsStepIndicatorTracking getStepIndicatorTracking() {
        FlightRateDetailsStepIndicatorTracking flightRateDetailsStepIndicatorTracking = this.stepIndicatorTracking;
        if (flightRateDetailsStepIndicatorTracking != null) {
            return flightRateDetailsStepIndicatorTracking;
        }
        Intrinsics.m123828w("stepIndicatorTracking");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final UDSDialogHelper getUdsDialogHelper() {
        UDSDialogHelper uDSDialogHelper = this.udsDialogHelper;
        if (uDSDialogHelper != null) {
            return uDSDialogHelper;
        }
        Intrinsics.m123828w("udsDialogHelper");
        return null;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        UserLoginStateChangeListener userLoginStateChangeListener = this.userLoginStateChangeListener;
        if (userLoginStateChangeListener != null) {
            return userLoginStateChangeListener;
        }
        Intrinsics.m123828w("userLoginStateChangeListener");
        return null;
    }

    @NotNull
    public final UserState getUserState() {
        UserState userState = this.userState;
        if (userState != null) {
            return userState;
        }
        Intrinsics.m123828w("userState");
        return null;
    }

    @NotNull
    public final FlightViewModelFactory getViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.viewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FlightsNavigationSource flightsNavSourceProvider = getFlightsNavigationSourceProviderFactory().getFlightsNavSourceProvider(context);
        this.navigationSource = flightsNavSourceProvider;
        FlightsNavigationSource flightsNavigationSource = null;
        if (flightsNavSourceProvider == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavSourceProvider = null;
        }
        flightsNavSourceProvider.setFragmentArguments(getArguments());
        DetailsAndFaresRateDetailsVM detailsAndFaresViewModel = getDetailsAndFaresViewModel();
        FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
        if (flightsNavigationSource2 == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource2 = null;
        }
        detailsAndFaresViewModel.setNavigationSource(flightsNavigationSource2);
        FlightsRateDetailsViewModel flightsRateDetailsViewModel = getFlightsRateDetailsViewModel();
        FlightsNavigationSource flightsNavigationSource3 = this.navigationSource;
        if (flightsNavigationSource3 == null) {
            Intrinsics.m123828w("navigationSource");
        } else {
            flightsNavigationSource = flightsNavigationSource3;
        }
        flightsRateDetailsViewModel.setNavigationSource(flightsNavigationSource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        if (!this.searchParamsHandled) {
            return true;
        }
        getFlightsRateDetailsViewModel().resetPdrpOnBackPress();
        getFlightsRateDetailsViewModel().updateStepIndicatorJCIDOnBackPress();
        getBinding().bannerContainer.disposeSubscriptions();
        getBinding().messagingCardContainer.disposeSubscriptions();
        getBinding().freeCancellationMessagingCard.disposeSubscriptions();
        getBinding().customerNotificationBanner.disposeSubscriptions();
        getBinding().splitTicketMessagingCard.disposeSubscriptions();
        getBinding().brandPoliciesWidget.disposeSubscriptions();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.trackPageUsableData) {
            getFlightsRateDetailsViewModel().markPageLoadStarted();
            PageUsableData.markPageLoadStarted$default(getPageUsableData(), 0L, 1, null);
            InterfaceC72640c0 rumTrackerProvider = getRumTrackerProvider();
            ScreenId screenId = ScreenId.FLIGHTS_INFOSITE;
            rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), getFlightRateDetailsKeyComponents().flightRateDetailsComponentIds(), null, 8, null));
        }
        getStepIndicatorTracking().setPageIdentity(getPageIdentity());
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(Codes.SEARCH_PARAMS) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(Codes.RATE_DETAIL_META_PARAMS) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(Codes.SEARCH_META_PARAMS) : null;
        if (!getFlightsRateDetailsViewModel().isFISDeeplinkDirectLaunchEnabled() || this.searchParamsHandled || string == null) {
            this.searchParamsHandled = true;
            callFlightsRateDetails();
        } else {
            getFlightsRateDetailsViewModel().setSearchParams(string, string2, string3);
            getFlightsRateDetailsViewModel().getOnDeeplinkResolved().m18669j(this, new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlightsRateDetailsFragment.onCreate$lambda$3(this.f52142d, (Boolean) obj);
                }
            }));
        }
        C4041x.m18523c(this, FlightsConstants.FLIGHTS_RATE_DETAILS_KEY, new Function2() { // from class: com.expedia.flights.rateDetails.v
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsRateDetailsFragment.onCreate$lambda$4(this.f52143d, (String) obj, (Bundle) obj2);
            }
        });
        C4041x.m18523c(this, FlightsConstants.FLIGHTS_ANCILLARY_BOOKING_RESULT, new Function2() { // from class: com.expedia.flights.rateDetails.x
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsRateDetailsFragment.onCreate$lambda$5(this.f52146d, (String) obj, (Bundle) obj2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C10637Ui.setFullScreen(getContext(), false);
        if (this._binding == null) {
            this._binding = FlightsRateDetailsFragmentBinding.inflate(inflater, container, false);
            initWhenDeeplinkCompletes(new Function0() { // from class: com.expedia.flights.rateDetails.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FlightsRateDetailsFragment.onCreateView$lambda$10(this.f52057d);
                }
            });
            createInsurtechShopping(inflater);
        } else {
            getBinding().messagingCardContainer.refreshCompose();
            refreshCompose();
            this.refreshSnackBarView = true;
        }
        observeAncillaryData();
        observeAncillaryDialogData();
        setupPriceDropProtectionCard();
        setupDetailsAndFaresComposeView();
        observeUpgradeFareSelectedFlow();
        getFlightsRateDetailsViewModel().getShowRateDetailProgress().m18669j(getViewLifecycleOwner(), new FlightsRateDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.flights.rateDetails.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsRateDetailsFragment.onCreateView$lambda$11(this.f52060d, (Boolean) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C146513(inflater, null), 3, null);
        InterfaceC83962c interfaceC83962cSubscribe = getFlightsRateDetailsViewModel().getFlightsRateDetailsResponseReceived().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.onCreateView.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) throws JSONException, Resources.NotFoundException {
                FlightsRateDetailsFragment.this.getRateDetailsTracking().setBrandPolicies(FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().getBrandPoliciesTrackingData());
                FlightsRateDetailsFragment.this.getBinding().changeFeeBannerLoading.getRoot().setVisibility(8);
                FlightsRateDetailsFragment.this.getBinding().headerHolder.setData(String.valueOf(FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().getHeader()));
                if (!FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().getStepIndicatorSteps().isEmpty()) {
                    FlightsRateDetailsFragment.this.getBinding().headerHolder.setVisibility(8);
                    FlightsRateDetailsFragment.this.getBinding().stepIndicatorWidget.setVisibility(0);
                    StepIndicatorWidget stepIndicatorWidget = FlightsRateDetailsFragment.this.getBinding().stepIndicatorWidget;
                    List<InterfaceViewOnClickListenerC59475d> stepIndicatorSteps = FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().getStepIndicatorSteps();
                    int dimensionPixelSize = FlightsRateDetailsFragment.this.getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x);
                    int dimensionPixelSize2 = FlightsRateDetailsFragment.this.getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x);
                    final FlightsRateDetailsFragment flightsRateDetailsFragment = FlightsRateDetailsFragment.this;
                    stepIndicatorWidget.setStepIndicatorWidgetVM(new C53689h(stepIndicatorSteps, dimensionPixelSize, dimensionPixelSize2, new InterfaceC53684c() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.onCreateView.4.1
                        @Override // n43.InterfaceC53684c
                        public void onStepIndicatorItemClick(int legNumber) {
                            FlightsRateDetailsFragment flightsRateDetailsFragment2 = flightsRateDetailsFragment;
                            flightsRateDetailsFragment2.onStepIndicatorClick(legNumber, flightsRateDetailsFragment2.getFlightsRateDetailsViewModel().getObid());
                        }
                    }, null, 16, null));
                }
                FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().markKeyComponentsLoaded(EnumC7468c.f38597j, true);
                FlightsRateDetailsFragment flightsRateDetailsFragment2 = FlightsRateDetailsFragment.this;
                flightsRateDetailsFragment2.markTotalPageLoadTime(flightsRateDetailsFragment2.getFlightsRateDetailsViewModel().getSupplyOverhead());
                FlightsRateDetailsFragment.this.covidWidgetSetup();
                if (TnLEvaluator.DefaultImpls.isVariant$default(FlightsRateDetailsFragment.this.getTnLEvaluator(), TnLMVTValue.INFOSITE_FLIGHTS_DUET_INTEGRATION, false, 2, null)) {
                    FlightsRateDetailsFragment.this.getBinding().scrollableDetailsContainer.setOnScrollChangeListener(FlightsRateDetailsFragment.this.scrollListener);
                    FlightsRateDetailsFragment.this.addQualtricsProperties();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getFlightsRateDetailsViewModel().getFlightPriceSummarySubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.onCreateView.5
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightsPriceSummary flightsPriceSummary) throws JSONException {
                FlightsRateDetailsFragment.this.getRateDetailsTracking().setPriceSummary(flightsPriceSummary);
                FlightsRateDetailsFragment.this.getFlightsRateDetailsBottomPriceSummaryManager().getAndUpdatePrice(flightsPriceSummary);
                FlightsRateDetailsFragment.this.getFlightsRateDetailsViewModel().markKeyComponentsLoaded(EnumC7468c.f38594g, true);
                FlightsRateDetailsFragment flightsRateDetailsFragment = FlightsRateDetailsFragment.this;
                flightsRateDetailsFragment.markTotalPageLoadTime(flightsRateDetailsFragment.getFlightsRateDetailsViewModel().getSupplyOverhead());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getFlightsRateDetailsViewModel().getCompositeDisposable());
        setPriceSummaryDialogView();
        setupSignInSignOutObserver();
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.compositeDisposable.dispose();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().toolbar.setNavIconContentDescription(getFlightsRateDetailsViewModel().getRateDetailsOpenedAccessibilityString());
        final ViewType lastItemFocused = getFlightsRateDetailsViewModel().getAccessibilityProvider().getLastItemFocused();
        if (lastItemFocused instanceof ViewType.ListItem) {
            getBinding().getRoot().post(new Runnable() { // from class: com.expedia.flights.rateDetails.c0
                @Override // java.lang.Runnable
                public final void run() {
                    FlightsRateDetailsFragment.onViewCreated$lambda$47(lastItemFocused, this);
                }
            });
        } else if (lastItemFocused instanceof ViewType.Widget) {
            getBinding().getRoot().post(new Runnable() { // from class: com.expedia.flights.rateDetails.d0
                @Override // java.lang.Runnable
                public final void run() {
                    FlightsRateDetailsFragment.onViewCreated$lambda$48(this.f52053d, lastItemFocused);
                }
            });
        } else {
            getBinding().toolbar.getToolbarNavIcon().sendAccessibilityEvent(8);
        }
        UDSToolbar toolbar = getBinding().toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        showShareButton(toolbar);
    }

    public final void openBagSelectionPage(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails) {
        Intrinsics.checkNotNullParameter(ancillaryDetails, "ancillaryDetails");
        j31 j31VarM122988d = this.baggagePopUp.m122988d();
        Boolean bool = Boolean.FALSE;
        Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> triple = new Triple<>(j31VarM122988d, bool, this.baggagePopUp.m122990f());
        this.baggagePopUp = triple;
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = triple.m122990f();
        if (snapshotStateMapM122990f != null) {
            snapshotStateMapM122990f.put("BAGS_POPUP_ON_CHECKOUT", bool);
        }
        getFlightsRateDetailsViewModel().setAncillaryDetails(ancillaryDetails, FlightsConstants.FlightsAncillaryType.BAG);
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromRateDetailsToBagSelection();
    }

    public final void openFareChoicePage(int legNumber) {
        displayDetailsAndFares$default(this, legNumber, null, 0, null, 14, null);
    }

    public final void openSeatSelectionPage(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails) {
        Intrinsics.checkNotNullParameter(ancillaryDetails, "ancillaryDetails");
        j31 j31VarM122988d = this.seatsPopUp.m122988d();
        Boolean bool = Boolean.FALSE;
        Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> triple = new Triple<>(j31VarM122988d, bool, this.seatsPopUp.m122990f());
        this.seatsPopUp = triple;
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = triple.m122990f();
        if (snapshotStateMapM122990f != null) {
            snapshotStateMapM122990f.put("SEATS_POPUP_ON_CHECKOUT", bool);
        }
        getFlightsRateDetailsViewModel().setAncillaryDetails(ancillaryDetails, FlightsConstants.FlightsAncillaryType.SEAT);
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromRateDetailsToSeatMap();
    }

    public final void setAccessibilityProvider(@NotNull AccessibilityProvider accessibilityProvider) {
        Intrinsics.checkNotNullParameter(accessibilityProvider, "<set-?>");
        this.accessibilityProvider = accessibilityProvider;
    }

    public final void setBrandNameSource(@NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(brandNameSource, "<set-?>");
        this.brandNameSource = brandNameSource;
    }

    public final void setBrandPoliciesDataSubject(@NotNull C78332b<BrandPoliciesData> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.brandPoliciesDataSubject = c78332b;
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setChangeFlightManager(@NotNull ChangeFlightManager changeFlightManager) {
        Intrinsics.checkNotNullParameter(changeFlightManager, "<set-?>");
        this.changeFlightManager = changeFlightManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setChromeTabsHelper(@NotNull Function1<? super String, ChromeTabsHelper> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.chromeTabsHelper = function1;
    }

    public final void setCustomerNotificationBannerVM(@NotNull CustomerNotificationBannerVM customerNotificationBannerVM) {
        Intrinsics.checkNotNullParameter(customerNotificationBannerVM, "<set-?>");
        this.customerNotificationBannerVM = customerNotificationBannerVM;
    }

    public final void setCustomerNotificationTracking(@NotNull CustomerNotificationTracking customerNotificationTracking) {
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "<set-?>");
        this.customerNotificationTracking = customerNotificationTracking;
    }

    public final void setDialogStateProvider(@NotNull FlightsDialogStateProvider flightsDialogStateProvider) {
        Intrinsics.checkNotNullParameter(flightsDialogStateProvider, "<set-?>");
        this.dialogStateProvider = flightsDialogStateProvider;
    }

    public final void setFetchResources(@NotNull FetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(fetchResources, "<set-?>");
        this.fetchResources = fetchResources;
    }

    public final void setFlightRateDetailsKeyComponents(@NotNull FlightRateDetailsKeyComponents flightRateDetailsKeyComponents) {
        Intrinsics.checkNotNullParameter(flightRateDetailsKeyComponents, "<set-?>");
        this.flightRateDetailsKeyComponents = flightRateDetailsKeyComponents;
    }

    public final void setFlightsBannerSubject(@NotNull C78332b<List<FlightsPlacard>> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.flightsBannerSubject = c78332b;
    }

    public final void setFlightsLinkLauncherImpl(@NotNull InterfaceC24057e1 interfaceC24057e1) {
        Intrinsics.checkNotNullParameter(interfaceC24057e1, "<set-?>");
        this.flightsLinkLauncherImpl = interfaceC24057e1;
    }

    public final void setFlightsNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
        this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public final void setFlightsRateDetailsBottomPriceSummaryManager(@NotNull FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsBottomPriceSummaryManager, "<set-?>");
        this.flightsRateDetailsBottomPriceSummaryManager = flightsRateDetailsBottomPriceSummaryManager;
    }

    public final void setFreeCancellationCardSubject(@NotNull C78332b<FlightsPlacard> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.freeCancellationCardSubject = c78332b;
    }

    public final void setGrowthShareViewModel(@NotNull GrowthShareViewModel growthShareViewModel) {
        Intrinsics.checkNotNullParameter(growthShareViewModel, "<set-?>");
        this.growthShareViewModel = growthShareViewModel;
    }

    public final void setMessagingCardTracking(@NotNull FlightsMessagingCardTracking flightsMessagingCardTracking) {
        Intrinsics.checkNotNullParameter(flightsMessagingCardTracking, "<set-?>");
        this.messagingCardTracking = flightsMessagingCardTracking;
    }

    public final void setMessagingCardsVM(@NotNull FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsMessagingCardsVM, "<set-?>");
        this.messagingCardsVM = flightsRateDetailsMessagingCardsVM;
    }

    public final void setNamedDrawableFinder(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "<set-?>");
        this.namedDrawableFinder = namedDrawableFinder;
    }

    public final void setPageIdentity(@NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(pageIdentity, "<set-?>");
        this.pageIdentity = pageIdentity;
    }

    public final void setPageUsableData(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "<set-?>");
        this.pageUsableData = pageUsableData;
    }

    public final void setQualtricsSurvey(@NotNull QualtricsSurvey qualtricsSurvey) {
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
        this.qualtricsSurvey = qualtricsSurvey;
    }

    public final void setRateDetailsTracking(@NotNull FlightsRateDetailsTracking flightsRateDetailsTracking) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsTracking, "<set-?>");
        this.rateDetailsTracking = flightsRateDetailsTracking;
    }

    public final void setRemoteLogger(RemoteLogger remoteLogger) {
        this.remoteLogger = remoteLogger;
    }

    public final void setRumTrackerProvider(@NotNull InterfaceC72640c0 interfaceC72640c0) {
        Intrinsics.checkNotNullParameter(interfaceC72640c0, "<set-?>");
        this.rumTrackerProvider = interfaceC72640c0;
    }

    public final void setShouldShowErrorForOCUFailure(boolean z14) {
        this.shouldShowErrorForOCUFailure = z14;
    }

    public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
        this.signInLauncher = signInLauncher;
    }

    public final void setSplitTicketMessagingCardDataSubject(@NotNull C78332b<Pair<String, String>> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.splitTicketMessagingCardDataSubject = c78332b;
    }

    public final void setStepIndicatorTracking(@NotNull FlightRateDetailsStepIndicatorTracking flightRateDetailsStepIndicatorTracking) {
        Intrinsics.checkNotNullParameter(flightRateDetailsStepIndicatorTracking, "<set-?>");
        this.stepIndicatorTracking = flightRateDetailsStepIndicatorTracking;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setUdsDialogHelper(@NotNull UDSDialogHelper uDSDialogHelper) {
        Intrinsics.checkNotNullParameter(uDSDialogHelper, "<set-?>");
        this.udsDialogHelper = uDSDialogHelper;
    }

    public final void setUserLoginStateChangeListener(@NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "<set-?>");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.viewModelFactory = flightViewModelFactory;
    }

    public final void showFISToast(@NotNull final FlightsToastData actionToast) {
        Intrinsics.checkNotNullParameter(actionToast, "actionToast");
        FlightsRateDetailsFragmentBinding flightsRateDetailsFragmentBinding = this._binding;
        ComposeView composeView = flightsRateDetailsFragmentBinding != null ? flightsRateDetailsFragmentBinding.snackbarView : null;
        if (this.refreshSnackBarView) {
            if (composeView != null) {
                composeView.disposeComposition();
            }
            this.refreshSnackBarView = false;
        }
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-568222681, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.showFISToast.1

                /* compiled from: FlightsRateDetailsFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.flights.rateDetails.FlightsRateDetailsFragment$showFISToast$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ FlightsToastData $actionToast;

                    public AnonymousClass1(FlightsToastData flightsToastData) {
                        this.$actionToast = flightsToastData;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        C84086k.m264625d(interfaceC84103o0, null, null, new FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1(c2749h3, message, null), 3, null);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(2058590931, i14, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.showFISToast.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1299)");
                        }
                        final C2749h3 c2749h3 = new C2749h3();
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O == companion.m12453a()) {
                            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                            interfaceC3048a.mo12187I(c53498u);
                            objMo12199O = c53498u;
                        }
                        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                        interfaceC3048a.mo12271u(-1641541201);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(c2749h3);
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.flights.rateDetails.l0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FlightsRateDetailsFragment.C146581.AnonymousClass1.invoke$lambda$1$lambda$0(coroutineScope, c2749h3, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        Function1 function1 = (Function1) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        C21575f.m63405d(null, C76975c.m241308e(734753439, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.FlightsRateDetailsFragment.showFISToast.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(734753439, i15, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.showFISToast.<anonymous>.<anonymous>.<anonymous> (FlightsRateDetailsFragment.kt:1307)");
                                }
                                C18467w0.m46480b(null, c2749h3, EnumC68193r.f272842d, interfaceC3048a2, 384, 1);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 48, 1);
                        if (this.$actionToast.getText().length() > 0) {
                            function1.invoke(this.$actionToast.getText());
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-568222681, i14, -1, "com.expedia.flights.rateDetails.FlightsRateDetailsFragment.showFISToast.<anonymous> (FlightsRateDetailsFragment.kt:1298)");
                    }
                    C2840y1.m11355a(null, null, null, C76975c.m241308e(2058590931, true, new AnonymousClass1(actionToast), interfaceC3048a, 54), interfaceC3048a, 3072, 7);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    public static /* synthetic */ void getBrandPoliciesDataSubject$annotations() {
    }

    @JvmSuppressWildcards
    public static /* synthetic */ void getChromeTabsHelper$annotations() {
    }

    public static /* synthetic */ void getFlightsBannerSubject$annotations() {
    }

    public static /* synthetic */ void getFreeCancellationCardSubject$annotations() {
    }

    public static /* synthetic */ void getGrowthShareViewModel$annotations() {
    }

    public static /* synthetic */ void getPageIdentity$annotations() {
    }

    public static /* synthetic */ void getShouldShowErrorForOCUFailure$annotations() {
    }

    public static /* synthetic */ void getSplitTicketMessagingCardDataSubject$annotations() {
    }
}
