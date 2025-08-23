package h80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l90.C43285c;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.d54;
import md0.ef1;
import md0.u24;
import org.jetbrains.annotations.NotNull;
import u50.C74828l;

/* compiled from: TripsUIUpdateCommentSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lh80/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__actionCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__comments", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h80.q */
/* loaded from: classes16.dex */
public final class C31531q {

    /* renamed from: a */
    @NotNull
    public static final C31531q f118230a = new C31531q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionCount;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __comments;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f118234e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIActionCount", C41062e.m123518e("TripsUIActionCount")).m146496c(C74828l.f302532a.m235103a()).m146494a());
        __actionCount = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIComment", C41062e.m123518e("TripsUIComment")).m146496c(C43285c.f173051a.m136573a()).m146494a());
        __comments = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("actionCount", C46503v.m146498b(u24.INSTANCE.m158917a())).m146486e(listM123530q).m146484c(), new C46499t.a("comments", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(d54.INSTANCE.m148701a())))).m146486e(listM123530q2).m146484c());
        f118234e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m93728a() {
        return __root;
    }
}
