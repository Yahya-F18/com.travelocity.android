package s40;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l50.C42997b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a54;
import md0.e34;
import md0.ef1;
import md0.k34;
import md0.sq4;
import md0.th1;
import mq.C52990s2;
import org.jetbrains.annotations.NotNull;
import p405le.C43664n0;
import p405le.C43680x;

/* compiled from: TripsUIAttachSavingsSheetContentSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ls40/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__graphic", "d", "__rightIcon", "e", "__secondaries", PhoneLaunchActivity.TAG, "__clickAnalytics", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s40.e */
/* loaded from: classes16.dex */
public final class C67900e {

    /* renamed from: a */
    @NotNull
    public static final C67900e f271460a = new C67900e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f271467h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __action = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIGraphic", C41063f.m123530q("Icon", "Illustration", "Mark")).m146496c(C52990s2.f212365a.m166475a()).m146494a());
        __graphic = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __rightIcon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIAttachSavingsMessages", C41063f.m123530q("EGDSPlainText", "EGDSStylizedText")).m146496c(C67897b.f271446a.m213170a()).m146494a());
        __secondaries = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __clickAnalytics = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("action", k34.INSTANCE.m152526a()).m146486e(listM123530q).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q2).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("rightIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q3).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e34.INSTANCE.m149218a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("clickAnalytics", a54.INSTANCE.m147094a()).m146486e(listM123530q5).m146484c());
        f271467h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m213173a() {
        return __root;
    }
}
