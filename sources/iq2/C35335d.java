package iq2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import ep2.C25398c;
import hq2.InterfaceC32733l;
import hq2.LodgingSearchFormUIState;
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
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import vp2.C78202i;

/* compiled from: LodgingCollapsedPlayback.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lhq2/p;", "state", "Lkotlin/Function1;", "Lhq2/l;", "", "internalAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhq2/p;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.d */
/* loaded from: classes2.dex */
public final class C35335d {
    /* renamed from: c */
    public static final void m105616c(@NotNull final LodgingSearchFormUIState state, @NotNull final Function1<? super InterfaceC32733l, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-771313970);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-771313970, i16, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingCollapsedPlayback (LodgingCollapsedPlayback.kt:22)");
            }
            interfaceC3048aMo12172C.mo12271u(1012190887);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1012192903);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C3143y c3143y2 = (C3143y) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "PlaybackComponentSearchFormContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            float fM48517z5 = c18518c.m48517z5(interfaceC3048aMo12172C, i17);
            float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i17);
            float f14 = 0;
            C25398c.m75321c(state.getErrorMessage(), C1998d1.m7347j(companion2, C1998d1.m7341d(C42759h.m134762p(f14), fM48517z5, C42759h.m134762p(f14), fM48120B5)), c3143y, interfaceC3048aMo12172C, 384, 0);
            EGDSSearchPlaybackFragment playbackField = state.getPlayback().getPlaybackField();
            interfaceC3048aMo12172C.mo12271u(1108481257);
            if (playbackField != null) {
                interfaceC3048aMo12172C.mo12271u(-25719346);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: iq2.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35335d.m105617d(internalAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C78202i.m245615i(playbackField, null, null, (Function0) objMo12199O3, c3143y2, false, interfaceC3048aMo12172C, 24576, 38);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35335d.m105618e(state, internalAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m105617d(Function1 function1) {
        function1.invoke(InterfaceC32733l.w.f123149a);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m105618e(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105616c(lodgingSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
