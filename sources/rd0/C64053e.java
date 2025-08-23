package rd0;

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
import md0.h05;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lrd0/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__scrollRight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__scrollLeft", "d", "__watchAllSelected", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rd0.e */
/* loaded from: classes17.dex */
public final class C64053e {

    /* renamed from: a */
    @NotNull
    public static final C64053e f255482a = new C64053e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __scrollRight;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __scrollLeft;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __watchAllSelected;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f255487f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("VideoExperienceInteractionAnalyticEvent", C41062e.m123518e("VideoExperienceInteractionAnalyticEvent"));
        C64050b c64050b = C64050b.f255457a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c64050b.m199223a()).m146494a());
        __scrollRight = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceInteractionAnalyticEvent", C41062e.m123518e("VideoExperienceInteractionAnalyticEvent")).m146496c(c64050b.m199223a()).m146494a());
        __scrollLeft = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoExperienceInteractionAnalyticEvent", C41062e.m123518e("VideoExperienceInteractionAnalyticEvent")).m146496c(c64050b.m199223a()).m146494a());
        __watchAllSelected = listM123530q3;
        h05.Companion companion2 = h05.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("scrollRight", companion2.m150828a()).m146486e(listM123530q).m146484c(), new C46499t.a("scrollLeft", companion2.m150828a()).m146486e(listM123530q2).m146484c(), new C46499t.a("watchAllSelected", companion2.m150828a()).m146486e(listM123530q3).m146484c());
        f255487f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m199226a() {
        return __root;
    }
}
