package ph;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ck3;
import md0.ef1;
import md0.fy1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p477oh.C57486a;
import p477oh.C57487b;
import p477oh.C57488c;
import p477oh.C57489d;
import p477oh.C57490e;

/* compiled from: LocationScoutOverlayQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lph/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__socialInteractionElements", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__locationScoutOverlayQuery", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ph.b */
/* loaded from: classes13.dex */
public final class C60044b {

    /* renamed from: a */
    @NotNull
    public static final C60044b f238737a = new C60044b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __socialInteractionElements;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __locationScoutOverlayQuery;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f238741e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("LikeSocialInteractionElement", C41062e.m123518e("LikeSocialInteractionElement")).m146496c(C57486a.f228451a.m179600a()).m146494a(), new C46501u.a("ShareSocialInteractionElement", C41062e.m123518e("ShareSocialInteractionElement")).m146496c(C57490e.f228478a.m179604a()).m146494a(), new C46501u.a("SaveSocialInteractionElement", C41062e.m123518e("SaveSocialInteractionElement")).m146496c(C57489d.f228471a.m179603a()).m146494a(), new C46501u.a("ReviewsSocialInteractionElement", C41062e.m123518e("ReviewsSocialInteractionElement")).m146496c(C57488c.f228464a.m179602a()).m146494a(), new C46501u.a("PhotosSocialInteractionElement", C41062e.m123518e("PhotosSocialInteractionElement")).m146496c(C57487b.f228458a.m179601a()).m146494a());
        __socialInteractionElements = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("socialInteractionElements", C46503v.m146498b(C46503v.m146497a(ck3.INSTANCE.m148369a()))).m146486e(listM123530q).m146484c());
        __locationScoutOverlayQuery = listM123518e;
        C46499t.a aVar = new C46499t.a("locationScoutOverlayQuery", C46503v.m146498b(fy1.INSTANCE.m150226a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160849q5()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160863r5()).m146463b(new C46464b0("locationScoutOverlayRequest")).m146462a())).m146486e(listM123518e).m146484c());
        f238741e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m187528a() {
        return __root;
    }
}
