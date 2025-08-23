package e52;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import e52.C24071j0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSActionDialogFragment;
import p415lq.EGDSDialogFragment;
import p415lq.EGDSElementFragment;
import p415lq.FlightsDialogFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateMap;
import rz2.C66903q;
import s72.C68026b;
import s72.C68027c;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import za3.C87005e;

/* compiled from: FlightsDialog.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aE\u0010\u000f\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aS\u0010\u0012\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aM\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aW\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u001c2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0003¢\u0006\u0004\b!\u0010\"\u001a0\u0010(\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00042\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n0$¢\u0006\u0002\b&H\u0001¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Llq/a5;", "data", "Ly0/x;", "", "", "dialogState", "Le52/h;", "actionHandler", "dividerDialog", "Lkotlin/Function0;", "", "actionDialogButtonActions", "composableContent", "x", "(Llq/a5;Ly0/x;Le52/h;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "z", "(Ly0/x;Llq/a5;Le52/h;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "onDismiss", "G", "(Ly0/x;Llq/a5;Lkotlin/jvm/functions/Function0;Le52/h;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Llq/b0;", "dialogInfo", "r", "(Llq/b0;Ly0/x;Llq/a5;Le52/h;Landroidx/compose/runtime/a;I)V", "u", "(Llq/b0;Ly0/x;Llq/a5;Le52/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "n", "(Llq/b0;Ly0/x;Le52/h;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "L", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "isHorizontal", "modifier", "p", "(Llq/b0;Le52/h;Ly0/x;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "visible", "Lkotlin/Function1;", "Landroidx/compose/animation/g;", "Lkotlin/ExtensionFunctionType;", "content", "C", "(ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.j0 */
/* loaded from: classes19.dex */
public final class C24071j0 {

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.FlightsDialogKt$FlightsActionDialog$1$1", m123675f = "FlightsDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: e52.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f84948d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84949e;

        /* renamed from: f */
        public final /* synthetic */ String f84950f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f84951g;

        /* renamed from: h */
        public final /* synthetic */ FlightsDialogFragment f84952h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, InterfaceC74590v interfaceC74590v, FlightsDialogFragment flightsDialogFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84949e = snapshotStateMap;
            this.f84950f = str;
            this.f84951g = interfaceC74590v;
            this.f84952h = flightsDialogFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f84949e, this.f84950f, this.f84951g, this.f84952h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f84948d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (Intrinsics.m123810e(this.f84949e.get(this.f84950f), Boxing.m123669a(true))) {
                InterfaceC74590v interfaceC74590v = this.f84951g;
                FlightsDialogFragment.DisplayAnalytics displayAnalytics = this.f84952h.getDisplayAnalytics();
                C68042r.m213549l(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.j0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsDialogFragment f84953d;

        /* renamed from: e */
        public final /* synthetic */ EGDSActionDialogFragment f84954e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84955f;

        /* renamed from: g */
        public final /* synthetic */ C24064h f84956g;

        public b(FlightsDialogFragment flightsDialogFragment, EGDSActionDialogFragment eGDSActionDialogFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, C24064h c24064h) {
            this.f84953d = flightsDialogFragment;
            this.f84954e = eGDSActionDialogFragment;
            this.f84955f = snapshotStateMap;
            this.f84956g = c24064h;
        }

        /* renamed from: h */
        public static final Unit m70947h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m70948g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String str;
            boolean z14;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-630878790, i14, -1, "com.eg.shareduicomponents.flights.internal.FlightsActionDialog.<anonymous> (FlightsDialog.kt:223)");
            }
            FlightsDialogFragment flightsDialogFragment = this.f84953d;
            EGDSActionDialogFragment eGDSActionDialogFragment = this.f84954e;
            SnapshotStateMap<String, Boolean> snapshotStateMap = this.f84955f;
            C24064h c24064h = this.f84956g;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z15 = false;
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
            List<FlightsDialogFragment.Content> listM140217a = flightsDialogFragment.m140217a();
            interfaceC3048a.mo12271u(-1574638202);
            if (listM140217a != null) {
                for (FlightsDialogFragment.Content content : listM140217a) {
                    EGDSElementFragment.OnEGDSHeading onEGDSHeading = content.getEGDSElementFragment().getOnEGDSHeading();
                    String text = onEGDSHeading != null ? onEGDSHeading.getText() : null;
                    interfaceC3048a.mo12271u(-1574636223);
                    if (text == null) {
                        str = null;
                    } else {
                        AbstractC52077e abstractC52077eM213495a = C68026b.m213495a(um0.f202304k);
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        interfaceC3048a.mo12271u(2131064164);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: e52.k0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C24071j0.b.m70947h((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        str = null;
                        C18400a1.m45686b(text, abstractC52077eM213495a, C77028m.m241498f(companion3, z15, (Function1) objMo12199O, 1, null), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 248);
                        C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48132D1(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSElementFragment.OnEGDSParagraph onEGDSParagraph = content.getEGDSElementFragment().getOnEGDSParagraph();
                    String text2 = onEGDSParagraph != null ? onEGDSParagraph.getText() : str;
                    interfaceC3048a.mo12271u(-1574620461);
                    if (text2 == null) {
                        z14 = false;
                    } else {
                        C18400a1.m45686b(text2, C68027c.m213496a(io0.f193082h), null, null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 252);
                        z14 = false;
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48108A1(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    z15 = z14;
                }
            }
            boolean z16 = z15;
            interfaceC3048a.mo12262r();
            C24071j0.m70933n(eGDSActionDialogFragment, snapshotStateMap, c24064h, interfaceC3048a, z16 ? 1 : 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m70948g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.FlightsDialogKt$FlightsActionDividerDialog$1$1", m123675f = "FlightsDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: e52.j0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f84957d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84958e;

        /* renamed from: f */
        public final /* synthetic */ String f84959f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f84960g;

        /* renamed from: h */
        public final /* synthetic */ FlightsDialogFragment f84961h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, InterfaceC74590v interfaceC74590v, FlightsDialogFragment flightsDialogFragment, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f84958e = snapshotStateMap;
            this.f84959f = str;
            this.f84960g = interfaceC74590v;
            this.f84961h = flightsDialogFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f84958e, this.f84959f, this.f84960g, this.f84961h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f84957d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (Intrinsics.m123810e(this.f84958e.get(this.f84959f), Boxing.m123669a(true))) {
                InterfaceC74590v interfaceC74590v = this.f84960g;
                FlightsDialogFragment.DisplayAnalytics displayAnalytics = this.f84961h.getDisplayAnalytics();
                C68042r.m213549l(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.j0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsDialogFragment f84962d;

        /* renamed from: e */
        public final /* synthetic */ EGDSActionDialogFragment f84963e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f84964f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84965g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f84966h;

        public d(FlightsDialogFragment flightsDialogFragment, EGDSActionDialogFragment eGDSActionDialogFragment, C24064h c24064h, SnapshotStateMap<String, Boolean> snapshotStateMap, Function0<Unit> function0) {
            this.f84962d = flightsDialogFragment;
            this.f84963e = eGDSActionDialogFragment;
            this.f84964f = c24064h;
            this.f84965g = snapshotStateMap;
            this.f84966h = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v2 */
        /* JADX WARN: Type inference failed for: r14v7, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r14v8 */
        /* renamed from: a */
        public final void m70949a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            EGDSActionDialogFragment eGDSActionDialogFragment;
            C24064h c24064h;
            SnapshotStateMap<String, Boolean> snapshotStateMap;
            Function0<Unit> function0;
            Object obj;
            float f14;
            ?? r14;
            EGDSActionDialogFragment eGDSActionDialogFragment2;
            Function0<Unit> function02;
            int i15;
            C24064h c24064h2;
            Object obj2;
            SnapshotStateMap<String, Boolean> snapshotStateMap2;
            float f15;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(771336367, i14, -1, "com.eg.shareduicomponents.flights.internal.FlightsActionDividerDialog.<anonymous> (FlightsDialog.kt:273)");
            }
            FlightsDialogFragment flightsDialogFragment = this.f84962d;
            EGDSActionDialogFragment eGDSActionDialogFragment3 = this.f84963e;
            C24064h c24064h3 = this.f84964f;
            SnapshotStateMap<String, Boolean> snapshotStateMap3 = this.f84965g;
            Function0<Unit> function03 = this.f84966h;
            Modifier.Companion companion = Modifier.INSTANCE;
            int i16 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<FlightsDialogFragment.Content> listM140217a = flightsDialogFragment.m140217a();
            interfaceC3048a2.mo12271u(1183943746);
            Object obj3 = null;
            float f16 = 0.0f;
            int i17 = 1;
            if (listM140217a == null) {
                eGDSActionDialogFragment = eGDSActionDialogFragment3;
                c24064h = c24064h3;
                snapshotStateMap = snapshotStateMap3;
                function0 = function03;
                obj = null;
                f14 = 0.0f;
                r14 = 1;
            } else {
                for (FlightsDialogFragment.Content content : listM140217a) {
                    EGDSElementFragment.OnEGDSHeading onEGDSHeading = content.getEGDSElementFragment().getOnEGDSHeading();
                    interfaceC3048a2.mo12271u(1183945032);
                    if (onEGDSHeading == null) {
                        eGDSActionDialogFragment2 = eGDSActionDialogFragment3;
                        c24064h2 = c24064h3;
                        snapshotStateMap2 = snapshotStateMap3;
                        function02 = function03;
                        obj2 = obj3;
                        f15 = f16;
                        i15 = i17;
                    } else {
                        String text = onEGDSHeading.getText();
                        AbstractC52077e abstractC52077eM213495a = C68026b.m213495a(um0.f202304k);
                        Modifier modifierM70919L = C24071j0.m70919L(interfaceC3048a2, i16);
                        C18518c c18518c = C18518c.f60317a;
                        int i18 = C18518c.f60318b;
                        eGDSActionDialogFragment2 = eGDSActionDialogFragment3;
                        function02 = function03;
                        i15 = i17;
                        c24064h2 = c24064h3;
                        obj2 = obj3;
                        snapshotStateMap2 = snapshotStateMap3;
                        f15 = f16;
                        C18400a1.m45686b(text, abstractC52077eM213495a, C1998d1.m7352o(modifierM70919L, 0.0f, c18518c.m48348e4(interfaceC3048a2, i18), 0.0f, 0.0f, 13, null), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 248);
                        interfaceC3048a2 = interfaceC3048a;
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48132D1(interfaceC3048a2, i18)), interfaceC3048a2, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    EGDSElementFragment.OnEGDSParagraph onEGDSParagraph = content.getEGDSElementFragment().getOnEGDSParagraph();
                    interfaceC3048a2.mo12271u(1183968679);
                    if (onEGDSParagraph != null) {
                        C18400a1.m45686b(onEGDSParagraph.getText(), C68027c.m213496a(onEGDSParagraph.getStyle()), C24071j0.m70919L(interfaceC3048a2, 0), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 248);
                        interfaceC3048a2 = interfaceC3048a;
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        C18518c c18518c2 = C18518c.f60317a;
                        int i19 = C18518c.f60318b;
                        C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c2.m48108A1(interfaceC3048a2, i19)), interfaceC3048a2, 0);
                        C18452r.m46347a(C2043r1.m7573h(companion3, f15, i15, obj2), interfaceC3048a2, 6);
                        C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c2.m48108A1(interfaceC3048a2, i19)), interfaceC3048a2, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    obj3 = obj2;
                    f16 = f15;
                    i17 = i15;
                    eGDSActionDialogFragment3 = eGDSActionDialogFragment2;
                    c24064h3 = c24064h2;
                    snapshotStateMap3 = snapshotStateMap2;
                    function03 = function02;
                    i16 = 0;
                }
                eGDSActionDialogFragment = eGDSActionDialogFragment3;
                c24064h = c24064h3;
                snapshotStateMap = snapshotStateMap3;
                function0 = function03;
                obj = obj3;
                f14 = f16;
                r14 = i17;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (Intrinsics.m123810e(eGDSActionDialogFragment.getFooter().get__typename(), "EGDSInlineDialogFooter")) {
                interfaceC3048a2.mo12271u(-1950718496);
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                Modifier modifierM15206a = C3519q2.m15206a(C24071j0.m70919L(interfaceC3048a2, 0), "RowButtons");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a2, 54);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C24071j0.m70935p(eGDSActionDialogFragment, c24064h, snapshotStateMap, true, C1998d1.m7352o(C2038p1.f10238a.mo7511a(Modifier.INSTANCE, 1.0f, r14), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 7, null), function0, interfaceC3048a2, 3072, 0);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            } else {
                EGDSActionDialogFragment eGDSActionDialogFragment4 = eGDSActionDialogFragment;
                C24064h c24064h4 = c24064h;
                SnapshotStateMap<String, Boolean> snapshotStateMap4 = snapshotStateMap;
                Function0<Unit> function04 = function0;
                interfaceC3048a2.mo12271u(-1949804058);
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                Modifier modifierM15206a2 = C3519q2.m15206a(C24071j0.m70919L(interfaceC3048a2, 0), "ColumnButtons");
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM15206a2);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                C24071j0.m70935p(eGDSActionDialogFragment4, c24064h4, snapshotStateMap4, false, C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, f14, r14, obj), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 7, null), function04, interfaceC3048a2, 3072, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m70949a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.FlightsDialogKt$FlightsFullScreenDialog$1$1", m123675f = "FlightsDialog.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
    /* renamed from: e52.j0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f84967d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84968e;

        /* renamed from: f */
        public final /* synthetic */ String f84969f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f84970g;

        /* renamed from: h */
        public final /* synthetic */ FlightsDialogFragment f84971h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f84972i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, InterfaceC74590v interfaceC74590v, FlightsDialogFragment flightsDialogFragment, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f84968e = snapshotStateMap;
            this.f84969f = str;
            this.f84970g = interfaceC74590v;
            this.f84971h = flightsDialogFragment;
            this.f84972i = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f84968e, this.f84969f, this.f84970g, this.f84971h, this.f84972i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f84967d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (Intrinsics.m123810e(this.f84968e.get(this.f84969f), Boxing.m123669a(true))) {
                    InterfaceC74590v interfaceC74590v = this.f84970g;
                    FlightsDialogFragment.DisplayAnalytics displayAnalytics = this.f84971h.getDisplayAnalytics();
                    C68042r.m213549l(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
                    this.f84967d = 1;
                    if (C84143y0.m264760b(200L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f84972i.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.FlightsDialogKt$FlightsFullScreenDialog$2$1$1", m123675f = "FlightsDialog.kt", m123676l = {123}, m123677m = "invokeSuspend")
    /* renamed from: e52.j0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f84973d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f84974e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84975f;

        /* renamed from: g */
        public final /* synthetic */ String f84976g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f84974e = interfaceC53449i1;
            this.f84975f = snapshotStateMap;
            this.f84976g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f84974e, this.f84975f, this.f84976g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f84973d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f84974e.setValue(Boxing.m123669a(false));
                this.f84973d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f84975f.put(this.f84976g, Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.j0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f84977d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f84978e;

        /* renamed from: f */
        public final /* synthetic */ FlightsDialogFragment f84979f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f84980g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f84981h;

        /* renamed from: i */
        public final /* synthetic */ String f84982i;

        /* renamed from: j */
        public final /* synthetic */ C24064h f84983j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f84984k;

        /* compiled from: FlightsDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: e52.j0$g$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f84985d;

            /* renamed from: e */
            public final /* synthetic */ FlightsDialogFragment f84986e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f84987f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f84988g;

            /* renamed from: h */
            public final /* synthetic */ String f84989h;

            /* renamed from: i */
            public final /* synthetic */ C24064h f84990i;

            /* renamed from: j */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f84991j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f84992k;

            /* compiled from: FlightsDialog.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.FlightsDialogKt$FlightsFullScreenDialog$3$1$1$1$1", m123675f = "FlightsDialog.kt", m123676l = {144}, m123677m = "invokeSuspend")
            /* renamed from: e52.j0$g$a$a, reason: collision with other inner class name */
            public static final class C89651a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f84993d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f84994e;

                /* renamed from: f */
                public final /* synthetic */ SnapshotStateMap<String, Boolean> f84995f;

                /* renamed from: g */
                public final /* synthetic */ String f84996g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89651a(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Continuation<? super C89651a> continuation) {
                    super(2, continuation);
                    this.f84994e = interfaceC53449i1;
                    this.f84995f = snapshotStateMap;
                    this.f84996g = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89651a(this.f84994e, this.f84995f, this.f84996g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f84993d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        this.f84994e.setValue(Boxing.m123669a(false));
                        this.f84993d = 1;
                        if (C84143y0.m264760b(100L, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    this.f84995f.put(this.f84996g, Boxing.m123669a(false));
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89651a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(SnapshotStateMap<String, Boolean> snapshotStateMap, FlightsDialogFragment flightsDialogFragment, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, String str, C24064h c24064h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f84985d = snapshotStateMap;
                this.f84986e = flightsDialogFragment;
                this.f84987f = interfaceC74590v;
                this.f84988g = interfaceC84103o0;
                this.f84989h = str;
                this.f84990i = c24064h;
                this.f84991j = function2;
                this.f84992k = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m70952h(InterfaceC74590v interfaceC74590v, FlightsDialogFragment flightsDialogFragment, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
                EGDSDialogFragment.CloseAnalytics closeAnalytics = flightsDialogFragment.getDialog().getEGDSDialogFragment().getCloseAnalytics();
                C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
                C84086k.m264625d(interfaceC84103o0, null, null, new C89651a(interfaceC53449i1, snapshotStateMap, str, null), 3, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m70953g(InterfaceC1813g FullScreenDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(FullScreenDialogAnimation, "$this$FullScreenDialogAnimation");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1475774909, i14, -1, "com.eg.shareduicomponents.flights.internal.FlightsFullScreenDialog.<anonymous>.<anonymous> (FlightsDialog.kt:133)");
                }
                SnapshotStateMap<String, Boolean> snapshotStateMap = this.f84985d;
                FlightsDialogFragment flightsDialogFragment = this.f84986e;
                interfaceC3048a.mo12271u(1890695190);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f84987f) | interfaceC3048a.mo12203Q(this.f84986e) | interfaceC3048a.mo12203Q(this.f84988g) | interfaceC3048a.mo12268t(this.f84985d) | interfaceC3048a.mo12268t(this.f84989h);
                final InterfaceC74590v interfaceC74590v = this.f84987f;
                final FlightsDialogFragment flightsDialogFragment2 = this.f84986e;
                final InterfaceC84103o0 interfaceC84103o0 = this.f84988g;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f84992k;
                final SnapshotStateMap<String, Boolean> snapshotStateMap2 = this.f84985d;
                final String str = this.f84989h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: e52.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24071j0.g.a.m70952h(interfaceC74590v, flightsDialogFragment2, interfaceC84103o0, interfaceC53449i1, snapshotStateMap2, str);
                        }
                    };
                    interfaceC3048a.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048a.mo12262r();
                C24071j0.m70914G(snapshotStateMap, flightsDialogFragment, (Function0) objMo12199O, this.f84990i, this.f84991j, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m70953g(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, FlightsDialogFragment flightsDialogFragment, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, String str, C24064h c24064h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f84977d = interfaceC53449i1;
            this.f84978e = snapshotStateMap;
            this.f84979f = flightsDialogFragment;
            this.f84980g = interfaceC74590v;
            this.f84981h = interfaceC84103o0;
            this.f84982i = str;
            this.f84983j = c24064h;
            this.f84984k = function2;
        }

        /* renamed from: a */
        public final void m70950a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1271858585, i14, -1, "com.eg.shareduicomponents.flights.internal.FlightsFullScreenDialog.<anonymous> (FlightsDialog.kt:130)");
            }
            C24071j0.m70910C(this.f84977d.getValue().booleanValue(), C76975c.m241308e(1475774909, true, new a(this.f84978e, this.f84979f, this.f84980g, this.f84981h, this.f84982i, this.f84983j, this.f84984k, this.f84977d), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m70950a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.j0$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f84997d;

        /* renamed from: e */
        public final /* synthetic */ FlightsDialogFragment f84998e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f84999f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f85000g;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, FlightsDialogFragment flightsDialogFragment, C24064h c24064h, SnapshotStateMap<String, Boolean> snapshotStateMap) {
            this.f84997d = function2;
            this.f84998e = flightsDialogFragment;
            this.f84999f = c24064h;
            this.f85000g = snapshotStateMap;
        }

        /* renamed from: a */
        public final void m70954a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1074175202, i14, -1, "com.eg.shareduicomponents.flights.internal.FullScreenDialogPresentation.<anonymous> (FlightsDialog.kt:173)");
            }
            if (this.f84997d != null) {
                interfaceC3048a.mo12271u(1405560894);
                this.f84997d.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1405653770);
                Modifier modifierM7348k = C1998d1.m7348k(ScrollKt.m6667f(Modifier.INSTANCE, new ScrollState(0), true, null, false, 12, null), C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
                FlightsDialogFragment flightsDialogFragment = this.f84998e;
                C24064h c24064h = this.f84999f;
                SnapshotStateMap<String, Boolean> snapshotStateMap = this.f85000g;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                List<FlightsDialogFragment.Content> listM140217a = flightsDialogFragment.m140217a();
                interfaceC3048a.mo12271u(503644497);
                if (listM140217a != null) {
                    int i15 = 0;
                    for (Object obj : listM140217a) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            C41063f.m123537x();
                        }
                        C24104u0.m71008b(null, ((FlightsDialogFragment.Content) obj).getEGDSElementFragment(), null, c24064h, null, snapshotStateMap, i15 > 0, interfaceC3048a, 0, 21);
                        i15 = i16;
                    }
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m70954a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m70908A(InterfaceC74590v interfaceC74590v, FlightsDialogFragment flightsDialogFragment, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
        EGDSDialogFragment.CloseAnalytics closeAnalytics = flightsDialogFragment.getDialog().getEGDSDialogFragment().getCloseAnalytics();
        C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
        C84086k.m264625d(interfaceC84103o0, null, null, new f(interfaceC53449i1, snapshotStateMap, str, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m70909B(SnapshotStateMap snapshotStateMap, FlightsDialogFragment flightsDialogFragment, C24064h c24064h, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70945z(snapshotStateMap, flightsDialogFragment, c24064h, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m70910C(boolean z14, @NotNull Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3;
        final boolean z15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1469720812);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            function3 = content;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1469720812, i15, -1, "com.eg.shareduicomponents.flights.internal.FullScreenDialogAnimation (FlightsDialog.kt:428)");
            }
            final int i16 = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics().heightPixels;
            C76969y1 c76969y1M240974n = C76914j.m240974n(0, 0, C76927m0.m241043e(), 3, null);
            interfaceC3048aMo12172C.mo12271u(-1150591586);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i16);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: e52.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C24071j0.m70911D(i16, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC1840u abstractC1840uM6492F = C1836s.m6492F(c76969y1M240974n, (Function1) objMo12199O);
            C76969y1 c76969y1M240974n2 = C76914j.m240974n(0, 0, C76927m0.m241043e(), 3, null);
            interfaceC3048aMo12172C.mo12271u(-1150586229);
            boolean zMo12283y2 = interfaceC3048aMo12172C.mo12283y(i16);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: e52.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C24071j0.m70912E(i16, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            function3 = content;
            z15 = z14;
            C1811f.m6367g(z15, null, abstractC1840uM6492F, C1836s.m6498L(c76969y1M240974n2, (Function1) objMo12199O2), null, function3, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 12) & 458752), 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24071j0.m70913F(z15, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final int m70911D(int i14, int i15) {
        return i14 + (i14 / 2);
    }

    /* renamed from: F */
    public static final Unit m70913F(boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70910C(z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70914G(@org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r18, @org.jetbrains.annotations.NotNull final p415lq.FlightsDialogFragment r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final e52.C24064h r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24071j0.m70914G(y0.x, lq.a5, kotlin.jvm.functions.Function0, e52.h, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m70915H(SnapshotStateMap snapshotStateMap, FlightsDialogFragment flightsDialogFragment, Function0 function0, C24064h c24064h, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m70914G(snapshotStateMap, flightsDialogFragment, function0, c24064h, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Modifier m70919L(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1514226096);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1514226096, i14, -1, "com.eg.shareduicomponents.flights.internal.providePadding (FlightsDialog.kt:385)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48340d4(interfaceC3048a, i15), 0.0f, c18518c.m48356f4(interfaceC3048a, i15), 0.0f, 10, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7352o;
    }

    /* renamed from: n */
    public static final void m70933n(EGDSActionDialogFragment eGDSActionDialogFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, C24064h c24064h, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final SnapshotStateMap<String, Boolean> snapshotStateMap2;
        final EGDSActionDialogFragment eGDSActionDialogFragment2;
        final C24064h c24064h2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-66189999);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSActionDialogFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateMap) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            eGDSActionDialogFragment2 = eGDSActionDialogFragment;
            snapshotStateMap2 = snapshotStateMap;
            c24064h2 = c24064h;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-66189999, i15, -1, "com.eg.shareduicomponents.flights.internal.DialogFooter (FlightsDialog.kt:353)");
            }
            if (Intrinsics.m123810e(eGDSActionDialogFragment.getFooter().get__typename(), "EGDSInlineDialogFooter")) {
                interfaceC3048aMo12172C.mo12271u(799866323);
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "RowButtons");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048aMo12172C, 54);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                eGDSActionDialogFragment2 = eGDSActionDialogFragment;
                snapshotStateMap2 = snapshotStateMap;
                c24064h2 = c24064h;
                m70935p(eGDSActionDialogFragment2, c24064h2, snapshotStateMap2, true, C2038p1.f10238a.mo7511a(companion, 1.0f, true), null, interfaceC3048aMo12172C, (i15 & 14) | 3072 | ((i15 >> 3) & 112) | ((i15 << 3) & 896), 32);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                snapshotStateMap2 = snapshotStateMap;
                interfaceC3048aMo12172C.mo12271u(800352713);
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "ColumnButtons");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                eGDSActionDialogFragment2 = eGDSActionDialogFragment;
                c24064h2 = c24064h;
                m70935p(eGDSActionDialogFragment2, c24064h2, snapshotStateMap2, false, C2043r1.m7573h(companion3, 0.0f, 1, null), null, interfaceC3048aMo12172C, (i15 & 14) | 27648 | ((i15 >> 3) & 112) | ((i15 << 3) & 896), 32);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24071j0.m70934o(eGDSActionDialogFragment2, snapshotStateMap2, c24064h2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m70934o(EGDSActionDialogFragment eGDSActionDialogFragment, SnapshotStateMap snapshotStateMap, C24064h c24064h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70933n(eGDSActionDialogFragment, snapshotStateMap, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70935p(p415lq.EGDSActionDialogFragment r18, final e52.C24064h r19, final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r20, final boolean r21, androidx.compose.p019ui.Modifier r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24071j0.m70935p(lq.b0, e52.h, y0.x, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m70936q(EGDSActionDialogFragment eGDSActionDialogFragment, C24064h c24064h, SnapshotStateMap snapshotStateMap, boolean z14, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70935p(eGDSActionDialogFragment, c24064h, snapshotStateMap, z14, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m70937r(@NotNull final EGDSActionDialogFragment dialogInfo, @NotNull SnapshotStateMap<String, Boolean> dialogState, @NotNull FlightsDialogFragment data, @NotNull final C24064h actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final FlightsDialogFragment flightsDialogFragment;
        final SnapshotStateMap<String, Boolean> snapshotStateMap;
        final InterfaceC74590v interfaceC74590v;
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1261643904);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightsDialogFragment = data;
            snapshotStateMap = dialogState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1261643904, i15, -1, "com.eg.shareduicomponents.flights.internal.FlightsActionDialog (FlightsDialog.kt:205)");
            }
            final String dynamicDialogId = data.getDynamicDialogId();
            if (dynamicDialogId == null) {
                dynamicDialogId = data.getDialogId().name();
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            if (Intrinsics.m123810e(dialogState.get(dynamicDialogId), Boolean.TRUE)) {
                Boolean bool = dialogState.get(dynamicDialogId);
                interfaceC3048aMo12172C.mo12271u(810953236);
                int i16 = i15 & 112;
                boolean zMo12268t = (i16 == 32) | interfaceC3048aMo12172C.mo12268t(dynamicDialogId) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    interfaceC74590v = tracking;
                    flightsDialogFragment = data;
                    snapshotStateMap = dialogState;
                    Object aVar = new a(snapshotStateMap, dynamicDialogId, interfaceC74590v, flightsDialogFragment, null);
                    interfaceC3048aMo12172C.mo12187I(aVar);
                    objMo12199O = aVar;
                } else {
                    interfaceC74590v = tracking;
                    flightsDialogFragment = data;
                    snapshotStateMap = dialogState;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-630878790, true, new b(flightsDialogFragment, dialogInfo, snapshotStateMap, actionHandler), interfaceC3048aMo12172C, 54), 1, null);
                interfaceC3048aMo12172C.mo12271u(810960094);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(flightsDialogFragment) | (i16 == 32) | interfaceC3048aMo12172C.mo12268t(dynamicDialogId);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: e52.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24071j0.m70938s(interfaceC74590v, flightsDialogFragment, snapshotStateMap, dynamicDialogId);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87005e.m273034b(cVar, null, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d, 6);
            } else {
                flightsDialogFragment = data;
                snapshotStateMap = dialogState;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final SnapshotStateMap<String, Boolean> snapshotStateMap2 = snapshotStateMap;
            final FlightsDialogFragment flightsDialogFragment2 = flightsDialogFragment;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24071j0.m70939t(dialogInfo, snapshotStateMap2, flightsDialogFragment2, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m70938s(InterfaceC74590v interfaceC74590v, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, String str) {
        EGDSDialogFragment.CloseAnalytics closeAnalytics = flightsDialogFragment.getDialog().getEGDSDialogFragment().getCloseAnalytics();
        C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
        snapshotStateMap.put(str, Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m70939t(EGDSActionDialogFragment eGDSActionDialogFragment, SnapshotStateMap snapshotStateMap, FlightsDialogFragment flightsDialogFragment, C24064h c24064h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70937r(eGDSActionDialogFragment, snapshotStateMap, flightsDialogFragment, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0198  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70940u(@org.jetbrains.annotations.NotNull final p415lq.EGDSActionDialogFragment r16, @org.jetbrains.annotations.NotNull p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r17, @org.jetbrains.annotations.NotNull final p415lq.FlightsDialogFragment r18, @org.jetbrains.annotations.NotNull final e52.C24064h r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24071j0.m70940u(lq.b0, y0.x, lq.a5, e52.h, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m70941v(SnapshotStateMap snapshotStateMap, String str) {
        snapshotStateMap.put(str, Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m70942w(EGDSActionDialogFragment eGDSActionDialogFragment, SnapshotStateMap snapshotStateMap, FlightsDialogFragment flightsDialogFragment, C24064h c24064h, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70940u(eGDSActionDialogFragment, snapshotStateMap, flightsDialogFragment, c24064h, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0173  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70943x(@org.jetbrains.annotations.NotNull final p415lq.FlightsDialogFragment r14, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r15, @org.jetbrains.annotations.NotNull final e52.C24064h r16, java.lang.Boolean r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24071j0.m70943x(lq.a5, y0.x, e52.h, java.lang.Boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m70944y(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, C24064h c24064h, Boolean bool, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70943x(flightsDialogFragment, snapshotStateMap, c24064h, bool, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01eb  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70945z(@org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r24, @org.jetbrains.annotations.NotNull final p415lq.FlightsDialogFragment r25, @org.jetbrains.annotations.NotNull final e52.C24064h r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24071j0.m70945z(y0.x, lq.a5, e52.h, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final int m70912E(int i14, int i15) {
        return i14;
    }
}
