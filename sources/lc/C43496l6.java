package lc;

import com.expedia.cars.utils.ReqResponseLog;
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
import md0.C49050lj;
import md0.C49883pj;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesVideoResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Llc/l6;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__affiliatesVideoUploadForm", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.l6 */
/* loaded from: classes12.dex */
public final class C43496l6 {

    /* renamed from: a */
    @NotNull
    public static final C43496l6 f173999a = new C43496l6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesVideoUploadForm;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f174002d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("AffiliatesVideoUploadSuccessResponse", C41062e.m123518e("AffiliatesVideoUploadSuccessResponse")).m146496c(C43520o6.f174125a.m136924a()).m146494a(), new C46501u.a("AffiliatesVideoUploadFailureResponse", C41062e.m123518e("AffiliatesVideoUploadFailureResponse")).m146496c(C43504m6.f174033a.m136908a()).m146494a());
        __affiliatesVideoUploadForm = listM123530q;
        __root = C41062e.m123518e(new C46499t.a("affiliatesVideoUploadForm", C46503v.m146498b(C49883pj.INSTANCE.m155668a())).m146483b(C41062e.m123518e(new C46491p.a(C49050lj.INSTANCE.m153297b()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c());
        f174002d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136900a() {
        return __root;
    }
}
