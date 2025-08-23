package hy2;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import fz2.C28639s;
import iy2.C35796e;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42769r;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sb3.EnumC68193r;
import tz2.InterfaceC74571c;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: ExitSurveyBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aI\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aA\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0010\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u0015H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aK\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0001¢\u0006\u0004\b\"\u0010#¨\u0006(²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "preferenceKey", "Lkotlin/Function0;", "", "onDismiss", "y", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Ln0/i1;", "", "showThankYouToast", "Lfz2/s;", "urlHandler", "Lhy2/v2;", "tracking", "isAiAgent", "c0", "(Landroid/content/Context;Ln0/i1;Lfz2/s;Lhy2/v2;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function1;", "E", "(Lhy2/v2;Landroidx/compose/material/f2;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "showTextInput", "Q", "(Lhy2/v2;Ln0/i1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "onHelpfulClicked", "e0", "(Lhy2/v2;Ln0/i1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isPositiveFeedback", "H", "(Lhy2/v2;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "i0", "(Landroidx/compose/runtime/a;I)Ln0/d3;", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "isImeVisible", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.t1 */
/* loaded from: classes2.dex */
public final class C33366t1 {

    /* compiled from: ExitSurveyBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.ExitSurveyBottomSheetKt$ExitSurvey$3$1$1", m123675f = "ExitSurveyBottomSheet.kt", m123676l = {145}, m123677m = "invokeSuspend")
    /* renamed from: hy2.t1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f125755d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f125756e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f125756e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f125756e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f125755d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f125756e;
                this.f125755d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"hy2/t1$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.t1$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ SharedPreferences f125757a;

        /* renamed from: b */
        public final /* synthetic */ SharedPreferences.OnSharedPreferenceChangeListener f125758b;

        public b(SharedPreferences sharedPreferences, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            this.f125757a = sharedPreferences;
            this.f125758b = onSharedPreferenceChangeListener;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f125757a.unregisterOnSharedPreferenceChangeListener(this.f125758b);
        }
    }

    /* compiled from: ExitSurveyBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.t1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33375v2 f125759d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f125760e;

        /* renamed from: f */
        public final /* synthetic */ boolean f125761f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f125762g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f125763h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(C33375v2 c33375v2, InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
            this.f125759d = c33375v2;
            this.f125760e = interfaceC53449i1;
            this.f125761f = z14;
            this.f125762g = function1;
            this.f125763h = function0;
        }

        /* renamed from: a */
        public final void m98818a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(281120308, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.ExitSurveyBottomSheet.<anonymous> (ExitSurveyBottomSheet.kt:220)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null);
            C33375v2 c33375v2 = this.f125759d;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f125760e;
            boolean z14 = this.f125761f;
            Function1<Boolean, Unit> function1 = this.f125762g;
            Function0<Unit> function0 = this.f125763h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C33366t1.m98769Q(c33375v2, interfaceC53449i1, z14, function1, function0, interfaceC3048a, 48);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98818a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExitSurveyBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.ExitSurveyBottomSheetKt$ShowThankYouToast$2$1", m123675f = "ExitSurveyBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hy2.t1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f125764d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f125765e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f125766f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f125767g;

        /* renamed from: h */
        public final /* synthetic */ C28639s f125768h;

        /* renamed from: i */
        public final /* synthetic */ String f125769i;

        /* renamed from: j */
        public final /* synthetic */ Context f125770j;

        /* renamed from: k */
        public final /* synthetic */ C33375v2 f125771k;

        /* renamed from: l */
        public final /* synthetic */ boolean f125772l;

        /* compiled from: ExitSurveyBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.ExitSurveyBottomSheetKt$ShowThankYouToast$2$1$1", m123675f = "ExitSurveyBottomSheet.kt", m123676l = {174}, m123677m = "invokeSuspend")
        /* renamed from: hy2.t1$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f125773d;

            /* renamed from: e */
            public final /* synthetic */ C2749h3 f125774e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f125775f;

            /* renamed from: g */
            public final /* synthetic */ C28639s f125776g;

            /* renamed from: h */
            public final /* synthetic */ String f125777h;

            /* renamed from: i */
            public final /* synthetic */ Context f125778i;

            /* renamed from: j */
            public final /* synthetic */ C33375v2 f125779j;

            /* renamed from: k */
            public final /* synthetic */ boolean f125780k;

            /* compiled from: ExitSurveyBottomSheet.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: hy2.t1$d$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89770a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f125781a;

                static {
                    int[] iArr = new int[EnumC2754i3.values().length];
                    try {
                        iArr[EnumC2754i3.ActionPerformed.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2754i3.Dismissed.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f125781a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2749h3 c2749h3, InterfaceC53449i1<Boolean> interfaceC53449i1, C28639s c28639s, String str, Context context, C33375v2 c33375v2, boolean z14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f125774e = c2749h3;
                this.f125775f = interfaceC53449i1;
                this.f125776g = c28639s;
                this.f125777h = str;
                this.f125778i = context;
                this.f125779j = c33375v2;
                this.f125780k = z14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f125774e, this.f125775f, this.f125776g, this.f125777h, this.f125778i, this.f125779j, this.f125780k, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f125773d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2749h3 c2749h3 = this.f125774e;
                    EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
                    this.f125773d = 1;
                    obj = c2749h3.m10862d("Thank you for your feedback!", "View trips", enumC2739f3, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f125775f;
                C28639s c28639s = this.f125776g;
                String str = this.f125777h;
                Context context = this.f125778i;
                C33375v2 c33375v2 = this.f125779j;
                boolean z14 = this.f125780k;
                int i15 = C89770a.f125781a[((EnumC2754i3) obj).ordinal()];
                if (i15 == 1) {
                    interfaceC53449i1.setValue(Boxing.m123669a(false));
                    C28639s.m85305b(c28639s, StringsKt.m130358w1(str, '/') + "/mobile/deeplink/trips", context, false, 4, null);
                    C33375v2.m98840b(c33375v2, EnumC33355q2.f125709i, null, false, z14, 6, null);
                } else {
                    if (i15 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC53449i1.setValue(Boxing.m123669a(false));
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, InterfaceC53449i1<Boolean> interfaceC53449i1, C28639s c28639s, String str, Context context, C33375v2 c33375v2, boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f125765e = interfaceC84103o0;
            this.f125766f = c2749h3;
            this.f125767g = interfaceC53449i1;
            this.f125768h = c28639s;
            this.f125769i = str;
            this.f125770j = context;
            this.f125771k = c33375v2;
            this.f125772l = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f125765e, this.f125766f, this.f125767g, this.f125768h, this.f125769i, this.f125770j, this.f125771k, this.f125772l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f125764d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f125765e, null, null, new a(this.f125766f, this.f125767g, this.f125768h, this.f125769i, this.f125770j, this.f125771k, this.f125772l, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"hy2/t1$e", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.t1$e */
    public static final class e implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ View f125782a;

        /* renamed from: b */
        public final /* synthetic */ ViewTreeObserver.OnPreDrawListener f125783b;

        public e(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f125782a = view;
            this.f125783b = onPreDrawListener;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f125782a.getViewTreeObserver().removeOnPreDrawListener(this.f125783b);
        }
    }

    /* renamed from: A */
    public static final InterfaceC53418c0 m98753A(SharedPreferences sharedPreferences, final String str, final InterfaceC53449i1 interfaceC53449i1, final Context context, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: hy2.q1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str2) {
                C33366t1.m98754B(str, interfaceC53449i1, context, sharedPreferences2, str2);
            }
        };
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return new b(sharedPreferences, onSharedPreferenceChangeListener);
    }

    /* renamed from: B */
    public static final void m98754B(String str, InterfaceC53449i1 interfaceC53449i1, Context context, SharedPreferences sharedPreferences, String str2) {
        if (Intrinsics.m123810e(str2, str)) {
            interfaceC53449i1.setValue(Boolean.valueOf(C35796e.INSTANCE.m107052b(context, str)));
        }
    }

    /* renamed from: C */
    public static final Unit m98755C(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m98756D(Context context, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C35796e.Companion companion = C35796e.INSTANCE;
        companion.m107053c(context, jCurrentTimeMillis);
        companion.m107054d(context, "romie_chat_dismissed", false);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m98757E(@NotNull final C33375v2 tracking, @NotNull final C2738f2 state, final boolean z14, @NotNull final Function1<? super Boolean, Unit> showThankYouToast, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(showThankYouToast, "showThankYouToast");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1876989515);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tracking) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(showThankYouToast) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 16384 : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1876989515, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.ExitSurveyBottomSheet (ExitSurveyBottomSheet.kt:205)");
            }
            if (state.m10812l()) {
                interfaceC3048aMo12172C.mo12271u(-1924963543);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1924956800);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 896) == 256) | ((57344 & i16) == 16384);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hy2.n1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33366t1.m98758F(tracking, z14, onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(new AbstractC7990d.f("", (Function0) objMo12199O2, null, null, null, null, false, C76975c.m241308e(281120308, true, new c(tracking, interfaceC53449i1, z14, showThankYouToast, onDismiss), interfaceC3048aMo12172C, 54), 60, null), C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null), state, true, true, false, null, interfaceC3048aMo12172C, 224304 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6) | ((i16 << 3) & 896), 64);
            } else {
                onDismiss.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33366t1.m98759G(tracking, state, z14, showThankYouToast, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m98758F(C33375v2 c33375v2, boolean z14, Function0 function0) {
        C33375v2.m98840b(c33375v2, EnumC33355q2.f125705e, null, false, z14, 6, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m98759G(C33375v2 c33375v2, C2738f2 c2738f2, boolean z14, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98757E(c33375v2, c2738f2, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a5  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98760H(@org.jetbrains.annotations.NotNull final hy2.C33375v2 r39, boolean r40, final boolean r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33366t1.m98760H(hy2.v2, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final int m98761I(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: J */
    public static final void m98762J(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: K */
    public static final Unit m98763K(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Message box with cue in it that asks for your feedback");
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m98764L(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m98765M(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m98762J(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m98766N(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Submit Button");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m98767O(Function1 function1, InterfaceC53449i1 interfaceC53449i1, C33375v2 c33375v2, boolean z14, boolean z15, Function0 function0) {
        function1.invoke(Boolean.TRUE);
        c33375v2.m98841a(EnumC33355q2.f125708h, (String) interfaceC53449i1.getValue(), z14, z15);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m98768P(C33375v2 c33375v2, boolean z14, boolean z15, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98760H(c33375v2, z14, z15, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m98769Q(@NotNull final C33375v2 tracking, @NotNull final InterfaceC53449i1<Boolean> showTextInput, final boolean z14, @NotNull final Function1<? super Boolean, Unit> showThankYouToast, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(showTextInput, "showTextInput");
        Intrinsics.checkNotNullParameter(showThankYouToast, "showThankYouToast");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1152034398);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tracking) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showTextInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(showThankYouToast) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1152034398, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.RomieSurveyUI (ExitSurveyBottomSheet.kt:256)");
            }
            interfaceC3048aMo12172C.mo12271u(-1650344957);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1650343421);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1650341465);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 7, null), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1650335307);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: hy2.r1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33366t1.m98776X(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O4);
            ComposableSize composableSize = new ComposableSize(m98770R(interfaceC53449i1), m98772T(interfaceC53449i12));
            interfaceC3048aMo12172C.mo12271u(-1650324315);
            int i17 = i15 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | (i17 == 256);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: hy2.s1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33366t1.m98777Y(tracking, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, "AiAgentSurveyFeedback", composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            Modifier modifierM7352o = C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 2, null);
            interfaceC3048aMo12172C.mo12271u(-685484078);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: hy2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33366t1.m98778Z((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i15;
            C18465v0.m46468a("How was your conversation?", dVar, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O6, 1, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 6, 56);
            interfaceC3048aMo12172C.mo12271u(-685479373);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: hy2.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33366t1.m98780a0(interfaceC53449i13, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            m98788e0(tracking, showTextInput, z14, (Function1) objMo12199O7, interfaceC3048aMo12172C, i17 | (i18 & 14) | 3072 | (i18 & 112));
            interfaceC3048aMo12172C.mo12244l();
            if (showTextInput.getValue().booleanValue()) {
                m98760H(tracking, m98774V(interfaceC53449i13), z14, showThankYouToast, onDismiss, interfaceC3048aMo12172C, i18 & 65422, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33366t1.m98782b0(tracking, showTextInput, z14, showThankYouToast, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final int m98770R(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: S */
    public static final void m98771S(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: T */
    public static final int m98772T(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: U */
    public static final void m98773U(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: V */
    public static final boolean m98774V(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: W */
    public static final void m98775W(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X */
    public static final Unit m98776X(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m98771S(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m98773U(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m98777Y(C33375v2 c33375v2, boolean z14) {
        C33375v2.m98840b(c33375v2, EnumC33355q2.f125704d, null, false, z14, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m98778Z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "How was your conversation?");
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m98780a0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m98775W(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m98782b0(C33375v2 c33375v2, InterfaceC53449i1 interfaceC53449i1, boolean z14, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98769Q(c33375v2, interfaceC53449i1, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m98784c0(@NotNull final Context context, @NotNull final InterfaceC53449i1<Boolean> showThankYouToast, @NotNull final C28639s urlHandler, @NotNull final C33375v2 tracking, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(showThankYouToast, "showThankYouToast");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1874021258);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showThankYouToast) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(urlHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1874021258, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.ShowThankYouToast (ExitSurveyBottomSheet.kt:159)");
            }
            if (showThankYouToast.getValue().booleanValue()) {
                String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
                interfaceC3048aMo12172C.mo12271u(145284928);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new C2749h3();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                C2749h3 c2749h3 = (C2749h3) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O2 = c53498u;
                }
                InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C18467w0.m46480b(C2024l.f10204a.mo7508d(C2043r1.m7573h(companion2, 0.0f, 1, null), companion3.m12799b()), c2749h3, EnumC68193r.f272843e, interfaceC3048aMo12172C, 432, 0);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(145298819);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 112) == 32) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(pointOfSaleUrl) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 57344) == 16384);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    d dVar = new d(coroutineScope, c2749h3, showThankYouToast, urlHandler, pointOfSaleUrl, context, tracking, z15, null);
                    interfaceC3048aMo12172C.mo12187I(dVar);
                    objMo12199O3 = dVar;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33366t1.m98786d0(context, showThankYouToast, urlHandler, tracking, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m98786d0(Context context, InterfaceC53449i1 interfaceC53449i1, C28639s c28639s, C33375v2 c33375v2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98784c0(context, interfaceC53449i1, c28639s, c33375v2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m98788e0(final C33375v2 c33375v2, final InterfaceC53449i1<Boolean> interfaceC53449i1, final boolean z14, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1<Boolean> interfaceC53449i12;
        final InterfaceC53449i1 interfaceC53449i13;
        final InterfaceC53449i1 interfaceC53449i14;
        Object obj;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(811962725);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33375v2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(811962725, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.SurveyButtons (ExitSurveyBottomSheet.kt:308)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(816618867);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(816621043);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i17 = C18515R.drawable.icon__thumb_up;
            boolean zBooleanValue = ((Boolean) interfaceC53449i15.getValue()).booleanValue();
            Integer numValueOf = Integer.valueOf(i17);
            interfaceC3048aMo12172C.mo12271u(816631852);
            int i18 = i15 & 7168;
            int i19 = i15 & 112;
            int i24 = i15 & 896;
            boolean zMo12203Q = (i18 == 2048) | (i19 == 32) | interfaceC3048aMo12172C.mo12203Q(c33375v2) | (i24 == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                interfaceC53449i13 = interfaceC53449i16;
                interfaceC53449i14 = interfaceC53449i15;
                i16 = i24;
                obj = new Function0() { // from class: hy2.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33366t1.m98790f0(function1, interfaceC53449i14, interfaceC53449i12, interfaceC53449i13, c33375v2, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                interfaceC53449i13 = interfaceC53449i16;
                interfaceC53449i14 = interfaceC53449i15;
                obj = objMo12199O3;
                i16 = i24;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i25 = i16;
            C18439k0.m46044c("Helpful", zBooleanValue, companion, numValueOf, null, false, "Button indicating the positive experience", false, null, (Function0) obj, interfaceC3048aMo12172C, 1573254, 432);
            Modifier modifierM7352o = C1998d1.m7352o(companion, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            int i26 = C18515R.drawable.icon__thumb_down;
            boolean zBooleanValue2 = ((Boolean) interfaceC53449i13.getValue()).booleanValue();
            Integer numValueOf2 = Integer.valueOf(i26);
            interfaceC3048aMo12172C.mo12271u(816658260);
            boolean zMo12203Q2 = (i19 == 32) | (i18 == 2048) | interfaceC3048aMo12172C.mo12203Q(c33375v2) | (i25 == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion3.m12453a()) {
                final InterfaceC53449i1 interfaceC53449i17 = interfaceC53449i13;
                final InterfaceC53449i1 interfaceC53449i18 = interfaceC53449i14;
                Function0 function0 = new Function0() { // from class: hy2.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33366t1.m98792g0(function1, interfaceC53449i17, interfaceC53449i1, interfaceC53449i18, c33375v2, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O4 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18439k0.m46044c("Not helpful", zBooleanValue2, modifierM7352o, numValueOf2, null, false, "Button indicating the negative experience", false, null, (Function0) objMo12199O4, interfaceC3048a2, 1572870, 432);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C33366t1.m98794h0(c33375v2, interfaceC53449i1, z14, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m98790f0(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, C33375v2 c33375v2, boolean z14) {
        function1.invoke(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        interfaceC53449i12.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        interfaceC53449i13.setValue(Boolean.FALSE);
        C33375v2.m98840b(c33375v2, EnumC33355q2.f125706f, null, true, z14, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m98792g0(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, C33375v2 c33375v2, boolean z14) {
        function1.invoke(interfaceC53449i1.getValue());
        interfaceC53449i12.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        interfaceC53449i13.setValue(Boolean.FALSE);
        C33375v2.m98840b(c33375v2, EnumC33355q2.f125707g, null, false, z14, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m98794h0(C33375v2 c33375v2, InterfaceC53449i1 interfaceC53449i1, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98788e0(c33375v2, interfaceC53449i1, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: i0 */
    public static final InterfaceC53426d3<Boolean> m98796i0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(604083616);
        if (C3049b.m12463J()) {
            C3049b.m12472S(604083616, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.keyboardAsState (ExitSurveyBottomSheet.kt:422)");
        }
        final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        interfaceC3048a.mo12271u(-1170460251);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Object objMo12231e = interfaceC3048a.mo12231e(C3448c1.m14940u());
        interfaceC3048a.mo12271u(-1170457277);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(view);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: hy2.j1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C33366t1.m98802l0(view, interfaceC53449i1, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(objMo12231e, (Function1) objMo12199O2, interfaceC3048a, 0);
        InterfaceC53426d3<Boolean> interfaceC53426d3M167631r = C53493s2.m167631r(Boolean.valueOf(m98798j0(interfaceC53449i1)), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    /* renamed from: j0 */
    public static final boolean m98798j0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k0 */
    public static final void m98800k0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l0 */
    public static final InterfaceC53418c0 m98802l0(final View view, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: hy2.k1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return C33366t1.m98804m0(view, interfaceC53449i1);
            }
        };
        view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        return new e(view, onPreDrawListener);
    }

    /* renamed from: m0 */
    public static final boolean m98804m0(View view, InterfaceC53449i1 interfaceC53449i1) {
        C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
        boolean z14 = false;
        if (c46032e2M144965F != null && c46032e2M144965F.m145189r(C46032e2.l.m145237d())) {
            z14 = true;
        }
        m98800k0(interfaceC53449i1, z14);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0123  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98816y(@org.jetbrains.annotations.NotNull final java.lang.String r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33366t1.m98816y(java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: z */
    public static final Unit m98817z(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98816y(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
