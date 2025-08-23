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
import md0.il2;
import md0.sm0;
import org.jetbrains.annotations.NotNull;
import p288he.C31916m0;

/* compiled from: PackageCardLodgingSectionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/ca;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__productTitle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__productDetails", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.ca */
/* loaded from: classes13.dex */
public final class C68308ca {

    /* renamed from: a */
    @NotNull
    public static final C68308ca f273436a = new C68308ca();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productTitle;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productDetails;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273440e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSGraphicText", C41062e.m123518e("EGDSGraphicText")).m146496c(C31916m0.f119956a.m94603a()).m146494a());
        __productTitle = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIProductDetail", C41063f.m123530q("EGDSPlainText", "EGDSSpannableText")).m146496c(C68399ja.f273943a.m214307a()).m146494a());
        __productDetails = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("productTitle", C46503v.m146498b(sm0.INSTANCE.m158074a())).m146486e(listM123530q).m146484c(), new C46499t.a("productDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(il2.INSTANCE.m151675a())))).m146486e(listM123530q2).m146484c());
        f273440e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214216a() {
        return __root;
    }
}
