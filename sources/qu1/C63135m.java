package qu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FormModuleDescription.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "", "description", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;Ljava/lang/String;)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qu1.m */
/* loaded from: classes18.dex */
public final class C63135m {

    /* compiled from: FormModuleDescription.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.m$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251845d;

        /* renamed from: e */
        public final /* synthetic */ String f251846e;

        public a(Modifier modifier, String str) {
            this.f251845d = modifier;
            this.f251846e = str;
        }

        /* renamed from: a */
        public final void m196451a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1703786267, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formModuleDescription.<anonymous> (FormModuleDescription.kt:18)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(this.f251845d, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "moduleDescription");
            C18465v0.m46468a(this.f251846e, new AbstractC52073a.c(null, EnumC52075c.f208143n, 0, null, 13, null), modifierM15206a, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196451a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m196450a(@NotNull InterfaceC2252x interfaceC2252x, @NotNull Modifier modifier, String str) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (str == null || StringsKt.m130339n0(str)) {
            return;
        }
        InterfaceC2252x.m8447f(interfaceC2252x, str, null, C76975c.m241306c(1703786267, true, new a(modifier, str)), 2, null);
    }
}
