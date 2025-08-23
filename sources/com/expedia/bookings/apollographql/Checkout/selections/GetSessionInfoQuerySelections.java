package com.expedia.bookings.apollographql.Checkout.selections;

import com.expedia.bookings.apollographql.Checkout.fragment.selections.CheckoutUISignalSelections;
import com.expedia.bookings.apollographql.type.CheckoutDetails;
import com.expedia.bookings.apollographql.type.CheckoutSessionDetailsResponse;
import com.expedia.bookings.apollographql.type.CheckoutUISignal;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.UUID;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetSessionInfoQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/selections/GetSessionInfoQuerySelections;", "", "<init>", "()V", "", "Lma/z;", "__signals", "Ljava/util/List;", "__getSession", "__checkout", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GetSessionInfoQuerySelections {

    @NotNull
    public static final GetSessionInfoQuerySelections INSTANCE = new GetSessionInfoQuerySelections();

    @NotNull
    private static final List<AbstractC46511z> __checkout;

    @NotNull
    private static final List<AbstractC46511z> __getSession;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __signals;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(GraphQLString.INSTANCE.getType())).m146484c(), new C46501u.a("CheckoutUISignal", C41062e.m123518e("CheckoutUISignal")).m146496c(CheckoutUISignalSelections.INSTANCE.get__root()).m146494a());
        __signals = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("token", UUID.INSTANCE.getType()).m146484c(), new C46499t.a("signals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(CheckoutUISignal.INSTANCE.getType())))).m146486e(listM123530q).m146484c());
        __getSession = listM123530q2;
        C46499t.a aVar = new C46499t.a("getSession", C46503v.m146498b(CheckoutSessionDetailsResponse.INSTANCE.getType()));
        CheckoutDetails.Companion companion = CheckoutDetails.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.get__getSession_isValidate()).m146463b(new C46464b0("isValidate")).m146462a(), new C46491p.a(companion.get__getSession_sessionID()).m146463b(new C46464b0("sessionID")).m146462a())).m146486e(listM123530q2).m146484c());
        __checkout = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("checkout", C46503v.m146498b(companion.getType())).m146483b(C41062e.m123518e(new C46491p.a(Query.INSTANCE.get__checkout_context()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
    }

    private GetSessionInfoQuerySelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
