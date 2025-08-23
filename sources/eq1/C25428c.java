package eq1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import z20.AdTransparencyTrigger;

/* compiled from: AdTransparencyErrorView.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lz20/d$b;", "adTransparencySkeleton", "", "refreshCount", "Lkotlin/Function0;", "", "onRefresh", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lz20/d$b;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eq1.c */
/* loaded from: classes18.dex */
public final class C25428c {
    /* renamed from: c */
    public static final void m75383c(@NotNull final AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencySkeleton, final int i14, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int iIntValue;
        String exceededAttemptsMessage;
        InterfaceC3048a interfaceC3048a2;
        UiPrimaryButton uiPrimaryButton;
        final Function0<Unit> onRefresh = function0;
        Intrinsics.checkNotNullParameter(adTransparencySkeleton, "adTransparencySkeleton");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1392500386);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(adTransparencySkeleton) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onRefresh) ? 256 : 128;
        }
        int i17 = i16;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1392500386, i17, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.AdTransparencyErrorView (AdTransparencyErrorView.kt:30)");
            }
            String exceededAttemptsMessage2 = adTransparencySkeleton.getError().getExceededAttemptsMessage();
            if (exceededAttemptsMessage2 == null || exceededAttemptsMessage2.length() == 0) {
                Integer allowedRetryAttempts = adTransparencySkeleton.getError().getAllowedRetryAttempts();
                iIntValue = allowedRetryAttempts != null ? allowedRetryAttempts.intValue() : Integer.MAX_VALUE;
            } else {
                Integer allowedRetryAttempts2 = adTransparencySkeleton.getError().getAllowedRetryAttempts();
                iIntValue = allowedRetryAttempts2 != null ? allowedRetryAttempts2.intValue() : 3;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null), "AdTransparencyErrorBlock");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18470y.m46500a(C18515R.drawable.icon__info, EnumC59867a.f237977h, C3519q2.m15206a(companion, "errorInfoIcon"), null, null, interfaceC3048aMo12172C, 432, 24);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            if (i14 < iIntValue || (exceededAttemptsMessage = adTransparencySkeleton.getError().getExceededAttemptsMessage()) == null) {
                exceededAttemptsMessage = adTransparencySkeleton.getError().getDescription();
            }
            C18465v0.m46468a(exceededAttemptsMessage, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a2, i18)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-892554216);
            if (i14 < iIntValue) {
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "retryButton");
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340252f);
                AdTransparencyTrigger.Button button = adTransparencySkeleton.getError().getButton();
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, null, (button == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary(), false, false, false, null, 122, null);
                interfaceC3048a2.mo12271u(-892542243);
                boolean z14 = (i17 & 896) == 256;
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    onRefresh = function0;
                    objMo12199O = new Function0() { // from class: eq1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25428c.m75384d(onRefresh);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                } else {
                    onRefresh = function0;
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a2, null, interfaceC3048a2, 384, 8);
            } else {
                onRefresh = function0;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25428c.m75385e(adTransparencySkeleton, i14, onRefresh, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m75384d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m75385e(AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencyOverlaySkeleton, int i14, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75383c(adTransparencyOverlaySkeleton, i14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
