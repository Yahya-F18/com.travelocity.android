package t12;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import db3.C21571b;
import db3.C21584o;
import db3.C21585p;
import du3.C23268a;
import gb3.C29275d;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import kotlin.C38614f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m12.C45926d0;
import m12.C45928f;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import o12.SpannableText;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xa3.C81911b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: SweepstakesSignUp.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\n\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\t\u001a%\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\t\u001a\u001d\u0010\u0010\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0015\u001a5\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aQ\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lt12/b;", "data", "Lkotlin/Function0;", "", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "submitAction", "F", "(Lt12/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "t", "(Lt12/b;Landroidx/compose/runtime/a;I)V", "D", "(Lkotlin/jvm/functions/Function0;Lt12/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "P", "B", "(Lt12/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "x", "N", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "heading", "z", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "description", Defaults.ABLY_VERSION_PARAM, "errorText", "Ln0/i1;", "", "checkboxState", "Landroidx/compose/ui/focus/y;", "focusRequester", "J", "(Lt12/b;Ljava/lang/String;Ln0/i1;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "actionButtonText", "errorTextState", "q", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln0/i1;Ln0/i1;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t12.s */
/* loaded from: classes19.dex */
public final class C71359s {

    /* compiled from: SweepstakesSignUp.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t12.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SweepstakesSignUpData f285854d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f285855e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f285856f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f285857g;

        public a(SweepstakesSignUpData sweepstakesSignUpData, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, C3143y c3143y) {
            this.f285854d = sweepstakesSignUpData;
            this.f285855e = interfaceC53449i1;
            this.f285856f = interfaceC53449i12;
            this.f285857g = c3143y;
        }

        /* renamed from: a */
        public final void m223128a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1396762046, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.LowerSection.<anonymous>.<anonymous> (SweepstakesSignUp.kt:162)");
            }
            C71359s.m223125x(this.f285854d, interfaceC3048a, 0);
            C71359s.m223091J(this.f285854d, this.f285855e.getValue(), this.f285856f, this.f285857g, interfaceC3048a, 3456);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m223128a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesSignUp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.signup.SweepstakesSignUpKt$SweepstakesSignUp$1$1", m123675f = "SweepstakesSignUp.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: t12.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f285858d;

        /* renamed from: e */
        public final /* synthetic */ SweepstakesSignUpData f285859e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f285860f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SweepstakesSignUpData sweepstakesSignUpData, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f285859e = sweepstakesSignUpData;
            this.f285860f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f285859e, this.f285860f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f285858d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics loginAnalytics = this.f285859e.getAnalytics().getLoginAnalytics();
            if (loginAnalytics != null) {
                C38614f.m115481a(loginAnalytics, this.f285860f);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SweepstakesSignUp.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t12.s$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f285861d;

        /* renamed from: e */
        public final /* synthetic */ SweepstakesSignUpData f285862e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f285863f;

        /* compiled from: SweepstakesSignUp.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: t12.s$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f285864d;

            /* renamed from: e */
            public final /* synthetic */ SweepstakesSignUpData f285865e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f285866f;

            public a(Function0<Unit> function0, SweepstakesSignUpData sweepstakesSignUpData, Function0<Unit> function02) {
                this.f285864d = function0;
                this.f285865e = sweepstakesSignUpData;
                this.f285866f = function02;
            }

            /* renamed from: a */
            public final void m223130a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1729704817, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.SweepstakesSignUp.<anonymous>.<anonymous> (SweepstakesSignUp.kt:86)");
                }
                C71359s.m223085D(this.f285864d, this.f285865e, this.f285866f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m223130a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SweepstakesSignUp.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: t12.s$c$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SweepstakesSignUpData f285867d;

            public b(SweepstakesSignUpData sweepstakesSignUpData) {
                this.f285867d = sweepstakesSignUpData;
            }

            /* renamed from: a */
            public final void m223131a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-950077055, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.SweepstakesSignUp.<anonymous>.<anonymous> (SweepstakesSignUp.kt:91)");
                }
                C71359s.m223121t(this.f285867d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m223131a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(Function0<Unit> function0, SweepstakesSignUpData sweepstakesSignUpData, Function0<Unit> function02) {
            this.f285861d = function0;
            this.f285862e = sweepstakesSignUpData;
            this.f285863f = function02;
        }

        /* renamed from: a */
        public final void m223129a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1194115783, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.SweepstakesSignUp.<anonymous> (SweepstakesSignUp.kt:82)");
            }
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(-1729704817, true, new a(this.f285861d, this.f285862e, this.f285863f), interfaceC3048a, 54))), null, C76975c.m241308e(-950077055, true, new b(this.f285862e), interfaceC3048a, 54), interfaceC3048a, AbstractC6422c.a.f33425b | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m223129a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesSignUp.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t12.s$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SweepstakesSignUpData f285868d;

        public d(SweepstakesSignUpData sweepstakesSignUpData) {
            this.f285868d = sweepstakesSignUpData;
        }

        /* renamed from: a */
        public final void m223132a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2091047727, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.UpperSection.<anonymous>.<anonymous> (SweepstakesSignUp.kt:140)");
            }
            C71359s.m223127z(this.f285868d.getHeading(), interfaceC3048a, 0);
            C71359s.m223123v(this.f285868d.getDescription(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m223132a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m223082A(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223127z(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m223083B(final SweepstakesSignUpData sweepstakesSignUpData, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-986335860);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesSignUpData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-986335860, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.LowerSection (SweepstakesSignUp.kt:150)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-37089885);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-37087840);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-37085890);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            C3143y c3143y = (C3143y) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            C53482q.m167585a(C21585p.m63423d().m167645d(C21571b.m63344a(interfaceC3048aMo12172C, 0)), C76975c.m241308e(-1396762046, true, new a(sweepstakesSignUpData, interfaceC53449i12, interfaceC53449i1, c3143y), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            m223118q(sweepstakesSignUpData.getActionButtonText(), sweepstakesSignUpData.getTermsAndConditionsErrorText(), function0, interfaceC53449i1, interfaceC53449i12, c3143y, interfaceC3048aMo12172C, 224256 | ((i15 << 3) & 896));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223084C(sweepstakesSignUpData, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m223084C(SweepstakesSignUpData sweepstakesSignUpData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223083B(sweepstakesSignUpData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m223085D(final Function0<Unit> function0, final SweepstakesSignUpData sweepstakesSignUpData, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-310963715);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sweepstakesSignUpData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-310963715, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.PageContentLayer (SweepstakesSignUp.kt:113)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m223095N(function0, interfaceC3048aMo12172C, i15 & 14);
            C2008g.f fVarM7424e = c2008g.m7424e();
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7424e, companion2.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            int i16 = i15 >> 3;
            m223097P(sweepstakesSignUpData, interfaceC3048aMo12172C, i16 & 14);
            m223083B(sweepstakesSignUpData, function02, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223086E(function0, sweepstakesSignUpData, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m223086E(Function0 function0, SweepstakesSignUpData sweepstakesSignUpData, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223085D(function0, sweepstakesSignUpData, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m223087F(@NotNull final SweepstakesSignUpData data, @NotNull final Function0<Unit> closeAction, @NotNull final Function0<Unit> submitAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(submitAction, "submitAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(179326819);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(submitAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(179326819, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.SweepstakesSignUp (SweepstakesSignUp.kt:61)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-264021598);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-264018116);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: t12.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71359s.m223088G(data, tracking, closeAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-264013856);
            boolean zMo12203Q3 = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: t12.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71359s.m223089H(data, tracking, submitAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(null, null, function0, new AbstractC7990d.c(false, C76975c.m241308e(-1194115783, true, new c(function0, data, (Function0) objMo12199O3), interfaceC3048aMo12172C, 54)), false, true, interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 9) | 221184, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223090I(data, closeAction, submitAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m223088G(SweepstakesSignUpData sweepstakesSignUpData, InterfaceC74590v interfaceC74590v, Function0 function0) {
        ClientSideAnalytics navButtonAnalytics = sweepstakesSignUpData.getAnalytics().getNavButtonAnalytics();
        if (navButtonAnalytics != null) {
            C38614f.m115481a(navButtonAnalytics, interfaceC74590v);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m223089H(SweepstakesSignUpData sweepstakesSignUpData, InterfaceC74590v interfaceC74590v, Function0 function0) {
        ClientSideAnalytics actionButtonAnalytics = sweepstakesSignUpData.getAnalytics().getActionButtonAnalytics();
        if (actionButtonAnalytics != null) {
            C38614f.m115481a(actionButtonAnalytics, interfaceC74590v);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m223090I(SweepstakesSignUpData sweepstakesSignUpData, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223087F(sweepstakesSignUpData, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m223091J(@NotNull final SweepstakesSignUpData data, @NotNull final String errorText, @NotNull final InterfaceC53449i1<Boolean> checkboxState, @NotNull final C3143y focusRequester, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(checkboxState, "checkboxState");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(939714728);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkboxState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(939714728, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.TermsAndConditions (SweepstakesSignUp.kt:244)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-77291181);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: t12.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71359s.m223092K(data, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-77287371);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: t12.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71359s.m223093L(data, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function02 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C45926d0.m144626f(C3519q2.m15206a(FocusableKt.m6657c(C3144z.m13102a(C2043r1.m7563G(C1998d1.m7350m(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), null, false, 3, null), focusRequester), false, null, 3, null), "CHECKBOX"), data.getTermsAndConditionsText(), checkboxState, errorText, function0, function02, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | (i15 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223094M(data, errorText, checkboxState, focusRequester, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m223092K(SweepstakesSignUpData sweepstakesSignUpData, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics checkboxCheckedAnalytics = sweepstakesSignUpData.getAnalytics().getCheckboxCheckedAnalytics();
        if (checkboxCheckedAnalytics != null) {
            C38614f.m115481a(checkboxCheckedAnalytics, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m223093L(SweepstakesSignUpData sweepstakesSignUpData, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics checkboxUncheckedAnalytics = sweepstakesSignUpData.getAnalytics().getCheckboxUncheckedAnalytics();
        if (checkboxUncheckedAnalytics != null) {
            C38614f.m115481a(checkboxUncheckedAnalytics, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m223094M(SweepstakesSignUpData sweepstakesSignUpData, String str, InterfaceC53449i1 interfaceC53449i1, C3143y c3143y, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223091J(sweepstakesSignUpData, str, interfaceC53449i1, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m223095N(@NotNull Function0<Unit> closeAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(211180172);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(closeAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = closeAction;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(211180172, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.Toolbar (SweepstakesSignUp.kt:198)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            function0 = closeAction;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217500i, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, null, false, null, closeAction, 14, null), null, null, 12, null), C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48501x5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), null, interfaceC3048a2, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223096O(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m223096O(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223095N(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m223097P(final SweepstakesSignUpData sweepstakesSignUpData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(863709945);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesSignUpData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(863709945, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.UpperSection (SweepstakesSignUp.kt:129)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53482q.m167585a(C21585p.m63423d().m167645d(C21584o.m63419a(interfaceC3048aMo12172C, 0)), C76975c.m241308e(2091047727, true, new d(sweepstakesSignUpData), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223098Q(sweepstakesSignUpData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m223098Q(SweepstakesSignUpData sweepstakesSignUpData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223097P(sweepstakesSignUpData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m223118q(@NotNull final String actionButtonText, @NotNull final String errorText, @NotNull final Function0<Unit> submitAction, @NotNull final InterfaceC53449i1<Boolean> checkboxState, @NotNull final InterfaceC53449i1<String> errorTextState, @NotNull final C3143y focusRequester, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(actionButtonText, "actionButtonText");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(submitAction, "submitAction");
        Intrinsics.checkNotNullParameter(checkboxState, "checkboxState");
        Intrinsics.checkNotNullParameter(errorTextState, "errorTextState");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-861915073);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(actionButtonText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(submitAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkboxState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorTextState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-861915073, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.ActionButton (SweepstakesSignUp.kt:280)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48501x5(interfaceC3048aMo12172C, i17), 5, null), 0.0f, 1, null), "BUTTON");
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            interfaceC3048aMo12172C.mo12271u(-876809373);
            boolean z14 = ((i16 & 57344) == 16384) | ((i16 & 7168) == 2048) | ((i16 & 896) == 256) | ((i16 & 112) == 32) | ((458752 & i16) == 131072);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: t12.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71359s.m223119r(checkboxState, errorTextState, submitAction, errorText, focusRequester);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM15206a, null, actionButtonText, null, false, false, false, null, interfaceC3048aMo12172C, ((i16 << 12) & 57344) | 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223120s(actionButtonText, errorText, submitAction, checkboxState, errorTextState, focusRequester, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m223119r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function0 function0, String str, C3143y c3143y) {
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i12.setValue("");
            function0.invoke();
        } else {
            interfaceC53449i12.setValue(str);
            c3143y.m13095g();
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m223120s(String str, String str2, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C3143y c3143y, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223118q(str, str2, function0, interfaceC53449i1, interfaceC53449i12, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m223121t(final SweepstakesSignUpData sweepstakesSignUpData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-941593419);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesSignUpData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-941593419, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.BackgroundLayer (SweepstakesSignUp.kt:99)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(sweepstakesSignUpData.getBackgroundImageUrl(), false, null, false, 14, null), null, null, null, EnumC62199a.f247576m, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24576, 0, 8174);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223122u(sweepstakesSignUpData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m223122u(SweepstakesSignUpData sweepstakesSignUpData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223121t(sweepstakesSignUpData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m223123v(@NotNull final String description, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2099290978);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(description) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2099290978, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.Description (SweepstakesSignUp.kt:227)");
            }
            C18465v0.m46468a(description, new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(Modifier.INSTANCE, "DESCRIPTION"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223124w(description, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m223124w(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223123v(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m223125x(final SweepstakesSignUpData sweepstakesSignUpData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2073023937);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sweepstakesSignUpData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2073023937, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.Footer (SweepstakesSignUp.kt:182)");
            }
            SpannableText footer = sweepstakesSignUpData.getFooter();
            if (footer != null) {
                C18409b0.m45711a(new AbstractC72106j.a(C45928f.m144646m(footer, interfaceC3048aMo12172C, 0), C18515R.color.neutral__1__50, EnumC72105i.f289075f, false, (CharSequence) null, 24, (DefaultConstructorMarker) null), C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "FOOTER"), null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223126y(sweepstakesSignUpData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m223126y(SweepstakesSignUpData sweepstakesSignUpData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223125x(sweepstakesSignUpData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m223127z(@NotNull final String heading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-159580636);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-159580636, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.signup.Heading (SweepstakesSignUp.kt:215)");
            }
            C18465v0.m46468a(heading, new AbstractC52073a.g(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(Modifier.INSTANCE, "HEADING"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.g.f208131f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t12.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71359s.m223082A(heading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
