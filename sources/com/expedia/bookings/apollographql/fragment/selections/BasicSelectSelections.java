package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.EGDSOption;
import com.expedia.bookings.apollographql.type.GraphQLBoolean;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasicSelectSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/BasicSelectSelections;", "", "<init>", "()V", "", "Lma/z;", "__options", "Ljava/util/List;", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BasicSelectSelections {

    @NotNull
    public static final BasicSelectSelections INSTANCE = new BasicSelectSelections();

    @NotNull
    private static final List<AbstractC46511z> __options;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.getType())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("value", C46503v.m146498b(companion.getType())).m146484c();
        GraphQLBoolean.Companion companion2 = GraphQLBoolean.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("selected", companion2.getType()).m146484c());
        __options = listM123530q;
        __root = C41063f.m123530q(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(EGDSOption.INSTANCE.getType())))).m146486e(listM123530q).m146484c(), new C46499t.a("required", companion2.getType()).m146484c(), new C46499t.a("readOnly", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("disabled", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("errorMessage", companion.getType()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("egdsElementId", companion.getType()).m146484c());
    }

    private BasicSelectSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
