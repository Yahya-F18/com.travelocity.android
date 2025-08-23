package qu1;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FormTitle.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "", "title", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;Ljava/lang/String;)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qu1.t0 */
/* loaded from: classes18.dex */
public final class C63150t0 {

    /* compiled from: FormTitle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.t0$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251888d;

        /* renamed from: e */
        public final /* synthetic */ String f251889e;

        public a(Modifier modifier, String str) {
            this.f251888d = modifier;
            this.f251889e = str;
        }

        /* renamed from: a */
        public final void m196500a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1585150694, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formTitle.<anonymous>.<anonymous> (FormTitle.kt:16)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f251888d, "formTitle");
            C18465v0.m46468a(this.f251889e, new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null), modifierM15206a, 0, 0, null, interfaceC3048a, AbstractC52073a.f.f208130f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196500a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m196499a(@NotNull InterfaceC2252x interfaceC2252x, @NotNull Modifier modifier, String str) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (str != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, str, null, C76975c.m241306c(1585150694, true, new a(modifier, str)), 2, null);
        }
    }
}
