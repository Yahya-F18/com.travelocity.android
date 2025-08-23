package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.AdditionalInformationPopoverSection;
import com.expedia.bookings.apollographql.type.ClientSideAnalytics;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Icon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalInformationPopoverSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/AdditionalInformationPopoverSelections;", "", "<init>", "()V", "", "Lma/z;", "__icon", "Ljava/util/List;", "__analytics", "__enrichedSecondaries", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AdditionalInformationPopoverSelections {

    @NotNull
    public static final AdditionalInformationPopoverSelections INSTANCE = new AdditionalInformationPopoverSelections();

    @NotNull
    private static final List<AbstractC46511z> __analytics;

    @NotNull
    private static final List<AbstractC46511z> __enrichedSecondaries;

    @NotNull
    private static final List<AbstractC46511z> __icon;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(IconObjectSelections.INSTANCE.get__root()).m146494a());
        __icon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(ClientSideAnalyticsSelections.INSTANCE.get__root()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("AdditionalInformationPopoverTextSection", C41062e.m123518e("AdditionalInformationPopoverTextSection")).m146496c(AdditionalInformationPopoverTextSectionSelections.INSTANCE.get__root()).m146494a(), new C46501u.a("AdditionalInformationPopoverListSection", C41062e.m123518e("AdditionalInformationPopoverListSection")).m146496c(AdditionalInformationPopoverListSectionSelections.INSTANCE.get__root()).m146494a());
        __enrichedSecondaries = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("primary", companion.getType()).m146484c(), new C46499t.a("closeLabel", companion.getType()).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, Icon.INSTANCE.getType()).m146486e(listM123530q).m146484c(), new C46499t.a("analytics", ClientSideAnalytics.INSTANCE.getType()).m146486e(listM123530q2).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.getType())))).m146484c(), new C46499t.a("enrichedSecondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(AdditionalInformationPopoverSection.INSTANCE.getType())))).m146486e(listM123530q3).m146484c());
    }

    private AdditionalInformationPopoverSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
