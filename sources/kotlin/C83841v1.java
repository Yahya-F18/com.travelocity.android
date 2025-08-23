package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import ge.EgdsButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import re.CommunicationCenterButton;
import ur1.C76257d;
import vr1.C78271h;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: CommunicationCenterViewDetailsButton.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lre/rg;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lur1/d;", "clickProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/rg;Landroidx/compose/ui/Modifier;Lur1/d;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.v1 */
/* loaded from: classes18.dex */
public final class C83841v1 {
    /* renamed from: c */
    public static final void m263965c(@NotNull final CommunicationCenterButton data, @NotNull final Modifier modifier, @NotNull final C76257d clickProvider, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1359824181);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1359824181, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommunicationCenterViewDetailsButton (CommunicationCenterViewDetailsButton.kt:19)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            EgdsButton egdsButtonM245921h = C78271h.m245921h(data);
            if (egdsButtonM245921h != null) {
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                String primary = egdsButtonM245921h.getPrimary();
                boolean z14 = true;
                boolean z15 = !egdsButtonM245921h.getDisabled();
                CommunicationCenterButton.Button button = data.getButton();
                String accessibility = (button == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getAccessibility();
                interfaceC3048aMo12172C.mo12271u(350254809);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
                if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(clickProvider))) {
                    z14 = false;
                }
                boolean zMo12203Q2 = zMo12203Q | z14 | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xr1.t1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83841v1.m263966d(data, clickProvider, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45619h(secondary, (Function0) objMo12199O, modifier, dVar, primary, null, false, z15, false, null, accessibility, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 3078, 0, 864);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83841v1.m263967e(data, modifier, clickProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m263966d(CommunicationCenterButton communicationCenterButton, C76257d c76257d, Context context) {
        String strM245920g = C78271h.m245920g(communicationCenterButton);
        if (strM245920g != null) {
            c76257d.m238904s(context, strM245920g);
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m263967e(CommunicationCenterButton communicationCenterButton, Modifier modifier, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m263965c(communicationCenterButton, modifier, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
