package fr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.c11;
import md0.d11;
import md0.ef1;
import md0.mz0;
import mq.C52927d;
import mq.C53001w;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageAncillaryFooterFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lfr/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__globalFooter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__buttonAction", "d", "__analytics", "e", "__journeyFooter", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fr.g */
/* loaded from: classes14.dex */
public final class C27912g {

    /* renamed from: a */
    @NotNull
    public static final C27912g f103311a = new C27912g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __globalFooter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttonAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyFooter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f103317g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("selectedMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("totalPrice", C46503v.m146498b(companion.m149368a())).m146484c());
        __globalFooter = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsActionButton", C41062e.m123518e("FlightsActionButton")).m146496c(C53001w.f212442a.m166486a()).m146494a());
        __buttonAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52927d.f212077a.m166412a()).m146494a());
        __analytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("buttonAction", C46503v.m146498b(mz0.INSTANCE.m154148a())).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q3).m146484c());
        __journeyFooter = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("globalFooter", C46503v.m146498b(c11.INSTANCE.m148086a())).m146486e(listM123530q).m146484c(), new C46499t.a("journeyFooter", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(d11.INSTANCE.m148634a())))).m146486e(listM123530q4).m146484c());
        f103317g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m83103a() {
        return __root;
    }
}
