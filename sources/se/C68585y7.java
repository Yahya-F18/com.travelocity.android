package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.el0;
import md0.iq0;
import md0.jq0;
import md0.tm0;
import org.jetbrains.annotations.NotNull;
import p288he.C31874b2;
import p750xr.C83636g;

/* compiled from: LodgingCompareFeaturesCardFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/y7;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__listItems", "d", "__list", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.y7 */
/* loaded from: classes13.dex */
public final class C68585y7 {

    /* renamed from: a */
    @NotNull
    public static final C68585y7 f274879a = new C68585y7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __list;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f274884f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C83636g.f344881a.m263574a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextIconListItem", C41062e.m123518e("EGDSTextIconListItem")).m146496c(C31874b2.f119821a.m94561a()).m146494a());
        __listItems = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jq0.INSTANCE.m152278a())))).m146486e(listM123530q2).m146484c());
        __list = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("backgroundTheme", el0.INSTANCE.m149470a()).m146484c(), new C46499t.a("heading", tm0.INSTANCE.m158659a()).m146486e(listM123530q).m146484c(), new C46499t.a("list", iq0.INSTANCE.m151739a()).m146486e(listM123518e).m146484c());
        f274884f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214493a() {
        return __root;
    }
}
