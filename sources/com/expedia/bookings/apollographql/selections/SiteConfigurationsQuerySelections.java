package com.expedia.bookings.apollographql.selections;

import com.expedia.bookings.apollographql.SiteConfigurationsQuery;
import com.expedia.bookings.apollographql.type.GraphQLInt;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.SiteConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: SiteConfigurationsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/selections/SiteConfigurationsQuerySelections;", "", "<init>", "()V", "", "Lma/z;", "__siteConfigurations", "Ljava/util/List;", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SiteConfigurationsQuerySelections {

    @NotNull
    public static final SiteConfigurationsQuerySelections INSTANCE = new SiteConfigurationsQuerySelections();

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __siteConfigurations;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        GraphQLInt.Companion companion2 = GraphQLInt.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("siteId", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("eapid", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("tpid", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("domain", C46503v.m146498b(companion.getType())).m146484c());
        __siteConfigurations = listM123530q;
        __root = C41062e.m123518e(new C46499t.a(SiteConfigurationsQuery.OPERATION_NAME, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(SiteConfiguration.INSTANCE.getType())))).m146483b(C41062e.m123518e(new C46491p.a(Query.INSTANCE.get__siteConfigurations_request()).m146463b(new C46464b0("requestInput")).m146462a())).m146486e(listM123530q).m146484c());
    }

    private SiteConfigurationsQuerySelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
