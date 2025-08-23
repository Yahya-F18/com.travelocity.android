package gt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import fm.C27535r;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.ef1;
import md0.md3;
import md0.ob3;
import md0.rx2;
import md0.ux2;
import org.jetbrains.annotations.NotNull;
import p542qk.C62510d;
import py.C61616p1;

/* compiled from: ProductAddressDetailsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lgt/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__contents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__coordinates", "d", "__address", "e", "__link", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gt.a */
/* loaded from: classes14.dex */
public final class C30640a {

    /* renamed from: a */
    @NotNull
    public static final C30640a f114477a = new C30640a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contents;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __address;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __link;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f114483g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingProductContentSectionGroupContainer", C41062e.m123518e("ShoppingProductContentSectionGroupContainer")).m146496c(C27535r.f101294a.m81876a()).m146494a());
        __contents = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductLocationCoordinates", C41062e.m123518e("ProductLocationCoordinates")).m146496c(C62510d.f249008a.m194679a()).m146494a());
        __coordinates = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a(PlaceTypes.ADDRESS, C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c();
        C51324wk.Companion companion2 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("clickStreamAnalytics", companion2.m161773a()).m146484c(), new C46499t.a("contents", C46503v.m146497a(C46503v.m146498b(md3.INSTANCE.m153805a()))).m146486e(listM123530q).m146484c(), new C46499t.a("coordinates", ux2.INSTANCE.m159424a()).m146486e(listM123530q2).m146484c());
        __address = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingLink", C41062e.m123518e("ShoppingLink")).m146496c(C61616p1.f245046a.m192329a()).m146494a());
        __link = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a(PlaceTypes.ADDRESS, rx2.INSTANCE.m157020a()).m146486e(listM123530q3).m146484c(), new C46499t.a("clickStreamAnalytics", companion2.m161773a()).m146484c(), new C46499t.a("link", ob3.INSTANCE.m154956a()).m146486e(listM123530q4).m146484c());
        f114483g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91473a() {
        return __root;
    }
}
