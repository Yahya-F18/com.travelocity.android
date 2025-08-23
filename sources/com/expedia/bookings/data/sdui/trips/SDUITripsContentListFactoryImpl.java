package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsContentList;

/* compiled from: SDUITripsContentListFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentListFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentListFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItemFactory;", "tripsContentLineItemFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItemFactory;)V", "Ls30/v5;", "tripsContentList", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "create", "(Ls30/v5;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItemFactory;", "getTripsContentLineItemFactory", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsContentListFactoryImpl implements SDUITripsContentListFactory {

    @NotNull
    private final SDUITripsViewContentLineItemFactory tripsContentLineItemFactory;

    public SDUITripsContentListFactoryImpl(@NotNull SDUITripsViewContentLineItemFactory tripsContentLineItemFactory) {
        Intrinsics.checkNotNullParameter(tripsContentLineItemFactory, "tripsContentLineItemFactory");
        this.tripsContentLineItemFactory = tripsContentLineItemFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContentListFactory
    public SDUITripsContent.TripsContentList create(TripsContentList tripsContentList) {
        List listM123527n;
        if (tripsContentList == null) {
            return null;
        }
        String primary = tripsContentList.getPrimary();
        List<String> listM212714c = tripsContentList.m212714c();
        if (listM212714c == null) {
            listM212714c = C41063f.m123527n();
        }
        List<TripsContentList.Item> listM212712a = tripsContentList.m212712a();
        if (listM212712a != null) {
            List<TripsContentList.Item> list = listM212712a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(this.tripsContentLineItemFactory.create(((TripsContentList.Item) it.next()).getTripsViewContentLineItem()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new SDUITripsContent.TripsContentList(primary, listM212714c, SDUITripsContentKt.toSDUITripsContentTheme(tripsContentList.getTheme()), listM123527n);
    }

    @NotNull
    public final SDUITripsViewContentLineItemFactory getTripsContentLineItemFactory() {
        return this.tripsContentLineItemFactory;
    }
}
