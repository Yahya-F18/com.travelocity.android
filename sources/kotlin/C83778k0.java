package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2744g3;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2831w2;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import db3.C21574e;
import du3.C23268a;
import ge.EgdsStylizedText;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C83778k0;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import lg1.Banner;
import lg1.EmptyState;
import ls1.C45143g;
import ls1.C45144h;
import md0.ss0;
import md0.tn3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p662v4.C77248c;
import p699wb.CommunicationCenterMessagesQuery;
import pq1.C60875j;
import qq1.C62919e0;
import rz2.C66903q;
import tr1.C74043a;
import tr1.C74047e;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import ur1.C76257d;
import ur1.C76269p;
import ur1.EnumC76260g;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import vr1.C78266c;
import vr1.C78270g;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: CommsCenterMessagePreviews.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u0013\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a=\u0010\u0015\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010$\u001a\u00020\b2\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0!2\u0006\u0010#\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%\u001a%\u0010'\u001a\u0004\u0018\u00010&2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b*\u0010+¨\u0006.²\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/j$f;", "state", "Liz2/c;", "forceRefresh", "Lur1/d;", "clickProvider", "", "n", "(Ln0/d3;Liz2/c;Lur1/d;Landroidx/compose/runtime/a;II)V", "Luz2/d$c;", "result", "Ltz2/u;", "telemetryProvider", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "Ltz2/v;", "tracking", Defaults.ABLY_VERSION_PARAM, "(Luz2/d$c;Lur1/d;Ltz2/u;Landroidx/compose/foundation/layout/f1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "B", "Llg1/h;", "banner", "G", "(Llg1/h;Landroidx/compose/runtime/a;I)V", "E", "(Landroidx/compose/runtime/a;I)V", "", "Lwb/j$b;", "cards", "r", "(Landroidx/compose/foundation/layout/f1;Lur1/d;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", C20312i.f69494e, "updatedCard", "L", "(Ln0/i1;Lwb/j$b;)V", "Lge/c9;", "J", "(Ln0/d3;Landroidx/compose/runtime/a;I)Lge/c9;", "egdsStylizedText", "p", "(Lge/c9;Landroidx/compose/runtime/a;I)V", "", "isComponentVisible", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.k0 */
/* loaded from: classes18.dex */
public final class C83778k0 {

    /* compiled from: CommsCenterMessagePreviews.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.k0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<CommunicationCenterMessagesQuery.Data>> f345545d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<CommunicationCenterMessagesQuery.Data>> interfaceC53426d3) {
            this.f345545d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m263818a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1650684760, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommsCenterMessagePreviews.<anonymous> (CommsCenterMessagePreviews.kt:98)");
            }
            C83778k0.m263807p(C83778k0.m263789J(this.f345545d, interfaceC3048a, 0), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263818a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommsCenterMessagePreviews.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.k0$b */
    public static final class b implements Function3<C2749h3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C2749h3> f345546d;

        public b(Ref.ObjectRef<C2749h3> objectRef) {
            this.f345546d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m263819a(C2749h3 hostState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(hostState, "hostState");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(hostState) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1777993116, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommsCenterMessagePreviews.<anonymous> (CommsCenterMessagePreviews.kt:101)");
            }
            this.f345546d.f160328d = hostState;
            C2744g3.m10834b(hostState, null, C83851x1.f345974a.m264003a(), interfaceC3048a, (i14 & 14) | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            m263819a(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommsCenterMessagePreviews.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.k0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2831w2 f345547d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f345548e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f345549f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<CommunicationCenterMessagesQuery.Data>> f345550g;

        /* renamed from: h */
        public final /* synthetic */ C76257d f345551h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f345552i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f345553j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(C2831w2 c2831w2, InterfaceC84103o0 interfaceC84103o0, InterfaceC35841c interfaceC35841c, InterfaceC53426d3<? extends AbstractC76863d<CommunicationCenterMessagesQuery.Data>> interfaceC53426d3, C76257d c76257d, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v) {
            this.f345547d = c2831w2;
            this.f345548e = interfaceC84103o0;
            this.f345549f = interfaceC35841c;
            this.f345550g = interfaceC53426d3;
            this.f345551h = c76257d;
            this.f345552i = interfaceC74589u;
            this.f345553j = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m263821h(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m263822g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-981820639, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommsCenterMessagePreviews.<anonymous> (CommsCenterMessagePreviews.kt:110)");
            }
            C2749h3 snackbarHostState = this.f345547d.getSnackbarHostState();
            C45144h c45144h = new C45144h(null, 1, null);
            InterfaceC84103o0 interfaceC84103o0 = this.f345548e;
            interfaceC3048a.mo12271u(-1994772759);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f345549f);
            final InterfaceC35841c interfaceC35841c = this.f345549f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xr1.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83778k0.c.m263821h(interfaceC35841c);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83802o0.m263843b(snackbarHostState, c45144h, interfaceC84103o0, (Function0) objMo12199O, interfaceC3048a, 0);
            AbstractC76863d<CommunicationCenterMessagesQuery.Data> value = this.f345550g.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-1708302558);
                C83778k0.m263813v((AbstractC76863d.Success) value, this.f345551h, this.f345552i, padding, this.f345553j, interfaceC3048a, AbstractC76863d.Success.f311906j | ((i15 << 9) & 7168));
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(-1708007624);
                C83778k0.m263784E(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(-1994770948);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1707939641);
                C83778k0.m263786G(C78270g.m245895h(value), interfaceC3048a, 0);
                List<EGError> listM240754c = ((AbstractC76863d.Error) value).m240754c();
                if (listM240754c != null) {
                    InterfaceC74589u interfaceC74589u = this.f345552i;
                    Iterator<T> it = listM240754c.iterator();
                    while (it.hasNext()) {
                        InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("SharedUIAndroid_CommunicationCenterMessagesQuery", EnumC86408b.f356602g), C41076s.m123584f(new Pair("error", ((EGError) it.next()).getMessage())), null, null, 12, null);
                    }
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m263822g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommsCenterMessagePreviews.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommsCenterMessagePreviewsKt$CommsCenterMessagePreviews$4", m123675f = "CommsCenterMessagePreviews.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xr1.k0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f345554d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f345555e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f345556f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<C2749h3> f345557g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC35841c f345558h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, Ref.ObjectRef<C2749h3> objectRef, InterfaceC35841c interfaceC35841c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f345555e = interfaceC77835d;
            this.f345556f = interfaceC84103o0;
            this.f345557g = objectRef;
            this.f345558h = interfaceC35841c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: n */
        public static final Unit m263824n(Ref.ObjectRef objectRef, InterfaceC35841c interfaceC35841c, C45143g c45143g) {
            InterfaceC2728d3 interfaceC2728d3M10860b;
            C2749h3 c2749h3 = (C2749h3) objectRef.f160328d;
            if (c2749h3 != null && (interfaceC2728d3M10860b = c2749h3.m10860b()) != null) {
                interfaceC2728d3M10860b.dismiss();
            }
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f345555e, this.f345556f, this.f345557g, this.f345558h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f345554d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f345555e;
            KClass kClassM123839c = Reflection.m123839c(C45143g.class);
            InterfaceC84103o0 interfaceC84103o0 = this.f345556f;
            final Ref.ObjectRef<C2749h3> objectRef = this.f345557g;
            final InterfaceC35841c interfaceC35841c = this.f345558h;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: xr1.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C83778k0.d.m263824n(objectRef, interfaceC35841c, (C45143g) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommsCenterMessagePreviews.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.k0$e */
    public static final class e implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<List<CommunicationCenterMessagesQuery.Card>> f345559d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterMessagesQuery.Card f345560e;

        /* renamed from: f */
        public final /* synthetic */ C76257d f345561f;

        /* renamed from: g */
        public final /* synthetic */ Context f345562g;

        public e(InterfaceC53449i1<List<CommunicationCenterMessagesQuery.Card>> interfaceC53449i1, CommunicationCenterMessagesQuery.Card card, C76257d c76257d, Context context) {
            this.f345559d = interfaceC53449i1;
            this.f345560e = card;
            this.f345561f = c76257d;
            this.f345562g = context;
        }

        /* renamed from: a */
        public final void m263825a(String cardId) {
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            C83778k0.m263791L(this.f345559d, C78270g.m245869C(this.f345560e));
            this.f345561f.m238898m(this.f345562g, cardId);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m263825a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xr1.k0$f */
    public static final class f extends Lambda implements Function1 {

        /* renamed from: d */
        public static final f f345563d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((CommunicationCenterMessagesQuery.Card) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(CommunicationCenterMessagesQuery.Card card) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xr1.k0$g */
    public static final class g extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f345564d;

        /* renamed from: e */
        public final /* synthetic */ List f345565e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function1 function1, List list) {
            super(1);
            this.f345564d = function1;
            this.f345565e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f345564d.invoke(this.f345565e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: xr1.k0$h */
    public static final class h extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f345566d;

        /* renamed from: e */
        public final /* synthetic */ List f345567e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function1 function1, List list) {
            super(1);
            this.f345566d = function1;
            this.f345567e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f345566d.invoke(this.f345567e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: xr1.k0$i */
    public static final class i extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f345568d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f345569e;

        /* renamed from: f */
        public final /* synthetic */ Context f345570f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1 f345571g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List list, C76257d c76257d, Context context, InterfaceC53449i1 interfaceC53449i1) {
            super(4);
            this.f345568d = list;
            this.f345569e = c76257d;
            this.f345570f = context;
            this.f345571g = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            CommunicationCenterMessagesQuery.Card card = (CommunicationCenterMessagesQuery.Card) this.f345568d.get(i14);
            interfaceC3048a.mo12271u(547883149);
            interfaceC3048a.mo12271u(156222377);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(card) | interfaceC3048a.mo12203Q(this.f345569e) | interfaceC3048a.mo12203Q(this.f345570f);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(this.f345571g, card, this.f345569e, this.f345570f);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83844w.m263979l(card, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CommsCenterMessagePreviews.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.CommsCenterMessagePreviewsKt$MessagePreviewsSuccess$4$1", m123675f = "CommsCenterMessagePreviews.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xr1.k0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f345572d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f345573e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f345574f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C76257d c76257d, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f345573e = c76257d;
            this.f345574f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f345573e, this.f345574f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f345572d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C83778k0.m263815x(this.f345574f)) {
                this.f345573e.m238901p(EnumC76260g.f309387d);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m263780A(InterfaceC53449i1 interfaceC53449i1) {
        m263816y(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean, int] */
    /* renamed from: B */
    public static final void m263781B(final AbstractC76863d.Success<CommunicationCenterMessagesQuery.Data> success, final C76257d c76257d, final InterfaceC74589u interfaceC74589u, final InterfaceC2006f1 interfaceC2006f1, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        ?? r94;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(62683776);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(62683776, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.MessagePreviewsSuccessContent (CommsCenterMessagePreviews.kt:198)");
            }
            final C74043a c74043a = new C74043a(interfaceC74590v, C74047e.f299171a);
            EmptyState emptyStateM245904q = C78270g.m245904q(success);
            List<CommunicationCenterMessagesQuery.Card> listM245907t = C78270g.m245907t(success);
            if (emptyStateM245904q != null) {
                interfaceC3048aMo12172C.mo12271u(94939079);
                C83725b1.m263684n(emptyStateM245904q, c76257d, c74043a, interfaceC3048aMo12172C, i15 & 112);
                SystemEvent systemEvent = new SystemEvent("SharedUIAndroid_CommunicationCenterMessagesQuery", EnumC86408b.f356600e);
                Pair pair = new Pair("empty_state_title", C78266c.m245852q(emptyStateM245904q));
                ss0 emptyStateType = emptyStateM245904q.getEmptyStateType();
                String strName = emptyStateType != null ? emptyStateType.name() : null;
                r94 = 0;
                InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41077t.m123594n(pair, new Pair("empty_state_type", strName != null ? strName : "")), null, null, 12, null);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                r94 = 0;
                r94 = 0;
                r94 = 0;
                if (C78270g.m245895h(success) != null) {
                    interfaceC3048aMo12172C.mo12271u(95370909);
                    m263786G(C78270g.m245895h(success), interfaceC3048aMo12172C, 0);
                    SystemEvent systemEvent2 = new SystemEvent("SharedUIAndroid_CommunicationCenterMessagesQuery", EnumC86408b.f356600e);
                    Banner bannerM245895h = C78270g.m245895h(success);
                    String title = bannerM245895h != null ? bannerM245895h.getTitle() : null;
                    InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent2, C41076s.m123584f(new Pair("banner", title != null ? title : "")), null, null, 12, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (listM245907t != null) {
                    interfaceC3048aMo12172C.mo12271u(95656295);
                    m263809r(interfaceC2006f1, c76257d, listM245907t, interfaceC3048aMo12172C, ((i15 >> 9) & 14) | (i15 & 112));
                    InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("SharedUIAndroid_CommunicationCenterMessagesQuery", EnumC86408b.f356600e), C41076s.m123584f(new Pair("success", String.valueOf(listM245907t.size()))), null, null, 12, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(95922492);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12271u(141642496);
            boolean zMo12203Q = (((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(success))) ? true : r94) | interfaceC3048aMo12172C.mo12203Q(c74043a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xr1.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83778k0.m263782C(c74043a, success);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C76269p.m238936j(r94, (Function0) objMo12199O, interfaceC3048aMo12172C, r94, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83778k0.m263783D(success, c76257d, interfaceC74589u, interfaceC2006f1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m263782C(C74043a c74043a, AbstractC76863d.Success success) {
        c74043a.m233483u(C78270g.m245871E(success));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m263783D(AbstractC76863d.Success success, C76257d c76257d, InterfaceC74589u interfaceC74589u, InterfaceC2006f1 interfaceC2006f1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m263781B(success, c76257d, interfaceC74589u, interfaceC2006f1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m263784E(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2079481690);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2079481690, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.ShimmerEffect (CommsCenterMessagePreviews.kt:236)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(2122836671);
            for (int i15 = 0; i15 < 3; i15++) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7351n = C1998d1.m7351n(companion3, c18518c.m48279V4(interfaceC3048aMo12172C, i16), c18518c.m48247R4(interfaceC3048aMo12172C, i16), c18518c.m48279V4(interfaceC3048aMo12172C, i16), c18518c.m48309Z4(interfaceC3048aMo12172C, i16));
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C60875j.m190234j(null, null, null, null, null, interfaceC3048aMo12172C, 0, 31);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83778k0.m263785F(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m263785F(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263784E(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m263786G(final Banner banner, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1786641619);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(banner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1786641619, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.ShowBanner (CommsCenterMessagePreviews.kt:230)");
            }
            ((InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L())).publish(new C45144h(banner));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83778k0.m263787H(banner, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m263787H(Banner banner, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263786G(banner, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final EgdsStylizedText m263789J(@NotNull InterfaceC53426d3<? extends AbstractC76863d<CommunicationCenterMessagesQuery.Data>> state, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsStylizedText egdsStylizedTextM245908u;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(753308972);
        if (C3049b.m12463J()) {
            C3049b.m12472S(753308972, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.getHeadingStylizedText (CommsCenterMessagePreviews.kt:296)");
        }
        interfaceC3048a.mo12271u(1026836538);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: xr1.d0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C83778k0.m263790K((String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        AbstractC76863d<CommunicationCenterMessagesQuery.Data> value = state.getValue();
        if (value instanceof AbstractC76863d.Success) {
            egdsStylizedTextM245908u = C78270g.m245908u((CommunicationCenterMessagesQuery.Data) ((AbstractC76863d.Success) value).mo240752a());
        } else if (value instanceof AbstractC76863d.Loading) {
            egdsStylizedTextM245908u = (EgdsStylizedText) function1.invoke("");
        } else {
            if (!(value instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            egdsStylizedTextM245908u = (EgdsStylizedText) function1.invoke(C71330i.m223057b(C9130R.string.toolbar_inbox_default, interfaceC3048a, 0));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return egdsStylizedTextM245908u;
    }

    /* renamed from: K */
    public static final EgdsStylizedText m263790K(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new EgdsStylizedText(text, null, tn3.f201665h, "font__size__400");
    }

    /* renamed from: L */
    public static final void m263791L(@NotNull InterfaceC53449i1<List<CommunicationCenterMessagesQuery.Card>> messages, @NotNull CommunicationCenterMessagesQuery.Card updatedCard) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(updatedCard, "updatedCard");
        Iterator<CommunicationCenterMessagesQuery.Card> it = messages.getValue().iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            } else if (Intrinsics.m123810e(it.next().getCardId(), updatedCard.getCardId())) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 != -1) {
            List<CommunicationCenterMessagesQuery.Card> listT1 = CollectionsKt.m123358t1(messages.getValue());
            listT1.set(i14, updatedCard);
            messages.setValue(listT1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263805n(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.CommunicationCenterMessagesQuery.Data>> r37, iz2.InterfaceC35841c r38, @org.jetbrains.annotations.NotNull final ur1.C76257d r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C83778k0.m263805n(n0.d3, iz2.c, ur1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m263806o(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, C76257d c76257d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263805n(interfaceC53426d3, interfaceC35841c, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m263807p(final EgdsStylizedText egdsStylizedText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1546581044);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStylizedText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1546581044, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.Heading (CommsCenterMessagePreviews.kt:321)");
            }
            if (egdsStylizedText != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(C1882e.m6778d(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48444q4(interfaceC3048aMo12172C, i16)), 0.0f, 1, null), C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048aMo12172C, 6);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C62919e0.m195855b(null, egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                interfaceC3048aMo12172C.mo12244l();
                C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83778k0.m263808q(egdsStylizedText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m263808q(EgdsStylizedText egdsStylizedText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263807p(egdsStylizedText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m263809r(@NotNull final InterfaceC2006f1 padding, @NotNull final C76257d clickProvider, @NotNull final List<CommunicationCenterMessagesQuery.Card> cards, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(cards, "cards");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(453169933);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(padding) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cards) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(453169933, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.MessageListing (CommsCenterMessagePreviews.kt:258)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(490875585);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(cards, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean z14 = true;
            Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7347j(Modifier.INSTANCE, padding), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(490880946);
            if ((i15 & 112) != 32 && ((i15 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(clickProvider))) {
                z14 = false;
            }
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | z14;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: xr1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83778k0.m263810s(interfaceC53449i1, clickProvider, context, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM7571f, null, null, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83778k0.m263812u(padding, clickProvider, cards, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m263810s(InterfaceC53449i1 interfaceC53449i1, C76257d c76257d, Context context, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List list = (List) interfaceC53449i1.getValue();
        LazyColumn.mo7967j(list.size(), new g(new Function1() { // from class: xr1.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C83778k0.m263811t((CommunicationCenterMessagesQuery.Card) obj);
            }
        }, list), new h(f.f345563d, list), C76975c.m241306c(-632812321, true, new i(list, c76257d, context, interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Object m263811t(CommunicationCenterMessagesQuery.Card it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCardId();
    }

    /* renamed from: u */
    public static final Unit m263812u(InterfaceC2006f1 interfaceC2006f1, C76257d c76257d, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263809r(interfaceC2006f1, c76257d, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m263813v(@NotNull final AbstractC76863d.Success<CommunicationCenterMessagesQuery.Data> result, @NotNull final C76257d clickProvider, @NotNull final InterfaceC74589u telemetryProvider, @NotNull final InterfaceC2006f1 padding, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1427259909);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(telemetryProvider) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(padding) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1427259909, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.MessagePreviewsSuccess (CommsCenterMessagePreviews.kt:156)");
            }
            interfaceC3048aMo12172C.mo12271u(-351247787);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC4126q.a aVar = AbstractC4126q.a.ON_PAUSE;
            interfaceC3048aMo12172C.mo12271u(-351244739);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xr1.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83778k0.m263817z(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C77248c.m242496a(aVar, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 390, 2);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-351235760);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: xr1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83778k0.m263780A(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(companion2, "MessagePreviewsSuccessContent", null, false, false, true, null, (Function0) objMo12199O3, 42, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i17 = i16 & 112;
            m263781B(result, clickProvider, telemetryProvider, padding, tracking, interfaceC3048aMo12172C, AbstractC76863d.Success.f311906j | (i16 & 14) | i17 | (i16 & 896) | (i16 & 7168) | (57344 & i16));
            interfaceC3048aMo12172C.mo12244l();
            Boolean boolValueOf = Boolean.valueOf(m263815x(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(-351226980);
            boolean z14 = i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(clickProvider));
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new j(clickProvider, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83778k0.m263814w(result, clickProvider, telemetryProvider, padding, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m263814w(AbstractC76863d.Success success, C76257d c76257d, InterfaceC74589u interfaceC74589u, InterfaceC2006f1 interfaceC2006f1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m263813v(success, c76257d, interfaceC74589u, interfaceC2006f1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final boolean m263815x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m263816y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m263817z(InterfaceC53449i1 interfaceC53449i1) {
        m263816y(interfaceC53449i1, false);
        return Unit.f159932a;
    }
}
