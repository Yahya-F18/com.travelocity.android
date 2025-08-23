package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.PricePresentationLineItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: PricePresentationSubSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/PricePresentationSubSectionSelections;", "", "<init>", "()V", "", "Lma/z;", "__header", "Ljava/util/List;", "__items", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PricePresentationSubSectionSelections {

    @NotNull
    public static final PricePresentationSubSectionSelections INSTANCE = new PricePresentationSubSectionSelections();

    @NotNull
    private static final List<AbstractC46511z> __header;

    @NotNull
    private static final List<AbstractC46511z> __items;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("PricePresentationLineItem", C41062e.m123518e("PricePresentationLineItem"));
        PricePresentationLineItemSelections pricePresentationLineItemSelections = PricePresentationLineItemSelections.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(pricePresentationLineItemSelections.get__root()).m146494a());
        __header = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("PricePresentationLineItem", C41062e.m123518e("PricePresentationLineItem")).m146496c(pricePresentationLineItemSelections.get__root()).m146494a());
        __items = listM123530q2;
        PricePresentationLineItem.Companion companion2 = PricePresentationLineItem.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("header", companion2.getType()).m146486e(listM123530q).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.getType())))).m146486e(listM123530q2).m146484c());
    }

    private PricePresentationSubSectionSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
