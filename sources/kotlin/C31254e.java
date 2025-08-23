package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import f22.InterfaceC26297a;
import i22.C33536c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import y12.ExperimentalAnalytics;
import y12.ExperimentalButton;
import y12.ExperimentalLink;
import y12.Icon;
import z12.C86512i;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ly12/o;", "buttonData", "Lf22/a;", "viewModel", "", "e", "(Ly12/o;Lf22/a;Landroidx/compose/runtime/a;I)V", "Ly12/p;", "linkData", "Lxb3/f;", "k", "(Ly12/p;Landroidx/compose/runtime/a;I)Lxb3/f;", "", "iconResource", "j", "(Ly12/p;I)Lxb3/f;", "", TextNodeElement.JSON_PROPERTY_TEXT, "l", "(Ljava/lang/String;)Lxb3/f;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h22.e */
/* loaded from: classes19.dex */
public final class C31254e {
    /* renamed from: e */
    public static final void m93155e(@NotNull final ExperimentalButton buttonData, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1114516975);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(buttonData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1114516975, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.common.Button (Button.kt:22)");
            }
            String text = buttonData.getAction().getData().getText();
            boolean z14 = false;
            AbstractC82436f abstractC82436fM93161k = m93161k(buttonData.getAction().getData(), interfaceC3048aMo12172C, 0);
            if (abstractC82436fM93161k == null) {
                abstractC82436fM93161k = AbstractC82436f.d.f340245d;
            }
            AbstractC82436f abstractC82436f = abstractC82436fM93161k;
            if (StringsKt.m130339n0(text) && Intrinsics.m123810e(abstractC82436f, AbstractC82436f.d.f340245d)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h22.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C31254e.m93156f(buttonData, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean isFullWidth = buttonData.getIsFullWidth();
            interfaceC3048aMo12172C.mo12271u(1763545932);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: h22.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31254e.m93157g((Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM99623h = C33536c.m99623h(companion, isFullWidth, (Function1) objMo12199O, null, 4, null);
            AbstractC82441k abstractC82441kM271483b = C86512i.m271483b(buttonData.getType(), EnumC82438h.f340253g);
            interfaceC3048aMo12172C.mo12271u(1763552014);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(buttonData);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                z14 = true;
            }
            boolean z15 = zMo12203Q | z14;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: h22.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31254e.m93158h(buttonData, viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(abstractC82441kM271483b, (Function0) objMo12199O2, modifierM99623h, abstractC82436f, text, null, false, false, false, null, interfaceC3048aMo12172C, 0, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: h22.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31254e.m93159i(buttonData, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m93156f(ExperimentalButton experimentalButton, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93155e(experimentalButton, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Modifier m93157g(Modifier applyWhen) {
        Intrinsics.checkNotNullParameter(applyWhen, "$this$applyWhen");
        return C2043r1.m7573h(applyWhen, 0.0f, 1, null);
    }

    /* renamed from: h */
    public static final Unit m93158h(ExperimentalButton experimentalButton, InterfaceC26297a interfaceC26297a) {
        ExperimentalAnalytics analytics = experimentalButton.getAction().getAnalytics();
        if (analytics != null) {
            interfaceC26297a.mo78035q0(analytics.getClient());
        }
        interfaceC26297a.onAction(new AbstractC5880b.OnButtonClick(experimentalButton.getAction().getData().getAction()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m93159i(ExperimentalButton experimentalButton, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93155e(experimentalButton, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final AbstractC82436f m93160j(ExperimentalLink experimentalLink, int i14) {
        if (StringsKt.m130339n0(experimentalLink.getText())) {
            Icon icon = experimentalLink.getIcon();
            return new AbstractC82436f.IconOnly(i14, icon != null ? icon.getDescription() : null);
        }
        if (experimentalLink.getIconPosition() == vm0.f204869g) {
            Icon icon2 = experimentalLink.getIcon();
            return new AbstractC82436f.Leading(i14, icon2 != null ? icon2.getDescription() : null);
        }
        Icon icon3 = experimentalLink.getIcon();
        return new AbstractC82436f.Trailing(i14, icon3 != null ? icon3.getDescription() : null);
    }

    /* renamed from: k */
    public static final AbstractC82436f m93161k(ExperimentalLink experimentalLink, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC82436f abstractC82436fM93160j;
        interfaceC3048a.mo12271u(280037611);
        if (C3049b.m12463J()) {
            C3049b.m12472S(280037611, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.common.getButtonIconType (Button.kt:48)");
        }
        Icon icon = experimentalLink.getIcon();
        String token = icon != null ? icon.getToken() : null;
        interfaceC3048a.mo12271u(464553292);
        Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
        interfaceC3048a.mo12262r();
        if (numM195972m != null && (abstractC82436fM93160j = m93160j(experimentalLink, numM195972m.intValue())) != null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC82436fM93160j;
        }
        AbstractC82436f abstractC82436fM93162l = m93162l(experimentalLink.getText());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC82436fM93162l;
    }

    /* renamed from: l */
    public static final AbstractC82436f m93162l(String str) {
        if (StringsKt.m130339n0(str)) {
            return null;
        }
        return AbstractC82436f.d.f340245d;
    }
}
