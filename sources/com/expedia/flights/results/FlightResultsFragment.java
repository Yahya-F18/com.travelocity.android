package com.expedia.flights.results;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2840y1;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.C4808g;
import androidx.view.AbstractC4088e0;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bq1.C6871q;
import bq1.EnumC6872r;
import bq1.FooterLoaderData;
import c32.EnumC7468c;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.error.ErrorFragment;
import com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.SocialShareButtonComponentKt;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.C14424R;
import com.expedia.flights.data.FlightsBRLResultState;
import com.expedia.flights.databinding.ResultsFragmentOnLoadingBinding;
import com.expedia.flights.databinding.ResultsFragmentOnLoadingV2Binding;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.error.FlightsErrorFragmentViewModel;
import com.expedia.flights.fdo.domain.FlightsDetailSearchParams;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.flights.rateDetails.JourneyDetails;
import com.expedia.flights.results.FlightResultsFragment;
import com.expedia.flights.results.common.ExpandoListingFlowData;
import com.expedia.flights.results.common.ListingActionFlowData;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.common.ListingClickedFlowData;
import com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM;
import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchV2CardState;
import com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchFragment;
import com.expedia.flights.results.flexSearch.presentation.viewmodel.FlightsFlexSearchV2ViewModel;
import com.expedia.flights.results.navigation.NavigationEvent;
import com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsToggleViewModelImpl;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel;
import com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModelImpl;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapter;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager;
import com.expedia.flights.results.recyclerView.FlightsResultsDividerItemDecoration;
import com.expedia.flights.results.recyclerView.dataModels.FlightsBargainFareListingViewHolderData;
import com.expedia.flights.results.recyclerView.dataModels.FlightsStandardFareListingViewHolderData;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expedia.flights.results.sponsoredContent.SponsoredContentActionHandlerKt;
import com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding;
import com.expedia.flights.results.viewbinding.wrappers.ResultsFragmentOnLoadingWrapperBinding;
import com.expedia.flights.results.viewbinding.wrappers.ResultsFragmentOnLoadingWrapperBindingV2;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.FlightsSearchHandlerState;
import com.expedia.flights.search.LoadedComplete;
import com.expedia.flights.search.params.FlightSCIndexMapper;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.search.params.FlightsSearchResult;
import com.expedia.flights.search.params.SlicesHolder;
import com.expedia.flights.share.ShareToolbarExtensionKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.FlightsResultsViewTypes;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.ViewType;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.navigation.LegNumberExtensionKt;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.flights.sortAndFilter.presentation.FlightsUniversalSortAndFilterViewModel;
import com.expedia.flights.sortAndFilter.sharedui.FlightsSortAndFilterSharedUIManager;
import com.expedia.flights.survey.FlightsQualtricsConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.Optional;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.material.snackbar.Snackbar;
import db3.C21575f;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import ge.EgdsHeading;
import ge.EgdsTextWrapper;
import h52.FareCardPaddingConfig;
import hz2.C33416e;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import j62.NearbyAirportsCardData;
import java.util.Iterator;
import java.util.List;
import js2.AbstractC37958f;
import k23.C38631d;
import k62.NearbyAirportsSheetData;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l32.C42949l;
import l32.Date;
import ll2.PriceInsightsEGDSToastData;
import m32.FlightsDepartureDate;
import ma.C46469e;
import md0.SponsoredContentContextInput;
import md0.ak2;
import md0.um0;
import md0.xx1;
import nr2.C55921b;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import p172d8.C21335b;
import p415lq.FlightsAnalytics;
import p415lq.FlightsJourneyDetailsInformation;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.StepIndicatorData;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p714wr.FlightsBargainFareOffer;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsJourneyWithDetails;
import p714wr.FlightsStandardOffer;
import p749xq.PackagesNearbyAirportsQuery;
import p760y0.SnapshotStateMap;
import qz0.EnumC63456e;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import rz2.C66903q;
import sb3.EnumC68193r;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InterfaceC72640c0;
import tv2.C74243i0;
import tz2.C74592x;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78332b;
import xb3.EnumC82438h;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yr2.InterstitialAdVariants;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: FlightResultsFragment.kt */
@Metadata(m122959d1 = {"\u0000â\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f*\u0002Û\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J7\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010 \u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010 \u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0005J\u001f\u00106\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0011H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0011H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010\u0005J\u0017\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010;J\u0017\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0005J\u000f\u0010J\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010\u0005J\u0017\u0010L\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020NH\u0003¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\u00062\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010\u0005J\u000f\u0010V\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010W\u001a\u00020\u0006H\u0002¢\u0006\u0004\bW\u0010\u0005J\u000f\u0010X\u001a\u00020\u0006H\u0002¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010Y\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010\u0005J\u000f\u0010Z\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\b[\u00109J\u000f\u0010\\\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010\u0005J\u000f\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b]\u0010\u0005J\u000f\u0010^\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u0010\u0005J\u000f\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\b_\u0010\u0005J\u000f\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010\u0005J\u0019\u0010b\u001a\u00020\u00062\b\u0010a\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010e\u001a\u00020\u0011H\u0002¢\u0006\u0004\be\u00109J\u000f\u0010f\u001a\u00020\u0011H\u0002¢\u0006\u0004\bf\u00109J\u000f\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bg\u00109J\u000f\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bh\u0010\u0005J\u000f\u0010i\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u00109J\u000f\u0010j\u001a\u00020\u0006H\u0002¢\u0006\u0004\bj\u0010\u0005J\u000f\u0010k\u001a\u00020\u0006H\u0002¢\u0006\u0004\bk\u0010\u0005J\u000f\u0010l\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u0010\u0005J\u000f\u0010m\u001a\u00020\u0006H\u0002¢\u0006\u0004\bm\u0010\u0005JE\u0010u\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00112\u0010\b\u0002\u0010r\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p2\b\b\u0002\u0010t\u001a\u00020s2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bu\u0010vJ9\u0010w\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00112\u0010\b\u0002\u0010r\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\bw\u0010xJ9\u0010z\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00112\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p2\b\u0010y\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\u0006H\u0002¢\u0006\u0004\b|\u0010\u0005J\u0019\u0010}\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b}\u0010~J \u0010\u007f\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020s2\u0006\u0010\u0010\u001a\u00020\u0014H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0083\u0001\u0010\u0005J\u0011\u0010\u0084\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0005J\u0011\u0010\u0085\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0005J\u001e\u0010\u0088\u0001\u001a\u00020\u00062\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008c\u0001\u001a\u00020\u00062\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0005J5\u0010\u0094\u0001\u001a\u00030\u0093\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001c\u0010\u0098\u0001\u001a\u00020\u00062\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u0005J\u0011\u0010\u009b\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u009b\u0001\u00109J\u0011\u0010\u009c\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u0005J\u0011\u0010\u009d\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0005J(\u0010\u009f\u0001\u001a\u00020\u00062\b\u0010\u009e\u0001\u001a\u00030\u0093\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b¡\u0001\u0010\u0005J\u000f\u0010¢\u0001\u001a\u00020\u0006¢\u0006\u0005\b¢\u0001\u0010\u0005J\u0012\u0010£\u0001\u001a\u00020\u0006H\u0007¢\u0006\u0006\b£\u0001\u0010¤\u0001J)\u0010¨\u0001\u001a\u00020\u00062\b\u0010¦\u0001\u001a\u00030¥\u00012\u000b\b\u0002\u0010§\u0001\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001c\u0010¬\u0001\u001a\u00020\u00062\b\u0010«\u0001\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001c\u0010°\u0001\u001a\u00020\u00062\b\u0010¯\u0001\u001a\u00030®\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0011\u0010²\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b²\u0001\u0010\u0005J\u0014\u0010³\u0001\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001c\u0010·\u0001\u001a\u00020\u00062\b\u0010¶\u0001\u001a\u00030µ\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J(\u0010·\u0001\u001a\u00020\u00062\b\u0010¶\u0001\u001a\u00030¹\u00012\n\u0010º\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010»\u0001J\u001b\u0010½\u0001\u001a\u00020\u00062\u0007\u0010¼\u0001\u001a\u00020sH\u0007¢\u0006\u0006\b½\u0001\u0010¾\u0001R*\u0010À\u0001\u001a\u00030¿\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R*\u0010Ç\u0001\u001a\u00030Æ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R*\u0010Î\u0001\u001a\u00030Í\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R*\u0010Õ\u0001\u001a\u00030Ô\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R*\u0010Ü\u0001\u001a\u00030Û\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R*\u0010ã\u0001\u001a\u00030â\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R*\u0010ê\u0001\u001a\u00030é\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R*\u0010ñ\u0001\u001a\u00030ð\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R*\u0010ø\u0001\u001a\u00030÷\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R*\u0010ÿ\u0001\u001a\u00030þ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÿ\u0001\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R*\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R*\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0002\u0010\u008e\u0002\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002\"\u0006\b\u0091\u0002\u0010\u0092\u0002R*\u0010\u0094\u0002\u001a\u00030\u0093\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0094\u0002\u0010\u0095\u0002\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002\"\u0006\b\u0098\u0002\u0010\u0099\u0002R*\u0010\u009b\u0002\u001a\u00030\u009a\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0002\u0010\u009c\u0002\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002\"\u0006\b\u009f\u0002\u0010 \u0002R1\u0010¢\u0002\u001a\u00030¡\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b¢\u0002\u0010£\u0002\u0012\u0005\b¨\u0002\u0010\u0005\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R1\u0010ª\u0002\u001a\u00030©\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bª\u0002\u0010«\u0002\u0012\u0005\b°\u0002\u0010\u0005\u001a\u0006\b¬\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010¯\u0002R*\u0010²\u0002\u001a\u00030±\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b²\u0002\u0010³\u0002\u001a\u0006\b´\u0002\u0010µ\u0002\"\u0006\b¶\u0002\u0010·\u0002R*\u0010¹\u0002\u001a\u00030¸\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¹\u0002\u0010º\u0002\u001a\u0006\b»\u0002\u0010¼\u0002\"\u0006\b½\u0002\u0010¾\u0002R*\u0010À\u0002\u001a\u00030¿\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010Ã\u0002\"\u0006\bÄ\u0002\u0010Å\u0002R1\u0010È\u0002\u001a\n\u0012\u0005\u0012\u00030Ç\u00020Æ\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÈ\u0002\u0010É\u0002\u001a\u0006\bÊ\u0002\u0010Ë\u0002\"\u0006\bÌ\u0002\u0010Í\u0002R*\u0010Ï\u0002\u001a\u00030Î\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÏ\u0002\u0010Ð\u0002\u001a\u0006\bÑ\u0002\u0010Ò\u0002\"\u0006\bÓ\u0002\u0010Ô\u0002R*\u0010Ö\u0002\u001a\u00030Õ\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÖ\u0002\u0010×\u0002\u001a\u0006\bØ\u0002\u0010Ù\u0002\"\u0006\bÚ\u0002\u0010Û\u0002R*\u0010Ý\u0002\u001a\u00030Ü\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÝ\u0002\u0010Þ\u0002\u001a\u0006\bß\u0002\u0010à\u0002\"\u0006\bá\u0002\u0010â\u0002R1\u0010ä\u0002\u001a\u00030ã\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bä\u0002\u0010å\u0002\u0012\u0005\bê\u0002\u0010\u0005\u001a\u0006\bæ\u0002\u0010ç\u0002\"\u0006\bè\u0002\u0010é\u0002R\u001c\u0010ì\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R!\u0010ó\u0002\u001a\u00030î\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bï\u0002\u0010ð\u0002\u001a\u0006\bñ\u0002\u0010ò\u0002R\u001f\u0010õ\u0002\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bô\u0002\u0010ð\u0002\u001a\u0005\bõ\u0002\u00109R\u001f\u0010÷\u0002\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bö\u0002\u0010ð\u0002\u001a\u0005\b÷\u0002\u00109R\u001f\u0010ù\u0002\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bø\u0002\u0010ð\u0002\u001a\u0005\bù\u0002\u00109R9\u0010þ\u0002\u001a$\u0012\u001a\u0012\u0018\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030ü\u0002\u0012\u0005\u0012\u00030ý\u00020û\u00020ú\u0002\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0002\u0010ÿ\u0002R\u001f\u0010\u0081\u0003\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0080\u0003\u0010ð\u0002\u001a\u0005\b\u0081\u0003\u00109R\u0018\u0010\u0083\u0003\u001a\u00030\u0082\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0003\u0010\u0084\u0003R\u001c\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0085\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0003\u0010\u0087\u0003R\u001c\u0010\u0089\u0003\u001a\u0005\u0018\u00010\u0088\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0003\u0010\u008a\u0003R\u001a\u0010\u008c\u0003\u001a\u00030\u008b\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0003\u0010\u008d\u0003R\u001a\u0010\u008f\u0003\u001a\u00030\u008e\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0003\u0010\u0090\u0003R!\u0010\u0095\u0003\u001a\u00030\u0091\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0003\u0010ð\u0002\u001a\u0006\b\u0093\u0003\u0010\u0094\u0003R!\u0010\u009a\u0003\u001a\u00030\u0096\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0003\u0010ð\u0002\u001a\u0006\b\u0098\u0003\u0010\u0099\u0003R!\u0010\u009f\u0003\u001a\u00030\u009b\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0003\u0010ð\u0002\u001a\u0006\b\u009d\u0003\u0010\u009e\u0003R!\u0010¤\u0003\u001a\u00030 \u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0003\u0010ð\u0002\u001a\u0006\b¢\u0003\u0010£\u0003R!\u0010©\u0003\u001a\u00030¥\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0003\u0010ð\u0002\u001a\u0006\b§\u0003\u0010¨\u0003R!\u0010®\u0003\u001a\u00030ª\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0003\u0010ð\u0002\u001a\u0006\b¬\u0003\u0010\u00ad\u0003R\u001d\u00104\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000e\n\u0006\b¯\u0003\u0010ð\u0002\u001a\u0004\b4\u00109R\u001f\u0010±\u0003\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b°\u0003\u0010ð\u0002\u001a\u0005\b±\u0003\u00109R\u001f\u0010³\u0003\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b²\u0003\u0010ð\u0002\u001a\u0005\b³\u0003\u00109R\u001f\u0010µ\u0003\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b´\u0003\u0010ð\u0002\u001a\u0005\bµ\u0003\u00109R\u001f\u0010¸\u0003\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¶\u0003\u0010ð\u0002\u001a\u0005\b·\u0003\u00109R!\u0010½\u0003\u001a\u00030¹\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0003\u0010ð\u0002\u001a\u0006\b»\u0003\u0010¼\u0003R\u0018\u0010¿\u0003\u001a\u00030¾\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0003\u0010À\u0003R\u001e\u0010Â\u0003\u001a\t\u0012\u0004\u0012\u00020\u00110Á\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0003\u0010Ã\u0003R&\u0010F\u001a\u00020E8\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\bF\u0010Ä\u0003\u001a\u0006\bÅ\u0003\u0010Æ\u0003\"\u0005\bÇ\u0003\u0010HR\u0019\u0010È\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0003\u0010É\u0003R1\u0010Ê\u0003\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\bÊ\u0003\u0010Ë\u0003\u0012\u0005\bÎ\u0003\u0010\u0005\u001a\u0006\bÌ\u0003\u0010´\u0001\"\u0005\bÍ\u0003\u0010cR.\u0010Ï\u0003\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\bÏ\u0003\u0010É\u0003\u0012\u0005\bÑ\u0003\u0010\u0005\u001a\u0005\bÏ\u0003\u00109\"\u0005\bÐ\u0003\u0010;R\u001b\u0010Ò\u0003\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0003\u0010Ë\u0003R\u001a\u0010Ô\u0003\u001a\u00030Ó\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÔ\u0003\u0010Õ\u0003R%\u0010Ú\u0003\u001a\u00070sj\u0003`Ö\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b×\u0003\u0010ð\u0002\u001a\u0006\bØ\u0003\u0010Ù\u0003R\u0018\u0010Ü\u0003\u001a\u00030Û\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0003\u0010Ý\u0003R\u0018\u0010ß\u0003\u001a\u00030Þ\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0003\u0010à\u0003R \u0010á\u0003\u001a\u00030Þ\u00038\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bá\u0003\u0010à\u0003\u001a\u0006\bâ\u0003\u0010ã\u0003R \u0010ä\u0003\u001a\u00030Þ\u00038\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bä\u0003\u0010à\u0003\u001a\u0006\bå\u0003\u0010ã\u0003R\u001f\u0010é\u0003\u001a\u00030\u0085\u00038@X\u0081\u0004¢\u0006\u000f\u0012\u0005\bè\u0003\u0010\u0005\u001a\u0006\bæ\u0003\u0010ç\u0003¨\u0006ê\u0003"}, m122960d2 = {"Lcom/expedia/flights/results/FlightResultsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchFragment$Callback;", "<init>", "()V", "", "setScreenId", "logLegProviderCrash", "observeSharedStates", "trackSliceError", "setupNavigationEvents", "handleLoadingScreen", "observeCombinedResultsForPackagesToolbar", "handleSignInSignOut", "", "data", "", "isFromSponsoredContent", "Lkotlin/Function1;", "Lwr/k6;", "onNavigationAction", "navigateToDetailsAndFares", "(Ljava/lang/Object;ZLkotlin/jvm/functions/Function1;)V", "checkAndNotifyVisibleComposeItems", "observeSheetFlow", "listingResult", "", "getCollapsedLabelIfFDOEnabled", "(Ljava/lang/Object;)Ljava/lang/String;", "observeListingClicked", "Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "listingData", "handleExpandoListingActions", "(Lcom/expedia/flights/results/common/ExpandoListingFlowData;)V", "Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnFlightAction;", "handleFlightAction", "(Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnFlightAction;)V", "Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnToggleExpand;", "handleToggleExpand", "(Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnToggleExpand;)V", "Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnTogglePMP;", "handleTogglePMP", "(Lcom/expedia/flights/results/common/ExpandoListingFlowData$OnTogglePMP;)V", "setUpQuickFilter", "Lcom/expedia/flights/results/quickFilters/presentation/viewmodel/FlightsQuickFilterViewModelImpl;", "quickFiltersViewModel", "createStickyQuickFiltersView", "(Lcom/expedia/flights/results/quickFilters/presentation/viewmodel/FlightsQuickFilterViewModelImpl;)V", "createStickyQuickFiltersViewV2", "observeSearchHandlerStateForUSF", "handleInterstitialAdDisplayFromPackagesPath", "isPackagesInterstitialAdExperienceEnabled", "isFromPackages", "handleInterstitialAdDisplay", "(ZZ)V", "isFirstLegOrNoFilterApplied", "()Z", "showInterstitialAd", "(Z)V", "listenAndActOnResult", "observeStepIndicator", "observePackagesNearbyAirportsResult", "observeFlexGridVisibility", "observeSearchHandlerStateForFlexGrid", "observeSearchHandlerStateForFlightDetailSideSheet", "observeNavigateToTripsEvent", "areLegZeroResultsLoaded", "updateLegZeroResultsLoaded", "Lcom/expedia/flights/search/params/FlightsSearch;", "flightsSearch", "onResultReceived", "(Lcom/expedia/flights/search/params/FlightsSearch;)V", "updateRecyclerBounds", "addQualtricsProperties", "Lcom/expedia/flights/results/FlightsResultsShareData;", "addShareData", "(Lcom/expedia/flights/results/FlightsResultsShareData;)V", "Lll2/a;", "showSnackbar", "(Lll2/a;)V", "Lcom/expedia/android/design/component/UDSButton;", "filter", "setupFilterPill", "(Lcom/expedia/android/design/component/UDSButton;)V", "setUpToolBar", "addShareButtonOnToolbar", "addSSSButton", "setupGrowthShareButton", "showShareButton", "refreshSaveSearchComponent", "showSaveSearch", "initializeProgressBarAnimation", "finishProgressBarAnimation", "hideProgressBar", "setUpRecyclerView", "setUpSponsoredContentLazyLoadHandling", GrowthMobileProviderImpl.MESSAGE, "showPinnedFlightUnavailabilitySnackBar", "(Ljava/lang/String;)V", "setUpFloatingLoader", "isFromPackage", "shouldShowNewLoadingScreen", "shouldShowInterstitialAd", "hideAirplaneAnimation", "shouldShowOneKeyLoyaltyCard", "fetchOneKeyCard", "setupPriceInsightsCard", "setupBookingServicingCards", "setupDetailsAndFaresComposeView", "presentationData", "isBargainFareOffer", "", "Lwr/cf$b;", "airline", "", "fareScrollIndex", "launchDetailsAndFaresPresentation", "(Lwr/k6;ZLjava/util/List;IZ)V", "setDetailsAndFaresData", "(Lwr/k6;ZLjava/util/List;Ljava/lang/Object;)V", "collapsedLabelIfFDOEnable", "setJourneyDetails", "(Lwr/k6;ZLjava/util/List;Ljava/lang/String;)V", "updateDetailsAndFaresPresentation", "getPresentationDataFromIndex", "(Ljava/lang/Object;)Lwr/k6;", "getAirlineInfo", "(Ljava/lang/Object;)Ljava/util/List;", "getSponsoredFareIndex", "(Lwr/k6;)I", "observeSponsoredContentFlightsPlacement", "observeSponsoredContentFlightsBRLDataResult", "observeFlightsSponsoredContentImpressionAndClick", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lmd0/ak2;", "packageType", "showComposePackageNewLoadingScreen", "(Lmd0/ak2;)V", "onStart", "onBackPressed", "onDestroyView", "onDestroy", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "createStickyFlexSearchView", "FlightsFlexSearchV2CardWrapper", "(Landroidx/compose/runtime/a;I)V", "Lap/a$e;", "result", "cheapestPrice", "ShowFlexLoadedState", "(Lap/a$e;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ljs2/f;", "action", "handleSponsoredContentAction", "(Ljs2/f;)V", "Lkb2/k2;", "tripsViewData", "handleTripsViewData", "(Lkb2/k2;)V", "onError", "getCheapestListingPrice", "()Ljava/lang/String;", "Lm32/f;", "departureDate", "onItemSelected", "(Lm32/f;)V", "Ll32/a;", "returnDate", "(Ll32/a;Ll32/a;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "handleCodeShareSelection", "(I)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;", "adapter", "Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;", "getAdapter", "()Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;", "setAdapter", "(Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;)V", "Lk23/d;", "progressBarAnimator", "Lk23/d;", "getProgressBarAnimator", "()Lk23/d;", "setProgressBarAnimator", "(Lk23/d;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "sharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "getSharedViewModel", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "setSharedViewModel", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "setTripsViewDataHandler", "(Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "setTripsNavigationEventProducer", "(Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)V", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "setTripsNavUtils", "(Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "dialogStateProvider", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "getDialogStateProvider", "()Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "setDialogStateProvider", "(Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;)V", "Le52/e1;", "flightsLinkLauncher", "Le52/e1;", "getFlightsLinkLauncher", "()Le52/e1;", "setFlightsLinkLauncher", "(Le52/e1;)V", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "flightsResultsTrackingProvider", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "getFlightsResultsTrackingProvider", "()Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "setFlightsResultsTrackingProvider", "(Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;)V", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "listingClickedSharedFlow", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "getListingClickedSharedFlow", "()Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "setListingClickedSharedFlow", "(Lcom/expedia/flights/results/common/ListingActionFlowProvider;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "growthShareViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "getGrowthShareViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "setGrowthShareViewModel", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;)V", "getGrowthShareViewModel$annotations", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "newGrowthViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getNewGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "setNewGrowthViewModel", "(Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;)V", "getNewGrowthViewModel$annotations", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtricsSurvey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getQualtricsSurvey", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setQualtricsSurvey", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flightsSponsoredFlowProvider", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "getFlightsSponsoredFlowProvider", "()Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "setFlightsSponsoredFlowProvider", "(Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;)V", "Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "Lap/a;", "flexSearchQueryProvider", "Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "getFlexSearchQueryProvider", "()Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "setFlexSearchQueryProvider", "(Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;)V", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "getNonFatalLogger", "()Lcom/expedia/bookings/services/NonFatalLogger;", "setNonFatalLogger", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "flightsNavigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getFlightsNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setFlightsNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "Ltj0/c0;", "rumTrackerProvider", "Ltj0/c0;", "getRumTrackerProvider", "()Ltj0/c0;", "setRumTrackerProvider", "(Ltj0/c0;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getFlightsNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "setFlightsNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "getFlightsNavigationSource$annotations", "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "Lcom/expedia/flights/results/FlightsResultsFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/flights/results/FlightsResultsFragmentViewModel;", "viewModel", "isCachedBindingsRemoved$delegate", "isCachedBindingsRemoved", "isFlightDetailSideSheetEnabled$delegate", "isFlightDetailSideSheetEnabled", "isPaddingOptimisationDnfEnabled$delegate", "isPaddingOptimisationDnfEnabled", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lkotlin/Pair;", "Lj62/a;", "Lk62/b;", "observerPackagesNearbyAirports", "Lkotlin/jvm/functions/Function1;", "isQuickFiltersActive$delegate", "isQuickFiltersActive", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/flights/results/viewbinding/ResultsOnLoadingViewBinding;", "_binding", "Lcom/expedia/flights/results/viewbinding/ResultsOnLoadingViewBinding;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "shareButton", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;", "priceInsightsViewModel", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsToggleViewModelImpl;", "priceInsightsToggleViewModelImpl", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsToggleViewModelImpl;", "Lcom/expedia/flights/results/flexSearch/presentation/viewmodel/FlightsFlexSearchV2ViewModel;", "flexGridViewModel$delegate", "getFlexGridViewModel", "()Lcom/expedia/flights/results/flexSearch/presentation/viewmodel/FlightsFlexSearchV2ViewModel;", "flexGridViewModel", "Lcom/expedia/flights/results/detailsAndFares/DetailsAndFaresResultsVM;", "detailsAndFaresViewModel$delegate", "getDetailsAndFaresViewModel", "()Lcom/expedia/flights/results/detailsAndFares/DetailsAndFaresResultsVM;", "detailsAndFaresViewModel", "Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModel;", "flightDetailSideSheetViewModel$delegate", "getFlightDetailSideSheetViewModel", "()Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModel;", "flightDetailSideSheetViewModel", "Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;", "oneKeyLoyaltyViewModel$delegate", "getOneKeyLoyaltyViewModel", "()Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;", "oneKeyLoyaltyViewModel", "Lcom/expedia/flights/sortAndFilter/presentation/FlightsUniversalSortAndFilterViewModel;", "flightsUniversalSortAndFilterViewModel$delegate", "getFlightsUniversalSortAndFilterViewModel", "()Lcom/expedia/flights/sortAndFilter/presentation/FlightsUniversalSortAndFilterViewModel;", "flightsUniversalSortAndFilterViewModel", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModelImpl;", "sponsoredContentViewModel$delegate", "getSponsoredContentViewModel", "()Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModelImpl;", "sponsoredContentViewModel", "isPackagesInterstitialAdExperienceEnabled$delegate", "isPackagesPathInterstitialAdEnabled$delegate", "isPackagesPathInterstitialAdEnabled", "isPackagesPathInterstitialAdEnabledForCars$delegate", "isPackagesPathInterstitialAdEnabledForCars", "isFSRScrollV2Enabled$delegate", "isFSRScrollV2Enabled", "oneKeyLoyaltyFeatureToggle$delegate", "getOneKeyLoyaltyFeatureToggle", "oneKeyLoyaltyFeatureToggle", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking$delegate", "getFlightsResultsTracking", "()Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "Liw3/a;", "mutex", "Liw3/a;", "Law3/d0;", "resultReceivedSharedFlow", "Law3/d0;", "Lcom/expedia/flights/search/params/FlightsSearch;", "getFlightsSearch", "()Lcom/expedia/flights/search/params/FlightsSearch;", "setFlightsSearch", FlightsConstants.SHOW_CLOSE_BUTTON, "Z", "savedToolbar", "Ljava/lang/String;", "getSavedToolbar", "setSavedToolbar", "getSavedToolbar$annotations", "isListShownAlready", "setListShownAlready", "isListShownAlready$annotations", "initialFlightResultJCID", "", "legNumberSetter", "Ljava/lang/Number;", "Lcom/expedia/flights/results/LegNumber;", "legNumber$delegate", "getLegNumber", "()I", FlightsConstants.LEG_NUMBER, "com/expedia/flights/results/FlightResultsFragment$fragmentLifecycleCallbackListener$1", "fragmentLifecycleCallbackListener", "Lcom/expedia/flights/results/FlightResultsFragment$fragmentLifecycleCallbackListener$1;", "Landroidx/recyclerview/widget/RecyclerView$u;", "flexSearchViewScrollListener", "Landroidx/recyclerview/widget/RecyclerView$u;", "quickFilterViewScrollListener", "getQuickFilterViewScrollListener$flights_release", "()Landroidx/recyclerview/widget/RecyclerView$u;", "brlLazyLoadScrollListener", "getBrlLazyLoadScrollListener$flights_release", "getBinding$flights_release", "()Lcom/expedia/flights/results/viewbinding/ResultsOnLoadingViewBinding;", "getBinding$flights_release$annotations", "binding", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightResultsFragment extends Fragment implements FragmentBackPress, FlightsFlexSearchFragment.Callback {
    public static final int $stable = 8;
    private ResultsOnLoadingViewBinding _binding;
    public ABTestEvaluator abTestEvaluator;
    public FlightsResultsAdapter adapter;
    public BuildConfigProvider buildConfigProvider;
    public FlightsDialogStateProvider dialogStateProvider;
    public FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> flexSearchQueryProvider;

    /* renamed from: flightDetailSideSheetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightDetailSideSheetViewModel;
    public InterfaceC24057e1 flightsLinkLauncher;
    public FlightsNavigationSource flightsNavigationSource;
    public FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;
    public FlightsResultsTrackingProvider flightsResultsTrackingProvider;
    public FlightsSearch flightsSearch;
    public FlightsSponsoredFlowProvider flightsSponsoredFlowProvider;
    public GrowthShareViewModel growthShareViewModel;
    private String initialFlightResultJCID;
    private boolean isListShownAlready;
    private Number legNumberSetter;
    public ListingActionFlowProvider listingClickedSharedFlow;
    public NewGrowthViewModel newGrowthViewModel;
    public NonFatalLogger nonFatalLogger;
    private PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl;
    private PriceInsightsViewModel priceInsightsViewModel;
    public C38631d progressBarAnimator;
    public QualtricsSurvey qualtricsSurvey;
    public InterfaceC72640c0 rumTrackerProvider;
    private String savedToolbar;
    private ScreenId screenId;
    private GrowthShareButton shareButton;
    public FlightsSharedViewModel sharedViewModel;
    private boolean showCloseButton;
    public TnLEvaluator tnLEvaluator;
    public TripsNavUtils tripsNavUtils;
    public TripsNavigationEventProducer tripsNavigationEventProducer;
    public TripsViewDataHandler tripsViewDataHandler;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    public FlightViewModelFactory viewModelFactory;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.f0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.viewModel_delegate$lambda$1(this.f52163d);
        }
    });

    /* renamed from: isCachedBindingsRemoved$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isCachedBindingsRemoved = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isCachedBindingsRemoved_delegate$lambda$2(this.f52178d));
        }
    });

    /* renamed from: isFlightDetailSideSheetEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightDetailSideSheetEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isFlightDetailSideSheetEnabled_delegate$lambda$3(this.f52181d));
        }
    });

    /* renamed from: isPaddingOptimisationDnfEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPaddingOptimisationDnfEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isPaddingOptimisationDnfEnabled_delegate$lambda$4(this.f52183d));
        }
    });

    @NotNull
    private final Function1<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>, Unit> observerPackagesNearbyAirports = new Function1() { // from class: com.expedia.flights.results.o
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FlightResultsFragment.observerPackagesNearbyAirports$lambda$5(this.f52185d, (EGResult) obj);
        }
    };

    /* renamed from: isQuickFiltersActive$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isQuickFiltersActive = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isQuickFiltersActive_delegate$lambda$6(this.f52196d));
        }
    });

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* renamed from: flexGridViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flexGridViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.q
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.flexGridViewModel_delegate$lambda$8(this.f52202d);
        }
    });

    /* renamed from: detailsAndFaresViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailsAndFaresViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.detailsAndFaresViewModel_delegate$lambda$9(this.f52203d);
        }
    });

    /* renamed from: oneKeyLoyaltyViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneKeyLoyaltyViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.oneKeyLoyaltyViewModel_delegate$lambda$11(this.f52351d);
        }
    });

    /* renamed from: flightsUniversalSortAndFilterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightsUniversalSortAndFilterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.flightsUniversalSortAndFilterViewModel_delegate$lambda$12(this.f52150d);
        }
    });

    /* renamed from: sponsoredContentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sponsoredContentViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.sponsoredContentViewModel_delegate$lambda$14(this.f52152d);
        }
    });

    /* renamed from: isPackagesInterstitialAdExperienceEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackagesInterstitialAdExperienceEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isPackagesInterstitialAdExperienceEnabled_delegate$lambda$15(this.f52157d));
        }
    });

    /* renamed from: isPackagesPathInterstitialAdEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackagesPathInterstitialAdEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isPackagesPathInterstitialAdEnabled_delegate$lambda$16(this.f52160d));
        }
    });

    /* renamed from: isPackagesPathInterstitialAdEnabledForCars$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackagesPathInterstitialAdEnabledForCars = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isPackagesPathInterstitialAdEnabledForCars_delegate$lambda$17(this.f52162d));
        }
    });

    /* renamed from: isFSRScrollV2Enabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFSRScrollV2Enabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.isFSRScrollV2Enabled_delegate$lambda$18(this.f52170d));
        }
    });

    /* renamed from: oneKeyLoyaltyFeatureToggle$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneKeyLoyaltyFeatureToggle = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FlightResultsFragment.oneKeyLoyaltyFeatureToggle_delegate$lambda$19(this.f52172d));
        }
    });

    /* renamed from: flightsResultsTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightsResultsTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultsFragment.flightsResultsTracking_delegate$lambda$20(this.f52174d);
        }
    });

    @NotNull
    private final InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    @NotNull
    private final InterfaceC5595d0<Boolean> resultReceivedSharedFlow = C5609k0.m25715b(1, 0, null, 6, null);

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(FlightResultsFragment.legNumber_delegate$lambda$21(this.f52176d));
        }
    });

    @NotNull
    private final FlightResultsFragment$fragmentLifecycleCallbackListener$1 fragmentLifecycleCallbackListener = new FragmentManager.AbstractC3984l() { // from class: com.expedia.flights.results.FlightResultsFragment$fragmentLifecycleCallbackListener$1
        @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
        public void onFragmentAttached(FragmentManager fm4, Fragment f14, Context context) {
            Intrinsics.checkNotNullParameter(fm4, "fm");
            Intrinsics.checkNotNullParameter(f14, "f");
            Intrinsics.checkNotNullParameter(context, "context");
            super.onFragmentAttached(fm4, f14, context);
            if (f14 instanceof SortAndFilterFragment) {
                SortAndFilterSharedUIViewModel sharedUIViewModel = ((SortAndFilterFragment) f14).getSharedUIViewModel();
                Intrinsics.m123813h(sharedUIViewModel, "null cannot be cast to non-null type com.expedia.flights.sortAndFilter.sharedui.FlightsSortAndFilterSharedUIManager");
                ((FlightsSortAndFilterSharedUIManager) sharedUIViewModel).setLegNumber(this.this$0.getLegNumber());
            } else if (f14 instanceof ErrorFragment) {
                ErrorFragmentViewModel viewModel = ((ErrorFragment) f14).getViewModel();
                FlightsErrorFragmentViewModel flightsErrorFragmentViewModel = viewModel instanceof FlightsErrorFragmentViewModel ? (FlightsErrorFragmentViewModel) viewModel : null;
                if (flightsErrorFragmentViewModel != null) {
                    flightsErrorFragmentViewModel.updateLegNumber(this.this$0.getLegNumber());
                }
            }
        }
    };

    @NotNull
    private final RecyclerView.AbstractC4683u flexSearchViewScrollListener = new RecyclerView.AbstractC4683u() { // from class: com.expedia.flights.results.FlightResultsFragment$flexSearchViewScrollListener$1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrolled(RecyclerView recyclerView, int dx4, int dy3) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx4, dy3);
            if (dy3 != 0) {
                FragmentContainerView fragmentContainerView = (FragmentContainerView) recyclerView.findViewById(C14424R.id.price_insights_fragment);
                LayoutTransition layoutTransition = this.this$0.getBinding$flights_release().getResultsLoadingFragment().getLayoutTransition();
                Rect rect = new Rect();
                this.this$0.getBinding$flights_release().getResultRecyclerView().getHitRect(rect);
                if (fragmentContainerView != null && fragmentContainerView.getVisibility() == 0 && fragmentContainerView.getLocalVisibleRect(rect)) {
                    layoutTransition.enableTransitionType(4);
                    this.this$0.getBinding$flights_release().getFlightsFlexFragmentContainer().setVisibility(0);
                    layoutTransition.disableTransitionType(4);
                } else {
                    layoutTransition.enableTransitionType(4);
                    this.this$0.getBinding$flights_release().getFlightsFlexFragmentContainer().setVisibility(8);
                    layoutTransition.disableTransitionType(4);
                }
            }
        }
    };

    @NotNull
    private final RecyclerView.AbstractC4683u quickFilterViewScrollListener = new RecyclerView.AbstractC4683u() { // from class: com.expedia.flights.results.FlightResultsFragment$quickFilterViewScrollListener$1
        private View quickFilterItemView;

        public final View getQuickFilterItemView() {
            return this.quickFilterItemView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrolled(RecyclerView recyclerView, int dx4, int dy3) {
            int i14;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx4, dy3);
            RecyclerView.AbstractC4678p layoutManager = recyclerView.getLayoutManager();
            Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || (i14 = iFindFirstVisibleItemPosition + 1) >= this.this$0.getAdapter().getItemCount()) {
                return;
            }
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i14);
            RecyclerView.AbstractC4670h adapter = recyclerView.getAdapter();
            boolean z14 = adapter != null && adapter.getItemViewType(iFindFirstVisibleItemPosition) == FlightsResultsViewTypes.QuickFilter.ordinal();
            FrameLayout stickyQuickFiltersContainer = this.this$0.getBinding$flights_release().getStickyQuickFiltersContainer();
            if (z14) {
                this.quickFilterItemView = viewFindViewByPosition;
            }
            View view = this.quickFilterItemView;
            if (view != null) {
                if (view.getY() <= recyclerView.getY()) {
                    stickyQuickFiltersContainer.setVisibility(0);
                } else {
                    stickyQuickFiltersContainer.setVisibility(8);
                }
            }
        }

        public final void setQuickFilterItemView(View view) {
            this.quickFilterItemView = view;
        }
    };

    @NotNull
    private final RecyclerView.AbstractC4683u brlLazyLoadScrollListener = new RecyclerView.AbstractC4683u() { // from class: com.expedia.flights.results.FlightResultsFragment$brlLazyLoadScrollListener$1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrolled(RecyclerView recyclerView, int dx4, int dy3) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx4, dy3);
            RecyclerView.AbstractC4678p layoutManager = recyclerView.getLayoutManager();
            Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (dx4 == 0 && dy3 == 0) {
                return;
            }
            this.this$0.getSponsoredContentViewModel().updateLastVisibleIndex(linearLayoutManager.findLastVisibleItemPosition());
        }
    };

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ak2.values().length];
            try {
                iArr[ak2.f187878g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ak2.f187879h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ak2.f187880i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeFlexGridVisibility$1", m123675f = "FlightResultsFragment.kt", m123676l = {1420}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeFlexGridVisibility$1 */
    public static final class C148311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeFlexGridVisibility$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {1421}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeFlexGridVisibility$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5597e0<Boolean> forceFlexRecomposition = this.this$0.getFlexGridViewModel().getForceFlexRecomposition();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeFlexGridVisibility.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                            if (z14) {
                                flightResultsFragment.createStickyFlexSearchView();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (forceFlexRecomposition.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148311(Continuation<? super C148311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148311(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeFlightsSponsoredContentImpressionAndClick$1", m123675f = "FlightResultsFragment.kt", m123676l = {2173}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeFlightsSponsoredContentImpressionAndClick$1 */
    public static final class C148321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C148321(Continuation<? super C148321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148321(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> flightsBrlCardClickFlow = FlightResultsFragment.this.getFlightsSponsoredFlowProvider().getFlightsBrlCardClickFlow();
                final FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeFlightsSponsoredContentImpressionAndClick.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        if (str.length() > 0) {
                            flightResultsFragment.getSponsoredContentViewModel().fireRenderBeacon(str);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (flightsBrlCardClickFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C148321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeFlightsSponsoredContentImpressionAndClick$2", m123675f = "FlightResultsFragment.kt", m123676l = {2181}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeFlightsSponsoredContentImpressionAndClick$2 */
    public static final class C148332 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C148332(Continuation<? super C148332> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148332(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<List<String>> flightsFslViewFlow = FlightResultsFragment.this.getFlightsSponsoredFlowProvider().getFlightsFslViewFlow();
                final FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                InterfaceC5606j<? super List<String>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeFlightsSponsoredContentImpressionAndClick.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        if (list != null) {
                            flightResultsFragment.getSponsoredContentViewModel().fireFSLBeacons(list);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (flightsFslViewFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C148332) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeListingClicked$1", m123675f = "FlightResultsFragment.kt", m123676l = {929}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeListingClicked$1 */
    public static final class C148341 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeListingClicked$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {930}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeListingClicked$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5595d0<ListingClickedFlowData> flow = this.this$0.getListingClickedSharedFlow().getFlow();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j<? super ListingClickedFlowData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeListingClicked.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ListingClickedFlowData) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(ListingClickedFlowData listingClickedFlowData, Continuation<? super Unit> continuation) {
                            FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                            FlightResultsFragment.navigateToDetailsAndFares$default(flightResultsFragment2, flightResultsFragment2.getAdapter().getFlightsResultsAdapterManager().getDataForIndex(listingClickedFlowData.getLayoutPosition()), listingClickedFlowData.isFromSponsoredContent(), null, 4, null);
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (flow.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148341(Continuation<? super C148341> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148341(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148341) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeListingClicked$2", m123675f = "FlightResultsFragment.kt", m123676l = {941}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeListingClicked$2 */
    public static final class C148352 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeListingClicked$2$1", m123675f = "FlightResultsFragment.kt", m123676l = {942}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeListingClicked$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5595d0<ListingActionFlowData> triggerSheetFlow = this.this$0.getListingClickedSharedFlow().getTriggerSheetFlow();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j<? super ListingActionFlowData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeListingClicked.2.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ListingActionFlowData) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(ListingActionFlowData listingActionFlowData, Continuation<? super Unit> continuation) {
                            FlightsStandardOffer.OfferInfoLink offerInfoLink;
                            FlightsStandardOffer.Sheet sheet;
                            if (listingActionFlowData.getLayoutPosition() >= 0) {
                                Object dataForIndex = flightResultsFragment.getAdapter().getFlightsResultsAdapterManager().getDataForIndex(listingActionFlowData.getLayoutPosition());
                                FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                                if ((dataForIndex instanceof FlightsStandardFareListingViewHolderData) && (offerInfoLink = ((FlightsStandardFareListingViewHolderData) dataForIndex).getFlightsStandardOffer().getOfferInfoLink()) != null && (sheet = offerInfoLink.getSheet()) != null) {
                                    flightResultsFragment2.getViewModel().openFlightsBottomSheet(sheet);
                                }
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (triggerSheetFlow.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148352(Continuation<? super C148352> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148352(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148352) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeListingClicked$3", m123675f = "FlightResultsFragment.kt", m123676l = {956}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeListingClicked$3 */
    public static final class C148363 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeListingClicked$3$1", m123675f = "FlightResultsFragment.kt", m123676l = {957}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeListingClicked$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow = this.this$0.getListingClickedSharedFlow().getExpandoVariantFlow();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j<? super ExpandoListingFlowData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeListingClicked.3.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ExpandoListingFlowData) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(ExpandoListingFlowData expandoListingFlowData, Continuation<? super Unit> continuation) throws Throwable {
                            if (expandoListingFlowData.getLayoutPosition() >= 0) {
                                flightResultsFragment.handleExpandoListingActions(expandoListingFlowData);
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (expandoVariantFlow.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148363(Continuation<? super C148363> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148363(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148363) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlexGrid$1", m123675f = "FlightResultsFragment.kt", m123676l = {1433}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlexGrid$1 */
    public static final class C148371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C148371(Continuation<? super C148371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148371(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlightResultsFragment flightResultsFragment;
            String cheapestListingPrice;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<FlightsSearchHandlerState> searchHandlerStateFlow = FlightResultsFragment.this.getSharedViewModel().getSearchHandler().getSearchHandlerStateFlow();
                FlightResultsFragment flightResultsFragment2 = FlightResultsFragment.this;
                FlightResultsFragment$observeSearchHandlerStateForFlexGrid$1$1$1 flightResultsFragment$observeSearchHandlerStateForFlexGrid$1$1$1 = new FlightResultsFragment$observeSearchHandlerStateForFlexGrid$1$1$1(null);
                this.L$0 = searchHandlerStateFlow;
                this.L$1 = flightResultsFragment2;
                this.label = 1;
                obj = C5608k.m25656G(searchHandlerStateFlow, flightResultsFragment$observeSearchHandlerStateForFlexGrid$1$1$1, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
                flightResultsFragment = flightResultsFragment2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flightResultsFragment = (FlightResultsFragment) this.L$1;
                ResultKt.m122984b(obj);
            }
            if (((FlightsSearchHandlerState) obj) != null && (cheapestListingPrice = flightResultsFragment.getCheapestListingPrice()) != null) {
                flightResultsFragment.getFlexGridViewModel().setCheapestPrice(cheapestListingPrice);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C148371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlightDetailSideSheet$1", m123675f = "FlightResultsFragment.kt", m123676l = {1451}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlightDetailSideSheet$1 */
    public static final class C148381 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlightDetailSideSheet$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {1452}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlightDetailSideSheet$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* compiled from: FlightResultsFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/flights/search/FlightsSearchHandlerState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlightDetailSideSheet$1$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForFlightDetailSideSheet$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894691 extends SuspendLambda implements Function2<FlightsSearchHandlerState, Continuation<? super Boolean>, Object> {
                /* synthetic */ Object L$0;
                int label;

                public C894691(Continuation<? super C894691> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C894691 c894691 = new C894691(continuation);
                    c894691.L$0 = obj;
                    return c894691;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(FlightsSearchHandlerState flightsSearchHandlerState, Continuation<? super Boolean> continuation) {
                    return ((C894691) create(flightsSearchHandlerState, continuation)).invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return Boxing.m123669a(((FlightsSearchHandlerState) this.L$0) instanceof LoadedComplete);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5605i0<FlightsSearchHandlerState> searchHandlerSharedFlow = this.this$0.getViewModel().getSearchHandlerSharedFlow();
                    C894691 c894691 = new C894691(null);
                    this.label = 1;
                    obj = C5608k.m25656G(searchHandlerSharedFlow, c894691, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                if (((FlightsSearchHandlerState) obj) != null) {
                    FlightResultsFragment flightResultsFragment = this.this$0;
                    Pagination detailConfig = flightResultsFragment.getSharedViewModel().getSearchHandler().getDetailConfig();
                    if (detailConfig != null) {
                        flightResultsFragment.getFlightDetailSideSheetViewModel().setFlightDetailSearchParams(FlightsDetailSearchParams.copy$default(FlightsResultsFragmentViewModel.getFlightsDetailParams$default(flightResultsFragment.getViewModel(), null, 1, null), null, null, null, detailConfig, null, null, null, 119, null));
                        if (flightResultsFragment.getLegNumber() == 0) {
                            flightResultsFragment.getFlightDetailSideSheetViewModel().resetFlightSelectedJourneyDetailsCache();
                        }
                        flightResultsFragment.getFlightDetailSideSheetViewModel().prefetchFlightDetailFSRData();
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C148381(Continuation<? super C148381> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148381(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148381) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1", m123675f = "FlightResultsFragment.kt", m123676l = {1243}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1 */
    public static final class C148391 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {1251}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC84103o0 $$this$launch;
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, InterfaceC84103o0 interfaceC84103o0, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
                this.$$this$launch = interfaceC84103o0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$$this$launch, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    this.this$0.getBinding$flights_release().getSortAndFilterButton().setVisibility(!this.this$0.isQuickFiltersActive() ? 0 : 8);
                    this.this$0.getBinding$flights_release().getSortAndFilterButton().setEnabled(false);
                    FlightsResultsAdapter.addQuickFilter$default(this.this$0.getAdapter(), null, 1, null);
                    FlightsSearchHandler searchHandler = this.this$0.getSharedViewModel().getSearchHandler();
                    if (searchHandler.isUniversalSortAndFilterDataPresentForLeg(this.this$0.getLegNumber())) {
                        this.this$0.setUpQuickFilter();
                        return Unit.f159932a;
                    }
                    InterfaceC5625s0<FlightsSearchHandlerState> searchHandlerStateFlow = searchHandler.getSearchHandlerStateFlow();
                    C894701 c894701 = new C894701(this.this$0, this.$$this$launch, searchHandler);
                    this.label = 1;
                    if (searchHandlerStateFlow.collect(c894701, this) == objM68194g) {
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

            /* compiled from: FlightResultsFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894701<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC84103o0 $$this$launch;
                final /* synthetic */ FlightsSearchHandler $flightsSearchHandler;
                final /* synthetic */ FlightResultsFragment this$0;

                public C894701(FlightResultsFragment flightResultsFragment, InterfaceC84103o0 interfaceC84103o0, FlightsSearchHandler flightsSearchHandler) {
                    this.this$0 = flightResultsFragment;
                    this.$$this$launch = interfaceC84103o0;
                    this.$flightsSearchHandler = flightsSearchHandler;
                }

                /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
                
                    if (r0.mo264749l(r2) == r3) goto L46;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(com.expedia.flights.search.FlightsSearchHandlerState r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 264
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightResultsFragment.C148391.AnonymousClass1.C894701.emit(com.expedia.flights.search.FlightsSearchHandlerState, kotlin.coroutines.Continuation):java.lang.Object");
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((FlightsSearchHandlerState) obj, (Continuation<? super Unit>) continuation);
                }
            }
        }

        public C148391(Continuation<? super C148391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C148391 c148391 = FlightResultsFragment.this.new C148391(continuation);
            c148391.L$0 = obj;
            return c148391;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, interfaceC84103o0, null);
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
            return ((C148391) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8", m123675f = "FlightResultsFragment.kt", m123676l = {493}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8 */
    public static final class C148488 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1", m123675f = "FlightResultsFragment.kt", m123676l = {496}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    final InterfaceC5625s0<FlightsSearchHandlerState> searchHandlerStateFlow = this.this$0.getSharedViewModel().getSearchHandler().getSearchHandlerStateFlow();
                    InterfaceC5604i<FlightsSearchHandlerState> interfaceC5604i = new InterfaceC5604i<FlightsSearchHandlerState>() { // from class: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1

                        /* compiled from: Emitters.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements InterfaceC5606j {
                            final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1$2", m123675f = "FlightResultsFragment.kt", m123676l = {50}, m123677m = "emit")
                            /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                Object L$1;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                                this.$this_unsafeFlow = interfaceC5606j;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // aw3.InterfaceC5606j
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                                /*
                                    r4 = this;
                                    boolean r0 = r6 instanceof com.expedia.flights.results.C14815x273b0cd4.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r6
                                    com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.flights.results.C14815x273b0cd4.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.flights.results.FlightResultsFragment$observeSharedStates$8$1$invokeSuspend$$inlined$filter$1$2$1
                                    r0.<init>(r6)
                                L18:
                                    java.lang.Object r6 = r0.result
                                    java.lang.Object r1 = du3.C23268a.m68194g()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L31
                                    if (r2 != r3) goto L29
                                    kotlin.ResultKt.m122984b(r6)
                                    goto L52
                                L29:
                                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                    r4.<init>(r5)
                                    throw r4
                                L31:
                                    kotlin.ResultKt.m122984b(r6)
                                    aw3.j r4 = r4.$this_unsafeFlow
                                    r6 = r5
                                    com.expedia.flights.search.FlightsSearchHandlerState r6 = (com.expedia.flights.search.FlightsSearchHandlerState) r6
                                    boolean r2 = r6 instanceof com.expedia.flights.search.LoadedComplete
                                    if (r2 == 0) goto L52
                                    com.expedia.flights.search.params.SlicesHolder r6 = r6.getSlicesHolder()
                                    if (r6 == 0) goto L52
                                    boolean r6 = r6.isAllSlicesHandled()
                                    if (r6 != r3) goto L52
                                    r0.label = r3
                                    java.lang.Object r4 = r4.emit(r5, r0)
                                    if (r4 != r1) goto L52
                                    return r1
                                L52:
                                    kotlin.Unit r4 = kotlin.Unit.f159932a
                                    return r4
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.C14815x273b0cd4.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Override // aw3.InterfaceC5604i
                        public Object collect(InterfaceC5606j<? super FlightsSearchHandlerState> interfaceC5606j, Continuation continuation) {
                            Object objCollect = searchHandlerStateFlow.collect(new AnonymousClass2(interfaceC5606j), continuation);
                            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                        }
                    };
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j<? super FlightsSearchHandlerState> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.8.1.2
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((FlightsSearchHandlerState) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(FlightsSearchHandlerState flightsSearchHandlerState, Continuation<? super Unit> continuation) {
                            SlicesHolder slicesHolder = flightsSearchHandlerState.getSlicesHolder();
                            int sliceErrorCount = slicesHolder != null ? slicesHolder.getSliceErrorCount() : 0;
                            FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                            for (int i15 = 0; i15 < sliceErrorCount; i15++) {
                                flightResultsFragment2.trackSliceError();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148488(Continuation<? super C148488> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148488(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q lifecycle = FlightResultsFragment.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18741a(lifecycle, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C148488) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9", m123675f = "FlightResultsFragment.kt", m123676l = {505}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9 */
    public static final class C148499 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1", m123675f = "FlightResultsFragment.kt", m123676l = {509}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    final InterfaceC5625s0<Optional<Pair<Integer, EGResult<CustomerNotificationsData>>>> customerNotificationsResultSubscription = this.this$0.getSharedViewModel().getCustomerNotificationsResultSubscription();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    final InterfaceC5604i<Optional<Pair<? extends Integer, ? extends EGResult<? extends CustomerNotificationsData>>>> interfaceC5604i = new InterfaceC5604i<Optional<Pair<? extends Integer, ? extends EGResult<? extends CustomerNotificationsData>>>>() { // from class: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1

                        /* compiled from: Emitters.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements InterfaceC5606j {
                            final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                            final /* synthetic */ FlightResultsFragment this$0;

                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1$2", m123675f = "FlightResultsFragment.kt", m123676l = {50}, m123677m = "emit")
                            /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                Object L$1;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(InterfaceC5606j interfaceC5606j, FlightResultsFragment flightResultsFragment) {
                                this.$this_unsafeFlow = interfaceC5606j;
                                this.this$0 = flightResultsFragment;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // aw3.InterfaceC5606j
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                                /*
                                    r4 = this;
                                    boolean r0 = r6 instanceof com.expedia.flights.results.C14816x8e13cc95.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r6
                                    com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.flights.results.C14816x8e13cc95.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$filter$1$2$1
                                    r0.<init>(r6)
                                L18:
                                    java.lang.Object r6 = r0.result
                                    java.lang.Object r1 = du3.C23268a.m68194g()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L31
                                    if (r2 != r3) goto L29
                                    kotlin.ResultKt.m122984b(r6)
                                    goto L5c
                                L29:
                                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                    r4.<init>(r5)
                                    throw r4
                                L31:
                                    kotlin.ResultKt.m122984b(r6)
                                    aw3.j r6 = r4.$this_unsafeFlow
                                    r2 = r5
                                    com.expedia.util.Optional r2 = (com.expedia.util.Optional) r2
                                    java.lang.Object r2 = r2.getValue()
                                    kotlin.Pair r2 = (kotlin.Pair) r2
                                    if (r2 == 0) goto L5c
                                    com.expedia.flights.results.FlightResultsFragment r4 = r4.this$0
                                    int r4 = com.expedia.flights.results.FlightResultsFragment.access$getLegNumber(r4)
                                    java.lang.Object r2 = r2.m122970e()
                                    java.lang.Number r2 = (java.lang.Number) r2
                                    int r2 = r2.intValue()
                                    if (r4 != r2) goto L5c
                                    r0.label = r3
                                    java.lang.Object r4 = r6.emit(r5, r0)
                                    if (r4 != r1) goto L5c
                                    return r1
                                L5c:
                                    kotlin.Unit r4 = kotlin.Unit.f159932a
                                    return r4
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.C14816x8e13cc95.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Override // aw3.InterfaceC5604i
                        public Object collect(InterfaceC5606j<? super Optional<Pair<? extends Integer, ? extends EGResult<? extends CustomerNotificationsData>>>> interfaceC5606j, Continuation continuation) {
                            Object objCollect = customerNotificationsResultSubscription.collect(new AnonymousClass2(interfaceC5606j, flightResultsFragment), continuation);
                            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                        }
                    };
                    InterfaceC5604i<EGResult<? extends CustomerNotificationsData>> interfaceC5604i2 = new InterfaceC5604i<EGResult<? extends CustomerNotificationsData>>() { // from class: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1

                        /* compiled from: Emitters.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements InterfaceC5606j {
                            final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1$2", m123675f = "FlightResultsFragment.kt", m123676l = {52}, m123677m = "emit")
                            /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                                this.$this_unsafeFlow = interfaceC5606j;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // aw3.InterfaceC5606j
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                                /*
                                    r4 = this;
                                    boolean r0 = r6 instanceof com.expedia.flights.results.C14817xb169659b.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r6
                                    com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = (com.expedia.flights.results.C14817xb169659b.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = new com.expedia.flights.results.FlightResultsFragment$observeSharedStates$9$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                                    r0.<init>(r6)
                                L18:
                                    java.lang.Object r6 = r0.result
                                    java.lang.Object r1 = du3.C23268a.m68194g()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L31
                                    if (r2 != r3) goto L29
                                    kotlin.ResultKt.m122984b(r6)
                                    goto L53
                                L29:
                                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                    r4.<init>(r5)
                                    throw r4
                                L31:
                                    kotlin.ResultKt.m122984b(r6)
                                    aw3.j r4 = r4.$this_unsafeFlow
                                    com.expedia.util.Optional r5 = (com.expedia.util.Optional) r5
                                    java.lang.Object r5 = r5.getValue()
                                    kotlin.Pair r5 = (kotlin.Pair) r5
                                    if (r5 == 0) goto L47
                                    java.lang.Object r5 = r5.m122971f()
                                    com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                                    goto L48
                                L47:
                                    r5 = 0
                                L48:
                                    if (r5 == 0) goto L53
                                    r0.label = r3
                                    java.lang.Object r4 = r4.emit(r5, r0)
                                    if (r4 != r1) goto L53
                                    return r1
                                L53:
                                    kotlin.Unit r4 = kotlin.Unit.f159932a
                                    return r4
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.C14817xb169659b.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Override // aw3.InterfaceC5604i
                        public Object collect(InterfaceC5606j<? super EGResult<? extends CustomerNotificationsData>> interfaceC5606j, Continuation continuation) {
                            Object objCollect = interfaceC5604i.collect(new AnonymousClass2(interfaceC5606j), continuation);
                            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                        }
                    };
                    final FlightResultsFragment flightResultsFragment2 = this.this$0;
                    InterfaceC5606j<? super EGResult<? extends CustomerNotificationsData>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.9.1.3
                        public final Object emit(EGResult<CustomerNotificationsData> eGResult, Continuation<? super Unit> continuation) {
                            flightResultsFragment2.getViewModel().processCustomerNotificationsResponse(eGResult);
                            return Unit.f159932a;
                        }

                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((EGResult<CustomerNotificationsData>) obj2, (Continuation<? super Unit>) continuation);
                        }
                    };
                    this.label = 1;
                    if (interfaceC5604i2.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148499(Continuation<? super C148499> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148499(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q lifecycle = FlightResultsFragment.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18741a(lifecycle, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C148499) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSheetFlow$1", m123675f = "FlightResultsFragment.kt", m123676l = {903}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSheetFlow$1 */
    public static final class C148501 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSheetFlow$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {904}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSheetFlow$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* compiled from: FlightResultsFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSheetFlow$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894711<T> implements InterfaceC5606j {
                final /* synthetic */ FlightResultsFragment this$0;

                public C894711(FlightResultsFragment flightResultsFragment) {
                    this.this$0 = flightResultsFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit emit$lambda$0(FlightResultsFragment flightResultsFragment) {
                    flightResultsFragment.getViewModel().closeFlightBottomSheet();
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((FlightsResultBottomSheetState) obj, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(FlightsResultBottomSheetState flightsResultBottomSheetState, Continuation<? super Unit> continuation) {
                    FlightsResultBottomSheet flightsSheetPlaceholder = this.this$0.getBinding$flights_release().getFlightsSheetPlaceholder();
                    FlightsResultsTracking flightsResultsTracking = this.this$0.getFlightsResultsTracking();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    flightsSheetPlaceholder.setContent(flightsResultBottomSheetState, flightsResultsTracking, new Function0() { // from class: com.expedia.flights.results.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightResultsFragment.C148501.AnonymousClass1.C894711.emit$lambda$0(flightResultsFragment);
                        }
                    });
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5625s0<FlightsResultBottomSheetState> sheetFlow = this.this$0.getViewModel().getSheetFlow();
                    C894711 c894711 = new C894711(this.this$0);
                    this.label = 1;
                    if (sheetFlow.collect(c894711, this) == objM68194g) {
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

        public C148501(Continuation<? super C148501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148501(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148501) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSponsoredContentFlightsBRLDataResult$1", m123675f = "FlightResultsFragment.kt", m123676l = {2162}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSponsoredContentFlightsBRLDataResult$1 */
    public static final class C148511 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C148511(Continuation<? super C148511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148511(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<FlightsBRLResultState> flightsBRLResultDataState = FlightResultsFragment.this.getSponsoredContentViewModel().getFlightsBRLResultDataState();
                final FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                InterfaceC5606j<? super FlightsBRLResultState> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSponsoredContentFlightsBRLDataResult.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FlightsBRLResultState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FlightsBRLResultState flightsBRLResultState, Continuation<? super Unit> continuation) {
                        if (flightsBRLResultState.getFlightsBrlFragment() != null || flightsBRLResultState.isBRLLoading() != null) {
                            flightResultsFragment.getAdapter().getFlightsResultsAdapterManager().setFlightsBRLResultData(flightsBRLResultState);
                            flightResultsFragment.getAdapter().notifyItemsChanged(FlightsResultsViewTypes.FlightsBRLSponsoredContent);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (flightsBRLResultDataState.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C148511) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSponsoredContentFlightsPlacement$1", m123675f = "FlightResultsFragment.kt", m123676l = {2151}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSponsoredContentFlightsPlacement$1 */
    public static final class C148521 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C148521(Continuation<? super C148521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C148521 c148521 = FlightResultsFragment.this.new C148521(continuation);
            c148521.L$0 = obj;
            return c148521;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC5597e0<FlightSCIndexMapper> sponsoredContentFlightsBRLPlacement = FlightResultsFragment.this.getAdapter().getFlightsResultsAdapterManager().getSponsoredContentFlightsBRLPlacement();
                final FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                InterfaceC5606j<? super FlightSCIndexMapper> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSponsoredContentFlightsPlacement.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FlightSCIndexMapper) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FlightSCIndexMapper flightSCIndexMapper, Continuation<? super Unit> continuation) {
                        if (flightSCIndexMapper != null) {
                            flightResultsFragment.getSponsoredContentViewModel().updateBRLPlacement(flightSCIndexMapper);
                        } else {
                            SponsoredContentViewModelImpl.updateFlightsBRLState$default(flightResultsFragment.getSponsoredContentViewModel(), null, interfaceC84103o0, null, null, 12, null);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (sponsoredContentFlightsBRLPlacement.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C148521) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$onViewCreated$2", m123675f = "FlightResultsFragment.kt", m123676l = {800}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$onViewCreated$2 */
    public static final class C148542 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1", m123675f = "FlightResultsFragment.kt", m123676l = {817}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                final InterfaceC5604i<String> toastState;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (this.this$0.priceInsightsToggleViewModelImpl != null) {
                        InterfaceC5604i<String> toastState2 = this.this$0.getViewModel().getToastState();
                        PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl = this.this$0.priceInsightsToggleViewModelImpl;
                        if (priceInsightsToggleViewModelImpl == null) {
                            Intrinsics.m123828w("priceInsightsToggleViewModelImpl");
                            priceInsightsToggleViewModelImpl = null;
                        }
                        toastState = C5608k.m25667R(toastState2, priceInsightsToggleViewModelImpl.getToastState());
                    } else {
                        toastState = this.this$0.getViewModel().getToastState();
                    }
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(new InterfaceC5604i<PriceInsightsEGDSToastData>() { // from class: com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1

                        /* compiled from: Emitters.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements InterfaceC5606j {
                            final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1$2", m123675f = "FlightResultsFragment.kt", m123676l = {56}, m123677m = "emit")
                            /* renamed from: com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                                this.$this_unsafeFlow = interfaceC5606j;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // aw3.InterfaceC5606j
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                                /*
                                    r13 = this;
                                    boolean r0 = r15 instanceof com.expedia.flights.results.C14818x98499275.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r15
                                    com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = (com.expedia.flights.results.C14818x98499275.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = new com.expedia.flights.results.FlightResultsFragment$onViewCreated$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                                    r0.<init>(r15)
                                L18:
                                    java.lang.Object r15 = r0.result
                                    java.lang.Object r1 = du3.C23268a.m68194g()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L31
                                    if (r2 != r3) goto L29
                                    kotlin.ResultKt.m122984b(r15)
                                    goto L5f
                                L29:
                                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                                    r13.<init>(r14)
                                    throw r13
                                L31:
                                    kotlin.ResultKt.m122984b(r15)
                                    aw3.j r13 = r13.$this_unsafeFlow
                                    boolean r15 = r14 instanceof ll2.PriceInsightsEGDSToastData
                                    if (r15 == 0) goto L3d
                                    ll2.a r14 = (ll2.PriceInsightsEGDSToastData) r14
                                    goto L54
                                L3d:
                                    boolean r15 = r14 instanceof java.lang.String
                                    if (r15 == 0) goto L53
                                    ll2.a r4 = new ll2.a
                                    r5 = r14
                                    java.lang.String r5 = (java.lang.String) r5
                                    r11 = 60
                                    r12 = 0
                                    r6 = 0
                                    r7 = 0
                                    r8 = 0
                                    r9 = 0
                                    r10 = 0
                                    r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
                                    r14 = r4
                                    goto L54
                                L53:
                                    r14 = 0
                                L54:
                                    if (r14 == 0) goto L5f
                                    r0.label = r3
                                    java.lang.Object r13 = r13.emit(r14, r0)
                                    if (r13 != r1) goto L5f
                                    return r1
                                L5f:
                                    kotlin.Unit r13 = kotlin.Unit.f159932a
                                    return r13
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.C14818x98499275.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Override // aw3.InterfaceC5604i
                        public Object collect(InterfaceC5606j<? super PriceInsightsEGDSToastData> interfaceC5606j, Continuation continuation) {
                            Object objCollect = toastState.collect(new AnonymousClass2(interfaceC5606j), continuation);
                            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                        }
                    });
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.onViewCreated.2.1.2
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((PriceInsightsEGDSToastData) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(PriceInsightsEGDSToastData priceInsightsEGDSToastData, Continuation<? super Unit> continuation) {
                            flightResultsFragment.showSnackbar(priceInsightsEGDSToastData);
                            if (flightResultsFragment.priceInsightsToggleViewModelImpl != null) {
                                PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl2 = flightResultsFragment.priceInsightsToggleViewModelImpl;
                                if (priceInsightsToggleViewModelImpl2 == null) {
                                    Intrinsics.m123828w("priceInsightsToggleViewModelImpl");
                                    priceInsightsToggleViewModelImpl2 = null;
                                }
                                priceInsightsToggleViewModelImpl2.resetToastState();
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C148542(Continuation<? super C148542> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148542(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148542) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$setupNavigationEvents$1", m123675f = "FlightResultsFragment.kt", m123676l = {524}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$setupNavigationEvents$1 */
    public static final class C148561 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$setupNavigationEvents$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {525}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$setupNavigationEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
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
                    InterfaceC5604i<NavigationEvent> navigationEventFlow = this.this$0.getViewModel().getNavigationEventFlow();
                    final FlightResultsFragment flightResultsFragment = this.this$0;
                    InterfaceC5606j<? super NavigationEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.FlightResultsFragment.setupNavigationEvents.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((NavigationEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(NavigationEvent navigationEvent, Continuation<? super Unit> continuation) {
                            if (navigationEvent instanceof NavigationEvent.ResultToSortAndFilter) {
                                flightResultsFragment.getFlightsNavigationSource().navigateFromResultsToSortAndFilter();
                            } else {
                                if (!(navigationEvent instanceof NavigationEvent.ResultsToErrorSafe)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                flightResultsFragment.getFlightsNavigationSource().navigateFromResultsToErrorSafe();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (navigationEventFlow.collect(interfaceC5606j, this) == objM68194g) {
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

        public C148561(Continuation<? super C148561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148561(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q lifecycle = FlightResultsFragment.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18741a(lifecycle, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C148561) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightResultsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$updateDetailsAndFaresPresentation$1", m123675f = "FlightResultsFragment.kt", m123676l = {2084}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightResultsFragment$updateDetailsAndFaresPresentation$1 */
    public static final class C148601 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightResultsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$updateDetailsAndFaresPresentation$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {2086}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.FlightResultsFragment$updateDetailsAndFaresPresentation$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final /* synthetic */ FlightResultsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightResultsFragment flightResultsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightResultsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FlightResultsFragment flightResultsFragment;
                FlightsDetailsAndFaresPresentation presentationDataFromIndex;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    ListingClickedFlowData listingClickedFlowData = (ListingClickedFlowData) CollectionsKt.m123365x0(this.this$0.getListingClickedSharedFlow().getFlow().mo25609a(), 0);
                    if (listingClickedFlowData != null) {
                        FlightResultsFragment flightResultsFragment2 = this.this$0;
                        FlightsResultsAdapterManager flightsResultsAdapterManager = flightResultsFragment2.getAdapter().getFlightsResultsAdapterManager();
                        String offerId = listingClickedFlowData.getOfferId();
                        boolean zIsBargainFare = listingClickedFlowData.isBargainFare();
                        this.L$0 = flightResultsFragment2;
                        this.label = 1;
                        obj = flightsResultsAdapterManager.getDataForOfferId(offerId, zIsBargainFare, this);
                        if (obj == objM68194g) {
                            return objM68194g;
                        }
                        flightResultsFragment = flightResultsFragment2;
                    }
                    return Unit.f159932a;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FlightResultsFragment flightResultsFragment3 = (FlightResultsFragment) this.L$0;
                ResultKt.m122984b(obj);
                flightResultsFragment = flightResultsFragment3;
                if (obj != null && (presentationDataFromIndex = flightResultsFragment.getPresentationDataFromIndex(obj)) != null) {
                    FlightResultsFragment.launchDetailsAndFaresPresentation$default(flightResultsFragment, presentationDataFromIndex, obj instanceof FlightsBargainFareOffer, flightResultsFragment.getAirlineInfo(obj), 0, false, 24, null);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C148601(Continuation<? super C148601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightResultsFragment.this.new C148601(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightResultsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightResultsFragment.this, null);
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
            return ((C148601) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [com.expedia.flights.results.FlightResultsFragment$fragmentLifecycleCallbackListener$1] */
    public FlightResultsFragment() {
        final Function0 function0 = null;
        this.flightDetailSideSheetViewModel = C4030r0.m18440b(this, Reflection.m123839c(FlightDetailSideSheetViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.flights.results.FlightResultsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.results.FlightResultsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        }, new Function0() { // from class: com.expedia.flights.results.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f52347d.getViewModelFactory();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsFlexSearchV2CardWrapper$lambda$47(FlightResultsFragment flightResultsFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightResultsFragment.FlightsFlexSearchV2CardWrapper(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowFlexLoadedState$lambda$49$lambda$48(FlightResultsFragment flightResultsFragment, Date departureDate, Date date) {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        flightResultsFragment.getFlexGridViewModel().refreshFlexCompose(false);
        flightResultsFragment.onItemSelected(departureDate, date);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowFlexLoadedState$lambda$50(FlightResultsFragment flightResultsFragment, FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        flightResultsFragment.ShowFlexLoadedState(flexibleSearch, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private final void addQualtricsProperties() {
        Context context = getContext();
        if (context != null) {
            getQualtricsSurvey().addQualtricsProperties(context, C41063f.m123530q(new Pair(QualtricsProperty.SURVEY.getKey(), C41405k.m130405H(FlightsQualtricsConstants.VALUE_SURVEY, "{brand}", getBuildConfigProvider().getFlavor(), true)), new Pair(QualtricsProperty.VIEW.getKey(), isFromPackage() ? FlightsQualtricsConstants.VALUE_VIEW_PACKAGE : FlightsQualtricsConstants.VALUE_VIEW)));
        }
    }

    private final void addSSSButton() {
        UDSToolbar udsToolbar = getBinding$flights_release().getUdsToolbar();
        Context context = getBinding$flights_release().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(176192417, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$addSSSButton$1$1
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
                    C3049b.m12472S(176192417, i14, -1, "com.expedia.flights.results.FlightResultsFragment.addSSSButton.<anonymous>.<anonymous> (FlightResultsFragment.kt:1693)");
                }
                final FlightResultsFragment flightResultsFragment = this.this$0;
                kotlin.Function0.m31516e(C76975c.m241308e(31351239, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$addSSSButton$1$1.1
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
                            C3049b.m12472S(31351239, i15, -1, "com.expedia.flights.results.FlightResultsFragment.addSSSButton.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1694)");
                        }
                        SocialShareButtonComponentKt.SocialShareButtonComponent(flightResultsFragment.getNewGrowthViewModel(), EnumC82438h.f340257k, interfaceC3048a2, 48);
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
        ShareToolbarExtensionKt.addComposeViewOnRightAction(udsToolbar, composeView);
    }

    private final void addShareButtonOnToolbar() {
        if (getViewModel().shouldShowShare()) {
            if (getViewModel().shouldUseSSSButton()) {
                addSSSButton();
            } else {
                setupGrowthShareButton();
            }
        }
    }

    private final void addShareData(FlightsResultsShareData data) {
        FlightsResultsFragmentViewModel viewModel = getViewModel();
        if (viewModel != null && viewModel.shouldUseSSSButton()) {
            getNewGrowthViewModel().clearShare();
            getNewGrowthViewModel().shareData(FlightsResultsShareDataKt.toShareData(data));
        } else {
            getGrowthShareViewModel().getDeepLinkParams().clear();
            getGrowthShareViewModel().getDeepLinkParams().putAll(data.getParams());
            getGrowthShareViewModel().setShareTitle(data.getTitle());
            getGrowthShareViewModel().setShareMessage(data.getMessage());
        }
    }

    private final void checkAndNotifyVisibleComposeItems() {
        RecyclerView.AbstractC4678p layoutManager = getBinding$flights_release().getResultRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            getAdapter().notifyComposeViews(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition(), getLegNumber());
        }
    }

    private final void createStickyQuickFiltersView(final FlightsQuickFilterViewModelImpl quickFiltersViewModel) {
        ConstraintLayout resultsLoadingFragment = getBinding$flights_release().getResultsLoadingFragment();
        ViewGroup.LayoutParams layoutParams = getBinding$flights_release().getStickyQuickFiltersContainer().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int i14 = ((ConstraintLayout.C3708b) layoutParams).f20721j;
        FrameLayout stickyQuickFiltersContainer = getBinding$flights_release().getStickyQuickFiltersContainer();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-1429588120, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$createStickyQuickFiltersView$1$1$1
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
                    C3049b.m12472S(-1429588120, i15, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersView.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1076)");
                }
                final FlightsQuickFilterViewModelImpl flightsQuickFilterViewModelImpl = quickFiltersViewModel;
                final FlightResultsFragment flightResultsFragment = this;
                kotlin.Function0.m31514c(C76975c.m241308e(713938131, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$createStickyQuickFiltersView$1$1$1.1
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
                            C3049b.m12472S(713938131, i16, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1077)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsQuickFilterViewModelImpl flightsQuickFilterViewModelImpl2 = flightsQuickFilterViewModelImpl;
                        final FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                        c33416e.m99020b(C76975c.m241308e(1747426939, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersView.1.1.1.1.1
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
                                    C3049b.m12472S(1747426939, i17, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1078)");
                                }
                                StickyQuickFilterContentKt.StickyQuickFilterContent(flightsQuickFilterViewModelImpl2, flightResultsFragment2.getFlightsResultsTracking(), interfaceC3048a3, 0);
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
        stickyQuickFiltersContainer.addView(composeView);
        if (i14 == 0 || i14 == -1) {
            return;
        }
        Drawable background = resultsLoadingFragment.findViewById(i14).getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            stickyQuickFiltersContainer.setBackgroundColor(colorDrawable.getColor());
        }
    }

    private final void createStickyQuickFiltersViewV2(final FlightsQuickFilterViewModelImpl quickFiltersViewModel) {
        FrameLayout stickyQuickFiltersContainer = getBinding$flights_release().getStickyQuickFiltersContainer();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-315429300, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$createStickyQuickFiltersViewV2$1$1$1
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
                    C3049b.m12472S(-315429300, i14, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersViewV2.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1109)");
                }
                final FlightsQuickFilterViewModelImpl flightsQuickFilterViewModelImpl = quickFiltersViewModel;
                final FlightResultsFragment flightResultsFragment = this;
                kotlin.Function0.m31514c(C76975c.m241308e(-1971004169, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$createStickyQuickFiltersViewV2$1$1$1.1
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
                            C3049b.m12472S(-1971004169, i15, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersViewV2.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1110)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsQuickFilterViewModelImpl flightsQuickFilterViewModelImpl2 = flightsQuickFilterViewModelImpl;
                        final FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                        c33416e.m99020b(C76975c.m241308e(-925705057, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersViewV2.1.1.1.1.1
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
                                    C3049b.m12472S(-925705057, i16, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyQuickFiltersViewV2.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1111)");
                                }
                                StickyQuickFilterContentKt.StickyQuickFilterContent(flightsQuickFilterViewModelImpl2, flightResultsFragment2.getFlightsResultsTracking(), interfaceC3048a3, 0);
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
        stickyQuickFiltersContainer.addView(composeView);
        Drawable background = getBinding$flights_release().getUdsToolbar().getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            stickyQuickFiltersContainer.setBackgroundColor(colorDrawable.getColor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailsAndFaresResultsVM detailsAndFaresViewModel_delegate$lambda$9(FlightResultsFragment flightResultsFragment) {
        return (DetailsAndFaresResultsVM) new C4095g1(flightResultsFragment, flightResultsFragment.getViewModelFactory()).m18687a(DetailsAndFaresResultsVM.class);
    }

    private final void fetchOneKeyCard() {
        Pair pairM122991a = isFromPackage() ? TuplesKt.m122991a(xx1.f206409m, getSharedViewModel().getPackageType()) : TuplesKt.m122991a(xx1.f206406j, null);
        xx1 xx1Var = (xx1) pairM122991a.m122967a();
        ak2 ak2Var = (ak2) pairM122991a.m122968b();
        FlightSearchParams searchParams = getSharedViewModel().getSearchParams();
        getOneKeyLoyaltyViewModel().fetchOneKeyLoyaltyCardContent(xx1Var, ak2Var, Integer.valueOf(getLegNumber()), searchParams != null ? searchParams.getTripType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishProgressBarAnimation() {
        getSharedViewModel().setProgressLoading(false);
        getProgressBarAnimator().m115513c(getBinding$flights_release().getProgressBar(), 1000L, 600.0f, true, null, (32 & 32) != 0 ? new Function0() { // from class: k23.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C38631d.m115511e();
            }
        } : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsFlexSearchV2ViewModel flexGridViewModel_delegate$lambda$8(FlightResultsFragment flightResultsFragment) {
        FlightsFlexSearchV2ViewModel flightsFlexSearchV2ViewModel = (FlightsFlexSearchV2ViewModel) new C4095g1(flightResultsFragment, flightResultsFragment.getViewModelFactory()).m18687a(FlightsFlexSearchV2ViewModel.class);
        flightsFlexSearchV2ViewModel.setLegNumber(flightResultsFragment.getLegNumber());
        return flightsFlexSearchV2ViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsResultsTracking flightsResultsTracking_delegate$lambda$20(FlightResultsFragment flightResultsFragment) {
        return flightResultsFragment.getFlightsResultsTrackingProvider().provide(flightResultsFragment.getLegNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsUniversalSortAndFilterViewModel flightsUniversalSortAndFilterViewModel_delegate$lambda$12(FlightResultsFragment flightResultsFragment) {
        return (FlightsUniversalSortAndFilterViewModel) new C4095g1(flightResultsFragment, flightResultsFragment.getViewModelFactory()).m18687a(FlightsUniversalSortAndFilterViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FlightsStandardOffer.Airline> getAirlineInfo(Object listingResult) {
        if (listingResult instanceof FlightsStandardOffer) {
            return ((FlightsStandardOffer) listingResult).m253850f().get(0).m253906a();
        }
        if (listingResult instanceof FlightsStandardFareListingViewHolderData) {
            return ((FlightsStandardFareListingViewHolderData) listingResult).getFlightsStandardOffer().m253850f().get(0).m253906a();
        }
        return null;
    }

    private final String getCollapsedLabelIfFDOEnabled(Object listingResult) {
        FlightsStandardOffer.Journey journey;
        FlightsStandardOffer.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsExperienceDialogTriggerFragment.Trigger trigger2;
        FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment;
        if (!(listingResult instanceof FlightsStandardFareListingViewHolderData) || (journey = (FlightsStandardOffer.Journey) CollectionsKt.firstOrNull(((FlightsStandardFareListingViewHolderData) listingResult).getFlightsStandardOffer().m253850f())) == null || (trigger = journey.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null || (trigger2 = flightsExperienceDialogTriggerFragment.getTrigger()) == null || (flightsExperienceActionLinkFragment = trigger2.getFlightsExperienceActionLinkFragment()) == null) {
            return null;
        }
        return flightsExperienceActionLinkFragment.getPrimary();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailsAndFaresResultsVM getDetailsAndFaresViewModel() {
        return (DetailsAndFaresResultsVM) this.detailsAndFaresViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsFlexSearchV2ViewModel getFlexGridViewModel() {
        return (FlightsFlexSearchV2ViewModel) this.flexGridViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightDetailSideSheetViewModel getFlightDetailSideSheetViewModel() {
        return (FlightDetailSideSheetViewModel) this.flightDetailSideSheetViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsResultsTracking getFlightsResultsTracking() {
        return (FlightsResultsTracking) this.flightsResultsTracking.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsUniversalSortAndFilterViewModel getFlightsUniversalSortAndFilterViewModel() {
        return (FlightsUniversalSortAndFilterViewModel) this.flightsUniversalSortAndFilterViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getLegNumber() {
        return ((Number) this.legNumber.getValue()).intValue();
    }

    private final boolean getOneKeyLoyaltyFeatureToggle() {
        return ((Boolean) this.oneKeyLoyaltyFeatureToggle.getValue()).booleanValue();
    }

    private final OneKeyLoyaltyViewModel getOneKeyLoyaltyViewModel() {
        return (OneKeyLoyaltyViewModel) this.oneKeyLoyaltyViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsDetailsAndFaresPresentation getPresentationDataFromIndex(Object listingResult) {
        if (listingResult instanceof FlightsStandardOffer) {
            FlightsStandardOffer.DetailsAndFares detailsAndFares = ((FlightsStandardOffer) listingResult).m253850f().get(0).getDetailsAndFares();
            if (detailsAndFares != null) {
                return detailsAndFares.getFlightsDetailsAndFaresPresentation();
            }
            return null;
        }
        if (listingResult instanceof FlightsBargainFareOffer) {
            FlightsBargainFareOffer.DetailsAndFares detailsAndFares2 = ((FlightsBargainFareOffer) listingResult).m254550g().get(0).getDetailsAndFares();
            if (detailsAndFares2 != null) {
                return detailsAndFares2.getFlightsDetailsAndFaresPresentation();
            }
            return null;
        }
        if (listingResult instanceof FlightsBargainFareListingViewHolderData) {
            FlightsBargainFareOffer.DetailsAndFares detailsAndFares3 = ((FlightsBargainFareListingViewHolderData) listingResult).getFlightsBargainFareOffer().m254550g().get(0).getDetailsAndFares();
            if (detailsAndFares3 != null) {
                return detailsAndFares3.getFlightsDetailsAndFaresPresentation();
            }
            return null;
        }
        if (listingResult instanceof FlightsStandardFareListingViewHolderData) {
            FlightsStandardOffer.DetailsAndFares detailsAndFares4 = ((FlightsStandardFareListingViewHolderData) listingResult).getFlightsStandardOffer().m253850f().get(0).getDetailsAndFares();
            if (detailsAndFares4 != null) {
                return detailsAndFares4.getFlightsDetailsAndFaresPresentation();
            }
            return null;
        }
        getNonFatalLogger().log("FSR listing clicked: Unsupported listing result type: " + listingResult.getClass().getSimpleName());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SponsoredContentViewModelImpl getSponsoredContentViewModel() {
        return (SponsoredContentViewModelImpl) this.sponsoredContentViewModel.getValue();
    }

    private final int getSponsoredFareIndex(FlightsDetailsAndFaresPresentation data) {
        List<FlightsFaresInformation.Fare> listM255402c;
        Iterator<T> it = data.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f().iterator();
        while (true) {
            int i14 = 0;
            if (!it.hasNext()) {
                return 0;
            }
            FlightsFaresInformation flightsFaresInformation = ((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
            if (flightsFaresInformation != null && (listM255402c = flightsFaresInformation.m255402c()) != null) {
                for (Object obj : listM255402c) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    if (((FlightsFaresInformation.Fare) obj).getFlightsFareInformationCard().getIsSponsored()) {
                        return i14;
                    }
                    i14 = i15;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleExpandoListingActions(ExpandoListingFlowData listingData) throws Throwable {
        if (listingData instanceof ExpandoListingFlowData.OnFlightAction) {
            handleFlightAction((ExpandoListingFlowData.OnFlightAction) listingData);
        } else if (listingData instanceof ExpandoListingFlowData.OnToggleExpand) {
            handleToggleExpand((ExpandoListingFlowData.OnToggleExpand) listingData);
        } else {
            if (!(listingData instanceof ExpandoListingFlowData.OnTogglePMP)) {
                throw new NoWhenBranchMatchedException();
            }
            handleTogglePMP((ExpandoListingFlowData.OnTogglePMP) listingData);
        }
    }

    private final void handleFlightAction(ExpandoListingFlowData.OnFlightAction listingData) throws Throwable {
        Object dataForIndex = getAdapter().getFlightsResultsAdapterManager().getDataForIndex(listingData.getLayoutPosition());
        FlightsDetailsAndFaresPresentation presentationDataFromIndex = getPresentationDataFromIndex(dataForIndex);
        if (presentationDataFromIndex != null) {
            setDetailsAndFaresData(presentationDataFromIndex, dataForIndex instanceof FlightsBargainFareListingViewHolderData, getAirlineInfo(dataForIndex), dataForIndex);
        }
        getDetailsAndFaresViewModel().onSelectedFare(listingData.getAction());
        getDetailsAndFaresViewModel().setLatestJcid(listingData.getJcid());
    }

    private final void handleInterstitialAdDisplay(boolean isPackagesInterstitialAdExperienceEnabled, boolean isFromPackages) {
        if ((!isFromPackages || isPackagesInterstitialAdExperienceEnabled) && isFirstLegOrNoFilterApplied() && !getViewModel().getIsFirstSliceSuccessReceived()) {
            showInterstitialAd(isFromPackages);
        }
    }

    private final void handleInterstitialAdDisplayFromPackagesPath() {
        if (getSharedViewModel().getSearchHandler().areFiltersApplied()) {
            return;
        }
        showInterstitialAd(true);
    }

    private final void handleLoadingScreen() {
        if (shouldShowInterstitialAd()) {
            handleInterstitialAdDisplayFromPackagesPath();
            return;
        }
        if (shouldShowNewLoadingScreen()) {
            hideAirplaneAnimation();
            getBinding$flights_release().getUdsToolbar().setTranslationZ(0.0f);
            hideProgressBar();
            showComposePackageNewLoadingScreen(getSharedViewModel().getPackageType());
            return;
        }
        if (!isFromPackage() || isPackagesInterstitialAdExperienceEnabled()) {
            handleInterstitialAdDisplay(isPackagesInterstitialAdExperienceEnabled(), isFromPackage());
        } else {
            ViewExtensionsKt.setVisibility(getBinding$flights_release().getLoadingScreen(), false);
        }
    }

    private final void handleSignInSignOut() {
        InterfaceC83962c interfaceC83962cSubscribe = getUserLoginStateChangeListener().getUserLoginStateChanged().subscribeOn(C76443a.m239500d()).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.handleSignInSignOut.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isUserLoggedIn) {
                Intrinsics.checkNotNullParameter(isUserLoggedIn, "isUserLoggedIn");
                if (isUserLoggedIn.booleanValue()) {
                    String dialogId = FlightResultsFragment.this.getDetailsAndFaresViewModel().getDialogId();
                    if (dialogId != null) {
                        C24080m0.f85030a.m70968a(dialogId, FlightResultsFragment.this.getDialogStateProvider().getDialogState());
                    }
                    FlightResultsFragment.this.refreshSaveSearchComponent();
                    if (FlightResultsFragment.this.priceInsightsToggleViewModelImpl != null) {
                        PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl = FlightResultsFragment.this.priceInsightsToggleViewModelImpl;
                        if (priceInsightsToggleViewModelImpl == null) {
                            Intrinsics.m123828w("priceInsightsToggleViewModelImpl");
                            priceInsightsToggleViewModelImpl = null;
                        }
                        priceInsightsToggleViewModelImpl.setLoginState(true);
                    }
                    if (FlightResultsFragment.this.getViewModel().isFlexGridV2AuthEnabled() || FlightResultsFragment.this.getViewModel().isFlexGridV2UnauthEnabled()) {
                        FlightResultsFragment.this.getAdapter().addFlexSearchComponentIfRemoved();
                        FlightResultsFragment.this.getFlexGridViewModel().checkAndRetryFetchFlexGridData();
                        FlightResultsFragment.this.observeFlexGridVisibility();
                    } else {
                        FlightResultsFragment.this.getFlexGridViewModel().refreshFlexCompose(false);
                        if (FlightResultsFragment.this.getBinding$flights_release().getFlightsFlexFragmentContainer().getChildCount() > 0) {
                            FlightResultsFragment.this.getBinding$flights_release().getFlightsFlexFragmentContainer().removeAllViews();
                        }
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void handleToggleExpand(ExpandoListingFlowData.OnToggleExpand listingData) {
        FlightsResultsAdapterManager flightsResultsAdapterManager = getAdapter().getFlightsResultsAdapterManager();
        String offerId = listingData.getOfferId();
        if (offerId == null) {
            offerId = "";
        }
        flightsResultsAdapterManager.toggleExpandElements(offerId, listingData.isExpanded());
        if (listingData.isExpanded()) {
            getDetailsAndFaresViewModel().setLatestJcid(listingData.getJcid());
        }
    }

    private final void handleTogglePMP(ExpandoListingFlowData.OnTogglePMP listingData) {
        getDetailsAndFaresViewModel().onPriceMatchPromiseToggled(listingData.getToggledOn(), listingData.getAction(), listingData.getJcidOrToken());
        getDetailsAndFaresViewModel().setLatestJcid(listingData.getJcid());
    }

    private final void hideAirplaneAnimation() {
        ViewExtensionsKt.setVisibility(getBinding$flights_release().getAirplaneAnimation(), false);
        ViewExtensionsKt.setVisibility(getBinding$flights_release().getSearchingFlights(), false);
    }

    private final void hideProgressBar() {
        getBinding$flights_release().getProgressBar().setVisibility(4);
    }

    private final void initializeProgressBarAnimation() {
        getSharedViewModel().setProgressLoading(true);
        getProgressBarAnimator().m115513c(getBinding$flights_release().getProgressBar(), 12000L, 500.0f, false, Float.valueOf(0.0f), (32 & 32) != 0 ? new Function0() { // from class: k23.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C38631d.m115511e();
            }
        } : null);
    }

    private final boolean isCachedBindingsRemoved() {
        return ((Boolean) this.isCachedBindingsRemoved.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isCachedBindingsRemoved_delegate$lambda$2(FlightResultsFragment flightResultsFragment) {
        return (flightResultsFragment.getBuildConfigProvider().getIsDebug() || TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_REMOVED_CACHED_BINDINGS_FEATURE_GATE, false, 2, null)) && !(flightResultsFragment.isFromPackage() && flightResultsFragment.getSharedViewModel().getIsPackageUDPBackButtonEnabled());
    }

    private final boolean isFSRScrollV2Enabled() {
        return ((Boolean) this.isFSRScrollV2Enabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFSRScrollV2Enabled_delegate$lambda$18(FlightResultsFragment flightResultsFragment) {
        return flightResultsFragment.getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_FSR_SCROLL_V2_FEATURE_GATE, true);
    }

    private final boolean isFirstLegOrNoFilterApplied() {
        return LegNumberKt.isFirstLeg(getLegNumber()) ? !getSharedViewModel().getSearchHandler().getAreLegZeroResultsLoaded() : !getSharedViewModel().getSearchHandler().areFiltersApplied();
    }

    private final boolean isFlightDetailSideSheetEnabled() {
        return ((Boolean) this.isFlightDetailSideSheetEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightDetailSideSheetEnabled_delegate$lambda$3(FlightResultsFragment flightResultsFragment) {
        if (!TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, false, 2, null) || flightResultsFragment.isFromPackage()) {
            return TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST, false, 2, null) && flightResultsFragment.isFromPackage();
        }
        return true;
    }

    private final boolean isFromPackage() {
        return getSharedViewModel().getSearchHandler().getShoppingContextInput(getLegNumber()) != null;
    }

    private final boolean isPackagesInterstitialAdExperienceEnabled() {
        return ((Boolean) this.isPackagesInterstitialAdExperienceEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackagesInterstitialAdExperienceEnabled_delegate$lambda$15(FlightResultsFragment flightResultsFragment) {
        return flightResultsFragment.getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_PACKAGES_INTERSTITIAL_AD, true);
    }

    private final boolean isPackagesPathInterstitialAdEnabled() {
        return ((Boolean) this.isPackagesPathInterstitialAdEnabled.getValue()).booleanValue();
    }

    private final boolean isPackagesPathInterstitialAdEnabledForCars() {
        return ((Boolean) this.isPackagesPathInterstitialAdEnabledForCars.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackagesPathInterstitialAdEnabledForCars_delegate$lambda$17(FlightResultsFragment flightResultsFragment) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.PACKAGES_ENABLE_INTERSTITIAL_ADS_FOR_CARS, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackagesPathInterstitialAdEnabled_delegate$lambda$16(FlightResultsFragment flightResultsFragment) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.PACKAGES_ENABLE_INTERSTITIAL_ADS, false, 2, null);
    }

    private final boolean isPaddingOptimisationDnfEnabled() {
        return ((Boolean) this.isPaddingOptimisationDnfEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPaddingOptimisationDnfEnabled_delegate$lambda$4(FlightResultsFragment flightResultsFragment) {
        return flightResultsFragment.getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_DNF_SPACING_OPTIMISATION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isQuickFiltersActive() {
        return ((Boolean) this.isQuickFiltersActive.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isQuickFiltersActive_delegate$lambda$6(FlightResultsFragment flightResultsFragment) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.FLIGHTS_QUICKFILTERS, false, 2, null);
    }

    private final void launchDetailsAndFaresPresentation(FlightsDetailsAndFaresPresentation presentationData, boolean isBargainFareOffer, List<FlightsStandardOffer.Airline> airline, int fareScrollIndex, boolean isFromSponsoredContent) {
        C24080m0.f85030a.m70970c(DetailsAndFaresExtensionsKt.getDialogIdString$default(presentationData, false, 1, null), getDialogStateProvider().getDialogState());
        DetailsAndFaresViewModel.setPresentationData$default(getDetailsAndFaresViewModel(), presentationData, getLegNumber(), isBargainFareOffer, fareScrollIndex, null, airline, isFromSponsoredContent, 16, null);
    }

    public static /* synthetic */ void launchDetailsAndFaresPresentation$default(FlightResultsFragment flightResultsFragment, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, boolean z14, List list, int i14, boolean z15, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            list = null;
        }
        flightResultsFragment.launchDetailsAndFaresPresentation(flightsDetailsAndFaresPresentation, z14, list, (i15 & 8) != 0 ? 0 : i14, (i15 & 16) != 0 ? false : z15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int legNumber_delegate$lambda$21(FlightResultsFragment flightResultsFragment) {
        Number number = flightResultsFragment.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return number.intValue();
    }

    private final void listenAndActOnResult() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getResultReceived().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.listenAndActOnResult.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightsSearchResult flightsSearchResult) {
                if (FlightResultsFragment.this.getViewModel().getCustomerNotificationsData() != null) {
                    C78332b<CustomerNotificationsData> customerNotificationDataSubject = FlightResultsFragment.this.getAdapter().getFlightsResultsAdapterManager().getCustomerNotificationDataSubject();
                    CustomerNotificationsData customerNotificationsData = FlightResultsFragment.this.getViewModel().getCustomerNotificationsData();
                    Intrinsics.m123813h(customerNotificationsData, "null cannot be cast to non-null type com.expedia.flights.shared.customerNotifications.CustomerNotificationsData");
                    customerNotificationDataSubject.onNext(customerNotificationsData);
                }
                if (FlightResultsFragment.this.getContext() != null) {
                    FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                    if (!(flightsSearchResult instanceof FlightsSearchResult.SearchSuccessResult)) {
                        if (!Intrinsics.m123810e(flightsSearchResult, FlightsSearchResult.SearchErrorResult.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        flightResultsFragment.finishProgressBarAnimation();
                        flightResultsFragment.getAdapter().notifyDataSetChanged();
                        return;
                    }
                    if (!flightResultsFragment.getSharedViewModel().getIsPackageUDPBackButtonEnabled()) {
                        flightResultsFragment.onResultReceived(((FlightsSearchResult.SearchSuccessResult) flightsSearchResult).getSearchResult());
                        return;
                    }
                    if (flightResultsFragment.initialFlightResultJCID == null) {
                        AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator = ((FlightsSearchResult.SearchSuccessResult) flightsSearchResult).getSearchResult().getStepIndicator();
                        flightResultsFragment.initialFlightResultJCID = stepIndicator != null ? stepIndicator.getJourneyContinuationId() : null;
                    }
                    FlightsSearchResult.SearchSuccessResult searchSuccessResult = (FlightsSearchResult.SearchSuccessResult) flightsSearchResult;
                    AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator2 = searchSuccessResult.getSearchResult().getStepIndicator();
                    if (Intrinsics.m123810e(stepIndicator2 != null ? stepIndicator2.getJourneyContinuationId() : null, flightResultsFragment.initialFlightResultJCID)) {
                        flightResultsFragment.onResultReceived(searchSuccessResult.getSearchResult());
                    }
                }
            }
        }, new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.listenAndActOnResult.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getViewModel().getCompositeDisposable());
    }

    private final void logLegProviderCrash() {
        getNonFatalLogger().log("Source Activity: " + requireActivity().getClass().getSimpleName());
        getNonFatalLogger().log("Instance ID: FlightResultsFragment - SharedViewModel: " + getSharedViewModel().getClass().hashCode() + " & Search Handler: " + getSharedViewModel().getSearchHandler().getClass().hashCode());
        NonFatalLogger nonFatalLogger = getNonFatalLogger();
        Bundle arguments = getArguments();
        nonFatalLogger.log("FSR reset back to the form page.Leg no. = " + (arguments != null ? Integer.valueOf(arguments.getInt(FlightsConstants.LEG_NUMBER)) : null));
    }

    private final void navigateToDetailsAndFares(Object data, boolean isFromSponsoredContent, Function1<? super FlightsDetailsAndFaresPresentation, Unit> onNavigationAction) {
        FlightsDetailsAndFaresPresentation presentationDataFromIndex = getPresentationDataFromIndex(data);
        if (presentationDataFromIndex != null) {
            List<FlightsStandardOffer.Airline> airlineInfo = getAirlineInfo(data);
            boolean z14 = data instanceof FlightsBargainFareListingViewHolderData;
            getDetailsAndFaresViewModel().resetCodeShareData(presentationDataFromIndex, airlineInfo);
            launchDetailsAndFaresPresentation(presentationDataFromIndex, z14, airlineInfo, isFromSponsoredContent ? SponsoredContentActionHandlerKt.getSponsoredFareIndex(presentationDataFromIndex) : 0, isFromSponsoredContent);
            setJourneyDetails(presentationDataFromIndex, z14, airlineInfo, getCollapsedLabelIfFDOEnabled(data));
            onNavigationAction.invoke(presentationDataFromIndex);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void navigateToDetailsAndFares$default(FlightResultsFragment flightResultsFragment, Object obj, boolean z14, Function1 function1, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: com.expedia.flights.results.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return FlightResultsFragment.navigateToDetailsAndFares$lambda$31((FlightsDetailsAndFaresPresentation) obj3);
                }
            };
        }
        flightResultsFragment.navigateToDetailsAndFares(obj, z14, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToDetailsAndFares$lambda$31(FlightsDetailsAndFaresPresentation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void observeCombinedResultsForPackagesToolbar() {
        InterfaceC83962c interfaceC83962cSubscribe = ObservableOld.INSTANCE.combineLatest(getViewModel().getStepIndicatorObservable(), getViewModel().getResultReceived(), new Function2() { // from class: com.expedia.flights.results.d0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightResultsFragment.observeCombinedResultsForPackagesToolbar$lambda$25((EGResult) obj, (FlightsSearchResult) obj2);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.observeCombinedResultsForPackagesToolbar.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<? extends EGResult<StepIndicatorData>, ? extends FlightsSearchResult> pair) {
                String subtitle;
                Pair<NearbyAirportsCardData, NearbyAirportsSheetData> data;
                List<InterfaceViewOnClickListenerC59475d> listM186023c;
                Intrinsics.checkNotNullParameter(pair, "<destruct>");
                EGResult<StepIndicatorData> eGResultM122967a = pair.m122967a();
                FlightsSearchResult flightsSearchResultM122968b = pair.m122968b();
                if (flightsSearchResultM122968b instanceof FlightsSearchResult.SearchSuccessResult) {
                    FlightsSearchResult.SearchSuccessResult searchSuccessResult = (FlightsSearchResult.SearchSuccessResult) flightsSearchResultM122968b;
                    if (GenericExtensionKt.isNotNull(searchSuccessResult.getSearchResult().getToolbarTitle()) && eGResultM122967a.isComplete()) {
                        boolean z14 = false;
                        ToolbarData toolBarData = FlightResultsFragment.this.getViewModel().getToolBarData(false);
                        StepIndicatorData data2 = eGResultM122967a.getData();
                        if (data2 != null && (listM186023c = data2.m186023c()) != null && listM186023c.isEmpty()) {
                            z14 = true;
                        }
                        String title = z14 ? toolBarData.getTitle() : searchSuccessResult.getSearchResult().getToolbarTitle();
                        FlightResultsFragment.this.setSavedToolbar(title);
                        FlightResultsFragment.this.getBinding$flights_release().getUdsToolbar().setToolbarTitle(title);
                        EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>> eGResultM18665f = FlightResultsFragment.this.getViewModel().getPackagesNearbyAirportsLiveData().m18665f();
                        if (((eGResultM18665f == null || (data = eGResultM18665f.getData()) == null) ? null : data.m122970e()) == null || !z14) {
                            subtitle = toolBarData.getSubtitle();
                        } else {
                            subtitle = searchSuccessResult.getSearchResult().getToolbarTitle() + ", " + FlightResultsFragment.this.getViewModel().getToolBarData(true).getSubtitle();
                        }
                        FlightResultsFragment.this.getBinding$flights_release().getUdsToolbar().setToolbarSubtitle(subtitle);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair observeCombinedResultsForPackagesToolbar$lambda$25(EGResult eGResult, FlightsSearchResult flightsSearchResult) {
        return new Pair(eGResult, flightsSearchResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeFlexGridVisibility() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148311(null), 3, null);
    }

    private final void observeFlightsSponsoredContentImpressionAndClick() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C148321(null), 3, null);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C148332(null), 3, null);
    }

    private final void observeListingClicked() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148341(null), 3, null);
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C148352(null), 3, null);
        InterfaceC4149x viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner3), null, null, new C148363(null), 3, null);
    }

    private final void observeNavigateToTripsEvent() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        AbstractC4088e0<Event<TripsAction>> navigateToTrips = getTripsNavigationEventProducer().getNavigateToTrips();
        Intrinsics.m123812g(viewLifecycleOwner);
        navigateToTrips.m18669j(viewLifecycleOwner, new InterfaceC4106k0() { // from class: com.expedia.flights.results.FlightResultsFragment$observeNavigateToTripsEvent$lambda$56$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TripsNavUtils tripsNavUtils = this.this$0.getTripsNavUtils();
                    FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    tripsNavUtils.launchTripsInModalScreen(fragmentActivityRequireActivity, (TripsAction) contentIfNotHandled);
                }
            }
        });
    }

    private final void observePackagesNearbyAirportsResult() {
        getViewModel().getPackagesNearbyAirportsLiveData().m18669j(getViewLifecycleOwner(), new FlightResultsFragment$sam$androidx_lifecycle_Observer$0(this.observerPackagesNearbyAirports));
    }

    private final void observeSearchHandlerStateForFlexGrid() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148371(null), 3, null);
    }

    private final void observeSearchHandlerStateForFlightDetailSideSheet() {
        if (isFlightDetailSideSheetEnabled()) {
            getFlightDetailSideSheetViewModel().setFlightDetailSearchParams(FlightsResultsFragmentViewModel.getFlightsDetailParams$default(getViewModel(), null, 1, null));
            InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148381(null), 3, null);
        }
    }

    private final void observeSearchHandlerStateForUSF() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148391(null), 3, null);
    }

    private final void observeSharedStates() {
        InterfaceC83962c interfaceC83962cSubscribe = getSharedViewModel().getFlightSearchResultSubscription().filter(new InterfaceC88527q() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Pair<Integer, ? extends Result<FlightSearchResponse>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return FlightResultsFragment.this.getLegNumber() == it.m122970e().intValue();
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.2
            @Override // zs3.InterfaceC88525o
            public final Result<FlightSearchResponse> apply(Pair<Integer, ? extends Result<FlightSearchResponse>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.m122971f();
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Result<FlightSearchResponse> searchData) {
                Intrinsics.checkNotNullParameter(searchData, "searchData");
                FlightResultsFragment.this.getViewModel().processFlightsSearchResultResponse(searchData, FlightResultsFragment.this.screenId, FlightResultsFragment.this.getFlightsResultsTracking());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getSharedViewModel().getSearchHandler().getPackagesNearbyAirportsQueryResponseSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.4
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<PackagesNearbyAirportsQuery.Data> eGResult) {
                FlightsResultsFragmentViewModel viewModel = FlightResultsFragment.this.getViewModel();
                Intrinsics.m123812g(eGResult);
                viewModel.processPackagesNearbyAirportsResponse(eGResult);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = getSharedViewModel().getFlightStepIndicatorResultSubscription().filter(new InterfaceC88527q() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.5
            @Override // zs3.InterfaceC88527q
            public final boolean test(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> pair) {
                return FlightResultsFragment.this.getLegNumber() == pair.m122970e().intValue() && pair.m122971f().getData() != null;
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.6
            @Override // zs3.InterfaceC88525o
            public final java.util.Optional<StepIndicatorData> apply(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> pair) {
                return FlightResultsFragment.this.getViewModel().mapToStepIndicatorData(pair.m122971f());
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.observeSharedStates.7
            @Override // zs3.InterfaceC88517g
            public final void accept(java.util.Optional<StepIndicatorData> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FlightResultsFragment.this.getViewModel().processFlightStepIndicatorResult(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C148488(null), 3, null);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C148499(null), 3, null);
    }

    private final void observeSheetFlow() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148501(null), 3, null);
    }

    private final void observeSponsoredContentFlightsBRLDataResult() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C148511(null), 3, null);
    }

    private final void observeSponsoredContentFlightsPlacement() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C148521(null), 3, null);
    }

    private final void observeStepIndicator() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getStepIndicatorObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightResultsFragment.observeStepIndicator.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<StepIndicatorData> eGResult) {
                if (FlightResultsFragment.this.getViewLifecycleOwner().getLifecycle().getState().m18755b(AbstractC4126q.b.STARTED) || !FlightResultsFragment.this.getSharedViewModel().getIsPackageUDPBackButtonEnabled()) {
                    FlightResultsFragment.this.getAdapter().getFlightsResultsAdapterManager().getStepIndicatorDataSubject().onNext(eGResult);
                    FlightResultsFragment.this.getAdapter().notifyItemsChanged(FlightsResultsViewTypes.StepIndicator);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observerPackagesNearbyAirports$lambda$5(FlightResultsFragment flightResultsFragment, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        flightResultsFragment.getAdapter().getFlightsResultsAdapterManager().getPackagesNearbyAirportsDataSubject().onNext(result);
        flightResultsFragment.getAdapter().notifyItemsChanged(FlightsResultsViewTypes.NearbyAirportsCard);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$24(FlightResultsFragment flightResultsFragment, View view) {
        C55921b.m174486c(C74592x.m234673a(flightResultsFragment.getFlightsResultsTracking()), EnumC63456e.f253216e, null, 2, null);
        flightResultsFragment.getViewModel().navigateToSortAndFilter();
        flightResultsFragment.getViewModel().getAccessibilityProvider().setLastItemFocused(new ViewType.Widget(view.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onResultReceived(FlightsSearch flightsSearch) {
        FlightsResultsShareData shareData;
        C3714c c3714c = new C3714c();
        c3714c.m16089m(requireContext(), C14424R.layout.results_fragment_on_result);
        updateLegZeroResultsLoaded(true);
        ViewParent parent = getBinding$flights_release().getInterstitialAdView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(getBinding$flights_release().getInterstitialAdView());
        }
        C21335b c21335b = new C21335b();
        c21335b.m23020q(getBinding$flights_release().getResultRecyclerView(), true);
        C4808g.m23032a(getBinding$flights_release().getResultsLoadingFragment(), c21335b);
        c3714c.m16086i(getBinding$flights_release().getResultsLoadingFragment());
        if (isFSRScrollV2Enabled()) {
            updateRecyclerBounds();
        }
        this.resultReceivedSharedFlow.mo25601h(Boolean.TRUE);
        getAdapter().getFlightsResultsAdapterManager().getDataSubject().onNext(flightsSearch);
        getAdapter().notifyDataSetChanged();
        getAdapter().getFlightsResultsAdapterManager().setupPriceAlertStatusSubscription();
        updateDetailsAndFaresPresentation();
        ConstraintLayout root = getBinding$flights_release().getRoot();
        root.announceForAccessibility(getViewModel().getAccessibilityStringOnResultsReceived());
        root.announceForAccessibility(getViewModel().getAccessibilityStringForSortedBy());
        root.announceForAccessibility(getViewModel().getAccessibilityStringForFilteredBy());
        if (getSharedViewModel().getSearchHandler().isSearchComplete(getLegNumber()) && getSharedViewModel().getIsProgressLoading() && (!shouldShowNewLoadingScreen() || shouldShowInterstitialAd())) {
            finishProgressBarAnimation();
            getSponsoredContentViewModel().trackInterstitialAdImpression();
        }
        setupFilterPill(getBinding$flights_release().getSortAndFilterButton());
        getBinding$flights_release().getUdsToolbar().setNavIconContentDescription(getViewModel().getFlightResultsLoadingAccessibilityString(false));
        showPinnedFlightUnavailabilitySnackBar(getViewModel().getPinnedFlightUnavailableMessaging());
        if (getViewModel().shouldShowShare() && (shareData = getViewModel().getShareData()) != null) {
            addShareData(shareData);
        }
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.SRP_FLIGHTS_DUET_INTEGRATION, false, 2, null)) {
            addQualtricsProperties();
        }
        if (isFSRScrollV2Enabled()) {
            getBinding$flights_release().getFlightsFlexFragmentContainer().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$28(final FlightResultsFragment flightResultsFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        navigateToDetailsAndFares$default(flightResultsFragment, flightResultsFragment.getAdapter().getFlightsResultsAdapterManager().getDataForIndex(bundle.getInt(FlightDetailSideSheetViewModelImpl.FLIGHT_SELECTED_VIEW_POSITION)), false, new Function1() { // from class: com.expedia.flights.results.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightResultsFragment.onViewCreated$lambda$28$lambda$27(this.f52369d, (FlightsDetailsAndFaresPresentation) obj);
            }
        }, 2, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$28$lambda$27(FlightResultsFragment flightResultsFragment, FlightsDetailsAndFaresPresentation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FlightsBoundNavigationAction flightsBoundNavigationAction = DetailsAndFaresExtensionsKt.getFlightsBoundNavigationAction(it);
        if (flightsBoundNavigationAction != null) {
            flightResultsFragment.getSharedViewModel().triggerGreedySearchForNextLeg(flightsBoundNavigationAction, flightResultsFragment.getLegNumber());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$29(FlightResultsFragment flightResultsFragment, ViewType viewType) {
        View childAt = flightResultsFragment.getBinding$flights_release().getResultRecyclerView().getChildAt(((ViewType.ListItem) viewType).getPosition());
        if (childAt != null) {
            childAt.sendAccessibilityEvent(8);
        }
        flightResultsFragment.getBinding$flights_release().getUdsToolbar().enableToolbarAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$30(FlightResultsFragment flightResultsFragment, ViewType viewType) {
        View viewFindViewById = flightResultsFragment.getBinding$flights_release().getRoot().findViewById(((ViewType.Widget) viewType).getId());
        if (viewFindViewById != null) {
            viewFindViewById.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean oneKeyLoyaltyFeatureToggle_delegate$lambda$19(FlightResultsFragment flightResultsFragment) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightResultsFragment.getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null) && (LegNumberKt.isFirstLeg(flightResultsFragment.getLegNumber()) || flightResultsFragment.isFromPackage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OneKeyLoyaltyViewModel oneKeyLoyaltyViewModel_delegate$lambda$11(FlightResultsFragment flightResultsFragment) {
        return (OneKeyLoyaltyViewModel) new C4095g1(flightResultsFragment, flightResultsFragment.getViewModelFactory()).m18687a(OneKeyLoyaltyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshSaveSearchComponent() {
        C33416e.f126056a.m99023f().publish(new C74243i0());
    }

    private final void setDetailsAndFaresData(FlightsDetailsAndFaresPresentation presentationData, boolean isBargainFareOffer, List<FlightsStandardOffer.Airline> airline, Object listingResult) {
        DetailsAndFaresViewModel.setPresentationData$default(getDetailsAndFaresViewModel(), presentationData, getLegNumber(), isBargainFareOffer, 0, null, airline, false, 88, null);
        setJourneyDetails(presentationData, isBargainFareOffer, airline, getCollapsedLabelIfFDOEnabled(listingResult));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setDetailsAndFaresData$default(FlightResultsFragment flightResultsFragment, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, boolean z14, List list, Object obj, int i14, Object obj2) {
        if ((i14 & 4) != 0) {
            list = null;
        }
        flightResultsFragment.setDetailsAndFaresData(flightsDetailsAndFaresPresentation, z14, list, obj);
    }

    private final void setJourneyDetails(FlightsDetailsAndFaresPresentation presentationData, boolean isBargainFareOffer, List<FlightsStandardOffer.Airline> airline, String collapsedLabelIfFDOEnable) {
        String str;
        FlightsJourneyDetailsInformation.Expando expando;
        EgdsTextWrapper egdsTextWrapper;
        EgdsHeading egdsHeading;
        if (!isFlightDetailSideSheetEnabled()) {
            Iterator<T> it = presentationData.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                FlightsJourneyDetailsInformation flightsJourneyDetailsInformation = ((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsJourneyDetailsInformation();
                String collapsedLabel = (flightsJourneyDetailsInformation == null || (expando = flightsJourneyDetailsInformation.getExpando()) == null) ? null : expando.getCollapsedLabel();
                if (collapsedLabel != null) {
                    str = collapsedLabel;
                    break;
                }
            }
        } else {
            str = collapsedLabelIfFDOEnable;
        }
        if (isBargainFareOffer) {
            int i14 = 0;
            for (Object obj : presentationData.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                FlightsJourneyWithDetails flightsJourneyWithDetails = ((FlightsDetailsAndFaresContent.Section) obj).getFlightsDetailsAndFaresSection().getFlightsJourneyWithDetails();
                if (flightsJourneyWithDetails != null) {
                    FlightsJourneyWithDetails.Detail detail = (FlightsJourneyWithDetails.Detail) CollectionsKt.firstOrNull(flightsJourneyWithDetails.m253829a());
                    String text = (detail == null || (egdsTextWrapper = detail.getEgdsTextWrapper()) == null || (egdsHeading = egdsTextWrapper.getEgdsHeading()) == null) ? null : egdsHeading.getText();
                    getSharedViewModel().getFlightsDetailsFragmentDataHandler().setJourneyDetails(i14, new JourneyDetails(flightsJourneyWithDetails.getHeader(), flightsJourneyWithDetails.getSubheader(), text == null ? "" : text, C41063f.m123527n(), null, str));
                }
                i14 = i15;
            }
            return;
        }
        FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo = presentationData.getPreloadedInfo();
        if (preloadedInfo != null) {
            FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler = getSharedViewModel().getFlightsDetailsFragmentDataHandler();
            int legNumber = getLegNumber();
            String header = preloadedInfo.getHeader();
            String str2 = header == null ? "" : header;
            String journeyDate = preloadedInfo.getJourneyDate();
            String str3 = journeyDate == null ? "" : journeyDate;
            String durationAndStops = preloadedInfo.getDurationAndStops();
            String str4 = durationAndStops == null ? "" : durationAndStops;
            if (airline == null) {
                airline = C41063f.m123527n();
            }
            flightsDetailsFragmentDataHandler.setJourneyDetails(legNumber, new JourneyDetails(str2, str3, str4, airline, null, str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setScreenId() {
        /*
            r9 = this;
            com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel r0 = r9.getSharedViewModel()
            com.expedia.bookings.data.flights.FlightSearchParams r0 = r0.getSearchParams()
            if (r0 == 0) goto L57
            com.expedia.bookings.data.flights.FlightSearchParams$TripType r0 = r0.getTripType()
            if (r0 == 0) goto L57
            boolean r1 = r9.isFromPackage()
            if (r1 == 0) goto L21
            com.expedia.flights.results.performance.PackagesFSRKeyComponents r1 = com.expedia.flights.results.performance.PackagesFSRKeyComponents.INSTANCE
            int r2 = r9.getLegNumber()
            com.expedia.performance.tracker.model.ScreenId r0 = r1.getPackagesFlightResultsScreenId(r0, r2)
            goto L29
        L21:
            int r1 = r9.getLegNumber()
            com.expedia.performance.tracker.model.ScreenId r0 = com.expedia.flights.results.performance.FlightResultsKeyComponentsKt.getFlightResultsScreenId(r0, r1)
        L29:
            if (r0 == 0) goto L57
            tj0.c0 r1 = r9.getRumTrackerProvider()
            java.lang.Class r1 = r1.getClass()
            r1.hashCode()
            tj0.c0 r1 = r9.getRumTrackerProvider()
            tj0.f0 r2 = new tj0.f0
            java.lang.String r3 = r0.getId()
            java.lang.String r4 = r0.getId()
            com.expedia.flights.results.FlightsResultsFragmentViewModel r5 = r9.getViewModel()
            java.util.List r5 = r5.getKeyComponentIDs(r0)
            r7 = 8
            r8 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r1.trackEvent(r2)
            goto L58
        L57:
            r0 = 0
        L58:
            r9.screenId = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightResultsFragment.setScreenId():void");
    }

    private final void setUpFloatingLoader() {
        DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(getViewModel().getFloatingLoaderSubject(), getBinding$flights_release().getHotelDetailsFloatingLoader()), this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpQuickFilter() {
        FlightsQuickFilterViewModelImpl flightsQuickFilterViewModelImpl = new FlightsQuickFilterViewModelImpl(getSharedViewModel().getSearchHandler(), getLegNumber(), getFlightsNavigationSource());
        if (flightsQuickFilterViewModelImpl.getQuickAccessFilters().m97514a().isEmpty()) {
            getBinding$flights_release().getSortAndFilterButton().setVisibility(0);
            getBinding$flights_release().getSortAndFilterButton().setEnabled(true);
            return;
        }
        getBinding$flights_release().getSortAndFilterButton().setVisibility(8);
        if (!isFSRScrollV2Enabled()) {
            FlightsResultsAdapter.addQuickFilter$default(getAdapter(), null, 1, null);
            getBinding$flights_release().getResultRecyclerView().addOnScrollListener(this.quickFilterViewScrollListener);
            createStickyQuickFiltersView(flightsQuickFilterViewModelImpl);
        } else {
            final StickyHeaderItemDecorator stickyHeaderItemDecorator = new StickyHeaderItemDecorator(getAdapter(), new Function1() { // from class: com.expedia.flights.results.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlightResultsFragment.setUpQuickFilter$lambda$36(this.f52151d, ((Boolean) obj).booleanValue());
                }
            });
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            getAdapter().addQuickFilter(new Function0() { // from class: com.expedia.flights.results.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FlightResultsFragment.setUpQuickFilter$lambda$38(booleanRef, this, stickyHeaderItemDecorator);
                }
            });
            createStickyQuickFiltersViewV2(flightsQuickFilterViewModelImpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpQuickFilter$lambda$36(FlightResultsFragment flightResultsFragment, boolean z14) {
        if (z14) {
            if (flightResultsFragment.getBinding$flights_release().getStickyQuickFiltersContainer().getVisibility() == 8) {
                flightResultsFragment.getBinding$flights_release().getStickyQuickFiltersContainer().setVisibility(0);
            }
        } else if (flightResultsFragment.getBinding$flights_release().getStickyQuickFiltersContainer().getVisibility() == 0) {
            flightResultsFragment.getBinding$flights_release().getStickyQuickFiltersContainer().setVisibility(8);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpQuickFilter$lambda$38(Ref.BooleanRef booleanRef, FlightResultsFragment flightResultsFragment, StickyHeaderItemDecorator stickyHeaderItemDecorator) {
        if (!booleanRef.f160321d) {
            RecyclerView resultRecyclerView = flightResultsFragment.getBinding$flights_release().getResultRecyclerView();
            resultRecyclerView.removeItemDecoration(stickyHeaderItemDecorator);
            stickyHeaderItemDecorator.updateCurrentStickyHolder(flightResultsFragment.getAdapter().onCreateHeaderViewHolder(resultRecyclerView));
            resultRecyclerView.addItemDecoration(stickyHeaderItemDecorator);
            booleanRef.f160321d = true;
        }
        return Unit.f159932a;
    }

    private final void setUpRecyclerView() {
        getBinding$flights_release().getResultRecyclerView().setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        FlightsResultsAdapter adapter = getAdapter();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        adapter.setUpFragmentManager(childFragmentManager);
        getAdapter().getFlightsResultsAdapterManager().setFlightsNavigationSource(getFlightsNavigationSource());
        getBinding$flights_release().getResultRecyclerView().setAdapter(getAdapter());
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_HORIZONTAL_FARE_CAROUSEL, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_MULTI_PRICE_DISPLAY, false, 2, null)) {
            RecyclerView resultRecyclerView = getBinding$flights_release().getResultRecyclerView();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            resultRecyclerView.addItemDecoration(new FlightsResultsDividerItemDecoration(contextRequireContext));
        }
    }

    private final void setUpSponsoredContentLazyLoadHandling() {
        getSponsoredContentViewModel().resetLazyFetchData();
        getBinding$flights_release().getResultRecyclerView().addOnScrollListener(this.brlLazyLoadScrollListener);
        getSponsoredContentViewModel().observeSponsoredContentEligibleForLazyFetch();
    }

    private final void setUpToolBar() {
        ToolbarData toolBarData = getViewModel().getToolBarData(false);
        if (!isFromPackage()) {
            getBinding$flights_release().getUdsToolbar().setToolbarTitle(toolBarData.getTitle());
            getBinding$flights_release().getUdsToolbar().setToolbarSubtitle(toolBarData.getSubtitle());
        }
        if (this.showCloseButton) {
            UDSToolbar udsToolbar = getBinding$flights_release().getUdsToolbar();
            Context context = getContext();
            udsToolbar.setNavIcon(context != null ? context.getDrawable(C18515R.drawable.icon__close) : null);
            UDSToolbar udsToolbar2 = getBinding$flights_release().getUdsToolbar();
            Context context2 = getContext();
            udsToolbar2.setNavIconContentDescription(context2 != null ? context2.getString(C9671R.string.toolbar_nav_icon_close_cont_desc) : null);
        }
        getBinding$flights_release().getUdsToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlightResultsFragment.setUpToolBar$lambda$64(this.f52161d, view);
            }
        });
        getBinding$flights_release().getUdsToolbar().getRightActionMenu().removeAllViews();
        addShareButtonOnToolbar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpToolBar$lambda$64(FlightResultsFragment flightResultsFragment, View view) {
        flightResultsFragment.getSharedViewModel().resetStepIndicatorJCIDForPreviousLeg(flightResultsFragment.getLegNumber());
        flightResultsFragment.requireActivity().onBackPressed();
        flightResultsFragment.updateLegZeroResultsLoaded(false);
    }

    private final void setupBookingServicingCards() {
        String obid = getSharedViewModel().getSearchHandler().getObid();
        if (obid == null || obid.length() == 0) {
            return;
        }
        getAdapter().addBookingServicingCard();
    }

    private final void setupDetailsAndFaresComposeView() {
        final FareCardPaddingConfig fareCardPaddingConfig;
        View viewById = getBinding$flights_release().getRoot().getViewById(C14424R.id.details_and_fares_dialog_compose_view);
        if (viewById != null) {
            getBinding$flights_release().getRoot().removeView(viewById);
        }
        if (isPaddingOptimisationDnfEnabled()) {
            int i14 = C18515R.dimen.spacing__2x;
            fareCardPaddingConfig = new FareCardPaddingConfig(i14, C18515R.dimen.spacing__4x, i14);
        } else {
            fareCardPaddingConfig = null;
        }
        ConstraintLayout root = getBinding$flights_release().getRoot();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setId(C14424R.id.details_and_fares_dialog_compose_view);
        composeView.setContent(C76975c.m241306c(-888839014, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$setupDetailsAndFaresComposeView$2$1$1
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
                    C3049b.m12472S(-888839014, i15, -1, "com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1962)");
                }
                final FlightResultsFragment flightResultsFragment = this.this$0;
                final FareCardPaddingConfig fareCardPaddingConfig2 = fareCardPaddingConfig;
                kotlin.Function0.m31514c(C76975c.m241308e(-1791638641, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$setupDetailsAndFaresComposeView$2$1$1.1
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
                            C3049b.m12472S(-1791638641, i16, -1, "com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1963)");
                        }
                        interfaceC3048a2.mo12271u(1718030506);
                        FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = flightResultsFragment2.getDialogStateProvider().getDialogState();
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
                        interfaceC3048a2.mo12262r();
                        C33416e c33416e = C33416e.f126056a;
                        final FlightResultsFragment flightResultsFragment3 = flightResultsFragment;
                        final FareCardPaddingConfig fareCardPaddingConfig3 = fareCardPaddingConfig2;
                        c33416e.m99020b(C76975c.m241308e(2015606503, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.2.1.1.1.1

                            /* compiled from: FlightResultsFragment.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.flights.results.FlightResultsFragment$setupDetailsAndFaresComposeView$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C894721 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ SnapshotStateMap<String, Boolean> $dialogState;
                                final /* synthetic */ FareCardPaddingConfig $fareCardPaddingConfig;
                                final /* synthetic */ FlightResultsFragment this$0;

                                public C894721(FlightResultsFragment flightResultsFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, FareCardPaddingConfig fareCardPaddingConfig) {
                                    this.this$0 = flightResultsFragment;
                                    this.$dialogState = snapshotStateMap;
                                    this.$fareCardPaddingConfig = fareCardPaddingConfig;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(FlightResultsFragment flightResultsFragment, int i14) throws Throwable {
                                    flightResultsFragment.handleCodeShareSelection(i14);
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
                                        C3049b.m12472S(-129025069, i14, -1, "com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1966)");
                                    }
                                    DetailsAndFaresResultsVM detailsAndFaresViewModel = this.this$0.getDetailsAndFaresViewModel();
                                    SnapshotStateMap<String, Boolean> snapshotStateMap = this.$dialogState;
                                    InterfaceC24057e1 flightsLinkLauncher = this.this$0.getFlightsLinkLauncher();
                                    FareCardPaddingConfig fareCardPaddingConfig = this.$fareCardPaddingConfig;
                                    interfaceC3048a.mo12271u(-1750096964);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final FlightResultsFragment flightResultsFragment = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004d: CONSTRUCTOR (r3v1 'objMo12199O' java.lang.Object) = (r9v1 'flightResultsFragment' com.expedia.flights.results.FlightResultsFragment A[DONT_INLINE]) A[MD:(com.expedia.flights.results.FlightResultsFragment):void (m)] (LINE:12) call: com.expedia.flights.results.h0.<init>(com.expedia.flights.results.FlightResultsFragment):void type: CONSTRUCTOR in method: com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.2.1.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.results.h0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            this = this;
                                            r0 = r11 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L10
                                            boolean r0 = r10.mo12229d()
                                            if (r0 != 0) goto Lc
                                            goto L10
                                        Lc:
                                            r10.mo12256p()
                                            return
                                        L10:
                                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r0 == 0) goto L1f
                                            r0 = -1
                                            java.lang.String r1 = "com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1966)"
                                            r2 = -129025069(0xfffffffff84f3bd3, float:-1.6812794E34)
                                            androidx.compose.runtime.C3049b.m12472S(r2, r11, r0, r1)
                                        L1f:
                                            com.expedia.flights.results.FlightResultsFragment r11 = r9.this$0
                                            com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM r0 = com.expedia.flights.results.FlightResultsFragment.access$getDetailsAndFaresViewModel(r11)
                                            y0.x<java.lang.String, java.lang.Boolean> r1 = r9.$dialogState
                                            com.expedia.flights.results.FlightResultsFragment r11 = r9.this$0
                                            e52.e1 r2 = r11.getFlightsLinkLauncher()
                                            h52.d r4 = r9.$fareCardPaddingConfig
                                            r11 = -1750096964(0xffffffff97afa3bc, float:-1.1350442E-24)
                                            r10.mo12271u(r11)
                                            com.expedia.flights.results.FlightResultsFragment r11 = r9.this$0
                                            boolean r11 = r10.mo12203Q(r11)
                                            com.expedia.flights.results.FlightResultsFragment r9 = r9.this$0
                                            java.lang.Object r3 = r10.mo12199O()
                                            if (r11 != 0) goto L4b
                                            androidx.compose.runtime.a$a r11 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r11 = r11.m12453a()
                                            if (r3 != r11) goto L53
                                        L4b:
                                            com.expedia.flights.results.h0 r3 = new com.expedia.flights.results.h0
                                            r3.<init>(r9)
                                            r10.mo12187I(r3)
                                        L53:
                                            r5 = r3
                                            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                                            r10.mo12262r()
                                            int r9 = h52.FareCardPaddingConfig.f117529d
                                            int r9 = r9 << 12
                                            r7 = r9 | 48
                                            r8 = 8
                                            r3 = 0
                                            r6 = r10
                                            com.expedia.flights.detailsAndFares.view.DetailsAndFaresWrapperKt.DetailsAndFaresWrapper(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                            boolean r9 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r9 == 0) goto L6f
                                            androidx.compose.runtime.C3049b.m12471R()
                                        L6f:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightResultsFragment$setupDetailsAndFaresComposeView$2$1$1.C148551.AnonymousClass1.C894721.invoke(androidx.compose.runtime.a, int):void");
                                    }
                                }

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
                                        C3049b.m12472S(2015606503, i17, -1, "com.expedia.flights.results.FlightResultsFragment.setupDetailsAndFaresComposeView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1965)");
                                    }
                                    C66903q.m209707F(flightResultsFragment3.getFlightsResultsTracking(), C76975c.m241308e(-129025069, true, new C894721(flightResultsFragment3, snapshotStateMap, fareCardPaddingConfig3), interfaceC3048a3, 54), interfaceC3048a3, 48);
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

        private final void setupFilterPill(UDSButton filter) {
            int filterCount = getViewModel().getFilterCount();
            filter.setText(getViewModel().getFilterTitle());
            filter.setContentDescription(getViewModel().getFilterAccessibilityMessage());
            Drawable iconDrawable = getViewModel().getIconDrawable();
            if (iconDrawable != null) {
                filter.setIconDrawable(iconDrawable);
            }
            if (filterCount == 0) {
                filter.setBadgeText("");
                filter.showIconDrawable(true);
            } else {
                filter.setBadgeText(String.valueOf(filterCount));
                filter.showIconDrawable(false);
            }
        }

        private final void setupGrowthShareButton() {
            View viewInflate = View.inflate(getContext(), C10001R.layout.growth_share_button, null);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.GrowthShareButton");
            GrowthShareButton growthShareButton = (GrowthShareButton) viewInflate;
            this.shareButton = growthShareButton;
            if (growthShareButton != null) {
                ShareToolbarExtensionKt.addShareToolbar(getBinding$flights_release().getUdsToolbar(), "", "", getGrowthShareViewModel(), growthShareButton);
                growthShareButton.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.flights.results.FlightResultsFragment$setupGrowthShareButton$lambda$67$$inlined$doOnViewDetach$1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View v14) {
                        Intrinsics.checkNotNullParameter(v14, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View v14) {
                        Intrinsics.checkNotNullParameter(v14, "v");
                        this.this$0.getBinding$flights_release().getUdsToolbar().getRightActionMenu().removeAllViews();
                    }
                });
            }
        }

        private final void setupNavigationEvents() {
            C84086k.m264625d(C4151y.m18797a(this), null, null, new C148561(null), 3, null);
        }

        private final void setupPriceInsightsCard() {
            if (showSaveSearch()) {
                String obid = getSharedViewModel().getSearchHandler().getObid();
                if (obid == null || obid.length() == 0) {
                    this.priceInsightsViewModel = (PriceInsightsViewModel) new C4095g1(this, getViewModelFactory()).m18687a(PriceInsightsViewModel.class);
                    this.priceInsightsToggleViewModelImpl = (PriceInsightsToggleViewModelImpl) new C4095g1(this, getViewModelFactory()).m18687a(PriceInsightsToggleViewModelImpl.class);
                    getAdapter().addPriceInsightsCard();
                }
            }
        }

        private final boolean shouldShowInterstitialAd() {
            if (isFromPackage()) {
                return (getSharedViewModel().getPackageType() == ak2.f187878g || getSharedViewModel().getPackageType() == ak2.f187880i) ? isPackagesPathInterstitialAdEnabledForCars() : isPackagesPathInterstitialAdEnabled();
            }
            return false;
        }

        private final boolean shouldShowNewLoadingScreen() {
            return isFromPackage() && getSharedViewModel().getPackageLoadingScreenTracker().hasNotSeen(PkgLoadingScreen.FSR);
        }

        private final boolean shouldShowOneKeyLoyaltyCard() {
            String obid = getSharedViewModel().getSearchHandler().getObid();
            if (obid == null || obid.length() == 0) {
                return getOneKeyLoyaltyFeatureToggle();
            }
            return false;
        }

        private final void showInterstitialAd(boolean isFromPackages) {
            getNonFatalLogger().log("Instance ID: Show Interstitial Ad: FlightSearchHandler - " + getSharedViewModel().getSearchHandler().getClass().hashCode());
            final SponsoredContentContextInput sponsoredContentContext = getSponsoredContentViewModel().getSponsoredContentContext(getSharedViewModel().getSearchHandler().getFlightSearchQueryParams(), isFromPackages);
            if (sponsoredContentContext != null) {
                getBinding$flights_release().getInterstitialAdView().setVisibility(0);
                getBinding$flights_release().getAirplaneAnimation().setVisibility(8);
                getBinding$flights_release().getSearchingFlights().setVisibility(8);
                getBinding$flights_release().getInterstitialAdView().setContent(C76975c.m241306c(547859520, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$showInterstitialAd$1$1$1$1

                    /* compiled from: FlightResultsFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.flights.results.FlightResultsFragment$showInterstitialAd$1$1$1$1$1 */
                    public static final class C148581 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ SponsoredContentContextInput $sponsoredContentContextInput;
                        final /* synthetic */ FlightResultsFragment this$0;

                        public C148581(SponsoredContentContextInput sponsoredContentContextInput, FlightResultsFragment flightResultsFragment) {
                            this.$sponsoredContentContextInput = sponsoredContentContextInput;
                            this.this$0 = flightResultsFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(FlightResultsFragment flightResultsFragment, AbstractC37958f action) {
                            Intrinsics.checkNotNullParameter(action, "action");
                            flightResultsFragment.handleSponsoredContentAction(action);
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
                                C3049b.m12472S(-996907430, i14, -1, "com.expedia.flights.results.FlightResultsFragment.showInterstitialAd.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1327)");
                            }
                            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
                            SponsoredContentContextInput sponsoredContentContextInput = this.$sponsoredContentContextInput;
                            final FlightResultsFragment flightResultsFragment = this.this$0;
                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
                            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.getInserting()) {
                                interfaceC3048a.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                            C2024l c2024l = C2024l.f10204a;
                            InterstitialAdVariants interstitialAdVariants = new InterstitialAdVariants(true);
                            interfaceC3048a.mo12271u(-2026450714);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(flightResultsFragment);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00d7: CONSTRUCTOR (r3v9 'objMo12199O' java.lang.Object) = (r0v1 'flightResultsFragment' com.expedia.flights.results.FlightResultsFragment A[DONT_INLINE]) A[MD:(com.expedia.flights.results.FlightResultsFragment):void (m)] (LINE:32) call: com.expedia.flights.results.j0.<init>(com.expedia.flights.results.FlightResultsFragment):void type: CONSTRUCTOR in method: com.expedia.flights.results.FlightResultsFragment$showInterstitialAd$1$1$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.results.j0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 25 more
                                    */
                                /*
                                    Method dump skipped, instructions count: 274
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightResultsFragment$showInterstitialAd$1$1$1$1.C148581.invoke(androidx.compose.runtime.a, int):void");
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
                                C3049b.m12472S(547859520, i14, -1, "com.expedia.flights.results.FlightResultsFragment.showInterstitialAd.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1326)");
                            }
                            kotlin.Function0.m31516e(C76975c.m241308e(-996907430, true, new C148581(sponsoredContentContext, this), interfaceC3048a, 54), interfaceC3048a, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
                }
            }

            private final void showPinnedFlightUnavailabilitySnackBar(String message) {
                if (message == null || message.length() == 0) {
                    return;
                }
                Snackbar snackbarM51575o0 = Snackbar.m51575o0(getBinding$flights_release().getFooter(), message, 0);
                Intrinsics.checkNotNullExpressionValue(snackbarM51575o0, "make(...)");
                snackbarM51575o0.m51527J().setBackgroundColor(C0149a.getColor(requireContext(), C18515R.color.neutral__black));
                snackbarM51575o0.mo51544a0();
            }

            private final boolean showSaveSearch() {
                if (getSharedViewModel().getSearchHandler().getShoppingContextInput(getLegNumber()) != null || !LegNumberKt.isFirstLeg(getLegNumber())) {
                    return false;
                }
                FlightSearchParams searchParams = getSharedViewModel().getSearchParams();
                return (searchParams != null ? searchParams.getTripType() : null) != FlightSearchParams.TripType.MULTI_DEST;
            }

            private final void showShareButton() {
                if (!getViewModel().shouldShowShare() || getViewModel().shouldUseSSSButton()) {
                    return;
                }
                getGrowthShareViewModel().updateScreenState(ShareScreenState.FLIGHT_SEARCH);
                getGrowthShareViewModel().setupSubscribe();
                GrowthShareButton growthShareButton = this.shareButton;
                if (growthShareButton != null) {
                    ShareToolbarExtensionKt.attachShareButton(getBinding$flights_release().getUdsToolbar(), getGrowthShareViewModel(), growthShareButton);
                }
                FlightsResultsShareData shareData = getViewModel().getShareData();
                if (shareData != null) {
                    addShareData(shareData);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @SuppressLint({"CoroutineCreationDuringComposition"})
            public final void showSnackbar(final PriceInsightsEGDSToastData data) {
                ComposeView snackbarView;
                ResultsOnLoadingViewBinding resultsOnLoadingViewBinding = this._binding;
                if (resultsOnLoadingViewBinding == null || (snackbarView = resultsOnLoadingViewBinding.getSnackbarView()) == null) {
                    return;
                }
                snackbarView.setContent(C76975c.m241306c(1708281661, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.showSnackbar.1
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
                            C3049b.m12472S(1708281661, i14, -1, "com.expedia.flights.results.FlightResultsFragment.showSnackbar.<anonymous> (FlightResultsFragment.kt:1581)");
                        }
                        final PriceInsightsEGDSToastData priceInsightsEGDSToastData = data;
                        final FlightResultsFragment flightResultsFragment = this;
                        C2840y1.m11355a(null, null, null, C76975c.m241308e(1713800169, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.showSnackbar.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                Pair pair;
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1713800169, i15, -1, "com.expedia.flights.results.FlightResultsFragment.showSnackbar.<anonymous>.<anonymous> (FlightResultsFragment.kt:1582)");
                                }
                                final C2749h3 c2749h3 = new C2749h3();
                                Object objMo12199O = interfaceC3048a2.mo12199O();
                                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                if (objMo12199O == companion.m12453a()) {
                                    Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a2));
                                    interfaceC3048a2.mo12187I(c53498u);
                                    objMo12199O = c53498u;
                                }
                                InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                                String buttonLabel = priceInsightsEGDSToastData.getButtonLabel();
                                if (buttonLabel != null) {
                                    EnumC2739f3 enumC2739f3 = priceInsightsEGDSToastData.getAutoDismissWithCTA() ? EnumC2739f3.Long : EnumC2739f3.Indefinite;
                                    pair = buttonLabel.length() > 12 ? new Pair(EnumC68193r.f272844f, enumC2739f3) : new Pair(EnumC68193r.f272843e, enumC2739f3);
                                } else {
                                    pair = new Pair(EnumC68193r.f272842d, EnumC2739f3.Short);
                                }
                                final EnumC68193r enumC68193r = (EnumC68193r) pair.m122967a();
                                EnumC2739f3 enumC2739f32 = (EnumC2739f3) pair.m122968b();
                                C21575f.m63405d(null, C76975c.m241308e(421142965, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.showSnackbar.1.1.3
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
                                            C3049b.m12472S(421142965, i16, -1, "com.expedia.flights.results.FlightResultsFragment.showSnackbar.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1596)");
                                        }
                                        C18467w0.m46480b(null, c2749h3, enumC68193r, interfaceC3048a3, 0, 1);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a2, 54), interfaceC3048a2, 48, 1);
                                PriceInsightsEGDSToastData priceInsightsEGDSToastData2 = priceInsightsEGDSToastData;
                                interfaceC3048a2.mo12271u(-779933711);
                                boolean zMo12203Q = interfaceC3048a2.mo12203Q(priceInsightsEGDSToastData) | interfaceC3048a2.mo12203Q(flightResultsFragment);
                                PriceInsightsEGDSToastData priceInsightsEGDSToastData3 = priceInsightsEGDSToastData;
                                FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                    objMo12199O2 = new FlightResultsFragment$showSnackbar$1$1$4$1(priceInsightsEGDSToastData3, flightResultsFragment2, null);
                                    interfaceC3048a2.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a2.mo12262r();
                                C90423g0.m167427g(priceInsightsEGDSToastData2, (Function2) objMo12199O2, interfaceC3048a2, PriceInsightsEGDSToastData.f177880g);
                                interfaceC3048a2.mo12271u(-779927807);
                                boolean zMo12268t = interfaceC3048a2.mo12268t(c2749h3) | interfaceC3048a2.mo12203Q(priceInsightsEGDSToastData) | interfaceC3048a2.mo12268t(enumC2739f32) | interfaceC3048a2.mo12203Q(flightResultsFragment);
                                PriceInsightsEGDSToastData priceInsightsEGDSToastData4 = priceInsightsEGDSToastData;
                                FlightResultsFragment flightResultsFragment3 = flightResultsFragment;
                                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                                if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                                    Object flightResultsFragment$showSnackbar$1$1$5$1 = new FlightResultsFragment$showSnackbar$1$1$5$1(c2749h3, priceInsightsEGDSToastData4, enumC2739f32, flightResultsFragment3, null);
                                    interfaceC3048a2.mo12187I(flightResultsFragment$showSnackbar$1$1$5$1);
                                    objMo12199O3 = flightResultsFragment$showSnackbar$1$1$5$1;
                                }
                                interfaceC3048a2.mo12262r();
                                C84086k.m264625d(coroutineScope, null, null, (Function2) objMo12199O3, 3, null);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 3072, 7);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final SponsoredContentViewModelImpl sponsoredContentViewModel_delegate$lambda$14(FlightResultsFragment flightResultsFragment) {
                SponsoredContentViewModelImpl sponsoredContentViewModelImpl = (SponsoredContentViewModelImpl) new C4095g1(flightResultsFragment, flightResultsFragment.getViewModelFactory()).m18687a(SponsoredContentViewModelImpl.class);
                sponsoredContentViewModelImpl.setLegNumber(flightResultsFragment.getLegNumber());
                sponsoredContentViewModelImpl.setScreenId(flightResultsFragment.screenId);
                sponsoredContentViewModelImpl.setIsFromPackage(flightResultsFragment.isFromPackage());
                return sponsoredContentViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void trackSliceError() {
                getFlightsResultsTracking().trackImpression(new FlightsAnalytics(FlightsConstants.FLIGHTS_SR_PAGINATION_ERROR_RFFR, FlightsConstants.FLIGHTS_SR_PAGINATION_ERROR_LINK_NAME));
            }

            private final void updateDetailsAndFaresPresentation() {
                String dialogId = getDetailsAndFaresViewModel().getDialogId();
                if (dialogId == null || !Intrinsics.m123810e(getDialogStateProvider().getDialogState().get(dialogId), Boolean.TRUE)) {
                    return;
                }
                InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148601(null), 3, null);
            }

            private final void updateLegZeroResultsLoaded(boolean areLegZeroResultsLoaded) {
                if (LegNumberKt.isFirstLeg(getLegNumber())) {
                    getSharedViewModel().getSearchHandler().setAreLegZeroResultsLoaded$flights_release(areLegZeroResultsLoaded);
                }
            }

            private final void updateRecyclerBounds() {
                ConstraintLayout resultsContainer = getBinding$flights_release().getResultsContainer();
                if (resultsContainer != null) {
                    C3714c c3714c = new C3714c();
                    c3714c.m16090n(resultsContainer);
                    c3714c.m16088l(getBinding$flights_release().getResultRecyclerView().getId(), 3);
                    c3714c.m16093q(getBinding$flights_release().getResultRecyclerView().getId(), 3, 0, 3);
                    C21335b c21335b = new C21335b();
                    c21335b.m23020q(getBinding$flights_release().getResultRecyclerView(), true);
                    C4808g.m23032a(resultsContainer, c21335b);
                    c3714c.m16086i(resultsContainer);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final FlightsResultsFragmentViewModel viewModel_delegate$lambda$1(FlightResultsFragment flightResultsFragment) {
                FlightsResultsFragmentViewModel flightsResultsFragmentViewModel = (FlightsResultsFragmentViewModel) new C4095g1(flightResultsFragment, flightResultsFragment.getViewModelFactory()).m18687a(FlightsResultsFragmentViewModel.class);
                flightsResultsFragmentViewModel.setIsFromPackage(flightResultsFragment.getSharedViewModel().getPackageType() != ak2.f187883l);
                flightsResultsFragmentViewModel.setLegNumber(flightResultsFragment.getLegNumber());
                flightsResultsFragmentViewModel.setFlightSearchParam(flightResultsFragment.getSharedViewModel().getSearchParams());
                flightsResultsFragmentViewModel.setShoppingContextInput(flightResultsFragment.getSharedViewModel().getSearchHandler().getShoppingContextInput(flightResultsFragment.getLegNumber()));
                return flightsResultsFragmentViewModel;
            }

            public final void FlightsFlexSearchV2CardWrapper(InterfaceC3048a interfaceC3048a, final int i14) {
                int i15;
                InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1709587487);
                if ((i14 & 6) == 0) {
                    i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
                } else {
                    i15 = i14;
                }
                if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                    interfaceC3048aMo12172C.mo12256p();
                } else {
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1709587487, i15, -1, "com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper (FlightResultsFragment.kt:1167)");
                    }
                    kotlin.Function0.m31514c(C76975c.m241308e(-19087286, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper.1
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
                                C3049b.m12472S(-19087286, i16, -1, "com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper.<anonymous> (FlightResultsFragment.kt:1169)");
                            }
                            FlightsResultsTracking flightsResultsTracking = FlightResultsFragment.this.getFlightsResultsTracking();
                            final FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                            C66903q.m209707F(flightsResultsTracking, C76975c.m241308e(220650462, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper.1.1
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
                                        C3049b.m12472S(220650462, i17, -1, "com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper.<anonymous>.<anonymous> (FlightResultsFragment.kt:1170)");
                                    }
                                    C33416e c33416e = C33416e.f126056a;
                                    final FlightResultsFragment flightResultsFragment2 = flightResultsFragment;
                                    c33416e.m99020b(C76975c.m241308e(1680108854, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper.1.1.1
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
                                                C3049b.m12472S(1680108854, i18, -1, "com.expedia.flights.results.FlightResultsFragment.FlightsFlexSearchV2CardWrapper.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1171)");
                                            }
                                            ScreenId screenId = flightResultsFragment2.screenId;
                                            String id4 = screenId != null ? screenId.getId() : null;
                                            if (id4 == null) {
                                                id4 = "";
                                            }
                                            String str = id4;
                                            FlightsFlexSearchV2CardState flightsFlexSearchV2CardState = (FlightsFlexSearchV2CardState) C53493s2.m167615b(flightResultsFragment2.getFlexGridViewModel().getUiState(), null, interfaceC3048a4, 0, 1).getValue();
                                            InterfaceC72640c0 rumTrackerProvider = flightResultsFragment2.getRumTrackerProvider();
                                            EnumC7468c enumC7468c = EnumC7468c.f38595h;
                                            rumTrackerProvider.trackEvent(new ComponentStart(str, enumC7468c.getRawValue(), null, 4, null));
                                            if (flightsFlexSearchV2CardState instanceof FlightsFlexSearchV2CardState.Loading) {
                                                interfaceC3048a4.mo12271u(1381228468);
                                                C42949l.m135484v(interfaceC3048a4, 0);
                                                interfaceC3048a4.mo12262r();
                                            } else if (flightsFlexSearchV2CardState instanceof FlightsFlexSearchV2CardState.Loaded) {
                                                interfaceC3048a4.mo12271u(1381382693);
                                                flightResultsFragment2.ShowFlexLoadedState(((FlightsFlexSearchV2CardState.Loaded) flightsFlexSearchV2CardState).getResult(), null, interfaceC3048a4, FlightsFlexibleDiscoverySearchQuery.FlexibleSearch.f27302e, 2);
                                                flightResultsFragment2.getRumTrackerProvider().trackEvent(new ComponentReadyForInteraction(str, enumC7468c.getRawValue(), 0, null, 12, null));
                                                interfaceC3048a4.mo12262r();
                                            } else if (flightsFlexSearchV2CardState instanceof FlightsFlexSearchV2CardState.LoadedWithCheapestPrice) {
                                                interfaceC3048a4.mo12271u(1381906841);
                                                FlightsFlexSearchV2CardState.LoadedWithCheapestPrice loadedWithCheapestPrice = (FlightsFlexSearchV2CardState.LoadedWithCheapestPrice) flightsFlexSearchV2CardState;
                                                flightResultsFragment2.ShowFlexLoadedState(loadedWithCheapestPrice.getResult(), loadedWithCheapestPrice.getCheapestPrice(), interfaceC3048a4, FlightsFlexibleDiscoverySearchQuery.FlexibleSearch.f27302e, 0);
                                                flightResultsFragment2.getRumTrackerProvider().trackEvent(new ComponentReadyForInteraction(str, enumC7468c.getRawValue(), 0, null, 12, null));
                                                interfaceC3048a4.mo12262r();
                                            } else {
                                                if (!(flightsFlexSearchV2CardState instanceof FlightsFlexSearchV2CardState.Error)) {
                                                    interfaceC3048a4.mo12271u(1152933469);
                                                    interfaceC3048a4.mo12262r();
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                interfaceC3048a4.mo12271u(1382424727);
                                                interfaceC3048a4.mo12262r();
                                                flightResultsFragment2.getRumTrackerProvider().trackEvent(new ComponentFailed(str, enumC7468c.getRawValue(), 0, ((FlightsFlexSearchV2CardState.Error) flightsFlexSearchV2CardState).getThrowable(), null, 20, null));
                                                flightResultsFragment2.onError();
                                            }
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
                    }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlightResultsFragment.FlightsFlexSearchV2CardWrapper$lambda$47(this.f52359d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public final void ShowFlexLoadedState(@NotNull FlightsFlexibleDiscoverySearchQuery.FlexibleSearch result, String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
                int i16;
                final FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch;
                final String str2;
                Intrinsics.checkNotNullParameter(result, "result");
                InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1078612108);
                if ((i15 & 1) != 0) {
                    i16 = i14 | 6;
                } else if ((i14 & 6) == 0) {
                    i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
                } else {
                    i16 = i14;
                }
                int i17 = i15 & 2;
                if (i17 != 0) {
                    i16 |= 48;
                } else if ((i14 & 48) == 0) {
                    i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
                }
                if ((i15 & 4) != 0) {
                    i16 |= 384;
                } else if ((i14 & 384) == 0) {
                    i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
                }
                if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
                    interfaceC3048aMo12172C.mo12256p();
                    str2 = str;
                    flexibleSearch = result;
                } else {
                    if (i17 != 0) {
                        str = null;
                    }
                    String str3 = str;
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1078612108, i16, -1, "com.expedia.flights.results.FlightResultsFragment.ShowFlexLoadedState (FlightResultsFragment.kt:1224)");
                    }
                    String titleAccessibility = result.getTitleAccessibility();
                    interfaceC3048aMo12172C.mo12271u(1687437149);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function2() { // from class: com.expedia.flights.results.v
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FlightResultsFragment.ShowFlexLoadedState$lambda$49$lambda$48(this.f52361d, (Date) obj, (Date) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C42949l.m135478p(result, titleAccessibility, str3, (Function2) objMo12199O, interfaceC3048aMo12172C, FlightsFlexibleDiscoverySearchQuery.FlexibleSearch.f27302e | (i16 & 14) | ((i16 << 3) & 896));
                    flexibleSearch = result;
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    str2 = str3;
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlightResultsFragment.ShowFlexLoadedState$lambda$50(this.f52364d, flexibleSearch, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public final void createStickyFlexSearchView() {
                FrameLayout flightsFlexFragmentContainer = getBinding$flights_release().getFlightsFlexFragmentContainer();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
                composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
                composeView.setContent(C76975c.m241306c(1958361077, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment$createStickyFlexSearchView$1$1$1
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
                            C3049b.m12472S(1958361077, i14, -1, "com.expedia.flights.results.FlightResultsFragment.createStickyFlexSearchView.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:1156)");
                        }
                        this.this$0.FlightsFlexSearchV2CardWrapper(interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
                flightsFlexFragmentContainer.addView(composeView);
                if (isFSRScrollV2Enabled()) {
                    return;
                }
                getBinding$flights_release().getResultRecyclerView().addOnScrollListener(this.flexSearchViewScrollListener);
            }

            @NotNull
            public final ABTestEvaluator getAbTestEvaluator() {
                ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
                if (aBTestEvaluator != null) {
                    return aBTestEvaluator;
                }
                Intrinsics.m123828w("abTestEvaluator");
                return null;
            }

            @NotNull
            public final FlightsResultsAdapter getAdapter() {
                FlightsResultsAdapter flightsResultsAdapter = this.adapter;
                if (flightsResultsAdapter != null) {
                    return flightsResultsAdapter;
                }
                Intrinsics.m123828w("adapter");
                return null;
            }

            @NotNull
            public final ResultsOnLoadingViewBinding getBinding$flights_release() {
                ResultsOnLoadingViewBinding resultsOnLoadingViewBinding = this._binding;
                Intrinsics.m123812g(resultsOnLoadingViewBinding);
                return resultsOnLoadingViewBinding;
            }

            @NotNull
            /* renamed from: getBrlLazyLoadScrollListener$flights_release, reason: from getter */
            public final RecyclerView.AbstractC4683u getBrlLazyLoadScrollListener() {
                return this.brlLazyLoadScrollListener;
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

            @Override // com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchFragment.Callback
            public String getCheapestListingPrice() {
                return getViewModel().getCheapestListingPrice();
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
            public final FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> getFlexSearchQueryProvider() {
                FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> flexSearchQueryProvider = this.flexSearchQueryProvider;
                if (flexSearchQueryProvider != null) {
                    return flexSearchQueryProvider;
                }
                Intrinsics.m123828w("flexSearchQueryProvider");
                return null;
            }

            @NotNull
            public final InterfaceC24057e1 getFlightsLinkLauncher() {
                InterfaceC24057e1 interfaceC24057e1 = this.flightsLinkLauncher;
                if (interfaceC24057e1 != null) {
                    return interfaceC24057e1;
                }
                Intrinsics.m123828w("flightsLinkLauncher");
                return null;
            }

            @NotNull
            public final FlightsNavigationSource getFlightsNavigationSource() {
                FlightsNavigationSource flightsNavigationSource = this.flightsNavigationSource;
                if (flightsNavigationSource != null) {
                    return flightsNavigationSource;
                }
                Intrinsics.m123828w("flightsNavigationSource");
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
            public final FlightsResultsTrackingProvider getFlightsResultsTrackingProvider() {
                FlightsResultsTrackingProvider flightsResultsTrackingProvider = this.flightsResultsTrackingProvider;
                if (flightsResultsTrackingProvider != null) {
                    return flightsResultsTrackingProvider;
                }
                Intrinsics.m123828w("flightsResultsTrackingProvider");
                return null;
            }

            @NotNull
            public final FlightsSearch getFlightsSearch() {
                FlightsSearch flightsSearch = this.flightsSearch;
                if (flightsSearch != null) {
                    return flightsSearch;
                }
                Intrinsics.m123828w("flightsSearch");
                return null;
            }

            @NotNull
            public final FlightsSponsoredFlowProvider getFlightsSponsoredFlowProvider() {
                FlightsSponsoredFlowProvider flightsSponsoredFlowProvider = this.flightsSponsoredFlowProvider;
                if (flightsSponsoredFlowProvider != null) {
                    return flightsSponsoredFlowProvider;
                }
                Intrinsics.m123828w("flightsSponsoredFlowProvider");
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
            public final ListingActionFlowProvider getListingClickedSharedFlow() {
                ListingActionFlowProvider listingActionFlowProvider = this.listingClickedSharedFlow;
                if (listingActionFlowProvider != null) {
                    return listingActionFlowProvider;
                }
                Intrinsics.m123828w("listingClickedSharedFlow");
                return null;
            }

            @NotNull
            public final NewGrowthViewModel getNewGrowthViewModel() {
                NewGrowthViewModel newGrowthViewModel = this.newGrowthViewModel;
                if (newGrowthViewModel != null) {
                    return newGrowthViewModel;
                }
                Intrinsics.m123828w("newGrowthViewModel");
                return null;
            }

            @NotNull
            public final NonFatalLogger getNonFatalLogger() {
                NonFatalLogger nonFatalLogger = this.nonFatalLogger;
                if (nonFatalLogger != null) {
                    return nonFatalLogger;
                }
                Intrinsics.m123828w("nonFatalLogger");
                return null;
            }

            @NotNull
            public final C38631d getProgressBarAnimator() {
                C38631d c38631d = this.progressBarAnimator;
                if (c38631d != null) {
                    return c38631d;
                }
                Intrinsics.m123828w("progressBarAnimator");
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
            /* renamed from: getQuickFilterViewScrollListener$flights_release, reason: from getter */
            public final RecyclerView.AbstractC4683u getQuickFilterViewScrollListener() {
                return this.quickFilterViewScrollListener;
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

            public final String getSavedToolbar() {
                return this.savedToolbar;
            }

            @NotNull
            public final FlightsSharedViewModel getSharedViewModel() {
                FlightsSharedViewModel flightsSharedViewModel = this.sharedViewModel;
                if (flightsSharedViewModel != null) {
                    return flightsSharedViewModel;
                }
                Intrinsics.m123828w("sharedViewModel");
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
            public final TripsNavUtils getTripsNavUtils() {
                TripsNavUtils tripsNavUtils = this.tripsNavUtils;
                if (tripsNavUtils != null) {
                    return tripsNavUtils;
                }
                Intrinsics.m123828w("tripsNavUtils");
                return null;
            }

            @NotNull
            public final TripsNavigationEventProducer getTripsNavigationEventProducer() {
                TripsNavigationEventProducer tripsNavigationEventProducer = this.tripsNavigationEventProducer;
                if (tripsNavigationEventProducer != null) {
                    return tripsNavigationEventProducer;
                }
                Intrinsics.m123828w("tripsNavigationEventProducer");
                return null;
            }

            @NotNull
            public final TripsViewDataHandler getTripsViewDataHandler() {
                TripsViewDataHandler tripsViewDataHandler = this.tripsViewDataHandler;
                if (tripsViewDataHandler != null) {
                    return tripsViewDataHandler;
                }
                Intrinsics.m123828w("tripsViewDataHandler");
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
            public final FlightsResultsFragmentViewModel getViewModel() {
                return (FlightsResultsFragmentViewModel) this.viewModel.getValue();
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

            public final void handleCodeShareSelection(int index) throws Throwable {
                getDetailsAndFaresViewModel().codeShareOfferSelection(index, getLegNumber());
            }

            public final void handleSponsoredContentAction(@NotNull AbstractC37958f action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (!(action instanceof AbstractC37958f.AdImpressionCallback)) {
                    if (action instanceof AbstractC37958f.BeaconCallback) {
                        getSponsoredContentViewModel().fireRenderBeacon(((AbstractC37958f.BeaconCallback) action).getUrl());
                    }
                } else {
                    ClientSideAnalytics clientSideAnalytics = ((AbstractC37958f.AdImpressionCallback) action).getClientSideAnalytics();
                    if (clientSideAnalytics != null) {
                        getSponsoredContentViewModel().setClientSideAnalyticsData(clientSideAnalytics);
                    }
                }
            }

            public final void handleTripsViewData(@NotNull TripsViewData tripsViewData) {
                Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
                ResultsOnLoadingViewBinding binding$flights_release = getBinding$flights_release();
                binding$flights_release.getHotelDetailsFloatingLoader().setVisibility(8);
                getTripsViewDataHandler().handle(binding$flights_release.getResultsLoadingFragment(), binding$flights_release.getSortAndFilterButton().getVisibility() == 0 ? binding$flights_release.getSortAndFilterButton() : null, tripsViewData);
            }

            /* renamed from: isListShownAlready, reason: from getter */
            public final boolean getIsListShownAlready() {
                return this.isListShownAlready;
            }

            @Override // androidx.fragment.app.Fragment
            public void onAttach(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onAttach(context);
                setFlightsNavigationSource(getFlightsNavigationSourceProviderFactory().getFlightsNavSourceProvider(context));
                getFlightsNavigationSource().setFragmentArguments(getArguments());
                getParentFragmentManager().m18183q1(this.fragmentLifecycleCallbackListener, false);
            }

            @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
            public boolean onBackPressed() {
                getSharedViewModel().resetStepIndicatorJCIDForPreviousLeg(getLegNumber());
                updateLegZeroResultsLoaded(false);
                return true;
            }

            @Override // androidx.fragment.app.Fragment
            public void onCreate(Bundle savedInstanceState) {
                Bundle arguments;
                Bundle arguments2 = getArguments();
                this.legNumberSetter = Integer.valueOf(arguments2 != null ? LegNumberExtensionKt.legNumber(arguments2) : 0);
                Bundle arguments3 = getArguments();
                if ((arguments3 != null ? Integer.valueOf(LegNumberExtensionKt.legNumber(arguments3)) : null) == null || ((arguments = getArguments()) != null && LegNumberExtensionKt.legNumber(arguments) == -1)) {
                    logLegProviderCrash();
                    requireActivity().onBackPressed();
                }
                if (shouldShowOneKeyLoyaltyCard()) {
                    fetchOneKeyCard();
                }
                setScreenId();
                getDetailsAndFaresViewModel().setNavigationSource(getFlightsNavigationSource());
                getViewModel().setNavigationSource(getFlightsNavigationSource());
                getAdapter().setFlightsNavigationSource(getFlightsNavigationSource());
                getAdapter().setLegNumber(getLegNumber());
                setupNavigationEvents();
                observeSharedStates();
                super.onCreate(savedInstanceState);
            }

            @Override // androidx.fragment.app.Fragment
            @NotNull
            public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
                ResultsOnLoadingViewBinding resultsFragmentOnLoadingWrapperBinding;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                C10637Ui.setFullScreen(getContext(), false);
                Bundle arguments = getArguments();
                this.showCloseButton = arguments != null ? arguments.getBoolean(FlightsConstants.SHOW_CLOSE_BUTTON) : false;
                if (this._binding == null || isCachedBindingsRemoved()) {
                    if (isFSRScrollV2Enabled()) {
                        ResultsFragmentOnLoadingV2Binding resultsFragmentOnLoadingV2BindingInflate = ResultsFragmentOnLoadingV2Binding.inflate(inflater, container, false);
                        Intrinsics.checkNotNullExpressionValue(resultsFragmentOnLoadingV2BindingInflate, "inflate(...)");
                        resultsFragmentOnLoadingWrapperBinding = new ResultsFragmentOnLoadingWrapperBindingV2(resultsFragmentOnLoadingV2BindingInflate);
                    } else {
                        ResultsFragmentOnLoadingBinding resultsFragmentOnLoadingBindingInflate = ResultsFragmentOnLoadingBinding.inflate(inflater, container, false);
                        Intrinsics.checkNotNullExpressionValue(resultsFragmentOnLoadingBindingInflate, "inflate(...)");
                        resultsFragmentOnLoadingWrapperBinding = new ResultsFragmentOnLoadingWrapperBinding(resultsFragmentOnLoadingBindingInflate);
                    }
                    this._binding = resultsFragmentOnLoadingWrapperBinding;
                    setUpRecyclerView();
                    if (shouldShowOneKeyLoyaltyCard()) {
                        getAdapter().addOneKeyLoyaltyCard();
                    }
                    getBinding$flights_release().getSortAndFilterButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.a0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            FlightResultsFragment.onCreateView$lambda$24(this.f52149d, view);
                        }
                    });
                    getBinding$flights_release().getOriginDestination().setText(getViewModel().getLoadingLocationString());
                    listenAndActOnResult();
                    getSharedViewModel().initFlightSearch();
                    handleLoadingScreen();
                }
                setUpToolBar();
                setupPriceInsightsCard();
                setupDetailsAndFaresComposeView();
                setUpFloatingLoader();
                handleSignInSignOut();
                setupBookingServicingCards();
                setUpSponsoredContentLazyLoadHandling();
                if (isFromPackage()) {
                    observeCombinedResultsForPackagesToolbar();
                }
                return getBinding$flights_release().getRoot();
            }

            @Override // androidx.fragment.app.Fragment
            public void onDestroy() {
                getAdapter().dispose();
                super.onDestroy();
                this._binding = null;
            }

            @Override // androidx.fragment.app.Fragment
            public void onDestroyView() {
                super.onDestroyView();
                getBinding$flights_release().getResultRecyclerView().removeOnScrollListener(this.quickFilterViewScrollListener);
                getBinding$flights_release().getResultRecyclerView().removeOnScrollListener(this.flexSearchViewScrollListener);
                getBinding$flights_release().getResultRecyclerView().removeOnScrollListener(this.brlLazyLoadScrollListener);
                this.compositeDisposable.m264282e();
                getListingClickedSharedFlow().getFlow().mo25600g();
                getListingClickedSharedFlow().getTriggerSheetFlow().mo25600g();
                getListingClickedSharedFlow().getExpandoVariantFlow().mo25600g();
                if (isCachedBindingsRemoved()) {
                    getBinding$flights_release().getResultRecyclerView().setAdapter(null);
                    this._binding = null;
                }
            }

            @Override // androidx.fragment.app.Fragment
            public void onDetach() {
                getParentFragmentManager().m18123O1(this.fragmentLifecycleCallbackListener);
                super.onDetach();
            }

            @Override // com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchFragment.Callback
            public void onError() {
                getAdapter().removeFlexSearchComponent();
            }

            @Override // com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchFragment.Callback
            public void onItemSelected(@NotNull FlightsDepartureDate departureDate) {
                Intrinsics.checkNotNullParameter(departureDate, "departureDate");
                getViewModel().invokeFlexibleSearchForDate(new Date(departureDate.getDay(), departureDate.getMonth(), departureDate.getYear()), null);
            }

            @Override // androidx.fragment.app.Fragment
            public void onResume() {
                super.onResume();
                if (isFromPackage()) {
                    getBinding$flights_release().getUdsToolbar().setToolbarTitle(this.savedToolbar);
                }
                this.isListShownAlready = true;
            }

            @Override // androidx.fragment.app.Fragment
            public void onStart() {
                super.onStart();
                if (getSharedViewModel().getSearchHandler().isSearchComplete(getLegNumber()) || (!shouldShowInterstitialAd() && shouldShowNewLoadingScreen())) {
                    hideProgressBar();
                } else {
                    initializeProgressBarAnimation();
                }
            }

            @Override // androidx.fragment.app.Fragment
            public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, savedInstanceState);
                observeStepIndicator();
                observePackagesNearbyAirportsResult();
                observeSheetFlow();
                observeSearchHandlerStateForUSF();
                observeSponsoredContentFlightsPlacement();
                observeSponsoredContentFlightsBRLDataResult();
                observeFlightsSponsoredContentImpressionAndClick();
                if (getViewModel().isFlexGridV2AuthEnabled() || getViewModel().isFlexGridV2UnauthEnabled()) {
                    observeFlexGridVisibility();
                    observeSearchHandlerStateForFlexGrid();
                }
                observeListingClicked();
                observeSearchHandlerStateForFlightDetailSideSheet();
                C4041x.m18523c(this, FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_ACTION_REQUEST_KEY, new Function2() { // from class: com.expedia.flights.results.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FlightResultsFragment.onViewCreated$lambda$28(this.f52179d, (String) obj, (Bundle) obj2);
                    }
                });
                InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C148542(null), 3, null);
                if (getBinding$flights_release().getProgressBar().getVisibility() == 0) {
                    getBinding$flights_release().getUdsToolbar().setNavIconContentDescription(getViewModel().getFlightResultsLoadingAccessibilityString(true));
                }
                if (this.isListShownAlready) {
                    checkAndNotifyVisibleComposeItems();
                }
                final ViewType lastItemFocused = getViewModel().getAccessibilityProvider().getLastItemFocused();
                if (lastItemFocused instanceof ViewType.ListItem) {
                    getBinding$flights_release().getUdsToolbar().disableToolbarAccessibility();
                    getBinding$flights_release().getRoot().post(new Runnable() { // from class: com.expedia.flights.results.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlightResultsFragment.onViewCreated$lambda$29(this.f52362d, lastItemFocused);
                        }
                    });
                } else if (lastItemFocused instanceof ViewType.Widget) {
                    getBinding$flights_release().getRoot().post(new Runnable() { // from class: com.expedia.flights.results.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlightResultsFragment.onViewCreated$lambda$30(this.f52370d, lastItemFocused);
                        }
                    });
                } else {
                    getBinding$flights_release().getUdsToolbar().getToolbarNavIcon().sendAccessibilityEvent(8);
                }
                observeNavigateToTripsEvent();
                showShareButton();
            }

            public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
                Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
                this.abTestEvaluator = aBTestEvaluator;
            }

            public final void setAdapter(@NotNull FlightsResultsAdapter flightsResultsAdapter) {
                Intrinsics.checkNotNullParameter(flightsResultsAdapter, "<set-?>");
                this.adapter = flightsResultsAdapter;
            }

            public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
                Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
                this.buildConfigProvider = buildConfigProvider;
            }

            public final void setDialogStateProvider(@NotNull FlightsDialogStateProvider flightsDialogStateProvider) {
                Intrinsics.checkNotNullParameter(flightsDialogStateProvider, "<set-?>");
                this.dialogStateProvider = flightsDialogStateProvider;
            }

            public final void setFlexSearchQueryProvider(@NotNull FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> flexSearchQueryProvider) {
                Intrinsics.checkNotNullParameter(flexSearchQueryProvider, "<set-?>");
                this.flexSearchQueryProvider = flexSearchQueryProvider;
            }

            public final void setFlightsLinkLauncher(@NotNull InterfaceC24057e1 interfaceC24057e1) {
                Intrinsics.checkNotNullParameter(interfaceC24057e1, "<set-?>");
                this.flightsLinkLauncher = interfaceC24057e1;
            }

            public final void setFlightsNavigationSource(@NotNull FlightsNavigationSource flightsNavigationSource) {
                Intrinsics.checkNotNullParameter(flightsNavigationSource, "<set-?>");
                this.flightsNavigationSource = flightsNavigationSource;
            }

            public final void setFlightsNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
                Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
                this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
            }

            public final void setFlightsResultsTrackingProvider(@NotNull FlightsResultsTrackingProvider flightsResultsTrackingProvider) {
                Intrinsics.checkNotNullParameter(flightsResultsTrackingProvider, "<set-?>");
                this.flightsResultsTrackingProvider = flightsResultsTrackingProvider;
            }

            public final void setFlightsSearch(@NotNull FlightsSearch flightsSearch) {
                Intrinsics.checkNotNullParameter(flightsSearch, "<set-?>");
                this.flightsSearch = flightsSearch;
            }

            public final void setFlightsSponsoredFlowProvider(@NotNull FlightsSponsoredFlowProvider flightsSponsoredFlowProvider) {
                Intrinsics.checkNotNullParameter(flightsSponsoredFlowProvider, "<set-?>");
                this.flightsSponsoredFlowProvider = flightsSponsoredFlowProvider;
            }

            public final void setGrowthShareViewModel(@NotNull GrowthShareViewModel growthShareViewModel) {
                Intrinsics.checkNotNullParameter(growthShareViewModel, "<set-?>");
                this.growthShareViewModel = growthShareViewModel;
            }

            public final void setListShownAlready(boolean z14) {
                this.isListShownAlready = z14;
            }

            public final void setListingClickedSharedFlow(@NotNull ListingActionFlowProvider listingActionFlowProvider) {
                Intrinsics.checkNotNullParameter(listingActionFlowProvider, "<set-?>");
                this.listingClickedSharedFlow = listingActionFlowProvider;
            }

            public final void setNewGrowthViewModel(@NotNull NewGrowthViewModel newGrowthViewModel) {
                Intrinsics.checkNotNullParameter(newGrowthViewModel, "<set-?>");
                this.newGrowthViewModel = newGrowthViewModel;
            }

            public final void setNonFatalLogger(@NotNull NonFatalLogger nonFatalLogger) {
                Intrinsics.checkNotNullParameter(nonFatalLogger, "<set-?>");
                this.nonFatalLogger = nonFatalLogger;
            }

            public final void setProgressBarAnimator(@NotNull C38631d c38631d) {
                Intrinsics.checkNotNullParameter(c38631d, "<set-?>");
                this.progressBarAnimator = c38631d;
            }

            public final void setQualtricsSurvey(@NotNull QualtricsSurvey qualtricsSurvey) {
                Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
                this.qualtricsSurvey = qualtricsSurvey;
            }

            public final void setRumTrackerProvider(@NotNull InterfaceC72640c0 interfaceC72640c0) {
                Intrinsics.checkNotNullParameter(interfaceC72640c0, "<set-?>");
                this.rumTrackerProvider = interfaceC72640c0;
            }

            public final void setSavedToolbar(String str) {
                this.savedToolbar = str;
            }

            public final void setSharedViewModel(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
                Intrinsics.checkNotNullParameter(flightsSharedViewModel, "<set-?>");
                this.sharedViewModel = flightsSharedViewModel;
            }

            public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
                Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
                this.tnLEvaluator = tnLEvaluator;
            }

            public final void setTripsNavUtils(@NotNull TripsNavUtils tripsNavUtils) {
                Intrinsics.checkNotNullParameter(tripsNavUtils, "<set-?>");
                this.tripsNavUtils = tripsNavUtils;
            }

            public final void setTripsNavigationEventProducer(@NotNull TripsNavigationEventProducer tripsNavigationEventProducer) {
                Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "<set-?>");
                this.tripsNavigationEventProducer = tripsNavigationEventProducer;
            }

            public final void setTripsViewDataHandler(@NotNull TripsViewDataHandler tripsViewDataHandler) {
                Intrinsics.checkNotNullParameter(tripsViewDataHandler, "<set-?>");
                this.tripsViewDataHandler = tripsViewDataHandler;
            }

            public final void setUserLoginStateChangeListener(@NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
                Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "<set-?>");
                this.userLoginStateChangeListener = userLoginStateChangeListener;
            }

            public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
                Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
                this.viewModelFactory = flightViewModelFactory;
            }

            /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v14, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v16, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v18, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v22, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v24, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v6, types: [T, java.lang.String] */
            public final void showComposePackageNewLoadingScreen(@NotNull ak2 packageType) {
                Intrinsics.checkNotNullParameter(packageType, "packageType");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f160328d = "";
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                int i14 = WhenMappings.$EnumSwitchMapping$0[packageType.ordinal()];
                if (i14 == 1) {
                    objectRef.f160328d = getString(C14424R.string.packages_fc_fsr_new_loading_header);
                    objectRef2.f160328d = getString(C14424R.string.packages_fc_fsr_new_loading_sub_header);
                } else if (i14 != 2) {
                    if (i14 == 3 && getTnLEvaluator().isVariantOne(TnLMVTValue.PACKAGES_ENABLE_HC_AND_FHC_ON_NATIVE, true)) {
                        objectRef.f160328d = getString(C14424R.string.packages_fsr_new_loading_header);
                        objectRef2.f160328d = getString(C14424R.string.packages_fhc_fsr_new_loading_sub_header);
                    }
                } else if (getTnLEvaluator().isVariantOne(TnLMVTValue.PACKAGES_BUNDLE_AND_SAVE_INTERSTITIAL_ON_NATIVE, true)) {
                    objectRef.f160328d = getString(C14424R.string.packages_fsr_bundle_and_save_interstitial_content);
                    objectRef2.f160328d = getString(C14424R.string.packages_fsr_bundle_and_save_interstitial_sub_header);
                } else {
                    objectRef.f160328d = getString(C14424R.string.packages_fsr_new_loading_header);
                    objectRef2.f160328d = getString(C14424R.string.packages_fsr_new_loading_sub_header);
                }
                getBinding$flights_release().getLoadingScreen().setContent(C76975c.m241306c(-131468197, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.showComposePackageNewLoadingScreen.1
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
                            C3049b.m12472S(-131468197, i15, -1, "com.expedia.flights.results.FlightResultsFragment.showComposePackageNewLoadingScreen.<anonymous> (FlightResultsFragment.kt:638)");
                        }
                        final FlightResultsFragment flightResultsFragment = FlightResultsFragment.this;
                        final Ref.ObjectRef<String> objectRef3 = objectRef;
                        final Ref.ObjectRef<String> objectRef4 = objectRef2;
                        kotlin.Function0.m31514c(C76975c.m241308e(-990635696, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.FlightResultsFragment.showComposePackageNewLoadingScreen.1.1

                            /* compiled from: FlightResultsFragment.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.flights.results.FlightResultsFragment$showComposePackageNewLoadingScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C894741 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ Ref.ObjectRef<String> $headingString;
                                final /* synthetic */ Ref.ObjectRef<String> $subtitleString;
                                final /* synthetic */ FlightResultsFragment this$0;

                                public C894741(FlightResultsFragment flightResultsFragment, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
                                    this.this$0 = flightResultsFragment;
                                    this.$headingString = objectRef;
                                    this.$subtitleString = objectRef2;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$2$lambda$1$lambda$0(FlightResultsFragment flightResultsFragment) {
                                    ViewExtensionsKt.setVisibility(flightResultsFragment.getBinding$flights_release().getLoadingScreen(), false);
                                    flightResultsFragment.getSharedViewModel().setPackageLoadingScreenTracker(PkgLoadingScreen.FSR);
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
                                        C3049b.m12472S(-74589016, i14, -1, "com.expedia.flights.results.FlightResultsFragment.showComposePackageNewLoadingScreen.<anonymous>.<anonymous>.<anonymous> (FlightResultsFragment.kt:640)");
                                    }
                                    Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "PackageNewLoadingScreen"), 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
                                    final FlightResultsFragment flightResultsFragment = this.this$0;
                                    Ref.ObjectRef<String> objectRef = this.$headingString;
                                    Ref.ObjectRef<String> objectRef2 = this.$subtitleString;
                                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
                                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                                    if (interfaceC3048a.mo12178E() == null) {
                                        C53447i.m167447c();
                                    }
                                    interfaceC3048a.mo12250n();
                                    if (interfaceC3048a.getInserting()) {
                                        interfaceC3048a.mo12213V(function0M14357a);
                                    } else {
                                        interfaceC3048a.mo12241j();
                                    }
                                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                                    }
                                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                                    C2024l c2024l = C2024l.f10204a;
                                    InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(flightResultsFragment.getViewModel().getPackageNewLoaderProgress(), null, interfaceC3048a, 0, 1);
                                    String str = objectRef.f160328d;
                                    String str2 = objectRef2.f160328d;
                                    um0 um0Var = um0.f202303j;
                                    EnumC6872r enumC6872r = EnumC6872r.f35859e;
                                    FooterLoaderData packageNewLoadingFooterData = flightResultsFragment.getViewModel().getPackageNewLoadingFooterData();
                                    interfaceC3048a.mo12271u(300569848);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(flightResultsFragment);
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function0() { // from class: com.expedia.flights.results.i0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return FlightResultsFragment.C148571.AnonymousClass1.C894741.invoke$lambda$2$lambda$1$lambda$0(flightResultsFragment);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C6871q.m29552f(interfaceC53426d3M167615b, str, um0Var, str2, null, packageNewLoadingFooterData, enumC6872r, (Function0) objMo12199O, interfaceC3048a, 1573248 | (FooterLoaderData.f35808c << 15), 16);
                                    interfaceC3048a.mo12244l();
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }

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
                                    C3049b.m12472S(-990635696, i16, -1, "com.expedia.flights.results.FlightResultsFragment.showComposePackageNewLoadingScreen.<anonymous>.<anonymous> (FlightResultsFragment.kt:639)");
                                }
                                C33416e.f126056a.m99020b(C76975c.m241308e(-74589016, true, new C894741(flightResultsFragment, objectRef3, objectRef4), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
            }

            @Override // com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchFragment.Callback
            public void onItemSelected(@NotNull Date departureDate, Date returnDate) {
                Intrinsics.checkNotNullParameter(departureDate, "departureDate");
                getViewModel().invokeFlexibleSearchForDate(departureDate, returnDate);
            }

            public static /* synthetic */ void getBinding$flights_release$annotations() {
            }

            public static /* synthetic */ void getFlightsNavigationSource$annotations() {
            }

            public static /* synthetic */ void getGrowthShareViewModel$annotations() {
            }

            public static /* synthetic */ void getNewGrowthViewModel$annotations() {
            }

            public static /* synthetic */ void getSavedToolbar$annotations() {
            }

            public static /* synthetic */ void isListShownAlready$annotations() {
            }
        }
