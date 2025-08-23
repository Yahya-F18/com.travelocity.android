package com.expedia.packages.udp;

import android.view.View;
import androidx.compose.material.C2749h3;
import androidx.view.AbstractC4088e0;
import aw3.InterfaceC5625s0;
import bq1.FooterLoaderData;
import c52.FlightDetailsSheetData;
import ci1.OfferTripAction;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.data.PackagesUdpHotelDetailsHeader;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.udp.data.ActivitiesCarousalInput;
import com.expedia.packages.udp.data.FlightCardInput;
import com.expedia.packages.udp.data.GTCarouselInput;
import com.expedia.packages.udp.data.GTMessagingCardInput;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expedia.packages.udp.interaction.PackageInteraction;
import com.expedia.util.Optional;
import e52.AbstractC24049c;
import java.util.List;
import js2.AbstractC37958f;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import md0.FlightNaturalKeyInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import md0.SponsoredContentContextInput;
import md0.d01;
import md0.p01;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsDialogFragment;
import p43.StepIndicatorData;
import p497oy.LodgingCard;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import sy.RatePlan;
import t50.TripsUIToast;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import x40.TripSaveItemQuery;
import zh2.AbstractC87370i;

/* compiled from: PackagesUDPFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00100\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H&¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010#\u001a\u00020\u0014H&¢\u0006\u0004\b#\u0010\u0016J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0017H&¢\u0006\u0004\b%\u0010\u001aJ\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0017H&¢\u0006\u0004\b'\u0010\u001aJ\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0017H&¢\u0006\u0004\b)\u0010\u001aJ\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0017H&¢\u0006\u0004\b+\u0010\u001aJ\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H&¢\u0006\u0004\b,\u0010\u001aJ-\u00101\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u000f2\b\u00100\u001a\u0004\u0018\u00010/H&¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\t2\u0006\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/H&¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u000207H&¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H&¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\t2\u0006\u0010<\u001a\u00020;2\u0006\u0010?\u001a\u00020\u0014H&¢\u0006\u0004\b@\u0010AJ+\u0010G\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010F\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\bG\u0010HJ\u001f\u0010L\u001a\u00020\t2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u000fH&¢\u0006\u0004\bL\u0010MJ+\u0010T\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010S\u001a\u00020RH&¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\t2\u0006\u00108\u001a\u000207H&¢\u0006\u0004\bV\u0010:J\u001f\u0010Y\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u000fH&¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\t2\u0006\u0010\\\u001a\u00020[H&¢\u0006\u0004\b]\u0010^J'\u0010b\u001a\u00020\t2\b\u0010\\\u001a\u0004\u0018\u00010_2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0`H&¢\u0006\u0004\bb\u0010cJ\u001f\u0010g\u001a\u00020\t2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020/H&¢\u0006\u0004\bg\u0010hJ\u0019\u0010k\u001a\u0004\u0018\u00010j2\u0006\u00100\u001a\u00020iH&¢\u0006\u0004\bk\u0010lJ\u0019\u0010m\u001a\u0004\u0018\u0001032\u0006\u0010f\u001a\u00020/H&¢\u0006\u0004\bm\u0010nJ\u0015\u0010q\u001a\b\u0012\u0004\u0012\u00020p0oH&¢\u0006\u0004\bq\u0010rJ\u0015\u0010s\u001a\b\u0012\u0004\u0012\u00020p0oH&¢\u0006\u0004\bs\u0010rJ!\u0010x\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u00010t2\u0006\u0010w\u001a\u00020vH&¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\tH&¢\u0006\u0004\bz\u0010\rJ\u0017\u0010~\u001a\u00020}2\u0006\u0010|\u001a\u00020{H&¢\u0006\u0004\b~\u0010\u007fJ\u001d\u0010\u0083\u0001\u001a\u00030\u0082\u00012\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H&¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\t2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001d\u0010\u008a\u0001\u001a\u00020\t2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008e\u0001\u001a\u00020\t2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H&¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J2\u0010\u0093\u0001\u001a\u00020\t2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000f2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000f2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010/H&¢\u0006\u0005\b\u0093\u0001\u00102J\u0013\u0010\u0095\u0001\u001a\u00030\u0094\u0001H&¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0014H&¢\u0006\u0005\b\u0097\u0001\u0010\u0016J\u0011\u0010\u0098\u0001\u001a\u00020\u0014H&¢\u0006\u0005\b\u0098\u0001\u0010\u0016J\u0011\u0010\u0099\u0001\u001a\u00020\tH&¢\u0006\u0005\b\u0099\u0001\u0010\rR%\u0010\u009e\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00070\u009b\u00010\u009a\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R&\u0010¤\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¡\u00010 \u00010\u009f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u001f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010\u009f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010£\u0001R\u001f\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030¨\u00010\u009f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010£\u0001R$\u0010°\u0001\u001a\u0005\u0018\u00010«\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010²\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u000e0\u009f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010£\u0001R\u0016\u0010´\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0016R\u0016\u0010¶\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010\u0016R\u0016\u0010¸\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0016R\u0016\u0010¹\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010\u0016R\u001f\u0010¼\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010º\u00010o8&X¦\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010rR\u001f\u0010¾\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010º\u00010o8&X¦\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010rR\u001f\u0010Á\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010o8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010rR\u001c\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140o8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010rR\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ë\u0001\u001a\u00030È\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001R$\u0010Î\u0001\u001a\u0005\u0018\u00010«\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bÌ\u0001\u0010\u00ad\u0001\"\u0006\bÍ\u0001\u0010¯\u0001R$\u0010Ò\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ð\u00010Ï\u00010\u00178&X¦\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010\u001aR\u0016\u0010Ó\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010\u0016R\u0016\u0010Ô\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010\u0016R\u0018\u0010Ø\u0001\u001a\u00030Õ\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010Ú\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010\u0016R\u0016\u0010Û\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010\u0016¨\u0006Ü\u0001"}, m122960d2 = {"Lcom/expedia/packages/udp/PackagesUDPFragmentViewModel;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsResponseListener;", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarData", "()Lcom/expedia/flights/shared/ToolbarData;", "", FlightsConstants.LEG_NUMBER, "Lp43/c;", "stepIndicatorData", "", "handleStepIndicatorClick", "(ILp43/c;)V", "makeCustomerNotificationsCall", "()V", "Lkotlin/Pair;", "", "", "getFlightsTitle", "()Lkotlin/Pair;", "navigateToSearch", "", "isTalkBackEnabled", "()Z", "Law3/s0;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState;", "getOneKeyLoyaltyState", "()Law3/s0;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/packages/data/ClickAnalytics;", "analytics", "trackPrepareCheckoutData", "(Lcom/expedia/packages/data/ClickAnalytics;)V", "isSharedUIGTCarouselEnabled", "showLXCarouselInUDP", "Lcom/expedia/packages/udp/data/FlightCardInput;", "getFlightCardState", "Lcom/expedia/packages/udp/data/GTCarouselInput;", "getGTCardState", "Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;", "getLXCarousalCardState", "Lcom/expedia/packages/udp/data/GTMessagingCardInput;", "getGTMessagingCardState", "getLoaderState", "id", "error", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "setAncillaryResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lro/b$e;", "ancillaryDetails", "setAncillaryDetails", "(Lro/b$e;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lsy/qt;", "ratePlan", "handleLodgingChangeRoomButtonClick", "(Lsy/qt;)V", "Llq/p1;", "flightAction", "handleChangeFlightClickFromError", "(Llq/p1;)V", "isInBound", "handleChangeFlightClick", "(Llq/p1;Z)V", "Le52/c$o;", "flightsAction", "Lmd0/py0;", "fightNaturalKeyInput", "sessionID", "handleChangeFareClick", "(Le52/c$o;Lmd0/py0;Ljava/lang/String;)V", "Loy/c1$j0;", "linkAction", "propertyId", "handleStayDetailsLinkClick", "(Loy/c1$j0;Ljava/lang/String;)V", "Lmd0/v21;", "detailCriteriaInput", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lc52/b;", "flightDetailsSheetData", "handleFlightDetailsLinkClick", "(Lmd0/v21;Lmd0/db3;Lc52/b;)V", "handleRoomDetailsLinkClick", "actionId", "misId", "handleLodgingCardFooterButtonClick", "(Ljava/lang/String;Ljava/lang/String;)V", "Lzh2/i;", "interaction", "handleGTCardInteraction", "(Lzh2/i;)V", "Lci1/o;", "Lkotlin/Function0;", "onDismiss", "handleActivityOfferInteraction", "(Lci1/o;Lkotlin/jvm/functions/Function0;)V", "Lmd0/d01;", "flightsAncillaryDisplayAction", "flightsAncillaryType", "checkDisplayAction", "(Lmd0/d01;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lmd0/p01;", "Lq22/p;", "getCachedData", "(Lmd0/p01;)Lq22/p;", "getAncillaryDetails", "(Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)Lro/b$e;", "Landroidx/lifecycle/e0;", "Llq/a5;", "getSeatAncillaryCheckOutDialogData", "()Landroidx/lifecycle/e0;", "getBaggageAncillaryCheckOutDialogData", "Landroid/view/View;", "view", "Lcom/expedia/packages/udp/interaction/PackageInteraction;", "packageInteraction", "handleSaveItemStateChange", "(Landroid/view/View;Lcom/expedia/packages/udp/interaction/PackageInteraction;)V", "syncSharedSessionCache", "Lt50/r4;", "tripsUIToast", "Lkb2/k2;", "convertToTripsViewData", "(Lt50/r4;)Lkb2/k2;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lmd0/sl3;", "getSponsoredContentContext", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/sl3;", "Lke/l;", "clientSideAnalytics", "trackInterstitialAdImpression", "(Lke/l;)V", "beaconUrl", "fireRenderBeacon", "(Ljava/lang/String;)V", "Ljs2/f;", "sponsoredContentAction", "handleSponsoredContentAction", "(Ljs2/f;)V", "ancillaryId", "errorString", "ancillaryType", "handleAncillaryBookingResult", "Lbq1/e;", "getPackageLoadingFooter", "()Lbq1/e;", "shouldShowPopupOnBackPress", "isUDPCancelRefundEnabled", "onLodgingCardLoaded", "Lvt3/a;", "Lcom/expedia/util/Optional;", "getStepIndicatorDataListener", "()Lvt3/a;", "stepIndicatorDataListener", "Lvt3/b;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/data/PrepareCheckoutData;", "getCommunicateCheckoutStateSubject", "()Lvt3/b;", "communicateCheckoutStateSubject", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsHeader;", "getHotelDetailsHeaderSubject", "hotelDetailsHeaderSubject", "Lcom/expedia/packages/udp/data/LodgingCardInput;", "getLodgingShoppingPathPrimersReceived", "lodgingShoppingPathPrimersReceived", "Loj2/i;", "getLodgingErrorCardData", "()Loj2/i;", "setLodgingErrorCardData", "(Loj2/i;)V", "lodgingErrorCardData", "getRetryCheckoutButtonClick", "retryCheckoutButtonClick", "getShowShare", "showShare", "getShowSocialShareButton", "showSocialShareButton", "getShowFavorite", "showFavorite", "isPackageDetailQuerySplitEnabled", "Lmd0/b01;", "getPopulateSeatAncillaryCriteria", "populateSeatAncillaryCriteria", "getPopulateBagAncillaryCriteria", "populateBagAncillaryCriteria", "Lx40/a$b;", "getTripSaveItemData", "tripSaveItemData", "getTripSaveItemLoader", "tripSaveItemLoader", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getNewGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "newGrowthViewModel", "Ltz2/w;", "getPackageUDPTracking", "()Ltz2/w;", "packageUDPTracking", "getDefaultFlightComponentErrorData", "setDefaultFlightComponentErrorData", "defaultFlightComponentErrorData", "Luz2/d;", "", "getPackageNewLoaderProgress", "packageNewLoaderProgress", "isInterstitialAdEnabled", "isUDPPerformanceImprovementEnabled", "Landroidx/compose/material/h3;", "getToastState", "()Landroidx/compose/material/h3;", "toastState", "getShouldUseAppShellToolbar", "shouldUseAppShellToolbar", "isFlightDetailsLinkTnlEnabled", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesUDPFragmentViewModel extends FlightsRateDetailsResponseListener {
    void checkDisplayAction(@NotNull d01 flightsAncillaryDisplayAction, @NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType);

    @NotNull
    TripsViewData convertToTripsViewData(@NotNull TripsUIToast tripsUIToast);

    void fireRenderBeacon(String beaconUrl);

    @NotNull
    AccessibilityProvider getAccessibilityProvider();

    AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails(@NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType);

    @NotNull
    AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryCheckOutDialogData();

    PreLoadAncillaryCardSection getCachedData(@NotNull p01 type);

    @NotNull
    C78332b<EGResult<PrepareCheckoutData>> getCommunicateCheckoutStateSubject();

    PackagesError getDefaultFlightComponentErrorData();

    @NotNull
    InterfaceC5625s0<FlightCardInput> getFlightCardState();

    @NotNull
    Pair<String, List<String>> getFlightsTitle();

    @NotNull
    InterfaceC5625s0<GTCarouselInput> getGTCardState();

    @NotNull
    InterfaceC5625s0<GTMessagingCardInput> getGTMessagingCardState();

    @NotNull
    C78332b<PackagesUdpHotelDetailsHeader> getHotelDetailsHeaderSubject();

    @NotNull
    InterfaceC5625s0<ActivitiesCarousalInput> getLXCarousalCardState();

    @NotNull
    InterfaceC5625s0<Boolean> getLoaderState();

    PackagesError getLodgingErrorCardData();

    @NotNull
    C78332b<LodgingCardInput> getLodgingShoppingPathPrimersReceived();

    @NotNull
    NewGrowthViewModel getNewGrowthViewModel();

    @NotNull
    InterfaceC5625s0<OneKeyLoyaltyCardState> getOneKeyLoyaltyState();

    @NotNull
    FooterLoaderData getPackageLoadingFooter();

    @NotNull
    InterfaceC5625s0<AbstractC76863d<Object>> getPackageNewLoaderProgress();

    @NotNull
    InterfaceC74591w getPackageUDPTracking();

    @NotNull
    AbstractC4088e0<FlightsAncillaryCriteriaInput> getPopulateBagAncillaryCriteria();

    @NotNull
    AbstractC4088e0<FlightsAncillaryCriteriaInput> getPopulateSeatAncillaryCriteria();

    @NotNull
    C78332b<Pair<Boolean, ClickAnalytics>> getRetryCheckoutButtonClick();

    @NotNull
    AbstractC4088e0<FlightsDialogFragment> getSeatAncillaryCheckOutDialogData();

    boolean getShouldUseAppShellToolbar();

    boolean getShowFavorite();

    boolean getShowShare();

    boolean getShowSocialShareButton();

    @NotNull
    SponsoredContentContextInput getSponsoredContentContext(@NotNull PackageSearchParams packageSearchParams);

    @NotNull
    C78331a<Optional<StepIndicatorData>> getStepIndicatorDataListener();

    @NotNull
    C2749h3 getToastState();

    @NotNull
    ToolbarData getToolbarData();

    @NotNull
    AbstractC4088e0<TripSaveItemQuery.Data> getTripSaveItemData();

    @NotNull
    AbstractC4088e0<Boolean> getTripSaveItemLoader();

    void handleActivityOfferInteraction(OfferTripAction interaction, @NotNull Function0<Unit> onDismiss);

    void handleAncillaryBookingResult(String ancillaryId, String errorString, FlightsConstants.FlightsAncillaryType ancillaryType);

    void handleChangeFareClick(@NotNull AbstractC24049c.FlightsSelectionAction flightsAction, FlightNaturalKeyInput fightNaturalKeyInput, String sessionID);

    void handleChangeFlightClick(@NotNull FlightsAction flightAction, boolean isInBound);

    void handleChangeFlightClickFromError(@NotNull FlightsAction flightAction);

    void handleFlightDetailsLinkClick(FlightsDetailComponentsCriteriaInput detailCriteriaInput, ShoppingContextInput shoppingContext, @NotNull FlightDetailsSheetData flightDetailsSheetData);

    void handleGTCardInteraction(@NotNull AbstractC87370i interaction);

    void handleLodgingCardFooterButtonClick(@NotNull String actionId, @NotNull String misId);

    void handleLodgingChangeRoomButtonClick(@NotNull RatePlan ratePlan);

    void handleRoomDetailsLinkClick(@NotNull RatePlan ratePlan);

    void handleSaveItemStateChange(View view, @NotNull PackageInteraction packageInteraction);

    void handleSponsoredContentAction(@NotNull AbstractC37958f sponsoredContentAction);

    void handleStayDetailsLinkClick(@NotNull LodgingCard.OnShoppingNavigateToURI linkAction, @NotNull String propertyId);

    void handleStepIndicatorClick(int legNumber, @NotNull StepIndicatorData stepIndicatorData);

    boolean isFlightDetailsLinkTnlEnabled();

    boolean isInterstitialAdEnabled();

    boolean isPackageDetailQuerySplitEnabled();

    boolean isSharedUIGTCarouselEnabled();

    boolean isTalkBackEnabled();

    boolean isUDPCancelRefundEnabled();

    boolean isUDPPerformanceImprovementEnabled();

    void makeCustomerNotificationsCall();

    void navigateToSearch();

    void onLodgingCardLoaded();

    void setAncillaryDetails(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails, @NotNull FlightsConstants.FlightsAncillaryType type);

    void setAncillaryResult(String id4, String error, FlightsConstants.FlightsAncillaryType type);

    void setDefaultFlightComponentErrorData(PackagesError packagesError);

    void setLodgingErrorCardData(PackagesError packagesError);

    boolean shouldShowPopupOnBackPress();

    boolean showLXCarouselInUDP();

    void syncSharedSessionCache();

    void trackInterstitialAdImpression(@NotNull ClientSideAnalytics clientSideAnalytics);

    void trackPrepareCheckoutData(@NotNull ClickAnalytics analytics);
}
