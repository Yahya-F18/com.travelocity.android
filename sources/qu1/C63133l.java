package qu1;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.CreditCardApplicationFormBenefitHeader;
import re.CreditCardBanner;
import su1.C69730a2;
import su1.C69751g;

/* compiled from: FormHeader.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", OTUXParamsKeys.OT_UX_HEIGHT, "Lre/mm;", "banner", "Lre/yk;", "benefitHeader", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;FLre/mm;Lre/yk;)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qu1.l */
/* loaded from: classes18.dex */
public final class C63133l {

    /* compiled from: FormHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.l$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251839d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardBanner f251840e;

        /* renamed from: f */
        public final /* synthetic */ float f251841f;

        public a(Modifier modifier, CreditCardBanner creditCardBanner, float f14) {
            this.f251839d = modifier;
            this.f251840e = creditCardBanner;
            this.f251841f = f14;
        }

        /* renamed from: a */
        public final void m196448a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(402374390, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formHeader.<anonymous> (FormHeader.kt:18)");
            }
            C69751g.m217801g(this.f251839d, this.f251840e, this.f251841f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196448a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FormHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.l$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251842d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardApplicationFormBenefitHeader f251843e;

        public b(Modifier modifier, CreditCardApplicationFormBenefitHeader creditCardApplicationFormBenefitHeader) {
            this.f251842d = modifier;
            this.f251843e = creditCardApplicationFormBenefitHeader;
        }

        /* renamed from: a */
        public final void m196449a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1095113647, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formHeader.<anonymous>.<anonymous> (FormHeader.kt:27)");
            }
            C69730a2.m217727O(this.f251842d, this.f251843e, null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196449a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m196447a(@NotNull InterfaceC2252x formHeader, @NotNull Modifier modifier, float f14, CreditCardBanner creditCardBanner, CreditCardApplicationFormBenefitHeader creditCardApplicationFormBenefitHeader) {
        Intrinsics.checkNotNullParameter(formHeader, "$this$formHeader");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (creditCardBanner != null) {
            InterfaceC2252x.m8447f(formHeader, String.valueOf(creditCardBanner.hashCode()), null, C76975c.m241306c(402374390, true, new a(modifier, creditCardBanner, f14)), 2, null);
        } else if (creditCardApplicationFormBenefitHeader != null) {
            InterfaceC2252x.m8447f(formHeader, String.valueOf(creditCardApplicationFormBenefitHeader.hashCode()), null, C76975c.m241306c(-1095113647, true, new b(modifier, creditCardApplicationFormBenefitHeader)), 2, null);
        }
    }
}
