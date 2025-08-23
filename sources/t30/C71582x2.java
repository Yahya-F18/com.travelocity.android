package t30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.e24;
import md0.ef1;
import md0.j14;
import md0.nx3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMenuItemToggleSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lt30/x2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__disabledMenuItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__enabledMenuItem", "d", "__signal", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.x2 */
/* loaded from: classes16.dex */
public final class C71582x2 {

    /* renamed from: a */
    @NotNull
    public static final C71582x2 f286859a = new C71582x2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disabledMenuItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __enabledMenuItem;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signal;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TripsMenuListItem", C41062e.m123518e("TripsMenuListItem"));
        C71446c5 c71446c5 = C71446c5.f286304a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c71446c5.m223331a()).m146494a());
        __disabledMenuItem = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsMenuListItem", C41062e.m123518e("TripsMenuListItem")).m146496c(c71446c5.m223331a()).m146494a());
        __enabledMenuItem = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSignal", C41062e.m123518e("TripsSignal")).m146496c(C71566u4.f286813a.m223451a()).m146494a());
        __signal = listM123530q3;
        nx3.Companion companion2 = nx3.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("disabledMenuItem", companion2.m154726a()).m146486e(listM123530q).m146484c(), new C46499t.a("enabledMenuItem", companion2.m154726a()).m146486e(listM123530q2).m146484c(), new C46499t.a("initialStatus", C46503v.m146498b(e24.INSTANCE.m149204a())).m146484c(), new C46499t.a("signal", j14.INSTANCE.m151913a()).m146486e(listM123530q3).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223467a() {
        return __root;
    }
}
