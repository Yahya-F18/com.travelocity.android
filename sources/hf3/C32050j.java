package hf3;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.sponsored_content.C18512R;
import jf3.AbstractC36591b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf3.AbstractC43826c;
import lf3.EGDSTeamLocalPlayerStateHolder;
import lf3.EGDSTeamOverlayFooterContentAttributes;
import lf3.EGDSTeamPlayerControlsAttributes;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: FooterContentDefaultLayout.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001aN\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aL\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Llf3/g;", "overlayFooterContentAttributes", "Llf3/e;", "controlElementTokenHolder", "Lkotlin/Function1;", "Ljf3/b;", "Lkotlin/ParameterName;", "name", "action", "", "interactionAction", "", "areControlsVisible", "h", "(Llf3/g;Llf3/e;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "e", "(Llf3/g;Llf3/e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "currentTokenStateHolder", "k", "(Ljf3/b;Llf3/e;)Llf3/e;", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hf3.j */
/* loaded from: classes6.dex */
public final class C32050j {
    /* renamed from: e */
    public static final void m94909e(final EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, boolean z14, Function1<? super AbstractC36591b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final boolean z15;
        final EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder2;
        final Function1<? super AbstractC36591b, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1538281560);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(eGDSTeamOverlayFooterContentAttributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eGDSTeamLocalPlayerStateHolder) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            z15 = z14;
            eGDSTeamLocalPlayerStateHolder2 = eGDSTeamLocalPlayerStateHolder;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1106660470);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hf3.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32050j.m94910f((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1538281560, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.layouts.footer.FooterContentDefaultLayout (FooterContentDefaultLayout.kt:45)");
            }
            EGDSTeamPlayerControlsAttributes playerControlsAttributes = eGDSTeamOverlayFooterContentAttributes.getPlayerControlsAttributes();
            boolean useScrim = eGDSTeamOverlayFooterContentAttributes.getUseScrim();
            if (playerControlsAttributes != null) {
                C32062v.m94938v(playerControlsAttributes, useScrim, eGDSTeamLocalPlayerStateHolder, function13, z14, interfaceC3048aMo12172C, ((i16 << 3) & 896) | (i16 & 7168) | ((i16 << 6) & 57344), 0);
                eGDSTeamLocalPlayerStateHolder2 = eGDSTeamLocalPlayerStateHolder;
                z15 = z14;
            } else {
                z15 = z14;
                eGDSTeamLocalPlayerStateHolder2 = eGDSTeamLocalPlayerStateHolder;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hf3.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32050j.m94911g(eGDSTeamOverlayFooterContentAttributes, eGDSTeamLocalPlayerStateHolder2, z15, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m94910f(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m94911g(EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m94909e(eGDSTeamOverlayFooterContentAttributes, eGDSTeamLocalPlayerStateHolder, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m94912h(@NotNull EGDSTeamOverlayFooterContentAttributes overlayFooterContentAttributes, @NotNull EGDSTeamLocalPlayerStateHolder controlElementTokenHolder, Function1<? super AbstractC36591b, Unit> function1, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder;
        final EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes;
        final boolean z15;
        final Function1<? super AbstractC36591b, Unit> function12;
        Intrinsics.checkNotNullParameter(overlayFooterContentAttributes, "overlayFooterContentAttributes");
        Intrinsics.checkNotNullParameter(controlElementTokenHolder, "controlElementTokenHolder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(615978436);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(overlayFooterContentAttributes) ? 4 : 2) | i14;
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
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            function12 = function1;
            eGDSTeamLocalPlayerStateHolder = controlElementTokenHolder;
            eGDSTeamOverlayFooterContentAttributes = overlayFooterContentAttributes;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(2046388272);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hf3.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32050j.m94913i((AbstractC36591b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC36591b, Unit> function13 = function1;
            boolean z16 = i18 != 0 ? true : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(615978436, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.layouts.footer.OverlayFooterLayout (FooterContentDefaultLayout.kt:20)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "FooterContentContainer");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (overlayFooterContentAttributes.m137689a() != null) {
                interfaceC3048aMo12172C.mo12271u(-1292737156);
                C32045e.m94902e(overlayFooterContentAttributes, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12262r();
                eGDSTeamLocalPlayerStateHolder = controlElementTokenHolder;
                eGDSTeamOverlayFooterContentAttributes = overlayFooterContentAttributes;
            } else if (overlayFooterContentAttributes.getPlayerControlsAttributes() != null) {
                interfaceC3048aMo12172C.mo12271u(-1292570221);
                m94909e(overlayFooterContentAttributes, controlElementTokenHolder, z16, function13, interfaceC3048aMo12172C, (i16 & WebSocketProtocol.PAYLOAD_SHORT) | ((i16 >> 3) & 896) | ((i16 << 3) & 7168), 0);
                eGDSTeamOverlayFooterContentAttributes = overlayFooterContentAttributes;
                eGDSTeamLocalPlayerStateHolder = controlElementTokenHolder;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                eGDSTeamLocalPlayerStateHolder = controlElementTokenHolder;
                eGDSTeamOverlayFooterContentAttributes = overlayFooterContentAttributes;
                interfaceC3048aMo12172C.mo12271u(-1292353035);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z16;
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hf3.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32050j.m94914j(eGDSTeamOverlayFooterContentAttributes, eGDSTeamLocalPlayerStateHolder, function12, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m94913i(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m94914j(EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m94912h(eGDSTeamOverlayFooterContentAttributes, eGDSTeamLocalPlayerStateHolder, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: k */
    public static final EGDSTeamLocalPlayerStateHolder m94915k(@NotNull AbstractC36591b action, @NotNull EGDSTeamLocalPlayerStateHolder currentTokenStateHolder) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(currentTokenStateHolder, "currentTokenStateHolder");
        if (action instanceof AbstractC36591b.OnClick) {
            AbstractC43826c elementType = ((AbstractC36591b.OnClick) action).getElementType();
            if (elementType instanceof AbstractC43826c.UnMute) {
                currentTokenStateHolder.m137685j(C18512R.drawable.icon__volume_up);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.Mute) {
                currentTokenStateHolder.m137685j(C18512R.drawable.icon__volume_off);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.FullScreen) {
                currentTokenStateHolder.m137682g(C18512R.drawable.icon__collapse);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.Collapse) {
                currentTokenStateHolder.m137682g(C18512R.drawable.icon__expand);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.Play) {
                currentTokenStateHolder.m137683h(C18512R.drawable.icon__pause);
                currentTokenStateHolder.m137684i(true);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.ClosedCaptionOn) {
                currentTokenStateHolder.m137681f(C18512R.drawable.icon__closed_caption_off);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.ClosedCaptionOff) {
                currentTokenStateHolder.m137681f(C18512R.drawable.icon__closed_caption);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.ClosedCaptionUnavailable) {
                currentTokenStateHolder.m137681f(C18512R.drawable.icon__closed_caption_disabled);
                return currentTokenStateHolder;
            }
            if (elementType instanceof AbstractC43826c.Pause) {
                currentTokenStateHolder.m137683h(C18512R.drawable.icon__play_arrow);
                currentTokenStateHolder.m137684i(false);
            }
        }
        return currentTokenStateHolder;
    }
}
