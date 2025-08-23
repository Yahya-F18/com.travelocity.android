package hk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.ig3;
import md0.pf3;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormInputSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lhk/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__inputComponent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__validations", "d", "__actions", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk.j */
/* loaded from: classes13.dex */
public final class C32285j {

    /* renamed from: a */
    @NotNull
    public static final C32285j f121354a = new C32285j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inputComponent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f121359f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SmartFormSelectInputComponent", C41062e.m123518e("SmartFormSelectInputComponent")).m146496c(C32297v.f121413a.m95626a()).m146494a(), new C46501u.a("SmartFormTextInputComponent", C41062e.m123518e("SmartFormTextInputComponent")).m146496c(C32300y.f121429a.m95629a()).m146494a(), new C46501u.a("SmartFormCheckboxGroupInputComponent", C41062e.m123518e("SmartFormCheckboxGroupInputComponent")).m146496c(C32280e.f121334a.m95609a()).m146494a(), new C46501u.a("SmartFormPhoneNumberInputComponentV2", C41062e.m123518e("SmartFormPhoneNumberInputComponentV2")).m146496c(C32288m.f121369a.m95617a()).m146494a(), new C46501u.a("SmartFormRadioGroupInputComponent", C41062e.m123518e("SmartFormRadioGroupInputComponent")).m146496c(C32292q.f121390a.m95621a()).m146494a(), new C46501u.a("SmartFormTypeaheadInputComponent", C41062e.m123518e("SmartFormTypeaheadInputComponent")).m146496c(C32277b0.f121322a.m95606a()).m146494a());
        __inputComponent = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInputValidation", C41063f.m123530q("DurationSpanInputValidation", "EGDSMaxLengthInputValidation", "EGDSMinLengthInputValidation", "EGDSRangeInputValidation", "EGDSRegexInputValidation", "EGDSRequiredInputValidation", "EGDSSameValueInputValidation", "EGDSTravelersInputValidation", "IdentityCommonWordsValidation", "IdentityForbiddenInputsValidation", "IdentityRegexCustomValidation", "MinValueInputValidation", "MultiEmailValidation", "PasswordWithStrengthMeterCustomInputValidation", "PaymentAllowedBrandValidation", "PaymentCardExpirationDateValidation", "PaymentCardNumberLuhnValidation", "ScheduledDateRangeValidation", "SingleEmailValidation", "TripsUIMultiEmailValidation")).m146496c(C36542c.f140156a.m109177a()).m146494a());
        __validations = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __actions = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("inputComponent", C46503v.m146498b(ig3.INSTANCE.m151612a())).m146486e(listM123530q).m146484c(), new C46499t.a("isVisible", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(en0.INSTANCE.m149504a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(pf3.INSTANCE.m155627a()))).m146486e(listM123518e).m146484c());
        f121359f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m95614a() {
        return __root;
    }
}
