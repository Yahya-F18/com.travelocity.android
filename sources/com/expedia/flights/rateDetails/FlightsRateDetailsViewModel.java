package com.expedia.flights.rateDetails;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import c32.EnumC7468c;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.data.flights.CovidHygieneInfo;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingUseCase;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.OfferType;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import e52.AbstractC24049c;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import md0.d01;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsInformationResponse;
import p415lq.FlightsPriceSummary;
import p43.InterfaceViewOnClickListenerC59475d;
import p517pq.ChangeFlightDialogFragment;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p714wr.FareDetailsFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import p714wr.FlightsToggle;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import vt3.C78332b;

/* compiled from: FlightsRateDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u0004J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00120\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0017\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001b\u0018\u00010\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u0004\u0018\u00010!2\n\u0010 \u001a\u00060\u0018j\u0002`\u001fH&¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH&¢\u0006\u0004\b(\u0010\u0004J#\u0010+\u001a\u00020\b2\n\u0010 \u001a\u00060\u0018j\u0002`\u001f2\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H&¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H&¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b4\u00105J\u0011\u00106\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b6\u00105J\u001d\u00108\u001a\u0004\u0018\u0001072\n\u0010 \u001a\u00060\u0018j\u0002`\u001fH&¢\u0006\u0004\b8\u00109J!\u0010=\u001a\u00020<2\u0006\u0010 \u001a\u00020\u00182\b\u0010;\u001a\u0004\u0018\u00010:H&¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020<H&¢\u0006\u0004\b@\u0010AJ\u0011\u0010C\u001a\u0004\u0018\u00010BH&¢\u0006\u0004\bC\u0010DJ-\u0010I\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010\u00052\b\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010GH&¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020K2\u0006\u0010H\u001a\u00020GH&¢\u0006\u0004\bM\u0010NJ\u0015\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH&¢\u0006\u0004\bQ\u0010RJ!\u0010V\u001a\u00020\b2\u0006\u0010S\u001a\u00020<2\b\u0010U\u001a\u0004\u0018\u00010TH&¢\u0006\u0004\bV\u0010WJ\u0015\u0010X\u001a\b\u0012\u0004\u0012\u00020P0OH&¢\u0006\u0004\bX\u0010RJ\u0019\u0010Z\u001a\u0004\u0018\u00010K2\u0006\u0010Y\u001a\u00020GH&¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\bH&¢\u0006\u0004\b\\\u0010\u0004J\u001f\u0010_\u001a\u00020\b2\u0006\u0010^\u001a\u00020]2\u0006\u0010Y\u001a\u00020GH&¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0005H&¢\u0006\u0004\ba\u0010\u0007J+\u0010d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010b\u0012\u0006\u0012\u0004\u0018\u00010c0\u001b2\n\u0010 \u001a\u00060\u0018j\u0002`\u001fH&¢\u0006\u0004\bd\u0010eJ\u001f\u0010h\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\bH&¢\u0006\u0004\bj\u0010\u0004J\u000f\u0010k\u001a\u00020\u0005H&¢\u0006\u0004\bk\u0010\u0007J\u000f\u0010l\u001a\u00020\fH&¢\u0006\u0004\bl\u0010\u000eJ\u000f\u0010m\u001a\u00020<H&¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020<H&¢\u0006\u0004\bo\u0010nJ\u0019\u0010r\u001a\u0004\u0018\u00010q2\u0006\u0010H\u001a\u00020pH&¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020<H&¢\u0006\u0004\bt\u0010nJ\u000f\u0010u\u001a\u00020<H&¢\u0006\u0004\bu\u0010nJ\u000f\u0010v\u001a\u00020<H&¢\u0006\u0004\bv\u0010nJ\u000f\u0010w\u001a\u00020<H&¢\u0006\u0004\bw\u0010nJ\u000f\u0010y\u001a\u00020xH&¢\u0006\u0004\by\u0010zJ\u0017\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0{H&¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u007f0{H&¢\u0006\u0005\b\u0080\u0001\u0010~J\u001a\u0010\u0082\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010$H&¢\u0006\u0005\b\u0082\u0001\u0010'J1\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0083\u0001\u001a\u00020\u00052\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020<H&¢\u0006\u0005\b\u0088\u0001\u0010nJ\u001c\u0010\u008b\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H&¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J&\u0010\u008f\u0001\u001a\u00020\b2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u008e\u0001\u001a\u00020<H&¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0092\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u0001\u0018\u00010$H&¢\u0006\u0005\b\u0092\u0001\u0010'J\u0018\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010{H&¢\u0006\u0005\b\u0094\u0001\u0010~J%\u0010\u0098\u0001\u001a\u00020\b2\b\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u0097\u0001\u001a\u00020<H&¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020<H&¢\u0006\u0005\b\u009a\u0001\u0010nJ\u0011\u0010\u009b\u0001\u001a\u00020\bH&¢\u0006\u0005\b\u009b\u0001\u0010\u0004J\u0011\u0010\u009c\u0001\u001a\u00020<H&¢\u0006\u0005\b\u009c\u0001\u0010nJ\u0013\u0010\u009e\u0001\u001a\u00030\u009d\u0001H&¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J/\u0010£\u0001\u001a\u00020\b2\u000f\u0010 \u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0$2\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H&¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001c\u0010§\u0001\u001a\u00020\b2\b\u0010¦\u0001\u001a\u00030¥\u0001H&¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0015\u0010ª\u0001\u001a\u0005\u0018\u00010©\u0001H&¢\u0006\u0006\bª\u0001\u0010«\u0001R\u001e\u0010\u00ad\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0O8&X¦\u0004¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010RR!\u0010²\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¯\u00010®\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001R\u0016\u0010´\u0001\u001a\u00020<8&X¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010nR\u001c\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020<0O8&X¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010RR$\u0010¼\u0001\u001a\u0005\u0018\u00010·\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R$\u0010¿\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020<0½\u00018&X¦\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010\u0016R\u001f\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010À\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u001c\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020<0O8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010RR\u001d\u0010É\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010O8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010RR\u001d\u0010Ë\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010O8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010RR\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020<0Ì\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÍ\u0001\u0010Î\u0001¨\u0006Ð\u0001"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModel;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsResponseListener;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "getObid", "()Ljava/lang/String;", "", "fireFlightsRateDetailsCall", "fireStepIndicatorCall", "fireCustomerNotificationsCall", "", "getHeader", "()Ljava/lang/CharSequence;", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarTitleAndSubTitle", "()Lcom/expedia/flights/shared/ToolbarData;", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "getExtensionsData", "()Ljava/util/Map;", "getRateDetailsOpenedAccessibilityString", "", "getTotalLegs", "()I", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/flights/CovidHygieneInfo;", "getCovidHygienePresentation", "()Lkotlin/Pair;", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lwr/ee$f;", "getChangeFlightPopUpData", "(I)Lwr/ee$f;", "", "Lp43/d;", "getStepIndicatorSteps", "()Ljava/util/List;", "updateStepIndicatorJCIDOnBackPress", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "stepIndicatorTracking", "handleStepIndicatorChangeFlight", "(ILcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;)V", "Lcom/expedia/flights/shared/OfferType;", "getSelectedOfferType", "()Lcom/expedia/flights/shared/OfferType;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lwr/pg;", "getCovidWidgetTrackingData", "()Lwr/pg;", "getBrandPoliciesTrackingData", "Lwr/j1$c;", "getFareSummary", "(I)Lwr/j1$c;", "Lpq/e;", "changeFlightDialog", "", "shouldShowChangeFlightPopup", "(ILpq/e;)Z", "selected", "setPriceDropProtectionSelected", "(Z)V", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "getPriceDropProtectionDialog", "()Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "id", "error", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "setAncillaryResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lro/b$e;", "ancillaryDetails", "setAncillaryDetails", "(Lro/b$e;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Landroidx/lifecycle/e0;", "Llq/a5;", "getSeatAncillaryCheckOutDialogData", "()Landroidx/lifecycle/e0;", "isPdrpEnabled", "Llq/t7$k;", "placementCard", "updateInsuranceCriteria", "(ZLlq/t7$k;)V", "getBaggageAncillaryCheckOutDialogData", "flightsAncillaryType", "getAncillaryDetails", "(Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)Lro/b$e;", "onFareChanged", "Lmd0/d01;", "flightsAncillaryDisplayAction", "checkDisplayAction", "(Lmd0/d01;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "getTripType", "Lwr/k6;", "Lmd0/c81;", "getDetailsAndFarePresentationData", "(I)Lkotlin/Pair;", "Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "newFareData", "onUpgradeFareSelected", "(ILcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;)V", "resetPdrpOnBackPress", "resultJourneyContinuationId", "getCityName", "isFlightsStandalone", "()Z", "isPerceivedLatencyTnlEnabled", "Lmd0/p01;", "Lq22/p;", "getCachedData", "(Lmd0/p01;)Lq22/p;", "isOneClickFareUpgradeEnabled", "isRefundabilityAsAnAddonEnabled", "isFlightDetailsLinkEnabled", "isFlightPriceDisplayEnabled", "Lmd0/u40;", "getFlightRateDetailsTnLEvaluationData", "()Lmd0/u40;", "Lma/w0;", "Lmd0/v21;", "getFlightsDetailComponentsCriteria", "()Lma/w0;", "Lmd0/x21;", "getFlightsDetailCriteriaInput", "Lwr/ee$j;", "getFlightsLoadingHeaders", "searchParams", "rateDetailMetaParams", "searchMetaParams", "setSearchParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isFISDeeplinkDirectLaunchEnabled", "Le52/c$h;", "action", "handleJourneySummaryChangeFlightAction", "(Le52/c$h;)V", "insuranceContinuationToken", "tripProtectionEnabled", "setInsuranceCriteriaDetails", "(Ljava/lang/String;Z)V", "Lcom/expedia/flights/rateDetails/JourneyDetails;", "getCachedJourneySummary", "Lmd0/hq1;", "getInsuranceCriteria", "Lc32/c;", CarsTestingTags.CHECKBOX_COMPONENT, "value", "markKeyComponentsLoaded", "(Lc32/c;Z)V", "shouldMarkKeyComponentsLoaded", "markPageLoadStarted", "isMetaDeeplinkResolved", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "getSelectedFareData", "()Lcom/expedia/flights/fdo/domain/SelectedFareData;", "data", "Luq/i0$e;", "lastSelectedToken", "setDetailsAndFarePresentationData", "(Ljava/util/List;Luq/i0$e;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "", "getSupplyOverhead", "()Ljava/lang/Long;", "getPriceDropProtectionData", "priceDropProtectionData", "Law3/s0;", "Llq/hd$q;", "getPriceSummaryDialogDataState", "()Law3/s0;", "priceSummaryDialogDataState", "getShowShare", "showShare", "getOnDeeplinkResolved", "onDeeplinkResolved", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "getInsurtechShoppingUseCase", "()Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "setInsurtechShoppingUseCase", "(Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;)V", "insurtechShoppingUseCase", "", "getPageUsableKeyComponents", "pageUsableKeyComponents", "Lvt3/b;", "Llq/hd;", "getFlightPriceSummarySubject", "()Lvt3/b;", "flightPriceSummarySubject", "getShowRateDetailProgress", "showRateDetailProgress", "Lcom/expedia/flights/rateDetails/FlightsAncillaryCardInput;", "getSeatAncillaryCriteriaInput", "seatAncillaryCriteriaInput", "getBaggageAncillaryCriteriaInput", "baggageAncillaryCriteriaInput", "Law3/e0;", "getFlightsRateDetailsLoadingReceived", "()Law3/e0;", "flightsRateDetailsLoadingReceived", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsRateDetailsViewModel extends AbstractC4086d1 implements FlightsRateDetailsResponseListener {
    public static final int $stable = 0;

    public abstract void checkDisplayAction(@NotNull d01 flightsAncillaryDisplayAction, @NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType);

    public abstract void fireCustomerNotificationsCall();

    public abstract void fireFlightsRateDetailsCall();

    public abstract void fireStepIndicatorCall();

    @NotNull
    public abstract AccessibilityProvider getAccessibilityProvider();

    public abstract AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails(@NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType);

    @NotNull
    public abstract AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryCheckOutDialogData();

    @NotNull
    public abstract AbstractC4088e0<FlightsAncillaryCardInput> getBaggageAncillaryCriteriaInput();

    public abstract FlightsToggle getBrandPoliciesTrackingData();

    public abstract PreLoadAncillaryCardSection getCachedData(@NotNull p01 type);

    public abstract List<JourneyDetails> getCachedJourneySummary();

    public abstract FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog getChangeFlightPopUpData(int legNumber);

    @NotNull
    public abstract CharSequence getCityName();

    public abstract Pair<CovidHygieneInfo, Pair<String, String>> getCovidHygienePresentation();

    public abstract FlightsToggle getCovidWidgetTrackingData();

    @NotNull
    public abstract Pair<FlightsDetailsAndFaresPresentation, FlightsOneClickFareLastSelectedTokensInput> getDetailsAndFarePresentationData(int legNumber);

    @NotNull
    public abstract Map<Component, Map<String, Object>> getExtensionsData();

    public abstract FareDetailsFragment.FareSummary getFareSummary(int legNumber);

    @NotNull
    public abstract C78332b<FlightsPriceSummary> getFlightPriceSummarySubject();

    @NotNull
    public abstract ContextInput getFlightRateDetailsTnLEvaluationData();

    @NotNull
    public abstract AbstractC46506w0<FlightsDetailComponentsCriteriaInput> getFlightsDetailComponentsCriteria();

    @NotNull
    public abstract AbstractC46506w0<FlightsDetailCriteriaInput> getFlightsDetailCriteriaInput();

    @NotNull
    public abstract List<FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders> getFlightsLoadingHeaders();

    @NotNull
    public abstract InterfaceC5597e0<Boolean> getFlightsRateDetailsLoadingReceived();

    public abstract CharSequence getHeader();

    @NotNull
    public abstract AbstractC46506w0<InsuranceCriteriaInput> getInsuranceCriteria();

    public abstract InsurtechShoppingUseCase getInsurtechShoppingUseCase();

    public abstract String getObid();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getOnDeeplinkResolved();

    @NotNull
    public abstract Map<EnumC7468c, Boolean> getPageUsableKeyComponents();

    @NotNull
    public abstract AbstractC4088e0<FlightsInformationResponse.PlacementCard> getPriceDropProtectionData();

    public abstract PriceDropProtectionInfoDialog getPriceDropProtectionDialog();

    @NotNull
    public abstract InterfaceC5625s0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> getPriceSummaryDialogDataState();

    public abstract CharSequence getRateDetailsOpenedAccessibilityString();

    @NotNull
    public abstract AbstractC4088e0<FlightsDialogFragment> getSeatAncillaryCheckOutDialogData();

    @NotNull
    public abstract AbstractC4088e0<FlightsAncillaryCardInput> getSeatAncillaryCriteriaInput();

    @NotNull
    public abstract SelectedFareData getSelectedFareData();

    @NotNull
    public abstract OfferType getSelectedOfferType();

    @NotNull
    public abstract AbstractC4088e0<Boolean> getShowRateDetailProgress();

    public abstract boolean getShowShare();

    @NotNull
    public abstract List<InterfaceViewOnClickListenerC59475d> getStepIndicatorSteps();

    public abstract Long getSupplyOverhead();

    @NotNull
    public abstract ToolbarData getToolbarTitleAndSubTitle();

    public abstract int getTotalLegs();

    @NotNull
    public abstract String getTripType();

    public abstract void handleJourneySummaryChangeFlightAction(@NotNull AbstractC24049c.FlightsNavigateToSearchResults action);

    public abstract void handleStepIndicatorChangeFlight(int legNumber, @NotNull StepIndicatorTracking stepIndicatorTracking);

    public abstract boolean isFISDeeplinkDirectLaunchEnabled();

    public abstract boolean isFlightDetailsLinkEnabled();

    public abstract boolean isFlightPriceDisplayEnabled();

    public abstract boolean isFlightsStandalone();

    public abstract boolean isMetaDeeplinkResolved();

    public abstract boolean isOneClickFareUpgradeEnabled();

    public abstract boolean isPerceivedLatencyTnlEnabled();

    public abstract boolean isRefundabilityAsAnAddonEnabled();

    public abstract void markKeyComponentsLoaded(@NotNull EnumC7468c component, boolean value);

    public abstract void markPageLoadStarted();

    public abstract void onFareChanged();

    public void onUpgradeFareSelected(int legNumber, @NotNull UpgradedSelectedFareData newFareData) {
        Intrinsics.checkNotNullParameter(newFareData, "newFareData");
    }

    public abstract void resetPdrpOnBackPress();

    @NotNull
    public abstract String resultJourneyContinuationId();

    public abstract void setAncillaryDetails(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails, @NotNull FlightsConstants.FlightsAncillaryType type);

    public abstract void setAncillaryResult(String id4, String error, FlightsConstants.FlightsAncillaryType type);

    public abstract void setDetailsAndFarePresentationData(@NotNull List<FlightsDetailsAndFaresPresentation> data, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedToken);

    public abstract void setInsuranceCriteriaDetails(String insuranceContinuationToken, boolean tripProtectionEnabled);

    public abstract void setInsurtechShoppingUseCase(InsurtechShoppingUseCase insurtechShoppingUseCase);

    public abstract void setNavigationSource(@NotNull FlightsNavigationSource navigationSource);

    public abstract void setPriceDropProtectionSelected(boolean selected);

    public abstract void setSearchParams(@NotNull String searchParams, String rateDetailMetaParams, String searchMetaParams);

    public abstract boolean shouldMarkKeyComponentsLoaded();

    public abstract boolean shouldShowChangeFlightPopup(int legNumber, ChangeFlightDialogFragment changeFlightDialog);

    public abstract void updateInsuranceCriteria(boolean isPdrpEnabled, FlightsInformationResponse.PlacementCard placementCard);

    public abstract void updateStepIndicatorJCIDOnBackPress();
}
