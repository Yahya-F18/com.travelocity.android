package p514pj;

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
import md0.z62;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31960x1;

/* compiled from: LoyaltyRewardsAdditionalInformationsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lpj/o;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__subtitles", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cards", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pj.o */
/* loaded from: classes13.dex */
public final class C60299o {

    /* renamed from: a */
    @NotNull
    public static final C60299o f239740a = new C60299o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subtitles;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f239744e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a());
        __subtitles = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyRewardsAdditionalInformation", C41062e.m123518e("LoyaltyRewardsAdditionalInformation")).m146496c(C60297n.f239730a.m188209a()).m146494a());
        __cards = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("subtitles", C46503v.m146497a(C46503v.m146498b(zp0.INSTANCE.m163516a()))).m146486e(listM123530q).m146484c(), new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(z62.INSTANCE.m163248a())))).m146486e(listM123530q2).m146484c());
        f239744e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m188211a() {
        return __root;
    }
}
