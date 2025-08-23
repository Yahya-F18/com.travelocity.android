package mc;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43451g2;
import lc.C43460h2;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48186hc;
import md0.ef1;
import md0.sd2;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenerateAffiliatesVideoUploadUrlMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lmc/s;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__generateAffiliatesVideoUploadUrl", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mc.s */
/* loaded from: classes12.dex */
public final class C46615s {

    /* renamed from: a */
    @NotNull
    public static final C46615s f187343a = new C46615s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __generateAffiliatesVideoUploadUrl;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f187346d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("AffiliatesGenerateVideoUploadUrlSuccessResponse", C41062e.m123518e("AffiliatesGenerateVideoUploadUrlSuccessResponse")).m146496c(C43460h2.f173788a.m136864a()).m146494a(), new C46501u.a("AffiliatesGenerateVideoUploadUrlFailureResponse", C41062e.m123518e("AffiliatesGenerateVideoUploadUrlFailureResponse")).m146496c(C43451g2.f173727a.m136855a()).m146494a());
        __generateAffiliatesVideoUploadUrl = listM123530q;
        C46499t.a aVar = new C46499t.a("generateAffiliatesVideoUploadUrl", C46503v.m146498b(C48186hc.INSTANCE.m150996a()));
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157632F1()).m146463b(new C46464b0("clientContext")).m146462a(), new C46491p.a(companion.m157639G1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157646H1()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c());
        f187346d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m146850a() {
        return __root;
    }
}
