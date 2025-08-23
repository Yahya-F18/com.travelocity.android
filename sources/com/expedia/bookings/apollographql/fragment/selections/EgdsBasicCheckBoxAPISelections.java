package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.ClientSideAnalytics;
import com.expedia.bookings.apollographql.type.EGDSCheckBoxState;
import com.expedia.bookings.apollographql.type.EGDSText;
import com.expedia.bookings.apollographql.type.GraphQLBoolean;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsBasicCheckBoxAPISelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/EgdsBasicCheckBoxAPISelections;", "", "<init>", "()V", "", "Lma/z;", "__label", "Ljava/util/List;", "__checkedAnalytics", "__uncheckedAnalytics", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EgdsBasicCheckBoxAPISelections {

    @NotNull
    public static final EgdsBasicCheckBoxAPISelections INSTANCE = new EgdsBasicCheckBoxAPISelections();

    @NotNull
    private static final List<AbstractC46511z> __checkedAnalytics;

    @NotNull
    private static final List<AbstractC46511z> __label;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __uncheckedAnalytics;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.getType())).m146484c());
        __label = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        ClientAnalyticsSelections clientAnalyticsSelections = ClientAnalyticsSelections.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(clientAnalyticsSelections.get__root()).m146494a());
        __checkedAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(clientAnalyticsSelections.get__root()).m146494a());
        __uncheckedAnalytics = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("description", companion.getType()).m146482a("checkBoxDescription").m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("egdsElementId", companion.getType()).m146484c();
        GraphQLBoolean.Companion companion2 = GraphQLBoolean.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("enabled", C46503v.m146498b(companion2.getType())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("errorMessage", companion.getType()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(EGDSText.INSTANCE.getType())).m146482a("checkBoxLabel").m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("name", companion.getType()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("required", C46503v.m146498b(companion2.getType())).m146482a("isRequired").m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("state", C46503v.m146498b(EGDSCheckBoxState.INSTANCE.getType())).m146484c();
        ClientSideAnalytics.Companion companion3 = ClientSideAnalytics.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, new C46499t.a("checkedAnalytics", companion3.getType()).m146486e(listM123530q).m146484c(), new C46499t.a("uncheckedAnalytics", companion3.getType()).m146486e(listM123530q2).m146484c());
    }

    private EgdsBasicCheckBoxAPISelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
