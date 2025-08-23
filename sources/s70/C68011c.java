package s70;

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
import md0.om4;
import md0.yl4;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import se.C68596z6;

/* compiled from: TripsUICancellationPolicyContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ls70/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__stepIndicator", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondaries", "d", "__timelineContent", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s70.c */
/* loaded from: classes16.dex */
public final class C68011c {

    /* renamed from: a */
    @NotNull
    public static final C68011c f271981a = new C68011c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepIndicator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __timelineContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f271986f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIStepIndicator", C41062e.m123518e("TripsUIStepIndicator")).m146496c(C68015g.f272003a.m213480a()).m146494a());
        __stepIndicator = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C68596z6.f274936a.m214504a()).m146494a());
        __secondaries = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUITimelineContent", C41062e.m123518e("TripsUITimelineContent")).m146496c(C68016h.f272007a.m213481a()).m146494a());
        __timelineContent = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("stepIndicator", C46503v.m146498b(yl4.INSTANCE.m162898a())).m146486e(listM123530q).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(zp0.INSTANCE.m163516a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("timelineContent", C46503v.m146498b(C46503v.m146497a(om4.INSTANCE.m155115a()))).m146486e(listM123530q3).m146484c());
        f271986f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m213476a() {
        return __root;
    }
}
