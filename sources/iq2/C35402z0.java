package iq2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.common.C9064R;
import hq2.InterfaceC32732k;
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
import l10.EGDSSearchFormButtonFragment;
import md0.zl2;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import vo2.C78144b;
import xp2.C83583c;

/* compiled from: LodgingSearchFormInternalMain.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a?\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhq2/p;", "state", "Lkotlin/Function1;", "Lhq2/k;", "", "publicAction", "Lhq2/l;", "internalAction", "e", "(Lhq2/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "h", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.z0 */
/* loaded from: classes2.dex */
public final class C35402z0 {
    /* renamed from: e */
    public static final void m105768e(@NotNull final LodgingSearchFormUIState state, @NotNull final Function1<? super InterfaceC32732k, Unit> publicAction, @NotNull final Function1<? super InterfaceC32733l, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Modifier modifierM6667f;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(publicAction, "publicAction");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(874988078);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(publicAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(874988078, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormMain (LodgingSearchFormInternalMain.kt:35)");
            }
            interfaceC3048aMo12172C.mo12271u(-297813123);
            if (state.getScreenMode() != EnumC35392w.f135196d) {
                C35381s0.m105721b(state, internalAction, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112));
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SearchForm");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            boolean z14 = !state.getFormInput().getUsePlayback() && state.getFormInput().getToolbarTitle().length() > 0;
            interfaceC3048aMo12172C.mo12271u(1228300023);
            if (z14) {
                m105771h(state, publicAction, internalAction, interfaceC3048aMo12172C, i15 & 1022);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7347j = C1998d1.m7347j(companion, state.getFormInput().getPaddings().getContent());
            interfaceC3048aMo12172C.mo12271u(1228311424);
            if (!state.getFormInput().getIsFullScreen() || state.getFormInput().getUsePlayback()) {
                i16 = 0;
                modifierM6667f = companion;
            } else {
                i16 = 0;
                modifierM6667f = ScrollKt.m6667f(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = modifierM7347j.then(modifierM6667f);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C35372p0.m105674D(state, internalAction, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(1228325126);
            if (!state.getFormInput().getUsePlayback()) {
                EGDSSearchFormButtonFragment searchButton = state.getSearchButton();
                Modifier modifierM7347j2 = C1998d1.m7347j(C2043r1.m7573h(companion, 0.0f, 1, null), state.getFormInput().getPaddings().getSearchButton());
                interfaceC3048aMo12172C.mo12271u(1228333393);
                int i17 = (i15 & 896) == 256 ? 1 : i16;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (i17 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: iq2.v0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35402z0.m105769f(internalAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C78144b.m245489b(searchButton, modifierM7347j2, false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35402z0.m105770g(state, publicAction, internalAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m105769f(Function1 function1) {
        function1.invoke(InterfaceC32733l.c0.f123123a);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m105770g(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105768e(lodgingSearchFormUIState, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m105771h(@NotNull final LodgingSearchFormUIState state, @NotNull final Function1<? super InterfaceC32732k, Unit> publicAction, @NotNull final Function1<? super InterfaceC32733l, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(publicAction, "publicAction");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-50024004);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(publicAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-50024004, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormToolbar (LodgingSearchFormInternalMain.kt:86)");
            }
            Resources resources = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
            String toolbarTitle = state.getFormInput().getToolbarTitle();
            EnumC54971t enumC54971t = state.getFormInput().getPageLocation() == zl2.f207722r ? EnumC54971t.f217476f : EnumC54971t.f217475e;
            String string = resources.getString(C9064R.string.toolbar_close_icon_content_description);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC3048aMo12172C.mo12271u(-655224452);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(state) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: iq2.x0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35402z0.m105772i(state, internalAction, publicAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C83583c.m263445d(toolbarTitle, enumC54971t, string, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35402z0.m105773j(state, publicAction, internalAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m105772i(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, Function1 function12) {
        if (lodgingSearchFormUIState.getFormInput().getSupportDataChangeCallback()) {
            function1.invoke(InterfaceC32733l.c0.f123123a);
        } else {
            function12.invoke(InterfaceC32732k.b.f123115a);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m105773j(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m105771h(lodgingSearchFormUIState, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
