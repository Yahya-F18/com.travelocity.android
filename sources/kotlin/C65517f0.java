package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: AffiliateUploadVideoErrorBanner.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "heading", "errorDescription", "", "b", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj1.f0 */
/* loaded from: classes18.dex */
public final class C65517f0 {
    /* renamed from: b */
    public static final void m204982b(final String str, @NotNull final String errorDescription, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1854997450);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorDescription) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1854997450, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ErrorBanner (AffiliateUploadVideoErrorBanner.kt:18)");
            }
            int i16 = i15;
            AbstractC79142e.b bVar = new AbstractC79142e.b(EnumC79139b.f325966e);
            int i17 = C18515R.drawable.icon__error;
            EnumC79141d enumC79141d = EnumC79141d.f325973f;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            int i19 = i16 << 6;
            C18432h.m45947j(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 5, null), "uploadVideoErrorBanner"), bVar, str, errorDescription, Integer.valueOf(i17), null, enumC79141d, interfaceC3048aMo12172C, (AbstractC79142e.b.f325980c << 3) | 1572864 | (i19 & 896) | (i19 & 7168), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65517f0.m204983c(str, errorDescription, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m204983c(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204982b(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
