package jw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hw1.C33192f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lw1.AbstractC45496f0;
import lw1.AbstractC45507q;
import lw1.C45485a;
import lw1.C45489c;
import lw1.C45499i;
import lw1.C45508r;
import lw1.C45509s;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileBasicInformationFormContent;

/* compiled from: UniversalProfileBasicFormSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Ljw1/a;", "", "Lhw1/f;", "fieldFactory", "<init>", "(Lhw1/f;)V", "Ltm/k2;", "data", "Llw1/q;", "Llw1/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/k2;)Llw1/q;", "Lhw1/f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jw1.a */
/* loaded from: classes18.dex */
public final class C38319a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C33192f fieldFactory;

    public C38319a(@NotNull C33192f fieldFactory) {
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        this.fieldFactory = fieldFactory;
    }

    /* renamed from: a */
    public final AbstractC45507q<? extends AbstractC45496f0> m114670a(UniversalProfileBasicInformationFormContent data) {
        if ((data != null ? data.getUniversalProfileNameField() : null) != null) {
            return new C45508r(data.getUniversalProfileNameField(), this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfileAboutYouField() : null) != null) {
            return new C45485a(data.getUniversalProfileAboutYouField(), this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfileDateOfBirthField() : null) != null) {
            return new C45499i(data.getUniversalProfileDateOfBirthField(), this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfileGenderField() : null) != null) {
            return new C45509s(data.getUniversalProfileGenderField(), this.fieldFactory);
        }
        if ((data != null ? data.getUniversalProfileAccessibilityNeedsField() : null) != null) {
            return new C45489c(data.getUniversalProfileAccessibilityNeedsField(), this.fieldFactory);
        }
        return null;
    }
}
