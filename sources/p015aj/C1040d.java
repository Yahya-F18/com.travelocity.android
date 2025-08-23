package p015aj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.jq0;
import md0.pw2;
import md0.up0;
import org.jetbrains.annotations.NotNull;
import p288he.C31886e2;
import p288he.C31937r1;

/* compiled from: ProductBenefitsSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Laj/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badges", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__summary", "d", "__benefitBadges", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aj.d */
/* loaded from: classes13.dex */
public final class C1040d {

    /* renamed from: a */
    @NotNull
    public static final C1040d f5572a = new C1040d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __benefitBadges;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f5577f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __badges = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextListItem", C41063f.m123530q("EarnMessageContainerListItem", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem", "FlightsTextContainerListItem", "HomeTextLinkListItem", "LodgingStylizedTextWithMarkListItem", "MishopUITextContainerListItem")).m146496c(C31886e2.f119864a.m94573a()).m146494a());
        __summary = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductBadge", C41063f.m123530q("EGDSLoyaltyBadge", "EGDSStandardBadge")).m146496c(C1039c.f5567a.m3401a()).m146494a());
        __benefitBadges = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("badges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(up0.INSTANCE.m159273a())))).m146486e(listM123530q).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jq0.INSTANCE.m152278a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("benefitBadges", C46503v.m146497a(C46503v.m146498b(pw2.INSTANCE.m155856a()))).m146486e(listM123530q3).m146484c());
        f5577f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3402a() {
        return __root;
    }
}
