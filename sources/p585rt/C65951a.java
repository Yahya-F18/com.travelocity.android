package p585rt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.ht4;
import md0.kw4;
import md0.ww4;
import org.jetbrains.annotations.NotNull;
import p646um.C75972b0;
import p646um.C76017m1;

/* compiled from: UniversalProfileCallLinksSheetFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lrt/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cancelButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impression", "d", "__rows", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rt.a */
/* loaded from: classes14.dex */
public final class C65951a {

    /* renamed from: a */
    @NotNull
    public static final C65951a f264948a = new C65951a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancelButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rows;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f264953f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton")).m146496c(C75972b0.f307883a.m238045a()).m146494a());
        __cancelButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileImpressionAnalyticEvent", C41062e.m123518e("UniversalProfileImpressionAnalyticEvent")).m146496c(C76017m1.f308089a.m238090a()).m146494a());
        __impression = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfilePhoneLinkRow", C41062e.m123518e("UniversalProfilePhoneLinkRow")).m146496c(C65957g.f264982a.m207002a()).m146494a());
        __rows = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("cancelButton", C46503v.m146498b(ht4.INSTANCE.m151251a())).m146486e(listM123530q).m146484c(), new C46499t.a("impression", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(kw4.INSTANCE.m152955a())))).m146486e(listM123530q2).m146484c(), new C46499t.a(LayoutGridElement.JSON_PROPERTY_ROWS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ww4.INSTANCE.m161963a())))).m146486e(listM123530q3).m146484c());
        f264953f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m206996a() {
        return __root;
    }
}
