package lc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C49854pe;
import md0.bf1;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesPaginationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Llc/v3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__prevButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__nextButton", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.v3 */
/* loaded from: classes12.dex */
public final class C43573v3 {

    /* renamed from: a */
    @NotNull
    public static final C43573v3 f174458a = new C43573v3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prevButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f174462e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesPagingButton", C41062e.m123518e("AffiliatesPagingButton"));
        C43581w3 c43581w3 = C43581w3.f174504a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43581w3.m136985a()).m146494a());
        __prevButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesPagingButton", C41062e.m123518e("AffiliatesPagingButton")).m146496c(c43581w3.m136985a()).m146494a());
        __nextButton = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("pageSize", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c();
        C49854pe.Companion companion2 = C49854pe.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("prevButton", C46503v.m146498b(companion2.m155601a())).m146486e(listM123530q).m146484c(), new C46499t.a("nextButton", C46503v.m146498b(companion2.m155601a())).m146486e(listM123530q2).m146484c(), new C46499t.a("labelStartPlaceHolder", companion.m149368a()).m146484c(), new C46499t.a("labelEndPlaceHolder", companion.m149368a()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c());
        f174462e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136977a() {
        return __root;
    }
}
