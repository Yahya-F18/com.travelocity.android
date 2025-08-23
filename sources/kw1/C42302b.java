package kw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hw1.C33192f;
import iw1.InterfaceC35680d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lw1.AbstractC45496f0;
import lw1.AbstractC45507q;
import lw1.C45490c0;
import lw1.C45493e;
import lw1.C45502l;
import lw1.C45504n;
import lw1.C45511u;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileContactInformationFormContent;

/* compiled from: UniversalProfileContactFormSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lkw1/b;", "", "Liw1/d;", "formActionHandler", "Lhw1/f;", "fieldFactory", "<init>", "(Liw1/d;Lhw1/f;)V", "Ltm/g4;", "data", "Llw1/q;", "Llw1/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/g4;)Llw1/q;", "Liw1/d;", "b", "Lhw1/f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw1.b */
/* loaded from: classes18.dex */
public final class C42302b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35680d formActionHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C33192f fieldFactory;

    public C42302b(@NotNull InterfaceC35680d formActionHandler, @NotNull C33192f fieldFactory) {
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        this.formActionHandler = formActionHandler;
        this.fieldFactory = fieldFactory;
    }

    /* renamed from: a */
    public final AbstractC45507q<? extends AbstractC45496f0> m133254a(UniversalProfileContactInformationFormContent data) {
        if ((data != null ? data.getUniversalProfilePhoneField() : null) != null) {
            return new C45511u(data.getUniversalProfilePhoneField(), this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfilePhoneView() : null) != null) {
            return new C45490c0(data.getUniversalProfilePhoneView(), this.formActionHandler, this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfileEmergencyContactField() : null) != null) {
            return new C45504n(data.getUniversalProfileEmergencyContactField(), this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfileEmailView() : null) != null) {
            return new C45502l(data.getUniversalProfileEmailView(), this.formActionHandler);
        }
        if ((data != null ? data.getUniversalProfileAddressField() : null) != null) {
            return new C45493e(data.getUniversalProfileAddressField(), this.fieldFactory);
        }
        return null;
    }
}
