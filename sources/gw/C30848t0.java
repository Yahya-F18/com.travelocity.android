package gw;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.kr4;
import md0.lj1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityResendCodeButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lgw/t0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw.t0 */
/* loaded from: classes15.dex */
public final class C30848t0 {

    /* renamed from: a */
    @NotNull
    public static final C30848t0 f115348a = new C30848t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f115352e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C30795c2.f115122a.m91886a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentitySendCodeAction", C41062e.m123518e("IdentitySendCodeAction")).m146496c(C30863y0.f115419a.m91954a()).m146494a(), new C46501u.a("IdentitySkipNowAction", C41062e.m123518e("IdentitySkipNowAction")).m146496c(C30786a1.f115078a.m91877a()).m146494a(), new C46501u.a("IdentityVerifyOTPAction", C41062e.m123518e("IdentityVerifyOTPAction")).m146496c(C30819j1.f115232a.m91910a()).m146494a(), new C46501u.a("IdentityResendOTPAction", C41062e.m123518e("IdentityResendOTPAction")).m146496c(C30854v0.f115377a.m91945a()).m146494a(), new C46501u.a("IdentityResendEmailOTPAction", C41062e.m123518e("IdentityResendEmailOTPAction")).m146496c(C30851u0.f115360a.m91942a()).m146494a(), new C46501u.a("IdentityResendSMSOTPAction", C41062e.m123518e("IdentityResendSMSOTPAction")).m146496c(C30857w0.f115392a.m91948a()).m146494a());
        __action = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("button", C46503v.m146498b(kr4.INSTANCE.m152872a())).m146486e(listM123530q).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("timerText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("maxTimerInSeconds", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("action", C46503v.m146498b(lj1.INSTANCE.m153301a())).m146486e(listM123530q2).m146484c());
        f115352e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91939a() {
        return __root;
    }
}
