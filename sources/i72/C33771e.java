package i72;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lt.ContactUsFormError;
import org.jetbrains.annotations.NotNull;
import wb3.EnumC79141d;

/* compiled from: ContactUsErrorView.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Llt/w0;", "errorView", "", "b", "(Llt/w0;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i72.e */
/* loaded from: classes19.dex */
public final class C33771e {
    /* renamed from: b */
    public static final void m100443b(@NotNull final ContactUsFormError errorView, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(errorView, "errorView");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1255248436);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(errorView) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1255248436, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsErrorView (ContactUsErrorView.kt:13)");
            }
            C18432h.m45947j(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Contact Us Error"), null, errorView.getErrorTitle(), errorView.getErrorMessage(), Integer.valueOf(C18515R.drawable.icon__error), null, EnumC79141d.f325973f, interfaceC3048aMo12172C, 1572870, 34);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33771e.m100444c(errorView, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m100444c(ContactUsFormError contactUsFormError, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100443b(contactUsFormError, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
