package com.expedia.packages.udp;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C90393j1;
import androidx.view.C90395a;
import bq1.C6871q;
import bq1.EnumC6872r;
import bq1.FooterLoaderData;
import ci1.LXOfferInputDataHelper;
import ci1.OfferTripAction;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSScrim;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.socialshare.ShareButtonComposableKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.rateDetails.ancillary.AncillaryInputData;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.ViewType;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.packages.C16389R;
import com.expedia.packages.common.FlowWithLifecycleKt;
import com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.data.PackagesUdpHotelDetailsHeader;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.data.PrepareCheckoutFailureReason;
import com.expedia.packages.databinding.PackageUdpFragmentBinding;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.OneKeyLoyaltyCardState;
import com.expedia.packages.udp.PackagesUDPFragment;
import com.expedia.packages.udp.backFlow.BackNavigationDialog;
import com.expedia.packages.udp.data.ActivitiesCarousalInput;
import com.expedia.packages.udp.data.FlightCardInput;
import com.expedia.packages.udp.data.GTCarouselInput;
import com.expedia.packages.udp.data.GTMessagingCardInput;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expedia.packages.udp.interaction.PackageInteraction;
import com.expedia.packages.udpContainer.view.PackageUDPHeaderKt;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import com.expedia.util.Optional;
import com.expediagroup.egds.components.app_shell.C18374R;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.android.p064ui.components.C8877R;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import e52.C24064h;
import e52.C24071j0;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import eb3.C24469a;
import ei1.C24819c;
import f72.C26503s;
import gi1.C30152b;
import hk2.AbstractC32327f;
import hk2.C32335n;
import hz2.C33416e;
import it2.C35549b;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jh1.DialogData;
import jh1.EnumC36643j;
import jh1.LXCarouselDataHelper;
import js2.AbstractC37958f;
import k23.C38631d;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.DateInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.PackageUIMessagingCardInputsInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.SponsoredContentContextInput;
import md0.d01;
import md0.el2;
import md0.i91;
import md0.j31;
import md0.jc3;
import md0.um0;
import mi1.C52283k;
import mj2.OneKeyMessagingCardAction;
import mr3.InterfaceC53109a;
import n43.C53689h;
import n43.InterfaceC53684c;
import n93.C53878c;
import n93.EGDSTeamLayoutContext;
import ni1.C55172h;
import nj2.C55303r;
import oh1.C57498f;
import oh1.C57500h;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p273h.C31123a;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsPlacard;
import p43.StepIndicatorData;
import p655uw.OneKeyStandardMessagingCard;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p760y0.SnapshotStateMap;
import ph1.AbstractC60047a;
import pq1.C60875j;
import qh1.PDPDataHelper;
import qk2.C62588p;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import s30.TripsSaveItem;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68193r;
import t50.TripSaveItemResponse;
import t50.TripsUIToast;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import vh1.C77779b;
import vi1.C77827b;
import vj2.C77860b;
import vs3.C78305b;
import vt3.C78332b;
import ws3.AbstractC80833b;
import wz2.EnumC81214a;
import x40.TripSaveItemQuery;
import xb3.EnumC82438h;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yr2.C85994d;
import yr2.InterstitialAdVariants;
import zh1.C87361s;
import zh2.AbstractC87369h;
import zh2.AbstractC87370i;
import zi1.C87473u;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122959d1 = {"\u0000à\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J?\u00101\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050/H\u0003¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0005H\u0002¢\u0006\u0004\b:\u0010\u0004J\u001f\u0010?\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0004J\u0019\u0010E\u001a\u00020\u00052\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J+\u0010M\u001a\u00020L2\u0006\u0010I\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bM\u0010NJ!\u0010P\u001a\u00020\u00052\u0006\u0010O\u001a\u00020L2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0005H\u0007¢\u0006\u0004\bR\u0010\u0014J\u000f\u0010T\u001a\u00020\u0005H\u0001¢\u0006\u0004\bS\u0010\u0004J\u000f\u0010U\u001a\u00020\u0005H\u0007¢\u0006\u0004\bU\u0010\u0014J\r\u0010V\u001a\u00020\u0005¢\u0006\u0004\bV\u0010\u0004J\r\u0010W\u001a\u00020\u0005¢\u0006\u0004\bW\u0010\u0004J\r\u0010X\u001a\u00020\u0005¢\u0006\u0004\bX\u0010\u0004J\u000f\u0010Y\u001a\u00020\u0005H\u0007¢\u0006\u0004\bY\u0010\u0014J\u000f\u0010[\u001a\u00020\u0005H\u0001¢\u0006\u0004\bZ\u0010\u0004J\u000f\u0010^\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\\\u0010]J\u000f\u0010`\u001a\u00020\u0005H\u0001¢\u0006\u0004\b_\u0010\u0004J\u000f\u0010b\u001a\u00020\u001aH\u0001¢\u0006\u0004\ba\u0010]J\u000f\u0010c\u001a\u00020\u0005H\u0007¢\u0006\u0004\bc\u0010\u0014J\u000f\u0010d\u001a\u00020\u0005H\u0007¢\u0006\u0004\bd\u0010\u0014J\u0015\u0010g\u001a\u00020\u00052\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\u000f\u0010j\u001a\u00020\u0005H\u0001¢\u0006\u0004\bi\u0010\u0004J!\u0010o\u001a\u00020\u00052\b\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u0005¢\u0006\u0004\bq\u0010\u0004J\u000f\u0010r\u001a\u00020\u0005H\u0007¢\u0006\u0004\br\u0010\u0014J\u000f\u0010s\u001a\u00020\u0005H\u0007¢\u0006\u0004\bs\u0010\u0014J\u000f\u0010t\u001a\u00020\u0005H\u0007¢\u0006\u0004\bt\u0010\u0014J\u0017\u0010w\u001a\u00020\u00052\u0006\u0010u\u001a\u00020eH\u0001¢\u0006\u0004\bv\u0010hJ\u000f\u0010y\u001a\u00020\u0005H\u0000¢\u0006\u0004\bx\u0010\u0004J\u000f\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\u0005H\u0016¢\u0006\u0004\b}\u0010\u0004R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R>\u0010\u0084\u0001\u001a'\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u0001\u0012\u0004\u0012\u00020z\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020z\u0018\u00010\u0083\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R>\u0010\u0086\u0001\u001a'\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u0001\u0012\u0004\u0012\u00020z\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020z\u0018\u00010\u0083\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0085\u0001R!\u0010\u008c\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u0091\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u0089\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R1\u0010\u009a\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R1\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b \u0001\u0010\u009b\u0001\u001a\u0006\b¡\u0001\u0010\u009d\u0001\"\u0006\b¢\u0001\u0010\u009f\u0001R*\u0010¤\u0001\u001a\u00030£\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010«\u0001\u001a\u00030ª\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R*\u0010²\u0001\u001a\u00030±\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R*\u0010¹\u0001\u001a\u00030¸\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010À\u0001\u001a\u00030¿\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R*\u0010Ç\u0001\u001a\u00030Æ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R*\u0010Î\u0001\u001a\u00030Í\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R*\u0010Õ\u0001\u001a\u00030Ô\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R*\u0010Ü\u0001\u001a\u00030Û\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R1\u0010ä\u0001\u001a\n\u0012\u0005\u0012\u00030ã\u00010â\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R*\u0010ë\u0001\u001a\u00030ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R*\u0010ò\u0001\u001a\u00030ñ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R*\u0010ù\u0001\u001a\u00030ø\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bù\u0001\u0010ú\u0001\u001a\u0006\bû\u0001\u0010ü\u0001\"\u0006\bý\u0001\u0010þ\u0001R*\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002R*\u0010\u0087\u0002\u001a\u00030\u0086\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0087\u0002\u0010\u0088\u0002\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002\"\u0006\b\u008b\u0002\u0010\u008c\u0002R*\u0010\u008e\u0002\u001a\u00030\u008d\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R>\u0010\u0096\u0002\u001a\u0010\u0012\u0004\u0012\u00020e\u0012\u0005\u0012\u00030\u0095\u00020\u0094\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u0096\u0002\u0010\u0097\u0002\u0012\u0005\b\u009c\u0002\u0010\u0004\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002\"\u0006\b\u009a\u0002\u0010\u009b\u0002R*\u0010\u009e\u0002\u001a\u00030\u009d\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0002\u0010\u009f\u0002\u001a\u0006\b \u0002\u0010¡\u0002\"\u0006\b¢\u0002\u0010£\u0002R*\u0010¥\u0002\u001a\u00030¤\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¥\u0002\u0010¦\u0002\u001a\u0006\b§\u0002\u0010¨\u0002\"\u0006\b©\u0002\u0010ª\u0002R8\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030¬\u00020«\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u00ad\u0002\u0010®\u0002\u0012\u0005\b³\u0002\u0010\u0004\u001a\u0006\b¯\u0002\u0010°\u0002\"\u0006\b±\u0002\u0010²\u0002RD\u0010µ\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020e0´\u00020«\u00028\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bµ\u0002\u0010®\u0002\u0012\u0005\b¸\u0002\u0010\u0004\u001a\u0006\b¶\u0002\u0010°\u0002\"\u0006\b·\u0002\u0010²\u0002R*\u0010º\u0002\u001a\u00030¹\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bº\u0002\u0010»\u0002\u001a\u0006\b¼\u0002\u0010½\u0002\"\u0006\b¾\u0002\u0010¿\u0002R*\u0010Á\u0002\u001a\u00030À\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002\"\u0006\bÅ\u0002\u0010Æ\u0002R*\u0010È\u0002\u001a\u00030Ç\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÈ\u0002\u0010É\u0002\u001a\u0006\bÊ\u0002\u0010Ë\u0002\"\u0006\bÌ\u0002\u0010Í\u0002R*\u0010Ï\u0002\u001a\u00030Î\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÏ\u0002\u0010Ð\u0002\u001a\u0006\bÑ\u0002\u0010Ò\u0002\"\u0006\bÓ\u0002\u0010Ô\u0002R*\u0010Ö\u0002\u001a\u00030Õ\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÖ\u0002\u0010×\u0002\u001a\u0006\bØ\u0002\u0010Ù\u0002\"\u0006\bÚ\u0002\u0010Û\u0002R*\u0010Ý\u0002\u001a\u00030Ü\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÝ\u0002\u0010Þ\u0002\u001a\u0006\bß\u0002\u0010à\u0002\"\u0006\bá\u0002\u0010â\u0002R*\u0010ä\u0002\u001a\u00030ã\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bä\u0002\u0010å\u0002\u001a\u0006\bæ\u0002\u0010ç\u0002\"\u0006\bè\u0002\u0010é\u0002R\u001d\u0010ë\u0002\u001a\u00030ê\u00028\u0006¢\u0006\u0010\n\u0006\bë\u0002\u0010ì\u0002\u001a\u0006\bí\u0002\u0010î\u0002R\u0019\u0010ï\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0002\u0010ð\u0002R\u0018\u0010ò\u0002\u001a\u00030ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010ó\u0002R'\u0010õ\u0002\u001a\u00030ô\u00028\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bõ\u0002\u0010ö\u0002\u0012\u0005\bù\u0002\u0010\u0004\u001a\u0006\b÷\u0002\u0010ø\u0002R\u0018\u0010ý\u0002\u001a\u00030ú\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010ü\u0002R\u0017\u0010\u0080\u0003\u001a\u00020~8AX\u0080\u0004¢\u0006\b\u001a\u0006\bþ\u0002\u0010ÿ\u0002¨\u0006\u0084\u0003²\u0006\u000f\u0010\u0081\u0003\u001a\u00020z8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0082\u0003\u001a\u00020z8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0083\u0003\u001a\u00020(8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/packages/udp/PackagesUDPFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "", "setupFragment", "setUpScrollListener", "setupLoadingScreen", "showNewPackageLoadingScreenWhenInterstitialAdIsNotShown", "initializeProgressBarAnimation", "Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "failureData", "openRetryPrepareCheckoutDialog", "(Lcom/expedia/packages/data/PrepareCheckoutFailureReason;)V", "setupBottomPriceWidget", "setupStepIndicator", "setUpOneKeyLoyalty", "setupGtMessagingCard", "GTMessagingCard", "(Landroidx/compose/runtime/a;I)V", "", "toolbarHeightOffset", "()F", "setUpComposeFlightCard", "setUpAppShellHeaderAndPadding", "", "appShellPadding", "setStepIndicatorLayoutParams", "(I)V", "setUpTripsCoachMark", "setupToolbar", "showShareInToolbar", "collapseToolbar", "expandToolbar", "setupCustomerNotificationBanner", "setPackagesUdpHotelDetailsView", "setupPackagesGTProductCarousel", "setupPackagesLXCarousel", "setupPackagesToast", "Lph1/a;", "interaction", "Lmd0/fc0;", "startDate", "endDate", "Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;", "inputData", "Lkotlin/Function0;", "onDismiss", "HandleInteraction", "(Lph1/a;Lmd0/fc0;Lmd0/fc0;Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "setupFlightDetailsCardTitle", "setAncillaryCards", "Lro/b$e;", "ancillaryDetails", "openSeatSelectionPage", "(Lro/b$e;)V", "openBagSelectionPage", "showBackDialog", "Llq/a5;", "dialog", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "ancillaryType", "createAncillaryCkoDialog", "(Llq/a5;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "checkoutHandler", "observeAncillaryDialogData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "NewPackageLoadingScreen", "onFinishLoading$packages_release", "onFinishLoading", "ShowInterstitialAd", "handleNullSponsoredContent", "finishProgressBarAnimation", "setupFreeCancellationBanner", "OneKeyUDPCard", "scrollToGTCarousal$packages_release", "scrollToGTCarousal", "getGTPosition$packages_release", "()I", "getGTPosition", "scrollToActivityCarousal$packages_release", "scrollToActivityCarousal", "getActivityPosition$packages_release", "getActivityPosition", "AppShellHeaderAndPadding", "FlightCardSharedUIComponent", "", "resource", "handleEvent", "(Ljava/lang/String;)V", "showFavoriteInToolbar$packages_release", "showFavoriteInToolbar", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lcom/expedia/packages/udp/data/LodgingCardInput;", "lodgingCardInput", "LodgingComposeView", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/udp/data/LodgingCardInput;Landroidx/compose/runtime/a;I)V", "setupPackagesLoader", "ToastMessage", "GTCarouselComposeView", "LXCarouselComposeView", "link", "errorLinkExtraction$packages_release", "errorLinkExtraction", "showSurvey$packages_release", "showSurvey", "", "onBackPressed", "()Z", "onDestroy", "Lcom/expedia/packages/databinding/PackageUdpFragmentBinding;", "_binding", "Lcom/expedia/packages/databinding/PackageUdpFragmentBinding;", "Lkotlin/Triple;", "Lmd0/j31;", "Ly0/x;", "seatsPopUp", "Lkotlin/Triple;", "baggagePopUp", "Lcom/expedia/packages/udp/PackagesUDPFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/packages/udp/PackagesUDPFragmentViewModel;", "viewModel", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "containerViewModel$delegate", "getContainerViewModel", "()Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "containerViewModel", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "containerViewModelProvider", "Lxt3/a;", "getContainerViewModelProvider", "()Lxt3/a;", "setContainerViewModelProvider", "(Lxt3/a;)V", "viewModelProvider", "getViewModelProvider", "setViewModelProvider", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "sharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "getSharedViewModel", "()Lcom/expedia/packages/shared/PackagesSharedViewModel;", "setSharedViewModel", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "udsDialogHelper", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "getUdsDialogHelper", "()Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "setUdsDialogHelper", "(Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "survey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getSurvey", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setSurvey", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "setNavigationSource", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Lmr3/a;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "flightCardInterInteractionHandler", "Lmr3/a;", "getFlightCardInterInteractionHandler", "()Lmr3/a;", "setFlightCardInterInteractionHandler", "(Lmr3/a;)V", "Le52/e1;", "flightsLinkLauncherImpl", "Le52/e1;", "getFlightsLinkLauncherImpl", "()Le52/e1;", "setFlightsLinkLauncherImpl", "(Le52/e1;)V", "Loh1/h;", "lxCarouselViewModelFactory", "Loh1/h;", "getLxCarouselViewModelFactory", "()Loh1/h;", "setLxCarouselViewModelFactory", "(Loh1/h;)V", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "messagingCardsVM", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "getMessagingCardsVM", "()Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "setMessagingCardsVM", "(Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;)V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "setNamedDrawableFinder", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "messagingCardTracking", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "getMessagingCardTracking", "()Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "setMessagingCardTracking", "(Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;)V", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "customerNotificationBannerVM", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "getCustomerNotificationBannerVM", "()Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;", "setCustomerNotificationBannerVM", "(Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBannerVM;)V", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "chromeTabsHelper", "Lkotlin/jvm/functions/Function1;", "getChromeTabsHelper", "()Lkotlin/jvm/functions/Function1;", "setChromeTabsHelper", "(Lkotlin/jvm/functions/Function1;)V", "getChromeTabsHelper$annotations", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "customerNotificationTracking", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "getCustomerNotificationTracking", "()Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "setCustomerNotificationTracking", "(Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;)V", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "getPageIdentity", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "setPageIdentity", "(Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "Lvt3/b;", "Llq/pc;", "freeCancellationCardSubject", "Lvt3/b;", "getFreeCancellationCardSubject", "()Lvt3/b;", "setFreeCancellationCardSubject", "(Lvt3/b;)V", "getFreeCancellationCardSubject$annotations", "Lkotlin/Pair;", "splitTicketMessagingCardDataSubject", "getSplitTicketMessagingCardDataSubject", "setSplitTicketMessagingCardDataSubject", "getSplitTicketMessagingCardDataSubject$annotations", "Lzh1/s;", "lxGalleryVMFactory", "Lzh1/s;", "getLxGalleryVMFactory", "()Lzh1/s;", "setLxGalleryVMFactory", "(Lzh1/s;)V", "Lmi1/k;", "lxOverviewVMFactory", "Lmi1/k;", "getLxOverviewVMFactory", "()Lmi1/k;", "setLxOverviewVMFactory", "(Lmi1/k;)V", "Lzi1/u;", "lxStaticDetailsVMFactory", "Lzi1/u;", "getLxStaticDetailsVMFactory", "()Lzi1/u;", "setLxStaticDetailsVMFactory", "(Lzi1/u;)V", "Lgi1/b;", "lxOfferViewModelFactory", "Lgi1/b;", "getLxOfferViewModelFactory", "()Lgi1/b;", "setLxOfferViewModelFactory", "(Lgi1/b;)V", "Lvi1/b;", "lxReviewsVMFactory", "Lvi1/b;", "getLxReviewsVMFactory", "()Lvi1/b;", "setLxReviewsVMFactory", "(Lvi1/b;)V", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "bottomPriceSummaryWidgetViewModel", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "getBottomPriceSummaryWidgetViewModel", "()Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "setBottomPriceSummaryWidgetViewModel", "(Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;)V", "Lvh1/b;", "faqVMFactory", "Lvh1/b;", "getFaqVMFactory", "()Lvh1/b;", "setFaqVMFactory", "(Lvh1/b;)V", "Lk23/d;", "progressBarAnimator", "Lk23/d;", "getProgressBarAnimator", "()Lk23/d;", "statusBarHeight", "I", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Landroidx/core/widget/NestedScrollView$d;", "scrollListener", "Landroidx/core/widget/NestedScrollView$d;", "getScrollListener", "()Landroidx/core/widget/NestedScrollView$d;", "getScrollListener$annotations", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarData", "()Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "getBinding$packages_release", "()Lcom/expedia/packages/databinding/PackageUdpFragmentBinding;", "binding", "showDialog", "isFirstTime", "interactions", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUDPFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    private PackageUdpFragmentBinding _binding;
    public ABTestEvaluator abTestEvaluator;

    @NotNull
    private Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> baggagePopUp;
    public PackagesUDPBottomPriceSummaryWidgetViewModel bottomPriceSummaryWidgetViewModel;
    public BuildConfigProvider buildConfigProvider;
    public Function1<String, ChromeTabsHelper> chromeTabsHelper;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: containerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy containerViewModel;
    public InterfaceC83974a<PackageUDPContainerViewModel> containerViewModelProvider;
    public CustomerNotificationBannerVM customerNotificationBannerVM;
    public CustomerNotificationTracking customerNotificationTracking;
    public C77779b faqVMFactory;
    public InterfaceC53109a<FlightCardInterInteractionHandler> flightCardInterInteractionHandler;
    public InterfaceC24057e1 flightsLinkLauncherImpl;
    public C78332b<FlightsPlacard> freeCancellationCardSubject;
    public C57500h lxCarouselViewModelFactory;
    public C87361s lxGalleryVMFactory;
    public C30152b lxOfferViewModelFactory;
    public C52283k lxOverviewVMFactory;
    public C77827b lxReviewsVMFactory;
    public C87473u lxStaticDetailsVMFactory;
    public FlightsMessagingCardTracking messagingCardTracking;
    public FlightsRateDetailsMessagingCardsVM messagingCardsVM;
    public NamedDrawableFinder namedDrawableFinder;
    public PackagesNavigationSource navigationSource;
    public UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final C38631d progressBarAnimator;

    @NotNull
    private final NestedScrollView.InterfaceC3769d scrollListener;

    @NotNull
    private Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> seatsPopUp;
    public PackagesSharedViewModel sharedViewModel;
    public SignInLauncher signInLauncher;
    public C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject;
    private int statusBarHeight;
    public QualtricsSurvey survey;
    public TnLEvaluator tnLEvaluator;
    public UDSDialogHelper udsDialogHelper;
    public UserState userState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public ViewModelFactory viewModelFactory;
    public InterfaceC83974a<PackagesUDPFragmentViewModel> viewModelProvider;

    public PackagesUDPFragment() {
        Boolean bool = Boolean.TRUE;
        this.seatsPopUp = new Triple<>(null, bool, null);
        this.baggagePopUp = new Triple<>(null, bool, null);
        this.viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.z0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.viewModel_delegate$lambda$0(this.f54036d);
            }
        });
        this.containerViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.containerViewModel_delegate$lambda$1(this.f53893d);
            }
        });
        this.progressBarAnimator = new C38631d();
        this.compositeDisposable = new C83961b();
        this.scrollListener = new NestedScrollView.InterfaceC3769d() { // from class: com.expedia.packages.udp.b1
            @Override // androidx.core.widget.NestedScrollView.InterfaceC3769d
            /* renamed from: a */
            public final void mo15991a(NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
                PackagesUDPFragment.scrollListener$lambda$6(this.f53899a, nestedScrollView, i14, i15, i16, i17);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppShellHeaderAndPadding$lambda$26(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        packagesUDPFragment.AppShellHeaderAndPadding(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightCardSharedUIComponent$lambda$36$lambda$35$lambda$31$lambda$30$lambda$29 */
    public static final Unit m44585x42f5f3a8(InterfaceC84103o0 interfaceC84103o0, PackagesError packagesError, InterfaceC74590v interfaceC74590v, PackagesUDPFragment packagesUDPFragment) {
        C84086k.m264625d(interfaceC84103o0, null, null, new PackagesUDPFragment$FlightCardSharedUIComponent$1$1$1$1$1$1(packagesError, interfaceC74590v, packagesUDPFragment, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightCardSharedUIComponent$lambda$36$lambda$35$lambda$34$lambda$33 */
    public static final Unit m44586xae63fd4e(final PackagesUDPFragment packagesUDPFragment, InterfaceC74590v interfaceC74590v, C20520z c20520z, final InterfaceC84103o0 interfaceC84103o0, final InterfaceC53426d3 interfaceC53426d3, AbstractC32327f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FlightCardInterInteractionHandler flightCardInterInteractionHandler = packagesUDPFragment.getFlightCardInterInteractionHandler().get();
        Context contextRequireContext = packagesUDPFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        flightCardInterInteractionHandler.handleFlightCardInteraction(it, contextRequireContext, interfaceC74590v, c20520z, new Function1() { // from class: com.expedia.packages.udp.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.m44587x276eec86(interfaceC84103o0, packagesUDPFragment, interfaceC53426d3, (FlightCardCallbackEvents) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightCardSharedUIComponent$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32 */
    public static final Unit m44587x276eec86(InterfaceC84103o0 interfaceC84103o0, PackagesUDPFragment packagesUDPFragment, InterfaceC53426d3 interfaceC53426d3, FlightCardCallbackEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C84086k.m264625d(interfaceC84103o0, null, null, new PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1(event, packagesUDPFragment, interfaceC53426d3, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightCardSharedUIComponent$lambda$37(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.FlightCardSharedUIComponent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GTCarouselComposeView$lambda$63$lambda$58$lambda$57(AbstractC87369h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GTCarouselComposeView$lambda$63$lambda$60$lambda$59(InterfaceC53449i1 interfaceC53449i1, PackagesUDPFragment packagesUDPFragment, AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC87370i.b)) {
            packagesUDPFragment.getViewModel().handleGTCardInteraction(it);
        } else if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else {
            packagesUDPFragment.scrollToGTCarousal$packages_release();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GTCarouselComposeView$lambda$63$lambda$62$lambda$61(PackagesUDPFragment packagesUDPFragment) {
        ComposeView packagesGtMessageCard = packagesUDPFragment.getBinding$packages_release().packagesGtMessageCard;
        Intrinsics.checkNotNullExpressionValue(packagesGtMessageCard, "packagesGtMessageCard");
        ViewExtensionsKt.setVisibility(packagesGtMessageCard, false);
        ComposeView packagesGtProductCarouselCompose = packagesUDPFragment.getBinding$packages_release().packagesGtProductCarouselCompose;
        Intrinsics.checkNotNullExpressionValue(packagesGtProductCarouselCompose, "packagesGtProductCarouselCompose");
        ViewExtensionsKt.setVisibility(packagesGtProductCarouselCompose, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GTCarouselComposeView$lambda$64(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.GTCarouselComposeView(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void GTMessagingCard(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1457816978);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1457816978, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.GTMessagingCard (PackagesUDPFragment.kt:728)");
            }
            GTMessagingCardInput gTMessagingCardInput = (GTMessagingCardInput) C53493s2.m167614a(FlowWithLifecycleKt.rememberFlowWithLifecycle(getViewModel().getGTMessagingCardState(), null, null, interfaceC3048aMo12172C, 0, 6), null, null, interfaceC3048aMo12172C, 48, 2).getValue();
            PackageUIMessagingCardInputsInput packageGTMessagingCardInput = gTMessagingCardInput != null ? gTMessagingCardInput.getPackageGTMessagingCardInput() : null;
            if (packageGTMessagingCardInput != null) {
                PackageUIMessagingCardInputsInput packageUIMessagingCardInputsInput = new PackageUIMessagingCardInputsInput(packageGTMessagingCardInput.m148383a(), packageGTMessagingCardInput.m148384b());
                el2 el2Var = el2.f190503g;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(1830672593);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.packages.udp.v0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesUDPFragment.GTMessagingCard$lambda$22$lambda$21$lambda$20(this.f54019d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62588p.m194839b(null, packageUIMessagingCardInputsInput, el2Var, null, null, null, false, null, null, null, modifierM7352o, (Function0) objMo12199O, interfaceC3048aMo12172C, 384, 0, 1017);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesUDPFragment.GTMessagingCard$lambda$23(this.f54022d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GTMessagingCard$lambda$22$lambda$21$lambda$20(PackagesUDPFragment packagesUDPFragment) {
        packagesUDPFragment.scrollToGTCarousal$packages_release();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GTMessagingCard$lambda$23(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.GTMessagingCard(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void HandleInteraction(final AbstractC60047a abstractC60047a, final DateInput dateInput, final DateInput dateInput2, final ActivitiesCarousalInput activitiesCarousalInput, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1829904014);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC60047a) : interfaceC3048aMo12172C.mo12203Q(abstractC60047a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateInput2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(activitiesCarousalInput) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1829904014, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.HandleInteraction (PackagesUDPFragment.kt:1356)");
            }
            if (abstractC60047a instanceof AbstractC60047a.b) {
                interfaceC3048aMo12172C.mo12271u(-1262379054);
                AbstractC60047a.b bVar = (AbstractC60047a.b) abstractC60047a;
                DialogData dialogData = bVar.getDialogData();
                int i16 = i15;
                String activityId = bVar.getActivityId();
                C55172h.m171703h(dialogData, new PDPDataHelper(activityId != null ? activityId : "", bVar.getDateRange(), jc3.f193601h), getLxGalleryVMFactory(), getLxOverviewVMFactory(), getLxStaticDetailsVMFactory(), getLxReviewsVMFactory(), getFaqVMFactory(), true, false, function0, interfaceC3048aMo12172C, DialogData.f140702f | 12582912 | (PDPDataHelper.f248518d << 3) | (C87361s.f361694c << 6) | (C52283k.f209299c << 9) | (C87473u.f362153c << 12) | (C77827b.f318842c << 15) | (C77779b.f318629c << 18) | ((i16 << 15) & 1879048192), 256);
                function02 = function0;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                int i17 = i15;
                function02 = function0;
                if (abstractC60047a instanceof AbstractC60047a.a) {
                    interfaceC3048aMo12172C.mo12271u(-1261508574);
                    AbstractC60047a.a aVar = (AbstractC60047a.a) abstractC60047a;
                    DialogData dialogData2 = aVar.getDialogData();
                    String activityId2 = aVar.getActivityId();
                    LXOfferInputDataHelper lXOfferInputDataHelper = new LXOfferInputDataHelper(activityId2 == null ? "" : activityId2, null, jc3.f193601h, new ActivityDateRangeInput(dateInput2, dateInput), activitiesCarousalInput != null ? activitiesCarousalInput.getSelectedOffers() : null, 2, null);
                    C30152b lxOfferViewModelFactory = getLxOfferViewModelFactory();
                    interfaceC3048aMo12172C.mo12271u(1067703833);
                    int i18 = 57344 & i17;
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | (i18 == 16384);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.packages.udp.l1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesUDPFragment.HandleInteraction$lambda$82$lambda$81(this.f53959d, function02, (OfferTripAction) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1067711756);
                    boolean z14 = i18 == 16384;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: com.expedia.packages.udp.m1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PackagesUDPFragment.HandleInteraction$lambda$84$lambda$83(function02);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C24819c.m73627b(null, dialogData2, lXOfferInputDataHelper, lxOfferViewModelFactory, function1, (Function0) objMo12199O2, interfaceC3048aMo12172C, (DialogData.f140702f << 3) | (LXOfferInputDataHelper.f42177f << 6) | (C30152b.f112648c << 9), 1);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1260589145);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesUDPFragment.HandleInteraction$lambda$85(this.f53971d, abstractC60047a, dateInput, dateInput2, activitiesCarousalInput, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleInteraction$lambda$82$lambda$81(PackagesUDPFragment packagesUDPFragment, final Function0 function0, OfferTripAction offerTripAction) {
        packagesUDPFragment.getViewModel().handleActivityOfferInteraction(offerTripAction, new Function0() { // from class: com.expedia.packages.udp.j1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.HandleInteraction$lambda$82$lambda$81$lambda$80(function0);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleInteraction$lambda$82$lambda$81$lambda$80(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleInteraction$lambda$84$lambda$83(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleInteraction$lambda$85(PackagesUDPFragment packagesUDPFragment, AbstractC60047a abstractC60047a, DateInput dateInput, DateInput dateInput2, ActivitiesCarousalInput activitiesCarousalInput, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.HandleInteraction(abstractC60047a, dateInput, dateInput2, activitiesCarousalInput, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final boolean LXCarouselComposeView$lambda$66(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void LXCarouselComposeView$lambda$67(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    private static final boolean LXCarouselComposeView$lambda$69(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void LXCarouselComposeView$lambda$70(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    private static final AbstractC60047a LXCarouselComposeView$lambda$72(InterfaceC53449i1<AbstractC60047a> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LXCarouselComposeView$lambda$78$lambda$75$lambda$74(PackagesUDPFragment packagesUDPFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, AbstractC60047a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC60047a.c)) {
            LXCarouselComposeView$lambda$67(interfaceC53449i12, true);
            interfaceC53449i13.setValue(it);
        } else if (LXCarouselComposeView$lambda$69(interfaceC53449i1)) {
            LXCarouselComposeView$lambda$70(interfaceC53449i1, false);
        } else {
            packagesUDPFragment.scrollToActivityCarousal$packages_release();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LXCarouselComposeView$lambda$78$lambda$77$lambda$76(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        LXCarouselComposeView$lambda$67(interfaceC53449i1, false);
        interfaceC53449i12.setValue(AbstractC60047a.d.f238755b);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LXCarouselComposeView$lambda$79(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.LXCarouselComposeView(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingComposeView$lambda$53$lambda$52$lambda$51$lambda$50(PackagesError packagesError, InterfaceC74590v interfaceC74590v, LodgingCardInput lodgingCardInput, PackagesUDPFragment packagesUDPFragment) {
        ShoppingPathPrimers.PropertyPrimers propertyPrimers;
        PackagesError fallbackErrorCard;
        PackagesErrorButton button;
        UiLinkAction action;
        UiLinkAction.Resource resource;
        Uri uri;
        String value;
        InterfaceC57818k errorType = packagesError.getErrorType();
        if (errorType == InterfaceC57818k.c.f229950d || errorType == InterfaceC57818k.c.f229951e) {
            PackagesErrorButton button2 = packagesError.getButton();
            C68042r.m213549l(interfaceC74590v, button2 != null ? button2.getClientSideAnalytics() : null);
            ShoppingPathPrimers shoppingPathPrimers = lodgingCardInput.getShoppingPathPrimers();
            if (shoppingPathPrimers != null && (propertyPrimers = shoppingPathPrimers.getPropertyPrimers()) != null && (fallbackErrorCard = propertyPrimers.getFallbackErrorCard()) != null && (button = fallbackErrorCard.getButton()) != null && (action = button.getAction()) != null && (resource = action.getResource()) != null && (uri = resource.getUri()) != null && (value = uri.getValue()) != null) {
                packagesUDPFragment.errorLinkExtraction$packages_release(value);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingComposeView$lambda$54(PackagesUDPFragment packagesUDPFragment, ShoppingPathPrimers shoppingPathPrimers, LodgingCardInput lodgingCardInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.LodgingComposeView(shoppingPathPrimers, lodgingCardInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NewPackageLoadingScreen$lambda$8(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.NewPackageLoadingScreen(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyUDPCard$lambda$16$lambda$15(PackagesUDPFragment packagesUDPFragment, String str) {
        if (str != null) {
            packagesUDPFragment.handleEvent(str);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyUDPCard$lambda$18$lambda$17(PackagesUDPFragment packagesUDPFragment, String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        packagesUDPFragment.handleEvent(resource);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyUDPCard$lambda$19(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.OneKeyUDPCard(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowInterstitialAd$lambda$10(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.ShowInterstitialAd(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToastMessage$lambda$55(PackagesUDPFragment packagesUDPFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packagesUDPFragment.ToastMessage(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void checkoutHandler() {
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = this.seatsPopUp.m122990f();
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f2 = this.baggagePopUp.m122990f();
        boolean zBooleanValue = getViewModel().getAncillaryDetails(FlightsConstants.FlightsAncillaryType.SEAT) != null ? this.seatsPopUp.m122989e().booleanValue() : false;
        boolean zBooleanValue2 = getViewModel().getAncillaryDetails(FlightsConstants.FlightsAncillaryType.BAG) != null ? this.baggagePopUp.m122989e().booleanValue() : false;
        if (this.seatsPopUp.m122988d() != null && zBooleanValue && snapshotStateMapM122990f != null) {
            C24080m0 c24080m0 = C24080m0.f85030a;
            j31 j31VarM122988d = this.seatsPopUp.m122988d();
            c24080m0.m70970c(String.valueOf(j31VarM122988d != null ? j31VarM122988d.name() : null), snapshotStateMapM122990f);
        } else {
            if (this.baggagePopUp.m122988d() == null || !zBooleanValue2 || snapshotStateMapM122990f2 == null) {
                getBinding$packages_release().pkgBottomPriceContainer.getViewModel().openWebCheckout();
                return;
            }
            C24080m0 c24080m02 = C24080m0.f85030a;
            j31 j31VarM122988d2 = this.baggagePopUp.m122988d();
            c24080m02.m70970c(String.valueOf(j31VarM122988d2 != null ? j31VarM122988d2.name() : null), snapshotStateMapM122990f2);
        }
    }

    private final void collapseToolbar() {
        UDSToolbar uDSToolbar = getBinding$packages_release().packagesUdpToolbar;
        uDSToolbar.setToolbarTitle("");
        uDSToolbar.setToolbarSubtitle("");
        uDSToolbar.updateElevationOnScroll(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageUDPContainerViewModel containerViewModel_delegate$lambda$1(PackagesUDPFragment packagesUDPFragment) {
        return (PackageUDPContainerViewModel) packagesUDPFragment.getViewModelFactory().newViewModel((Fragment) packagesUDPFragment, (InterfaceC83974a) packagesUDPFragment.getContainerViewModelProvider());
    }

    private final void createAncillaryCkoDialog(final FlightsDialogFragment dialog, final FlightsConstants.FlightsAncillaryType ancillaryType) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        getBinding$packages_release().checkoutDialog.addView(composeView);
        composeView.setContent(C76975c.m241306c(278712004, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.2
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
                    C3049b.m12472S(278712004, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.<anonymous> (PackagesUDPFragment.kt:1557)");
                }
                interfaceC3048a.mo12271u(-1529403195);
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
                    PackagesUDPFragment packagesUDPFragment = this;
                    packagesUDPFragment.seatsPopUp = new Triple(packagesUDPFragment.seatsPopUp.m122988d(), this.seatsPopUp.m122989e(), snapshotStateMap);
                } else {
                    PackagesUDPFragment packagesUDPFragment2 = this;
                    packagesUDPFragment2.baggagePopUp = new Triple(packagesUDPFragment2.baggagePopUp.m122988d(), this.baggagePopUp.m122989e(), snapshotStateMap);
                }
                final C24064h c24064h = new C24064h((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), this.getFlightsLinkLauncherImpl(), null, null, 4, null);
                final PackagesUDPFragment packagesUDPFragment3 = this;
                final FlightsDialogFragment flightsDialogFragment = dialog;
                kotlin.Function0.m31514c(C76975c.m241308e(-1915444487, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.2.1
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
                            C3049b.m12472S(-1915444487, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1569)");
                        }
                        InterfaceC74591w packageUDPTracking = packagesUDPFragment3.getViewModel().getPackageUDPTracking();
                        final FlightsDialogFragment flightsDialogFragment2 = flightsDialogFragment;
                        final SnapshotStateMap<String, Boolean> snapshotStateMap2 = snapshotStateMap;
                        final C24064h c24064h2 = c24064h;
                        final PackagesUDPFragment packagesUDPFragment4 = packagesUDPFragment3;
                        C66903q.m209707F(packageUDPTracking, C76975c.m241308e(1986063845, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.2.1.1

                            /* compiled from: PackagesUDPFragment.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.packages.udp.PackagesUDPFragment$createAncillaryCkoDialog$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C895281 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ C24064h $actionHandler;
                                final /* synthetic */ FlightsDialogFragment $dialog;
                                final /* synthetic */ SnapshotStateMap<String, Boolean> $dialogState;
                                final /* synthetic */ PackagesUDPFragment this$0;

                                public C895281(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, C24064h c24064h, PackagesUDPFragment packagesUDPFragment) {
                                    this.$dialog = flightsDialogFragment;
                                    this.$dialogState = snapshotStateMap;
                                    this.$actionHandler = c24064h;
                                    this.this$0 = packagesUDPFragment;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(PackagesUDPFragment packagesUDPFragment, SnapshotStateMap snapshotStateMap, FlightsDialogFragment flightsDialogFragment) {
                                    packagesUDPFragment.getBinding$packages_release().pkgBottomPriceContainer.getViewModel().openWebCheckout();
                                    snapshotStateMap.put(flightsDialogFragment.getDialogId().name(), Boolean.FALSE);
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
                                        C3049b.m12472S(-293097461, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1571)");
                                    }
                                    FlightsDialogFragment flightsDialogFragment = this.$dialog;
                                    SnapshotStateMap<String, Boolean> snapshotStateMap = this.$dialogState;
                                    C24064h c24064h = this.$actionHandler;
                                    Boolean bool = Boolean.TRUE;
                                    interfaceC3048a.mo12271u(-1079070872);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$dialog);
                                    final PackagesUDPFragment packagesUDPFragment = this.this$0;
                                    final SnapshotStateMap<String, Boolean> snapshotStateMap2 = this.$dialogState;
                                    final FlightsDialogFragment flightsDialogFragment2 = this.$dialog;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function0() { // from class: com.expedia.packages.udp.w1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PackagesUDPFragment.C168912.AnonymousClass1.C895271.C895281.invoke$lambda$1$lambda$0(packagesUDPFragment, snapshotStateMap2, flightsDialogFragment2);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C24071j0.m70943x(flightsDialogFragment, snapshotStateMap, c24064h, bool, (Function0) objMo12199O, null, interfaceC3048a, (C24064h.f84918e << 6) | 3120, 32);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }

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
                                    C3049b.m12472S(1986063845, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.createAncillaryCkoDialog.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1570)");
                                }
                                kotlin.Function0.m31516e(C76975c.m241308e(-293097461, true, new C895281(flightsDialogFragment2, snapshotStateMap2, c24064h2, packagesUDPFragment4), interfaceC3048a3, 54), interfaceC3048a3, 6);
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
                        AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails = this.getViewModel().getAncillaryDetails(ancillaryType);
                        if (ancillaryDetails != null) {
                            this.openSeatSelectionPage(ancillaryDetails);
                        }
                        snapshotStateMap.put("SEAT_SELECTION_DIALOG", Boolean.FALSE);
                    }
                } else if (Intrinsics.m123810e(snapshotStateMap.get("PAID_BAGS_DIALOG"), Boolean.TRUE)) {
                    AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails2 = this.getViewModel().getAncillaryDetails(ancillaryType);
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

    private final void expandToolbar() {
        UDSToolbar uDSToolbar = getBinding$packages_release().packagesUdpToolbar;
        uDSToolbar.setToolbarTitle(getToolbarData().getTitle());
        uDSToolbar.setToolbarSubtitle(getToolbarData().getSubtitle());
        uDSToolbar.updateElevationOnScroll(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackageUDPContainerViewModel getContainerViewModel() {
        return (PackageUDPContainerViewModel) this.containerViewModel.getValue();
    }

    private final ToolbarData getToolbarData() {
        return getViewModel().getToolbarData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesUDPFragmentViewModel getViewModel() {
        return (PackagesUDPFragmentViewModel) this.viewModel.getValue();
    }

    private final void initializeProgressBarAnimation() {
        C38631d c38631d = this.progressBarAnimator;
        UDSLoader progressBar = getBinding$packages_release().progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        c38631d.m115513c(progressBar, 12000L, 500.0f, true, Float.valueOf(0.0f), new Function0() { // from class: com.expedia.packages.udp.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.initializeProgressBarAnimation$lambda$7(this.f54015d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeProgressBarAnimation$lambda$7(PackagesUDPFragment packagesUDPFragment) {
        packagesUDPFragment.getSharedViewModel().setPackageLoadingScreenTracker(PkgLoadingScreen.UDP);
        UDSScrim packagesUdpBottomScrim = packagesUDPFragment.getBinding$packages_release().packagesUdpBottomScrim;
        Intrinsics.checkNotNullExpressionValue(packagesUdpBottomScrim, "packagesUdpBottomScrim");
        ViewExtensionsKt.setVisibility(packagesUdpBottomScrim, true);
        packagesUDPFragment.getBinding$packages_release().progressBar.setVisibility(8);
        ViewParent parent = packagesUDPFragment.getBinding$packages_release().loadingScreen.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(packagesUDPFragment.getBinding$packages_release().loadingScreen);
        }
        packagesUDPFragment.onFinishLoading$packages_release();
        return Unit.f159932a;
    }

    private final void observeAncillaryDialogData() {
        getBinding$packages_release().checkoutDialog.removeAllViews();
        getViewModel().getSeatAncillaryCheckOutDialogData().m18669j(getViewLifecycleOwner(), new PackagesUDPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.udp.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.observeAncillaryDialogData$lambda$103(this.f53913d, (FlightsDialogFragment) obj);
            }
        }));
        getViewModel().getBaggageAncillaryCheckOutDialogData().m18669j(getViewLifecycleOwner(), new PackagesUDPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.udp.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.observeAncillaryDialogData$lambda$104(this.f53917d, (FlightsDialogFragment) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryDialogData$lambda$103(PackagesUDPFragment packagesUDPFragment, FlightsDialogFragment flightsDialogFragment) {
        packagesUDPFragment.seatsPopUp = new Triple<>(flightsDialogFragment.getDialogId(), packagesUDPFragment.seatsPopUp.m122989e(), packagesUDPFragment.seatsPopUp.m122990f());
        Intrinsics.m123812g(flightsDialogFragment);
        packagesUDPFragment.createAncillaryCkoDialog(flightsDialogFragment, FlightsConstants.FlightsAncillaryType.SEAT);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryDialogData$lambda$104(PackagesUDPFragment packagesUDPFragment, FlightsDialogFragment flightsDialogFragment) {
        packagesUDPFragment.baggagePopUp = new Triple<>(flightsDialogFragment.getDialogId(), packagesUDPFragment.baggagePopUp.m122989e(), packagesUDPFragment.baggagePopUp.m122990f());
        Intrinsics.m123812g(flightsDialogFragment);
        packagesUDPFragment.createAncillaryCkoDialog(flightsDialogFragment, FlightsConstants.FlightsAncillaryType.BAG);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(PackagesUDPFragment packagesUDPFragment, String str, Bundle bundle) {
        Object serializable;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        PackagesUDPFragmentViewModel viewModel = packagesUDPFragment.getViewModel();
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
        viewModel.handleAncillaryBookingResult(string, string2, (FlightsConstants.FlightsAncillaryType) serializable);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(PackagesUDPFragment packagesUDPFragment, ViewType viewType) {
        View viewFindViewById = packagesUDPFragment.getBinding$packages_release().getRoot().findViewById(((ViewType.Widget) viewType).getId());
        if (viewFindViewById != null) {
            viewFindViewById.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openBagSelectionPage(AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails) {
        j31 j31VarM122988d = this.baggagePopUp.m122988d();
        Boolean bool = Boolean.FALSE;
        Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> triple = new Triple<>(j31VarM122988d, bool, this.baggagePopUp.m122990f());
        this.baggagePopUp = triple;
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = triple.m122990f();
        if (snapshotStateMapM122990f != null) {
            snapshotStateMapM122990f.put("BAGS_POPUP_ON_CHECKOUT", bool);
        }
        getViewModel().setAncillaryDetails(ancillaryDetails, FlightsConstants.FlightsAncillaryType.BAG);
        getNavigationSource().navigateFromPackageToBagSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openRetryPrepareCheckoutDialog(PrepareCheckoutFailureReason failureData) {
        UDSDialog uDSDialog = new UDSDialog(null, 1, null);
        uDSDialog.setDialogHelper(getUdsDialogHelper());
        uDSDialog.setViewModel(new PrepareCheckoutFailureDialogViewModel(failureData, getViewModel().getRetryCheckoutButtonClick()));
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        uDSDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openSeatSelectionPage(AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails) {
        j31 j31VarM122988d = this.seatsPopUp.m122988d();
        Boolean bool = Boolean.FALSE;
        Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> triple = new Triple<>(j31VarM122988d, bool, this.seatsPopUp.m122990f());
        this.seatsPopUp = triple;
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = triple.m122990f();
        if (snapshotStateMapM122990f != null) {
            snapshotStateMapM122990f.put("SEATS_POPUP_ON_CHECKOUT", bool);
        }
        getViewModel().setAncillaryDetails(ancillaryDetails, FlightsConstants.FlightsAncillaryType.SEAT);
        getNavigationSource().navigateFromPackageToSeatSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollListener$lambda$6(PackagesUDPFragment packagesUDPFragment, NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
        if (i15 > 0) {
            C35549b.m106122d("PACKAGES_UDP", C33416e.f126056a.m99023f());
        }
        if (packagesUDPFragment.getViewModel().getShouldUseAppShellToolbar()) {
            if (i15 > packagesUDPFragment.getBinding$packages_release().appShellHeaderAndPadding.getHeight()) {
                packagesUDPFragment.expandToolbar();
            } else {
                packagesUDPFragment.collapseToolbar();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToActivityCarousal$lambda$25(PackagesUDPFragment packagesUDPFragment, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        packagesUDPFragment.getBinding$packages_release().scrollableDetailsContainer.scrollTo(0, ((Integer) animatedValue).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToGTCarousal$lambda$24(PackagesUDPFragment packagesUDPFragment, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        packagesUDPFragment.getBinding$packages_release().scrollableDetailsContainer.scrollTo(0, ((Integer) animatedValue).intValue());
    }

    private final void setAncillaryCards() {
        getViewModel().getPopulateSeatAncillaryCriteria().m18669j(getViewLifecycleOwner(), new PackagesUDPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.udp.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setAncillaryCards$lambda$91(this.f53999d, (FlightsAncillaryCriteriaInput) obj);
            }
        }));
        getViewModel().getPopulateBagAncillaryCriteria().m18669j(getViewLifecycleOwner(), new PackagesUDPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.udp.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setAncillaryCards$lambda$96(this.f54009d, (FlightsAncillaryCriteriaInput) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAncillaryCards$lambda$91(final PackagesUDPFragment packagesUDPFragment, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput) {
        packagesUDPFragment.getBinding$packages_release().seatAncillary.setContent(new AncillaryInputData(flightsAncillaryCriteriaInput, null, new PackagesUDPFragment$setAncillaryCards$1$1(packagesUDPFragment), new Function0() { // from class: com.expedia.packages.udp.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        }, new Function1() { // from class: com.expedia.packages.udp.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setAncillaryCards$lambda$91$lambda$88(this.f53892d, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        }, new Function1() { // from class: com.expedia.packages.udp.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setAncillaryCards$lambda$91$lambda$89(this.f53898d, (d01) obj);
            }
        }, flightsAncillaryCriteriaInput != null ? packagesUDPFragment.getViewModel().getCachedData(flightsAncillaryCriteriaInput.getAncillaryType()) : null, packagesUDPFragment.getViewModel().getPackageUDPTracking()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAncillaryCards$lambda$91$lambda$88(PackagesUDPFragment packagesUDPFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data seatAncillaryDetails) {
        Intrinsics.checkNotNullParameter(seatAncillaryDetails, "seatAncillaryDetails");
        packagesUDPFragment.getViewModel().setAncillaryDetails(seatAncillaryDetails, FlightsConstants.FlightsAncillaryType.SEAT);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAncillaryCards$lambda$91$lambda$89(PackagesUDPFragment packagesUDPFragment, d01 flightsAncillaryDisplayAction) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDisplayAction, "flightsAncillaryDisplayAction");
        packagesUDPFragment.getViewModel().checkDisplayAction(flightsAncillaryDisplayAction, FlightsConstants.FlightsAncillaryType.SEAT);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAncillaryCards$lambda$96(final PackagesUDPFragment packagesUDPFragment, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput) {
        packagesUDPFragment.getBinding$packages_release().bagAncillary.setContent(new AncillaryInputData(flightsAncillaryCriteriaInput, null, new PackagesUDPFragment$setAncillaryCards$2$1(packagesUDPFragment), new Function0() { // from class: com.expedia.packages.udp.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        }, new Function1() { // from class: com.expedia.packages.udp.e1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setAncillaryCards$lambda$96$lambda$93(this.f53918d, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        }, new Function1() { // from class: com.expedia.packages.udp.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setAncillaryCards$lambda$96$lambda$94(this.f53924d, (d01) obj);
            }
        }, flightsAncillaryCriteriaInput != null ? packagesUDPFragment.getViewModel().getCachedData(flightsAncillaryCriteriaInput.getAncillaryType()) : null, packagesUDPFragment.getViewModel().getPackageUDPTracking()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAncillaryCards$lambda$96$lambda$93(PackagesUDPFragment packagesUDPFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data bagAncillaryDetails) {
        Intrinsics.checkNotNullParameter(bagAncillaryDetails, "bagAncillaryDetails");
        packagesUDPFragment.getViewModel().setAncillaryDetails(bagAncillaryDetails, FlightsConstants.FlightsAncillaryType.BAG);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAncillaryCards$lambda$96$lambda$94(PackagesUDPFragment packagesUDPFragment, d01 flightsAncillaryDisplayAction) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDisplayAction, "flightsAncillaryDisplayAction");
        packagesUDPFragment.getViewModel().checkDisplayAction(flightsAncillaryDisplayAction, FlightsConstants.FlightsAncillaryType.BAG);
        return Unit.f159932a;
    }

    private final void setPackagesUdpHotelDetailsView() {
        getBinding$packages_release().packagesUdpLodgingDetails.disposeComposition();
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getHotelDetailsHeaderSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PackagesUdpHotelDetailsHeader packagesUdpHotelDetailsHeader) {
                PackagesUDPFragment.this.getBinding$packages_release().hotelsHeadingHolder.setData(packagesUdpHotelDetailsHeader.getHeading());
                if (packagesUdpHotelDetailsHeader.getSubHeading() != null) {
                    PackagesUDPFragment.this.getBinding$packages_release().hotelsSubheadingHolder.setData(packagesUdpHotelDetailsHeader.getSubHeading());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getLodgingShoppingPathPrimersReceived().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(final LodgingCardInput lodgingCardInput) {
                final ShoppingPathPrimers shoppingPathPrimers = lodgingCardInput.getShoppingPathPrimers();
                ComposeView packagesUdpLodgingDetails = PackagesUDPFragment.this.getBinding$packages_release().packagesUdpLodgingDetails;
                Intrinsics.checkNotNullExpressionValue(packagesUdpLodgingDetails, "packagesUdpLodgingDetails");
                ViewExtensionsKt.setVisibility(packagesUdpLodgingDetails, true);
                ComposeView composeView = PackagesUDPFragment.this.getBinding$packages_release().packagesUdpLodgingDetails;
                final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                composeView.setContent(C76975c.m241306c(-902110893, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.2.1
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
                            C3049b.m12472S(-902110893, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1104)");
                        }
                        final PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                        final ShoppingPathPrimers shoppingPathPrimers2 = shoppingPathPrimers;
                        final LodgingCardInput lodgingCardInput2 = lodgingCardInput;
                        kotlin.Function0.m31516e(C76975c.m241308e(-1046952071, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.2.1.1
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
                                    C3049b.m12472S(-1046952071, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1105)");
                                }
                                InterfaceC74591w packageUDPTracking = packagesUDPFragment2.getViewModel().getPackageUDPTracking();
                                final PackagesUDPFragment packagesUDPFragment3 = packagesUDPFragment2;
                                final ShoppingPathPrimers shoppingPathPrimers3 = shoppingPathPrimers2;
                                final LodgingCardInput lodgingCardInput3 = lodgingCardInput2;
                                C66903q.m209707F(packageUDPTracking, C76975c.m241308e(-78393331, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.2.1.1.1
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
                                            C3049b.m12472S(-78393331, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setPackagesUdpHotelDetailsView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1106)");
                                        }
                                        PackagesUDPFragment packagesUDPFragment4 = packagesUDPFragment3;
                                        ShoppingPathPrimers shoppingPathPrimers4 = shoppingPathPrimers3;
                                        LodgingCardInput lodgingCardInput4 = lodgingCardInput3;
                                        Intrinsics.m123812g(lodgingCardInput4);
                                        packagesUDPFragment4.LodgingComposeView(shoppingPathPrimers4, lodgingCardInput4, interfaceC3048a3, 0);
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
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
    }

    private final void setStepIndicatorLayoutParams(int appShellPadding) {
        ViewGroup.LayoutParams layoutParams = getBinding$packages_release().stepIndicatorWidget.getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int i14 = -appShellPadding;
        layoutParams2.setMarginStart(i14);
        layoutParams2.setMarginEnd(i14);
        layoutParams2.width = getResources().getDisplayMetrics().widthPixels;
        getBinding$packages_release().stepIndicatorWidget.setLayoutParams(layoutParams2);
    }

    private final void setUpAppShellHeaderAndPadding() {
        getBinding$packages_release().appShellHeaderAndPadding.disposeComposition();
        ComposeView appShellHeaderAndPadding = getBinding$packages_release().appShellHeaderAndPadding;
        Intrinsics.checkNotNullExpressionValue(appShellHeaderAndPadding, "appShellHeaderAndPadding");
        ViewExtensionsKt.setVisibility(appShellHeaderAndPadding, true);
        getBinding$packages_release().appShellHeaderAndPadding.setContent(C76975c.m241306c(-776300546, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpAppShellHeaderAndPadding.1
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
                    C3049b.m12472S(-776300546, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpAppShellHeaderAndPadding.<anonymous> (PackagesUDPFragment.kt:813)");
                }
                final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                C53878c.m168816a(null, null, null, C76975c.m241308e(-1899474556, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpAppShellHeaderAndPadding.1.1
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
                            C3049b.m12472S(-1899474556, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpAppShellHeaderAndPadding.<anonymous>.<anonymous> (PackagesUDPFragment.kt:814)");
                        }
                        final PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                        kotlin.Function0.m31514c(C76975c.m241308e(1692900729, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpAppShellHeaderAndPadding.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) throws Resources.NotFoundException {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1692900729, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpAppShellHeaderAndPadding.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:815)");
                                }
                                packagesUDPFragment2.AppShellHeaderAndPadding(interfaceC3048a3, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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

    private final void setUpComposeFlightCard() {
        getBinding$packages_release().flightLegDetailContainerCompose.disposeComposition();
        ComposeView flightLegDetailContainerCompose = getBinding$packages_release().flightLegDetailContainerCompose;
        Intrinsics.checkNotNullExpressionValue(flightLegDetailContainerCompose, "flightLegDetailContainerCompose");
        ViewExtensionsKt.setVisibility(flightLegDetailContainerCompose, true);
        getBinding$packages_release().flightLegDetailContainerCompose.setContent(C76975c.m241306c(995224584, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpComposeFlightCard.1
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
                    C3049b.m12472S(995224584, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpComposeFlightCard.<anonymous> (PackagesUDPFragment.kt:801)");
                }
                final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                kotlin.Function0.m31516e(C76975c.m241308e(943212706, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpComposeFlightCard.1.1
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
                            C3049b.m12472S(943212706, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpComposeFlightCard.<anonymous>.<anonymous> (PackagesUDPFragment.kt:802)");
                        }
                        InterfaceC74591w packageUDPTracking = packagesUDPFragment.getViewModel().getPackageUDPTracking();
                        final PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                        C66903q.m209707F(packageUDPTracking, C76975c.m241308e(-858540402, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpComposeFlightCard.1.1.1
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
                                    C3049b.m12472S(-858540402, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpComposeFlightCard.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:803)");
                                }
                                packagesUDPFragment2.FlightCardSharedUIComponent(interfaceC3048a3, 0);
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
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void setUpOneKeyLoyalty() {
        getBinding$packages_release().packagesUdpOnekeyLoyalty.disposeComposition();
        getBinding$packages_release().packagesUdpOnekeyLoyalty.setVisibility(0);
        getBinding$packages_release().packagesUdpOnekeyLoyalty.setContent(C76975c.m241306c(1106877645, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpOneKeyLoyalty.1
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
                    C3049b.m12472S(1106877645, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpOneKeyLoyalty.<anonymous> (PackagesUDPFragment.kt:665)");
                }
                final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                kotlin.Function0.m31516e(C76975c.m241308e(1063933543, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setUpOneKeyLoyalty.1.1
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
                            C3049b.m12472S(1063933543, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setUpOneKeyLoyalty.<anonymous>.<anonymous> (PackagesUDPFragment.kt:666)");
                        }
                        packagesUDPFragment.OneKeyUDPCard(interfaceC3048a2, 0);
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

    private final void setUpScrollListener() {
        getBinding$packages_release().scrollableDetailsContainer.setOnScrollChangeListener(this.scrollListener);
    }

    private final void setUpTripsCoachMark() {
        getBinding$packages_release().udpPackageComposeTripsCoachmark.setContent(ComposableSingletons$PackagesUDPFragmentKt.INSTANCE.m280035getLambda3$packages_release());
    }

    private final void setupBottomPriceWidget() {
        getBinding$packages_release().pkgBottomPriceContainer.setup(getBottomPriceSummaryWidgetViewModel(), getViewModel().getAccessibilityProvider(), new Function0() { // from class: com.expedia.packages.udp.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.setupBottomPriceWidget$lambda$12(this.f54021d);
            }
        }, new Function0() { // from class: com.expedia.packages.udp.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.setupBottomPriceWidget$lambda$13(this.f54027d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupBottomPriceWidget$lambda$12(PackagesUDPFragment packagesUDPFragment) {
        packagesUDPFragment.showSurvey$packages_release();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupBottomPriceWidget$lambda$13(PackagesUDPFragment packagesUDPFragment) {
        packagesUDPFragment.checkoutHandler();
        return Unit.f159932a;
    }

    private final void setupCustomerNotificationBanner() {
        getBinding$packages_release().packagesCustomerNotificationBanner.setup(getCustomerNotificationBannerVM(), getChromeTabsHelper(), getCustomerNotificationTracking(), getPageIdentity());
        getViewModel().makeCustomerNotificationsCall();
    }

    private final void setupFlightDetailsCardTitle() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getFlightsRateDetailsResponseReceived().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupFlightDetailsCardTitle.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                Pair<String, List<String>> flightsTitle = PackagesUDPFragment.this.getViewModel().getFlightsTitle();
                String strM122967a = flightsTitle.m122967a();
                List<String> listM122968b = flightsTitle.m122968b();
                PackagesUDPFragment.this.getBinding$packages_release().flightsSubheadingContainer.removeAllViews();
                if (strM122967a == null) {
                    PackagesUDPFragment.this.getBinding$packages_release().flightsHeadingHolder.setVisibility(8);
                    return;
                }
                PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                packagesUDPFragment.getBinding$packages_release().flightsHeadingHolder.setData(strM122967a);
                if (listM122968b != null) {
                    for (String str : listM122968b) {
                        TextView textView = new TextView(packagesUDPFragment.getContext());
                        textView.setText(str);
                        textView.setTextAppearance(C18515R.style.TextTypographyParagraphType300);
                        textView.setTextColor(textView.getContext().getColor(C18515R.color.typography__subheading__text_color));
                        packagesUDPFragment.getBinding$packages_release().flightsSubheadingContainer.addView(textView);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void setupFragment() {
        setUpAppShellHeaderAndPadding();
        setUpTripsCoachMark();
        setupToolbar();
        setupLoadingScreen();
        setPackagesUdpHotelDetailsView();
        setUpComposeFlightCard();
        setupFlightDetailsCardTitle();
        setupCustomerNotificationBanner();
        setupBottomPriceWidget();
        setupFreeCancellationBanner();
        setupPackagesGTProductCarousel();
        setupPackagesLXCarousel();
        setupPackagesLoader();
        setupPackagesToast();
        setupGtMessagingCard();
        setUpScrollListener();
        getViewModel().getTripSaveItemLoader().m18669j(getViewLifecycleOwner(), new PackagesUDPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.udp.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesUDPFragment.setupFragment$lambda$5(this.f53934d, (Boolean) obj);
            }
        }));
        getBinding$packages_release().packagesSplitTicketMessagingCard.setup(getSplitTicketMessagingCardDataSubject(), true);
        if (getViewModel().isUDPCancelRefundEnabled()) {
            getBinding$packages_release().packagesMessagingCardContainerV2.setup(getNavigationSource(), getSignInLauncher(), getMessagingCardsVM(), getNamedDrawableFinder(), getMessagingCardTracking(), getChromeTabsHelper());
        } else {
            getBinding$packages_release().packagesMessagingCardContainer.setup(getNavigationSource(), getSignInLauncher(), getMessagingCardsVM(), getNamedDrawableFinder(), getMessagingCardTracking(), getChromeTabsHelper());
        }
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getCommunicateCheckoutStateSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupFragment.2
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<PrepareCheckoutData> eGResult) {
                if (eGResult instanceof EGResult.Loading) {
                    FrameLayout checkoutLoading = PackagesUDPFragment.this.getBinding$packages_release().checkoutLoading;
                    Intrinsics.checkNotNullExpressionValue(checkoutLoading, "checkoutLoading");
                    ViewExtensionsKt.setVisibility(checkoutLoading, true);
                    return;
                }
                FrameLayout checkoutLoading2 = PackagesUDPFragment.this.getBinding$packages_release().checkoutLoading;
                Intrinsics.checkNotNullExpressionValue(checkoutLoading2, "checkoutLoading");
                ViewExtensionsKt.setVisibility(checkoutLoading2, false);
                PrepareCheckoutData data = eGResult.getData();
                PrepareCheckoutFailureReason failureReason = data != null ? data.getFailureReason() : null;
                if (failureReason != null) {
                    PackagesUDPFragment.this.openRetryPrepareCheckoutDialog(failureReason);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        getViewModel().getRetryCheckoutButtonClick().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupFragment.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Boolean, ClickAnalytics> pair) {
                if (pair.m122970e().booleanValue()) {
                    PackagesUDPFragment.this.getBinding$packages_release().pkgBottomPriceContainer.getViewModel().openWebCheckout();
                } else {
                    PackagesUDPFragment.this.getViewModel().navigateToSearch();
                }
                PackagesUDPFragment.this.getViewModel().trackPrepareCheckoutData(pair.m122971f());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupFragment$lambda$5(PackagesUDPFragment packagesUDPFragment, Boolean bool) {
        UDSFloatingLoader packagesSaveLoader = packagesUDPFragment.getBinding$packages_release().packagesSaveLoader;
        Intrinsics.checkNotNullExpressionValue(packagesSaveLoader, "packagesSaveLoader");
        Intrinsics.m123812g(bool);
        ViewExtensionsKt.setVisibility(packagesSaveLoader, bool.booleanValue());
        return Unit.f159932a;
    }

    private final void setupGtMessagingCard() {
        if (getViewModel().isSharedUIGTCarouselEnabled()) {
            getBinding$packages_release().packagesGtMessageCard.disposeComposition();
            ComposeView packagesGtMessageCard = getBinding$packages_release().packagesGtMessageCard;
            Intrinsics.checkNotNullExpressionValue(packagesGtMessageCard, "packagesGtMessageCard");
            ViewExtensionsKt.setVisibility(packagesGtMessageCard, true);
            getBinding$packages_release().packagesGtMessageCard.setContent(C76975c.m241306c(-14081618, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupGtMessagingCard.1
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
                        C3049b.m12472S(-14081618, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupGtMessagingCard.<anonymous> (PackagesUDPFragment.kt:718)");
                    }
                    final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                    kotlin.Function0.m31516e(C76975c.m241308e(2132689992, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupGtMessagingCard.1.1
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
                                C3049b.m12472S(2132689992, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupGtMessagingCard.<anonymous>.<anonymous> (PackagesUDPFragment.kt:719)");
                            }
                            InterfaceC74591w packageUDPTracking = packagesUDPFragment.getViewModel().getPackageUDPTracking();
                            final PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                            C66903q.m209707F(packageUDPTracking, C76975c.m241308e(454231604, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupGtMessagingCard.1.1.1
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
                                        C3049b.m12472S(454231604, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupGtMessagingCard.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:720)");
                                    }
                                    packagesUDPFragment2.GTMessagingCard(interfaceC3048a3, 0);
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
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    private final void setupLoadingScreen() {
        if (!getViewModel().isInterstitialAdEnabled() || !getSharedViewModel().getPackageLoadingScreenTracker().hasNotSeen(PkgLoadingScreen.UDP)) {
            showNewPackageLoadingScreenWhenInterstitialAdIsNotShown();
            return;
        }
        UDSScrim packagesUdpBottomScrim = getBinding$packages_release().packagesUdpBottomScrim;
        Intrinsics.checkNotNullExpressionValue(packagesUdpBottomScrim, "packagesUdpBottomScrim");
        ViewExtensionsKt.setVisibility(packagesUdpBottomScrim, false);
        getBinding$packages_release().progressBar.setVisibility(0);
        getBinding$packages_release().loadingScreen.setContent(C76975c.m241306c(-930428979, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupLoadingScreen.1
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
                    C3049b.m12472S(-930428979, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupLoadingScreen.<anonymous> (PackagesUDPFragment.kt:474)");
                }
                PackagesUDPFragment.this.ShowInterstitialAd(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        initializeProgressBarAnimation();
    }

    private final void setupPackagesGTProductCarousel() {
        if (getViewModel().isSharedUIGTCarouselEnabled()) {
            getBinding$packages_release().packagesGtProductCarouselCompose.disposeComposition();
            ComposeView packagesGtProductCarouselCompose = getBinding$packages_release().packagesGtProductCarouselCompose;
            Intrinsics.checkNotNullExpressionValue(packagesGtProductCarouselCompose, "packagesGtProductCarouselCompose");
            ViewExtensionsKt.setVisibility(packagesGtProductCarouselCompose, true);
            getBinding$packages_release().packagesGtProductCarouselCompose.setContent(C76975c.m241306c(441024, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.1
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
                        C3049b.m12472S(441024, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.<anonymous> (PackagesUDPFragment.kt:1207)");
                    }
                    final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                    AppThemeKt.AppTheme(C76975c.m241308e(617670453, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.1.1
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
                                C3049b.m12472S(617670453, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1208)");
                            }
                            final PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                            kotlin.Function0.m31516e(C76975c.m241308e(-987246385, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.1.1.1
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
                                        C3049b.m12472S(-987246385, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1209)");
                                    }
                                    InterfaceC74591w packageUDPTracking = packagesUDPFragment2.getViewModel().getPackageUDPTracking();
                                    final PackagesUDPFragment packagesUDPFragment3 = packagesUDPFragment2;
                                    C66903q.m209707F(packageUDPTracking, C76975c.m241308e(-2130070341, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.1.1.1.1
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
                                                C3049b.m12472S(-2130070341, i17, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesGTProductCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1210)");
                                            }
                                            packagesUDPFragment3.GTCarouselComposeView(interfaceC3048a4, 0);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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
    }

    private final void setupPackagesLXCarousel() {
        if (getViewModel().showLXCarouselInUDP()) {
            getBinding$packages_release().packagesLxCarouselCompose.disposeComposition();
            ComposeView packagesLxCarouselCompose = getBinding$packages_release().packagesLxCarouselCompose;
            Intrinsics.checkNotNullExpressionValue(packagesLxCarouselCompose, "packagesLxCarouselCompose");
            ViewExtensionsKt.setVisibility(packagesLxCarouselCompose, true);
            getBinding$packages_release().packagesLxCarouselCompose.setContent(C76975c.m241306c(-2113210336, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.1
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
                        C3049b.m12472S(-2113210336, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.<anonymous> (PackagesUDPFragment.kt:1223)");
                    }
                    final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                    kotlin.Function0.m31514c(C76975c.m241308e(-1575701173, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.1.1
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
                                C3049b.m12472S(-1575701173, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1224)");
                            }
                            final PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                            kotlin.Function0.m31516e(C76975c.m241308e(2130314481, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.1.1.1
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
                                        C3049b.m12472S(2130314481, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1225)");
                                    }
                                    InterfaceC74591w packageUDPTracking = packagesUDPFragment2.getViewModel().getPackageUDPTracking();
                                    final PackagesUDPFragment packagesUDPFragment3 = packagesUDPFragment2;
                                    C66903q.m209707F(packageUDPTracking, C76975c.m241308e(-612273531, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.1.1.1.1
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
                                                C3049b.m12472S(-612273531, i17, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLXCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1226)");
                                            }
                                            packagesUDPFragment3.LXCarouselComposeView(interfaceC3048a4, 0);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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
    }

    private final void setupPackagesToast() {
        getBinding$packages_release().packagesToast.disposeComposition();
        getBinding$packages_release().packagesToast.setContent(C76975c.m241306c(-501691392, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesToast.1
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
                    C3049b.m12472S(-501691392, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesToast.<anonymous> (PackagesUDPFragment.kt:1258)");
                }
                PackagesUDPFragment.this.ToastMessage(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void setupStepIndicator() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getStepIndicatorDataListener().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupStepIndicator.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<StepIndicatorData> optional) {
                final StepIndicatorData value = optional.getValue();
                if (value != null) {
                    final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                    packagesUDPFragment.getBinding$packages_release().stepIndicatorWidget.setVisibility(0);
                    packagesUDPFragment.getBinding$packages_release().stepIndicatorWidget.setStepIndicatorWidgetVM(new C53689h(value.m186023c(), 0, 0, new InterfaceC53684c() { // from class: com.expedia.packages.udp.PackagesUDPFragment$setupStepIndicator$1$1$1
                        @Override // n43.InterfaceC53684c
                        public void onStepIndicatorItemClick(int legNumber) {
                            packagesUDPFragment.getViewModel().handleStepIndicatorClick(legNumber, value);
                        }
                    }, null, 16, null));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void setupToolbar() {
        UDSToolbar uDSToolbar = getBinding$packages_release().packagesUdpToolbar;
        if (getViewModel().getShouldUseAppShellToolbar()) {
            uDSToolbar.updateElevationOnScroll(false);
        }
        setPackagesUdpHotelDetailsView();
        if (getSharedViewModel().getIsPackageUDPBackButtonEnabled()) {
            uDSToolbar.setNavIcon(C31123a.m92802b(uDSToolbar.getContext(), C8877R.drawable.icon__arrow_back));
        }
        uDSToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53956d.onBackPressed();
            }
        });
    }

    private final void showBackDialog() {
        if (getSharedViewModel().isSharedUIUdpEnabled()) {
            getContainerViewModel().showBackDialog();
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new BackNavigationDialog(contextRequireContext, null).setup(getNavigationSource(), getSharedViewModel().getIsPackageUDPBackButtonEnabled(), new Function0() { // from class: com.expedia.packages.udp.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragment.showBackDialog$lambda$101(this.f53955d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBackDialog$lambda$101(PackagesUDPFragment packagesUDPFragment) {
        if (packagesUDPFragment._binding != null) {
            packagesUDPFragment.getBinding$packages_release().packageUdpFreeCancellationMessagingCard.disposeSubscriptions();
            packagesUDPFragment.getBinding$packages_release().packageUdpFreeCancellationMessagingCardV2.disposeSubscriptions();
            packagesUDPFragment.getBinding$packages_release().packagesSplitTicketMessagingCard.disposeSubscriptions();
            if (packagesUDPFragment.getViewModel().isUDPCancelRefundEnabled()) {
                packagesUDPFragment.getBinding$packages_release().packagesMessagingCardContainerV2.disposeSubscriptions();
            } else {
                packagesUDPFragment.getBinding$packages_release().packagesMessagingCardContainer.disposeSubscriptions();
            }
            packagesUDPFragment.getBinding$packages_release().pkgBottomPriceContainer.disposeSubscriptions();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showFavoriteInToolbar$lambda$43(final PackagesUDPFragment packagesUDPFragment, TripSaveItemQuery.Data data) {
        TripSaveItemQuery.TripSaveItem tripSaveItem;
        TripSaveItemResponse tripSaveItemResponse;
        TripSaveItemResponse.SaveItem saveItem;
        final TripsSaveItem tripsSaveItem;
        TripSaveItemQuery.TripSaveItem tripSaveItem2;
        TripSaveItemResponse tripSaveItemResponse2;
        TripSaveItemResponse.Toast toast;
        TripsUIToast tripsUIToast;
        Context context = packagesUDPFragment.getBinding$packages_release().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        C90395a.m22834b(composeView, packagesUDPFragment.getActivity());
        C90393j1.m18708b(composeView, packagesUDPFragment);
        if (data != null && (tripSaveItem2 = data.getTripSaveItem()) != null && (tripSaveItemResponse2 = tripSaveItem2.getTripSaveItemResponse()) != null && (toast = tripSaveItemResponse2.getToast()) != null && (tripsUIToast = toast.getTripsUIToast()) != null) {
            packagesUDPFragment.getViewModel().handleSaveItemStateChange(packagesUDPFragment.getView(), new PackageInteraction.SaveTripItemResponse(packagesUDPFragment.getViewModel().convertToTripsViewData(tripsUIToast)));
        }
        if (data != null && (tripSaveItem = data.getTripSaveItem()) != null && (tripSaveItemResponse = tripSaveItem.getTripSaveItemResponse()) != null && (saveItem = tripSaveItemResponse.getSaveItem()) != null && (tripsSaveItem = saveItem.getTripsSaveItem()) != null) {
            composeView.setContent(C76975c.m241306c(-1518191790, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment$showFavoriteInToolbar$1$2$1

                /* compiled from: PackagesUDPFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.packages.udp.PackagesUDPFragment$showFavoriteInToolbar$1$2$1$1 */
                public static final class C169091 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ TripsSaveItem $tripsSaveItem;
                    final /* synthetic */ PackagesUDPFragment this$0;

                    public C169091(PackagesUDPFragment packagesUDPFragment, TripsSaveItem tripsSaveItem) {
                        this.this$0 = packagesUDPFragment;
                        this.$tripsSaveItem = tripsSaveItem;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1(PackagesUDPFragment packagesUDPFragment, PackageInteraction interaction) {
                        Intrinsics.checkNotNullParameter(interaction, "interaction");
                        packagesUDPFragment.getViewModel().handleSaveItemStateChange(packagesUDPFragment.getView(), interaction);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        InterfaceC3048a interfaceC3048a2;
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-140220564, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.showFavoriteInToolbar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1011)");
                        }
                        final PackagesUDPFragment packagesUDPFragment = this.this$0;
                        TripsSaveItem tripsSaveItem = this.$tripsSaveItem;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
                        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        interfaceC3048a.mo12271u(-283708510);
                        if (packagesUDPFragment.getViewModel().getShowShare() || packagesUDPFragment.getViewModel().getShowSocialShareButton()) {
                            InterfaceC3070c interfaceC3070cM12802e = companion2.m12802e();
                            Modifier modifierM7587v = C2043r1.m7587v(companion, C18518c.f60317a.m48354f2(interfaceC3048a, C18518c.f60318b));
                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7587v);
                            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.getInserting()) {
                                interfaceC3048a.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                            C2024l c2024l = C2024l.f10204a;
                            interfaceC3048a2 = interfaceC3048a;
                            ShareButtonComposableKt.ShareButtonComposable(packagesUDPFragment.getViewModel().getNewGrowthViewModel(), packagesUDPFragment.getViewModel().getShowSocialShareButton(), EnumC82438h.f340257k, interfaceC3048a2, 384, 0);
                            interfaceC3048a2.mo12244l();
                        } else {
                            interfaceC3048a2 = interfaceC3048a;
                        }
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a2.mo12271u(-283677761);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(packagesUDPFragment);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0177: CONSTRUCTOR (r1v20 'objMo12199O' java.lang.Object) = (r12v1 'packagesUDPFragment' com.expedia.packages.udp.PackagesUDPFragment A[DONT_INLINE]) A[MD:(com.expedia.packages.udp.PackagesUDPFragment):void (m)] (LINE:58) call: com.expedia.packages.udp.y1.<init>(com.expedia.packages.udp.PackagesUDPFragment):void type: CONSTRUCTOR in method: com.expedia.packages.udp.PackagesUDPFragment$showFavoriteInToolbar$1$2$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.packages.udp.y1, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 25 more
                                */
                            /*
                                Method dump skipped, instructions count: 404
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udp.PackagesUDPFragment$showFavoriteInToolbar$1$2$1.C169091.invoke(androidx.compose.runtime.a, int):void");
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
                            C3049b.m12472S(-1518191790, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.showFavoriteInToolbar.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1010)");
                        }
                        kotlin.Function0.m31516e(C76975c.m241308e(-140220564, true, new C169091(this.this$0, tripsSaveItem), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
            packagesUDPFragment.getBinding$packages_release().packagesUdpToolbar.getRightActionMenu().removeAllViews();
            packagesUDPFragment.getBinding$packages_release().packagesUdpToolbar.getRightActionMenu().addView(composeView);
            packagesUDPFragment.getBinding$packages_release().packagesUdpToolbar.getRightActionMenu().setVisibility(0);
            return Unit.f159932a;
        }

        private final void showNewPackageLoadingScreenWhenInterstitialAdIsNotShown() {
            if (getSharedViewModel().getPackageLoadingScreenTracker().hasNotSeen(PkgLoadingScreen.UDP)) {
                PackagesUDPBottomPriceSummaryWidget pkgBottomPriceContainer = getBinding$packages_release().pkgBottomPriceContainer;
                Intrinsics.checkNotNullExpressionValue(pkgBottomPriceContainer, "pkgBottomPriceContainer");
                ViewExtensionsKt.setVisibility(pkgBottomPriceContainer, false);
                getBinding$packages_release().loadingScreen.setContent(C76975c.m241306c(1854025216, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.showNewPackageLoadingScreenWhenInterstitialAdIsNotShown.1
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
                            C3049b.m12472S(1854025216, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.showNewPackageLoadingScreenWhenInterstitialAdIsNotShown.<anonymous> (PackagesUDPFragment.kt:487)");
                        }
                        PackagesUDPFragment.this.NewPackageLoadingScreen(interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
                return;
            }
            ComposeView loadingScreen = getBinding$packages_release().loadingScreen;
            Intrinsics.checkNotNullExpressionValue(loadingScreen, "loadingScreen");
            ViewExtensionsKt.setVisibility(loadingScreen, false);
            onFinishLoading$packages_release();
        }

        private final void showShareInToolbar() {
            Context context = getBinding$packages_release().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            C90395a.m22834b(composeView, getActivity());
            C90393j1.m18708b(composeView, this);
            composeView.setContent(C76975c.m241306c(-1710674999, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.showShareInToolbar.1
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
                        C3049b.m12472S(-1710674999, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.showShareInToolbar.<anonymous> (PackagesUDPFragment.kt:1052)");
                    }
                    final PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                    kotlin.Function0.m31516e(C76975c.m241308e(-1753619101, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.showShareInToolbar.1.1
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
                                C3049b.m12472S(-1753619101, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.showShareInToolbar.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1053)");
                            }
                            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                            Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48354f2(interfaceC3048a2, C18518c.f60318b));
                            PackagesUDPFragment packagesUDPFragment2 = packagesUDPFragment;
                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7587v);
                            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                            if (interfaceC3048a2.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a2.mo12250n();
                            if (interfaceC3048a2.getInserting()) {
                                interfaceC3048a2.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a2.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                            C2024l c2024l = C2024l.f10204a;
                            ShareButtonComposableKt.ShareButtonComposable(packagesUDPFragment2.getViewModel().getNewGrowthViewModel(), packagesUDPFragment2.getViewModel().getShowSocialShareButton(), EnumC82438h.f340257k, interfaceC3048a2, 384, 0);
                            interfaceC3048a2.mo12244l();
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
            getBinding$packages_release().packagesUdpToolbar.getRightActionMenu().addView(composeView);
            getBinding$packages_release().packagesUdpToolbar.getRightActionMenu().setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showSurvey$lambda$98(PackagesUDPFragment packagesUDPFragment) {
            Context context;
            if (!TnLEvaluator.DefaultImpls.isVariant$default(packagesUDPFragment.getTnLEvaluator(), TnLMVTValue.PACKAGE_UDP_DUET_INTEGRATION, false, 2, null) || (context = packagesUDPFragment.getContext()) == null) {
                return;
            }
            QualtricsSurvey survey = packagesUDPFragment.getSurvey();
            Pair pair = new Pair(QualtricsProperty.SURVEY.getKey(), C41405k.m130407J(PackagesConstants.UDP_SURVEY_VALUE, "{brand}", packagesUDPFragment.getBuildConfigProvider().getFlavor(), false, 4, null));
            Pair pair2 = new Pair(QualtricsProperty.VIEW.getKey(), PackagesConstants.UDP_VIEW_ID);
            Pair pair3 = new Pair(QualtricsProperty.LOB.getKey(), PackagesConstants.UDP_LOB);
            Pair pair4 = new Pair(QualtricsProperty.APP.getKey(), packagesUDPFragment.getBuildConfigProvider().getFlavor());
            Pair pair5 = new Pair(QualtricsProperty.PAGE.getKey(), PackagesConstants.UDP_PAGE_ID);
            String key = QualtricsProperty.LOYALTY.getKey();
            String loyaltyTierApiValue = packagesUDPFragment.getUserState().getLoyaltyTierApiValue();
            if (loyaltyTierApiValue == null) {
                loyaltyTierApiValue = "";
            }
            survey.addQualtricsProperties(context, C41063f.m123530q(pair, pair2, pair3, pair4, pair5, new Pair(key, loyaltyTierApiValue)));
            packagesUDPFragment.getSurvey().showSurvey(context, "SV_2fo2DmHV2phVPOS", PackagesConstants.UDP_INTERCEPT_ID);
        }

        private final float toolbarHeightOffset() {
            return this.statusBarHeight + getBinding$packages_release().packagesUdpToolbar.getHeight();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackagesUDPFragmentViewModel viewModel_delegate$lambda$0(PackagesUDPFragment packagesUDPFragment) {
            return (PackagesUDPFragmentViewModel) packagesUDPFragment.getViewModelFactory().newViewModel((Fragment) packagesUDPFragment, (InterfaceC83974a) packagesUDPFragment.getViewModelProvider());
        }

        public final void AppShellHeaderAndPadding(InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-973281085);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-973281085, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.AppShellHeaderAndPadding (PackagesUDPFragment.kt:822)");
                }
                interfaceC3048aMo12172C.mo12271u(1533192193);
                if (getViewModel().getShouldUseAppShellToolbar()) {
                    PackageUDPHeaderKt.PackageUDPHeader(getToolbarData().getTitle(), getToolbarData().getSubtitle(), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                int dimensionPixelSize = getResources().getDimensionPixelSize(C53878c.m168818c((EGDSTeamLayoutContext) interfaceC3048aMo12172C.mo12231e(C53878c.m168817b()), interfaceC3048aMo12172C, EGDSTeamLayoutContext.f215942c) ? C18374R.dimen.standard__spacing__layout_min_page_margin_large : C18374R.dimen.standard__spacing__layout_min_page_margin_small);
                getBinding$packages_release().scrollableDetailsContainer.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                setStepIndicatorLayoutParams(dimensionPixelSize);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.x0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.AppShellHeaderAndPadding$lambda$26(this.f54028d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void FlightCardSharedUIComponent(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048a2;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-34565903);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-34565903, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.FlightCardSharedUIComponent (PackagesUDPFragment.kt:851)");
                }
                interfaceC3048aMo12172C.mo12271u(204287349);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(FlowWithLifecycleKt.rememberFlowWithLifecycle(getViewModel().getFlightCardState(), null, null, interfaceC3048aMo12172C, 0, 6), null, null, interfaceC3048aMo12172C, 48, 2);
                interfaceC3048aMo12172C.mo12271u(204293797);
                final C20520z c20520z = new C20520z();
                c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
                interfaceC3048aMo12172C.mo12262r();
                Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O2 = c53498u;
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
                FlightCardInput flightCardInput = (FlightCardInput) interfaceC53426d3M167614a.getValue();
                FlightsDetailComponentsCriteriaInput flightsDetailCriteriaInput = flightCardInput != null ? flightCardInput.getFlightsDetailCriteriaInput() : null;
                FlightCardInput flightCardInput2 = (FlightCardInput) interfaceC53426d3M167614a.getValue();
                ShoppingContextInput shoppingContext = flightCardInput2 != null ? flightCardInput2.getShoppingContext() : null;
                if (flightsDetailCriteriaInput != null && shoppingContext != null) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(companion2, "UDPFlightCard");
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                        interfaceC3048aMo12172C.mo12271u(1660933474);
                        final PackagesError defaultFlightComponentErrorData = getViewModel().getDefaultFlightComponentErrorData();
                        if (defaultFlightComponentErrorData != null) {
                            interfaceC3048aMo12172C.mo12271u(-511042084);
                            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(defaultFlightComponentErrorData) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(this);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: com.expedia.packages.udp.f0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PackagesUDPFragment.m44585x42f5f3a8(coroutineScope, defaultFlightComponentErrorData, tracking, this);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            C77860b.m244798b(defaultFlightComponentErrorData, null, (Function0) objMo12199O3, interfaceC3048aMo12172C, PackagesError.f229931f, 2);
                            Unit unit = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1661851446);
                        interfaceC53449i1.setValue(Boolean.FALSE);
                        Modifier modifierM6778d = C1882e.m6778d(companion2, Color.INSTANCE.m13137g(), null, 2, null);
                        AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
                        AbstractC46506w0 abstractC46506w0M146519c = companion4.m146519c(i91.f192828g);
                        AbstractC46506w0 abstractC46506w0M146519c2 = companion4.m146519c(shoppingContext);
                        AbstractC46506w0.Present present = new AbstractC46506w0.Present(flightsDetailCriteriaInput);
                        AbstractC46506w0.Present presentM146518b = companion4.m146518b(Boolean.valueOf(getViewModel().isFlightDetailsLinkTnlEnabled()));
                        EnumC81214a enumC81214a = getViewModel().isUDPPerformanceImprovementEnabled() ? EnumC81214a.f335356f : EnumC81214a.f335354d;
                        EnumC76865f enumC76865f = getViewModel().isUDPPerformanceImprovementEnabled() ? EnumC76865f.f311916h : EnumC76865f.f311913e;
                        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-935710439, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment$FlightCardSharedUIComponent$1$1$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(th4, interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a3, int i16) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-935710439, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.FlightCardSharedUIComponent.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:927)");
                                }
                                interfaceC53449i1.setValue(Boolean.TRUE);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048aMo12172C, 54);
                        interfaceC3048aMo12172C.mo12271u(1023469807);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167614a);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                            Object obj = new Function1() { // from class: com.expedia.packages.udp.g0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PackagesUDPFragment.m44586xae63fd4e(this.f53929d, tracking, c20520z, coroutineScope, interfaceC53426d3M167614a, (AbstractC32327f) obj2);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(obj);
                            objMo12199O4 = obj;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C32335n.m95727b(null, abstractC46506w0M146519c, null, present, null, abstractC46506w0M146519c2, false, null, presentM146518b, enumC81214a, enumC76865f, null, false, interfaceC76973aM241308e, null, null, modifierM6778d, (Function1) objMo12199O4, interfaceC3048aMo12172C, 1572864, 1575936, 55445);
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                        interfaceC3048a3.mo12262r();
                        Unit unit2 = Unit.f159932a;
                        interfaceC3048aMo12172C = interfaceC3048a3;
                    }
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.h0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return PackagesUDPFragment.FlightCardSharedUIComponent$lambda$37(this.f53936d, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }

        public final void GTCarouselComposeView(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2055773717);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2055773717, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.GTCarouselComposeView (PackagesUDPFragment.kt:1281)");
                }
                InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(FlowWithLifecycleKt.rememberFlowWithLifecycle(getViewModel().getGTCardState(), null, null, interfaceC3048aMo12172C, 0, 6), null, null, interfaceC3048aMo12172C, 48, 2);
                interfaceC3048aMo12172C.mo12271u(-1120438214);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                GTCarouselInput gTCarouselInput = (GTCarouselInput) interfaceC53426d3M167614a.getValue();
                ProductShoppingCriteriaInput productShoppingCriteriaInput = gTCarouselInput != null ? gTCarouselInput.getProductShoppingCriteriaInput() : null;
                if (productShoppingCriteriaInput != null) {
                    interfaceC3048aMo12172C.mo12271u(-374236422);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.packages.udp.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesUDPFragment.GTCarouselComposeView$lambda$63$lambda$58$lambda$57((AbstractC87369h) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    Function1 function1 = (Function1) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-374234956);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.packages.udp.t
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesUDPFragment.GTCarouselComposeView$lambda$63$lambda$60$lambda$59(interfaceC53449i1, this, (AbstractC87370i) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function1 function12 = (Function1) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-374221852);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: com.expedia.packages.udp.u
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PackagesUDPFragment.GTCarouselComposeView$lambda$63$lambda$62$lambda$61(this.f54014d);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C26503s.m78775b(null, productShoppingCriteriaInput, null, null, null, false, null, null, null, function1, function12, (Function0) objMo12199O4, true, Modifier.INSTANCE, interfaceC3048aMo12172C, 805306368, 3456, 509);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.GTCarouselComposeView$lambda$64(this.f54017d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void LXCarouselComposeView(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            ActivityDateRangeInput dateRange;
            ActivityDateRangeInput dateRange2;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1276098570);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1276098570, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.LXCarouselComposeView (PackagesUDPFragment.kt:1309)");
                }
                interfaceC3048aMo12172C.mo12271u(1246159996);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1246161979);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(FlowWithLifecycleKt.rememberFlowWithLifecycle(getViewModel().getLXCarousalCardState(), null, null, interfaceC3048aMo12172C, 0, 6), null, null, interfaceC3048aMo12172C, 48, 2);
                interfaceC3048aMo12172C.mo12271u(1246168533);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(AbstractC60047a.d.f238755b, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                ActivitiesCarousalInput activitiesCarousalInput = (ActivitiesCarousalInput) interfaceC53426d3M167614a.getValue();
                DateInput startDate = (activitiesCarousalInput == null || (dateRange2 = activitiesCarousalInput.getDateRange()) == null) ? null : dateRange2.getStartDate();
                ActivitiesCarousalInput activitiesCarousalInput2 = (ActivitiesCarousalInput) interfaceC53426d3M167614a.getValue();
                DateInput endDate = (activitiesCarousalInput2 == null || (dateRange = activitiesCarousalInput2.getDateRange()) == null) ? null : dateRange.getEndDate();
                if (startDate != null && endDate != null) {
                    C57500h lxCarouselViewModelFactory = getLxCarouselViewModelFactory();
                    ActivitiesCarousalInput activitiesCarousalInput3 = (ActivitiesCarousalInput) interfaceC53426d3M167614a.getValue();
                    ActivityDateRangeInput dateRange3 = activitiesCarousalInput3 != null ? activitiesCarousalInput3.getDateRange() : null;
                    ActivitiesCarousalInput activitiesCarousalInput4 = (ActivitiesCarousalInput) interfaceC53426d3M167614a.getValue();
                    ActivityDestinationInput destination = activitiesCarousalInput4 != null ? activitiesCarousalInput4.getDestination() : null;
                    EnumC36643j enumC36643j = EnumC36643j.f140747e;
                    ActivitiesCarousalInput activitiesCarousalInput5 = (ActivitiesCarousalInput) interfaceC53426d3M167614a.getValue();
                    LXCarouselDataHelper lXCarouselDataHelper = new LXCarouselDataHelper(null, dateRange3, destination, null, null, activitiesCarousalInput5 != null ? activitiesCarousalInput5.getSelectedOffers() : null, null, enumC36643j, null, 345, null);
                    interfaceC3048aMo12172C.mo12271u(-529711399);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: com.expedia.packages.udp.c0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesUDPFragment.LXCarouselComposeView$lambda$78$lambda$75$lambda$74(this.f53903d, interfaceC53449i12, interfaceC53449i1, interfaceC53449i13, (AbstractC60047a) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    int i16 = i15;
                    C57498f.m179620i(lxCarouselViewModelFactory, null, lXCarouselDataHelper, (Function1) objMo12199O4, interfaceC3048aMo12172C, C57500h.f228542c | (LXCarouselDataHelper.f140733j << 6), 2);
                    interfaceC3048aMo12172C.mo12271u(1246201701);
                    if (LXCarouselComposeView$lambda$66(interfaceC53449i1)) {
                        AbstractC60047a abstractC60047aLXCarouselComposeView$lambda$72 = LXCarouselComposeView$lambda$72(interfaceC53449i13);
                        ActivitiesCarousalInput activitiesCarousalInput6 = (ActivitiesCarousalInput) interfaceC53426d3M167614a.getValue();
                        interfaceC3048aMo12172C.mo12271u(-529690207);
                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O5 == companion.m12453a()) {
                            objMo12199O5 = new Function0() { // from class: com.expedia.packages.udp.n0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PackagesUDPFragment.LXCarouselComposeView$lambda$78$lambda$77$lambda$76(interfaceC53449i1, interfaceC53449i13);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        HandleInteraction(abstractC60047aLXCarouselComposeView$lambda$72, startDate, endDate, activitiesCarousalInput6, (Function0) objMo12199O5, interfaceC3048aMo12172C, AbstractC60047a.f238747a | 24576 | ((i16 << 15) & 458752));
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.y0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.LXCarouselComposeView$lambda$79(this.f54033d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX WARN: Type inference failed for: r0v10, types: [T, n0.i1] */
        public final void LodgingComposeView(final ShoppingPathPrimers shoppingPathPrimers, @NotNull final LodgingCardInput lodgingCardInput, InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048a2;
            ShoppingPathPrimers.PropertyPrimers propertyPrimers;
            PropertyNaturalKey propertyNaturalKey;
            InterfaceC3048a interfaceC3048a3;
            Intrinsics.checkNotNullParameter(lodgingCardInput, "lodgingCardInput");
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(191717173);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingPathPrimers) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingCardInput) ? 32 : 16;
            }
            if ((i14 & 384) == 0) {
                i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
            }
            if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(191717173, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.LodgingComposeView (PackagesUDPFragment.kt:1115)");
                }
                interfaceC3048aMo12172C.mo12271u(-1223755362);
                C20520z c20520z = new C20520z();
                c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                LodgingCardInteractionHandler lodgingCardInteractionHandler = new LodgingCardInteractionHandler();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                interfaceC3048aMo12172C.mo12271u(-1223749298);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                PropertyNaturalKeyInput propertyNaturalKeyInput = null;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                objectRef.f160328d = (InterfaceC53449i1) objMo12199O;
                Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                PropertySearchCriteriaInput propertySearchCriteriaInput = lodgingCardInput.getPropertySearchCriteriaInput();
                if (propertySearchCriteriaInput == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else if (((Boolean) ((InterfaceC53449i1) objectRef.f160328d).getValue()).booleanValue()) {
                    interfaceC3048aMo12172C.mo12271u(-1861407019);
                    final PackagesError lodgingErrorCardData = getViewModel().getLodgingErrorCardData();
                    if (lodgingErrorCardData == null) {
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1596051260);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingErrorCardData) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(lodgingCardInput) | interfaceC3048aMo12172C.mo12203Q(this);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.packages.udp.p0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PackagesUDPFragment.LodgingComposeView$lambda$53$lambda$52$lambda$51$lambda$50(lodgingErrorCardData, tracking, lodgingCardInput, this);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C77860b.m244798b(lodgingErrorCardData, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, PackagesError.f229931f, 2);
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a3.mo12262r();
                    interfaceC3048a2 = interfaceC3048a3;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1860603871);
                    ((InterfaceC53449i1) objectRef.f160328d).setValue(Boolean.FALSE);
                    if (shoppingPathPrimers != null && (propertyPrimers = shoppingPathPrimers.getPropertyPrimers()) != null && (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) != null) {
                        propertyNaturalKeyInput = PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKeyInput(propertyNaturalKey);
                    }
                    C53878c.m168816a(null, null, null, C76975c.m241308e(-1288102148, true, new PackagesUDPFragment$LodgingComposeView$1$2(shoppingPathPrimers, lodgingCardInput, propertyNaturalKeyInput, this, propertySearchCriteriaInput, lodgingCardInteractionHandler, c20520z, tracking, context, objectRef), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 7);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.q0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.LodgingComposeView$lambda$54(this.f53992d, shoppingPathPrimers, lodgingCardInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void NewPackageLoadingScreen(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(329258323);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(329258323, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.NewPackageLoadingScreen (PackagesUDPFragment.kt:512)");
                }
                kotlin.Function0.m31514c(C76975c.m241308e(-1474531138, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.NewPackageLoadingScreen.1

                    /* compiled from: PackagesUDPFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.packages.udp.PackagesUDPFragment$NewPackageLoadingScreen$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ PackagesUDPFragment this$0;

                        public AnonymousClass1(PackagesUDPFragment packagesUDPFragment) {
                            this.this$0 = packagesUDPFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(PackagesUDPFragment packagesUDPFragment) {
                            if (packagesUDPFragment.getSharedViewModel().isAppShellMotionEnabled()) {
                                Intrinsics.m123812g(packagesUDPFragment.getBinding$packages_release().loadingScreen.animate().alpha(0.0f).setDuration(200L));
                            } else {
                                ComposeView loadingScreen = packagesUDPFragment.getBinding$packages_release().loadingScreen;
                                Intrinsics.checkNotNullExpressionValue(loadingScreen, "loadingScreen");
                                ViewExtensionsKt.setVisibility(loadingScreen, false);
                            }
                            packagesUDPFragment.onFinishLoading$packages_release();
                            packagesUDPFragment.getSharedViewModel().setPackageLoadingScreenTracker(PkgLoadingScreen.UDP);
                            PackagesUDPBottomPriceSummaryWidget pkgBottomPriceContainer = packagesUDPFragment.getBinding$packages_release().pkgBottomPriceContainer;
                            Intrinsics.checkNotNullExpressionValue(pkgBottomPriceContainer, "pkgBottomPriceContainer");
                            ViewExtensionsKt.setVisibility(pkgBottomPriceContainer, true);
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
                                C3049b.m12472S(-922019612, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.NewPackageLoadingScreen.<anonymous>.<anonymous> (PackagesUDPFragment.kt:515)");
                            }
                            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
                            final PackagesUDPFragment packagesUDPFragment = this.this$0;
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
                            TnLEvaluator tnLEvaluator = packagesUDPFragment.getTnLEvaluator();
                            TnLMVTValue tnLMVTValue = TnLMVTValue.PACKAGES_BUNDLE_AND_SAVE_INTERSTITIAL_ON_NATIVE;
                            String string = tnLEvaluator.isVariantOne(tnLMVTValue, true) ? packagesUDPFragment.getString(C16389R.string.packages_udp_bundle_and_save_interstitial_content) : packagesUDPFragment.getString(C16389R.string.packages_udp_new_loading_header);
                            Intrinsics.m123812g(string);
                            String string2 = packagesUDPFragment.getTnLEvaluator().isVariantOne(tnLMVTValue, true) ? packagesUDPFragment.getString(C16389R.string.packages_udp_bundle_and_save_interstitial_sub_header) : packagesUDPFragment.getString(C16389R.string.packages_udp_new_loading_sub_header);
                            Intrinsics.m123812g(string2);
                            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(packagesUDPFragment.getViewModel().getPackageNewLoaderProgress(), null, interfaceC3048a, 0, 1);
                            String str = string2;
                            String str2 = string;
                            um0 um0Var = um0.f202303j;
                            EnumC6872r enumC6872r = EnumC6872r.f35860f;
                            FooterLoaderData packageLoadingFooter = packagesUDPFragment.getViewModel().getPackageLoadingFooter();
                            interfaceC3048a.mo12271u(1145922870);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(packagesUDPFragment);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.packages.udp.u1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PackagesUDPFragment.C168881.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(packagesUDPFragment);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C6871q.m29552f(interfaceC53426d3M167615b, str2, um0Var, str, null, packageLoadingFooter, enumC6872r, (Function0) objMo12199O, interfaceC3048a, (FooterLoaderData.f35808c << 15) | 1573248, 16);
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
                            C3049b.m12472S(-1474531138, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.NewPackageLoadingScreen.<anonymous> (PackagesUDPFragment.kt:514)");
                        }
                        kotlin.Function0.m31516e(C76975c.m241308e(-922019612, true, new AnonymousClass1(PackagesUDPFragment.this), interfaceC3048a2, 54), interfaceC3048a2, 6);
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
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.y
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.NewPackageLoadingScreen$lambda$8(this.f54031d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void OneKeyUDPCard(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-712441507);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-712441507, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.OneKeyUDPCard (PackagesUDPFragment.kt:672)");
                }
                OneKeyLoyaltyCardState oneKeyLoyaltyCardState = (OneKeyLoyaltyCardState) C53493s2.m167615b(getViewModel().getOneKeyLoyaltyState(), null, interfaceC3048aMo12172C, 0, 1).getValue();
                if (oneKeyLoyaltyCardState instanceof OneKeyLoyaltyCardState.Empty) {
                    interfaceC3048aMo12172C.mo12271u(-1792796294);
                    C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, ComposableSingletons$PackagesUDPFragmentKt.INSTANCE.m280033getLambda1$packages_release(), 2, null), EnumC68177b.f272713e, null, null, null, false, false, 124, null), C3519q2.m15206a(Modifier.INSTANCE, "EmptyOneKeyCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (oneKeyLoyaltyCardState instanceof OneKeyLoyaltyCardState.Loaded) {
                    interfaceC3048aMo12172C.mo12271u(-1792352405);
                    Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "OneKeyUDP"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    OneKeyStandardMessagingCard result = ((OneKeyLoyaltyCardState.Loaded) oneKeyLoyaltyCardState).getResult();
                    EnumC68178c enumC68178c = EnumC68178c.f272728e;
                    interfaceC3048aMo12172C.mo12271u(-1581825709);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.packages.udp.l0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesUDPFragment.OneKeyUDPCard$lambda$16$lambda$15(this.f53958d, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1581818997);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.packages.udp.m0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesUDPFragment.OneKeyUDPCard$lambda$18$lambda$17(this.f53965d, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C55303r.m172095u(result, modifierM7352o, enumC68178c, new OneKeyMessagingCardAction(function1, (Function1) objMo12199O2), null, interfaceC3048aMo12172C, (OneKeyMessagingCardAction.f209596c << 9) | 384, 16);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(oneKeyLoyaltyCardState instanceof OneKeyLoyaltyCardState.Loading)) {
                        interfaceC3048aMo12172C.mo12271u(-1581855600);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-1581812365);
                    C60875j.m190242r(C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "SkeletonLines"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.o0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.OneKeyUDPCard$lambda$19(this.f53979d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void ShowInterstitialAd(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-734018163);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-734018163, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.ShowInterstitialAd (PackagesUDPFragment.kt:567)");
                }
                final SponsoredContentContextInput sponsoredContentContext = getViewModel().getSponsoredContentContext(getSharedViewModel().getPackageSearchParams());
                kotlin.Function0.m31514c(C76975c.m241308e(1152168770, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.ShowInterstitialAd.1

                    /* compiled from: PackagesUDPFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.packages.udp.PackagesUDPFragment$ShowInterstitialAd$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ SponsoredContentContextInput $sponsoredContentContextInput;
                        final /* synthetic */ PackagesUDPFragment this$0;

                        public AnonymousClass1(SponsoredContentContextInput sponsoredContentContextInput, PackagesUDPFragment packagesUDPFragment) {
                            this.$sponsoredContentContextInput = sponsoredContentContextInput;
                            this.this$0 = packagesUDPFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(PackagesUDPFragment packagesUDPFragment, AbstractC37958f action) {
                            Intrinsics.checkNotNullParameter(action, "action");
                            packagesUDPFragment.getViewModel().handleSponsoredContentAction(action);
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
                                C3049b.m12472S(-777031526, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.ShowInterstitialAd.<anonymous>.<anonymous> (PackagesUDPFragment.kt:572)");
                            }
                            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null);
                            SponsoredContentContextInput sponsoredContentContextInput = this.$sponsoredContentContextInput;
                            final PackagesUDPFragment packagesUDPFragment = this.this$0;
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
                            InterstitialAdVariants interstitialAdVariants = new InterstitialAdVariants(true);
                            interfaceC3048a.mo12271u(-711084906);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(packagesUDPFragment);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.packages.udp.v1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PackagesUDPFragment.C168891.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(packagesUDPFragment, (AbstractC37958f) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C85994d.m270074b(null, sponsoredContentContextInput, null, null, null, false, null, null, null, interstitialAdVariants, (Function1) objMo12199O, C76975c.m241308e(-108314732, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment$ShowInterstitialAd$1$1$1$2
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
                                        C3049b.m12472S(-108314732, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.ShowInterstitialAd.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:583)");
                                    }
                                    packagesUDPFragment.handleNullSponsoredContent();
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a, 54), interfaceC3048a, InterstitialAdVariants.f354756b << 27, 48, 509);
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
                            C3049b.m12472S(1152168770, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.ShowInterstitialAd.<anonymous> (PackagesUDPFragment.kt:571)");
                        }
                        C33416e.f126056a.m99020b(C76975c.m241308e(-777031526, true, new AnonymousClass1(sponsoredContentContext, this), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.ShowInterstitialAd$lambda$10(this.f53947d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void ToastMessage(InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-965017991);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-965017991, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.ToastMessage (PackagesUDPFragment.kt:1264)");
                }
                kotlin.Function0.m31514c(C76975c.m241308e(264607726, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.ToastMessage.1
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
                            C3049b.m12472S(264607726, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.ToastMessage.<anonymous> (PackagesUDPFragment.kt:1266)");
                        }
                        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Color.INSTANCE.m13137g(), null, 2, null);
                        PackagesUDPFragment packagesUDPFragment = PackagesUDPFragment.this;
                        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                        int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                        if (interfaceC3048a2.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a2.mo12250n();
                        if (interfaceC3048a2.getInserting()) {
                            interfaceC3048a2.mo12213V(function0M14357a);
                        } else {
                            interfaceC3048a2.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                        C2024l c2024l = C2024l.f10204a;
                        C18467w0.m46480b(null, packagesUDPFragment.getViewModel().getToastState(), EnumC68193r.f272842d, interfaceC3048a2, 384, 1);
                        interfaceC3048a2.mo12244l();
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
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PackagesUDPFragment.ToastMessage$lambda$55(this.f53907d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public final void errorLinkExtraction$packages_release(@NotNull String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            String orDefault = new UriParameterExtractor(link).extractParameters().getOrDefault("misId", null);
            if (orDefault != null) {
                getViewModel().handleLodgingCardFooterButtonClick(PackagesConstants.CHANGE_STAY_ACTION_ID, orDefault);
            }
        }

        public final void finishProgressBarAnimation() {
            C38631d c38631d = this.progressBarAnimator;
            UDSLoader progressBar = getBinding$packages_release().progressBar;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            c38631d.m115513c(progressBar, 1000L, 600.0f, true, null, (32 & 32) != 0 ? new Function0() { // from class: k23.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38631d.m115511e();
                }
            } : null);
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

        public final int getActivityPosition$packages_release() {
            int[] iArr = new int[2];
            getBinding$packages_release().packagesLxCarouselCompose.getLocationOnScreen(iArr);
            return iArr[1];
        }

        @NotNull
        public final PackageUdpFragmentBinding getBinding$packages_release() {
            PackageUdpFragmentBinding packageUdpFragmentBinding = this._binding;
            Intrinsics.m123812g(packageUdpFragmentBinding);
            return packageUdpFragmentBinding;
        }

        @NotNull
        public final PackagesUDPBottomPriceSummaryWidgetViewModel getBottomPriceSummaryWidgetViewModel() {
            PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel = this.bottomPriceSummaryWidgetViewModel;
            if (packagesUDPBottomPriceSummaryWidgetViewModel != null) {
                return packagesUDPBottomPriceSummaryWidgetViewModel;
            }
            Intrinsics.m123828w("bottomPriceSummaryWidgetViewModel");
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
        public final Function1<String, ChromeTabsHelper> getChromeTabsHelper() {
            Function1<String, ChromeTabsHelper> function1 = this.chromeTabsHelper;
            if (function1 != null) {
                return function1;
            }
            Intrinsics.m123828w("chromeTabsHelper");
            return null;
        }

        @NotNull
        public final InterfaceC83974a<PackageUDPContainerViewModel> getContainerViewModelProvider() {
            InterfaceC83974a<PackageUDPContainerViewModel> interfaceC83974a = this.containerViewModelProvider;
            if (interfaceC83974a != null) {
                return interfaceC83974a;
            }
            Intrinsics.m123828w("containerViewModelProvider");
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
        public final C77779b getFaqVMFactory() {
            C77779b c77779b = this.faqVMFactory;
            if (c77779b != null) {
                return c77779b;
            }
            Intrinsics.m123828w("faqVMFactory");
            return null;
        }

        @NotNull
        public final InterfaceC53109a<FlightCardInterInteractionHandler> getFlightCardInterInteractionHandler() {
            InterfaceC53109a<FlightCardInterInteractionHandler> interfaceC53109a = this.flightCardInterInteractionHandler;
            if (interfaceC53109a != null) {
                return interfaceC53109a;
            }
            Intrinsics.m123828w("flightCardInterInteractionHandler");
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
        public final C78332b<FlightsPlacard> getFreeCancellationCardSubject() {
            C78332b<FlightsPlacard> c78332b = this.freeCancellationCardSubject;
            if (c78332b != null) {
                return c78332b;
            }
            Intrinsics.m123828w("freeCancellationCardSubject");
            return null;
        }

        public final int getGTPosition$packages_release() {
            int[] iArr = new int[2];
            getBinding$packages_release().packagesGtProductCarouselCompose.getLocationOnScreen(iArr);
            return iArr[1];
        }

        @NotNull
        public final C57500h getLxCarouselViewModelFactory() {
            C57500h c57500h = this.lxCarouselViewModelFactory;
            if (c57500h != null) {
                return c57500h;
            }
            Intrinsics.m123828w("lxCarouselViewModelFactory");
            return null;
        }

        @NotNull
        public final C87361s getLxGalleryVMFactory() {
            C87361s c87361s = this.lxGalleryVMFactory;
            if (c87361s != null) {
                return c87361s;
            }
            Intrinsics.m123828w("lxGalleryVMFactory");
            return null;
        }

        @NotNull
        public final C30152b getLxOfferViewModelFactory() {
            C30152b c30152b = this.lxOfferViewModelFactory;
            if (c30152b != null) {
                return c30152b;
            }
            Intrinsics.m123828w("lxOfferViewModelFactory");
            return null;
        }

        @NotNull
        public final C52283k getLxOverviewVMFactory() {
            C52283k c52283k = this.lxOverviewVMFactory;
            if (c52283k != null) {
                return c52283k;
            }
            Intrinsics.m123828w("lxOverviewVMFactory");
            return null;
        }

        @NotNull
        public final C77827b getLxReviewsVMFactory() {
            C77827b c77827b = this.lxReviewsVMFactory;
            if (c77827b != null) {
                return c77827b;
            }
            Intrinsics.m123828w("lxReviewsVMFactory");
            return null;
        }

        @NotNull
        public final C87473u getLxStaticDetailsVMFactory() {
            C87473u c87473u = this.lxStaticDetailsVMFactory;
            if (c87473u != null) {
                return c87473u;
            }
            Intrinsics.m123828w("lxStaticDetailsVMFactory");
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
        public final PackagesNavigationSource getNavigationSource() {
            PackagesNavigationSource packagesNavigationSource = this.navigationSource;
            if (packagesNavigationSource != null) {
                return packagesNavigationSource;
            }
            Intrinsics.m123828w("navigationSource");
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
        public final C38631d getProgressBarAnimator() {
            return this.progressBarAnimator;
        }

        @NotNull
        public final NestedScrollView.InterfaceC3769d getScrollListener() {
            return this.scrollListener;
        }

        @NotNull
        public final PackagesSharedViewModel getSharedViewModel() {
            PackagesSharedViewModel packagesSharedViewModel = this.sharedViewModel;
            if (packagesSharedViewModel != null) {
                return packagesSharedViewModel;
            }
            Intrinsics.m123828w("sharedViewModel");
            return null;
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
        public final QualtricsSurvey getSurvey() {
            QualtricsSurvey qualtricsSurvey = this.survey;
            if (qualtricsSurvey != null) {
                return qualtricsSurvey;
            }
            Intrinsics.m123828w("survey");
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
        public final UserState getUserState() {
            UserState userState = this.userState;
            if (userState != null) {
                return userState;
            }
            Intrinsics.m123828w("userState");
            return null;
        }

        @NotNull
        public final ViewModelFactory getViewModelFactory() {
            ViewModelFactory viewModelFactory = this.viewModelFactory;
            if (viewModelFactory != null) {
                return viewModelFactory;
            }
            Intrinsics.m123828w("viewModelFactory");
            return null;
        }

        @NotNull
        public final InterfaceC83974a<PackagesUDPFragmentViewModel> getViewModelProvider() {
            InterfaceC83974a<PackagesUDPFragmentViewModel> interfaceC83974a = this.viewModelProvider;
            if (interfaceC83974a != null) {
                return interfaceC83974a;
            }
            Intrinsics.m123828w("viewModelProvider");
            return null;
        }

        public final void handleEvent(@NotNull String resource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            if (StringsKt.m130301U(resource, "/createaccount", false, 2, null) || StringsKt.m130301U(resource, "/signup", false, 2, null)) {
                SignInLauncher signInLauncher = getSignInLauncher();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                signInLauncher.goToSignIn(contextRequireContext, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
                return;
            }
            if (StringsKt.m130301U(resource, "/login", false, 2, null) || StringsKt.m130301U(resource, "/signin", false, 2, null)) {
                SignInLauncher signInLauncher2 = getSignInLauncher();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                signInLauncher2.goToSignIn(contextRequireContext2, new SignInOptions(false, false, null, false, null, null, 54, null));
            }
        }

        public final void handleNullSponsoredContent() {
            ComposeView loadingScreen = getBinding$packages_release().loadingScreen;
            Intrinsics.checkNotNullExpressionValue(loadingScreen, "loadingScreen");
            ViewExtensionsKt.setVisibility(loadingScreen, false);
            finishProgressBarAnimation();
            UDSScrim packagesUdpBottomScrim = getBinding$packages_release().packagesUdpBottomScrim;
            Intrinsics.checkNotNullExpressionValue(packagesUdpBottomScrim, "packagesUdpBottomScrim");
            ViewExtensionsKt.setVisibility(packagesUdpBottomScrim, true);
        }

        @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
        public boolean onBackPressed() {
            if (getSharedViewModel().isSharedUIUdpEnabled()) {
                if (!getSharedViewModel().getIsPackageUDPBackButtonEnabled() || getContainerViewModel().shouldShowPopupOnBackPress()) {
                    showBackDialog();
                    return false;
                }
                getNavigationSource().navigateUp();
                return false;
            }
            if (!getSharedViewModel().getIsPackageUDPBackButtonEnabled() || getViewModel().shouldShowPopupOnBackPress()) {
                showBackDialog();
                return false;
            }
            getNavigationSource().navigateUp();
            return false;
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            Object serializable;
            super.onCreate(savedInstanceState);
            getTnLEvaluator().report(TnLMVTValue.PACKAGES_UDP_SHARED_UI_MIGRATION);
            getTnLEvaluator().report(TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST);
            if (getSharedViewModel().isSharedUIUdpEnabled()) {
                return;
            }
            C4041x.m18523c(this, FlightsConstants.FLIGHTS_ANCILLARY_BOOKING_RESULT, new Function2() { // from class: com.expedia.packages.udp.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesUDPFragment.onCreate$lambda$2(this.f53941d, (String) obj, (Bundle) obj2);
                }
            });
            PackagesUDPFragmentViewModel viewModel = getViewModel();
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(FlightsConstants.FLIGHTS_ANCILLARY_ID) : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString(FlightsConstants.FLIGHTS_ANCILLARY_ERROR) : null;
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = arguments3.getSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE, FlightsConstants.FlightsAncillaryType.class);
                } else {
                    Serializable serializable2 = arguments3.getSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE);
                    serializable = serializable2 instanceof FlightsConstants.FlightsAncillaryType ? serializable2 : null;
                }
                flightsAncillaryType = (FlightsConstants.FlightsAncillaryType) serializable;
            }
            viewModel.setAncillaryResult(string, string2, flightsAncillaryType);
        }

        @Override // androidx.fragment.app.Fragment
        @NotNull
        public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            if (getSharedViewModel().isSharedUIUdpEnabled()) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
                AppThemeKt.setAppContent(composeView, C76975c.m241306c(-1530248567, true, new PackagesUDPFragment$onCreateView$1$1(this)));
                return composeView;
            }
            C10637Ui.setFullScreen(getContext(), false);
            if (this._binding == null) {
                this._binding = PackageUdpFragmentBinding.inflate(inflater, container, false);
                setupFragment();
            }
            this.statusBarHeight = C10637Ui.getStatusBarHeight(getContext());
            setAncillaryCards();
            observeAncillaryDialogData();
            ConstraintLayout root = getBinding$packages_release().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            this.compositeDisposable.dispose();
            super.onDestroy();
            this._binding = null;
        }

        public final void onFinishLoading$packages_release() {
            if (!getViewModel().getShouldUseAppShellToolbar()) {
                UDSToolbar uDSToolbar = getBinding$packages_release().packagesUdpToolbar;
                uDSToolbar.setToolbarTitle(getToolbarData().getTitle());
                uDSToolbar.setToolbarSubtitle(getToolbarData().getSubtitle());
            }
            if (getViewModel().getShowFavorite()) {
                showFavoriteInToolbar$packages_release();
            } else if (getViewModel().getShowShare() || getViewModel().getShowSocialShareButton()) {
                showShareInToolbar();
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            if (!getSharedViewModel().isSharedUIUdpEnabled()) {
                getViewModel().syncSharedSessionCache();
            }
            super.onResume();
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            if (getSharedViewModel().isSharedUIUdpEnabled()) {
                return;
            }
            if (TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                setUpOneKeyLoyalty();
            }
            if (getViewModel().isTalkBackEnabled()) {
                PackageUdpFragmentBinding packageUdpFragmentBinding = this._binding;
                if ((packageUdpFragmentBinding != null ? packageUdpFragmentBinding.packagesUdpToolbar : null) != null) {
                    final ViewType lastItemFocused = getViewModel().getAccessibilityProvider().getLastItemFocused();
                    if (lastItemFocused instanceof ViewType.Widget) {
                        getBinding$packages_release().getRoot().post(new Runnable() { // from class: com.expedia.packages.udp.o1
                            @Override // java.lang.Runnable
                            public final void run() {
                                PackagesUDPFragment.onViewCreated$lambda$4(this.f53981d, lastItemFocused);
                            }
                        });
                    } else {
                        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                        PackageUdpFragmentBinding packageUdpFragmentBinding2 = this._binding;
                        UDSToolbar uDSToolbar = packageUdpFragmentBinding2 != null ? packageUdpFragmentBinding2.packagesUdpToolbar : null;
                        Intrinsics.m123813h(uDSToolbar, "null cannot be cast to non-null type com.expedia.android.design.component.UDSToolbar");
                        accessibilityUtil.setFocusToNavigationIcon(uDSToolbar);
                    }
                }
            }
            getBinding$packages_release().appShellHeaderAndPadding.disposeComposition();
            getBinding$packages_release().flightLegDetailContainerCompose.disposeComposition();
            getBinding$packages_release().packagesUdpLodgingDetails.disposeComposition();
            getBinding$packages_release().packagesGtProductCarouselCompose.disposeComposition();
            getBinding$packages_release().packagesToast.disposeComposition();
            getBinding$packages_release().packagesLxCarouselCompose.disposeComposition();
            getBinding$packages_release().pkgBottomPriceContainer.refreshCompose();
            setupStepIndicator();
        }

        public final void scrollToActivityCarousal$packages_release() {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getBinding$packages_release().scrollableDetailsContainer.getScrollY(), (int) ((getActivityPosition$packages_release() - toolbarHeightOffset()) + getBinding$packages_release().scrollableDetailsContainer.getScrollY()));
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.packages.udp.p1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PackagesUDPFragment.scrollToActivityCarousal$lambda$25(this.f53988d, valueAnimator);
                }
            });
            valueAnimatorOfInt.start();
        }

        public final void scrollToGTCarousal$packages_release() {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getBinding$packages_release().scrollableDetailsContainer.getScrollY(), (int) ((getGTPosition$packages_release() - toolbarHeightOffset()) + getBinding$packages_release().scrollableDetailsContainer.getScrollY()));
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.packages.udp.r
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PackagesUDPFragment.scrollToGTCarousal$lambda$24(this.f53996d, valueAnimator);
                }
            });
            valueAnimatorOfInt.start();
        }

        public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
            Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
            this.abTestEvaluator = aBTestEvaluator;
        }

        public final void setBottomPriceSummaryWidgetViewModel(@NotNull PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel) {
            Intrinsics.checkNotNullParameter(packagesUDPBottomPriceSummaryWidgetViewModel, "<set-?>");
            this.bottomPriceSummaryWidgetViewModel = packagesUDPBottomPriceSummaryWidgetViewModel;
        }

        public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
            Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
            this.buildConfigProvider = buildConfigProvider;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void setChromeTabsHelper(@NotNull Function1<? super String, ChromeTabsHelper> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.chromeTabsHelper = function1;
        }

        public final void setContainerViewModelProvider(@NotNull InterfaceC83974a<PackageUDPContainerViewModel> interfaceC83974a) {
            Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
            this.containerViewModelProvider = interfaceC83974a;
        }

        public final void setCustomerNotificationBannerVM(@NotNull CustomerNotificationBannerVM customerNotificationBannerVM) {
            Intrinsics.checkNotNullParameter(customerNotificationBannerVM, "<set-?>");
            this.customerNotificationBannerVM = customerNotificationBannerVM;
        }

        public final void setCustomerNotificationTracking(@NotNull CustomerNotificationTracking customerNotificationTracking) {
            Intrinsics.checkNotNullParameter(customerNotificationTracking, "<set-?>");
            this.customerNotificationTracking = customerNotificationTracking;
        }

        public final void setFaqVMFactory(@NotNull C77779b c77779b) {
            Intrinsics.checkNotNullParameter(c77779b, "<set-?>");
            this.faqVMFactory = c77779b;
        }

        public final void setFlightCardInterInteractionHandler(@NotNull InterfaceC53109a<FlightCardInterInteractionHandler> interfaceC53109a) {
            Intrinsics.checkNotNullParameter(interfaceC53109a, "<set-?>");
            this.flightCardInterInteractionHandler = interfaceC53109a;
        }

        public final void setFlightsLinkLauncherImpl(@NotNull InterfaceC24057e1 interfaceC24057e1) {
            Intrinsics.checkNotNullParameter(interfaceC24057e1, "<set-?>");
            this.flightsLinkLauncherImpl = interfaceC24057e1;
        }

        public final void setFreeCancellationCardSubject(@NotNull C78332b<FlightsPlacard> c78332b) {
            Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
            this.freeCancellationCardSubject = c78332b;
        }

        public final void setLxCarouselViewModelFactory(@NotNull C57500h c57500h) {
            Intrinsics.checkNotNullParameter(c57500h, "<set-?>");
            this.lxCarouselViewModelFactory = c57500h;
        }

        public final void setLxGalleryVMFactory(@NotNull C87361s c87361s) {
            Intrinsics.checkNotNullParameter(c87361s, "<set-?>");
            this.lxGalleryVMFactory = c87361s;
        }

        public final void setLxOfferViewModelFactory(@NotNull C30152b c30152b) {
            Intrinsics.checkNotNullParameter(c30152b, "<set-?>");
            this.lxOfferViewModelFactory = c30152b;
        }

        public final void setLxOverviewVMFactory(@NotNull C52283k c52283k) {
            Intrinsics.checkNotNullParameter(c52283k, "<set-?>");
            this.lxOverviewVMFactory = c52283k;
        }

        public final void setLxReviewsVMFactory(@NotNull C77827b c77827b) {
            Intrinsics.checkNotNullParameter(c77827b, "<set-?>");
            this.lxReviewsVMFactory = c77827b;
        }

        public final void setLxStaticDetailsVMFactory(@NotNull C87473u c87473u) {
            Intrinsics.checkNotNullParameter(c87473u, "<set-?>");
            this.lxStaticDetailsVMFactory = c87473u;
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

        public final void setNavigationSource(@NotNull PackagesNavigationSource packagesNavigationSource) {
            Intrinsics.checkNotNullParameter(packagesNavigationSource, "<set-?>");
            this.navigationSource = packagesNavigationSource;
        }

        public final void setPageIdentity(@NotNull UISPrimeData.PageIdentity pageIdentity) {
            Intrinsics.checkNotNullParameter(pageIdentity, "<set-?>");
            this.pageIdentity = pageIdentity;
        }

        public final void setSharedViewModel(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
            Intrinsics.checkNotNullParameter(packagesSharedViewModel, "<set-?>");
            this.sharedViewModel = packagesSharedViewModel;
        }

        public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
            Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
            this.signInLauncher = signInLauncher;
        }

        public final void setSplitTicketMessagingCardDataSubject(@NotNull C78332b<Pair<String, String>> c78332b) {
            Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
            this.splitTicketMessagingCardDataSubject = c78332b;
        }

        public final void setSurvey(@NotNull QualtricsSurvey qualtricsSurvey) {
            Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
            this.survey = qualtricsSurvey;
        }

        public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
            this.tnLEvaluator = tnLEvaluator;
        }

        public final void setUdsDialogHelper(@NotNull UDSDialogHelper uDSDialogHelper) {
            Intrinsics.checkNotNullParameter(uDSDialogHelper, "<set-?>");
            this.udsDialogHelper = uDSDialogHelper;
        }

        public final void setUserState(@NotNull UserState userState) {
            Intrinsics.checkNotNullParameter(userState, "<set-?>");
            this.userState = userState;
        }

        public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
            Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
            this.viewModelFactory = viewModelFactory;
        }

        public final void setViewModelProvider(@NotNull InterfaceC83974a<PackagesUDPFragmentViewModel> interfaceC83974a) {
            Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
            this.viewModelProvider = interfaceC83974a;
        }

        public final void setupFreeCancellationBanner() {
            if (getViewModel().isUDPCancelRefundEnabled()) {
                getBinding$packages_release().packageUdpFreeCancellationMessagingCardV2.setup(getNamedDrawableFinder(), getFreeCancellationCardSubject());
                getBinding$packages_release().packageUdpFreeCancellationMessagingCardV2.getFreeCancellationCardSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupFreeCancellationBanner.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FlightsPlacard flightsPlacard) {
                        PackagesUDPFragment.this.getBinding$packages_release().packageUdpFreeCancellationMessagingCardV2.setVisibility(0);
                    }
                });
            } else {
                getBinding$packages_release().packageUdpFreeCancellationMessagingCard.setup(getNamedDrawableFinder(), getFreeCancellationCardSubject());
                getBinding$packages_release().packageUdpFreeCancellationMessagingCard.getFreeCancellationCardSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupFreeCancellationBanner.2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FlightsPlacard flightsPlacard) {
                        PackagesUDPFragment.this.getBinding$packages_release().packageUdpFreeCancellationMessagingCard.setVisibility(0);
                    }
                });
            }
        }

        public final void setupPackagesLoader() {
            getBinding$packages_release().packagesLoader.disposeComposition();
            getBinding$packages_release().packagesLoader.setContent(C76975c.m241306c(-1173664876, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLoader.1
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
                        C3049b.m12472S(-1173664876, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLoader.<anonymous> (PackagesUDPFragment.kt:1239)");
                    }
                    final InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(FlowWithLifecycleKt.rememberFlowWithLifecycle(PackagesUDPFragment.this.getViewModel().getLoaderState(), null, null, interfaceC3048a, 0, 6), Boolean.FALSE, null, interfaceC3048a, 48, 2);
                    kotlin.Function0.m31514c(C76975c.m241308e(-658333697, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLoader.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            EGDSColorTheme eGDSColorThemeM63419a;
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-658333697, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLoader.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1242)");
                            }
                            if (C2654u.m10476a(interfaceC3048a2, 0)) {
                                interfaceC3048a2.mo12271u(-808956677);
                                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a2, 0);
                            } else {
                                interfaceC3048a2.mo12271u(-808955940);
                                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a2, 0);
                            }
                            interfaceC3048a2.mo12262r();
                            EGDSColorTheme eGDSColorTheme = eGDSColorThemeM63419a;
                            final InterfaceC53426d3<Boolean> interfaceC53426d3 = interfaceC53426d3M167614a;
                            C24469a.m72288b(eGDSColorTheme, null, false, C76975c.m241308e(1698145958, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLoader.1.1.1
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
                                        C3049b.m12472S(1698145958, i16, -1, "com.expedia.packages.udp.PackagesUDPFragment.setupPackagesLoader.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1245)");
                                    }
                                    C18422e0.m45865a(C3519q2.m15206a(Modifier.INSTANCE, "Loader"), null, interfaceC53426d3.getValue().booleanValue(), null, interfaceC3048a3, 6, 10);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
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

        public final void showFavoriteInToolbar$packages_release() {
            getViewModel().getTripSaveItemData().m18669j(getViewLifecycleOwner(), new PackagesUDPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.packages.udp.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesUDPFragment.showFavoriteInToolbar$lambda$43(this.f53997d, (TripSaveItemQuery.Data) obj);
                }
            }));
        }

        public final void showSurvey$packages_release() {
            this.compositeDisposable.mo25118a(AbstractC80833b.m255781k(10L, TimeUnit.SECONDS).m255786f(C78305b.m245982b()).m255787g(new InterfaceC88511a() { // from class: com.expedia.packages.udp.h1
                @Override // zs3.InterfaceC88511a
                public final void run() {
                    PackagesUDPFragment.showSurvey$lambda$98(this.f53938d);
                }
            }));
        }

        @JvmSuppressWildcards
        public static /* synthetic */ void getChromeTabsHelper$annotations() {
        }

        public static /* synthetic */ void getFreeCancellationCardSubject$annotations() {
        }

        public static /* synthetic */ void getScrollListener$annotations() {
        }

        public static /* synthetic */ void getSplitTicketMessagingCardDataSubject$annotations() {
        }
    }
