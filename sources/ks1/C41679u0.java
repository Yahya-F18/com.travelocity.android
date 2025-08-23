package ks1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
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
import re.CommunicationCenterMessageFragment;
import ur1.C76257d;
import vr1.C78265b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: CTAButton.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lre/dh$d;", "ctaButton", "", "isInverse", "Lur1/d;", "clickProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/dh$d;ZLur1/d;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.u0 */
/* loaded from: classes18.dex */
public final class C41679u0 {
    /* renamed from: c */
    public static final void m131375c(@NotNull final CommunicationCenterMessageFragment.CallToActionButton ctaButton, final boolean z14, @NotNull final C76257d clickProvider, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1869437679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ctaButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1869437679, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.CTAButton (CTAButton.kt:22)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            CommunicationCenterButton.Button buttonM245834c = C78265b.m245834c(ctaButton);
            AbstractC82441k secondary = Intrinsics.m123810e(buttonM245834c != null ? buttonM245834c.get__typename() : null, "UISecondaryButton") ? new AbstractC82441k.Secondary(EnumC82438h.f340252f) : new AbstractC82441k.Primary(EnumC82438h.f340252f);
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
            AbstractC82441k abstractC82441k = secondary;
            String strM245832a = C78265b.m245832a(ctaButton);
            String strM245835d = C78265b.m245835d(ctaButton);
            interfaceC3048aMo12172C.mo12271u(1920349647);
            boolean zMo12203Q = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(clickProvider))) | interfaceC3048aMo12172C.mo12203Q(ctaButton) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ks1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41679u0.m131376d(ctaButton, clickProvider, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45619h(abstractC82441k, (Function0) objMo12199O, modifierM7352o, null, strM245832a, null, z14, false, false, null, strM245835d, interfaceC3048aMo12172C, (i15 << 15) & 3670016, 0, 936);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41679u0.m131377e(ctaButton, z14, clickProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m131376d(CommunicationCenterMessageFragment.CallToActionButton callToActionButton, C76257d c76257d, Context context) {
        String strM245833b = C78265b.m245833b(callToActionButton);
        if (strM245833b != null) {
            c76257d.m238889d(context, strM245833b);
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m131377e(CommunicationCenterMessageFragment.CallToActionButton callToActionButton, boolean z14, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m131375c(callToActionButton, z14, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
