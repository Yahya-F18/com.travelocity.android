package or1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import re.IconFragment;
import s72.C68031g;
import s72.C68032h;

/* compiled from: Icon.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lre/kx;", "Lmd0/uh1;", "sizeOverride", "", "descriptionOverride", "Lqr1/d;", "d", "(Lre/kx;Lmd0/uh1;Ljava/lang/String;)Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "", "b", "(Lre/kx;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: or1.b */
/* loaded from: classes18.dex */
public final class C58274b {
    /* renamed from: b */
    public static final void m182300b(@NotNull final IconFragment icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2080557906);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2080557906, i15, -1, "com.eg.shareduicomponents.common.utils.EGDSIcon (Icon.kt:40)");
            }
            Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048aMo12172C, 0, 1);
            if (numM195972m != null) {
                C18470y.m46503d(numM195972m.intValue(), C68031g.m213507b(icon.getSize()), null, icon.getDescription(), C68032h.m213511b(icon.getTheme()).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: or1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58274b.m182301c(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m182301c(IconFragment iconFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182300b(iconFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final C62959d m182302d(@NotNull IconFragment iconFragment, uh1 uh1Var, String str) {
        Intrinsics.checkNotNullParameter(iconFragment, "<this>");
        String token = iconFragment.getToken();
        if (token.length() <= 0) {
            token = null;
        }
        if (token == null) {
            token = "icon__" + iconFragment.getId();
        }
        String str2 = token;
        String str3 = !(str == null || StringsKt.m130339n0(str)) ? str : null;
        if (uh1Var == null && (uh1Var = iconFragment.getSize()) == null) {
            uh1Var = uh1.MEDIUM;
        }
        uh1 uh1Var2 = uh1Var;
        wh1 theme = iconFragment.getTheme();
        if (theme == null) {
            theme = wh1.UNKNOWN__;
        }
        return new C62959d(str2, str3, uh1Var2, theme, iconFragment.getSpotLight(), null, 32, null);
    }

    /* renamed from: e */
    public static /* synthetic */ C62959d m182303e(IconFragment iconFragment, uh1 uh1Var, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uh1Var = null;
        }
        if ((i14 & 2) != 0) {
            str = iconFragment.getDescription();
        }
        return m182302d(iconFragment, uh1Var, str);
    }
}
