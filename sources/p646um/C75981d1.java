package p646um;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.ix4;
import md0.iy4;
import md0.pu4;
import md0.ty4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileEmergencyContactFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lum/d1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__contactName", "d", "__phone", "e", "__validation", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.d1 */
/* loaded from: classes14.dex */
public final class C75981d1 {

    /* renamed from: a */
    @NotNull
    public static final C75981d1 f307928a = new C75981d1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contactName;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __phone;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f307934g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileContentHeading", C41062e.m123518e("UniversalProfileContentHeading")).m146496c(C76020n0.f308102a.m238093a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileTextInputField", C41062e.m123518e("UniversalProfileTextInputField")).m146496c(C76046t2.f308248a.m238119a()).m146494a());
        __contactName = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfilePhoneField", C41062e.m123518e("UniversalProfilePhoneField")).m146496c(C75974b2.f307895a.m238047a()).m146494a());
        __phone = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileValidationRule", C41063f.m123530q("UniversalProfileAgeRangeValidationRule", "UniversalProfileDependsOnValidationRule", "UniversalProfileIntegerRangeValidationRule", "UniversalProfileMinDateValidationRule", "UniversalProfileRegexValidationRule")).m146496c(C76062x2.f308336a.m238135a()).m146494a());
        __validation = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(pu4.INSTANCE.m155830a())).m146486e(listM123530q).m146484c(), new C46499t.a("contactName", C46503v.m146498b(iy4.INSTANCE.m151856a())).m146486e(listM123530q2).m146484c(), new C46499t.a(ULScreensKt.PHONE, C46503v.m146498b(ix4.INSTANCE.m151844a())).m146486e(listM123530q3).m146484c(), new C46499t.a("validation", C46503v.m146497a(C46503v.m146498b(ty4.INSTANCE.m158849a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("universalProfileIdentifier", companion.m149368a()).m146484c());
        f307934g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238054a() {
        return __root;
    }
}
