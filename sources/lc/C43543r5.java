package lc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46755ah;
import md0.ef1;
import md0.xp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31949u1;

/* compiled from: AffiliatesSwitchSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llc/r5;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__switch", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onAction", "d", "__offAction", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.r5 */
/* loaded from: classes12.dex */
public final class C43543r5 {

    /* renamed from: a */
    @NotNull
    public static final C43543r5 f174280a = new C43543r5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __switch;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f174285f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardSwitch", C41062e.m123518e("EGDSStandardSwitch")).m146496c(C31949u1.f120088a.m94636a()).m146494a());
        __switch = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesShowVanityLinkFormAction", C41062e.m123518e("AffiliatesShowVanityLinkFormAction")).m146496c(C43582w4.f174508a.m136986a()).m146494a(), new C46501u.a("AffiliatesShowCreateTagFormAction", C41062e.m123518e("AffiliatesShowCreateTagFormAction")).m146496c(C43534q4.f174214a.m136938a()).m146494a());
        __onAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesShowDescriptiveLinkFormAction", C41062e.m123518e("AffiliatesShowDescriptiveLinkFormAction")).m146496c(C43542r4.f174276a.m136946a()).m146494a());
        __offAction = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("switch", C46503v.m146498b(xp0.INSTANCE.m162415a())).m146486e(listM123530q).m146484c();
        C46755ah.Companion companion2 = C46755ah.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("onAction", C46503v.m146498b(companion2.m147245a())).m146486e(listM123530q2).m146484c(), new C46499t.a("offAction", C46503v.m146498b(companion2.m147245a())).m146486e(listM123530q3).m146484c());
        f174285f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136947a() {
        return __root;
    }
}
