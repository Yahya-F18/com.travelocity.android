package com.expedia.bookings.apollographql.fragment.selections;

import com.expedia.bookings.apollographql.type.ClientSideImpressionEventAnalytics;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Icon;
import com.expedia.bookings.apollographql.type.ProfileAction;
import com.expedia.bookings.apollographql.type.UIAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlimCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/selections/SlimCardSelections;", "", "<init>", "()V", "", "Lma/z;", "__impressionTracking", "Ljava/util/List;", "__icon", "__action", "__profileAction", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SlimCardSelections {

    @NotNull
    public static final SlimCardSelections INSTANCE = new SlimCardSelections();

    @NotNull
    private static final List<AbstractC46511z> __action;

    @NotNull
    private static final List<AbstractC46511z> __icon;

    @NotNull
    private static final List<AbstractC46511z> __impressionTracking;

    @NotNull
    private static final List<AbstractC46511z> __profileAction;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("event", C46503v.m146498b(companion.getType())).m146484c());
        __impressionTracking = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.getType())).m146484c());
        __icon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfileRewardProgramFormAction", C41062e.m123518e("ProfileRewardProgramFormAction")).m146496c(RewardProgramActionSelections.INSTANCE.get__root()).m146494a());
        __action = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("ProfilePassportFormAction", C41062e.m123518e("ProfilePassportFormAction")).m146496c(PassportFormActionSelections.INSTANCE.get__root()).m146494a());
        __profileAction = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("slimCardPrimary", companion.getType()).m146484c(), new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(companion.getType()))).m146484c(), new C46499t.a("tertiaries", C46503v.m146497a(C46503v.m146498b(companion.getType()))).m146484c(), new C46499t.a("impressionTracking", ClientSideImpressionEventAnalytics.INSTANCE.getType()).m146486e(listM123530q).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, Icon.INSTANCE.getType()).m146486e(listM123530q2).m146484c(), new C46499t.a("action", UIAction.INSTANCE.getType()).m146486e(listM123530q3).m146484c(), new C46499t.a("profileAction", ProfileAction.INSTANCE.getType()).m146486e(listM123530q4).m146484c(), new C46499t.a("alertMessages", C46503v.m146497a(C46503v.m146498b(companion.getType()))).m146484c());
    }

    private SlimCardSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
