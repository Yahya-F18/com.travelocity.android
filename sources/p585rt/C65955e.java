package p585rt;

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
import md0.es4;
import md0.wp0;
import md0.xx4;
import md0.yf1;
import org.jetbrains.annotations.NotNull;
import p646um.C75979d;
import p646um.C75990f2;

/* compiled from: UniversalProfileHelpAndFeedbackMessagingCardFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lrt/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__card", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__sheet", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rt.e */
/* loaded from: classes14.dex */
public final class C65955e {

    /* renamed from: a */
    @NotNull
    public static final C65955e f264971a = new C65955e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sheet;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f264976f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C75979d.f307918a.m238052a()).m146494a());
        __card = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileRedirectAction", C41062e.m123518e("UniversalProfileRedirectAction")).m146496c(C75990f2.f307968a.m238063a()).m146494a(), new C46501u.a("UniversalProfileShowSheetAction", C41062e.m123518e("UniversalProfileShowSheetAction")).m146496c(C65958h.f264988a.m207003a()).m146494a(), new C46501u.a("UniversalProfileCallPhoneNumberAction", C41062e.m123518e("UniversalProfileCallPhoneNumberAction")).m146496c(C65952b.f264954a.m206997a()).m146494a());
        __action = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileCallLinksSheet", C41062e.m123518e("UniversalProfileCallLinksSheet")).m146496c(C65951a.f264948a.m206996a()).m146494a());
        __sheet = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("card", C46503v.m146498b(wp0.INSTANCE.m161845a())).m146486e(listM123530q).m146484c(), new C46499t.a("type", C46503v.m146498b(yf1.INSTANCE.m162811a())).m146484c(), new C46499t.a("action", C46503v.m146498b(es4.INSTANCE.m149594a())).m146486e(listM123530q2).m146484c(), new C46499t.a("sheet", xx4.INSTANCE.m162547a()).m146486e(listM123530q3).m146484c());
        f264976f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m207000a() {
        return __root;
    }
}
