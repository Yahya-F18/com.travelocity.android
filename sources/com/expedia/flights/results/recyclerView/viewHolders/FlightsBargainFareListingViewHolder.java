package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.C14424R;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.results.common.ExpandoListingFlowData;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.common.ListingClickedFlowData;
import com.expedia.flights.results.recyclerView.dataModels.FlightsBargainFareListingViewHolderData;
import com.expedia.flights.results.recyclerView.utils.FareInformationCardExtensionsKt;
import com.expedia.flights.results.recyclerView.utils.FlightsListingExtensionsKt;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionHandlerOnActionData;
import e52.InterfaceC24057e1;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l52.C43057v;
import md0.l81;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p423m3.C46023c1;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsBargainFareOffer;
import p714wr.FlightsFareInformationCard;
import p813zj.FlightsPriceDisplayFragment;
import u52.C74859i;

/* compiled from: FlightsBargainFareListingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020 2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020 2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020 H\u0016¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010;R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010<R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010DR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010ER\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010GR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010HR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010OR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010U\u001a\u00020\u00162\u0006\u0010T\u001a\u00020\u00168\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bU\u0010G\"\u0004\bV\u0010W¨\u0006Y²\u0006\u000e\u0010X\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsBargainFareListingViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroid/view/View;", "root", "Landroid/widget/TextView;", "bargainFareHeading", "bargainFareDesc", "Lcom/expedia/android/design/component/UDSPriceLockup;", "bargainFarePriceImportant", "bargainFarePriceStandard", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "flightsDetailsFragmentDataHandler", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "listingActionFlowProvider", "", "faresOnFSRExperimentBucketValue", "", "isPriceLockupVariant", "Le52/e1;", "flightsLinkLauncher", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/expedia/android/design/component/UDSPriceLockup;Landroid/widget/TextView;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/flights/results/common/ListingActionFlowProvider;IZLe52/e1;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lwr/l3;", "data", "", "setupPriceLabel", "(Lwr/l3;)V", "Lmd0/l81;", "style", "setupEBFPriceContent", "(Lwr/l3;Lmd0/l81;)V", "", "getAccessibilityState", "()Ljava/lang/String;", "", "bind", "(Ljava/lang/Object;)V", "Lcom/expedia/flights/results/recyclerView/dataModels/FlightsBargainFareListingViewHolderData;", "setExpandoContent", "(Lcom/expedia/flights/results/recyclerView/dataModels/FlightsBargainFareListingViewHolderData;)V", "Lzj/o0;", "flightsPriceDisplayData", "setupFarePriceComposeContent", "(Lzj/o0;)V", "SetPriceSummaryContent", "(Lzj/o0;Landroidx/compose/runtime/a;I)V", "onViewRecycled", "()V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "Landroid/widget/TextView;", "Lcom/expedia/android/design/component/UDSPriceLockup;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "getResultsTracking", "()Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "getFlightsDetailsFragmentDataHandler", "()Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "I", "Z", "Le52/e1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bargainFareContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/compose/ui/platform/ComposeView;", "bargainFareExpandoContent", "Landroidx/compose/ui/platform/ComposeView;", "farePriceContent", "Lcom/expedia/android/design/component/UDSCardView;", "card", "Lcom/expedia/android/design/component/UDSCardView;", "value", "isExpanded", "setExpanded", "(Z)V", "isElementExpanded", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsBargainFareListingViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final AccessibilityProvider accessibilityProvider;

    @NotNull
    private final ConstraintLayout bargainFareContent;

    @NotNull
    private final TextView bargainFareDesc;

    @NotNull
    private final ComposeView bargainFareExpandoContent;

    @NotNull
    private final TextView bargainFareHeading;

    @NotNull
    private final UDSPriceLockup bargainFarePriceImportant;

    @NotNull
    private final TextView bargainFarePriceStandard;

    @NotNull
    private final UDSCardView card;

    @NotNull
    private final ComposeView farePriceContent;
    private final int faresOnFSRExperimentBucketValue;

    @NotNull
    private final FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler;

    @NotNull
    private final InterfaceC24057e1 flightsLinkLauncher;

    @NotNull
    private final FlightsNavigationSource flightsNavigationSource;
    private boolean isExpanded;
    private final boolean isPriceLockupVariant;

    @NotNull
    private final ListingActionFlowProvider listingActionFlowProvider;

    @NotNull
    private final FlightsResultsTracking resultsTracking;

    @NotNull
    private final View root;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsBargainFareListingViewHolder(@NotNull View root, @NotNull TextView bargainFareHeading, @NotNull TextView bargainFareDesc, @NotNull UDSPriceLockup bargainFarePriceImportant, @NotNull TextView bargainFarePriceStandard, @NotNull FlightsResultsTracking resultsTracking, @NotNull FlightsNavigationSource flightsNavigationSource, @NotNull FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, @NotNull AccessibilityProvider accessibilityProvider, @NotNull ListingActionFlowProvider listingActionFlowProvider, int i14, boolean z14, @NotNull InterfaceC24057e1 flightsLinkLauncher, @NotNull TnLEvaluator tnLEvaluator) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(bargainFareHeading, "bargainFareHeading");
        Intrinsics.checkNotNullParameter(bargainFareDesc, "bargainFareDesc");
        Intrinsics.checkNotNullParameter(bargainFarePriceImportant, "bargainFarePriceImportant");
        Intrinsics.checkNotNullParameter(bargainFarePriceStandard, "bargainFarePriceStandard");
        Intrinsics.checkNotNullParameter(resultsTracking, "resultsTracking");
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "flightsNavigationSource");
        Intrinsics.checkNotNullParameter(flightsDetailsFragmentDataHandler, "flightsDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(listingActionFlowProvider, "listingActionFlowProvider");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.root = root;
        this.bargainFareHeading = bargainFareHeading;
        this.bargainFareDesc = bargainFareDesc;
        this.bargainFarePriceImportant = bargainFarePriceImportant;
        this.bargainFarePriceStandard = bargainFarePriceStandard;
        this.resultsTracking = resultsTracking;
        this.flightsNavigationSource = flightsNavigationSource;
        this.flightsDetailsFragmentDataHandler = flightsDetailsFragmentDataHandler;
        this.accessibilityProvider = accessibilityProvider;
        this.listingActionFlowProvider = listingActionFlowProvider;
        this.faresOnFSRExperimentBucketValue = i14;
        this.isPriceLockupVariant = z14;
        this.flightsLinkLauncher = flightsLinkLauncher;
        this.tnLEvaluator = tnLEvaluator;
        View viewFindViewById = root.findViewById(C14424R.id.bargainFareContent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.bargainFareContent = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = root.findViewById(C14424R.id.bargainFareExpandoContentView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bargainFareExpandoContent = (ComposeView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(C14424R.id.flights_price_compose);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.farePriceContent = (ComposeView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(C14424R.id.bargainCell);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.card = (UDSCardView) viewFindViewById4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetPriceSummaryContent$lambda$8(FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder, FlightsPriceDisplayFragment flightsPriceDisplayFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsBargainFareListingViewHolder.SetPriceSummaryContent(flightsPriceDisplayFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2(Object obj, FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder, FlightsBargainFareOffer flightsBargainFareOffer, View view) {
        FlightsBargainFareOffer.FlightsBargainOfferAnalytics flightsBargainOfferAnalytics;
        List<FlightsBargainFareOffer.OnCollapseAnalytic> listM254560a;
        FlightsBargainFareOffer.OnCollapseAnalytic onCollapseAnalytic;
        ClientSideAnalytics clientSideAnalytics;
        FlightsAnalytics flightsAnalytics;
        FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = (FlightsBargainFareListingViewHolderData) obj;
        flightsBargainFareListingViewHolderData.setElementExpanded(null);
        flightsBargainFareListingViewHolder.setExpanded(!flightsBargainFareListingViewHolder.isExpanded);
        if (!flightsBargainFareListingViewHolder.isExpanded && (flightsBargainOfferAnalytics = flightsBargainFareOffer.getFlightsBargainOfferAnalytics()) != null && (listM254560a = flightsBargainOfferAnalytics.m254560a()) != null && (onCollapseAnalytic = (FlightsBargainFareOffer.OnCollapseAnalytic) CollectionsKt.m123361v0(listM254560a)) != null && (clientSideAnalytics = onCollapseAnalytic.getClientSideAnalytics()) != null && (flightsAnalytics = FlightsListingExtensionsKt.toFlightsAnalytics(clientSideAnalytics)) != null) {
            flightsBargainFareListingViewHolder.resultsTracking.trackClick(C41062e.m123518e(flightsAnalytics));
        }
        C46023c1.m144968G0(flightsBargainFareListingViewHolder.bargainFareContent, flightsBargainFareListingViewHolder.getAccessibilityState());
        flightsBargainFareListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow().mo25601h(new ExpandoListingFlowData.OnToggleExpand(flightsBargainFareListingViewHolder.isExpanded, flightsBargainFareListingViewHolder.getLayoutPosition(), null, flightsBargainFareListingViewHolderData.getFlightsBargainFareOffer().toString(), 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4(FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder, FlightsBargainFareOffer flightsBargainFareOffer, View view) {
        flightsBargainFareListingViewHolder.listingActionFlowProvider.getFlow().mo25601h(new ListingClickedFlowData("", true, flightsBargainFareListingViewHolder.getLayoutPosition(), false, 8, null));
        FlightsResultsTracking flightsResultsTracking = flightsBargainFareListingViewHolder.resultsTracking;
        List<FlightsBargainFareOffer.AnalyticsList> listM254570a = flightsBargainFareOffer.getSelectOfferAction().m254570a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM254570a, 10));
        Iterator<T> it = listM254570a.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsBargainFareOffer.AnalyticsList) it.next()).getFlightsAnalytics());
        }
        flightsResultsTracking.trackClick(arrayList);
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

    private final void setExpanded(boolean z14) {
        this.isExpanded = z14;
        this.bargainFareExpandoContent.setVisibility(z14 ? 0 : 8);
    }

    private final void setupEBFPriceContent(FlightsBargainFareOffer data, l81 style) {
        FlightsBargainFareOffer.MainPrice mainPrice;
        FlightsBargainFareOffer.MainPrice mainPrice2;
        if (style == l81.f194883i) {
            TextView textView = this.bargainFarePriceStandard;
            FlightsBargainFareOffer.BargainPricingInformation bargainPricingInformation = data.getBargainPricingInformation();
            if (bargainPricingInformation != null && (mainPrice2 = bargainPricingInformation.getMainPrice()) != null) {
                completeText = mainPrice2.getCompleteText();
            }
            textView.setText(completeText);
            this.bargainFarePriceStandard.setVisibility(0);
            return;
        }
        UDSPriceLockup uDSPriceLockup = this.bargainFarePriceImportant;
        uDSPriceLockup.setVisibility(0);
        FlightsBargainFareOffer.BargainPricingInformation bargainPricingInformation2 = data.getBargainPricingInformation();
        uDSPriceLockup.setPrice((bargainPricingInformation2 == null || (mainPrice = bargainPricingInformation2.getMainPrice()) == null) ? null : mainPrice.getCompleteText());
        FlightsBargainFareOffer.BargainPricingInformation bargainPricingInformation3 = data.getBargainPricingInformation();
        uDSPriceLockup.setPrimarySubtext(bargainPricingInformation3 != null ? bargainPricingInformation3.getTripType() : null);
        uDSPriceLockup.setPriceTextSize(uDSPriceLockup.getResources().getDimension(C18515R.dimen.font__size__500));
    }

    private final void setupPriceLabel(FlightsBargainFareOffer data) {
        FlightsBargainFareOffer.MainPrice mainPrice;
        List<FlightsBargainFareOffer.Item> listM254565b;
        FlightsBargainFareOffer.Item item;
        List<l81> listM254562a;
        l81 l81Var;
        FlightsPriceDisplayFragment flightsPriceDisplayFragment;
        if (this.isPriceLockupVariant) {
            FlightsBargainFareOffer.PriceDisplay priceDisplay = data.getPriceDisplay();
            if (priceDisplay == null || (flightsPriceDisplayFragment = priceDisplay.getFlightsPriceDisplayFragment()) == null) {
                return;
            }
            setupFarePriceComposeContent(flightsPriceDisplayFragment);
            return;
        }
        FlightsBargainFareOffer.BargainPricingInformation bargainPricingInformation = data.getBargainPricingInformation();
        if (bargainPricingInformation == null || (mainPrice = bargainPricingInformation.getMainPrice()) == null || (listM254565b = mainPrice.m254565b()) == null || (item = (FlightsBargainFareOffer.Item) CollectionsKt.firstOrNull(listM254565b)) == null || (listM254562a = item.m254562a()) == null || (l81Var = (l81) CollectionsKt.firstOrNull(listM254562a)) == null) {
            return;
        }
        setupEBFPriceContent(data, l81Var);
    }

    public final void SetPriceSummaryContent(@NotNull final FlightsPriceDisplayFragment flightsPriceDisplayData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(flightsPriceDisplayData, "flightsPriceDisplayData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-109688194);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsPriceDisplayData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-109688194, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.SetPriceSummaryContent (FlightsBargainFareListingViewHolder.kt:233)");
            }
            Function0.m31514c(C76975c.m241308e(512269225, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.SetPriceSummaryContent.1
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
                        C3049b.m12472S(512269225, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.SetPriceSummaryContent.<anonymous> (FlightsBargainFareListingViewHolder.kt:235)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightsPriceDisplayFragment flightsPriceDisplayFragment = flightsPriceDisplayData;
                    c33416e.m99020b(C76975c.m241308e(-1117714607, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.SetPriceSummaryContent.1.1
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
                                C3049b.m12472S(-1117714607, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.SetPriceSummaryContent.<anonymous>.<anonymous> (FlightsBargainFareListingViewHolder.kt:236)");
                            }
                            C74859i.m235141r(flightsPriceDisplayFragment, null, interfaceC3048a3, 0, 2);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsBargainFareListingViewHolder.SetPriceSummaryContent$lambda$8(this.f52263d, flightsPriceDisplayData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof FlightsBargainFareListingViewHolderData)) {
            this.root.setVisibility(8);
            return;
        }
        FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = (FlightsBargainFareListingViewHolderData) data;
        final FlightsBargainFareOffer flightsBargainFareOffer = flightsBargainFareListingViewHolderData.getFlightsBargainFareOffer();
        setExpanded(flightsBargainFareListingViewHolderData.isExpanded());
        this.bargainFareHeading.setText(flightsBargainFareOffer.getHeader().getCompleteText());
        this.bargainFareDesc.setText(flightsBargainFareOffer.getDescription().getCompleteText());
        setupPriceLabel(flightsBargainFareOffer);
        String str = flightsBargainFareOffer.getBargainFareAccessibilityHeading() + ". " + flightsBargainFareOffer.getBargainFareAccessibilityMessage() + ". " + this.root.getContext().getString(C10001R.string.accessibility_cont_desc_role_button);
        if (this.faresOnFSRExperimentBucketValue == 0) {
            this.root.setContentDescription(str);
            this.root.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlightsBargainFareListingViewHolder.bind$lambda$4(this.f52258d, flightsBargainFareOffer, view);
                }
            });
            return;
        }
        UDSCardView uDSCardView = this.card;
        uDSCardView.setCardBackgroundColor(this.root.getContext().getResources().getColor(C18515R.color.card__background_color));
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_HORIZONTAL_FARE_CAROUSEL, false, 2, null) && TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_MULTI_PRICE_DISPLAY, false, 2, null)) {
            uDSCardView.setBorder();
        }
        this.bargainFareContent.setContentDescription(str);
        setExpandoContent(flightsBargainFareListingViewHolderData);
        C46023c1.m144968G0(this.bargainFareContent, getAccessibilityState());
        this.bargainFareContent.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlightsBargainFareListingViewHolder.bind$lambda$2(data, this, flightsBargainFareOffer, view);
            }
        });
    }

    @NotNull
    public final FlightsDetailsFragmentDataHandler getFlightsDetailsFragmentDataHandler() {
        return this.flightsDetailsFragmentDataHandler;
    }

    @NotNull
    public final FlightsResultsTracking getResultsTracking() {
        return this.resultsTracking;
    }

    @NotNull
    public final View getRoot() {
        return this.root;
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void onViewRecycled() {
        super.onViewRecycled();
        setExpanded(false);
    }

    public final void setExpandoContent(@NotNull final FlightsBargainFareListingViewHolderData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.bargainFareExpandoContent.setContent(C76975c.m241306c(2041296744, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setExpandoContent.1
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
                    C3049b.m12472S(2041296744, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setExpandoContent.<anonymous> (FlightsBargainFareListingViewHolder.kt:147)");
                }
                final List<FlightsFareInformationCard> flightsFareInformationCards = FareInformationCardExtensionsKt.getFlightsFareInformationCards(data.getFlightsBargainFareOffer());
                final String accessibilityInfo = FareInformationCardExtensionsKt.getAccessibilityInfo(data.getFlightsBargainFareOffer());
                final FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder = this;
                final FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = data;
                Function0.m31514c(C76975c.m241308e(1267971165, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setExpandoContent.1.1

                    /* compiled from: FlightsBargainFareListingViewHolder.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder$setExpandoContent$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894791 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ String $accessibilityInfo;
                        final /* synthetic */ FlightsBargainFareListingViewHolderData $data;
                        final /* synthetic */ List<FlightsFareInformationCard> $flightsFareInformationCards;
                        final /* synthetic */ FlightsBargainFareListingViewHolder this$0;

                        public C894791(String str, FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder, List<FlightsFareInformationCard> list, FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData) {
                            this.$accessibilityInfo = str;
                            this.this$0 = flightsBargainFareListingViewHolder;
                            this.$flightsFareInformationCards = list;
                            this.$data = flightsBargainFareListingViewHolderData;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(String str, InterfaceC77038w semantics) {
                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                            if (str == null) {
                                str = "";
                            }
                            C77035t.m241632d0(semantics, str);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$10$lambda$3$lambda$2(FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder, AbstractC24049c.FlightsNavigateToDetails flightsNavigateToDetails, Context context) {
                            Intrinsics.checkNotNullParameter(flightsNavigateToDetails, "flightsNavigateToDetails");
                            Intrinsics.checkNotNullParameter(context, "<unused var>");
                            flightsBargainFareListingViewHolder.listingActionFlowProvider.getExpandoVariantFlow().mo25601h(new ExpandoListingFlowData.OnFlightAction(flightsNavigateToDetails, flightsBargainFareListingViewHolder.getLayoutPosition(), null, 4, null));
                            return Unit.f159932a;
                        }

                        private static final boolean invoke$lambda$10$lambda$5(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                            return interfaceC53449i1.getValue().booleanValue();
                        }

                        private static final void invoke$lambda$10$lambda$6(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                            interfaceC53449i1.setValue(Boolean.valueOf(z14));
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$10$lambda$9$lambda$8$lambda$7(FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
                            invoke$lambda$10$lambda$6(interfaceC53449i1, z14);
                            flightsBargainFareListingViewHolderData.setElementExpanded(Boolean.valueOf(z14));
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
                                C3049b.m12472S(-865683531, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setExpandoContent.<anonymous>.<anonymous>.<anonymous> (FlightsBargainFareListingViewHolder.kt:151)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                            interfaceC3048a.mo12271u(-1331588943);
                            boolean zMo12268t = interfaceC3048a.mo12268t(this.$accessibilityInfo);
                            final String str = this.$accessibilityInfo;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.i
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return FlightsBargainFareListingViewHolder.C149701.AnonymousClass1.C894791.invoke$lambda$1$lambda$0(str, (InterfaceC77038w) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            boolean zBooleanValue = false;
                            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
                            String str2 = this.$accessibilityInfo;
                            Modifier modifierM6657c = FocusableKt.m6657c(modifierM241498f, !(str2 == null || StringsKt.m130339n0(str2)), null, 2, null);
                            final FlightsBargainFareListingViewHolder flightsBargainFareListingViewHolder = this.this$0;
                            List<FlightsFareInformationCard> list = this.$flightsFareInformationCards;
                            final FlightsBargainFareListingViewHolderData flightsBargainFareListingViewHolderData = this.$data;
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6657c);
                            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                            InterfaceC24057e1 interfaceC24057e1 = flightsBargainFareListingViewHolder.flightsLinkLauncher;
                            interfaceC3048a.mo12271u(1958649462);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(flightsBargainFareListingViewHolder);
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.j
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return FlightsBargainFareListingViewHolder.C149701.AnonymousClass1.C894791.invoke$lambda$10$lambda$3$lambda$2(flightsBargainFareListingViewHolder, (AbstractC24049c.FlightsNavigateToDetails) obj, (Context) obj2);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            C24064h c24064h = new C24064h(context, interfaceC24057e1, null, new FlightsActionHandlerOnActionData(null, (Function2) objMo12199O2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048573, null), 4, null);
                            boolean z14 = flightsBargainFareListingViewHolder.faresOnFSRExperimentBucketValue == 2;
                            boolean z15 = list.size() == 1;
                            interfaceC3048a.mo12271u(1958672712);
                            Object objMo12199O3 = interfaceC3048a.mo12199O();
                            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                            if (objMo12199O3 == companion3.m12453a()) {
                                Boolean boolIsElementExpanded = flightsBargainFareListingViewHolderData.isElementExpanded();
                                if (boolIsElementExpanded != null) {
                                    zBooleanValue = boolIsElementExpanded.booleanValue();
                                } else if (z14 || z15) {
                                    zBooleanValue = true;
                                }
                                objMo12199O3 = C53513x2.m167685f(Boolean.valueOf(zBooleanValue), null, 2, null);
                                interfaceC3048a.mo12187I(objMo12199O3);
                            }
                            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
                            interfaceC3048a.mo12262r();
                            FlightsFareInformationCard flightsFareInformationCard = (FlightsFareInformationCard) CollectionsKt.firstOrNull(list);
                            interfaceC3048a.mo12271u(1958679760);
                            if (flightsFareInformationCard != null) {
                                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                                boolean zInvoke$lambda$10$lambda$5 = invoke$lambda$10$lambda$5(interfaceC53449i1);
                                interfaceC3048a.mo12271u(-1628420252);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(flightsBargainFareListingViewHolderData);
                                Object objMo12199O4 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O4 == companion3.m12453a()) {
                                    objMo12199O4 = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.k
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return FlightsBargainFareListingViewHolder.C149701.AnonymousClass1.C894791.invoke$lambda$10$lambda$9$lambda$8$lambda$7(flightsBargainFareListingViewHolderData, interfaceC53449i1, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O4);
                                }
                                interfaceC3048a.mo12262r();
                                C43057v.m135764r(flightsFareInformationCard, c24064h, modifierM7573h, null, null, null, null, zInvoke$lambda$10$lambda$5, null, null, null, (Function1) objMo12199O4, interfaceC3048a, (C24064h.f84918e << 3) | 384, 0, 1912);
                                Unit unit = Unit.f159932a;
                            }
                            interfaceC3048a.mo12262r();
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

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1267971165, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setExpandoContent.<anonymous>.<anonymous> (FlightsBargainFareListingViewHolder.kt:150)");
                        }
                        C33416e.f126056a.m99020b(C76975c.m241308e(-865683531, true, new C894791(accessibilityInfo, flightsBargainFareListingViewHolder, flightsFareInformationCards, flightsBargainFareListingViewHolderData), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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

    public final void setupFarePriceComposeContent(@NotNull final FlightsPriceDisplayFragment flightsPriceDisplayData) {
        Intrinsics.checkNotNullParameter(flightsPriceDisplayData, "flightsPriceDisplayData");
        this.farePriceContent.setVisibility(0);
        this.farePriceContent.setContent(C76975c.m241306c(69074501, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setupFarePriceComposeContent.1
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
                    C3049b.m12472S(69074501, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder.setupFarePriceComposeContent.<anonymous> (FlightsBargainFareListingViewHolder.kt:212)");
                }
                FlightsBargainFareListingViewHolder.this.SetPriceSummaryContent(flightsPriceDisplayData, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
