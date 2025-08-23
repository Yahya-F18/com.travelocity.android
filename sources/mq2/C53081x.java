package mq2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import ep2.C25398c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73809e;
import kotlin.C90407h;
import kotlin.C90449p;
import kotlin.C90450v;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC73805a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kq2.C41554d;
import l10.EGDSSearchFormButtonFragment;
import l10.EgdsSearchFormInputField;
import lq2.DatePickerState;
import lq2.InterfaceC45079l;
import lq2.LocationState;
import lq2.PackagesSearchFormUIState;
import lq2.PartialStayState;
import lq2.TravelerSelectorState;
import md0.ak2;
import md0.kl0;
import n10.EgdsSearchFormLocationField;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import q10.EGDSBasicCheckBoxFragment;
import rz2.C66903q;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uo2.C76120c;
import vo2.C78144b;
import yp2.C85877f;

/* compiled from: PackagesSearchFormInternalMain.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u000b\u001a-\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00162\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Llq2/n;", "state", "Lkotlin/Function1;", "Llq2/l;", "", "action", "H", "(Landroidx/compose/ui/Modifier;Llq2/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "w", "(Llq2/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Llq2/d;", "C", "(Llq2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Llq2/c;", "z", "(Llq2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Llq2/t;", "P", "(Llq2/t;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "M", "Llq2/s;", "s", "(Llq2/s;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "J", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mq2.x */
/* loaded from: classes2.dex */
public final class C53081x {

    /* compiled from: PackagesSearchFormInternalMain.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq2.x$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f212858a;

        static {
            int[] iArr = new int[kl0.values().length];
            try {
                iArr[kl0.f194392g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kl0.f194394i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kl0.f194393h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f212858a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m166632A(Function1 function1) {
        function1.invoke(InterfaceC45079l.e.f181079a);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m166633B(DatePickerState datePickerState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166675z(datePickerState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m166634C(final LocationState locationState, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-966636046);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(locationState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-966636046, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.Location (PackagesSearchFormInternalMain.kt:113)");
            }
            if (locationState.getVerticalSwapper() != null) {
                interfaceC3048aMo12172C.mo12271u(1854481064);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "LeavingFromButton");
                EgdsSearchFormLocationField origin = locationState.getOrigin();
                String originErrorMessage = locationState.getShowErrorMessage() ? locationState.getOriginErrorMessage() : "";
                interfaceC3048aMo12172C.mo12271u(336924076);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: mq2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53081x.m166637F(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90407h.m82683d((Function0) objMo12199O, origin, originErrorMessage, modifierM15206a, false, false, interfaceC3048aMo12172C, 3072, 48);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "GoingToButton");
                EgdsSearchFormLocationField destination = locationState.getDestination();
                String destinationErrorMessage = locationState.getShowErrorMessage() ? locationState.getDestinationErrorMessage() : "";
                interfaceC3048aMo12172C.mo12271u(336937233);
                boolean z15 = i16 == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: mq2.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53081x.m166638G(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90407h.m82683d((Function0) objMo12199O2, destination, destinationErrorMessage, modifierM15206a2, false, false, interfaceC3048aMo12172C, 3072, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1855220197);
                EgdsSearchFormLocationField destination2 = locationState.getDestination();
                String destinationErrorMessage2 = locationState.getShowErrorMessage() ? locationState.getDestinationErrorMessage() : "";
                interfaceC3048aMo12172C.mo12271u(336946289);
                boolean z16 = (i15 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: mq2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53081x.m166635D(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90407h.m82683d((Function0) objMo12199O3, destination2, destinationErrorMessage2, null, false, false, interfaceC3048aMo12172C, 0, 56);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166636E(locationState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m166635D(Function1 function1) {
        function1.invoke(InterfaceC45079l.i.f181084a);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m166636E(LocationState locationState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166634C(locationState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m166637F(Function1 function1) {
        function1.invoke(InterfaceC45079l.n.f181091a);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m166638G(Function1 function1) {
        function1.invoke(InterfaceC45079l.i.f181084a);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m166639H(@NotNull final Modifier modifier, @NotNull final PackagesSearchFormUIState state, @NotNull final Function1<? super InterfaceC45079l, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1333405333);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1333405333, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormInternalMain (PackagesSearchFormInternalMain.kt:45)");
            }
            Modifier modifierM6667f = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(modifierM6667f, "PackagesSearchMainForm");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
            Modifier modifierM7347j = C1998d1.m7347j(modifier, state.getFormPaddings().getContent());
            interfaceC3048aMo12172C.mo12271u(385553480);
            if (state.getFullScreenMode()) {
                i16 = 0;
                modifierM6667f = ScrollKt.m6667f(InterfaceC2039q.m7546b(c2044s, modifierM6667f, 1.0f, false, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            } else {
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = modifierM7347j.then(modifierM6667f);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            int i17 = (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT;
            m166672w(state, action, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            m166644M(state, action, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166640I(modifier, state, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m166640I(Modifier modifier, PackagesSearchFormUIState packagesSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166639H(modifier, packagesSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m166641J(final PackagesSearchFormUIState packagesSearchFormUIState, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(899881375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(packagesSearchFormUIState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(899881375, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PartialStayDatePicker (PackagesSearchFormInternalMain.kt:213)");
            }
            PartialStayState partialStay = packagesSearchFormUIState.getPartialStay();
            EGDSBasicCheckBoxFragment partialStayCheckBox = partialStay.getPartialStayCheckBox();
            if ((partialStayCheckBox != null ? partialStayCheckBox.getState() : null) == kl0.f194392g) {
                interfaceC3048aMo12172C.mo12271u(39863854);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: mq2.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53081x.m166642K(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90449p.m232852g((Function0) objMo12199O, partialStay.getDatePickerField(), partialStay.getErrorMessage(), partialStay.getShowErrorMessage(), null, null, null, null, null, false, interfaceC3048aMo12172C, 0, 1008);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166643L(packagesSearchFormUIState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m166642K(Function1 function1) {
        function1.invoke(InterfaceC45079l.r.f181095a);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m166643L(PackagesSearchFormUIState packagesSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166641J(packagesSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m166644M(final PackagesSearchFormUIState packagesSearchFormUIState, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(882742079);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(packagesSearchFormUIState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(882742079, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.SearchButton (PackagesSearchFormInternalMain.kt:166)");
            }
            EGDSSearchFormButtonFragment searchButton = packagesSearchFormUIState.getSearchButton();
            Modifier modifierM7347j = C1998d1.m7347j(C76120c.m238302c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null)), packagesSearchFormUIState.getFormPaddings().getSearchButton());
            interfaceC3048aMo12172C.mo12271u(2107368587);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mq2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53081x.m166645N(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78144b.m245489b(searchButton, modifierM7347j, false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166646O(packagesSearchFormUIState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m166645N(Function1 function1) {
        function1.invoke(InterfaceC45079l.u.f181098a);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m166646O(PackagesSearchFormUIState packagesSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166644M(packagesSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m166647P(final TravelerSelectorState travelerSelectorState, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1621984046);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(travelerSelectorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1621984046, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.TravelerSelector (PackagesSearchFormInternalMain.kt:155)");
            }
            interfaceC3048aMo12172C.mo12271u(1108877631);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mq2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53081x.m166648Q(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90450v.m232880b((Function0) objMo12199O, travelerSelectorState.getTravelerSelectorField(), null, null, interfaceC3048aMo12172C, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166649R(travelerSelectorState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m166648Q(Function1 function1) {
        function1.invoke(InterfaceC45079l.w.f181100a);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m166649R(TravelerSelectorState travelerSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166647P(travelerSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166668s(final lq2.PartialStayState r18, kotlin.jvm.functions.Function1<? super lq2.InterfaceC45079l, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq2.C53081x.m166668s(lq2.s, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m166669t(InterfaceC45079l it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m166670u(Function1 function1, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new InterfaceC45079l.q(Intrinsics.m123810e(it.name(), "On")));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m166671v(PartialStayState partialStayState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166668s(partialStayState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m166672w(final PackagesSearchFormUIState packagesSearchFormUIState, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1976305698);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(packagesSearchFormUIState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1976305698, i17, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.Content (PackagesSearchFormInternalMain.kt:68)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1909431322);
            if (packagesSearchFormUIState.getShowError()) {
                C25398c.m75321c(packagesSearchFormUIState.getErrorMessage(), null, null, interfaceC3048aMo12172C, 0, 6);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i17 & 112;
            m166634C(packagesSearchFormUIState.getLocation(), function1, interfaceC3048aMo12172C, i18);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48120B5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
            m166675z(packagesSearchFormUIState.getDatePicker(), function1, interfaceC3048aMo12172C, i18);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48120B5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
            m166647P(packagesSearchFormUIState.getTravelerSelector(), function1, interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12271u(1909444956);
            if (!packagesSearchFormUIState.getCabinClass().getShowCabinClass() || packagesSearchFormUIState.getCabinClass().getCabinClassField() == null) {
                c18518c = c18518c2;
                i16 = i19;
            } else {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48120B5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
                Option selectedCabinClass = packagesSearchFormUIState.getCabinClass().getSelectedCabinClass();
                EgdsSearchFormInputField cabinClassField = packagesSearchFormUIState.getCabinClass().getCabinClassField();
                interfaceC3048aMo12172C.mo12271u(1909455697);
                boolean zMo12203Q = (i18 == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(packagesSearchFormUIState);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: mq2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53081x.m166673x(function1, tracking, packagesSearchFormUIState, (InterfaceC73805a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i19;
                c18518c = c18518c2;
                C73809e.m232829d(null, selectedCabinClass, cabinClassField, true, (Function1) objMo12199O, interfaceC3048aMo12172C, 3072, 1);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            ak2 ak2VarM130954e = C41554d.m130954e(packagesSearchFormUIState.getPackageTypesSection().m142212d());
            if (ak2VarM130954e == ak2.f187879h || ak2VarM130954e == ak2.f187880i) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                m166668s(packagesSearchFormUIState.getPartialStay(), function1, interfaceC3048aMo12172C, i18, 0);
                if (Intrinsics.m123810e(packagesSearchFormUIState.getPartialStay().getIsPartialStayChecked(), Boolean.TRUE)) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                    m166641J(packagesSearchFormUIState, function1, interfaceC3048aMo12172C, i17 & WebSocketProtocol.PAYLOAD_SHORT);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166674y(packagesSearchFormUIState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m166673x(Function1 function1, InterfaceC74590v interfaceC74590v, PackagesSearchFormUIState packagesSearchFormUIState, InterfaceC73805a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC73805a.OnCabinClassChanged) {
            function1.invoke(new InterfaceC45079l.c(((InterfaceC73805a.OnCabinClassChanged) it).getSelectedOption()));
        } else {
            if (!(it instanceof InterfaceC73805a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            C68042r.m213549l(interfaceC74590v, C85877f.m269613b(packagesSearchFormUIState.getCabinClass().getCabinClassField()));
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m166674y(PackagesSearchFormUIState packagesSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166672w(packagesSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m166675z(final DatePickerState datePickerState, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1140005394);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(datePickerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1140005394, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.DatePicker (PackagesSearchFormInternalMain.kt:142)");
            }
            interfaceC3048aMo12172C.mo12271u(-798842897);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mq2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53081x.m166632A(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90449p.m232852g((Function0) objMo12199O, datePickerState.getDatePickerField(), datePickerState.getErrorMessage(), datePickerState.getShowErrorMessage(), null, null, null, null, null, false, interfaceC3048aMo12172C, 0, 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53081x.m166633B(datePickerState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
