package com.expedia.bookingservicing.common.util;

import bg3.ReshopStrategyData;
import bg3.ReshopTripData;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookingservicing.cancelBooking.flight.data.BookingServicingTripData;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.genericBooking.headsUp.BookingServicingStrategyData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingChangeCriteriaInput;
import org.jetbrains.annotations.NotNull;
import re.BookingChangeFlightInputType;
import xf3.AbstractC82677d;
import xf3.C82680g;
import xf3.ReshopAnalytics;
import xf3.ReshopInputs;

/* compiled from: actionMapper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0019\u001a\u00020\u0018*\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lxf3/d;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "toBookingServicingAction", "(Lxf3/d;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "Lxf3/e;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAnalytics;", "toBookingServicingAnalytics", "(Lxf3/e;)Lcom/expedia/bookingservicing/common/action/BookingServicingAnalytics;", "", "toBookingServicingAnalyticsList", "(Ljava/util/List;)Ljava/util/List;", "Lxf3/g;", "Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "toBookingServicingSearchInputs", "(Lxf3/g;)Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "Lxf3/f;", "Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "toBookingServicingInputs", "(Lxf3/f;)Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "Lbg3/c;", "Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;", "toBookingServicingTripData", "(Lbg3/c;)Lcom/expedia/bookingservicing/cancelBooking/flight/data/BookingServicingTripData;", "Lbg3/b;", "Lcom/expedia/bookingservicing/genericBooking/headsUp/BookingServicingStrategyData;", "toBookingServicingStrategyInput", "(Lbg3/b;)Lcom/expedia/bookingservicing/genericBooking/headsUp/BookingServicingStrategyData;", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ActionMapperKt {
    @NotNull
    public static final BookingServicingAction toBookingServicingAction(@NotNull AbstractC82677d abstractC82677d) {
        Intrinsics.checkNotNullParameter(abstractC82677d, "<this>");
        if (abstractC82677d instanceof AbstractC82677d.DeepLinkAction) {
            AbstractC82677d.DeepLinkAction deepLinkAction = (AbstractC82677d.DeepLinkAction) abstractC82677d;
            List<ReshopAnalytics> listMo261154a = deepLinkAction.mo261154a();
            return new BookingServicingAction.DeepLinkAction(listMo261154a != null ? toBookingServicingAnalyticsList(listMo261154a) : null, deepLinkAction.getDeeplinkUrl());
        }
        if (abstractC82677d instanceof AbstractC82677d.NavigateAction) {
            AbstractC82677d.NavigateAction navigateAction = (AbstractC82677d.NavigateAction) abstractC82677d;
            String view = navigateAction.getView();
            ReshopInputs inputs = navigateAction.getInputs();
            BookingServicingInputs bookingServicingInputs = inputs != null ? toBookingServicingInputs(inputs) : null;
            ReshopTripData tripData = navigateAction.getTripData();
            BookingServicingTripData bookingServicingTripData = tripData != null ? toBookingServicingTripData(tripData) : null;
            List<ReshopAnalytics> listMo261154a2 = navigateAction.mo261154a();
            return new BookingServicingAction.NavigateAction(view, bookingServicingInputs, bookingServicingTripData, listMo261154a2 != null ? toBookingServicingAnalyticsList(listMo261154a2) : null);
        }
        if (abstractC82677d instanceof AbstractC82677d.LinkAction) {
            AbstractC82677d.LinkAction linkAction = (AbstractC82677d.LinkAction) abstractC82677d;
            SDUIUri uri = linkAction.getUri();
            List<ReshopAnalytics> listMo261154a3 = linkAction.mo261154a();
            return new BookingServicingAction.LinkAction(uri, listMo261154a3 != null ? toBookingServicingAnalyticsList(listMo261154a3) : null);
        }
        if (abstractC82677d instanceof AbstractC82677d.UrlAction) {
            AbstractC82677d.UrlAction urlAction = (AbstractC82677d.UrlAction) abstractC82677d;
            String url = urlAction.getUrl();
            List<ReshopAnalytics> listMo261154a4 = urlAction.mo261154a();
            return new BookingServicingAction.UrlAction(url, listMo261154a4 != null ? toBookingServicingAnalyticsList(listMo261154a4) : null);
        }
        if (abstractC82677d instanceof AbstractC82677d.WebViewCKOAction) {
            AbstractC82677d.WebViewCKOAction webViewCKOAction = (AbstractC82677d.WebViewCKOAction) abstractC82677d;
            String uri2 = webViewCKOAction.getUri();
            List<ReshopAnalytics> listMo261154a5 = webViewCKOAction.mo261154a();
            return new BookingServicingAction.WebViewCKOAction(uri2, listMo261154a5 != null ? toBookingServicingAnalyticsList(listMo261154a5) : null);
        }
        if (abstractC82677d instanceof AbstractC82677d.NavBackAction) {
            List<ReshopAnalytics> listMo261154a6 = ((AbstractC82677d.NavBackAction) abstractC82677d).mo261154a();
            return new BookingServicingAction.NavBackAction(listMo261154a6 != null ? toBookingServicingAnalyticsList(listMo261154a6) : null);
        }
        if (!(abstractC82677d instanceof AbstractC82677d.RedirectAction)) {
            if (abstractC82677d instanceof AbstractC82677d.f) {
                return BookingServicingAction.TakeNoAction.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC82677d.RedirectAction redirectAction = (AbstractC82677d.RedirectAction) abstractC82677d;
        BookingServicingChangeCriteriaInput input = redirectAction.getInput();
        String url2 = redirectAction.getUrl();
        List<ReshopAnalytics> listMo261154a7 = redirectAction.mo261154a();
        return new BookingServicingAction.RedirectAction(input, url2, listMo261154a7 != null ? toBookingServicingAnalyticsList(listMo261154a7) : null);
    }

    @NotNull
    public static final BookingServicingAnalytics toBookingServicingAnalytics(@NotNull ReshopAnalytics reshopAnalytics) {
        Intrinsics.checkNotNullParameter(reshopAnalytics, "<this>");
        return new BookingServicingAnalytics(reshopAnalytics.getLinkName(), reshopAnalytics.getReferrerId(), reshopAnalytics.getEventType());
    }

    @NotNull
    public static final List<BookingServicingAnalytics> toBookingServicingAnalyticsList(@NotNull List<ReshopAnalytics> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ReshopAnalytics> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toBookingServicingAnalytics((ReshopAnalytics) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final BookingServicingInputs toBookingServicingInputs(@NotNull ReshopInputs reshopInputs) {
        Intrinsics.checkNotNullParameter(reshopInputs, "<this>");
        BookingChangeFlightInputType bookingChangeFlightInputType = reshopInputs.getBookingChangeFlightInputType();
        reshopInputs.m261168b();
        ReshopTripData tripData = reshopInputs.getTripData();
        return new BookingServicingInputs(bookingChangeFlightInputType, null, tripData != null ? toBookingServicingTripData(tripData) : null);
    }

    @NotNull
    public static final BookingServicingSearchInputs toBookingServicingSearchInputs(@NotNull C82680g c82680g) {
        Intrinsics.checkNotNullParameter(c82680g, "<this>");
        throw null;
    }

    @NotNull
    public static final BookingServicingStrategyData toBookingServicingStrategyInput(@NotNull ReshopStrategyData reshopStrategyData) {
        Intrinsics.checkNotNullParameter(reshopStrategyData, "<this>");
        return new BookingServicingStrategyData(reshopStrategyData.getFlow(), reshopStrategyData.getIntent());
    }

    @NotNull
    public static final BookingServicingTripData toBookingServicingTripData(@NotNull ReshopTripData reshopTripData) {
        Intrinsics.checkNotNullParameter(reshopTripData, "<this>");
        String tripId = reshopTripData.getTripId();
        String tripViewId = reshopTripData.getTripViewId();
        String tripItemId = reshopTripData.getTripItemId();
        String airRecordLocator = reshopTripData.getAirRecordLocator();
        String origin = reshopTripData.getOrigin();
        String destination = reshopTripData.getDestination();
        String departure = reshopTripData.getDeparture();
        String cancelType = reshopTripData.getCancelType();
        String obid = reshopTripData.getObid();
        String product = reshopTripData.getProduct();
        ReshopStrategyData strategyInput = reshopTripData.getStrategyInput();
        return new BookingServicingTripData(tripId, tripViewId, tripItemId, airRecordLocator, origin, destination, departure, cancelType, obid, product, strategyInput != null ? toBookingServicingStrategyInput(strategyInput) : null, reshopTripData.getOrderNumber(), reshopTripData.getOrderLineGuid());
    }
}
