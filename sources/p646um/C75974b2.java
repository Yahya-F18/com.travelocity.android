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
import md0.at4;
import md0.ef1;
import md0.gt4;
import md0.gx4;
import md0.pu4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfilePhoneFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lum/b2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__countryCode", "d", "__number", "e", "__smsInfo", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.b2 */
/* loaded from: classes14.dex */
public final class C75974b2 {

    /* renamed from: a */
    @NotNull
    public static final C75974b2 f307895a = new C75974b2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __countryCode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __number;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __smsInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f307901g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileContentHeading", C41062e.m123518e("UniversalProfileContentHeading")).m146496c(C76020n0.f308102a.m238093a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileBasicSelect", C41062e.m123518e("UniversalProfileBasicSelect")).m146496c(C75968a0.f307863a.m238041a()).m146494a());
        __countryCode = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileNumberInputField", C41062e.m123518e("UniversalProfileNumberInputField")).m146496c(C76068z1.f308367a.m238141a()).m146494a());
        __number = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileBasicCheckBox", C41062e.m123518e("UniversalProfileBasicCheckBox")).m146496c(C76043t.f308228a.m238116a()).m146494a());
        __smsInfo = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(pu4.INSTANCE.m155830a())).m146486e(listM123530q).m146484c(), new C46499t.a("countryCode", C46503v.m146498b(gt4.INSTANCE.m150717a())).m146486e(listM123530q2).m146484c(), new C46499t.a("number", C46503v.m146498b(gx4.INSTANCE.m150772a())).m146486e(listM123530q3).m146484c(), new C46499t.a("smsInfo", at4.INSTANCE.m147447a()).m146486e(listM123530q4).m146484c(), new C46499t.a("universalProfileIdentifier", companion.m149368a()).m146484c());
        f307901g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238047a() {
        return __root;
    }
}
