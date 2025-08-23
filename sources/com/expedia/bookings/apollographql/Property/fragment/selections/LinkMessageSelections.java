package com.expedia.bookings.apollographql.Property.fragment.selections;

import com.expedia.bookings.apollographql.fragment.selections.ClientSideAnalyticsSelections;
import com.expedia.bookings.apollographql.type.ClientSideAnalytics;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.HttpURI;
import com.expedia.bookings.apollographql.type.LodgingLink;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkMessageSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/selections/LinkMessageSelections;", "", "<init>", "()V", "", "Lma/z;", "__clientSideAnalytics", "Ljava/util/List;", "__uri", "__link", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LinkMessageSelections {

    @NotNull
    public static final LinkMessageSelections INSTANCE = new LinkMessageSelections();

    @NotNull
    private static final List<AbstractC46511z> __clientSideAnalytics;

    @NotNull
    private static final List<AbstractC46511z> __link;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __uri;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(ClientSideAnalyticsSelections.INSTANCE.get__root()).m146494a());
        __clientSideAnalytics = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.getType())).m146484c());
        __uri = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("clientSideAnalytics", ClientSideAnalytics.INSTANCE.getType()).m146486e(listM123530q).m146484c(), new C46499t.a("uri", C46503v.m146498b(HttpURI.INSTANCE.getType())).m146486e(listM123518e).m146484c());
        __link = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.getType()).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("link", C46503v.m146498b(LodgingLink.INSTANCE.getType())).m146486e(listM123530q2).m146484c());
    }

    private LinkMessageSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
