package com.expedia.bookingservicing.cancelBooking.flight.utils;

import com.expedia.bookingservicing.cancelBooking.flight.CancelExtensionsKt;
import com.expedia.bookingservicing.cancelBooking.flight.data.BookingServicingTripData;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.genericBooking.headsUp.BookingServicingStrategyData;
import com.expedia.bookingservicing.genericBooking.headsUp.GenericExtensionsKt;
import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.BookingServicingAcceptFlightInput;
import md0.BookingServicingCancelCriteriaInput;
import md0.BookingServicingCancelFlightInput;
import md0.BookingServicingFlightHeadsUpCriteriaInput;
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.EnumC47236cr;
import md0.EnumC51553xo;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputUtils.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aI\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\u000b\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a?\u0010\u000e\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0011\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0016\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\n*\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0007*\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\u0015*\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\r*\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"", "tripId", "tripItemId", "tripViewId", CancelUrlParams.airRecordLocatorParam, CancelUrlParams.cancelTypeParam, CancelUrlParams.obid, "Lmd0/so;", "buildCancelInput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmd0/so;", "Lmd0/bo;", "buildAcceptInput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmd0/bo;", "Lmd0/jr;", "buildHeadsUpInput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmd0/jr;", "Lmd0/mq;", "buildFlightCriteriaInput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmd0/mq;", CancelUrlParams.flow, CancelUrlParams.intent, "Lmd0/nt;", "buildStrategyHeadsUp", "(Ljava/lang/String;Ljava/lang/String;)Lmd0/nt;", "Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "toAcceptInputs", "(Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;)Lmd0/bo;", "toCancelInputs", "(Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;)Lmd0/so;", "toStrategyHeadsUp", "(Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;)Lmd0/nt;", "toHeadsUpInputs", "(Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;)Lmd0/jr;", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InputUtilsKt {
    @NotNull
    public static final BookingServicingAcceptFlightInput buildAcceptInput(String str, String str2, String str3, String str4, String str5) {
        String str6 = str4 == null ? "" : str4;
        String str7 = str == null ? "" : str;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new BookingServicingAcceptFlightInput(str6, companion.m146519c(str5), str7, companion.m146519c(str2), companion.m146519c(str3));
    }

    @NotNull
    public static final BookingServicingCancelCriteriaInput buildCancelInput(String str, String str2, String str3, String str4, String str5, String str6) {
        EnumC51553xo bookingServicingCancelType;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(str4 == null ? "" : str4);
        if (str5 == null || (bookingServicingCancelType = CancelExtensionsKt.toBookingServicingCancelType(str5)) == null) {
            bookingServicingCancelType = EnumC51553xo.f206230g;
        }
        return new BookingServicingCancelCriteriaInput(new BookingServicingCancelFlightInput(presentM146518b, bookingServicingCancelType, companion.m146519c(str6), str == null ? "" : str, companion.m146519c(str2), companion.m146519c(str3), null, 64, null));
    }

    @NotNull
    public static final BookingServicingFlightHeadsUpCriteriaInput buildFlightCriteriaInput(String str, String str2, String str3, String str4, String str5) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new BookingServicingFlightHeadsUpCriteriaInput(companion.m146519c(str4), companion.m146519c(str5), companion.m146519c(str), companion.m146519c(str2), companion.m146519c(str3));
    }

    @NotNull
    public static final BookingServicingHeadsUpCriteriaInput buildHeadsUpInput(String str, String str2, String str3, String str4, String str5) {
        return new BookingServicingHeadsUpCriteriaInput(AbstractC46506w0.INSTANCE.m146519c(buildFlightCriteriaInput(str2, str3, str4, str5, str)), null, 2, null);
    }

    @NotNull
    public static final BookingServicingStrategyInput buildStrategyHeadsUp(String str, String str2) {
        if (str == null) {
            str = "";
        }
        EnumC47236cr bookingServicingFlow = GenericExtensionsKt.toBookingServicingFlow(str);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (str2 == null) {
            str2 = "";
        }
        return new BookingServicingStrategyInput(bookingServicingFlow, companion.m146519c(GenericExtensionsKt.toBookingServicingIntent(str2)), null, 4, null);
    }

    @NotNull
    public static final BookingServicingAcceptFlightInput toAcceptInputs(BookingServicingInputs bookingServicingInputs) {
        BookingServicingTripData tripData;
        BookingServicingTripData tripData2;
        BookingServicingTripData tripData3;
        BookingServicingTripData tripData4;
        BookingServicingTripData tripData5;
        String obid = null;
        String tripId = (bookingServicingInputs == null || (tripData5 = bookingServicingInputs.getTripData()) == null) ? null : tripData5.getTripId();
        String tripItemId = (bookingServicingInputs == null || (tripData4 = bookingServicingInputs.getTripData()) == null) ? null : tripData4.getTripItemId();
        String tripViewId = (bookingServicingInputs == null || (tripData3 = bookingServicingInputs.getTripData()) == null) ? null : tripData3.getTripViewId();
        String airRecordLocator = (bookingServicingInputs == null || (tripData2 = bookingServicingInputs.getTripData()) == null) ? null : tripData2.getAirRecordLocator();
        if (bookingServicingInputs != null && (tripData = bookingServicingInputs.getTripData()) != null) {
            obid = tripData.getObid();
        }
        return buildAcceptInput(tripId, tripItemId, tripViewId, airRecordLocator, obid);
    }

    @NotNull
    public static final BookingServicingCancelCriteriaInput toCancelInputs(BookingServicingInputs bookingServicingInputs) {
        BookingServicingTripData tripData;
        BookingServicingTripData tripData2;
        BookingServicingTripData tripData3;
        BookingServicingTripData tripData4;
        BookingServicingTripData tripData5;
        BookingServicingTripData tripData6;
        String obid = null;
        String tripId = (bookingServicingInputs == null || (tripData6 = bookingServicingInputs.getTripData()) == null) ? null : tripData6.getTripId();
        String tripItemId = (bookingServicingInputs == null || (tripData5 = bookingServicingInputs.getTripData()) == null) ? null : tripData5.getTripItemId();
        String tripViewId = (bookingServicingInputs == null || (tripData4 = bookingServicingInputs.getTripData()) == null) ? null : tripData4.getTripViewId();
        String airRecordLocator = (bookingServicingInputs == null || (tripData3 = bookingServicingInputs.getTripData()) == null) ? null : tripData3.getAirRecordLocator();
        String cancelType = (bookingServicingInputs == null || (tripData2 = bookingServicingInputs.getTripData()) == null) ? null : tripData2.getCancelType();
        if (bookingServicingInputs != null && (tripData = bookingServicingInputs.getTripData()) != null) {
            obid = tripData.getObid();
        }
        return buildCancelInput(tripId, tripItemId, tripViewId, airRecordLocator, cancelType, obid);
    }

    @NotNull
    public static final BookingServicingHeadsUpCriteriaInput toHeadsUpInputs(BookingServicingInputs bookingServicingInputs) {
        BookingServicingTripData tripData;
        BookingServicingTripData tripData2;
        BookingServicingTripData tripData3;
        BookingServicingTripData tripData4;
        BookingServicingTripData tripData5;
        String airRecordLocator = null;
        String obid = (bookingServicingInputs == null || (tripData5 = bookingServicingInputs.getTripData()) == null) ? null : tripData5.getObid();
        String tripId = (bookingServicingInputs == null || (tripData4 = bookingServicingInputs.getTripData()) == null) ? null : tripData4.getTripId();
        String tripItemId = (bookingServicingInputs == null || (tripData3 = bookingServicingInputs.getTripData()) == null) ? null : tripData3.getTripItemId();
        String tripViewId = (bookingServicingInputs == null || (tripData2 = bookingServicingInputs.getTripData()) == null) ? null : tripData2.getTripViewId();
        if (bookingServicingInputs != null && (tripData = bookingServicingInputs.getTripData()) != null) {
            airRecordLocator = tripData.getAirRecordLocator();
        }
        return buildHeadsUpInput(obid, tripId, tripItemId, tripViewId, airRecordLocator);
    }

    @NotNull
    public static final BookingServicingStrategyInput toStrategyHeadsUp(BookingServicingInputs bookingServicingInputs) {
        BookingServicingTripData tripData;
        BookingServicingStrategyData strategyInput;
        BookingServicingTripData tripData2;
        BookingServicingStrategyData strategyInput2;
        String intent = null;
        String flow = (bookingServicingInputs == null || (tripData2 = bookingServicingInputs.getTripData()) == null || (strategyInput2 = tripData2.getStrategyInput()) == null) ? null : strategyInput2.getFlow();
        if (bookingServicingInputs != null && (tripData = bookingServicingInputs.getTripData()) != null && (strategyInput = tripData.getStrategyInput()) != null) {
            intent = strategyInput.getIntent();
        }
        return buildStrategyHeadsUp(flow, intent);
    }
}
