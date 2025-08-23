package p534qc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43508n2;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C49605o7;
import md0.C50869uc;
import md0.EnumC49815p7;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesToolboxMenuFailureResponseFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lqc/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__affiliatesCheckFailure", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionAnalytics", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qc.a */
/* loaded from: classes12.dex */
public final class C62188a {

    /* renamed from: a */
    @NotNull
    public static final C62188a f247517a = new C62188a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesCheckFailure;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f247521e;

    static {
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(ProductTemplateFailureEventKeys.FAILURE_TYPE, C46503v.m146498b(EnumC49815p7.INSTANCE.m155443a())).m146484c());
        __affiliatesCheckFailure = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("AffiliatesImpressionAnalyticEvent", C41062e.m123518e("AffiliatesImpressionAnalyticEvent")).m146496c(C43508n2.f174054a.m136912a()).m146494a());
        __impressionAnalytics = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("affiliatesCheckFailure", C49605o7.INSTANCE.m154884a()).m146486e(listM123518e).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50869uc.INSTANCE.m159077a())))).m146486e(listM123530q).m146484c());
        f247521e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m193762a() {
        return __root;
    }
}
