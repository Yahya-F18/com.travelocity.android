package com.expedia.bookings.apollographql.Packages.fragment.selections;

import com.expedia.bookings.apollographql.fragment.selections.DateFieldsSelections;
import com.expedia.bookings.apollographql.type.Date;
import com.expedia.bookings.apollographql.type.GraphQLBoolean;
import com.expedia.bookings.apollographql.type.GraphQLInt;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.InventoryType;
import com.expedia.bookings.apollographql.type.PropertyRoom;
import com.expedia.bookings.apollographql.type.ShoppingPathType;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKeySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/selections/PropertyNaturalKeySelections;", "", "<init>", "()V", "", "Lma/z;", "__checkIn", "Ljava/util/List;", "__checkOut", "__rooms", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertyNaturalKeySelections {

    @NotNull
    public static final PropertyNaturalKeySelections INSTANCE = new PropertyNaturalKeySelections();

    @NotNull
    private static final List<AbstractC46511z> __checkIn;

    @NotNull
    private static final List<AbstractC46511z> __checkOut;

    @NotNull
    private static final List<AbstractC46511z> __rooms;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("Date", C41062e.m123518e("Date"));
        DateFieldsSelections dateFieldsSelections = DateFieldsSelections.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(dateFieldsSelections.get__root()).m146494a());
        __checkIn = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(dateFieldsSelections.get__root()).m146494a());
        __checkOut = listM123530q2;
        GraphQLInt.Companion companion2 = GraphQLInt.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("childAges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.getType())))).m146484c(), new C46499t.a("numberOfAdults", C46503v.m146498b(companion2.getType())).m146484c());
        __rooms = listM123530q3;
        Date.Companion companion3 = Date.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("checkIn", C46503v.m146498b(companion3.getType())).m146486e(listM123530q).m146484c(), new C46499t.a("checkOut", C46503v.m146498b(companion3.getType())).m146486e(listM123530q2).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("inventoryType", C46503v.m146498b(InventoryType.INSTANCE.getType())).m146484c(), new C46499t.a("noCreditCard", GraphQLBoolean.INSTANCE.getType()).m146484c(), new C46499t.a("ratePlanId", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("ratePlanType", companion.getType()).m146484c(), new C46499t.a("roomTypeId", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(ShareLogConstants.ROOMS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(PropertyRoom.INSTANCE.getType())))).m146486e(listM123530q3).m146484c(), new C46499t.a("shoppingPath", ShoppingPathType.INSTANCE.getType()).m146484c());
    }

    private PropertyNaturalKeySelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
