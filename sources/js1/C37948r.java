package js1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import ge.EgdsButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import qr1.C62963h;
import wr1.C80807d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: SendMessageButton.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lge/m1;", "button", "", "isButtonEnabled", "Lkotlin/Function0;", "", "onClick", "b", "(Lge/m1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: js1.r */
/* loaded from: classes18.dex */
public final class C37948r {
    /* renamed from: b */
    public static final void m113750b(final EgdsButton egdsButton, final boolean z14, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1618698511);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1618698511, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.SendMessageButton (SendMessageButton.kt:25)");
            }
            if (egdsButton != null) {
                interfaceC3048aMo12172C.mo12271u(-2024351138);
                String accessibility = egdsButton.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                boolean z15 = false;
                if (StringsKt.m130339n0(accessibility)) {
                    accessibility = C71330i.m223057b(C9130R.string.conv_send_message, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null);
                Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7556b(Modifier.INSTANCE, EnumC2048t0.Max), "SendBtn");
                AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C62963h.m195970k(C80807d.m255702b(egdsButton), "icon__", C18515R.drawable.icon__send, interfaceC3048aMo12172C, 48, 0), accessibility);
                String strM223057b = C71330i.m223057b(C9130R.string.conv_send_message, interfaceC3048aMo12172C, 0);
                if (z14 && !egdsButton.getDisabled()) {
                    z15 = true;
                }
                EGDSButtonKt.m45619h(tertiary, onClick, modifierM15206a, iconOnly, null, strM223057b, false, z15, false, null, accessibility, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 390, 0, 848);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37948r.m113751c(egdsButton, z14, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m113751c(EgdsButton egdsButton, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m113750b(egdsButton, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
