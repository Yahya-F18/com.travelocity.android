package p743xk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48531j1;
import md0.ef1;
import md0.fq0;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31960x1;

/* compiled from: ActivityReviewSummarySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxk/r0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__averageScore", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__reviewSuperlative", "d", "__disclaimer", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk.r0 */
/* loaded from: classes13.dex */
public final class C83110r0 {

    /* renamed from: a */
    @NotNull
    public static final C83110r0 f343059a = new C83110r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __averageScore;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSuperlative;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f343064f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText"));
        C31960x1 c31960x1 = C31960x1.f120128a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31960x1.m94647a()).m146494a());
        __averageScore = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c31960x1.m94647a()).m146494a());
        __reviewSuperlative = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityDisclaimerDialog", C41062e.m123518e("ActivityDisclaimerDialog")).m146496c(C83099m.f343002a.m262308a()).m146494a());
        __disclaimer = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("averageScore", C46503v.m146498b(fq0.INSTANCE.m150115a())).m146486e(listM123530q).m146484c(), new C46499t.a("reviewSuperlative", zp0.INSTANCE.m163516a()).m146486e(listM123530q2).m146484c(), new C46499t.a("disclaimer", C48531j1.INSTANCE.m151903a()).m146486e(listM123530q3).m146484c(), new C46499t.a("reviewCountMessage", companion.m149368a()).m146484c());
        f343064f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m262319a() {
        return __root;
    }
}
