package t30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import je.C36542c;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.en0;
import md0.jn0;
import md0.pw3;
import md0.th1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31948u0;
import p405le.C43680x;

/* compiled from: TripsValidatedInputSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lt30/i5;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__labelTemplate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__leftIcon", "d", "__rightIcon", "e", "__validations", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.i5 */
/* loaded from: classes16.dex */
public final class C71488i5 {

    /* renamed from: a */
    @NotNull
    public static final C71488i5 f286509a = new C71488i5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __labelTemplate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSLocalizedText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText")).m146496c(C31948u0.f120086a.m94635a()).m146494a());
        __labelTemplate = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __leftIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __rightIcon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInputValidation", C41063f.m123530q("DurationSpanInputValidation", "EGDSMaxLengthInputValidation", "EGDSMinLengthInputValidation", "EGDSRangeInputValidation", "EGDSRegexInputValidation", "EGDSRequiredInputValidation", "EGDSSameValueInputValidation", "EGDSTravelersInputValidation", "IdentityCommonWordsValidation", "IdentityForbiddenInputsValidation", "IdentityRegexCustomValidation", "MinValueInputValidation", "MultiEmailValidation", "PasswordWithStrengthMeterCustomInputValidation", "PaymentAllowedBrandValidation", "PaymentCardExpirationDateValidation", "PaymentCardNumberLuhnValidation", "ScheduledDateRangeValidation", "SingleEmailValidation", "TripsUIMultiEmailValidation")).m146496c(C36542c.f140156a.m109177a()).m146494a());
        __validations = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("egdsElementId", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("instructions", companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("labelTemplate", jn0.INSTANCE.m152239a()).m146486e(listM123530q).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("leftIcon", companion2.m158586a()).m146486e(listM123530q2).m146484c(), new C46499t.a("placeholder", companion.m149368a()).m146484c(), new C46499t.a("inputType", pw3.INSTANCE.m155861a()).m146484c(), new C46499t.a("required", ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("rightIcon", companion2.m158586a()).m146486e(listM123530q3).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(en0.INSTANCE.m149504a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223373a() {
        return __root;
    }
}
