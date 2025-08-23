package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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
import md0.j90;
import md0.oa0;
import md0.om0;
import md0.w70;
import org.jetbrains.annotations.NotNull;
import p288he.C31892g0;

/* compiled from: CreditCardExpandableTextSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lse/d5;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__brandImage", "d", "__content", "e", "__title", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.d5 */
/* loaded from: classes13.dex */
public final class C68316d5 {

    /* renamed from: a */
    @NotNull
    public static final C68316d5 f273468a = new C68316d5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brandImage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f273474g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("collapsedAccessibility", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("expandedAccessibility", C46503v.m146498b(companion.m149368a())).m146484c());
        __accessibility = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardThemedImage", C41062e.m123518e("CreditCardThemedImage")).m146496c(C68535u5.f274635a.m214443a()).m146494a());
        __brandImage = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationTextField", C41063f.m123530q("CreditCardSpannableText", "EGDSBulletedList", "EGDSOrderedList", "EGDSPlainText", "EGDSSpannableList", "EGDSSpannableText", "EGDSStandardLink", "EGDSUnorderedList")).m146496c(C68497r4.f274436a.m214405a()).m146494a());
        __content = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoListItem", C41062e.m123518e("EGDSExpandoListItem")).m146496c(C31892g0.f119883a.m94579a()).m146494a());
        __title = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, j90.INSTANCE.m152036a()).m146486e(listM123530q).m146484c(), new C46499t.a("brandImage", oa0.INSTANCE.m154938a()).m146486e(listM123530q2).m146484c(), new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(w70.INSTANCE.m161603a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("title", C46503v.m146498b(om0.INSTANCE.m155107a())).m146482a("expandoListItem").m146486e(listM123530q4).m146484c());
        f273474g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214224a() {
        return __root;
    }
}
