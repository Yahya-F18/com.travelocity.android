package r12;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.engagement.C9221R;
import gb3.C29275d;
import kotlin.C38613e;
import kotlin.C38614f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90417c;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaHowToQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import za3.C87006f;

/* compiled from: SweepstakesHowToPlay.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aG\u0010\b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Luz2/d;", "Ljl/h$f;", "result", "Lkotlin/Function0;", "", "onNext", "onClose", "retryAction", "j", "(Luz2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lr12/f;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "onClick", "h", "(Lr12/f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Lr12/f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r12.m */
/* loaded from: classes19.dex */
public final class C63570m {

    /* compiled from: SweepstakesHowToPlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: r12.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f253568d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f253569e;

        /* renamed from: f */
        public final /* synthetic */ SweepstakesHowToPlayData f253570f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f253571g;

        public a(Function0<Unit> function0, Modifier modifier, SweepstakesHowToPlayData sweepstakesHowToPlayData, Function0<Unit> function02) {
            this.f253568d = function0;
            this.f253569e = modifier;
            this.f253570f = sweepstakesHowToPlayData;
            this.f253571g = function02;
        }

        /* renamed from: a */
        public final void m197938a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1614278596, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.howtoplay.SweepstakesHowToPlay.<anonymous> (SweepstakesHowToPlay.kt:97)");
            }
            Function0<Unit> function0 = this.f253568d;
            Modifier modifier = this.f253569e;
            SweepstakesHowToPlayData sweepstakesHowToPlayData = this.f253570f;
            Function0<Unit> function02 = this.f253571g;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1830635431);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C3143y.INSTANCE.m13096a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C3143y.Companion.C89222a c89222a = (C3143y.Companion.C89222a) objMo12199O;
            interfaceC3048a.mo12262r();
            C3143y c3143yM13099a = c89222a.m13099a();
            C3143y c3143yM13100b = c89222a.m13100b();
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217499h, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, null, false, C71330i.m223057b(C9221R.string.toolbar_close_button_content_description, interfaceC3048a, 0), function0, 6, null), null, null, 12, null), C3144z.m13102a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48501x5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), c3143yM13099a), null, interfaceC3048a, 0, 4);
            C63570m.m197929f(sweepstakesHowToPlayData, C3144z.m13102a(modifier, c3143yM13100b), function02, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m197938a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m197929f(final r12.SweepstakesHowToPlayData r29, androidx.compose.p019ui.Modifier r30, final kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r12.C63570m.m197929f(r12.f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m197930g(SweepstakesHowToPlayData sweepstakesHowToPlayData, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m197929f(sweepstakesHowToPlayData, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m197931h(@NotNull final SweepstakesHowToPlayData data, Modifier modifier, @NotNull final Function0<Unit> onClick, @NotNull final Function0<Unit> onClose, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1133165530);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1133165530, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.howtoplay.SweepstakesHowToPlay (SweepstakesHowToPlay.kt:92)");
            }
            C87006f.m273044b(null, null, onClose, new AbstractC7990d.c(false, C76975c.m241308e(1614278596, true, new a(onClose, modifier, data, onClick), interfaceC3048aMo12172C, 54)), false, true, interfaceC3048aMo12172C, ((i16 >> 3) & 896) | 221184 | (AbstractC7990d.c.f41033d << 9), 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: r12.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63570m.m197932i(data, modifier2, onClick, onClose, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m197932i(SweepstakesHowToPlayData sweepstakesHowToPlayData, Modifier modifier, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197931h(sweepstakesHowToPlayData, modifier, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m197933j(@NotNull final AbstractC76863d<TriviaHowToQuery.Data> result, @NotNull final Function0<Unit> onNext, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> retryAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(retryAction, "retryAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1458466821);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNext) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retryAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1458466821, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.howtoplay.SweepstakesHowToPlayStateHolder (SweepstakesHowToPlay.kt:47)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Unit unit = null;
            if (result instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1062813553);
                final SweepstakesHowToPlayData sweepstakesHowToPlayDataM197923c = C63564g.m197923c((TriviaHowToQuery.Data) ((AbstractC76863d.Success) result).mo240752a(), context);
                interfaceC3048aMo12172C.mo12271u(1004117445);
                if (sweepstakesHowToPlayDataM197923c != null) {
                    C38614f.m115481a(sweepstakesHowToPlayDataM197923c.getAnalytics().getImpression(), interfaceC74590vM234673a);
                    interfaceC3048aMo12172C.mo12271u(-112981575);
                    boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(sweepstakesHowToPlayDataM197923c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: r12.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C63570m.m197934k(sweepstakesHowToPlayDataM197923c, interfaceC74590vM234673a, onNext);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function0 function0 = (Function0) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-112976517);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(sweepstakesHowToPlayDataM197923c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 896) == 256);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: r12.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C63570m.m197935l(sweepstakesHowToPlayDataM197923c, interfaceC74590vM234673a, onClose);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m197931h(sweepstakesHowToPlayDataM197923c, null, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 2);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (unit == null) {
                    C90417c.m115474b(onClose, retryAction, interfaceC3048aMo12172C, (i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (result instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1063514959);
                C90417c.m115474b(onClose, retryAction, interfaceC3048aMo12172C, (i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(result instanceof AbstractC76863d.Loading)) {
                    interfaceC3048aMo12172C.mo12271u(1004114454);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1063694573);
                C38613e.m115479b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: r12.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63570m.m197936m(result, onNext, onClose, retryAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m197934k(SweepstakesHowToPlayData sweepstakesHowToPlayData, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C38614f.m115481a(sweepstakesHowToPlayData.getAnalytics().getClickNext(), interfaceC74590v);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m197935l(SweepstakesHowToPlayData sweepstakesHowToPlayData, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C38614f.m115481a(sweepstakesHowToPlayData.getAnalytics().getClickClose(), interfaceC74590v);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m197936m(AbstractC76863d abstractC76863d, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197933j(abstractC76863d, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
