package my2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import java.util.UUID;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import m01.FormLinkSelected;
import my2.C53377i;
import org.jetbrains.annotations.NotNull;
import ox2.C58507b;
import p396l2.C42769r;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import t01.Event;
import t01.Experience;
import t01.Form;
import t01.FormPresented;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CoachMarkContainer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001aA\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0017\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "preferenceKey", "Lkotlin/Function0;", "", "content", "onClick", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "pageNameDetailed", "Lm01/d;", "r", "(Ljava/lang/String;)Lm01/d;", "Landroid/content/Context;", "appContext", "s", "(Landroid/content/Context;Ljava/lang/String;)V", "Lt01/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt01/d;", "getAiagentCoachMarkImpression", "()Lt01/d;", "aiagentCoachMarkImpression", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: my2.i */
/* loaded from: classes2.dex */
public final class C53377i {

    /* renamed from: a */
    @NotNull
    public static final FormPresented f213955a;

    /* compiled from: CoachMarkContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.coachmark.CoachMarkContainerKt$CoachMarkContainer$4$1", m123675f = "CoachMarkContainer.kt", m123676l = {117}, m123677m = "invokeSuspend")
    /* renamed from: my2.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213956d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f213957e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super String, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f213957e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f213957e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f213956d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f213956d = 1;
                if (C84143y0.m264760b(12000L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f213957e.invoke("Coach mark timed out");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoachMarkContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: my2.i$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f213958d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f213959e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f213960f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Ref.ObjectRef<InterfaceC84046b2> objectRef, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f213958d = objectRef;
            this.f213959e = function0;
            this.f213960f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m167280i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Dismiss the AI Agent banner");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m167281k(Ref.ObjectRef objectRef, Function0 function0, Function1 function1) {
            InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) objectRef.f160328d;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            function0.invoke();
            function1.invoke("Close icon clicked");
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m167282h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(534985423, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.coachmark.CoachMarkContainer.<anonymous>.<anonymous>.<anonymous> (CoachMarkContainer.kt:135)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-47978308);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: my2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53377i.b.m167280i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "coachMarkButtonTag");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, null, 2, null), null, true, false, false, null, 112, null);
            final Ref.ObjectRef<InterfaceC84046b2> objectRef = this.f213958d;
            final Function0<Unit> function0 = this.f213959e;
            final Function1<String, Unit> function1 = this.f213960f;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, new Function0() { // from class: my2.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C53377i.b.m167281k(objectRef, function0, function1);
                }
            }, modifierM15206a, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m167282h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"my2/i$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: my2.i$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f213961a;

        /* renamed from: b */
        public final /* synthetic */ Context f213962b;

        /* renamed from: c */
        public final /* synthetic */ String f213963c;

        /* renamed from: d */
        public final /* synthetic */ Function1 f213964d;

        public c(Ref.ObjectRef objectRef, Context context, String str, Function1 function1) {
            this.f213961a = objectRef;
            this.f213962b = context;
            this.f213963c = str;
            this.f213964d = function1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) this.f213961a.f160328d;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            if (C58507b.INSTANCE.m182873a(this.f213962b, this.f213963c, 0) == 1) {
                this.f213964d.invoke("User navigated away from app");
            }
        }
    }

    static {
        Event event = new Event(null, "aiagent", null, null, "aiagent.home.coachmark.presented", 13, null);
        Experience experience = new Experience("home", "CoachMark above FAB Shown");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        f213955a = new FormPresented(event, experience, new Form("aiagent", string), null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f3  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167265g(androidx.compose.p019ui.Modifier r136, @org.jetbrains.annotations.NotNull final java.lang.String r137, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r138, kotlin.jvm.functions.Function0<kotlin.Unit> r139, androidx.compose.runtime.InterfaceC3048a r140, final int r141, final int r142) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: my2.C53377i.m167265g(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m167266h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m167267i(Context context, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, String trackingDetail) {
        Intrinsics.checkNotNullParameter(trackingDetail, "trackingDetail");
        m167277s(context, str);
        interfaceC53449i1.setValue(Boolean.FALSE);
        InterfaceC74590v.a.m234668b(interfaceC74590v, m167276r(trackingDetail), null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final InterfaceC53418c0 m167268j(Ref.ObjectRef objectRef, Context context, String str, Function1 function1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new c(objectRef, context, str, function1);
    }

    /* renamed from: k */
    public static final Unit m167269k(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m167275q(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m167273o(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [T, xv3.b2] */
    /* renamed from: l */
    public static final Unit m167270l(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Ref.ObjectRef objectRef, InterfaceC84103o0 interfaceC84103o0, Function1 function1) {
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            InterfaceC74590v.a.m234668b(interfaceC74590v, f213955a, null, 2, null);
            objectRef.f160328d = C84086k.m264625d(interfaceC84103o0, null, null, new a(function1, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m167271m(Modifier modifier, String str, Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167265g(modifier, str, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final int m167272n(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: o */
    public static final void m167273o(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: p */
    public static final int m167274p(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: q */
    public static final void m167275q(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    @NotNull
    /* renamed from: r */
    public static final FormLinkSelected m167276r(@NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
        return new FormLinkSelected(new m01.Event(null, "aiagent", null, null, "aiagent.home.coachmark", 13, null), new m01.Experience("home", pageNameDetailed), null, null, 12, null);
    }

    /* renamed from: s */
    public static final void m167277s(@NotNull Context appContext, @NotNull String preferenceKey) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(preferenceKey, "preferenceKey");
        C58507b.INSTANCE.m182876d(appContext, preferenceKey, 0);
    }
}
