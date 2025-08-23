package p215en;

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
import md0.if0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationCardMediaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Len/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__images", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onDestinationRecommendationCardImages", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.t */
/* loaded from: classes14.dex */
public final class C25221t {

    /* renamed from: a */
    @NotNull
    public static final C25221t f90787a = new C25221t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __images;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDestinationRecommendationCardImages;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("DestinationRecommendationCardImage", C41062e.m123518e("DestinationRecommendationCardImage"));
        C25219s c25219s = C25219s.f90778a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c25219s.m74888a()).m146494a());
        __images = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("images", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(if0.INSTANCE.m151588a())))).m146486e(listM123530q).m146484c());
        __onDestinationRecommendationCardImages = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationCardImage", C41062e.m123518e("DestinationRecommendationCardImage")).m146496c(c25219s.m74888a()).m146494a(), new C46501u.a("DestinationRecommendationCardImages", C41062e.m123518e("DestinationRecommendationCardImages")).m146496c(listM123518e).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74890a() {
        return __root;
    }
}
