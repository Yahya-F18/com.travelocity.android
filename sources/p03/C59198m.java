package p03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81300h0;
import x03.C81305i0;
import x03.C81320l0;
import x03.C81369v;

/* compiled from: EgdsNumberInputFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lp03/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__validations", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.m */
/* loaded from: classes3.dex */
public final class C59198m {

    /* renamed from: a */
    @NotNull
    public static final C59198m f235376a = new C59198m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("EGDSInputValidation", C41063f.m123530q("DurationSpanInputValidation", "EGDSMaxLengthInputValidation", "EGDSMinLengthInputValidation", "EGDSRangeInputValidation", "EGDSRegexInputValidation", "EGDSRequiredInputValidation", "EGDSSameValueInputValidation", "EGDSTravelersInputValidation", "IdentityCommonWordsValidation", "IdentityForbiddenInputsValidation", "IdentityRegexCustomValidation", "MinValueInputValidation", "MultiEmailValidation", "PasswordWithStrengthMeterCustomInputValidation", "PaymentAllowedBrandValidation", "PaymentCardExpirationDateValidation", "PaymentCardNumberLuhnValidation", "ScheduledDateRangeValidation", "SingleEmailValidation", "TripsUIMultiEmailValidation")).m146496c(C59225s2.f235458a.m185193a()).m146494a());
        __validations = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("egdsElementId", companion.m257161a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("errorMessage", companion.m257161a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("instructions", companion.m257161a()).m146484c();
        C81305i0.Companion companion2 = C81305i0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("max", companion2.m257105a()).m146484c(), new C46499t.a("min", companion2.m257105a()).m146484c(), new C46499t.a("placeholder", companion.m257161a()).m146484c(), new C46499t.a("readOnly", C46503v.m146498b(C81300h0.INSTANCE.m257083a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m257161a()).m146482a("stringLabelNullable").m146484c(), new C46499t.a("step", companion2.m257105a()).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(C81369v.INSTANCE.m257301a()))).m146486e(listM123530q).m146484c(), new C46499t.a("value", companion.m257161a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185166a() {
        return __root;
    }
}
