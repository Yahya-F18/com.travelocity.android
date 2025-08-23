package hm1;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.BookingChangeFlightInput;
import md0.BookingServicingChangeCriteriaInput;
import md0.BookingServicingChangeSelectionInput;
import md0.DateInput;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.PrimaryFlightCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import md0.t11;
import md0.ud1;
import ml1.C52494l;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import re.BookingChangeFlightInputType;
import re.FlightSearchCriteriaInputType;
import re.FlightsSearchPreferencesInputType;
import re.PrimaryFlightCriteriaInputType;

/* compiled from: BookingServicingInputsHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lhm1/c;", "Lhm1/b;", "", "url", "Lre/y;", "bookingChangeFlightInputType", "<init>", "(Ljava/lang/String;Lre/y;)V", "", "Lml1/l;", "selectedCheckboxes", "Lmd0/uy0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Lmd0/uy0;", "Lmd0/t11;", "cabinClass", "Lmd0/v91;", "k", "(Lmd0/t11;)Lmd0/v91;", "flightSearchCriteriaInput", "Lmd0/np;", "bookingServicingChangeSelectionInputs", "Lmd0/dp;", "d", "(Lmd0/uy0;Ljava/util/List;)Lmd0/dp;", "b", "(Ljava/util/List;)Ljava/util/List;", "n", "(Lmd0/uy0;Ljava/util/List;)Lmd0/uy0;", "", "leg", "Lmd0/j51;", "i", "(I)Lmd0/j51;", "input", "h", "(Lmd0/j51;)Lmd0/j51;", "Lre/mv;", "Lhm1/c$a;", "m", "(Lre/mv;)Lhm1/c$a;", "j", "()Lhm1/c$a;", "", "l", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hm1.c */
/* loaded from: classes18.dex */
public final class C32391c extends AbstractC32390b {

    /* compiled from: BookingServicingInputsHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lhm1/c$a;", "", "Lmd0/j51;", "departJourney", "returnJourney", "Lmd0/t11;", "cabinClass", "", "Lmd0/dp3;", "travelers", "<init>", "(Lmd0/j51;Lmd0/j51;Lmd0/t11;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/j51;", "b", "()Lmd0/j51;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/t11;", "()Lmd0/t11;", "d", "Ljava/util/List;", "()Ljava/util/List;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm1.c$a, reason: from toString */
    public static final /* data */ class CriteriaData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyCriteriaInput departJourney;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsJourneyCriteriaInput returnJourney;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final t11 cabinClass;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TravelerDetailsInput> travelers;

        public CriteriaData(@NotNull FlightsJourneyCriteriaInput departJourney, FlightsJourneyCriteriaInput flightsJourneyCriteriaInput, @NotNull t11 cabinClass, @NotNull List<TravelerDetailsInput> travelers) {
            Intrinsics.checkNotNullParameter(departJourney, "departJourney");
            Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            this.departJourney = departJourney;
            this.returnJourney = flightsJourneyCriteriaInput;
            this.cabinClass = cabinClass;
            this.travelers = travelers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final t11 getCabinClass() {
            return this.cabinClass;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightsJourneyCriteriaInput getDepartJourney() {
            return this.departJourney;
        }

        /* renamed from: c, reason: from getter */
        public final FlightsJourneyCriteriaInput getReturnJourney() {
            return this.returnJourney;
        }

        @NotNull
        /* renamed from: d */
        public final List<TravelerDetailsInput> m95934d() {
            return this.travelers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CriteriaData)) {
                return false;
            }
            CriteriaData criteriaData = (CriteriaData) other;
            return Intrinsics.m123810e(this.departJourney, criteriaData.departJourney) && Intrinsics.m123810e(this.returnJourney, criteriaData.returnJourney) && this.cabinClass == criteriaData.cabinClass && Intrinsics.m123810e(this.travelers, criteriaData.travelers);
        }

        public int hashCode() {
            int iHashCode = this.departJourney.hashCode() * 31;
            FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = this.returnJourney;
            return ((((iHashCode + (flightsJourneyCriteriaInput == null ? 0 : flightsJourneyCriteriaInput.hashCode())) * 31) + this.cabinClass.hashCode()) * 31) + this.travelers.hashCode();
        }

        @NotNull
        public String toString() {
            return "CriteriaData(departJourney=" + this.departJourney + ", returnJourney=" + this.returnJourney + ", cabinClass=" + this.cabinClass + ", travelers=" + this.travelers + ")";
        }
    }

    public C32391c(String str, BookingChangeFlightInputType bookingChangeFlightInputType) {
        super(str, bookingChangeFlightInputType);
    }

    @Override // hm1.AbstractC32390b
    @NotNull
    /* renamed from: b */
    public List<BookingServicingChangeSelectionInput> mo95918b(@NotNull List<C52494l> selectedCheckboxes) {
        Intrinsics.checkNotNullParameter(selectedCheckboxes, "selectedCheckboxes");
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectedCheckboxes) {
            if (((C52494l) obj).getState() == EnumC78664a.On) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C32389a.m95911e((C52494l) it.next()));
        }
        return arrayList2;
    }

    @Override // hm1.AbstractC32390b
    /* renamed from: c */
    public FlightSearchCriteriaInput mo95919c(@NotNull List<C52494l> selectedCheckboxes) {
        CriteriaData criteriaDataM95926j;
        BookingChangeFlightInputType.FlightSearchCriteria flightSearchCriteria;
        Intrinsics.checkNotNullParameter(selectedCheckboxes, "selectedCheckboxes");
        BookingChangeFlightInputType bookingChangeFlightInputType = getBookingChangeFlightInputType();
        FlightSearchCriteriaInputType flightSearchCriteriaInputType = (bookingChangeFlightInputType == null || (flightSearchCriteria = bookingChangeFlightInputType.getFlightSearchCriteria()) == null) ? null : flightSearchCriteria.getFlightSearchCriteriaInputType();
        if (flightSearchCriteriaInputType != null) {
            criteriaDataM95926j = m95929m(flightSearchCriteriaInputType);
            if (criteriaDataM95926j == null) {
                return null;
            }
        } else {
            criteriaDataM95926j = m95926j();
            if (criteriaDataM95926j == null) {
                return null;
            }
        }
        List<FlightsJourneyCriteriaInput> listM95915i = C32389a.m95915i(selectedCheckboxes, criteriaDataM95926j.getDepartJourney(), criteriaDataM95926j.getReturnJourney());
        return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(listM95915i, AbstractC46506w0.INSTANCE.m146519c(m95927k(criteriaDataM95926j.getCabinClass())), criteriaDataM95926j.m95934d(), C32389a.m95916j(listM95915i)), null, 2, null);
    }

    @Override // hm1.AbstractC32390b
    @NotNull
    /* renamed from: d */
    public BookingServicingChangeCriteriaInput mo95920d(FlightSearchCriteriaInput flightSearchCriteriaInput, @NotNull List<BookingServicingChangeSelectionInput> bookingServicingChangeSelectionInputs) {
        BookingChangeFlightInput bookingChangeFlightInput;
        Intrinsics.checkNotNullParameter(bookingServicingChangeSelectionInputs, "bookingServicingChangeSelectionInputs");
        FlightSearchCriteriaInput flightSearchCriteriaInputM95930n = m95930n(flightSearchCriteriaInput, bookingServicingChangeSelectionInputs);
        BookingChangeFlightInputType bookingChangeFlightInputType = getBookingChangeFlightInputType();
        if (bookingChangeFlightInputType == null || (bookingChangeFlightInput = C32389a.m95910d(bookingChangeFlightInputType, flightSearchCriteriaInputM95930n, bookingServicingChangeSelectionInputs)) == null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(getQueryParams().getValue(CancelUrlParams.airRecordLocatorParam));
            String value = getQueryParams().getValue("tripId");
            if (value == null) {
                value = "";
            }
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(getQueryParams().getValue("tripItemId"));
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(getQueryParams().getValue("tripViewId"));
            bookingChangeFlightInput = new BookingChangeFlightInput(abstractC46506w0M146519c, null, null, companion.m146519c(flightSearchCriteriaInputM95930n), null, companion.m146519c(bookingServicingChangeSelectionInputs), value, abstractC46506w0M146519c2, abstractC46506w0M146519c3, 22, null);
        }
        return new BookingServicingChangeCriteriaInput(AbstractC46506w0.INSTANCE.m146519c(bookingChangeFlightInput));
    }

    /* renamed from: h */
    public final FlightsJourneyCriteriaInput m95924h(FlightsJourneyCriteriaInput input) {
        return new FlightsJourneyCriteriaInput(null, input.getDepartureDate(), input.getDestination(), null, null, input.getOrigin(), null, 89, null);
    }

    /* renamed from: i */
    public final FlightsJourneyCriteriaInput m95925i(int leg) {
        BookingChangeFlightInputType.FlightSearchCriteria flightSearchCriteria;
        FlightSearchCriteriaInputType flightSearchCriteriaInputType;
        BookingChangeFlightInputType bookingChangeFlightInputType = getBookingChangeFlightInputType();
        PrimaryFlightCriteriaInputType primaryFlightCriteriaInputTypeM95909c = (bookingChangeFlightInputType == null || (flightSearchCriteria = bookingChangeFlightInputType.getFlightSearchCriteria()) == null || (flightSearchCriteriaInputType = flightSearchCriteria.getFlightSearchCriteriaInputType()) == null) ? null : C32389a.m95909c(flightSearchCriteriaInputType);
        if (primaryFlightCriteriaInputTypeM95909c != null) {
            PrimaryFlightCriteriaInputType.JourneyCriteria journeyCriteria = (PrimaryFlightCriteriaInputType.JourneyCriteria) CollectionsKt.m123365x0(primaryFlightCriteriaInputTypeM95909c.m199478a(), leg);
            if (journeyCriteria != null) {
                return C32389a.m95914h(journeyCriteria);
            }
            return null;
        }
        LocalDate localDate = LocalDate.parse(getQueryParams().getValue("departure"));
        LocalDate localDate2 = LocalDate.parse(getQueryParams().getValue("return"));
        if (leg == 0) {
            Intrinsics.m123812g(localDate);
            DateInput dateInputM95913g = C32389a.m95913g(localDate);
            String value = getQueryParams().getValue("origin");
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String value2 = getQueryParams().getValue("destination");
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return new FlightsJourneyCriteriaInput(null, dateInputM95913g, value2, null, null, value, null, 89, null);
        }
        Intrinsics.m123812g(localDate2);
        DateInput dateInputM95913g2 = C32389a.m95913g(localDate2);
        String value3 = getQueryParams().getValue("destination");
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        String value4 = getQueryParams().getValue("origin");
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        return new FlightsJourneyCriteriaInput(null, dateInputM95913g2, value4, null, null, value3, null, 89, null);
    }

    /* renamed from: j */
    public final CriteriaData m95926j() {
        String value = getQueryParams().getValue("departure");
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = null;
        if (value == null || value.length() == 0) {
            return null;
        }
        LocalDate localDate = LocalDate.parse(value);
        String value2 = getQueryParams().getValue("return");
        String value3 = getQueryParams().getValue("origin");
        String value4 = getQueryParams().getValue("destination");
        String value5 = getQueryParams().getValue(AppsFlyerConstants.TRAVELER_COUNT);
        int i14 = value5 != null ? Integer.parseInt(value5) : 1;
        String value6 = getQueryParams().getValue("cabinClass");
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(new TravelerDetailsInput(null, fp3.f191230g, 1, null));
        }
        Intrinsics.m123812g(localDate);
        DateInput dateInputM95913g = C32389a.m95913g(localDate);
        Intrinsics.m123812g(value4);
        Intrinsics.m123812g(value3);
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput2 = new FlightsJourneyCriteriaInput(null, dateInputM95913g, value4, null, null, value3, null, 89, null);
        if (value2 != null && value2.length() != 0) {
            LocalDate localDate2 = LocalDate.parse(value2);
            Intrinsics.m123812g(localDate2);
            flightsJourneyCriteriaInput = new FlightsJourneyCriteriaInput(null, C32389a.m95913g(localDate2), value3, null, null, value4, null, 89, null);
        }
        return new CriteriaData(flightsJourneyCriteriaInput2, flightsJourneyCriteriaInput, C32389a.m95907a(value6), arrayList);
    }

    @NotNull
    /* renamed from: k */
    public FlightsSearchPreferencesInput m95927k(@NotNull t11 cabinClass) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        return new FlightsSearchPreferencesInput(null, null, cabinClass, 3, null);
    }

    /* renamed from: l */
    public final boolean m95928l() {
        BookingChangeFlightInputType.FlightSearchCriteria flightSearchCriteria;
        BookingChangeFlightInputType bookingChangeFlightInputType = getBookingChangeFlightInputType();
        FlightSearchCriteriaInputType flightSearchCriteriaInputType = (bookingChangeFlightInputType == null || (flightSearchCriteria = bookingChangeFlightInputType.getFlightSearchCriteria()) == null) ? null : flightSearchCriteria.getFlightSearchCriteriaInputType();
        if (flightSearchCriteriaInputType != null) {
            CriteriaData criteriaDataM95929m = m95929m(flightSearchCriteriaInputType);
            if ((criteriaDataM95929m != null ? criteriaDataM95929m.getReturnJourney() : null) == null) {
                return true;
            }
        }
        if (getUrl() == null) {
            return false;
        }
        String value = getQueryParams().getValue("return");
        return value == null || value.length() == 0;
    }

    /* renamed from: m */
    public final CriteriaData m95929m(FlightSearchCriteriaInputType flightSearchCriteriaInputType) {
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInputM95914h;
        FlightsSearchPreferencesInputType flightsSearchPreferencesInputType;
        PrimaryFlightCriteriaInputType primaryFlightCriteriaInputTypeM95909c = C32389a.m95909c(flightSearchCriteriaInputType);
        PrimaryFlightCriteriaInputType.SearchPreferences searchPreferences = primaryFlightCriteriaInputTypeM95909c.getSearchPreferences();
        t11 cabinClass = (searchPreferences == null || (flightsSearchPreferencesInputType = searchPreferences.getFlightsSearchPreferencesInputType()) == null) ? null : flightsSearchPreferencesInputType.getCabinClass();
        PrimaryFlightCriteriaInputType.JourneyCriteria journeyCriteria = (PrimaryFlightCriteriaInputType.JourneyCriteria) CollectionsKt.m123365x0(primaryFlightCriteriaInputTypeM95909c.m199478a(), 0);
        if (journeyCriteria == null || (flightsJourneyCriteriaInputM95914h = C32389a.m95914h(journeyCriteria)) == null) {
            return null;
        }
        PrimaryFlightCriteriaInputType.JourneyCriteria journeyCriteria2 = (PrimaryFlightCriteriaInputType.JourneyCriteria) CollectionsKt.m123365x0(primaryFlightCriteriaInputTypeM95909c.m199478a(), 1);
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInputM95914h2 = journeyCriteria2 != null ? C32389a.m95914h(journeyCriteria2) : null;
        if (cabinClass == null) {
            cabinClass = t11.f201226i;
        }
        List<PrimaryFlightCriteriaInputType.Traveler> listM199480c = primaryFlightCriteriaInputTypeM95909c.m199480c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM199480c, 10));
        for (PrimaryFlightCriteriaInputType.Traveler traveler : listM199480c) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(traveler.getAge()), traveler.getType()));
        }
        return new CriteriaData(flightsJourneyCriteriaInputM95914h, flightsJourneyCriteriaInputM95914h2, cabinClass, arrayList);
    }

    /* renamed from: n */
    public final FlightSearchCriteriaInput m95930n(FlightSearchCriteriaInput flightSearchCriteriaInput, List<BookingServicingChangeSelectionInput> bookingServicingChangeSelectionInputs) {
        if (flightSearchCriteriaInput != null && !m95928l()) {
            if (bookingServicingChangeSelectionInputs.size() == 1) {
                FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = flightSearchCriteriaInput.getPrimary().m149097a().get(0);
                String str = (String) CollectionsKt.m123365x0(StringsKt.m130298S0(bookingServicingChangeSelectionInputs.get(0).getValue(), new char[]{'/'}, false, 0, 6, null), 2);
                int i14 = str != null ? Integer.parseInt(str) : -1;
                List<FlightsJourneyCriteriaInput> listM149097a = i14 != 0 ? i14 != 1 ? flightSearchCriteriaInput.getPrimary().m149097a() : C41063f.m123532s(m95924h(flightsJourneyCriteriaInput), m95925i(0)) : C41063f.m123532s(m95924h(flightsJourneyCriteriaInput), m95925i(1));
                return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(listM149097a, flightSearchCriteriaInput.getPrimary().m149098b(), flightSearchCriteriaInput.getPrimary().m149099c(), C32389a.m95916j(listM149097a)), null, 2, null);
            }
            if (bookingServicingChangeSelectionInputs.size() == 2 && flightSearchCriteriaInput.getPrimary().m149097a().size() == 1) {
                FlightsJourneyCriteriaInput flightsJourneyCriteriaInput2 = flightSearchCriteriaInput.getPrimary().m149097a().get(0);
                FlightsJourneyCriteriaInput flightsJourneyCriteriaInput3 = new FlightsJourneyCriteriaInput(flightsJourneyCriteriaInput2.m151980a(), flightsJourneyCriteriaInput2.getDepartureDate(), flightsJourneyCriteriaInput2.getDestination(), null, null, flightsJourneyCriteriaInput2.getOrigin(), null, 88, null);
                DateInput dateInputM146515a = flightsJourneyCriteriaInput2.m151980a().m146515a();
                Intrinsics.m123812g(dateInputM146515a);
                return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(C41063f.m123530q(flightsJourneyCriteriaInput3, new FlightsJourneyCriteriaInput(null, dateInputM146515a, flightsJourneyCriteriaInput2.getOrigin(), null, null, flightsJourneyCriteriaInput2.getDestination(), null, 89, null)), flightSearchCriteriaInput.getPrimary().m149098b(), flightSearchCriteriaInput.getPrimary().m149099c(), ud1.f202151i), null, 2, null);
            }
        }
        return flightSearchCriteriaInput;
    }
}
