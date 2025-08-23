package p288he;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import je.C36542c;
import je.C36553n;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.en0;
import md0.hq4;
import md0.qr0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTypeaheadInputFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lhe/q2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__typeaheadInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__validations", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: he.q2 */
/* loaded from: classes12.dex */
public final class C31934q2 {

    /* renamed from: a */
    @NotNull
    public static final C31934q2 f120019a = new C31934q2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __typeaheadInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TypeaheadInfo", C41062e.m123518e("TypeaheadInfo")).m146496c(C36553n.f140197a.m109188a()).m146494a());
        __typeaheadInfo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInputValidation", C41063f.m123530q("DurationSpanInputValidation", "EGDSMaxLengthInputValidation", "EGDSMinLengthInputValidation", "EGDSRangeInputValidation", "EGDSRegexInputValidation", "EGDSRequiredInputValidation", "EGDSSameValueInputValidation", "EGDSTravelersInputValidation", "IdentityCommonWordsValidation", "IdentityForbiddenInputsValidation", "IdentityRegexCustomValidation", "MinValueInputValidation", "MultiEmailValidation", "PasswordWithStrengthMeterCustomInputValidation", "PaymentAllowedBrandValidation", "PaymentCardExpirationDateValidation", "PaymentCardNumberLuhnValidation", "ScheduledDateRangeValidation", "SingleEmailValidation", "TripsUIMultiEmailValidation")).m146496c(C36542c.f140156a.m109177a()).m146494a());
        __validations = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("instructions", companion.m149368a()).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("placeholder", companion.m149368a()).m146484c(), new C46499t.a("renderType", qr0.INSTANCE.m156354a()).m146484c(), new C46499t.a("required", ye1.INSTANCE.m162790a()).m146482a("isRequired").m146484c(), new C46499t.a("typeaheadInfo", C46503v.m146498b(hq4.INSTANCE.m151202a())).m146486e(listM123530q).m146484c(), new C46499t.a("typeaheadPlaceholder", companion.m149368a()).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(en0.INSTANCE.m149504a()))).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m94621a() {
        return __root;
    }
}
