package com.expedia.flights.rateDetails.priceSummary.priceSummaryModal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;

/* compiled from: FlightPriceSummaryDTO.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b/\u00100J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eHÆ\u0003¢\u0006\u0004\b1\u0010,J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b2\u0010,J\u0012\u00103\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b5\u00106J°\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bHÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b9\u0010\"J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u001a\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010A\u001a\u0004\bB\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bD\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010E\u001a\u0004\bF\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bJ\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010K\u001a\u0004\bL\u0010*R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010M\u001a\u0004\bN\u0010,R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010O\u001a\u0004\bP\u0010.R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010Q\u001a\u0004\bR\u00100R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e8\u0006¢\u0006\f\n\u0004\b\u0016\u0010M\u001a\u0004\bS\u0010,R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0018\u0010M\u001a\u0004\bT\u0010,R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010U\u001a\u0004\bV\u00104R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010W\u001a\u0004\bX\u00106¨\u0006Y"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/FlightPriceSummaryDTO;", "", "Llq/hd$g;", "buttonAction", "", "title", "Llq/hd$a0;", "viewPriceSummary", "Llq/hd$r;", "pricePresentation", "Llq/hd$j;", "dismiss", "Llq/hd$y;", "tripTotalDetails", "", "Llq/hd$p;", "flightsAncillaryAlertDialogList", "Llq/hd$u;", "signInMessagingCard", "Llq/hd$d;", "bannerMessage", "Llq/hd$f;", "breakdown", "Llq/hd$w;", "totals", "Llq/hd$z;", "priceDisplay", "Llq/hd$q;", "onFlightsLoadedPriceSummary", "<init>", "(Llq/hd$g;Ljava/lang/String;Llq/hd$a0;Llq/hd$r;Llq/hd$j;Llq/hd$y;Ljava/util/List;Llq/hd$u;Llq/hd$d;Ljava/util/List;Ljava/util/List;Llq/hd$z;Llq/hd$q;)V", "component1", "()Llq/hd$g;", "component2", "()Ljava/lang/String;", "component3", "()Llq/hd$a0;", "component4", "()Llq/hd$r;", "component5", "()Llq/hd$j;", "component6", "()Llq/hd$y;", "component7", "()Ljava/util/List;", "component8", "()Llq/hd$u;", "component9", "()Llq/hd$d;", "component10", "component11", "component12", "()Llq/hd$z;", "component13", "()Llq/hd$q;", "copy", "(Llq/hd$g;Ljava/lang/String;Llq/hd$a0;Llq/hd$r;Llq/hd$j;Llq/hd$y;Ljava/util/List;Llq/hd$u;Llq/hd$d;Ljava/util/List;Ljava/util/List;Llq/hd$z;Llq/hd$q;)Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/FlightPriceSummaryDTO;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Llq/hd$g;", "getButtonAction", "Ljava/lang/String;", "getTitle", "Llq/hd$a0;", "getViewPriceSummary", "Llq/hd$r;", "getPricePresentation", "Llq/hd$j;", "getDismiss", "Llq/hd$y;", "getTripTotalDetails", "Ljava/util/List;", "getFlightsAncillaryAlertDialogList", "Llq/hd$u;", "getSignInMessagingCard", "Llq/hd$d;", "getBannerMessage", "getBreakdown", "getTotals", "Llq/hd$z;", "getPriceDisplay", "Llq/hd$q;", "getOnFlightsLoadedPriceSummary", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightPriceSummaryDTO {
    public static final int $stable = 8;
    private final FlightsPriceSummary.BannerMessage bannerMessage;

    @NotNull
    private final List<FlightsPriceSummary.Breakdown> breakdown;

    @NotNull
    private final FlightsPriceSummary.ButtonAction buttonAction;

    @NotNull
    private final FlightsPriceSummary.Dismiss dismiss;
    private final List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> flightsAncillaryAlertDialogList;

    @NotNull
    private final FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary;
    private final FlightsPriceSummary.TripTotalPriceDisplay priceDisplay;
    private final FlightsPriceSummary.PricePresentation pricePresentation;
    private final FlightsPriceSummary.SignInMessagingCard signInMessagingCard;

    @NotNull
    private final String title;
    private final List<FlightsPriceSummary.Total> totals;

    @NotNull
    private final FlightsPriceSummary.TripTotalDetails tripTotalDetails;

    @NotNull
    private final FlightsPriceSummary.ViewPriceSummary viewPriceSummary;

    public FlightPriceSummaryDTO(@NotNull FlightsPriceSummary.ButtonAction buttonAction, @NotNull String title, @NotNull FlightsPriceSummary.ViewPriceSummary viewPriceSummary, FlightsPriceSummary.PricePresentation pricePresentation, @NotNull FlightsPriceSummary.Dismiss dismiss, @NotNull FlightsPriceSummary.TripTotalDetails tripTotalDetails, List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> list, FlightsPriceSummary.SignInMessagingCard signInMessagingCard, FlightsPriceSummary.BannerMessage bannerMessage, @NotNull List<FlightsPriceSummary.Breakdown> breakdown, List<FlightsPriceSummary.Total> list2, FlightsPriceSummary.TripTotalPriceDisplay tripTotalPriceDisplay, @NotNull FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewPriceSummary, "viewPriceSummary");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(tripTotalDetails, "tripTotalDetails");
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        Intrinsics.checkNotNullParameter(onFlightsLoadedPriceSummary, "onFlightsLoadedPriceSummary");
        this.buttonAction = buttonAction;
        this.title = title;
        this.viewPriceSummary = viewPriceSummary;
        this.pricePresentation = pricePresentation;
        this.dismiss = dismiss;
        this.tripTotalDetails = tripTotalDetails;
        this.flightsAncillaryAlertDialogList = list;
        this.signInMessagingCard = signInMessagingCard;
        this.bannerMessage = bannerMessage;
        this.breakdown = breakdown;
        this.totals = list2;
        this.priceDisplay = tripTotalPriceDisplay;
        this.onFlightsLoadedPriceSummary = onFlightsLoadedPriceSummary;
    }

    public static /* synthetic */ FlightPriceSummaryDTO copy$default(FlightPriceSummaryDTO flightPriceSummaryDTO, FlightsPriceSummary.ButtonAction buttonAction, String str, FlightsPriceSummary.ViewPriceSummary viewPriceSummary, FlightsPriceSummary.PricePresentation pricePresentation, FlightsPriceSummary.Dismiss dismiss, FlightsPriceSummary.TripTotalDetails tripTotalDetails, List list, FlightsPriceSummary.SignInMessagingCard signInMessagingCard, FlightsPriceSummary.BannerMessage bannerMessage, List list2, List list3, FlightsPriceSummary.TripTotalPriceDisplay tripTotalPriceDisplay, FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            buttonAction = flightPriceSummaryDTO.buttonAction;
        }
        return flightPriceSummaryDTO.copy(buttonAction, (i14 & 2) != 0 ? flightPriceSummaryDTO.title : str, (i14 & 4) != 0 ? flightPriceSummaryDTO.viewPriceSummary : viewPriceSummary, (i14 & 8) != 0 ? flightPriceSummaryDTO.pricePresentation : pricePresentation, (i14 & 16) != 0 ? flightPriceSummaryDTO.dismiss : dismiss, (i14 & 32) != 0 ? flightPriceSummaryDTO.tripTotalDetails : tripTotalDetails, (i14 & 64) != 0 ? flightPriceSummaryDTO.flightsAncillaryAlertDialogList : list, (i14 & 128) != 0 ? flightPriceSummaryDTO.signInMessagingCard : signInMessagingCard, (i14 & 256) != 0 ? flightPriceSummaryDTO.bannerMessage : bannerMessage, (i14 & 512) != 0 ? flightPriceSummaryDTO.breakdown : list2, (i14 & 1024) != 0 ? flightPriceSummaryDTO.totals : list3, (i14 & 2048) != 0 ? flightPriceSummaryDTO.priceDisplay : tripTotalPriceDisplay, (i14 & 4096) != 0 ? flightPriceSummaryDTO.onFlightsLoadedPriceSummary : onFlightsLoadedPriceSummary);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightsPriceSummary.ButtonAction getButtonAction() {
        return this.buttonAction;
    }

    @NotNull
    public final List<FlightsPriceSummary.Breakdown> component10() {
        return this.breakdown;
    }

    public final List<FlightsPriceSummary.Total> component11() {
        return this.totals;
    }

    /* renamed from: component12, reason: from getter */
    public final FlightsPriceSummary.TripTotalPriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final FlightsPriceSummary.OnFlightsLoadedPriceSummary getOnFlightsLoadedPriceSummary() {
        return this.onFlightsLoadedPriceSummary;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final FlightsPriceSummary.ViewPriceSummary getViewPriceSummary() {
        return this.viewPriceSummary;
    }

    /* renamed from: component4, reason: from getter */
    public final FlightsPriceSummary.PricePresentation getPricePresentation() {
        return this.pricePresentation;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final FlightsPriceSummary.Dismiss getDismiss() {
        return this.dismiss;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final FlightsPriceSummary.TripTotalDetails getTripTotalDetails() {
        return this.tripTotalDetails;
    }

    public final List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> component7() {
        return this.flightsAncillaryAlertDialogList;
    }

    /* renamed from: component8, reason: from getter */
    public final FlightsPriceSummary.SignInMessagingCard getSignInMessagingCard() {
        return this.signInMessagingCard;
    }

    /* renamed from: component9, reason: from getter */
    public final FlightsPriceSummary.BannerMessage getBannerMessage() {
        return this.bannerMessage;
    }

    @NotNull
    public final FlightPriceSummaryDTO copy(@NotNull FlightsPriceSummary.ButtonAction buttonAction, @NotNull String title, @NotNull FlightsPriceSummary.ViewPriceSummary viewPriceSummary, FlightsPriceSummary.PricePresentation pricePresentation, @NotNull FlightsPriceSummary.Dismiss dismiss, @NotNull FlightsPriceSummary.TripTotalDetails tripTotalDetails, List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> flightsAncillaryAlertDialogList, FlightsPriceSummary.SignInMessagingCard signInMessagingCard, FlightsPriceSummary.BannerMessage bannerMessage, @NotNull List<FlightsPriceSummary.Breakdown> breakdown, List<FlightsPriceSummary.Total> totals, FlightsPriceSummary.TripTotalPriceDisplay priceDisplay, @NotNull FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewPriceSummary, "viewPriceSummary");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(tripTotalDetails, "tripTotalDetails");
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        Intrinsics.checkNotNullParameter(onFlightsLoadedPriceSummary, "onFlightsLoadedPriceSummary");
        return new FlightPriceSummaryDTO(buttonAction, title, viewPriceSummary, pricePresentation, dismiss, tripTotalDetails, flightsAncillaryAlertDialogList, signInMessagingCard, bannerMessage, breakdown, totals, priceDisplay, onFlightsLoadedPriceSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightPriceSummaryDTO)) {
            return false;
        }
        FlightPriceSummaryDTO flightPriceSummaryDTO = (FlightPriceSummaryDTO) other;
        return Intrinsics.m123810e(this.buttonAction, flightPriceSummaryDTO.buttonAction) && Intrinsics.m123810e(this.title, flightPriceSummaryDTO.title) && Intrinsics.m123810e(this.viewPriceSummary, flightPriceSummaryDTO.viewPriceSummary) && Intrinsics.m123810e(this.pricePresentation, flightPriceSummaryDTO.pricePresentation) && Intrinsics.m123810e(this.dismiss, flightPriceSummaryDTO.dismiss) && Intrinsics.m123810e(this.tripTotalDetails, flightPriceSummaryDTO.tripTotalDetails) && Intrinsics.m123810e(this.flightsAncillaryAlertDialogList, flightPriceSummaryDTO.flightsAncillaryAlertDialogList) && Intrinsics.m123810e(this.signInMessagingCard, flightPriceSummaryDTO.signInMessagingCard) && Intrinsics.m123810e(this.bannerMessage, flightPriceSummaryDTO.bannerMessage) && Intrinsics.m123810e(this.breakdown, flightPriceSummaryDTO.breakdown) && Intrinsics.m123810e(this.totals, flightPriceSummaryDTO.totals) && Intrinsics.m123810e(this.priceDisplay, flightPriceSummaryDTO.priceDisplay) && Intrinsics.m123810e(this.onFlightsLoadedPriceSummary, flightPriceSummaryDTO.onFlightsLoadedPriceSummary);
    }

    public final FlightsPriceSummary.BannerMessage getBannerMessage() {
        return this.bannerMessage;
    }

    @NotNull
    public final List<FlightsPriceSummary.Breakdown> getBreakdown() {
        return this.breakdown;
    }

    @NotNull
    public final FlightsPriceSummary.ButtonAction getButtonAction() {
        return this.buttonAction;
    }

    @NotNull
    public final FlightsPriceSummary.Dismiss getDismiss() {
        return this.dismiss;
    }

    public final List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> getFlightsAncillaryAlertDialogList() {
        return this.flightsAncillaryAlertDialogList;
    }

    @NotNull
    public final FlightsPriceSummary.OnFlightsLoadedPriceSummary getOnFlightsLoadedPriceSummary() {
        return this.onFlightsLoadedPriceSummary;
    }

    public final FlightsPriceSummary.TripTotalPriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    public final FlightsPriceSummary.PricePresentation getPricePresentation() {
        return this.pricePresentation;
    }

    public final FlightsPriceSummary.SignInMessagingCard getSignInMessagingCard() {
        return this.signInMessagingCard;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final List<FlightsPriceSummary.Total> getTotals() {
        return this.totals;
    }

    @NotNull
    public final FlightsPriceSummary.TripTotalDetails getTripTotalDetails() {
        return this.tripTotalDetails;
    }

    @NotNull
    public final FlightsPriceSummary.ViewPriceSummary getViewPriceSummary() {
        return this.viewPriceSummary;
    }

    public int hashCode() {
        int iHashCode = ((((this.buttonAction.hashCode() * 31) + this.title.hashCode()) * 31) + this.viewPriceSummary.hashCode()) * 31;
        FlightsPriceSummary.PricePresentation pricePresentation = this.pricePresentation;
        int iHashCode2 = (((((iHashCode + (pricePresentation == null ? 0 : pricePresentation.hashCode())) * 31) + this.dismiss.hashCode()) * 31) + this.tripTotalDetails.hashCode()) * 31;
        List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> list = this.flightsAncillaryAlertDialogList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        FlightsPriceSummary.SignInMessagingCard signInMessagingCard = this.signInMessagingCard;
        int iHashCode4 = (iHashCode3 + (signInMessagingCard == null ? 0 : signInMessagingCard.hashCode())) * 31;
        FlightsPriceSummary.BannerMessage bannerMessage = this.bannerMessage;
        int iHashCode5 = (((iHashCode4 + (bannerMessage == null ? 0 : bannerMessage.hashCode())) * 31) + this.breakdown.hashCode()) * 31;
        List<FlightsPriceSummary.Total> list2 = this.totals;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        FlightsPriceSummary.TripTotalPriceDisplay tripTotalPriceDisplay = this.priceDisplay;
        return ((iHashCode6 + (tripTotalPriceDisplay != null ? tripTotalPriceDisplay.hashCode() : 0)) * 31) + this.onFlightsLoadedPriceSummary.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightPriceSummaryDTO(buttonAction=" + this.buttonAction + ", title=" + this.title + ", viewPriceSummary=" + this.viewPriceSummary + ", pricePresentation=" + this.pricePresentation + ", dismiss=" + this.dismiss + ", tripTotalDetails=" + this.tripTotalDetails + ", flightsAncillaryAlertDialogList=" + this.flightsAncillaryAlertDialogList + ", signInMessagingCard=" + this.signInMessagingCard + ", bannerMessage=" + this.bannerMessage + ", breakdown=" + this.breakdown + ", totals=" + this.totals + ", priceDisplay=" + this.priceDisplay + ", onFlightsLoadedPriceSummary=" + this.onFlightsLoadedPriceSummary + ")";
    }
}
