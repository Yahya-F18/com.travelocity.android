package com.expedia.bookings.data.sdui;

import com.expedia.cars.utils.Navigation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.TripsCustomerNotificationOptionalContext;
import s30.TripsCustomerNotificationQueryParameters;

/* compiled from: SDUIInlineNotificationQueryParamsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParamsFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParamsFactory;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaFactory;", "journeyCriteriaFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaFactory;)V", "Ls30/j8;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "create", "(Ls30/j8;)Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIInlineNotificationQueryParamsFactoryImpl implements SDUIInlineNotificationQueryParamsFactory {

    @NotNull
    private final SDUIJourneyCriteriaFactory journeyCriteriaFactory;

    public SDUIInlineNotificationQueryParamsFactoryImpl(@NotNull SDUIJourneyCriteriaFactory journeyCriteriaFactory) {
        Intrinsics.checkNotNullParameter(journeyCriteriaFactory, "journeyCriteriaFactory");
        this.journeyCriteriaFactory = journeyCriteriaFactory;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParamsFactory
    public SDUIInlineNotificationQueryParams create(@NotNull TripsCustomerNotificationQueryParameters params) {
        SDUICustomerNotificationContext sDUICustomerNotificationContext;
        List listSplit$default;
        TripsCustomerNotificationOptionalContext tripsCustomerNotificationOptionalContext;
        List listM123527n;
        Intrinsics.checkNotNullParameter(params, "params");
        String funnelLocation = params.getFunnelLocation();
        String str = null;
        zl2 zl2VarM163464b = funnelLocation != null ? zl2.INSTANCE.m163464b(funnelLocation) : null;
        if (zl2VarM163464b != null && zl2VarM163464b != zl2.f207725u) {
            String lineOfBusiness = params.getLineOfBusiness();
            xx1 xx1VarM162541b = lineOfBusiness != null ? xx1.INSTANCE.m162541b(lineOfBusiness) : null;
            if (xx1VarM162541b != null && xx1VarM162541b != xx1.f206412p) {
                String notificationLocation = params.getNotificationLocation();
                af2 af2VarM147227a = notificationLocation != null ? af2.INSTANCE.m147227a(notificationLocation) : null;
                if (af2VarM147227a != null && af2VarM147227a != af2.f187806s) {
                    TripsCustomerNotificationQueryParameters.OptionalContext optionalContext = params.getOptionalContext();
                    if (optionalContext == null || (tripsCustomerNotificationOptionalContext = optionalContext.getTripsCustomerNotificationOptionalContext()) == null) {
                        sDUICustomerNotificationContext = null;
                    } else {
                        String itineraryNumber = tripsCustomerNotificationOptionalContext.getItineraryNumber();
                        String regionId = tripsCustomerNotificationOptionalContext.getRegionId();
                        List<String> listM212822d = tripsCustomerNotificationOptionalContext.m212822d();
                        if (listM212822d == null) {
                            listM212822d = C41063f.m123527n();
                        }
                        List<String> list = listM212822d;
                        String tripId = tripsCustomerNotificationOptionalContext.getTripId();
                        String tripItemId = tripsCustomerNotificationOptionalContext.getTripItemId();
                        List<TripsCustomerNotificationOptionalContext.JourneyCriteria> listM212820b = tripsCustomerNotificationOptionalContext.m212820b();
                        if (listM212820b != null) {
                            List<TripsCustomerNotificationOptionalContext.JourneyCriteria> list2 = listM212820b;
                            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                listM123527n.add(this.journeyCriteriaFactory.create(((TripsCustomerNotificationOptionalContext.JourneyCriteria) it.next()).getTripsCustomerNotificationOptionalContextJourneyCriteria()));
                            }
                        } else {
                            listM123527n = null;
                        }
                        if (listM123527n == null) {
                            listM123527n = C41063f.m123527n();
                        }
                        sDUICustomerNotificationContext = new SDUICustomerNotificationContext(itineraryNumber, regionId, list, tripId, tripItemId, listM123527n);
                    }
                    String xPageID = params.getXPageID();
                    if (xPageID != null && (listSplit$default = StringsKt.split$default(xPageID, new String[]{","}, false, 0, 6, null)) != null) {
                        str = (String) listSplit$default.get(0);
                    }
                    return new SDUIInlineNotificationQueryParams(zl2VarM163464b, xx1VarM162541b, af2VarM147227a, sDUICustomerNotificationContext, str);
                }
            }
        }
        return null;
    }
}
