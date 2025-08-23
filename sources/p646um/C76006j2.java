package p646um;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ThemeElement;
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
import md0.jy4;
import md0.wm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileSignInComponentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lum/j2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__signInButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__dark", "d", "__standard", "e", "__illustration", PhoneLaunchActivity.TAG, "__createAccountButton", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.j2 */
/* loaded from: classes14.dex */
public final class C76006j2 {

    /* renamed from: a */
    @NotNull
    public static final C76006j2 f308040a = new C76006j2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signInButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dark;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __standard;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __illustration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __createAccountButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f308047h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton"));
        C75972b0 c75972b0 = C75972b0.f307883a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c75972b0.m238045a()).m146494a());
        __signInButton = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Illustration", C41062e.m123518e("Illustration"));
        C75975c c75975c = C75975c.f307902a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c75975c.m238048a()).m146494a());
        __dark = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(c75975c.m238048a()).m146494a());
        __standard = listM123530q3;
        wm1.Companion companion2 = wm1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(ThemeElement.JSON_PROPERTY_DARK, C46503v.m146498b(companion2.m161807a())).m146486e(listM123530q2).m146484c(), new C46499t.a("standard", C46503v.m146498b(companion2.m161807a())).m146486e(listM123530q3).m146484c());
        __illustration = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton")).m146496c(c75972b0.m238045a()).m146494a());
        __createAccountButton = listM123530q5;
        ht4.Companion companion3 = ht4.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("signInButton", C46503v.m146498b(companion3.m151251a())).m146486e(listM123530q).m146484c(), new C46499t.a("illustration", C46503v.m146498b(jy4.INSTANCE.m152414a())).m146486e(listM123530q4).m146484c(), new C46499t.a("createAccountButton", C46503v.m146498b(companion3.m151251a())).m146486e(listM123530q5).m146484c());
        f308047h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238079a() {
        return __root;
    }
}
