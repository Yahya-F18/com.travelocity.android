package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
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
import aw3.InterfaceC5595d0;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.C14424R;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.detailsAndFares.utils.StandardOfferExtensionsKt;
import com.expedia.flights.results.common.ExpandoListingFlowData;
import com.expedia.flights.results.common.ListingActionFlowData;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.common.ListingClickedFlowData;
import com.expedia.flights.results.loyaltymessage.LoyaltyEarnMessageWidget;
import com.expedia.flights.results.recyclerView.dataModels.FlightsStandardFareListingViewHolderData;
import com.expedia.flights.results.recyclerView.utils.FareInformationCardExtensionsKt;
import com.expedia.flights.results.recyclerView.utils.FlightsListingExtensionsKt;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expedia.flights.results.sponsoredContent.SponsoredContentActionHandler;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionHandlerOnActionData;
import e52.InterfaceC24057e1;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import ge.EgdsLoyaltyBadge;
import ge.EgdsStandardBadge;
import h52.C31399v;
import h52.DnfFlightsFaresInformationData;
import hz2.C33416e;
import iq1.C35322c;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import js2.AbstractC37958f;
import ke.ClientSideAnalytics;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.InsuranceCriteriaInput;
import md0.cx0;
import md0.ud1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsAnalytics;
import p415lq.FlightsClickActionFragment;
import p415lq.FlightsSelectionActionFragment;
import p415lq.InsuranceCriteriaFragment;
import p423m3.C46023c1;
import p607t1.C71327f;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p714wr.FlightDetailsDialogFragment;
import p714wr.FlightDetailsDialogSheetFragment;
import p714wr.FlightDetailsTriggerDialogOrSheetActionFragment;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsDetailsAndFaresSection;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsNavigateToDetailsAction;
import p714wr.FlightsOfferSponsoredAirline;
import p714wr.FlightsOfferSponsoredUpsell;
import p714wr.FlightsShoppingOfferContent;
import p714wr.FlightsSponsoredFareInformation;
import p714wr.FlightsStandardOffer;
import p714wr.SubText;
import p727x4.C81550a;
import p760y0.SnapshotStateMap;
import p813zj.FlightsPriceDisplayFragment;
import rz2.C66903q;
import s52.C67922c;
import t52.C71823d;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74591w;
import u52.C74859i;
import wr2.C80812e;
import xr2.C83867b0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z20.AdTransparencyTrigger;

/* compiled from: FlightsResultsListingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0010\u0012\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\"\u001a\u00020\u001e\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020+2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020+2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020+2\u0006\u0010*\u001a\u000200H\u0002¢\u0006\u0004\b8\u00103J\u0017\u00109\u001a\u00020+2\u0006\u0010*\u001a\u000200H\u0002¢\u0006\u0004\b9\u00103J\u0019\u0010<\u001a\u00020+2\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u001b\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?*\u00020>H\u0003¢\u0006\u0004\bA\u0010BJE\u0010G\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020C0?2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001c2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020E0\u001cH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020+2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bI\u00103J\u001b\u0010K\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?*\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ\u0013\u0010O\u001a\u00020N*\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u0004\u0018\u00010J*\u000200H\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u001dH\u0002¢\u0006\u0004\bS\u0010(J\u0017\u0010U\u001a\u00020+2\u0006\u0010*\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VJ#\u0010Y\u001a\u0004\u0018\u00010\u001d2\u0006\u0010W\u001a\u00020\u001e2\b\u0010X\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\bY\u0010ZJ1\u0010`\u001a\u00020+2\b\b\u0002\u0010\\\u001a\u00020[2\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010?2\u0006\u0010_\u001a\u00020\u001eH\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020+2\u0006\u0010*\u001a\u00020bH\u0007¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020+2\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020+2\u0006\u0010*\u001a\u000200H\u0007¢\u0006\u0004\bg\u0010hJ3\u0010m\u001a\u00020+2\u0006\u0010j\u001a\u00020i2\u0006\u0010k\u001a\u00020\u00102\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\bm\u0010nJ\u0017\u0010q\u001a\u00020+2\u0006\u0010p\u001a\u00020oH\u0007¢\u0006\u0004\bq\u0010rJ\u001f\u0010t\u001a\u00020+2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020s\u0018\u00010?H\u0007¢\u0006\u0004\bt\u0010uJM\u0010w\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020C0?2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001c2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020E0\u001c2\u0006\u0010v\u001a\u00020\u0010H\u0007¢\u0006\u0004\bw\u0010xR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010y\u001a\u0004\bz\u0010{R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010|R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010}R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010~R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u007fR\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0083\u0001R\u0019\u0010\u0012\u001a\u00060\u0010j\u0002`\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0084\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0085\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0086\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0087\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0088\u0001R\u0015\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0084\u0001R!\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0089\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u008a\u0001R\u0015\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u008b\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010\u008c\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0092\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0092\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0092\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0092\u0001R\u0016\u0010 \u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010yR\u0016\u0010¡\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010yR\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0016\u0010¨\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¨\u0001\u0010yR\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010«\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010«\u0001R\u0016\u0010®\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b®\u0001\u0010yR\u0018\u0010¯\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010«\u0001R\u0018\u0010°\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010«\u0001R\u001a\u0010±\u0001\u001a\u00030©\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010«\u0001R\u0018\u0010²\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010«\u0001R\u0016\u0010³\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b³\u0001\u0010yR\u0019\u0010´\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u008b\u0001R\u0019\u0010µ\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u008b\u0001R\u001a\u0010¶\u0001\u001a\u00030©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010«\u0001R \u0010¹\u0001\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001e\u0010W\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b»\u0001\u0010¸\u0001\u001a\u0005\bW\u0010º\u0001R(\u0010Á\u0001\u001a\u00030¼\u00018FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b½\u0001\u0010¸\u0001\u0012\u0005\bÀ\u0001\u0010/\u001a\u0006\b¾\u0001\u0010¿\u0001¨\u0006Â\u0001"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsListingViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroid/view/View;", "root", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flightsSponsoredFlowProvider", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;", "sponsoredContentActionHandler", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "flightsPhraseStyleSource", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "flightsDetailsFragmentDataHandler", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "listingActionFlowProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "faresOnFSRExperimentBucketValue", "Ly0/x;", "", "", "dialogState", "Le52/e1;", "flightsLinkLauncher", "isPackageFlow", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper$Builder;", "picassoHelper", "<init>", "(Landroid/view/View;Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;ILcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/flights/results/common/ListingActionFlowProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;ILy0/x;Le52/e1;ZLcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper$Builder;)V", "getTripType", "()Ljava/lang/String;", "Lcom/expedia/flights/results/recyclerView/dataModels/FlightsStandardFareListingViewHolderData;", "data", "", "setNewFlightCardContent", "(Lcom/expedia/flights/results/recyclerView/dataModels/FlightsStandardFareListingViewHolderData;)V", "hideOldContent", "()V", "Lwr/cf;", "fareData", "sponsoredContentViews", "(Lwr/cf;)V", "Lwr/cf$s;", "offerInfoLink", "setOfferInfoComponent", "(Lwr/cf$s;)V", "fslComponentView", "fulComponentView", "Lwr/h4;", "flightsAction", "makeGreedyCall", "(Lwr/h4;)V", "Lwr/cf$a;", "", "Llq/q2;", "toFlightsAnalytics", "(Lwr/cf$a;)Ljava/util/List;", "Lwr/z5$d;", "expandedElements", "Lmd0/cx0;", "pmpStates", "setFaresContent", "(Ljava/util/List;Ly0/x;Ly0/x;)V", "setPriceLockupContent", "Lwr/f7;", "toFlightsTriggerDialogOrSheetActionAnalytics", "(Lwr/f7;)Ljava/util/List;", "Lwr/cf$o;", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toFlightDetailsToolbar", "(Lwr/cf$o;)Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "getFlightDetailsLinkData", "(Lwr/cf;)Lwr/f7;", "getAccessibilityState", "", "bind", "(Ljava/lang/Object;)V", "isPriceLockupVariant", "urgencyMessage", "getUrgencyMessage", "(ZLjava/lang/String;)Ljava/lang/String;", "Landroidx/compose/ui/Modifier;", "modifier", "Lwr/cf$d;", "badgesList", "showBottomSpacing", "BadgeRow", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Lwr/oc;", "NewFlightCardContent", "(Lwr/oc;Landroidx/compose/runtime/a;I)V", "FlightsResultActionContent", "(Lwr/cf$s;Landroidx/compose/runtime/a;I)V", "SetFslComponent", "(Lwr/cf;Landroidx/compose/runtime/a;I)V", "Lwr/lb;", "flightsSponsoredUpsell", "layoutPosition", "offerId", "SetFULComponent", "(Lwr/lb;ILjava/lang/String;Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;Landroidx/compose/runtime/a;II)V", "Lzj/o0;", "flightsPriceDisplayData", "SetPriceSummaryContent", "(Lzj/o0;Landroidx/compose/runtime/a;I)V", "Lwr/fb;", "SetCRAContent", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", Element.JSON_PROPERTY_KEY, "FaresContent", "(Ljava/util/List;Ly0/x;Ly0/x;ILandroidx/compose/runtime/a;I)V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "getFlightsDetailsFragmentDataHandler", "()Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "I", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ly0/x;", "Le52/e1;", "Z", "Lcom/expedia/bookings/androidcommon/bitmaps/PicassoHelper$Builder;", "Lcom/expedia/android/design/component/UDSCardView;", "card", "Lcom/expedia/android/design/component/UDSCardView;", "Lcom/eg/android/ui/components/TextView;", "timings", "Lcom/eg/android/ui/components/TextView;", "differentialDayArrival", "urgencyMessaging", "locations", "durationAndStops", "layoverInfo", "Lcom/expedia/android/design/component/UDSImage;", "airlineLogo", "Lcom/expedia/android/design/component/UDSImage;", "airlineName", "Lcom/expedia/android/design/component/UDSPriceLockup;", AppsFlyerConstants.PRICE, "Lcom/expedia/android/design/component/UDSPriceLockup;", "covidHygieneMessaging", "flightDetailSpace", "flightDetailsDivider", "Lcom/expedia/android/design/component/UDSLink;", "flightDetailsLink", "Lcom/expedia/android/design/component/UDSLink;", "Lcom/expedia/flights/results/loyaltymessage/LoyaltyEarnMessageWidget;", "loyaltyEarnMessage", "Lcom/expedia/flights/results/loyaltymessage/LoyaltyEarnMessageWidget;", "fslDivider", "Landroidx/compose/ui/platform/ComposeView;", "fslComposeView", "Landroidx/compose/ui/platform/ComposeView;", "offerInfoComposeView", "flightBadgeRow", "standardFare", "faresExpandedContent", "priceSummaryContent", "craContent", "fulComposeView", "flightCardBottomSpace", "hasRevealFaresToggle", "isExpanded", "newContent", "isFlightsCRATnL$delegate", "Lkotlin/Lazy;", "isFlightsCRATnL", "()Z", "isPriceLockupVariant$delegate", "Le52/h;", "flightsActionHandler$delegate", "getFlightsActionHandler", "()Le52/h;", "getFlightsActionHandler$annotations", "flightsActionHandler", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsResultsListingViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final AccessibilityProvider accessibilityProvider;

    @NotNull
    private final UDSImage airlineLogo;

    @NotNull
    private final TextView airlineName;

    @NotNull
    private final UDSCardView card;

    @NotNull
    private final TextView covidHygieneMessaging;
    private ComposeView craContent;

    @NotNull
    private final SnapshotStateMap<String, Boolean> dialogState;

    @NotNull
    private final TextView differentialDayArrival;

    @NotNull
    private final TextView durationAndStops;

    @NotNull
    private final ComposeView faresExpandedContent;
    private final int faresOnFSRExperimentBucketValue;

    @NotNull
    private final ComposeView flightBadgeRow;

    @NotNull
    private final View flightCardBottomSpace;

    @NotNull
    private final View flightDetailSpace;

    @NotNull
    private final View flightDetailsDivider;

    @NotNull
    private final UDSLink flightDetailsLink;

    /* renamed from: flightsActionHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightsActionHandler;

    @NotNull
    private final FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler;

    @NotNull
    private final InterfaceC24057e1 flightsLinkLauncher;

    @NotNull
    private final FlightsNavigationSource flightsNavigationSource;

    @NotNull
    private final FlightsStringStyleSource flightsPhraseStyleSource;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    @NotNull
    private FlightsSponsoredFlowProvider flightsSponsoredFlowProvider;

    @NotNull
    private final ComposeView fslComposeView;

    @NotNull
    private final View fslDivider;

    @NotNull
    private final ComposeView fulComposeView;
    private boolean hasRevealFaresToggle;
    private boolean isExpanded;

    /* renamed from: isFlightsCRATnL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightsCRATnL;
    private final boolean isPackageFlow;

    /* renamed from: isPriceLockupVariant$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPriceLockupVariant;

    @NotNull
    private final TextView layoverInfo;
    private final int legNumber;

    @NotNull
    private final ListingActionFlowProvider listingActionFlowProvider;

    @NotNull
    private final TextView locations;

    @NotNull
    private final LoyaltyEarnMessageWidget loyaltyEarnMessage;

    @NotNull
    private ComposeView newContent;

    @NotNull
    private final ComposeView offerInfoComposeView;

    @NotNull
    private final PicassoHelper.Builder picassoHelper;

    @NotNull
    private final UDSPriceLockup price;

    @NotNull
    private final ComposeView priceSummaryContent;

    @NotNull
    private final FlightsResultsTracking resultsTracking;

    @NotNull
    private final View root;

    @NotNull
    private SponsoredContentActionHandler sponsoredContentActionHandler;

    @NotNull
    private final View standardFare;

    @NotNull
    private final TextView timings;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TextView urgencyMessaging;

    public /* synthetic */ FlightsResultsListingViewHolder(View view, FlightsSponsoredFlowProvider flightsSponsoredFlowProvider, SponsoredContentActionHandler sponsoredContentActionHandler, FlightsNavigationSource flightsNavigationSource, FlightsStringStyleSource flightsStringStyleSource, FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, FlightsResultsTracking flightsResultsTracking, int i14, FlightsSearchHandler flightsSearchHandler, AccessibilityProvider accessibilityProvider, ListingActionFlowProvider listingActionFlowProvider, TnLEvaluator tnLEvaluator, int i15, SnapshotStateMap snapshotStateMap, InterfaceC24057e1 interfaceC24057e1, boolean z14, PicassoHelper.Builder builder, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, flightsSponsoredFlowProvider, sponsoredContentActionHandler, flightsNavigationSource, flightsStringStyleSource, flightsDetailsFragmentDataHandler, flightsResultsTracking, i14, flightsSearchHandler, accessibilityProvider, listingActionFlowProvider, tnLEvaluator, i15, snapshotStateMap, interfaceC24057e1, z14, (i16 & 65536) != 0 ? new PicassoHelper.Builder(view.getContext()) : builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BadgeRow$lambda$26(FlightsResultsListingViewHolder flightsResultsListingViewHolder, Modifier modifier, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        flightsResultsListingViewHolder.BadgeRow(modifier, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaresContent$lambda$50$lambda$49$lambda$45$lambda$44(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaresContent$lambda$50$lambda$49$lambda$48$lambda$47(FlightsResultsListingViewHolder flightsResultsListingViewHolder, boolean z14, ClientActionFragment action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        InsuranceCriteriaFragment insuranceCriteriaFragment = action.getInsuranceCriteriaFragment();
        if (insuranceCriteriaFragment != null) {
            InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow = flightsResultsListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow();
            int layoutPosition = flightsResultsListingViewHolder.getLayoutPosition();
            FlightsBoundNavigationAction flightsBoundNavigationAction = action.getFlightsBoundNavigationAction();
            expandoVariantFlow.mo25601h(new ExpandoListingFlowData.OnTogglePMP(z14, insuranceCriteriaFragment, str, layoutPosition, flightsBoundNavigationAction != null ? flightsBoundNavigationAction.getFlightsBoundNavigationJcid() : null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaresContent$lambda$51(FlightsResultsListingViewHolder flightsResultsListingViewHolder, List list, SnapshotStateMap snapshotStateMap, SnapshotStateMap snapshotStateMap2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        flightsResultsListingViewHolder.FaresContent(list, snapshotStateMap, snapshotStateMap2, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightsResultActionContent$lambda$34$lambda$33$lambda$32$lambda$31 */
    public static final Unit m43398xb971c745(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer.OfferInfoLink offerInfoLink) {
        List<FlightsAnalytics> flightsAnalytics = flightsResultsListingViewHolder.toFlightsAnalytics(offerInfoLink.getActionLink());
        if (flightsAnalytics != null) {
            flightsResultsListingViewHolder.resultsTracking.trackClick(flightsAnalytics);
        }
        flightsResultsListingViewHolder.listingActionFlowProvider.getTriggerSheetFlow().mo25601h(new ListingActionFlowData(flightsResultsListingViewHolder.getAbsoluteAdapterPosition()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsResultActionContent$lambda$35(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer.OfferInfoLink offerInfoLink, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsResultsListingViewHolder.FlightsResultActionContent(offerInfoLink, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NewFlightCardContent$lambda$27(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsShoppingOfferContent flightsShoppingOfferContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsResultsListingViewHolder.NewFlightCardContent(flightsShoppingOfferContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetCRAContent$lambda$41(FlightsResultsListingViewHolder flightsResultsListingViewHolder, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsResultsListingViewHolder.SetCRAContent(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetFULComponent$lambda$37(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsOfferSponsoredUpsell c80498lb, int i14, String str, SponsoredContentActionHandler sponsoredContentActionHandler, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        flightsResultsListingViewHolder.SetFULComponent(c80498lb, i14, str, sponsoredContentActionHandler, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetFslComponent$lambda$36(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer flightsStandardOffer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsResultsListingViewHolder.SetFslComponent(flightsStandardOffer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetPriceSummaryContent$lambda$39(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsPriceDisplayFragment flightsPriceDisplayFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsResultsListingViewHolder.SetPriceSummaryContent(flightsPriceDisplayFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11$lambda$9$lambda$8(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment, FlightsStandardOffer flightsStandardOffer, View view) {
        List<FlightsAnalytics> flightsTriggerDialogOrSheetActionAnalytics = flightsResultsListingViewHolder.toFlightsTriggerDialogOrSheetActionAnalytics(flightsExperienceActionLinkFragment);
        if (flightsTriggerDialogOrSheetActionAnalytics != null) {
            flightsResultsListingViewHolder.resultsTracking.trackClick(flightsTriggerDialogOrSheetActionAnalytics);
        }
        flightsResultsListingViewHolder.flightsNavigationSource.navigateToFlightDetailSideSheet(flightsStandardOffer.getJourneyContinuationId(), flightsResultsListingViewHolder.toFlightDetailsToolbar((FlightsStandardOffer.Journey) CollectionsKt.m123361v0(flightsStandardOffer.m253850f())), flightsResultsListingViewHolder.getTripType(), flightsResultsListingViewHolder.getLayoutPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$18(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer flightsStandardOffer, SnapshotStateMap snapshotStateMap, SnapshotStateMap snapshotStateMap2, View view) throws Throwable {
        ClientSideAnalytics clientSideAnalytics;
        FlightsAnalytics flightsAnalytics;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation2;
        FlightsBoundNavigationAction flightsBoundNavigationAction;
        List<String> listM123527n;
        FlightsOfferSponsoredAirline flightsOfferSponsoredAirline;
        FlightsOfferSponsoredAirline.SponsoredBeacons sponsoredBeacons;
        ClientSideAnalytics clientSideAnalytics2;
        FlightsAnalytics flightsAnalytics2;
        boolean z14 = flightsResultsListingViewHolder.isExpanded;
        flightsResultsListingViewHolder.isExpanded = !z14;
        if (z14) {
            FlightsStandardOffer.OnCollapseAnalytic onCollapseAnalytic = (FlightsStandardOffer.OnCollapseAnalytic) CollectionsKt.firstOrNull(flightsStandardOffer.getFlightsOfferAnalytics().m253895a());
            if (onCollapseAnalytic != null && (clientSideAnalytics = onCollapseAnalytic.getClientSideAnalytics()) != null && (flightsAnalytics = FlightsListingExtensionsKt.toFlightsAnalytics(clientSideAnalytics)) != null) {
                flightsResultsListingViewHolder.resultsTracking.trackClick(C41062e.m123518e(flightsAnalytics));
            }
        } else {
            FlightsStandardOffer.OnExpandAnalytic onExpandAnalytic = (FlightsStandardOffer.OnExpandAnalytic) CollectionsKt.firstOrNull(flightsStandardOffer.getFlightsOfferAnalytics().m253896b());
            if (onExpandAnalytic != null && (clientSideAnalytics2 = onExpandAnalytic.getClientSideAnalytics()) != null && (flightsAnalytics2 = FlightsListingExtensionsKt.toFlightsAnalytics(clientSideAnalytics2)) != null) {
                flightsResultsListingViewHolder.resultsTracking.trackClick(C41062e.m123518e(flightsAnalytics2));
            }
            FlightsResultsTracking flightsResultsTracking = flightsResultsListingViewHolder.resultsTracking;
            List<FlightsStandardOffer.OnClickAnalyticsList> listM253853i = flightsStandardOffer.m253853i();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM253853i, 10));
            Iterator<T> it = listM253853i.iterator();
            while (it.hasNext()) {
                arrayList.add(((FlightsStandardOffer.OnClickAnalyticsList) it.next()).getFlightsAnalytics());
            }
            flightsResultsTracking.trackClick(arrayList);
            FlightsStandardOffer.SponsoredAirline sponsoredAirline = flightsStandardOffer.getSponsoredAirline();
            if (sponsoredAirline == null || (flightsOfferSponsoredAirline = sponsoredAirline.getFlightsOfferSponsoredAirline()) == null || (sponsoredBeacons = flightsOfferSponsoredAirline.getSponsoredBeacons()) == null || (listM123527n = sponsoredBeacons.m254232a()) == null) {
                listM123527n = C41063f.m123527n();
            }
            Iterator<T> it4 = listM123527n.iterator();
            while (it4.hasNext()) {
                flightsResultsListingViewHolder.resultsTracking.track((String) it4.next());
            }
        }
        C46023c1.m144968G0(flightsResultsListingViewHolder.standardFare, flightsResultsListingViewHolder.getAccessibilityState());
        snapshotStateMap.clear();
        snapshotStateMap2.clear();
        flightsResultsListingViewHolder.faresExpandedContent.setVisibility(flightsResultsListingViewHolder.isExpanded ? 0 : 8);
        InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow = flightsResultsListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow();
        int layoutPosition = flightsResultsListingViewHolder.getLayoutPosition();
        boolean z15 = flightsResultsListingViewHolder.isExpanded;
        FlightsStandardOffer.DetailsAndFares detailsAndFares = flightsStandardOffer.m253850f().get(0).getDetailsAndFares();
        FlightsBoundNavigationAction flightsBoundNavigationAction2 = null;
        expandoVariantFlow.mo25601h(new ExpandoListingFlowData.OnToggleExpand(z15, layoutPosition, (detailsAndFares == null || (flightsDetailsAndFaresPresentation2 = detailsAndFares.getFlightsDetailsAndFaresPresentation()) == null || (flightsBoundNavigationAction = DetailsAndFaresExtensionsKt.getFlightsBoundNavigationAction(flightsDetailsAndFaresPresentation2)) == null) ? null : flightsBoundNavigationAction.getFlightsBoundNavigationJcid(), String.valueOf(flightsStandardOffer.hashCode())));
        if (flightsResultsListingViewHolder.isExpanded) {
            FlightsStandardOffer.DetailsAndFares detailsAndFares2 = flightsStandardOffer.m253850f().get(0).getDetailsAndFares();
            if (detailsAndFares2 != null && (flightsDetailsAndFaresPresentation = detailsAndFares2.getFlightsDetailsAndFaresPresentation()) != null) {
                flightsBoundNavigationAction2 = DetailsAndFaresExtensionsKt.getFlightsBoundNavigationAction(flightsDetailsAndFaresPresentation);
            }
            flightsResultsListingViewHolder.makeGreedyCall(flightsBoundNavigationAction2);
        }
        if (flightsResultsListingViewHolder.flightDetailsDivider.getVisibility() == 0) {
            ViewExtensionsKt.setVisibility(flightsResultsListingViewHolder.flightDetailSpace, !flightsResultsListingViewHolder.isExpanded);
        }
        if (flightsResultsListingViewHolder.hasRevealFaresToggle && flightsResultsListingViewHolder.flightDetailsDivider.getVisibility() == 8) {
            flightsResultsListingViewHolder.flightCardBottomSpace.setVisibility(flightsResultsListingViewHolder.isExpanded ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$21(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer flightsStandardOffer, View view) throws Throwable {
        List<String> listM123527n;
        FlightsOfferSponsoredAirline flightsOfferSponsoredAirline;
        FlightsOfferSponsoredAirline.SponsoredBeacons sponsoredBeacons;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        InterfaceC5595d0<ListingClickedFlowData> flow = flightsResultsListingViewHolder.listingActionFlowProvider.getFlow();
        String offerIdentifier = flightsStandardOffer.getOfferIdentifier();
        if (offerIdentifier == null) {
            offerIdentifier = "";
        }
        flow.mo25601h(new ListingClickedFlowData(offerIdentifier, false, flightsResultsListingViewHolder.getLayoutPosition(), false, 8, null));
        FlightsStandardOffer.DetailsAndFares detailsAndFares = flightsStandardOffer.m253850f().get(0).getDetailsAndFares();
        flightsResultsListingViewHolder.makeGreedyCall((detailsAndFares == null || (flightsDetailsAndFaresPresentation = detailsAndFares.getFlightsDetailsAndFaresPresentation()) == null) ? null : DetailsAndFaresExtensionsKt.getFlightsBoundNavigationAction(flightsDetailsAndFaresPresentation));
        FlightsResultsTracking flightsResultsTracking = flightsResultsListingViewHolder.resultsTracking;
        List<FlightsStandardOffer.OnClickAnalyticsList> listM253853i = flightsStandardOffer.m253853i();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM253853i, 10));
        Iterator<T> it = listM253853i.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsStandardOffer.OnClickAnalyticsList) it.next()).getFlightsAnalytics());
        }
        flightsResultsTracking.trackClick(arrayList);
        FlightsStandardOffer.SponsoredAirline sponsoredAirline = flightsStandardOffer.getSponsoredAirline();
        if (sponsoredAirline == null || (flightsOfferSponsoredAirline = sponsoredAirline.getFlightsOfferSponsoredAirline()) == null || (sponsoredBeacons = flightsOfferSponsoredAirline.getSponsoredBeacons()) == null || (listM123527n = sponsoredBeacons.m254232a()) == null) {
            listM123527n = C41063f.m123527n();
        }
        Iterator<T> it4 = listM123527n.iterator();
        while (it4.hasNext()) {
            flightsResultsListingViewHolder.resultsTracking.track((String) it4.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C24064h flightsActionHandler_delegate$lambda$6(final FlightsResultsListingViewHolder flightsResultsListingViewHolder) {
        Context context = flightsResultsListingViewHolder.root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C24064h(context, flightsResultsListingViewHolder.flightsLinkLauncher, null, new FlightsActionHandlerOnActionData(null, new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.s0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsResultsListingViewHolder.flightsActionHandler_delegate$lambda$6$lambda$2(this.f52321d, (AbstractC24049c.FlightsNavigateToDetails) obj, (Context) obj2);
            }
        }, new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.t0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsResultsListingViewHolder.flightsActionHandler_delegate$lambda$6$lambda$3(this.f52325d, (AbstractC24049c.MultiItemSelectProducts) obj, (Context) obj2);
            }
        }, new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.u0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsResultsListingViewHolder.flightsActionHandler_delegate$lambda$6$lambda$4(this.f52329d, (AbstractC24049c.FlightsBoundNavigation) obj, (Context) obj2);
            }
        }, new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.v0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightsResultsListingViewHolder.flightsActionHandler_delegate$lambda$6$lambda$5(this.f52331d, (AbstractC24049c.FlightsSelectionAction) obj, (Context) obj2);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048545, null), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightsActionHandler_delegate$lambda$6$lambda$2(FlightsResultsListingViewHolder flightsResultsListingViewHolder, AbstractC24049c.FlightsNavigateToDetails flightsNavigateToDetails, Context context) {
        Intrinsics.checkNotNullParameter(flightsNavigateToDetails, "flightsNavigateToDetails");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow = flightsResultsListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow();
        int layoutPosition = flightsResultsListingViewHolder.getLayoutPosition();
        FlightsNavigateToDetailsAction flightsNavigateToDetails2 = flightsNavigateToDetails.getFlightsNavigateToDetails();
        expandoVariantFlow.mo25601h(new ExpandoListingFlowData.OnFlightAction(flightsNavigateToDetails, layoutPosition, flightsNavigateToDetails2 != null ? flightsNavigateToDetails2.getJcid() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightsActionHandler_delegate$lambda$6$lambda$3(FlightsResultsListingViewHolder flightsResultsListingViewHolder, AbstractC24049c.MultiItemSelectProducts multiItemSelectProducts, Context context) {
        Intrinsics.checkNotNullParameter(multiItemSelectProducts, "multiItemSelectProducts");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        flightsResultsListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow().mo25601h(new ExpandoListingFlowData.OnFlightAction(multiItemSelectProducts, flightsResultsListingViewHolder.getLayoutPosition(), null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightsActionHandler_delegate$lambda$6$lambda$4(FlightsResultsListingViewHolder flightsResultsListingViewHolder, AbstractC24049c.FlightsBoundNavigation flightsBoundNavigation, Context context) {
        Intrinsics.checkNotNullParameter(flightsBoundNavigation, "flightsBoundNavigation");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow = flightsResultsListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow();
        int layoutPosition = flightsResultsListingViewHolder.getLayoutPosition();
        FlightsBoundNavigationAction flightsBoundNavigation2 = flightsBoundNavigation.getFlightsBoundNavigation();
        expandoVariantFlow.mo25601h(new ExpandoListingFlowData.OnFlightAction(flightsBoundNavigation, layoutPosition, flightsBoundNavigation2 != null ? flightsBoundNavigation2.getFlightsBoundNavigationJcid() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightsActionHandler_delegate$lambda$6$lambda$5(FlightsResultsListingViewHolder flightsResultsListingViewHolder, AbstractC24049c.FlightsSelectionAction flightsSelectionAction, Context context) {
        Intrinsics.checkNotNullParameter(flightsSelectionAction, "flightsSelectionAction");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow = flightsResultsListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow();
        int layoutPosition = flightsResultsListingViewHolder.getLayoutPosition();
        FlightsSelectionActionFragment flightsSelectionAction2 = flightsSelectionAction.getFlightsSelectionAction();
        expandoVariantFlow.mo25601h(new ExpandoListingFlowData.OnFlightAction(flightsSelectionAction, layoutPosition, flightsSelectionAction2 != null ? flightsSelectionAction2.getValue() : null));
        return Unit.f159932a;
    }

    private final void fslComponentView(final FlightsStandardOffer data) {
        FlightsStandardOffer.SponsoredAirline sponsoredAirline = data.getSponsoredAirline();
        FlightsOfferSponsoredAirline flightsOfferSponsoredAirline = sponsoredAirline != null ? sponsoredAirline.getFlightsOfferSponsoredAirline() : null;
        this.fslComposeView.setVisibility(0);
        this.fslDivider.setVisibility(0);
        if (flightsOfferSponsoredAirline != null) {
            this.fslComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
            this.fslComposeView.setContent(C76975c.m241306c(-727282276, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$fslComponentView$1$1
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
                        C3049b.m12472S(-727282276, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.fslComponentView.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:514)");
                    }
                    this.this$0.SetFslComponent(data, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    private final void fulComponentView(final FlightsStandardOffer data) {
        FlightsStandardOffer.SponsoredUpsell sponsoredUpsell = data.getSponsoredUpsell();
        final FlightsOfferSponsoredUpsell flightsOfferSponsoredUpsell = sponsoredUpsell != null ? sponsoredUpsell.getFlightsOfferSponsoredUpsell() : null;
        this.fulComposeView.setVisibility(0);
        if (flightsOfferSponsoredUpsell != null) {
            this.fulComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
            this.fulComposeView.setContent(C76975c.m241306c(-156306053, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$fulComponentView$1$1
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
                        C3049b.m12472S(-156306053, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.fulComponentView.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:524)");
                    }
                    FlightsResultsListingViewHolder flightsResultsListingViewHolder = this.this$0;
                    flightsResultsListingViewHolder.SetFULComponent(flightsOfferSponsoredUpsell, flightsResultsListingViewHolder.getLayoutPosition(), data.getOfferIdentifier(), this.this$0.sponsoredContentActionHandler, interfaceC3048a, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    private final String getAccessibilityState() {
        if (this.isExpanded) {
            String string = this.root.getContext().getString(C18376R.string.accessibility_cont_desc_expanded);
            Intrinsics.m123812g(string);
            return string;
        }
        String string2 = this.root.getContext().getString(C18376R.string.accessibility_cont_desc_collapsed);
        Intrinsics.m123812g(string2);
        return string2;
    }

    private final FlightsExperienceActionLinkFragment getFlightDetailsLinkData(FlightsStandardOffer flightsStandardOffer) {
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsExperienceDialogTriggerFragment.Trigger trigger;
        FlightsStandardOffer.Trigger trigger2 = flightsStandardOffer.m253850f().get(0).getTrigger();
        if (trigger2 == null || (flightsExperienceDialogTriggerFragment = trigger2.getFlightsExperienceDialogTriggerFragment()) == null || (trigger = flightsExperienceDialogTriggerFragment.getTrigger()) == null) {
            return null;
        }
        return trigger.getFlightsExperienceActionLinkFragment();
    }

    private final String getTripType() {
        FlightSearchParams.TripType tripType;
        ud1 tripType2;
        String strName;
        FlightSearchParams searchParams = this.flightsSearchHandler.getSearchParams();
        return (searchParams == null || (tripType = searchParams.getTripType()) == null || (tripType2 = tripType.getTripType()) == null || (strName = tripType2.name()) == null) ? "UNKNOWN" : strName;
    }

    private final void hideOldContent() {
        this.airlineName.setVisibility(8);
        this.airlineLogo.setVisibility(8);
        this.layoverInfo.setVisibility(8);
        this.durationAndStops.setVisibility(8);
        this.locations.setVisibility(8);
        this.timings.setVisibility(8);
        this.covidHygieneMessaging.setVisibility(8);
        this.differentialDayArrival.setVisibility(8);
    }

    private final boolean isFlightsCRATnL() {
        return ((Boolean) this.isFlightsCRATnL.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightsCRATnL_delegate$lambda$0(FlightsResultsListingViewHolder flightsResultsListingViewHolder) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsResultsListingViewHolder.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_DNF_CRA_TEST, false, 2, null);
    }

    private final boolean isPriceLockupVariant() {
        return ((Boolean) this.isPriceLockupVariant.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPriceLockupVariant_delegate$lambda$1(FlightsResultsListingViewHolder flightsResultsListingViewHolder) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsResultsListingViewHolder.tnLEvaluator, TnLMVTValue.FLIGHTS_PRICE_LOCKUP, false, 2, null);
    }

    private final void makeGreedyCall(FlightsBoundNavigationAction flightsAction) throws Throwable {
        if (flightsAction != null) {
            FlightsSearchHandler.doFlightSearch$default(this.flightsSearchHandler, this.legNumber + 1, flightsAction.getFlightsBoundNavigationJcid(), flightsAction.getStepIndicatorJcid(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, flightsAction.getMipt(), (InsuranceCriteriaInput) null, this.flightsSearchHandler.getObid(), 64, (Object) null);
        }
    }

    private final void setFaresContent(final List<FlightsDetailsAndFaresContent.Section> data, final SnapshotStateMap<Integer, Boolean> expandedElements, final SnapshotStateMap<Integer, cx0> pmpStates) {
        this.faresExpandedContent.setContent(C76975c.m241306c(1598699864, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.1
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
                    C3049b.m12472S(1598699864, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.<anonymous> (FlightsResultsListingViewHolder.kt:653)");
                }
                final FlightsResultsListingViewHolder flightsResultsListingViewHolder = FlightsResultsListingViewHolder.this;
                final List<FlightsDetailsAndFaresContent.Section> list = data;
                final SnapshotStateMap<Integer, Boolean> snapshotStateMap = expandedElements;
                final SnapshotStateMap<Integer, cx0> snapshotStateMap2 = pmpStates;
                Function0.m31514c(C76975c.m241308e(-690044029, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.1.1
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
                            C3049b.m12472S(-690044029, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:654)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsResultsListingViewHolder flightsResultsListingViewHolder2 = flightsResultsListingViewHolder;
                        final List<FlightsDetailsAndFaresContent.Section> list2 = list;
                        final SnapshotStateMap<Integer, Boolean> snapshotStateMap3 = snapshotStateMap;
                        final SnapshotStateMap<Integer, cx0> snapshotStateMap4 = snapshotStateMap2;
                        c33416e.m99020b(C76975c.m241308e(-120821973, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.1.1.1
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
                                    C3049b.m12472S(-120821973, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.<anonymous>.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:655)");
                                }
                                Context context = flightsResultsListingViewHolder2.getRoot().getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                C53504v1[] c53504v1Arr = {C81550a.f337110a.m258236b(ContextExtensionsKt.getParentActivity(context)), C66903q.m209722U().m167645d(flightsResultsListingViewHolder2.resultsTracking)};
                                final FlightsResultsListingViewHolder flightsResultsListingViewHolder3 = flightsResultsListingViewHolder2;
                                final List<FlightsDetailsAndFaresContent.Section> list3 = list2;
                                final SnapshotStateMap<Integer, Boolean> snapshotStateMap5 = snapshotStateMap3;
                                final SnapshotStateMap<Integer, cx0> snapshotStateMap6 = snapshotStateMap4;
                                C53482q.m167586b(c53504v1Arr, C76975c.m241308e(-676631957, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.1.1.1.1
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
                                            C3049b.m12472S(-676631957, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setFaresContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:660)");
                                        }
                                        FlightsResultsListingViewHolder flightsResultsListingViewHolder4 = flightsResultsListingViewHolder3;
                                        flightsResultsListingViewHolder4.FaresContent(list3, snapshotStateMap5, snapshotStateMap6, flightsResultsListingViewHolder4.getLayoutPosition(), interfaceC3048a4, 0);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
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
        View childAt = this.faresExpandedContent.getChildAt(0);
        if (childAt != null) {
            childAt.requestLayout();
        }
    }

    private final void setNewFlightCardContent(FlightsStandardFareListingViewHolderData data) {
        hideOldContent();
        this.newContent.setVisibility(0);
        FlightsStandardOffer.FlightsShoppingOfferContent flightsShoppingOfferContent = data.getFlightsStandardOffer().getFlightsShoppingOfferContent();
        Intrinsics.m123812g(flightsShoppingOfferContent);
        final FlightsShoppingOfferContent flightsShoppingOfferContent2 = flightsShoppingOfferContent.getFlightsShoppingOfferContent();
        this.newContent.setContent(C76975c.m241306c(-668829114, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setNewFlightCardContent.1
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
                    C3049b.m12472S(-668829114, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setNewFlightCardContent.<anonymous> (FlightsResultsListingViewHolder.kt:453)");
                }
                FlightsResultsListingViewHolder.this.NewFlightCardContent(flightsShoppingOfferContent2, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        View childAt = this.newContent.getChildAt(0);
        if (childAt != null) {
            childAt.requestLayout();
        }
    }

    private final void setOfferInfoComponent(final FlightsStandardOffer.OfferInfoLink offerInfoLink) {
        this.offerInfoComposeView.setVisibility(0);
        this.offerInfoComposeView.setContent(C76975c.m241306c(1075145381, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setOfferInfoComponent.1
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
                    C3049b.m12472S(1075145381, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setOfferInfoComponent.<anonymous> (FlightsResultsListingViewHolder.kt:500)");
                }
                final FlightsResultsListingViewHolder flightsResultsListingViewHolder = FlightsResultsListingViewHolder.this;
                final FlightsStandardOffer.OfferInfoLink offerInfoLink2 = offerInfoLink;
                Function0.m31514c(C76975c.m241308e(1120277082, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setOfferInfoComponent.1.1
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
                            C3049b.m12472S(1120277082, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setOfferInfoComponent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:501)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsResultsListingViewHolder flightsResultsListingViewHolder2 = flightsResultsListingViewHolder;
                        final FlightsStandardOffer.OfferInfoLink offerInfoLink3 = offerInfoLink2;
                        c33416e.m99020b(C76975c.m241308e(129040306, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setOfferInfoComponent.1.1.1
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
                                    C3049b.m12472S(129040306, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setOfferInfoComponent.<anonymous>.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:502)");
                                }
                                flightsResultsListingViewHolder2.FlightsResultActionContent(offerInfoLink3, interfaceC3048a3, 0);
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
    }

    private final void setPriceLockupContent(FlightsStandardOffer fareData) {
        UDSPriceLockup uDSPriceLockup = this.price;
        uDSPriceLockup.setPrice(fareData.getPricingInformation().getMainPrice().getCompleteText());
        FlightsStandardOffer.SubPrice subPrice = fareData.getPricingInformation().getSubPrice();
        ComposeView composeView = null;
        uDSPriceLockup.setPrimarySubtext(subPrice != null ? subPrice.getCompleteText() : null);
        List<String> listM253866e = fareData.getPricingInformation().m253866e();
        uDSPriceLockup.setSecondarySubtext(listM253866e != null ? CollectionsKt.m123302E0(listM253866e, "\n", null, null, 0, null, null, 62, null) : null);
        uDSPriceLockup.setStrikePrice(fareData.getPricingInformation().getPriceLockup().getEgdsPriceLockup().getStrikeThroughPrice());
        if (isFlightsCRATnL() && fareData.getPricingInformation().getPriceLockup().getEgdsPriceLockup().getIsStrikeThroughFirst()) {
            uDSPriceLockup.setStrikeThroughPrice(fareData.getPricingInformation().getPriceLockup().getEgdsPriceLockup().getStrikeThroughPrice());
            uDSPriceLockup.removeSubtextLayoutViews();
            List<FlightsStandardOffer.SubText> listM253867f = fareData.getPricingInformation().m253867f();
            final List<SubText> discountPriceSection = listM253867f != null ? StandardOfferExtensionsKt.toDiscountPriceSection(listM253867f) : null;
            Context context = this.root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComposeView composeView2 = new ComposeView(context, null, 0, 6, null);
            this.craContent = composeView2;
            composeView2.setContent(C76975c.m241306c(-277400965, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$setPriceLockupContent$1$1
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
                        C3049b.m12472S(-277400965, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.setPriceLockupContent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:699)");
                    }
                    this.this$0.SetCRAContent(discountPriceSection, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            ComposeView composeView3 = this.craContent;
            if (composeView3 == null) {
                Intrinsics.m123828w("craContent");
            } else {
                composeView = composeView3;
            }
            uDSPriceLockup.addComposeView(composeView);
        }
        uDSPriceLockup.setPrimarySubtextWeight(1);
        uDSPriceLockup.setPriceTextSize(uDSPriceLockup.getResources().getDimension(C18515R.dimen.font__size__500));
    }

    private final void sponsoredContentViews(FlightsStandardOffer fareData) {
        if (fareData.getSponsoredAirline() != null) {
            fslComponentView(fareData);
        } else {
            this.fslComposeView.setVisibility(8);
            this.fslDivider.setVisibility(8);
        }
        if (fareData.getSponsoredUpsell() != null) {
            fulComponentView(fareData);
        } else {
            this.fulComposeView.setVisibility(8);
        }
    }

    private final Toolbar toFlightDetailsToolbar(FlightsStandardOffer.Journey journey) {
        FlightDetailsDialogSheetFragment flightDetailsDialogSheetFragment;
        FlightDetailsDialogSheetFragment.Dialog dialog;
        FlightDetailsDialogFragment flightDetailsDialogFragment;
        FlightDetailsDialogFragment.Dialog dialog2;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        FlightDetailsDialogSheetFragment flightDetailsDialogSheetFragment2;
        FlightDetailsDialogSheetFragment.Dialog dialog3;
        FlightDetailsDialogFragment flightDetailsDialogFragment2;
        FlightDetailsDialogFragment.Dialog dialog4;
        EgdsFullScreenDialog egdsFullScreenDialog2;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        FlightDetailsDialogSheetFragment flightDetailsDialogSheetFragment3;
        FlightDetailsDialogSheetFragment.Dialog dialog5;
        FlightDetailsDialogFragment flightDetailsDialogFragment3;
        FlightDetailsDialogFragment.Dialog dialog6;
        EgdsFullScreenDialog egdsFullScreenDialog3;
        EgdsFullScreenDialog.Toolbar toolbar2;
        EgdsDialogToolbar egdsDialogToolbar2;
        FlightsStandardOffer.DialogSheet dialogSheet = journey.getDialogSheet();
        ClientSideAnalytics clientSideAnalytics = null;
        String title = (dialogSheet == null || (flightDetailsDialogSheetFragment3 = dialogSheet.getFlightDetailsDialogSheetFragment()) == null || (dialog5 = flightDetailsDialogSheetFragment3.getDialog()) == null || (flightDetailsDialogFragment3 = dialog5.getFlightDetailsDialogFragment()) == null || (dialog6 = flightDetailsDialogFragment3.getDialog()) == null || (egdsFullScreenDialog3 = dialog6.getEgdsFullScreenDialog()) == null || (toolbar2 = egdsFullScreenDialog3.getToolbar()) == null || (egdsDialogToolbar2 = toolbar2.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar2.getTitle();
        if (title == null) {
            title = "";
        }
        FlightsStandardOffer.DialogSheet dialogSheet2 = journey.getDialogSheet();
        String closeText = (dialogSheet2 == null || (flightDetailsDialogSheetFragment2 = dialogSheet2.getFlightDetailsDialogSheetFragment()) == null || (dialog3 = flightDetailsDialogSheetFragment2.getDialog()) == null || (flightDetailsDialogFragment2 = dialog3.getFlightDetailsDialogFragment()) == null || (dialog4 = flightDetailsDialogFragment2.getDialog()) == null || (egdsFullScreenDialog2 = dialog4.getEgdsFullScreenDialog()) == null || (toolbar = egdsFullScreenDialog2.getToolbar()) == null || (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar.getCloseText();
        FlightsStandardOffer.DialogSheet dialogSheet3 = journey.getDialogSheet();
        if (dialogSheet3 != null && (flightDetailsDialogSheetFragment = dialogSheet3.getFlightDetailsDialogSheetFragment()) != null && (dialog = flightDetailsDialogSheetFragment.getDialog()) != null && (flightDetailsDialogFragment = dialog.getFlightDetailsDialogFragment()) != null && (dialog2 = flightDetailsDialogFragment.getDialog()) != null && (egdsFullScreenDialog = dialog2.getEgdsFullScreenDialog()) != null && (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        return new Toolbar(title, closeText, clientSideAnalytics);
    }

    @NoTestCoverageGenerated
    private final List<FlightsAnalytics> toFlightsAnalytics(FlightsStandardOffer.ActionLink actionLink) {
        List<FlightsClickActionFragment.AnalyticsList> listM140659b;
        FlightsClickActionFragment flightsClickActionFragment = actionLink.getClientAction().getFlightsClickActionFragment();
        if (flightsClickActionFragment == null || (listM140659b = flightsClickActionFragment.m140659b()) == null) {
            return null;
        }
        List<FlightsClickActionFragment.AnalyticsList> list = listM140659b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightsClickActionFragment.AnalyticsList analyticsList : list) {
            arrayList.add(new FlightsAnalytics(analyticsList.getClientSideAnalytics().getReferrerId(), analyticsList.getClientSideAnalytics().getLinkName()));
        }
        return arrayList;
    }

    private final List<FlightsAnalytics> toFlightsTriggerDialogOrSheetActionAnalytics(FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment) {
        List<FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList> listM254786a;
        FlightDetailsTriggerDialogOrSheetActionFragment flightDetailsTriggerDialogOrSheetActionFragment = flightsExperienceActionLinkFragment.getClientAction().getFlightDetailsTriggerDialogOrSheetActionFragment();
        if (flightDetailsTriggerDialogOrSheetActionFragment == null || (listM254786a = flightDetailsTriggerDialogOrSheetActionFragment.m254786a()) == null) {
            return null;
        }
        List<FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList> list = listM254786a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList analyticsList : list) {
            arrayList.add(new FlightsAnalytics(analyticsList.getClientSideAnalytics().getReferrerId(), analyticsList.getClientSideAnalytics().getLinkName()));
        }
        return arrayList;
    }

    public final void BadgeRow(final Modifier modifier, final List<FlightsStandardOffer.BadgesList> list, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-385155126);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-385155126, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.BadgeRow (FlightsResultsListingViewHolder.kt:415)");
            }
            Function0.m31514c(C76975c.m241308e(1179398005, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.BadgeRow.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1179398005, i18, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.BadgeRow.<anonymous> (FlightsResultsListingViewHolder.kt:417)");
                    }
                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C71327f.m223050a(z14 ? C8877R.dimen.spacing__2x : C8877R.dimen.spacing__0x, interfaceC3048a2, 0), 7, null), "FlightBadgeFlowRow");
                    C2008g c2008g = C2008g.f10113a;
                    C18518c c18518c = C18518c.f60317a;
                    int i19 = C18518c.f60318b;
                    C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048a2, i19));
                    C2008g.f fVarM7434o2 = c2008g.m7434o(c18518c.m48112A5(interfaceC3048a2, i19));
                    final List<FlightsStandardOffer.BadgesList> list2 = list;
                    C1997d0.m7318a(modifierM15206a, fVarM7434o, fVarM7434o2, 0, 0, null, C76975c.m241308e(-659559184, true, new Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.BadgeRow.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC2022k0, interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a3, int i24) {
                            ArrayList arrayList;
                            ArrayList arrayList2;
                            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                            if ((i24 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-659559184, i24, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.BadgeRow.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:433)");
                            }
                            List<FlightsStandardOffer.BadgesList> list3 = list2;
                            if (list3 != null) {
                                arrayList = new ArrayList();
                                Iterator<T> it = list3.iterator();
                                while (it.hasNext()) {
                                    EgdsStandardBadge egdsStandardBadge = ((FlightsStandardOffer.BadgesList) it.next()).getEgdsBadge().getEgdsStandardBadge();
                                    if (egdsStandardBadge != null) {
                                        arrayList.add(egdsStandardBadge);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            interfaceC3048a3.mo12271u(-29037447);
                            if (arrayList != null) {
                                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList, 10));
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
                                    C35325f.m105605c(null, (EgdsStandardBadge) it4.next(), null, interfaceC3048a4, 0, 5);
                                    arrayList3.add(Unit.f159932a);
                                    interfaceC3048a3 = interfaceC3048a4;
                                }
                            }
                            InterfaceC3048a interfaceC3048a5 = interfaceC3048a3;
                            interfaceC3048a5.mo12262r();
                            List<FlightsStandardOffer.BadgesList> list4 = list2;
                            if (list4 != null) {
                                arrayList2 = new ArrayList();
                                Iterator<T> it5 = list4.iterator();
                                while (it5.hasNext()) {
                                    EgdsLoyaltyBadge egdsLoyaltyBadge = ((FlightsStandardOffer.BadgesList) it5.next()).getEgdsBadge().getEgdsLoyaltyBadge();
                                    if (egdsLoyaltyBadge != null) {
                                        arrayList2.add(egdsLoyaltyBadge);
                                    }
                                }
                            } else {
                                arrayList2 = null;
                            }
                            if (arrayList2 != null) {
                                ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList2, 10));
                                Iterator it6 = arrayList2.iterator();
                                while (it6.hasNext()) {
                                    C35322c.m105599c(null, (EgdsLoyaltyBadge) it6.next(), interfaceC3048a5, 0, 1);
                                    arrayList4.add(Unit.f159932a);
                                }
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 1572864, 56);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.BadgeRow$lambda$26(this.f52289d, modifier2, list, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void FaresContent(@NotNull final List<FlightsDetailsAndFaresContent.Section> data, @NotNull final SnapshotStateMap<Integer, Boolean> expandedElements, @NotNull final SnapshotStateMap<Integer, cx0> pmpStates, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Object next;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(expandedElements, "expandedElements");
        Intrinsics.checkNotNullParameter(pmpStates, "pmpStates");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2128490213);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(expandedElements) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pmpStates) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2128490213, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.FaresContent (FlightsResultsListingViewHolder.kt:732)");
            }
            List<FlightsDetailsAndFaresContent.Section> list = data;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                FlightsFaresInformation c80725w7M255322a = ((FlightsDetailsAndFaresContent.Section) next).getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
                if ((c80725w7M255322a != null ? c80725w7M255322a.getRevealFaresToggle() : null) != null) {
                    break;
                }
            }
            this.hasRevealFaresToggle = next != null;
            interfaceC3048aMo12172C.mo12271u(981014808);
            boolean z14 = (i16 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = Integer.valueOf((this.flightDetailsDivider.getVisibility() != 0 || this.hasRevealFaresToggle) ? C18515R.dimen.spacing__0x : C18515R.dimen.spacing__3x);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            int iIntValue = ((Number) objMo12199O).intValue();
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), C71327f.m223050a(iIntValue, interfaceC3048aMo12172C, 0));
            float f14 = 0.0f;
            Modifier modifierM7573h = C2043r1.m7573h(modifierM7351n, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(337305712);
            Iterator it4 = list.iterator();
            int i18 = 0;
            while (it4.hasNext()) {
                Object next2 = it4.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    C41063f.m123537x();
                }
                FlightsDetailsAndFaresContent.Section section = (FlightsDetailsAndFaresContent.Section) next2;
                boolean zShouldAddDividerAt = FareInformationCardExtensionsKt.hasFlightsJourneyWithDetails(section) ? FareInformationCardExtensionsKt.shouldAddDividerAt(data, i18) : false;
                Modifier modifierM7573h2 = C2043r1.m7573h(Modifier.INSTANCE, f14, 1, null);
                interfaceC3048aMo12172C.mo12271u(-393122251);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FlightsResultsListingViewHolder.FaresContent$lambda$50$lambda$49$lambda$45$lambda$44((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7573h2, false, (Function1) objMo12199O2, 1, null);
                FlightsDetailsAndFaresSection flightsDetailsAndFaresSection = section.getFlightsDetailsAndFaresSection();
                int i24 = this.faresOnFSRExperimentBucketValue;
                boolean z15 = zShouldAddDividerAt;
                SnapshotStateMap<String, Boolean> snapshotStateMap = this.dialogState;
                C24064h flightsActionHandler = getFlightsActionHandler();
                Iterator it5 = it4;
                DnfFlightsFaresInformationData dnfFlightsFaresInformationData = new DnfFlightsFaresInformationData(getFlightsActionHandler(), null, 2, null);
                boolean searchFinishedWithError = this.flightsSearchHandler.getSearchFinishedWithError();
                interfaceC3048aMo12172C.mo12271u(-393099762);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new Function3() { // from class: com.expedia.flights.results.recyclerView.viewHolders.e0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return FlightsResultsListingViewHolder.FaresContent$lambda$50$lambda$49$lambda$48$lambda$47(this.f52248d, ((Boolean) obj).booleanValue(), (ClientActionFragment) obj2, (String) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C31399v.m93562b(modifierM241498f, flightsDetailsAndFaresSection, snapshotStateMap, null, (Function3) objMo12199O3, null, dnfFlightsFaresInformationData, z15, flightsActionHandler, 0, null, 0, false, false, i24, expandedElements, null, pmpStates, false, searchFinishedWithError, interfaceC3048a3, (DnfFlightsFaresInformationData.f117522c << 18) | (C24064h.f84918e << 24), ((i16 << 12) & 458752) | ((i16 << 15) & 29360128), 343592);
                i16 = i16;
                interfaceC3048aMo12172C = interfaceC3048a3;
                i18 = i19;
                it4 = it5;
                f14 = 0.0f;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.FaresContent$lambda$51(this.f52252d, data, expandedElements, pmpStates, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void FlightsResultActionContent(@NotNull final FlightsStandardOffer.OfferInfoLink offerInfoLink, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(offerInfoLink, "offerInfoLink");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(705627979);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offerInfoLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(705627979, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.FlightsResultActionContent (FlightsResultsListingViewHolder.kt:535)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            String primary = offerInfoLink.getActionLink().getPrimary();
            interfaceC3048aMo12172C.mo12271u(1891630980);
            if (primary != null) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(primary, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
                interfaceC3048aMo12172C.mo12271u(-269180083);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(offerInfoLink);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new kotlin.jvm.functions.Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightsResultsListingViewHolder.m43398xb971c745(this.f52266d, offerInfoLink);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM7352o, (kotlin.jvm.functions.Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.FlightsResultActionContent$lambda$35(this.f52269d, offerInfoLink, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void NewFlightCardContent(@NotNull final FlightsShoppingOfferContent data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1396779557);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1396779557, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.NewFlightCardContent (FlightsResultsListingViewHolder.kt:460)");
            }
            Function0.m31514c(C76975c.m241308e(-352066288, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.NewFlightCardContent.1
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
                        C3049b.m12472S(-352066288, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.NewFlightCardContent.<anonymous> (FlightsResultsListingViewHolder.kt:462)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightsShoppingOfferContent flightsShoppingOfferContent = data;
                    c33416e.m99020b(C76975c.m241308e(-627621192, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.NewFlightCardContent.1.1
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
                                C3049b.m12472S(-627621192, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.NewFlightCardContent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:463)");
                            }
                            C71823d.m224187h(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), flightsShoppingOfferContent, interfaceC3048a3, 6, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.NewFlightCardContent$lambda$27(this.f52273d, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SetCRAContent(final List<SubText> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2075207159);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2075207159, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetCRAContent (FlightsResultsListingViewHolder.kt:716)");
            }
            Function0.m31514c(C76975c.m241308e(628224564, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetCRAContent.1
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
                        C3049b.m12472S(628224564, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetCRAContent.<anonymous> (FlightsResultsListingViewHolder.kt:718)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final List<SubText> list2 = list;
                    c33416e.m99020b(C76975c.m241308e(1503471068, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetCRAContent.1.1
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
                                C3049b.m12472S(1503471068, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetCRAContent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:719)");
                            }
                            C67922c.m213205c(list2, null, interfaceC3048a3, 0, 2);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.SetCRAContent$lambda$41(this.f52303d, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SetFULComponent(@NotNull final FlightsOfferSponsoredUpsell flightsSponsoredUpsell, final int i14, String str, @NotNull final SponsoredContentActionHandler sponsoredContentActionHandler, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        final String str2;
        Intrinsics.checkNotNullParameter(flightsSponsoredUpsell, "flightsSponsoredUpsell");
        Intrinsics.checkNotNullParameter(sponsoredContentActionHandler, "sponsoredContentActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-275770137);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(flightsSponsoredUpsell) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        int i18 = i16 & 4;
        if (i18 != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(sponsoredContentActionHandler) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            final String str3 = i18 != 0 ? "" : str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-275770137, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFULComponent (FlightsResultsListingViewHolder.kt:592)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 interfaceC84103o0M167644a = ((C53498u) objMo12199O).getCoroutineScope();
            Function0.m31514c(C76975c.m241308e(1225586258, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFULComponent.1

                /* compiled from: FlightsResultsListingViewHolder.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$SetFULComponent$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
                    final /* synthetic */ FlightsOfferSponsoredUpsell $flightsSponsoredUpsell;
                    final /* synthetic */ int $layoutPosition;
                    final /* synthetic */ String $offerId;
                    final /* synthetic */ SponsoredContentActionHandler $sponsoredContentActionHandler;

                    public AnonymousClass1(FlightsOfferSponsoredUpsell c80498lb, InterfaceC84103o0 interfaceC84103o0, SponsoredContentActionHandler sponsoredContentActionHandler, int i14, String str) {
                        this.$flightsSponsoredUpsell = c80498lb;
                        this.$coroutineScope = interfaceC84103o0;
                        this.$sponsoredContentActionHandler = sponsoredContentActionHandler;
                        this.$layoutPosition = i14;
                        this.$offerId = str;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, SponsoredContentActionHandler sponsoredContentActionHandler, AbstractC37958f action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        C84086k.m264625d(interfaceC84103o0, null, null, new FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1(sponsoredContentActionHandler, action, null), 3, null);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(SponsoredContentActionHandler sponsoredContentActionHandler, int i14, String str, FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction) {
                        Intrinsics.checkNotNullParameter(sponsoredUpsellAction, "sponsoredUpsellAction");
                        if (str == null) {
                            str = "";
                        }
                        sponsoredContentActionHandler.handleOnClickUpgrade(sponsoredUpsellAction, i14, str);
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
                            C3049b.m12472S(152608762, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFULComponent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:597)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        final FlightsOfferSponsoredUpsell c80498lb = this.$flightsSponsoredUpsell;
                        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1903834935, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFULComponent.1.1.1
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
                                    C3049b.m12472S(1903834935, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFULComponent.<anonymous>.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:601)");
                                }
                                FlightsSponsoredFareInformation.PriceDisplay priceDisplay = c80498lb.getDetails().getFlightsSponsoredFareInformation().getPriceDisplay();
                                FlightsPriceDisplayFragment flightsPriceDisplayFragment = priceDisplay != null ? priceDisplay.getFlightsPriceDisplayFragment() : null;
                                if (flightsPriceDisplayFragment != null) {
                                    C74859i.m235141r(flightsPriceDisplayFragment, null, interfaceC3048a2, 0, 2);
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54);
                        interfaceC3048a.mo12271u(-926214702);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$coroutineScope) | interfaceC3048a.mo12203Q(this.$sponsoredContentActionHandler);
                        final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                        final SponsoredContentActionHandler sponsoredContentActionHandler = this.$sponsoredContentActionHandler;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.w0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FlightsResultsListingViewHolder.C149891.AnonymousClass1.invoke$lambda$1$lambda$0(interfaceC84103o0, sponsoredContentActionHandler, (AbstractC37958f) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function1 function1 = (Function1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-926206901);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$sponsoredContentActionHandler) | interfaceC3048a.mo12283y(this.$layoutPosition) | interfaceC3048a.mo12268t(this.$offerId);
                        final SponsoredContentActionHandler sponsoredContentActionHandler2 = this.$sponsoredContentActionHandler;
                        final int i15 = this.$layoutPosition;
                        final String str = this.$offerId;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.x0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FlightsResultsListingViewHolder.C149891.AnonymousClass1.invoke$lambda$3$lambda$2(sponsoredContentActionHandler2, i15, str, (FlightsOfferSponsoredUpsell.SponsoredUpsellAction) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C83867b0.m264050Z(companion, c80498lb, interfaceC76973aM241308e, function1, (Function1) objMo12199O2, interfaceC3048a, 390, 0);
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

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i19) {
                    if ((i19 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1225586258, i19, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFULComponent.<anonymous> (FlightsResultsListingViewHolder.kt:596)");
                    }
                    C33416e.f126056a.m99020b(C76975c.m241308e(152608762, true, new AnonymousClass1(flightsSponsoredUpsell, interfaceC84103o0M167644a, sponsoredContentActionHandler, i14, str3), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.SetFULComponent$lambda$37(this.f52221d, flightsSponsoredUpsell, i14, str2, sponsoredContentActionHandler, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SetFslComponent(@NotNull final FlightsStandardOffer data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1358716528);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1358716528, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFslComponent (FlightsResultsListingViewHolder.kt:561)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 interfaceC84103o0M167644a = ((C53498u) objMo12199O).getCoroutineScope();
            Function0.m31514c(C76975c.m241308e(-1809325605, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFslComponent.1

                /* compiled from: FlightsResultsListingViewHolder.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$SetFslComponent$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
                    final /* synthetic */ FlightsStandardOffer $data;
                    final /* synthetic */ FlightsResultsListingViewHolder this$0;

                    public AnonymousClass1(FlightsStandardOffer flightsStandardOffer, InterfaceC84103o0 interfaceC84103o0, FlightsResultsListingViewHolder flightsResultsListingViewHolder) {
                        this.$data = flightsStandardOffer;
                        this.$coroutineScope = interfaceC84103o0;
                        this.this$0 = flightsResultsListingViewHolder;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer flightsStandardOffer) {
                        C84086k.m264625d(interfaceC84103o0, null, null, new FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1(flightsResultsListingViewHolder, flightsStandardOffer, null), 3, null);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        FlightsOfferSponsoredAirline.AdTransparencyTrigger adTransparencyTrigger;
                        FlightsOfferSponsoredAirline.AirlineImage airlineImage;
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(484211587, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFslComponent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:565)");
                        }
                        FlightsStandardOffer.SponsoredAirline sponsoredAirline = this.$data.getSponsoredAirline();
                        AdTransparencyTrigger adTransparencyTrigger2 = null;
                        FlightsOfferSponsoredAirline flightsOfferSponsoredAirline = sponsoredAirline != null ? sponsoredAirline.getFlightsOfferSponsoredAirline() : null;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        String strValueOf = String.valueOf(flightsOfferSponsoredAirline != null ? flightsOfferSponsoredAirline.getAirlineName() : null);
                        String strValueOf2 = String.valueOf((flightsOfferSponsoredAirline == null || (airlineImage = flightsOfferSponsoredAirline.getAirlineImage()) == null) ? null : airlineImage.getUrl());
                        String strValueOf3 = String.valueOf(flightsOfferSponsoredAirline != null ? flightsOfferSponsoredAirline.getSponsoredText() : null);
                        String strValueOf4 = String.valueOf(flightsOfferSponsoredAirline != null ? flightsOfferSponsoredAirline.getSponsoredHeader() : null);
                        if (flightsOfferSponsoredAirline != null && (adTransparencyTrigger = flightsOfferSponsoredAirline.getAdTransparencyTrigger()) != null) {
                            adTransparencyTrigger2 = adTransparencyTrigger.getAdTransparencyTrigger();
                        }
                        AdTransparencyTrigger adTransparencyTrigger3 = adTransparencyTrigger2;
                        interfaceC3048a.mo12271u(-1638119854);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$coroutineScope) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$data);
                        final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                        final FlightsResultsListingViewHolder flightsResultsListingViewHolder = this.this$0;
                        final FlightsStandardOffer flightsStandardOffer = this.$data;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new kotlin.jvm.functions.Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.y0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FlightsResultsListingViewHolder.C149901.AnonymousClass1.invoke$lambda$1$lambda$0(interfaceC84103o0, flightsResultsListingViewHolder, flightsStandardOffer);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C80812e.m255708e(companion, strValueOf, strValueOf2, strValueOf3, strValueOf4, adTransparencyTrigger3, (kotlin.jvm.functions.Function0) objMo12199O, interfaceC3048a, 6, 0);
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
                        C3049b.m12472S(-1809325605, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetFslComponent.<anonymous> (FlightsResultsListingViewHolder.kt:564)");
                    }
                    C33416e.f126056a.m99020b(C76975c.m241308e(484211587, true, new AnonymousClass1(data, interfaceC84103o0M167644a, this), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.SetFslComponent$lambda$36(this.f52260d, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SetPriceSummaryContent(@NotNull final FlightsPriceDisplayFragment flightsPriceDisplayData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(flightsPriceDisplayData, "flightsPriceDisplayData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(524158250);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsPriceDisplayData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(524158250, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent (FlightsResultsListingViewHolder.kt:674)");
            }
            Function0.m31514c(C76975c.m241308e(-784486059, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent.1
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
                        C3049b.m12472S(-784486059, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent.<anonymous> (FlightsResultsListingViewHolder.kt:676)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightsResultsListingViewHolder flightsResultsListingViewHolder = FlightsResultsListingViewHolder.this;
                    final FlightsPriceDisplayFragment flightsPriceDisplayFragment = flightsPriceDisplayData;
                    c33416e.m99020b(C76975c.m241308e(695223549, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent.1.1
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
                                C3049b.m12472S(695223549, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:677)");
                            }
                            C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(flightsResultsListingViewHolder.resultsTracking);
                            final FlightsPriceDisplayFragment flightsPriceDisplayFragment2 = flightsPriceDisplayFragment;
                            C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(2015021117, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent.1.1.1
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
                                        C3049b.m12472S(2015021117, i18, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.SetPriceSummaryContent.<anonymous>.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:680)");
                                    }
                                    C74859i.m235141r(flightsPriceDisplayFragment2, null, interfaceC3048a4, 0, 2);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsListingViewHolder.SetPriceSummaryContent$lambda$39(this.f52236d, flightsPriceDisplayData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Mark mark;
        final FlightsPriceDisplayFragment flightsPriceDisplayFragment;
        String primary;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof FlightsStandardFareListingViewHolderData)) {
            this.root.setVisibility(8);
            return;
        }
        FlightsStandardFareListingViewHolderData flightsStandardFareListingViewHolderData = (FlightsStandardFareListingViewHolderData) data;
        boolean zIsExpanded = flightsStandardFareListingViewHolderData.isExpanded();
        this.isExpanded = zIsExpanded;
        this.faresExpandedContent.setVisibility(zIsExpanded ? 0 : 8);
        final FlightsStandardOffer flightsStandardOffer = flightsStandardFareListingViewHolderData.getFlightsStandardOffer();
        sponsoredContentViews(flightsStandardOffer);
        final FlightsExperienceActionLinkFragment flightDetailsLinkData = getFlightDetailsLinkData(flightsStandardOffer);
        if (flightDetailsLinkData == null || (primary = flightDetailsLinkData.getPrimary()) == null) {
            this.flightDetailsDivider.setVisibility(8);
            this.flightDetailsLink.setVisibility(8);
            this.flightDetailSpace.setVisibility(8);
        } else {
            this.flightDetailsDivider.setVisibility(0);
            this.flightDetailsLink.setVisibility(0);
            ViewExtensionsKt.setVisibility(this.flightDetailSpace, !this.isExpanded);
            this.flightDetailsLink.setText(primary);
            UDSLink uDSLink = this.flightDetailsLink;
            String accessibility = flightDetailsLinkData.getAccessibility();
            if (accessibility != null) {
                primary = accessibility;
            }
            uDSLink.setContentDescription(primary);
            this.flightDetailsLink.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlightsResultsListingViewHolder.bind$lambda$11$lambda$9$lambda$8(this.f52278d, flightDetailsLinkData, flightsStandardOffer, view);
                }
            });
        }
        this.card.setFeatureHeaderText(flightsStandardOffer.getPinnedOfferMessage());
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_HORIZONTAL_FARE_CAROUSEL, false, 2, null) && TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_MULTI_PRICE_DISPLAY, false, 2, null)) {
            this.card.setBorder();
        }
        TextView textView = this.timings;
        FlightsStringStyleSource flightsStringStyleSource = this.flightsPhraseStyleSource;
        Context context = this.root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<FlightsStandardOffer.Item> listM253884a = flightsStandardOffer.m253850f().get(0).getDepartureAndArrivalTime().m253884a();
        Context context2 = this.root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setText(flightsStringStyleSource.style(context, listM253884a, new AbstractC18527l.c(context2).getTypeface()));
        TextViewExtensionsKt.setTextAndVisibility(this.differentialDayArrival, flightsStandardOffer.m253850f().get(0).getDifferentDayArrival());
        TextViewExtensionsKt.setTextAndVisibility(this.urgencyMessaging, getUrgencyMessage(isPriceLockupVariant(), flightsStandardOffer.m253850f().get(0).getUrgencyMessage()));
        this.locations.setText(flightsStandardOffer.m253850f().get(0).getDepartureAndArrivalLocations());
        this.durationAndStops.setText(flightsStandardOffer.m253850f().get(0).getDurationAndStops());
        TextViewExtensionsKt.setTextAndVisibility(this.layoverInfo, flightsStandardOffer.m253850f().get(0).getLayoverInformation());
        this.picassoHelper.setImageView(this.airlineLogo.getImageView()).setPlaceholder(C18515R.drawable.icon__flight_takeoff).build().load(flightsStandardOffer.m253850f().get(0).m253906a().get(0).getImage().getUrl());
        TextView textView2 = this.airlineName;
        String flightOperatedBy = flightsStandardOffer.m253850f().get(0).getFlightOperatedBy();
        if (flightOperatedBy == null) {
            flightOperatedBy = flightsStandardOffer.m253850f().get(0).m253906a().get(0).getText();
        }
        textView2.setText(flightOperatedBy);
        if (isPriceLockupVariant()) {
            FlightsStandardOffer.PriceDisplay priceDisplay = flightsStandardFareListingViewHolderData.getFlightsStandardOffer().getPriceDisplay();
            if (priceDisplay != null && (flightsPriceDisplayFragment = priceDisplay.getFlightsPriceDisplayFragment()) != null) {
                this.price.setVisibility(8);
                this.priceSummaryContent.setVisibility(0);
                this.priceSummaryContent.setContent(C76975c.m241306c(-111908267, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$bind$2$1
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
                            C3049b.m12472S(-111908267, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.bind.<anonymous>.<anonymous> (FlightsResultsListingViewHolder.kt:263)");
                        }
                        this.this$0.SetPriceSummaryContent(flightsPriceDisplayFragment, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        } else {
            setPriceLockupContent(flightsStandardOffer);
        }
        List<FlightsStandardOffer.BadgesList> listM253846b = flightsStandardOffer.m253846b();
        if (listM253846b == null || listM253846b.isEmpty()) {
            this.flightBadgeRow.setVisibility(8);
        } else {
            this.flightBadgeRow.setVisibility(0);
            this.flightBadgeRow.setContent(C76975c.m241306c(-817795973, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.bind.3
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
                        C3049b.m12472S(-817795973, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder.bind.<anonymous> (FlightsResultsListingViewHolder.kt:272)");
                    }
                    FlightsResultsListingViewHolder.this.BadgeRow(null, flightsStandardOffer.m253846b(), GenericExtensionKt.isNotNull(flightsStandardOffer.getFlightsShoppingOfferContent()), interfaceC3048a, 0, 1);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
        LoyaltyEarnMessageWidget loyaltyEarnMessageWidget = this.loyaltyEarnMessage;
        loyaltyEarnMessageWidget.setVisibility(8);
        FlightsStandardOffer.LoyaltyEarnMessage loyaltyEarnMessage = flightsStandardOffer.getPricingInformation().getLoyaltyEarnMessage();
        if (loyaltyEarnMessage != null && !isPriceLockupVariant()) {
            loyaltyEarnMessageWidget.setVisibility(0);
            String label = loyaltyEarnMessage.getLabel();
            String subLabel = loyaltyEarnMessage.getSubLabel();
            FlightsStandardOffer.Mark mark2 = loyaltyEarnMessage.getMark();
            loyaltyEarnMessageWidget.bind(label, subLabel, (mark2 == null || (mark = mark2.getMark()) == null) ? null : mark.getToken());
        }
        String string = this.root.getContext().getString(C10001R.string.accessibility_cont_desc_role_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (this.faresOnFSRExperimentBucketValue > 0) {
            List<FlightsDetailsAndFaresContent.Section> sections = FareInformationCardExtensionsKt.getSections(flightsStandardOffer);
            final SnapshotStateMap<Integer, Boolean> expandedElements = flightsStandardFareListingViewHolderData.getExpandedElements();
            final SnapshotStateMap<Integer, cx0> pmpStates = flightsStandardFareListingViewHolderData.getPmpStates();
            setFaresContent(sections, expandedElements, pmpStates);
            this.root.setContentDescription(null);
            this.root.setImportantForAccessibility(2);
            this.standardFare.setContentDescription(flightsStandardOffer.getAccessibilityMessage() + " " + string);
            C46023c1.m144968G0(this.standardFare, getAccessibilityState());
            this.standardFare.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    FlightsResultsListingViewHolder.bind$lambda$18(this.f52284d, flightsStandardOffer, expandedElements, pmpStates, view);
                }
            });
        } else {
            this.root.setContentDescription(flightsStandardOffer.getAccessibilityMessage() + " " + string);
            this.root.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    FlightsResultsListingViewHolder.bind$lambda$21(this.f52298d, flightsStandardOffer, view);
                }
            });
        }
        TextViewExtensionsKt.setTextAndVisibility(this.covidHygieneMessaging, flightsStandardOffer.m253850f().get(0).getHygieneAmenitiesMessage());
        FlightsStandardOffer.OfferInfoLink offerInfoLink = flightsStandardOffer.getOfferInfoLink();
        if (offerInfoLink != null) {
            this.offerInfoComposeView.setVisibility(0);
            setOfferInfoComponent(offerInfoLink);
        } else {
            this.offerInfoComposeView.setVisibility(8);
        }
        if (flightsStandardOffer.getFlightsShoppingOfferContent() != null) {
            setNewFlightCardContent(flightsStandardFareListingViewHolderData);
        } else {
            this.newContent.setVisibility(8);
        }
    }

    @NotNull
    public final C24064h getFlightsActionHandler() {
        return (C24064h) this.flightsActionHandler.getValue();
    }

    @NotNull
    public final FlightsDetailsFragmentDataHandler getFlightsDetailsFragmentDataHandler() {
        return this.flightsDetailsFragmentDataHandler;
    }

    @NotNull
    public final View getRoot() {
        return this.root;
    }

    public final String getUrgencyMessage(boolean isPriceLockupVariant, String urgencyMessage) {
        return isPriceLockupVariant ? "" : urgencyMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsListingViewHolder(@NotNull View root, @NotNull FlightsSponsoredFlowProvider flightsSponsoredFlowProvider, @NotNull SponsoredContentActionHandler sponsoredContentActionHandler, @NotNull FlightsNavigationSource flightsNavigationSource, @NotNull FlightsStringStyleSource flightsPhraseStyleSource, @NotNull FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, @NotNull FlightsResultsTracking resultsTracking, int i14, @NotNull FlightsSearchHandler flightsSearchHandler, @NotNull AccessibilityProvider accessibilityProvider, @NotNull ListingActionFlowProvider listingActionFlowProvider, @NotNull TnLEvaluator tnLEvaluator, int i15, @NotNull SnapshotStateMap<String, Boolean> dialogState, @NotNull InterfaceC24057e1 flightsLinkLauncher, boolean z14, @NotNull PicassoHelper.Builder picassoHelper) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsSponsoredFlowProvider, "flightsSponsoredFlowProvider");
        Intrinsics.checkNotNullParameter(sponsoredContentActionHandler, "sponsoredContentActionHandler");
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "flightsNavigationSource");
        Intrinsics.checkNotNullParameter(flightsPhraseStyleSource, "flightsPhraseStyleSource");
        Intrinsics.checkNotNullParameter(flightsDetailsFragmentDataHandler, "flightsDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(resultsTracking, "resultsTracking");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(listingActionFlowProvider, "listingActionFlowProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(picassoHelper, "picassoHelper");
        this.root = root;
        this.flightsSponsoredFlowProvider = flightsSponsoredFlowProvider;
        this.sponsoredContentActionHandler = sponsoredContentActionHandler;
        this.flightsNavigationSource = flightsNavigationSource;
        this.flightsPhraseStyleSource = flightsPhraseStyleSource;
        this.flightsDetailsFragmentDataHandler = flightsDetailsFragmentDataHandler;
        this.resultsTracking = resultsTracking;
        this.legNumber = i14;
        this.flightsSearchHandler = flightsSearchHandler;
        this.accessibilityProvider = accessibilityProvider;
        this.listingActionFlowProvider = listingActionFlowProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.faresOnFSRExperimentBucketValue = i15;
        this.dialogState = dialogState;
        this.flightsLinkLauncher = flightsLinkLauncher;
        this.isPackageFlow = z14;
        this.picassoHelper = picassoHelper;
        View viewFindViewById = root.findViewById(C14424R.id.flightCell);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.card = (UDSCardView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(C14424R.id.flight_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.timings = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(C14424R.id.differential_day_arrival);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.differentialDayArrival = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(C14424R.id.urgency_messaging);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.urgencyMessaging = (TextView) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(C14424R.id.location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.locations = (TextView) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(C14424R.id.duration_and_stops);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.durationAndStops = (TextView) viewFindViewById6;
        View viewFindViewById7 = root.findViewById(C14424R.id.layover_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.layoverInfo = (TextView) viewFindViewById7;
        View viewFindViewById8 = root.findViewById(C14424R.id.airline_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.airlineLogo = (UDSImage) viewFindViewById8;
        View viewFindViewById9 = root.findViewById(C14424R.id.airline_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.airlineName = (TextView) viewFindViewById9;
        View viewFindViewById10 = root.findViewById(C14424R.id.flights_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.price = (UDSPriceLockup) viewFindViewById10;
        View viewFindViewById11 = root.findViewById(C14424R.id.covidHygieneMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.covidHygieneMessaging = (TextView) viewFindViewById11;
        View viewFindViewById12 = root.findViewById(C14424R.id.flight_detail_space);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.flightDetailSpace = viewFindViewById12;
        View viewFindViewById13 = root.findViewById(C14424R.id.flight_detail_component_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.flightDetailsDivider = viewFindViewById13;
        View viewFindViewById14 = root.findViewById(C14424R.id.flight_detail_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.flightDetailsLink = (UDSLink) viewFindViewById14;
        View viewFindViewById15 = root.findViewById(C14424R.id.loyaltyEarnMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.loyaltyEarnMessage = (LoyaltyEarnMessageWidget) viewFindViewById15;
        View viewFindViewById16 = root.findViewById(C14424R.id.fsl_component_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.fslDivider = viewFindViewById16;
        View viewFindViewById17 = root.findViewById(C14424R.id.fsl_component);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.fslComposeView = (ComposeView) viewFindViewById17;
        View viewFindViewById18 = root.findViewById(C14424R.id.offer_info_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.offerInfoComposeView = (ComposeView) viewFindViewById18;
        View viewFindViewById19 = root.findViewById(C14424R.id.flight_badge_row);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.flightBadgeRow = (ComposeView) viewFindViewById19;
        View viewFindViewById20 = root.findViewById(C14424R.id.standard_fare);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.standardFare = viewFindViewById20;
        View viewFindViewById21 = root.findViewById(C14424R.id.fares_expanded_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.faresExpandedContent = (ComposeView) viewFindViewById21;
        View viewFindViewById22 = root.findViewById(C14424R.id.flights_price_compose);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.priceSummaryContent = (ComposeView) viewFindViewById22;
        View viewFindViewById23 = root.findViewById(C14424R.id.flights_upsell);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.fulComposeView = (ComposeView) viewFindViewById23;
        View viewFindViewById24 = root.findViewById(C14424R.id.flight_card_bottom_space);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.flightCardBottomSpace = viewFindViewById24;
        View viewFindViewById25 = root.findViewById(C14424R.id.newDesignCardContent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.newContent = (ComposeView) viewFindViewById25;
        this.isFlightsCRATnL = LazyKt__LazyJVMKt.m122956b(new kotlin.jvm.functions.Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsResultsListingViewHolder.isFlightsCRATnL_delegate$lambda$0(this.f52309d));
            }
        });
        this.isPriceLockupVariant = LazyKt__LazyJVMKt.m122956b(new kotlin.jvm.functions.Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsResultsListingViewHolder.isPriceLockupVariant_delegate$lambda$1(this.f52313d));
            }
        });
        this.flightsActionHandler = LazyKt__LazyJVMKt.m122956b(new kotlin.jvm.functions.Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsListingViewHolder.flightsActionHandler_delegate$lambda$6(this.f52317d);
            }
        });
    }

    public static /* synthetic */ void getFlightsActionHandler$annotations() {
    }
}
