package gf3;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.sponsored_content.C18512R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import jf3.AbstractC36591b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf3.AbstractC43826c;
import lf3.EGDSTeamLocalPlayerStateHolder;
import mf3.C52190b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: SponsoredContentVideoHelper.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aD\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aD\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\r\u0010\f\u001aD\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\f\u001aD\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\f\u001a<\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aR\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00142!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aR\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00142!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010$*\n\u0010&\"\u00020%2\u00020%*\n\u0010(\"\u00020'2\u00020'¨\u0006)"}, m122960d2 = {"", "useScrim", "Llf3/e;", "controlElementTokenHolder", "Lkotlin/Function1;", "Ljf3/b;", "Lkotlin/ParameterName;", "name", "action", "", "interactionAction", "N", "(ZLlf3/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "B", "t", "Q", "E", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "iconType", "", "accessibilityText", "Llf3/c;", "elementType", "testTag", "H", "(ILjava/lang/String;Llf3/c;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "w", "T", "(Llf3/c;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Landroidx/compose/foundation/layout/f1;", "U", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Landroidx/media3/exoplayer/k;", "player", "V", "(Landroidx/media3/exoplayer/k;Llf3/c;)V", "Lcom/expediagroup/egds/components/sponsored_content/R$string;", "SponsoredContentStringResource", "Lcom/expediagroup/egds/components/core/R$drawable;", "CoreDrawableResource", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gf3.u1 */
/* loaded from: classes6.dex */
public final class C29856u1 {
    /* renamed from: A */
    public static final Unit m88848A(int i14, String str, AbstractC43826c abstractC43826c, String str2, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m88892w(i14, str, abstractC43826c, str2, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m88849B(final boolean z14, @NotNull final EGDSTeamLocalPlayerStateHolder controlElementTokenHolder, Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Function1<? super AbstractC36591b, Unit> function12;
        Intrinsics.checkNotNullParameter(controlElementTokenHolder, "controlElementTokenHolder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2145989195);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(controlElementTokenHolder) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1813544944);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.b1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88850C((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2145989195, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.ExpandCollapseElement (SponsoredContentVideoHelper.kt:84)");
            }
            int expandCollapseTokenElement = controlElementTokenHolder.getExpandCollapseTokenElement();
            AbstractC43826c fullScreen = C52190b.f208905a.m164205h(expandCollapseTokenElement) ? new AbstractC43826c.FullScreen(null, 1, null) : new AbstractC43826c.Collapse(null, 1, null);
            String strM88867T = m88867T(fullScreen, interfaceC3048aMo12172C, 0);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(385694076);
                m88892w(expandCollapseTokenElement, strM88867T, fullScreen, "ExpandCollapseIcon", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(385978222);
                m88855H(expandCollapseTokenElement, strM88867T, fullScreen, "ExpandCollapseOverlayButton", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88851D(z14, controlElementTokenHolder, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m88850C(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m88851D(boolean z14, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88849B(z14, eGDSTeamLocalPlayerStateHolder, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m88852E(final boolean z14, final Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(295489856);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-323726206);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.q1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88853F((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(295489856, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.MoreElement (SponsoredContentVideoHelper.kt:192)");
            }
            int iM164200c = C52190b.f208905a.m164200c();
            AbstractC43826c.More more = new AbstractC43826c.More(null, 1, null);
            String strM88867T = m88867T(more, interfaceC3048aMo12172C, 6);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1445378493);
                m88892w(iM164200c, strM88867T, more, "MoreIcon", function12, interfaceC3048aMo12172C, (57344 & (i16 << 9)) | 3456);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1445119147);
                m88855H(iM164200c, strM88867T, more, "MoreOverlayButton", function12, interfaceC3048aMo12172C, (57344 & (i16 << 9)) | 3456);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88854G(z14, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m88853F(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m88854G(boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88852E(z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m88855H(final int i14, final String str, final AbstractC43826c abstractC43826c, final String str2, final Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1836191960);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC43826c) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1836191960, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.OverlayButtonWrapper (SponsoredContentVideoHelper.kt:223)");
            }
            if (C52190b.f208905a.m164204g(i14)) {
                interfaceC3048aMo12172C.mo12271u(342395098);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.g.f340300b, new AbstractC82436f.IconOnly(i14, null, 2, null), null, false, false, false, null, 108, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(980885645);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88856I(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), str2);
                interfaceC3048aMo12172C.mo12271u(980891130);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: gf3.d1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29856u1.m88857J();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048aMo12172C, 48, 8);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(342895128);
                EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(AbstractC82441k.g.f340300b, new AbstractC82436f.IconOnly(i14, null, 2, null), null, false, false, false, null, 124, null);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(980900557);
                boolean z15 = (i16 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: gf3.e1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88858K(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(companion2, false, (Function1) objMo12199O3, 1, null), str2);
                interfaceC3048aMo12172C.mo12271u(980906144);
                boolean z16 = ((57344 & i16) == 16384) | ((i16 & 896) == 256);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: gf3.f1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29856u1.m88859L(function1, abstractC43826c);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O4, modifierM15206a2, null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88860M(i14, str, abstractC43826c, str2, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m88856I(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m88857J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m88858K(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m88859L(Function1 function1, AbstractC43826c abstractC43826c) {
        function1.invoke(new AbstractC36591b.OnClick(abstractC43826c));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m88860M(int i14, String str, AbstractC43826c abstractC43826c, String str2, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m88855H(i14, str, abstractC43826c, str2, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m88861N(final boolean z14, @NotNull final EGDSTeamLocalPlayerStateHolder controlElementTokenHolder, Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Function1<? super AbstractC36591b, Unit> function12;
        Intrinsics.checkNotNullParameter(controlElementTokenHolder, "controlElementTokenHolder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1093191978);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(controlElementTokenHolder) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1284035555);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.o1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88862O((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1093191978, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.PlayPauseElement (SponsoredContentVideoHelper.kt:49)");
            }
            int playPauseTokenElement = controlElementTokenHolder.getPlayPauseTokenElement();
            AbstractC43826c play = C52190b.f208905a.m164206i(playPauseTokenElement) ? new AbstractC43826c.Play(null, 1, null) : new AbstractC43826c.Pause(null, 1, null);
            String strM88867T = m88867T(play, interfaceC3048aMo12172C, 0);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1150746099);
                m88892w(playPauseTokenElement, strM88867T, play, "PlayPauseIcon", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1151020325);
                m88855H(playPauseTokenElement, strM88867T, play, "PlayPauseOverlayButton", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88863P(z14, controlElementTokenHolder, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m88862O(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m88863P(boolean z14, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88861N(z14, eGDSTeamLocalPlayerStateHolder, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m88864Q(final boolean z14, @NotNull final EGDSTeamLocalPlayerStateHolder controlElementTokenHolder, Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Function1<? super AbstractC36591b, Unit> function12;
        Intrinsics.checkNotNullParameter(controlElementTokenHolder, "controlElementTokenHolder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1788241749);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(controlElementTokenHolder) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1495763554);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.m1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88865R((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1788241749, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.VolumeControlElement (SponsoredContentVideoHelper.kt:158)");
            }
            int volumeTokenElement = controlElementTokenHolder.getVolumeTokenElement();
            AbstractC43826c unMute = C52190b.f208905a.m164208k(volumeTokenElement) ? new AbstractC43826c.UnMute(null, 1, null) : new AbstractC43826c.Mute(null, 1, null);
            String strM88867T = m88867T(unMute, interfaceC3048aMo12172C, 0);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-875612340);
                m88892w(volumeTokenElement, strM88867T, unMute, "VolumeControlIcon", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-875330178);
                m88855H(volumeTokenElement, strM88867T, unMute, "VolumeControlOverlayButton", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88866S(z14, controlElementTokenHolder, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m88865R(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m88866S(boolean z14, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88864Q(z14, eGDSTeamLocalPlayerStateHolder, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: T */
    public static final String m88867T(@NotNull AbstractC43826c elementType, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        interfaceC3048a.mo12271u(1548247889);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1548247889, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.getContentDescription (SponsoredContentVideoHelper.kt:330)");
        }
        if (elementType instanceof AbstractC43826c.Play) {
            interfaceC3048a.mo12271u(-836953855);
            String strM223057b = C71330i.m223057b(C18512R.string.accessibility_cont_desc_play, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b;
        }
        if (elementType instanceof AbstractC43826c.Pause) {
            interfaceC3048a.mo12271u(-836795104);
            String strM223057b2 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_pause, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b2;
        }
        if (elementType instanceof AbstractC43826c.UnMute) {
            interfaceC3048a.mo12271u(-836634369);
            String strM223057b3 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_unmute, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b3;
        }
        if (elementType instanceof AbstractC43826c.Mute) {
            interfaceC3048a.mo12271u(-836474719);
            String strM223057b4 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_mute, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b4;
        }
        if (elementType instanceof AbstractC43826c.More) {
            interfaceC3048a.mo12271u(-836316991);
            String strM223057b5 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_more, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b5;
        }
        if (elementType instanceof AbstractC43826c.FullScreen) {
            interfaceC3048a.mo12271u(-836153249);
            String strM223057b6 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_expand, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b6;
        }
        if (elementType instanceof AbstractC43826c.Collapse) {
            interfaceC3048a.mo12271u(-835989507);
            String strM223057b7 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_collapse, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b7;
        }
        if (elementType instanceof AbstractC43826c.b) {
            interfaceC3048a.mo12271u(-835826912);
            String strM223057b8 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_close, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return strM223057b8;
        }
        if (!(elementType instanceof AbstractC43826c.AdBadgeButton)) {
            interfaceC3048a.mo12271u(-835535729);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return "";
        }
        interfaceC3048a.mo12271u(-835659357);
        String strM223057b9 = C71330i.m223057b(C18512R.string.accessibility_cont_desc_ad, interfaceC3048a, 0);
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b9;
    }

    @NotNull
    /* renamed from: U */
    public static final InterfaceC2006f1 m88868U(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1053013286);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1053013286, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.getControlIconPaddingValues (SponsoredContentVideoHelper.kt:375)");
        }
        InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7342e;
    }

    /* renamed from: V */
    public static final void m88869V(@NotNull InterfaceC4371k player, @NotNull AbstractC43826c elementType) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        if (Intrinsics.m123810e(elementType, new AbstractC43826c.UnMute(null, 1, null))) {
            player.mo20976h(1.0f);
            return;
        }
        if (Intrinsics.m123810e(elementType, new AbstractC43826c.Mute(null, 1, null))) {
            player.mo20976h(0.0f);
        } else if (Intrinsics.m123810e(elementType, new AbstractC43826c.Play(null, 1, null))) {
            player.mo70627f();
        } else if (Intrinsics.m123810e(elementType, new AbstractC43826c.Pause(null, 1, null))) {
            player.mo70624c();
        }
    }

    /* renamed from: t */
    public static final void m88889t(final boolean z14, @NotNull final EGDSTeamLocalPlayerStateHolder controlElementTokenHolder, Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Function1<? super AbstractC36591b, Unit> function12;
        Intrinsics.checkNotNullParameter(controlElementTokenHolder, "controlElementTokenHolder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(440540642);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(controlElementTokenHolder) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1524027147);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.s1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88890u((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(440540642, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.ClosedCaptionElement (SponsoredContentVideoHelper.kt:119)");
            }
            int closedCaptionTokenElement = controlElementTokenHolder.getClosedCaptionTokenElement();
            C52190b c52190b = C52190b.f208905a;
            AbstractC43826c closedCaptionUnavailable = c52190b.m164204g(closedCaptionTokenElement) ? new AbstractC43826c.ClosedCaptionUnavailable(null, 1, null) : c52190b.m164203f(closedCaptionTokenElement) ? new AbstractC43826c.ClosedCaptionOn(null, 1, null) : new AbstractC43826c.ClosedCaptionOff(null, 1, null);
            String strM88867T = m88867T(closedCaptionUnavailable, interfaceC3048aMo12172C, 0);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(761411);
                m88892w(closedCaptionTokenElement, strM88867T, closedCaptionUnavailable, "ClosedCaptionIcon", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1043573);
                m88855H(closedCaptionTokenElement, strM88867T, closedCaptionUnavailable, "ClosedCaptionOverlayButton", function13, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 3072);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88891v(z14, controlElementTokenHolder, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m88890u(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m88891v(boolean z14, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88889t(z14, eGDSTeamLocalPlayerStateHolder, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m88892w(final int i14, final String str, final AbstractC43826c abstractC43826c, final String str2, final Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Modifier modifierM8471d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-656511796);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC43826c) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-656511796, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSIconWrapper (SponsoredContentVideoHelper.kt:265)");
            }
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            long jM47433am = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            if (C52190b.f208905a.m164204g(i14)) {
                interfaceC3048aMo12172C.mo12271u(2138788257);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, str2);
                interfaceC3048aMo12172C.mo12271u(2138788567);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gf3.h1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88893x(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM8471d = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2138799708);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, str2);
                interfaceC3048aMo12172C.mo12271u(2138795383);
                boolean z15 = (i16 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: gf3.i1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29856u1.m88894y(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O2, 1, null);
                interfaceC3048aMo12172C.mo12271u(2138800018);
                boolean z16 = ((57344 & i16) == 16384) | ((i16 & 896) == 256);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: gf3.j1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29856u1.m88895z(function1, abstractC43826c);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM8471d = C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O3, 7, null);
                interfaceC3048aMo12172C.mo12262r();
            }
            C18470y.m46503d(i14, enumC59867a, modifierM8471d, str, jM47433am, interfaceC3048aMo12172C, (i16 & 14) | 48 | ((i16 << 6) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29856u1.m88848A(i14, str, abstractC43826c, str2, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m88893x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m88894y(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m88895z(Function1 function1, AbstractC43826c abstractC43826c) {
        function1.invoke(new AbstractC36591b.OnClick(abstractC43826c));
        return Unit.f159932a;
    }
}
