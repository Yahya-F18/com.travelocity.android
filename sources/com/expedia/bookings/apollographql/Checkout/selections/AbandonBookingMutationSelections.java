package com.expedia.bookings.apollographql.Checkout.selections;

import com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation;
import com.expedia.bookings.apollographql.Checkout.fragment.selections.CheckoutUISignalSelections;
import com.expedia.bookings.apollographql.Checkout.fragment.selections.UISignalSharedTypeSelections;
import com.expedia.bookings.apollographql.type.AbandonBookingResponse;
import com.expedia.bookings.apollographql.type.CheckoutUISignal;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expedia.bookings.apollographql.type.UISignalSharedType;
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

/* compiled from: AbandonBookingMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/selections/AbandonBookingMutationSelections;", "", "<init>", "()V", "", "Lma/z;", "__signals", "Ljava/util/List;", "__serverSignals", "__abandonBooking", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AbandonBookingMutationSelections {

    @NotNull
    public static final AbandonBookingMutationSelections INSTANCE = new AbandonBookingMutationSelections();

    @NotNull
    private static final List<AbstractC46511z> __abandonBooking;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __serverSignals;

    @NotNull
    private static final List<AbstractC46511z> __signals;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("CheckoutUISignal", C41062e.m123518e("CheckoutUISignal")).m146496c(CheckoutUISignalSelections.INSTANCE.get__root()).m146494a());
        __signals = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("UISignalSharedType", C41062e.m123518e("UISignalSharedType")).m146496c(UISignalSharedTypeSelections.INSTANCE.get__root()).m146494a());
        __serverSignals = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("checkoutSessionToken", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("signals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(CheckoutUISignal.INSTANCE.getType())))).m146486e(listM123530q).m146484c(), new C46499t.a("serverSignals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(UISignalSharedType.INSTANCE.getType())))).m146486e(listM123530q2).m146484c());
        __abandonBooking = listM123530q3;
        C46499t.a aVar = new C46499t.a(AbandonBookingMutation.OPERATION_NAME, C46503v.m146498b(AbandonBookingResponse.INSTANCE.getType()));
        Mutation.Companion companion2 = Mutation.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.get__abandonBooking_checkoutSessionInfo()).m146463b(new C46464b0("checkoutSessionInfo")).m146462a(), new C46491p.a(companion2.get__abandonBooking_context()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q3).m146484c());
    }

    private AbandonBookingMutationSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
