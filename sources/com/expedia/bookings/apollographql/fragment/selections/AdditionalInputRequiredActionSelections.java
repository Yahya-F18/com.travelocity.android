package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.ClientSideAnalytics;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.URI;
import com.expedia.bookings.apollographql.type.WizardAdditionalUserInputSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalInputRequiredActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/AdditionalInputRequiredActionSelections;", "", "<init>", "()V", "", "Lma/z;", "__analytics", "Ljava/util/List;", "__resource", "__inputSource", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AdditionalInputRequiredActionSelections {

    @NotNull
    public static final AdditionalInputRequiredActionSelections INSTANCE = new AdditionalInputRequiredActionSelections();

    @NotNull
    private static final List<AbstractC46511z> __analytics;

    @NotNull
    private static final List<AbstractC46511z> __inputSource;

    @NotNull
    private static final List<AbstractC46511z> __resource;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(ClientAnalyticsSelections.INSTANCE.get__root()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.getType())).m146484c());
        __resource = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("resource", C46503v.m146498b(URI.INSTANCE.getType())).m146486e(listM123518e).m146484c(), new C46499t.a("requestedInputs", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.getType())))).m146484c());
        __inputSource = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("analytics", C46503v.m146498b(ClientSideAnalytics.INSTANCE.getType())).m146486e(listM123530q).m146484c(), new C46499t.a("inputSource", C46503v.m146498b(WizardAdditionalUserInputSource.INSTANCE.getType())).m146486e(listM123530q2).m146484c(), new C46499t.a("actionContext", C46503v.m146498b(companion.getType())).m146484c());
    }

    private AdditionalInputRequiredActionSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
