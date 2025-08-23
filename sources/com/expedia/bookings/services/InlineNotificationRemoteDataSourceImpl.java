package com.expedia.bookings.services;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.SDUICustomerNotificationContext;
import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.SDUIFlightProduct;
import com.expedia.bookings.data.sdui.SDUIJourneyCriteria;
import com.expedia.bookings.data.sdui.SDUIJourneyCriteriaLocation;
import com.expedia.bookings.data.sdui.SDUIJourneyCriteriaTripsData;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.utils.CarConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.DateInput;
import md0.DateRangeInput;
import md0.FlightProductInput;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import md0.TripsDataInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;

/* compiled from: InlineNotificationRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!JG\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/services/InlineNotificationRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/InlineNotificationRemoteDataSource;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "context", "Lmd0/ef2;", "optionalContext", "(Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;)Lmd0/ef2;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "journeyCriteria", "Lmd0/gf2;", "(Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;)Lmd0/gf2;", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "dateRange", "Lmd0/lc0;", "(Lcom/expedia/bookings/data/sdui/SDUIDateRange;)Lmd0/lc0;", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "date", "Lmd0/fc0;", "(Lcom/expedia/bookings/data/sdui/SDUIDate;)Lmd0/fc0;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;", "location", "Lmd0/hf2;", "(Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;)Lmd0/hf2;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;", "tripsData", "Lmd0/su3;", "tripsDataInput", "(Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;)Lmd0/su3;", "Lmd0/zl2;", CarConstants.KEY_FUNNEL_LOCATION, "Lmd0/xx1;", "lob", "Lmd0/af2;", "notificationLocation", "", "optionalPageID", "Law3/i;", "Lma/e;", "Lzf/a$b;", "inlineNotification", "(Lmd0/zl2;Lmd0/xx1;Lmd0/af2;Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;Ljava/lang/String;)Law3/i;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InlineNotificationRemoteDataSourceImpl implements InlineNotificationRemoteDataSource {

    @NotNull
    private final C43325c client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public InlineNotificationRemoteDataSourceImpl(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    private final DateInput date(SDUIDate date) {
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    private final DateRangeInput dateRange(SDUIDateRange dateRange) {
        return new DateRangeInput(date(dateRange.getEnd()), date(dateRange.getStart()));
    }

    private final NotificationOptionalContextJourneyCriteriaInput journeyCriteria(SDUIJourneyCriteria journeyCriteria) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SDUIDateRange dateRange = journeyCriteria.getDateRange();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(dateRange != null ? dateRange(dateRange) : null);
        SDUIJourneyCriteriaLocation destination = journeyCriteria.getDestination();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(destination != null ? location(destination) : null);
        SDUIJourneyCriteriaLocation origin = journeyCriteria.getOrigin();
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(origin != null ? location(origin) : null);
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(journeyCriteria.getScheduleChangeStatus());
        SDUIJourneyCriteriaTripsData tripsData = journeyCriteria.getTripsData();
        return new NotificationOptionalContextJourneyCriteriaInput(null, abstractC46506w0M146519c, abstractC46506w0M146519c2, null, abstractC46506w0M146519c3, abstractC46506w0M146519c4, null, null, companion.m146519c(tripsData != null ? tripsDataInput(tripsData) : null), 201, null);
    }

    private final NotificationOptionalContextJourneyCriteriaLocationInput location(SDUIJourneyCriteriaLocation location) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new NotificationOptionalContextJourneyCriteriaLocationInput(companion.m146519c(location.getAirportTLA()), companion.m146519c(location.getPropertyId()), companion.m146519c(location.getRegionId()));
    }

    private final NotificationOptionalContextInput optionalContext(SDUICustomerNotificationContext context) {
        ArrayList arrayList;
        List<SDUIJourneyCriteria> journeyCriteria;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(context != null ? context.getItinNumber() : null);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(context != null ? context.getTripId() : null);
        if (context == null || (journeyCriteria = context.getJourneyCriteria()) == null) {
            arrayList = null;
        } else {
            List<SDUIJourneyCriteria> list = journeyCriteria;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(journeyCriteria((SDUIJourneyCriteria) it.next()));
            }
        }
        return new NotificationOptionalContextInput(null, null, null, null, abstractC46506w0M146519c, companion.m146519c(arrayList), null, null, null, null, abstractC46506w0M146519c2, AbstractC46506w0.INSTANCE.m146519c(context != null ? context.getTripItemId() : null), null, 5071, null);
    }

    private final TripsDataInput tripsDataInput(SDUIJourneyCriteriaTripsData tripsData) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SDUIFlightProduct flightProduct = tripsData.getFlightProduct();
        return new TripsDataInput(companion.m146519c(new FlightProductInput(companion.m146519c(flightProduct != null ? flightProduct.getAirlineNames() : null), null, 2, null)));
    }

    @Override // com.expedia.bookings.services.InlineNotificationRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<InlineNotificationQuery.Data>> inlineNotification(@NotNull zl2 funnelLocation, @NotNull xx1 lob, @NotNull af2 notificationLocation, SDUICustomerNotificationContext context, String optionalPageID) {
        Intrinsics.checkNotNullParameter(funnelLocation, "funnelLocation");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        return this.client.m136657x(new InlineNotificationQuery(this.contextInputProvider.getContextInput(), funnelLocation, lob, notificationLocation, optionalContext(context), AbstractC46506w0.INSTANCE.m146519c(optionalPageID))).m136642k();
    }
}
