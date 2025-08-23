package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import je.C36552m;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47658eu;
import md0.ef1;
import md0.h43;
import md0.pc0;
import md0.s93;
import md0.uf2;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsShoppingSearchCriteriaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lse/d6;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__booleans", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__counts", "d", "__dates", "e", "__ranges", PhoneLaunchActivity.TAG, "__selections", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.d6 */
/* loaded from: classes13.dex */
public final class C68317d6 {

    /* renamed from: a */
    @NotNull
    public static final C68317d6 f273475a = new C68317d6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __booleans;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __counts;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dates;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ranges;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selections;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BooleanValue", C41062e.m123518e("BooleanValue")).m146496c(C68595z5.f274934a.m214503a()).m146494a());
        __booleans = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("NumberValue", C41062e.m123518e("NumberValue")).m146496c(C68291b6.f273356a.m214199a()).m146494a());
        __counts = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DateValue", C41062e.m123518e("DateValue")).m146496c(C68278a6.f273292a.m214186a()).m146494a());
        __dates = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RangeValue", C41062e.m123518e("RangeValue")).m146496c(C36552m.f140195a.m109187a()).m146494a());
        __ranges = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SelectedValue", C41062e.m123518e("SelectedValue")).m146496c(C68304c6.f273418a.m214212a()).m146494a());
        __selections = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("booleans", C46503v.m146497a(C46503v.m146498b(C47658eu.INSTANCE.m149611a()))).m146486e(listM123530q).m146484c(), new C46499t.a("counts", C46503v.m146497a(C46503v.m146498b(uf2.INSTANCE.m159136a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("dates", C46503v.m146497a(C46503v.m146498b(pc0.INSTANCE.m155521a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("ranges", C46503v.m146497a(C46503v.m146498b(h43.INSTANCE.m150898a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("selections", C46503v.m146497a(C46503v.m146498b(s93.INSTANCE.m157195a()))).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214225a() {
        return __root;
    }
}
