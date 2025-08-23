package lu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.gw1;
import md0.kr1;
import md0.ps1;
import md0.vp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31941s1;

/* compiled from: InsurtechBenefitDialogContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Llu/k;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__benefitSection", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__link", "d", "__testimonial", "e", "__elements", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lu.k */
/* loaded from: classes15.dex */
public final class C45351k {

    /* renamed from: a */
    @NotNull
    public static final C45351k f182197a = new C45351k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __benefitSection;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __link;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __testimonial;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechBenefitSection", C41062e.m123518e("InsurtechBenefitSection")).m146496c(C45357m.f182222a.m143134a()).m146494a());
        __benefitSection = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __link = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechTestimonialSectionTemplate", C41063f.m123530q("InsurtechTestimonialBasicSection", "InsurtechTestimonialSection")).m146496c(C45392x1.f182376a.m143169a()).m146494a());
        __testimonial = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechElement", C41063f.m123530q("EGDSBulletedList", "EGDSOrderedList", "EGDSPlainText", "EGDSStandardLink", "EGDSTextIconList", "EGDSUnorderedList", "InsurTechExperienceDialogTrigger", "InsurtechCheckBoxWrapper", "InsurtechLink", "InsurtechLinkList", "InsurtechNotice", "InsurtechRadioGroupWrapper", "InsurtechSpannableText", "InsurtechTextList", "UIBanner")).m146496c(C45390x.f182371a.m143167a()).m146494a());
        __elements = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("benefitSection", C46503v.m146498b(kr1.INSTANCE.m152862a())).m146486e(listM123530q).m146484c(), new C46499t.a("disclaimer", companion.m149368a()).m146484c(), new C46499t.a("link", vp0.INSTANCE.m161314a()).m146486e(listM123530q2).m146484c(), new C46499t.a("testimonial", gw1.INSTANCE.m150751a()).m146486e(listM123530q3).m146484c(), new C46499t.a("elements", C46503v.m146497a(C46503v.m146498b(ps1.INSTANCE.m155788a()))).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m143128a() {
        return __root;
    }
}
