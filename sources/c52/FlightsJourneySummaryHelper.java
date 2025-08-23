package c52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e52.C24064h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySummaryHelper.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b!\u0010+R!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b)\u0010.R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b%\u00101R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u0012\u00104R#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\u00138\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b'\u00107¨\u00068"}, m122960d2 = {"Lc52/f;", "", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Le52/h;", "actionHandler", "", "Lc52/d;", "preloadedCache", "Lkotlin/Function0;", "", "errorCallback", "", "isFlightDetailsSheetEnabled", "Lkotlin/Function1;", "Lc52/b;", "onFlightDetailsLinkClick", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Le52/h;Ljava/util/List;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "getFlightsDetailComponentsCriteria", "()Lma/w0;", "b", "getFlightsDetailCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getShoppingContext", "d", "Le52/h;", "()Le52/h;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "g", "Z", "()Z", "h", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c52.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsJourneySummaryHelper {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final C24064h actionHandler;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<FlightsJourneySummaryHeadingData> preloadedCache;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorCallback;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isFlightDetailsSheetEnabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<FlightDetailsSheetData, Unit> onFlightDetailsLinkClick;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsJourneySummaryHelper(@NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, C24064h c24064h, List<FlightsJourneySummaryHeadingData> list, @NotNull Function0<Unit> errorCallback, boolean z14, @NotNull Function1<? super FlightDetailsSheetData, Unit> onFlightDetailsLinkClick) {
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(onFlightDetailsLinkClick, "onFlightDetailsLinkClick");
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.shoppingContext = shoppingContext;
        this.actionHandler = c24064h;
        this.preloadedCache = list;
        this.errorCallback = errorCallback;
        this.isFlightDetailsSheetEnabled = z14;
        this.onFlightDetailsLinkClick = onFlightDetailsLinkClick;
    }

    /* renamed from: a, reason: from getter */
    public final C24064h getActionHandler() {
        return this.actionHandler;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m31484b() {
        return this.errorCallback;
    }

    @NotNull
    /* renamed from: c */
    public final Function1<FlightDetailsSheetData, Unit> m31485c() {
        return this.onFlightDetailsLinkClick;
    }

    /* renamed from: d */
    public final List<FlightsJourneySummaryHeadingData> m31486d() {
        return this.preloadedCache;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySummaryHelper)) {
            return false;
        }
        FlightsJourneySummaryHelper flightsJourneySummaryHelper = (FlightsJourneySummaryHelper) other;
        return Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsJourneySummaryHelper.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsJourneySummaryHelper.flightsDetailCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsJourneySummaryHelper.shoppingContext) && Intrinsics.m123810e(this.actionHandler, flightsJourneySummaryHelper.actionHandler) && Intrinsics.m123810e(this.preloadedCache, flightsJourneySummaryHelper.preloadedCache) && Intrinsics.m123810e(this.errorCallback, flightsJourneySummaryHelper.errorCallback) && this.isFlightDetailsSheetEnabled == flightsJourneySummaryHelper.isFlightDetailsSheetEnabled && Intrinsics.m123810e(this.onFlightDetailsLinkClick, flightsJourneySummaryHelper.onFlightDetailsLinkClick);
    }

    public int hashCode() {
        int iHashCode = ((((this.flightsDetailComponentsCriteria.hashCode() * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31;
        C24064h c24064h = this.actionHandler;
        int iHashCode2 = (iHashCode + (c24064h == null ? 0 : c24064h.hashCode())) * 31;
        List<FlightsJourneySummaryHeadingData> list = this.preloadedCache;
        return ((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.errorCallback.hashCode()) * 31) + Boolean.hashCode(this.isFlightDetailsSheetEnabled)) * 31) + this.onFlightDetailsLinkClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySummaryHelper(flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", shoppingContext=" + this.shoppingContext + ", actionHandler=" + this.actionHandler + ", preloadedCache=" + this.preloadedCache + ", errorCallback=" + this.errorCallback + ", isFlightDetailsSheetEnabled=" + this.isFlightDetailsSheetEnabled + ", onFlightDetailsLinkClick=" + this.onFlightDetailsLinkClick + ")";
    }
}
