package hy2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import du3.C23268a;
import fz2.C28638r;
import iy2.C35794c;
import iy2.C35795d;
import iy2.C35796e;
import java.util.List;
import jy2.C38440a;
import jy2.C38441b;
import k22.C38626e;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ky2.C42467o3;
import ma.AbstractC46506w0;
import md0.AuthenticationConfigInput;
import md0.ContextInput;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import px2.InterfaceC61538a;
import py2.InterfaceC61684g;
import qy2.C63448e;
import rz2.C66892f0;
import rz2.C66903q;
import si2.C68779c;
import tz2.AbstractC74583o;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vx2.AbstractC78518i0;
import vx2.C78508d0;
import vx2.C78512f0;
import vx2.ChatConfigs;
import vx2.ChatOptions;
import vx2.ParticipantData;
import xv3.InterfaceC84103o0;

/* compiled from: RomieChat.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ak\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000626\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u008b\u0001\u0010 \u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000626\u0010\u001f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\bH\u0007¢\u0006\u0004\b \u0010!\u001a/\u0010\"\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lvx2/e;", "chatConfigs", "Lvx2/j;", "chatOptions", "Lpx2/a;", "conversationDataSource", "Lpy2/g;", "router", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "tripId", "", "landBackToChat", "", "onDismiss", "e", "(Lvx2/e;Lvx2/j;Lpx2/a;Lpy2/g;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ljy2/a;", "romieViewModel", "Landroidx/compose/ui/platform/p2;", "keyboardController", "Ln0/i1;", "getWebSocketCreds", "Landroid/content/Context;", "appContext", "Lvx2/d0;", "chatParticipantsStates", "Lhy2/v2;", "romieTrackingProvider", "onCloseClick", "i", "(Ljy2/a;Landroidx/compose/ui/platform/p2;Ln0/i1;Landroid/content/Context;Lvx2/d0;Lhy2/v2;Lpy2/g;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "m", "(Lvx2/e;Lvx2/j;Lpx2/a;Lhy2/v2;Landroidx/compose/runtime/a;I)Ljy2/a;", "Lmd0/u40;", "src", "l", "(Lmd0/u40;)Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.p2 */
/* loaded from: classes2.dex */
public final class C33351p2 {

    /* compiled from: RomieChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.RomieChatKt$RomieChat$2$1", m123675f = "RomieChat.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hy2.p2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f125651d;

        /* renamed from: e */
        public final /* synthetic */ C38440a f125652e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C38440a c38440a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f125652e = c38440a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f125652e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f125651d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f125652e.m219031p4();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f125653d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f125653d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f125653d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.p2$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f125654d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f125655e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f125656f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1 f125657g;

        /* renamed from: h */
        public final /* synthetic */ C38440a f125658h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3514p2 f125659i;

        /* renamed from: j */
        public final /* synthetic */ Function2 f125660j;

        /* renamed from: k */
        public final /* synthetic */ Context f125661k;

        /* renamed from: l */
        public final /* synthetic */ C78508d0 f125662l;

        /* renamed from: m */
        public final /* synthetic */ C33375v2 f125663m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1 f125664n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC61684g f125665o;

        /* renamed from: p */
        public final /* synthetic */ String f125666p;

        /* renamed from: q */
        public final /* synthetic */ ContextInput f125667q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, InterfaceC53449i1 interfaceC53449i1, C38440a c38440a, InterfaceC3514p2 interfaceC3514p2, Function2 function2, Context context, C78508d0 c78508d0, C33375v2 c33375v2, InterfaceC53449i1 interfaceC53449i12, InterfaceC61684g interfaceC61684g, String str, ContextInput contextInput) {
            super(2);
            this.f125655e = constraintLayoutScope;
            this.f125656f = function0;
            this.f125657g = interfaceC53449i1;
            this.f125658h = c38440a;
            this.f125659i = interfaceC3514p2;
            this.f125660j = function2;
            this.f125661k = context;
            this.f125662l = c78508d0;
            this.f125663m = c33375v2;
            this.f125664n = interfaceC53449i12;
            this.f125665o = interfaceC61684g;
            this.f125666p = str;
            this.f125667q = contextInput;
            this.f125654d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            int helpersHashCode = this.f125655e.getHelpersHashCode();
            this.f125655e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f125655e;
            interfaceC3048a2.mo12271u(-543785366);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            if (C35794c.m107049e(interfaceC3048a2, 0)) {
                interfaceC3048a2.mo12271u(-543790172);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(536650252);
                boolean zMo12268t = interfaceC3048a2.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new d(c3662gM15584b);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), "RomieToolbar");
                InterfaceC53449i1 interfaceC53449i1 = this.f125657g;
                interfaceC3048a2.mo12271u(536661791);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(this.f125658h) | interfaceC3048a2.mo12268t(this.f125659i) | interfaceC3048a2.mo12268t(this.f125660j) | interfaceC3048a2.mo12203Q(this.f125661k);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new e(this.f125658h, this.f125659i, this.f125660j, this.f125661k);
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C33371u2.m98824c(modifierM15206a, false, interfaceC53449i1, (Function0) objMo12199O2, interfaceC3048a2, 384, 2);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-542562665);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(536689836);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(c3662gM15584b);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new f(c3662gM15584b);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(constraintLayoutScope.m15580o(companion2, c3662gM15583a, (Function1) objMo12199O3), "AiAgentToolBar");
                InterfaceC53449i1 interfaceC53449i12 = this.f125657g;
                List<ParticipantData> listM246469a = this.f125662l.m246469a();
                interfaceC3048a2.mo12271u(536703743);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(this.f125658h) | interfaceC3048a2.mo12268t(this.f125659i) | interfaceC3048a2.mo12268t(this.f125660j) | interfaceC3048a2.mo12203Q(this.f125661k);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new g(this.f125658h, this.f125659i, this.f125660j, this.f125661k);
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                C33357r0.m98728c(modifierM15206a2, false, interfaceC53449i12, listM246469a, (Function0) objMo12199O4, interfaceC3048a2, 384, 2);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12262r();
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048a2.mo12271u(536730908);
            boolean zMo12268t3 = interfaceC3048a2.mo12268t(c3662gM15583a);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12268t3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new h(c3662gM15583a);
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion3, c3662gM15584b, (Function1) objMo12199O5);
            interfaceC3048a2.mo12271u(536740433);
            boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(this.f125663m) | interfaceC3048a2.mo12203Q(this.f125658h) | interfaceC3048a2.mo12268t(this.f125664n);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new i(this.f125663m, this.f125658h, this.f125664n);
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            Function0 function0 = (Function0) objMo12199O6;
            interfaceC3048a2.mo12262r();
            C38440a c38440a = this.f125658h;
            InterfaceC61684g interfaceC61684g = this.f125665o;
            interfaceC3048a2.mo12271u(536750161);
            boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(this.f125658h);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12203Q4 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new j(this.f125658h);
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            interfaceC3048a2.mo12262r();
            C42467o3.m133707T(modifierM15580o, function0, c38440a, false, interfaceC61684g, (Function1) objMo12199O7, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12271u(536752707);
            if (((Boolean) this.f125657g.getValue()).booleanValue()) {
                boolean zBooleanValue = ((Boolean) this.f125657g.getValue()).booleanValue();
                String str = StringsKt.m130358w1(this.f125666p, '/') + "/legal/ai-terms?" + C33351p2.m98715l(this.f125667q);
                interfaceC3048a.mo12271u(536758587);
                Object objMo12199O8 = interfaceC3048a.mo12199O();
                if (objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O8 = new k(this.f125657g);
                    interfaceC3048a.mo12187I(objMo12199O8);
                }
                interfaceC3048a.mo12262r();
                C63448e.m197561i(zBooleanValue, str, (Function0) objMo12199O8, interfaceC3048a, 384);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f125655e.getHelpersHashCode() != helpersHashCode) {
                this.f125656f.invoke();
            }
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125668d;

        public d(C3662g c3662g) {
            this.f125668d = c3662g;
        }

        /* renamed from: a */
        public final void m98717a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f125668d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98717a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C38440a f125669d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3514p2 f125670e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, Boolean, Unit> f125671f;

        /* renamed from: g */
        public final /* synthetic */ Context f125672g;

        /* JADX WARN: Multi-variable type inference failed */
        public e(C38440a c38440a, InterfaceC3514p2 interfaceC3514p2, Function2<? super String, ? super Boolean, Unit> function2, Context context) {
            this.f125669d = c38440a;
            this.f125670e = interfaceC3514p2;
            this.f125671f = function2;
            this.f125672g = context;
        }

        /* renamed from: a */
        public final void m98718a() {
            this.f125669d.mo114993A4(AbstractC78518i0.c.f321666a);
            InterfaceC3514p2 interfaceC3514p2 = this.f125670e;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14995b();
            }
            this.f125671f.invoke("", Boolean.TRUE);
            C78512f0 c78512f0 = new C78512f0(0, 0L, 0L, 7, null);
            C35795d sessionTracker = this.f125669d.getSessionTracker();
            C35796e.Companion companion = C35796e.INSTANCE;
            if (c78512f0.m246479b(sessionTracker, companion.m107051a(this.f125672g), System.currentTimeMillis())) {
                companion.m107054d(this.f125672g, "romie_chat_dismissed", true);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m98718a();
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125673d;

        public f(C3662g c3662g) {
            this.f125673d = c3662g;
        }

        /* renamed from: a */
        public final void m98719a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f125673d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98719a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$g */
    public static final class g implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C38440a f125674d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3514p2 f125675e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, Boolean, Unit> f125676f;

        /* renamed from: g */
        public final /* synthetic */ Context f125677g;

        /* JADX WARN: Multi-variable type inference failed */
        public g(C38440a c38440a, InterfaceC3514p2 interfaceC3514p2, Function2<? super String, ? super Boolean, Unit> function2, Context context) {
            this.f125674d = c38440a;
            this.f125675e = interfaceC3514p2;
            this.f125676f = function2;
            this.f125677g = context;
        }

        /* renamed from: a */
        public final void m98720a() {
            this.f125674d.mo114993A4(AbstractC78518i0.c.f321666a);
            InterfaceC3514p2 interfaceC3514p2 = this.f125675e;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14995b();
            }
            this.f125676f.invoke("", Boolean.TRUE);
            C78512f0 c78512f0 = new C78512f0(0, 0L, 0L, 7, null);
            C35795d sessionTracker = this.f125674d.getSessionTracker();
            C35796e.Companion companion = C35796e.INSTANCE;
            if (c78512f0.m246479b(sessionTracker, companion.m107051a(this.f125677g), System.currentTimeMillis())) {
                companion.m107054d(this.f125677g, "romie_chat_dismissed", true);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m98720a();
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125678d;

        public h(C3662g c3662g) {
            this.f125678d = c3662g;
        }

        /* renamed from: a */
        public final void m98721a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f125678d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98721a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$i */
    public static final class i implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33375v2 f125679d;

        /* renamed from: e */
        public final /* synthetic */ C38440a f125680e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f125681f;

        public i(C33375v2 c33375v2, C38440a c38440a, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f125679d = c33375v2;
            this.f125680e = c38440a;
            this.f125681f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m98722a() {
            this.f125679d.mo98847i(this.f125680e.getConversationContextInput().m162106e().m146515a());
            this.f125681f.setValue(Boolean.TRUE);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m98722a();
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$j */
    public static final class j implements Function1<AbstractC78518i0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C38440a f125682d;

        public j(C38440a c38440a) {
            this.f125682d = c38440a;
        }

        /* renamed from: a */
        public final void m98723a(AbstractC78518i0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f125682d.mo114993A4(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC78518i0 abstractC78518i0) {
            m98723a(abstractC78518i0);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.p2$k */
    public static final class k implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f125683d;

        public k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f125683d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m98724a() {
            this.f125683d.setValue(Boolean.valueOf(!r1.getValue().booleanValue()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m98724a();
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.RomieChatKt$getRomieViewModel$1$1", m123675f = "RomieChat.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hy2.p2$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f125684d;

        /* renamed from: e */
        public final /* synthetic */ ChatConfigs f125685e;

        /* renamed from: f */
        public final /* synthetic */ C38440a f125686f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ChatConfigs chatConfigs, C38440a c38440a, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f125685e = chatConfigs;
            this.f125686f = c38440a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f125685e, this.f125686f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f125684d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f125685e.getInitialPrompt().length() > 0) {
                this.f125686f.m115002X4();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m98708e(@NotNull final ChatConfigs chatConfigs, @NotNull final ChatOptions chatOptions, @NotNull final InterfaceC61538a conversationDataSource, InterfaceC61684g interfaceC61684g, @NotNull final Function2<? super String, ? super Boolean, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final InterfaceC61684g interfaceC61684g2;
        Intrinsics.checkNotNullParameter(chatConfigs, "chatConfigs");
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(conversationDataSource, "conversationDataSource");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(827908957);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(chatConfigs) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(chatOptions) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(conversationDataSource) : interfaceC3048aMo12172C.mo12203Q(conversationDataSource) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC61684g) : interfaceC3048aMo12172C.mo12203Q(interfaceC61684g) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 16384 : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC61684g2 = interfaceC61684g;
        } else {
            InterfaceC61684g interfaceC61684g3 = i17 != 0 ? null : interfaceC61684g;
            if (C3049b.m12463J()) {
                C3049b.m12472S(827908957, i18, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.RomieChat (RomieChat.kt:60)");
            }
            InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C33375v2 c33375v2 = new C33375v2(interfaceC74591w.getTracking());
            C38440a c38440aM98716m = m98716m(chatConfigs, chatOptions, conversationDataSource, c33375v2, interfaceC3048aMo12172C, i18 & 1022);
            C78508d0 chatParticipantStates = c38440aM98716m.getChatParticipantStates();
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1704394344);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: hy2.l2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33351p2.m98709f();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            C35796e.INSTANCE.m107054d(context, "romie_chat_dismissed", false);
            interfaceC3048aMo12172C.mo12271u(1704407426);
            boolean z14 = (i18 & 57344) == 16384;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function2() { // from class: hy2.m2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C33351p2.m98710g(onDismiss, (String) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC61684g interfaceC61684g4 = interfaceC61684g3;
            m98712i(c38440aM98716m, interfaceC3514p2, interfaceC53449i1, context, chatParticipantStates, c33375v2, interfaceC61684g4, (Function2) objMo12199O2, interfaceC3048aMo12172C, (i18 << 9) & 3670016, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1704415669);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c38440aM98716m);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new a(c38440aM98716m, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC61684g2 = interfaceC61684g4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33351p2.m98711h(chatConfigs, chatOptions, conversationDataSource, interfaceC61684g2, onDismiss, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final InterfaceC53449i1 m98709f() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: g */
    public static final Unit m98710g(Function2 function2, String tripId, boolean z14) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        function2.invoke(tripId, Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m98711h(ChatConfigs chatConfigs, ChatOptions chatOptions, InterfaceC61538a interfaceC61538a, InterfaceC61684g interfaceC61684g, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98708e(chatConfigs, chatOptions, interfaceC61538a, interfaceC61684g, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce A[PHI: r14
  0x00ce: PHI (r14v20 int) = (r14v1 int), (r14v7 int), (r14v8 int) binds: [B:65:0x00cc, B:75:0x00e6, B:74:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0123  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98712i(@org.jetbrains.annotations.NotNull final jy2.C38440a r24, final androidx.compose.p019ui.platform.InterfaceC3514p2 r25, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r26, @org.jetbrains.annotations.NotNull final android.content.Context r27, @org.jetbrains.annotations.NotNull final vx2.C78508d0 r28, @org.jetbrains.annotations.NotNull final hy2.C33375v2 r29, py2.InterfaceC61684g r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33351p2.m98712i(jy2.a, androidx.compose.ui.platform.p2, n0.i1, android.content.Context, vx2.d0, hy2.v2, py2.g, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m98713j(C38440a c38440a, InterfaceC3514p2 interfaceC3514p2, InterfaceC53449i1 interfaceC53449i1, Context context, C78508d0 c78508d0, C33375v2 c33375v2, InterfaceC61684g interfaceC61684g, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98712i(c38440a, interfaceC3514p2, interfaceC53449i1, context, c78508d0, c33375v2, interfaceC61684g, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final String m98715l(ContextInput contextInput) {
        return "locale=" + contextInput.getLocale() + "&siteid=" + contextInput.getSiteId();
    }

    @NotNull
    /* renamed from: m */
    public static final C38440a m98716m(@NotNull ChatConfigs chatConfigs, @NotNull ChatOptions chatOptions, @NotNull InterfaceC61538a conversationDataSource, @NotNull C33375v2 romieTrackingProvider, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(chatConfigs, "chatConfigs");
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(conversationDataSource, "conversationDataSource");
        Intrinsics.checkNotNullParameter(romieTrackingProvider, "romieTrackingProvider");
        interfaceC3048a.mo12271u(-921109155);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-921109155, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.getRomieViewModel (RomieChat.kt:202)");
        }
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        interfaceC3048a.mo12271u(2022985496);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            objMo12199O = companion2.m146519c(new AuthenticationConfigInput(companion2.m146519c(chatConfigs.getAuthToken()), null, 2, null));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        AbstractC46506w0<AuthenticationConfigInput> abstractC46506w0 = (AbstractC46506w0) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        C68779c c68779c = new C68779c(context);
        String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048a.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
        C38626e c38626e = new C38626e(context, "commCenter", c68779c);
        C28638r c28638r = new C28638r(context);
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        C38441b c38441b = new C38441b(conversationDataSource, chatOptions, c68779c);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C38440a.class), interfaceC4101i1M258235a, null, c38441b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C38440a c38440a = (C38440a) abstractC4086d1M258242e;
        c38440a.m114997S4(interfaceC59117aCreate, contextInputM209675E, abstractC46506w0, interfaceC74589u, romieTrackingProvider, chatConfigs, pointOfSaleUrl, c38626e, c28638r, abstractC74583o);
        String initialPrompt = chatConfigs.getInitialPrompt();
        interfaceC3048a.mo12271u(2023028338);
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(chatConfigs)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(c38440a);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new l(chatConfigs, c38440a, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(initialPrompt, (Function2) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c38440a;
    }
}
