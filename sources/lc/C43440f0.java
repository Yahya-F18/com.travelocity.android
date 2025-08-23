package lc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50229r7;
import md0.ef1;
import md0.jl0;
import org.jetbrains.annotations.NotNull;
import p288he.C31961y;

/* compiled from: AffiliatesCheckboxSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llc/f0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__checkbox", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__offAction", "d", "__onAction", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.f0 */
/* loaded from: classes12.dex */
public final class C43440f0 {

    /* renamed from: a */
    @NotNull
    public static final C43440f0 f173678a = new C43440f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkbox;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f173683f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCheckBox", C41063f.m123530q("DirectFeedbackCheckbox", "EGDSBasicCheckBox", "FlightsActionCheckbox")).m146496c(C31961y.f120130a.m94648a()).m146494a());
        __checkbox = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesCheckboxAction", C41063f.m123530q("AffiliatesCreateCustomLinkWithDatesAction", "AffiliatesCreateCustomLinkWithoutDatesAction"));
        C43431e0 c43431e0 = C43431e0.f173629a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43431e0.m136835a()).m146494a());
        __offAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCheckboxAction", C41063f.m123530q("AffiliatesCreateCustomLinkWithDatesAction", "AffiliatesCreateCustomLinkWithoutDatesAction")).m146496c(c43431e0.m136835a()).m146494a());
        __onAction = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("checkbox", C46503v.m146498b(jl0.INSTANCE.m152214a())).m146486e(listM123530q).m146484c();
        C50229r7.Companion companion2 = C50229r7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("offAction", C46503v.m146498b(companion2.m156618a())).m146486e(listM123530q2).m146484c(), new C46499t.a("onAction", C46503v.m146498b(companion2.m156618a())).m146486e(listM123530q3).m146484c());
        f173683f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136844a() {
        return __root;
    }
}
