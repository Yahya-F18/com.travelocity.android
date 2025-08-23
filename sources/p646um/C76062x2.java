package p646um;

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
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileValidationRuleSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lum/x2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onUniversalProfileRegexValidationRule", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onUniversalProfileIntegerRangeValidationRule", "d", "__onUniversalProfileAgeRangeValidationRule", "e", "__onUniversalProfileDependsOnValidationRule", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.x2 */
/* loaded from: classes14.dex */
public final class C76062x2 {

    /* renamed from: a */
    @NotNull
    public static final C76062x2 f308336a = new C76062x2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUniversalProfileRegexValidationRule;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUniversalProfileIntegerRangeValidationRule;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUniversalProfileAgeRangeValidationRule;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUniversalProfileDependsOnValidationRule;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f308342g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileRegexValidationRule", C41062e.m123518e("UniversalProfileRegexValidationRule")).m146496c(C75994g2.f307989a.m238067a()).m146494a());
        __onUniversalProfileRegexValidationRule = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileIntegerRangeValidationRule", C41062e.m123518e("UniversalProfileIntegerRangeValidationRule")).m146496c(C76033q1.f308179a.m238106a()).m146494a());
        __onUniversalProfileIntegerRangeValidationRule = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileAgeRangeValidationRule", C41062e.m123518e("UniversalProfileAgeRangeValidationRule")).m146496c(C76031q.f308172a.m238104a()).m146494a());
        __onUniversalProfileAgeRangeValidationRule = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileDependsOnValidationRule", C41062e.m123518e("UniversalProfileDependsOnValidationRule")).m146496c(C75969a1.f307869a.m238042a()).m146494a());
        __onUniversalProfileDependsOnValidationRule = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("errorMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileRegexValidationRule", C41062e.m123518e("UniversalProfileRegexValidationRule")).m146496c(listM123530q).m146494a(), new C46501u.a("UniversalProfileIntegerRangeValidationRule", C41062e.m123518e("UniversalProfileIntegerRangeValidationRule")).m146496c(listM123530q2).m146494a(), new C46501u.a("UniversalProfileAgeRangeValidationRule", C41062e.m123518e("UniversalProfileAgeRangeValidationRule")).m146496c(listM123530q3).m146494a(), new C46501u.a("UniversalProfileDependsOnValidationRule", C41062e.m123518e("UniversalProfileDependsOnValidationRule")).m146496c(listM123530q4).m146494a());
        f308342g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238135a() {
        return __root;
    }
}
