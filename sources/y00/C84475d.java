package y00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import m10.C45893f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.en0;
import md0.ye1;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSNumberInputFieldFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Ly00/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__validations", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y00.d */
/* loaded from: classes15.dex */
public final class C84475d {

    /* renamed from: a */
    @NotNull
    public static final C84475d f348142a = new C84475d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f348145d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInputValidation", C41063f.m123530q("DurationSpanInputValidation", "EGDSMaxLengthInputValidation", "EGDSMinLengthInputValidation", "EGDSRangeInputValidation", "EGDSRegexInputValidation", "EGDSRequiredInputValidation", "EGDSSameValueInputValidation", "EGDSTravelersInputValidation", "IdentityCommonWordsValidation", "IdentityForbiddenInputsValidation", "IdentityRegexCustomValidation", "MinValueInputValidation", "MultiEmailValidation", "PasswordWithStrengthMeterCustomInputValidation", "PaymentAllowedBrandValidation", "PaymentCardExpirationDateValidation", "PaymentCardNumberLuhnValidation", "ScheduledDateRangeValidation", "SingleEmailValidation", "TripsUIMultiEmailValidation")).m146496c(C45893f.f184316a.m144599a()).m146494a());
        __validations = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("egdsElementId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("errorMessage", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("instructions", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c();
        ze1.Companion companion2 = ze1.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("max", companion2.m163346a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("min", companion2.m163346a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("placeholder", companion.m149368a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("step", companion2.m163346a()).m146484c();
        ye1.Companion companion3 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a("readOnly", C46503v.m146498b(companion3.m162790a())).m146484c(), new C46499t.a("required", companion3.m162790a()).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(en0.INSTANCE.m149504a()))).m146486e(listM123530q).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f348145d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m265966a() {
        return __root;
    }
}
