package ts1;

import android.annotation.SuppressLint;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material3.C2980m1;
import androidx.compose.material3.C2983n1;
import androidx.compose.material3.C2991q0;
import androidx.compose.material3.C2994r1;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabPosition;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import as1.AnalyticsUiState;
import bk0.C6676g;
import bk0.ViewMetadata;
import ca3.C7810a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import cs1.C20614x;
import cs1.EnumC20611u;
import cs1.InboxTabUiState;
import cs1.InterfaceC20613w;
import db3.C21573d;
import db3.C21574e;
import du3.C23268a;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.AbstractC7402n;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.C83826s1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.OptionalContextInput;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42774w;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p662v4.C77249d;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import qq1.C62931l;
import rs1.C65924b;
import rs1.C65925c;
import rz2.C66892f0;
import rz2.C66903q;
import sz2.InterfaceC71247a;
import tr1.C74043a;
import tr1.C74047e;
import ts1.C74120p;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import ur1.C76259f;
import ur1.C76269p;
import ur1.CommunicationCenterAppContext;
import us1.C76426f;
import va3.C77518a;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InboxScreen.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aS\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\b0\rj\u0002`\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aZ\u0010\u001b\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\b0\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\b0\rj\u0002`\u000fH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aG\u0010#\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\b0\rj\u0002`\u000fH\u0003¢\u0006\u0004\b#\u0010$\u001a%\u0010&\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0%H\u0003¢\u0006\u0004\b&\u0010'\u001a%\u0010(\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0%H\u0003¢\u0006\u0004\b(\u0010'\u001a5\u0010/\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020)H\u0003¢\u0006\u0004\b/\u00100\u001a'\u00101\u001a\u00020\b2\u0006\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010.\u001a\u00020)H\u0003¢\u0006\u0004\b1\u00102\u001a+\u00105\u001a\u00020\b2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lur1/d;", "clickProvider", "Lur1/e;", "communicationCenterAppContext", "Lsz2/a;", "notificationPermissionRequester", "Lmd0/cj2;", "optionalContextInput", "", "w", "(Lur1/d;Lur1/e;Lsz2/a;Lmd0/cj2;Landroidx/compose/runtime/a;I)V", "Lcs1/x;", "viewModel", "Lkotlin/Function1;", "Las1/c;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/analytics/TrackAnalytics;", "trackAnalytics", "u", "(Lcs1/x;Lkotlin/jvm/functions/Function1;Lur1/d;Lur1/e;Lsz2/a;Lmd0/cj2;Landroidx/compose/runtime/a;I)V", "", "Lcs1/v;", "tabs", "Lcs1/u;", "Lkotlin/ParameterName;", "name", "tab", "contentByType", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "K", "(Ljava/util/List;Lxv3/o0;Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "J", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "N", "", "isSelected", "onClick", "", "title", "shouldDisplayUnseenBadge", "F", "(ZLkotlin/jvm/functions/Function0;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "H", "(Ljava/lang/String;ZZLandroidx/compose/runtime/a;I)V", "", "onSwipeToTab", "p", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ts1.p */
/* loaded from: classes18.dex */
public final class C74120p {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ts1.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f299469d;

        /* renamed from: e */
        public /* synthetic */ Object f299470e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f299471f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f299472g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f299473h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f299474i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f299471f = interfaceC77835d;
            this.f299472g = coroutineContext;
            this.f299473h = function1;
            this.f299474i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f299471f, this.f299472g, this.f299473h, this.f299474i, continuation);
            aVar.f299470e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f299469d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f299470e;
            this.f299471f.subscribe(Reflection.m123839c(C65925c.class), interfaceC84103o0, this.f299472g, this.f299473h, this.f299474i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreenKt$HandleInboxSignals$2$1", m123675f = "InboxScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ts1.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f299475d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f299476e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f299476e = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f299476e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f299475d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f299476e.publish(new C65924b(null, null, 3, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20614x f299477d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f299478e;

        /* renamed from: f */
        public final /* synthetic */ CommunicationCenterAppContext f299479f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC71247a f299480g;

        /* renamed from: h */
        public final /* synthetic */ OptionalContextInput f299481h;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ts1.p$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<AnalyticsUiState, Unit> {
            public a(Object obj) {
                super(1, obj, C20614x.class, "trackAnalytics", "trackAnalytics(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/analytics/AnalyticsUiState;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AnalyticsUiState analyticsUiState) {
                m233680r(analyticsUiState);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public final void m233680r(AnalyticsUiState analyticsUiState) {
                ((C20614x) this.receiver).m60453y3(analyticsUiState);
            }
        }

        public c(C20614x c20614x, C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, OptionalContextInput optionalContextInput) {
            this.f299477d = c20614x;
            this.f299478e = c76257d;
            this.f299479f = communicationCenterAppContext;
            this.f299480g = interfaceC71247a;
            this.f299481h = optionalContextInput;
        }

        /* renamed from: a */
        public final void m233679a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(243368915, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen.<anonymous> (InboxScreen.kt:130)");
            }
            C20614x c20614x = this.f299477d;
            interfaceC3048a.mo12271u(1793951851);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c20614x);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c20614x);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C74120p.m233673u(c20614x, (Function1) ((KFunction) objMo12199O), this.f299478e, this.f299479f, this.f299480g, this.f299481h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233679a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$d */
    public static final class d implements Function3<EnumC20611u, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OptionalContextInput f299482d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterAppContext f299483e;

        /* renamed from: f */
        public final /* synthetic */ C20614x f299484f;

        /* renamed from: g */
        public final /* synthetic */ C76257d f299485g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC71247a f299486h;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ts1.p$d$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, C20614x.class, "hideUnseenBadgeForNotifications", "hideUnseenBadgeForNotifications()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((C20614x) this.receiver).m60452x3();
            }
        }

        /* compiled from: InboxScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ts1.p$d$b */
        public /* synthetic */ class b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f299487a;

            static {
                int[] iArr = new int[EnumC20611u.values().length];
                try {
                    iArr[EnumC20611u.f71112d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC20611u.f71113e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f299487a = iArr;
            }
        }

        public d(OptionalContextInput optionalContextInput, CommunicationCenterAppContext communicationCenterAppContext, C20614x c20614x, C76257d c76257d, InterfaceC71247a interfaceC71247a) {
            this.f299482d = optionalContextInput;
            this.f299483e = communicationCenterAppContext;
            this.f299484f = c20614x;
            this.f299485g = c76257d;
            this.f299486h = interfaceC71247a;
        }

        /* renamed from: a */
        public final void m233681a(EnumC20611u tab, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(tab, "tab");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(tab) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1347344108, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen.<anonymous> (InboxScreen.kt:155)");
            }
            int i16 = b.f299487a[tab.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(1793981906);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "NotificationsScreen");
                OptionalContextInput optionalContextInput = this.f299482d;
                CommunicationCenterAppContext communicationCenterAppContext = this.f299483e;
                C20614x c20614x = this.f299484f;
                C76257d c76257d = this.f299485g;
                InterfaceC71247a interfaceC71247a = this.f299486h;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(optionalContextInput);
                boolean shouldDisplayPushOptInReminder = communicationCenterAppContext.getShouldDisplayPushOptInReminder();
                interfaceC3048a.mo12271u(-1199451301);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c20614x);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(c20614x);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C83826s1.m263945q(null, abstractC46506w0M146519c, false, c76257d, interfaceC71247a, communicationCenterAppContext, shouldDisplayPushOptInReminder, false, (Function0) ((KFunction) objMo12199O), interfaceC3048a, 12582912, 5);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048a.mo12271u(1793980410);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-220254244);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "MessagesScreen");
                CommunicationCenterAppContext communicationCenterAppContext2 = this.f299483e;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                C76426f.m239448f(null, communicationCenterAppContext2, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(EnumC20611u enumC20611u, InterfaceC3048a interfaceC3048a, Integer num) {
            m233681a(enumC20611u, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InboxTabUiState> f299488d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f299489e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f299490f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<InboxTabUiState> list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
            super(1, Intrinsics.Kotlin.class, "swipeToTab", "InboxScreen$swipeToTab(Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/pager/PagerState;I)V", 0);
            this.f299488d = list;
            this.f299489e = interfaceC84103o0;
            this.f299490f = pagerState;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(int i14) {
            C74120p.m233637E(this.f299488d, this.f299489e, this.f299490f, i14);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InboxTabUiState> f299491d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f299492e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f299493f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AnalyticsUiState, Unit> f299494g;

        /* JADX WARN: Multi-variable type inference failed */
        public f(List<InboxTabUiState> list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, Function1<? super AnalyticsUiState, Unit> function1) {
            this.f299491d = list;
            this.f299492e = interfaceC84103o0;
            this.f299493f = pagerState;
            this.f299494g = function1;
        }

        /* renamed from: a */
        public final void m233682a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1682292932, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen.<anonymous> (InboxScreen.kt:214)");
            }
            List<InboxTabUiState> list = this.f299491d;
            InterfaceC84103o0 interfaceC84103o0 = this.f299492e;
            PagerState pagerState = this.f299493f;
            Function1<AnalyticsUiState, Unit> function1 = this.f299494g;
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
            C74120p.m233671s(interfaceC3048a, 0);
            C74120p.m233643K(list, interfaceC84103o0, pagerState, function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233682a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$g */
    public static final class g implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f299495d;

        /* renamed from: e */
        public final /* synthetic */ Function3<EnumC20611u, InterfaceC3048a, Integer, Unit> f299496e;

        /* renamed from: f */
        public final /* synthetic */ List<InboxTabUiState> f299497f;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ts1.p$g$a */
        public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<EnumC20611u, InterfaceC3048a, Integer, Unit> f299498d;

            /* renamed from: e */
            public final /* synthetic */ List<InboxTabUiState> f299499e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super EnumC20611u, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<InboxTabUiState> list) {
                this.f299498d = function3;
                this.f299499e = list;
            }

            /* renamed from: a */
            public final void m233684a(InterfaceC2296u HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(544039035, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen.<anonymous>.<anonymous> (InboxScreen.kt:226)");
                }
                this.f299498d.invoke(this.f299499e.get(i14).getType(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m233684a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(PagerState pagerState, Function3<? super EnumC20611u, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<InboxTabUiState> list) {
            this.f299495d = pagerState;
            this.f299496e = function3;
            this.f299497f = list;
        }

        /* renamed from: a */
        public final void m233683a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-734172967, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen.<anonymous> (InboxScreen.kt:220)");
            }
            C2287l.m8566a(this.f299495d, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, it.getTop(), 0.0f, 0.0f, 13, null), "InboxHorizontalPager"), null, null, 0, 0.0f, null, null, false, false, null, null, null, C76975c.m241308e(544039035, true, new a(this.f299496e, this.f299497f), interfaceC3048a, 54), interfaceC3048a, 0, 3072, 8188);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m233683a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ts1/p$h", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$h */
    public static final class h implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f299500a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f299501b;

        public h(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f299500a = abstractC4126q;
            this.f299501b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f299500a.mo18746d(this.f299501b);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreenKt$InboxScreen$swipeToTab$1", m123675f = "InboxScreen.kt", m123676l = {200}, m123677m = "invokeSuspend")
    /* renamed from: ts1.p$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f299502d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f299503e;

        /* renamed from: f */
        public final /* synthetic */ int f299504f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(PagerState pagerState, int i14, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f299503e = pagerState;
            this.f299504f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f299503e, this.f299504f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f299502d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f299503e;
                int i15 = this.f299504f;
                C76969y1 c76969y1M240974n = C76914j.m240974n(200, 0, null, 6, null);
                this.f299502d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, i15, 0.0f, c76969y1M240974n, this, 2, null) == objM68194g) {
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$j */
    public static final class j implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f299505d;

        /* renamed from: e */
        public final /* synthetic */ boolean f299506e;

        /* renamed from: f */
        public final /* synthetic */ boolean f299507f;

        public j(String str, boolean z14, boolean z15) {
            this.f299505d = str;
            this.f299506e = z14;
            this.f299507f = z15;
        }

        /* renamed from: a */
        public final void m233685a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1617708914, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxTab.<anonymous> (InboxScreen.kt:364)");
            }
            C74120p.m233640H(this.f299505d, this.f299506e, this.f299507f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233685a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f299508d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C3673l0 c3673l0) {
            super(1);
            this.f299508d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f299508d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f299509d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f299510e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f299511f;

        /* renamed from: g */
        public final /* synthetic */ boolean f299512g;

        /* renamed from: h */
        public final /* synthetic */ String f299513h;

        /* renamed from: i */
        public final /* synthetic */ boolean f299514i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, boolean z14, String str, boolean z15) {
            super(2);
            this.f299510e = constraintLayoutScope;
            this.f299511f = function0;
            this.f299512g = z14;
            this.f299513h = str;
            this.f299514i = z15;
            this.f299509d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            long jM11283i;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f299510e.getHelpersHashCode();
            this.f299510e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f299510e;
            interfaceC3048a.mo12271u(990302603);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1214978857);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = m.f299515d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            if (this.f299512g) {
                interfaceC3048a.mo12271u(-1214969847);
                jM11283i = C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11284j();
            } else {
                interfaceC3048a.mo12271u(-1214969205);
                jM11283i = C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11283i();
            }
            interfaceC3048a.mo12262r();
            int iM99525a = C33519j.INSTANCE.m99525a();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            long jM134875e = C42774w.m134875e(c18518c.m48486v6(interfaceC3048a, i15));
            long jM134875e2 = C42774w.m134875e(c18518c.m48478u6(interfaceC3048a, i15));
            long j14 = jM11283i;
            C2994r1.m12023b(this.f299513h, modifierM15580o, j14, jM134875e, null, EnumC52076d.f208149f.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), abstractC7402nM63398a, 0L, null, C33519j.m99518h(iM99525a), jM134875e2, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129424);
            interfaceC3048a.mo12271u(-1214959974);
            if (this.f299514i) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format("UnseenBadge%s", Arrays.copyOf(new Object[]{this.f299513h}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                Modifier modifierM15206a = C3519q2.m15206a(companion, str);
                interfaceC3048a.mo12271u(-1214948891);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new n(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C7810a.m32195a(new AbstractC77610d.Notification(AbstractC77612f.a.f316525a, AbstractC77607a.b.f316455a), constraintLayoutScope.m15580o(modifierM15206a, c3662gM15584b, (Function1) objMo12199O2), null, null, null, interfaceC3048a, AbstractC77610d.Notification.f316504e, 28);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f299510e.getHelpersHashCode() != helpersHashCode) {
                this.f299511f.invoke();
            }
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$m */
    public static final class m implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final m f299515d = new m();

        /* renamed from: a */
        public final void m233686a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m233686a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$n */
    public static final class n implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f299516d;

        public n(C3662g c3662g) {
            this.f299516d = c3662g;
        }

        /* renamed from: a */
        public final void m233687a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f299516d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f299516d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f299516d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m233687a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$o */
    public static final class o implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f299517d;

        public o(PagerState pagerState) {
            this.f299517d = pagerState;
        }

        /* renamed from: a */
        public final void m233688a(List<TabPosition> tabPosition, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1877351661, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabRow.<anonymous> (InboxScreen.kt:294)");
            }
            Modifier modifierM11970e = C2980m1.f17145a.m11970e(Modifier.INSTANCE, tabPosition.get(this.f299517d.getCurrentPage()));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM11970e, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48494w6(interfaceC3048a, i15), 0.0f, 2, null), C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11284j(), null, 2, null), "InboxTabIndicator"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m233688a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$p */
    public static final class p implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InboxTabUiState> f299518d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f299519e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f299520f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AnalyticsUiState, Unit> f299521g;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreenKt$TabRow$tabsContent$1$1$onTabClick$1$1$1", m123675f = "InboxScreen.kt", m123676l = {259}, m123677m = "invokeSuspend")
        /* renamed from: ts1.p$p$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f299522d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f299523e;

            /* renamed from: f */
            public final /* synthetic */ int f299524f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f299523e = pagerState;
                this.f299524f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f299523e, this.f299524f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f299522d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f299523e;
                    int i15 = this.f299524f;
                    this.f299522d = 1;
                    if (PagerState.animateScrollToPage$default(pagerState, i15, 0.0f, null, this, 6, null) == objM68194g) {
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

        /* JADX WARN: Multi-variable type inference failed */
        public p(List<InboxTabUiState> list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, Function1<? super AnalyticsUiState, Unit> function1) {
            this.f299518d = list;
            this.f299519e = interfaceC84103o0;
            this.f299520f = pagerState;
            this.f299521g = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m233691i(InterfaceC84103o0 interfaceC84103o0, Function1 function1, InboxTabUiState inboxTabUiState, PagerState pagerState, int i14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(pagerState, i14, null), 3, null);
            function1.invoke(inboxTabUiState.getClickAnalytics());
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m233692k(Function1 function1, InboxTabUiState inboxTabUiState) {
            function1.invoke(inboxTabUiState.getImpressionAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m233693h(InterfaceC3048a interfaceC3048a, int i14) {
            final InboxTabUiState inboxTabUiState;
            final Function1<AnalyticsUiState, Unit> function1;
            InterfaceC84103o0 interfaceC84103o0;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1096173678, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabRow.<anonymous> (InboxScreen.kt:255)");
            }
            List<InboxTabUiState> list = this.f299518d;
            final InterfaceC84103o0 interfaceC84103o02 = this.f299519e;
            final PagerState pagerState = this.f299520f;
            final Function1<AnalyticsUiState, Unit> function12 = this.f299521g;
            final int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                final InboxTabUiState inboxTabUiState2 = (InboxTabUiState) obj;
                interfaceC3048a.mo12209T(1537659050, Integer.valueOf(i15));
                interfaceC3048a.mo12271u(1537660192);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o02) | interfaceC3048a.mo12268t(pagerState) | interfaceC3048a.mo12283y(i15) | interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12268t(inboxTabUiState2);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj2 = new Function0() { // from class: ts1.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74120p.p.m233691i(interfaceC84103o02, function12, inboxTabUiState2, pagerState, i15);
                        }
                    };
                    inboxTabUiState = inboxTabUiState2;
                    function1 = function12;
                    interfaceC84103o0 = interfaceC84103o02;
                    interfaceC3048a.mo12187I(obj2);
                    objMo12199O = obj2;
                } else {
                    inboxTabUiState = inboxTabUiState2;
                    function1 = function12;
                    interfaceC84103o0 = interfaceC84103o02;
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                C74120p.m233638F(pagerState.getCurrentPage() == i15, function0, inboxTabUiState.m60439f().invoke(interfaceC3048a, 0), inboxTabUiState.getShouldDisplayUnseenBadge(), interfaceC3048a, 0);
                interfaceC3048a.mo12219Y();
                boolean z14 = inboxTabUiState.getImpressionAnalytics() != null;
                Boolean boolValueOf = Boolean.valueOf(inboxTabUiState.getShouldDisplayUnseenBadge());
                interfaceC3048a.mo12271u(1537677321);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(inboxTabUiState);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ts1.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74120p.p.m233692k(function1, inboxTabUiState);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C76269p.m238935i(z14, boolValueOf, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
                interfaceC84103o02 = interfaceC84103o0;
                function12 = function1;
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233693h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$q */
    public static final class q extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f299525d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C3673l0 c3673l0) {
            super(1);
            this.f299525d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f299525d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ts1.p$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f299526d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f299527e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f299528f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f299529g;

        /* renamed from: h */
        public final /* synthetic */ Function2 f299530h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, PagerState pagerState, Function2 function2) {
            super(2);
            this.f299527e = constraintLayoutScope;
            this.f299528f = function0;
            this.f299529g = pagerState;
            this.f299530h = function2;
            this.f299526d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f299527e.getHelpersHashCode();
            this.f299527e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f299527e;
            interfaceC3048a.mo12271u(1833743002);
            C3662g c3662gM15581p = constraintLayoutScope.m15581p();
            AbstractC3668j.VerticalAnchor verticalAnchorM15675d = constraintLayoutScope.m15675d(0.42f);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1167550648);
            boolean zMo12268t = interfaceC3048a.mo12268t(verticalAnchorM15675d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new s(verticalAnchorM15675d);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2983n1.m11981a(this.f299529g.getCurrentPage(), constraintLayoutScope.m15580o(companion, c3662gM15581p, (Function1) objMo12199O), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), 0L, C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b), C76975c.m241308e(475602794, true, new t(this.f299529g), interfaceC3048a, 54), null, this.f299530h, interfaceC3048a, 196608, 72);
            interfaceC3048a.mo12262r();
            if (this.f299527e.getHelpersHashCode() != helpersHashCode) {
                this.f299528f.invoke();
            }
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$s */
    public static final class s implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3668j.VerticalAnchor f299531d;

        public s(AbstractC3668j.VerticalAnchor verticalAnchor) {
            this.f299531d = verticalAnchor;
        }

        /* renamed from: a */
        public final void m233694a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f299531d, 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m233694a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ts1.p$t */
    public static final class t implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f299532d;

        public t(PagerState pagerState) {
            this.f299532d = pagerState;
        }

        /* renamed from: a */
        public final void m233695a(List<TabPosition> tabPosition, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
            if (C3049b.m12463J()) {
                C3049b.m12472S(475602794, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabletTabRow.<anonymous>.<anonymous> (InboxScreen.kt:336)");
            }
            Modifier modifierM11970e = C2980m1.f17145a.m11970e(Modifier.INSTANCE, tabPosition.get(this.f299532d.getCurrentPage()));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM11970e, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48494w6(interfaceC3048a, i15), 0.0f, 2, null), C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11284j(), null, 2, null), "InboxTabIndicator"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m233695a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final InterfaceC53418c0 m233633A(InterfaceC4149x interfaceC4149x, final C20614x c20614x, final CommunicationCenterEntryPointQuery communicationCenterEntryPointQuery, final ViewMetadata viewMetadata, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: ts1.i
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C74120p.m233634B(c20614x, communicationCenterEntryPointQuery, viewMetadata, interfaceC4149x2, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new h(lifecycle, interfaceC4139u);
    }

    /* renamed from: B */
    public static final void m233634B(C20614x c20614x, CommunicationCenterEntryPointQuery communicationCenterEntryPointQuery, ViewMetadata viewMetadata, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_RESUME) {
            c20614x.m60454z3(communicationCenterEntryPointQuery, viewMetadata);
        }
    }

    /* renamed from: C */
    public static final Unit m233635C(C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, OptionalContextInput optionalContextInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233675w(c76257d, communicationCenterAppContext, interfaceC71247a, optionalContextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m233636D(C20614x c20614x, Function1 function1, C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, OptionalContextInput optionalContextInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233673u(c20614x, function1, c76257d, communicationCenterAppContext, interfaceC71247a, optionalContextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m233637E(List<InboxTabUiState> list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, int i14) {
        if (((InboxTabUiState) CollectionsKt.m123365x0(list, i14)) != null) {
            C84086k.m264625d(interfaceC84103o0, null, null, new i(pagerState, i14, null), 3, null);
        }
    }

    /* renamed from: F */
    public static final void m233638F(final boolean z14, final Function0<Unit> function0, final String str, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1389325879);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1389325879, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxTab (InboxScreen.kt:358)");
            }
            TabKt.m11490b(z14, function0, C3519q2.m15206a(Modifier.INSTANCE, "InboxTab"), false, null, C76975c.m241308e(-1617708914, true, new j(str, z14, z15), interfaceC3048aMo12172C, 54), 0L, 0L, null, interfaceC3048aMo12172C, (i15 & 14) | 196992 | (i15 & 112), 472);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233639G(z14, function0, str, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m233639G(boolean z14, Function0 function0, String str, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233638F(z14, function0, str, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m233640H(final String str, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z16;
        final boolean z17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1247563464);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z14;
            z17 = z15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1247563464, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabContent (InboxScreen.kt:378)");
            }
            Modifier modifierM7576k = C2043r1.m7576k(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7576k, false, new k(c3673l0), 1, null);
            l lVar = new l(constraintLayoutScope, 0, function0M122968b, z14, str, z15);
            z16 = z14;
            z17 = z15;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, lVar), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233641I(str, z16, z17, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m233641I(String str, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233640H(str, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m233642J(final PagerState pagerState, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(415618939);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(pagerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(415618939, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabRow (InboxScreen.kt:285)");
            }
            C2983n1.m11983c(pagerState.getCurrentPage(), C3519q2.m15206a(Modifier.INSTANCE, "InboxTabRow"), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(-1877351661, true, new o(pagerState), interfaceC3048aMo12172C, 54), null, function2, interfaceC3048aMo12172C, ((i15 << 15) & 3670016) | 24624, 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233645M(pagerState, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final void m233643K(final List<InboxTabUiState> list, final InterfaceC84103o0 interfaceC84103o0, final PagerState pagerState, final Function1<? super AnalyticsUiState, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(186142091);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(186142091, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabRow (InboxScreen.kt:253)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1096173678, true, new p(list, interfaceC84103o0, pagerState, function1), interfaceC3048aMo12172C, 54);
            if (C76269p.m238948v(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(66367241);
                m233646N(pagerState, interfaceC76973aM241308e, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(66425583);
                m233642J(pagerState, interfaceC76973aM241308e, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 48);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233644L(list, interfaceC84103o0, pagerState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m233644L(List list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233643K(list, interfaceC84103o0, pagerState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m233645M(PagerState pagerState, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233642J(pagerState, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m233646N(final PagerState pagerState, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(18549301);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(pagerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(18549301, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.TabletTabRow (InboxScreen.kt:312)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "AppShellInboxTabRow");
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new q(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new r(constraintLayoutScope, 6, pairM15574j.m122968b(), pagerState, function2)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233647O(pagerState, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m233647O(PagerState pagerState, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233646N(pagerState, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m233668p(final Function1<? super Integer, Unit> function1, final PagerState pagerState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(75175527);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(75175527, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.HandleInboxSignals (InboxScreen.kt:427)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-1243572792);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ts1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74120p.m233669q(function1, (C65925c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            Integer numValueOf = Integer.valueOf(pagerState.getCurrentPage());
            interfaceC3048aMo12172C.mo12271u(-1243569433);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new b(interfaceC77835d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233670r(function1, pagerState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m233669q(Function1 function1, C65925c signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Integer payload = signal.getPayload();
        function1.invoke(Integer.valueOf(payload != null ? payload.intValue() : -1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m233670r(Function1 function1, PagerState pagerState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233668p(function1, pagerState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m233671s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1795707258);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1795707258, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.Header (InboxScreen.kt:233)");
            }
            Modifier modifierM7576k = C2043r1.m7576k(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            C76259f c76259f = C76259f.f309382a;
            C62931l.m195906b(C1998d1.m7347j(modifierM7576k, c76259f.m238916j(interfaceC3048aMo12172C, 6)), new EgdsHeading(C71330i.m223057b(C9130R.string.toolbar_inbox_default, interfaceC3048aMo12172C, 0), c76259f.m238917k(interfaceC3048aMo12172C, 6)), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233672t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m233672t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233671s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m233673u(@NotNull final C20614x viewModel, @NotNull final Function1<? super AnalyticsUiState, Unit> trackAnalytics, @NotNull final C76257d clickProvider, @NotNull final CommunicationCenterAppContext communicationCenterAppContext, @NotNull final InterfaceC71247a notificationPermissionRequester, final OptionalContextInput optionalContextInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(trackAnalytics, "trackAnalytics");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(communicationCenterAppContext, "communicationCenterAppContext");
        Intrinsics.checkNotNullParameter(notificationPermissionRequester, "notificationPermissionRequester");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-600674589);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(notificationPermissionRequester) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(optionalContextInput) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-600674589, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen (InboxScreen.kt:150)");
            }
            m233674v(((InterfaceC20613w) C77246a.m242495c(viewModel.getUiState(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).mo60442a(), C76975c.m241308e(-1347344108, true, new d(optionalContextInput, communicationCenterAppContext, viewModel, clickProvider, notificationPermissionRequester), interfaceC3048aMo12172C, 54), trackAnalytics, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233636D(viewModel, trackAnalytics, clickProvider, communicationCenterAppContext, notificationPermissionRequester, optionalContextInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter", "UnusedMaterial3ScaffoldPaddingParameter"})
    /* renamed from: v */
    public static final void m233674v(final List<InboxTabUiState> list, final Function3<? super EnumC20611u, ? super InterfaceC3048a, ? super Integer, Unit> function3, final Function1<? super AnalyticsUiState, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-744113400);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-744113400, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen (InboxScreen.kt:191)");
            }
            interfaceC3048aMo12172C.mo12271u(-1289223424);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ts1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C74120p.m233676x(list));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            PagerState pagerStateM8532k = C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1289209217);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12268t(pagerStateM8532k);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new e(list, coroutineScope, pagerStateM8532k);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m233668p((Function1) ((KFunction) objMo12199O3), pagerStateM8532k, interfaceC3048aMo12172C, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2991q0.m12003a(null, C76975c.m241308e(1682292932, true, new f(list, coroutineScope, pagerStateM8532k, function1), interfaceC3048aMo12172C, 54), null, null, null, 0, 0L, 0L, null, C76975c.m241308e(-734172967, true, new g(pagerStateM8532k, function3, list), interfaceC3048aMo12172C, 54), interfaceC3048a2, 805306416, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233677y(list, function3, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final void m233675w(@NotNull final C76257d clickProvider, @NotNull final CommunicationCenterAppContext communicationCenterAppContext, @NotNull final InterfaceC71247a notificationPermissionRequester, final OptionalContextInput optionalContextInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(communicationCenterAppContext, "communicationCenterAppContext");
        Intrinsics.checkNotNullParameter(notificationPermissionRequester, "notificationPermissionRequester");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(366002748);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(notificationPermissionRequester) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(optionalContextInput) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(366002748, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.inbox.InboxScreen (InboxScreen.kt:94)");
            }
            final InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(C77249d.m242502a());
            C74043a c74043a = new C74043a(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), C74047e.f299171a);
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            final ViewMetadata viewMetadataM28999f = C6676g.m28999f(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1289340559);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(contextInputM209675E) | interfaceC3048aMo12172C.mo12268t(optionalContextInput);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new CommunicationCenterEntryPointQuery(contextInputM209675E, AbstractC46506w0.INSTANCE.m146519c(optionalContextInput));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final CommunicationCenterEntryPointQuery communicationCenterEntryPointQuery = (CommunicationCenterEntryPointQuery) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC78634e.b bVar = AbstractC78634e.b.f322201b;
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1289328781);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ts1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74120p.m233678z();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C20614x.Companion.a aVar = new C20614x.Companion.a(C66892f0.m209701z(bVar, false, false, (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6), interfaceC3048aMo12172C, AbstractC78634e.b.f322202c | 48, 4), clickProvider, c74043a);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C20614x.class), interfaceC4101i1M258235a, null, aVar, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            final C20614x c20614x = (C20614x) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(-1289318123);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC4149x) | interfaceC3048aMo12172C.mo12203Q(c20614x) | interfaceC3048aMo12172C.mo12203Q(communicationCenterEntryPointQuery) | interfaceC3048aMo12172C.mo12203Q(viewMetadataM28999f);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ts1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74120p.m233633A(interfaceC4149x, c20614x, communicationCenterEntryPointQuery, viewMetadataM28999f, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149x, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            C77518a.m243250a(null, null, null, C76975c.m241308e(243368915, true, new c(c20614x, clickProvider, communicationCenterAppContext, notificationPermissionRequester, optionalContextInput), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ts1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74120p.m233635C(clickProvider, communicationCenterAppContext, notificationPermissionRequester, optionalContextInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final int m233676x(List list) {
        return list.size();
    }

    /* renamed from: y */
    public static final Unit m233677y(List list, Function3 function3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233674v(list, function3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final String m233678z() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
