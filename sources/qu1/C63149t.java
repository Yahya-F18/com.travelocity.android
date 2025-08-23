package qu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18468x;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FormModuleHeading.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/ui/Modifier;", "modifier", "", "heading", "", "isTitlePresent", "isRequired", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZ)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qu1.t */
/* loaded from: classes18.dex */
public final class C63149t {

    /* compiled from: FormModuleHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu1.t$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f251884d;

        /* renamed from: e */
        public final /* synthetic */ boolean f251885e;

        /* renamed from: f */
        public final /* synthetic */ String f251886f;

        /* renamed from: g */
        public final /* synthetic */ boolean f251887g;

        public a(Modifier modifier, boolean z14, String str, boolean z15) {
            this.f251884d = modifier;
            this.f251885e = z14;
            this.f251886f = str;
            this.f251887g = z15;
        }

        /* renamed from: a */
        public final void m196498a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48144E5;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-597203113, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.formModuleHeading.<anonymous> (FormModuleHeading.kt:18)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f251884d, "moduleHeading");
            if (this.f251885e) {
                interfaceC3048a.mo12271u(258907625);
                fM48144E5 = C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(258908457);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            C18468x.m46495a(this.f251886f, C1998d1.m7352o(modifierM15206a, 0.0f, fM48144E5, 0.0f, 0.0f, 13, null), null, this.f251887g, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196498a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m196497a(@NotNull InterfaceC2252x interfaceC2252x, @NotNull Modifier modifier, String str, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (str == null || StringsKt.m130339n0(str)) {
            return;
        }
        InterfaceC2252x.m8447f(interfaceC2252x, str, null, C76975c.m241306c(-597203113, true, new a(modifier, z14, str, z15)), 2, null);
    }
}
