package com.expedia.bookings.apollographql.Checkout.fragment.selections;

import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.UISignalSummary;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalPayloadSharedTypeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/selections/UISignalPayloadSharedTypeSelections;", "", "<init>", "()V", "", "Lma/z;", "__signalDetails", "Ljava/util/List;", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UISignalPayloadSharedTypeSelections {

    @NotNull
    public static final UISignalPayloadSharedTypeSelections INSTANCE = new UISignalPayloadSharedTypeSelections();

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __signalDetails;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("UISignalSummary", C41062e.m123518e("UISignalSummary")).m146496c(UISignalSummarySelections.INSTANCE.get__root()).m146494a());
        __signalDetails = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("publisherModule", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("signalDetails", C46503v.m146497a(C46503v.m146498b(UISignalSummary.INSTANCE.getType()))).m146486e(listM123530q).m146484c(), new C46499t.a("signalUrn", C46503v.m146498b(companion.getType())).m146484c());
    }

    private UISignalPayloadSharedTypeSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
