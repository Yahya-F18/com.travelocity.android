package x72;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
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
import aw3.InterfaceC5625s0;
import b82.AbstractC6229y0;
import b82.ActionState;
import b82.DialogError;
import b82.EnumC6182b;
import b82.InterfaceC6184c;
import b82.InterfaceC6185c0;
import b82.InterfaceC6191f0;
import b82.InterfaceC6206n;
import b82.InterfaceC6207n0;
import b82.InterfaceC6213q0;
import b82.InterfaceC6218t;
import b82.InterfaceC6219t0;
import b82.InterfaceC6223v0;
import b82.InterfaceC6230z;
import bw.InitialAuthFormQuery;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.C9257R;
import com.p063eg.shareduicomponents.identity.common.AbstractC9312v0;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p191dw.InitialAuthFormSuccessResponse;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p658v0.C76975c;
import rz2.C66903q;
import t82.WebViewResult;
import tz2.InterfaceC74591w;
import v72.C77345e;
import xv3.InterfaceC84103o0;

/* compiled from: InitialAuthContent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0013\u001a!\u0010\u0019\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lbw/q$b;", "data", "Lx72/f0;", "initialAuthViewModel", "Ln0/d3;", "Lt82/o;", "webViewResultState", "", "q", "(Lbw/q$b;Lx72/f0;Ln0/d3;Landroidx/compose/runtime/a;II)V", "Lb82/k;", "dialogError", "s", "(Lb82/k;Landroidx/compose/runtime/a;I)V", "Lb82/v0;", "toolbarProvider", "w", "(Lb82/v0;Lx72/f0;Landroidx/compose/runtime/a;I)V", "A", "(Lx72/f0;Landroidx/compose/runtime/a;I)V", "Ldw/k7;", "initialAuthFormData", "y", "(Lx72/f0;Ldw/k7;Landroidx/compose/runtime/a;I)V", "l", "o", "(Ldw/k7;Lx72/f0;Landroidx/compose/runtime/a;I)V", "C", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x72.p */
/* loaded from: classes19.dex */
public final class C81780p {

    /* compiled from: InitialAuthContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81767f0 f338181d;

        public a(C81767f0 c81767f0) {
            this.f338181d = c81767f0;
        }

        /* renamed from: a */
        public final void m259005a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC6207n0 regulationFooterSheetProvider;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1980631383, i14, -1, "com.eg.shareduicomponents.identity.initialauth.BottomContent.<anonymous>.<anonymous> (InitialAuthContent.kt:241)");
            }
            C81783s initialAuthSource = this.f338181d.getInitialAuthSource();
            AbstractC9312v0.SheetItem sheetItem = (initialAuthSource == null || (regulationFooterSheetProvider = initialAuthSource.getRegulationFooterSheetProvider()) == null) ? null : regulationFooterSheetProvider.getSheetItem();
            if (sheetItem != null) {
                C81758b.m258880b(sheetItem.m36571a(), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m259005a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InitialAuthContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthContentKt$InitialAuthContent$1$1", m123675f = "InitialAuthContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: x72.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338182d;

        /* renamed from: e */
        public final /* synthetic */ InitialAuthFormSuccessResponse f338183e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74591w f338184f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, InterfaceC74591w interfaceC74591w, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f338183e = initialAuthFormSuccessResponse;
            this.f338184f = interfaceC74591w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f338183e, this.f338184f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<InitialAuthFormSuccessResponse.ImpressionAnalytic> listM68696f;
            InitialAuthFormSuccessResponse.ImpressionAnalytic impressionAnalytic;
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;
            C23268a.m68194g();
            if (this.f338182d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InitialAuthFormSuccessResponse initialAuthFormSuccessResponse = this.f338183e;
            if (initialAuthFormSuccessResponse != null && (listM68696f = initialAuthFormSuccessResponse.m68696f()) != null && (impressionAnalytic = (InitialAuthFormSuccessResponse.ImpressionAnalytic) CollectionsKt.m123365x0(listM68696f, 0)) != null && (loginAnalyticsImpressionEvent = impressionAnalytic.getLoginAnalyticsImpressionEvent()) != null) {
                C9318y0.m36583c(loginAnalyticsImpressionEvent, this.f338184f.getTracking());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InitialAuthContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthContentKt$InitialAuthContent$4$1", m123675f = "InitialAuthContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: x72.p$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338185d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<WebViewResult> f338186e;

        /* renamed from: f */
        public final /* synthetic */ C81767f0 f338187f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53426d3<WebViewResult> interfaceC53426d3, C81767f0 c81767f0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f338186e = interfaceC53426d3;
            this.f338187f = c81767f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f338186e, this.f338187f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f338185d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            WebViewResult value = this.f338186e.getValue();
            if (value != null) {
                this.f338187f.m258937V3(value);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InitialAuthContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.p$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InitialAuthFormSuccessResponse f338188d;

        /* renamed from: e */
        public final /* synthetic */ C81767f0 f338189e;

        public d(InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, C81767f0 c81767f0) {
            this.f338188d = initialAuthFormSuccessResponse;
            this.f338189e = c81767f0;
        }

        /* renamed from: a */
        public final void m259006a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1416509053, i14, -1, "com.eg.shareduicomponents.identity.initialauth.LegalContentPopup.<anonymous>.<anonymous> (InitialAuthContent.kt:205)");
            }
            C77345e.m242669i(this.f338188d, this.f338189e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m259006a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InitialAuthContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.p$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f338190a;

        static {
            int[] iArr = new int[EnumC6182b.values().length];
            try {
                iArr[EnumC6182b.f32353d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6182b.f32354e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f338190a = iArr;
        }
    }

    /* renamed from: A */
    public static final void m258975A(@NotNull final C81767f0 initialAuthViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(initialAuthViewModel, "initialAuthViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(524148668);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(initialAuthViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(524148668, i15, -1, "com.eg.shareduicomponents.identity.initialauth.ODPSContent (InitialAuthContent.kt:156)");
            }
            C81783s initialAuthSource = initialAuthViewModel.getInitialAuthSource();
            InterfaceC6191f0 odpsProvider = initialAuthSource != null ? initialAuthSource.getOdpsProvider() : null;
            InterfaceC5625s0<ActionState> state = odpsProvider != null ? odpsProvider.getState() : null;
            interfaceC3048aMo12172C.mo12271u(-1822527745);
            InterfaceC53426d3 interfaceC53426d3M167615b = state == null ? null : C53493s2.m167615b(state, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            ActionState actionState = interfaceC53426d3M167615b != null ? (ActionState) interfaceC53426d3M167615b.getValue() : null;
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            EnumC6182b action = actionState != null ? actionState.getAction() : null;
            int i16 = action != null ? e.f338190a[action.ordinal()] : -1;
            if (i16 == 1) {
                LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27368c = odpsProvider.mo27368c();
                if (loginAnalyticsInteractionEventMo27368c != null) {
                    C9318y0.m36584d(loginAnalyticsInteractionEventMo27368c, interfaceC74591w.getTracking());
                }
                initialAuthViewModel.mo27344r1(context, new AbstractC6229y0.ODPSSelected("InitialAuthODPSIdentifier", actionState.getOdpsType()));
            } else if (i16 == 2) {
                initialAuthViewModel.mo27344r1(context, new AbstractC6229y0.ActionIntent("InitialAuthContinueIdentifier"));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m258976B(initialAuthViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m258976B(C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258975A(c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m258977C(final InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, final C81767f0 c81767f0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1944828815);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(initialAuthFormSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1944828815, i16, -1, "com.eg.shareduicomponents.identity.initialauth.TopContent (InitialAuthContent.kt:356)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            String heading = initialAuthFormSuccessResponse != null ? initialAuthFormSuccessResponse.getHeading() : null;
            interfaceC3048aMo12172C.mo12271u(1095700728);
            if (heading != null) {
                C9300p0.m36515j0(heading, C3519q2.m15206a(companion, "initialAuthHeading"), null, interfaceC3048aMo12172C, 48, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            String description = initialAuthFormSuccessResponse != null ? initialAuthFormSuccessResponse.getDescription() : null;
            interfaceC3048aMo12172C.mo12271u(1095708428);
            if (description != null) {
                C9300p0.m36484S0(description, C1998d1.m7352o(C3519q2.m15206a(companion, "initialAuthDescription"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C81783s initialAuthSource = c81767f0.getInitialAuthSource();
            InterfaceC6213q0 googleSigninProvider = initialAuthSource != null ? initialAuthSource.getGoogleSigninProvider() : null;
            if (googleSigninProvider != null) {
                C9300p0.m36460G0(googleSigninProvider, C3519q2.m15206a(companion, "googleSignInButton"), c81767f0, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m258978D(initialAuthFormSuccessResponse, c81767f0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m258978D(InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m258977C(initialAuthFormSuccessResponse, c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m258990l(final C81767f0 c81767f0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DialogState dialogState;
        InterfaceC6207n0 regulationFooterSheetProvider;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(875319081);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(875319081, i15, -1, "com.eg.shareduicomponents.identity.initialauth.BottomContent (InitialAuthContent.kt:225)");
            }
            C81783s initialAuthSource = c81767f0.getInitialAuthSource();
            InterfaceC5625s0<DialogState> state = (initialAuthSource == null || (regulationFooterSheetProvider = initialAuthSource.getRegulationFooterSheetProvider()) == null) ? null : regulationFooterSheetProvider.getState();
            interfaceC3048aMo12172C.mo12271u(-1242578868);
            InterfaceC53426d3 interfaceC53426d3M167615b = state == null ? null : C53493s2.m167615b(state, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1242577310);
            if (interfaceC53426d3M167615b != null && (dialogState = (DialogState) interfaceC53426d3M167615b.getValue()) != null && dialogState.getVisibility()) {
                C81783s initialAuthSource2 = c81767f0.getInitialAuthSource();
                final InterfaceC6207n0 regulationFooterSheetProvider2 = initialAuthSource2 != null ? initialAuthSource2.getRegulationFooterSheetProvider() : null;
                if (regulationFooterSheetProvider2 != null) {
                    String heading = regulationFooterSheetProvider2.getSheetItem().getHeading();
                    if (heading == null) {
                        heading = "";
                    }
                    String str = heading;
                    interfaceC3048aMo12172C.mo12271u(-1638089435);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(regulationFooterSheetProvider2);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: x72.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C81780p.m258991m(regulationFooterSheetProvider2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C9300p0.m36494Y(regulationFooterSheetProvider2, c81767f0, new AbstractC7990d.e(str, (Function0) objMo12199O, null, null, null, null, true, C76975c.m241308e(-1980631383, true, new a(c81767f0), interfaceC3048aMo12172C, 54), 60, null), interfaceC3048aMo12172C, ((i15 << 3) & 112) | (AbstractC7990d.e.f41035o << 6));
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            C81783s initialAuthSource3 = c81767f0.getInitialAuthSource();
            InterfaceC6219t0 spannableTextProvider = initialAuthSource3 != null ? initialAuthSource3.getSpannableTextProvider() : null;
            interfaceC3048aMo12172C.mo12271u(-1638066740);
            if (spannableTextProvider != null) {
                Modifier modifierM15206a = C3519q2.m15206a(companion, "standardLink");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C9300p0.m36464I0(spannableTextProvider, C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 5, null), c81767f0, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, ((i15 << 6) & 896) | (AbstractC52073a.b.f208126f << 9), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C81783s initialAuthSource4 = c81767f0.getInitialAuthSource();
            InterfaceC6185c0 markTokenProvider = initialAuthSource4 != null ? initialAuthSource4.getMarkTokenProvider() : null;
            interfaceC3048aMo12172C.mo12271u(-1242527737);
            if (markTokenProvider != null) {
                C9300p0.m36519l0(markTokenProvider, C3519q2.m15206a(companion, "markTokens"), interfaceC3048aMo12172C, 48);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81783s initialAuthSource5 = c81767f0.getInitialAuthSource();
            InterfaceC6218t horizontalLinksListProvider = initialAuthSource5 != null ? initialAuthSource5.getHorizontalLinksListProvider() : null;
            if (horizontalLinksListProvider != null) {
                C9300p0.m36523n0(horizontalLinksListProvider, C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), c81767f0, interfaceC3048aMo12172C, (i15 << 6) & 896);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m258992n(c81767f0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m258991m(InterfaceC6207n0 interfaceC6207n0) {
        interfaceC6207n0.mo27397a(new DialogState(false, null, false, 6, null));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m258992n(C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258990l(c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m258993o(final InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, final C81767f0 c81767f0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1955037397);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(initialAuthFormSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1955037397, i15, -1, "com.eg.shareduicomponents.identity.initialauth.CenterContent (InitialAuthContent.kt:289)");
            }
            String strM259030w = initialAuthFormSuccessResponse != null ? C81781q.m259030w(initialAuthFormSuccessResponse) : null;
            interfaceC3048aMo12172C.mo12271u(-1701804694);
            if (strM259030w != null) {
                C9300p0.m36484S0(strM259030w, C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "separatorText"), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81783s initialAuthSource = c81767f0.getInitialAuthSource();
            InterfaceC6230z emailInputProvider = initialAuthSource != null ? initialAuthSource.getEmailInputProvider() : null;
            interfaceC3048aMo12172C.mo12271u(-1701794665);
            if (emailInputProvider != null) {
                C9300p0.m36474N0(C3519q2.m15206a(Modifier.INSTANCE, "initialAuthEmailInputField"), emailInputProvider, c81767f0, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 6);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81783s initialAuthSource2 = c81767f0.getInitialAuthSource();
            InterfaceC6184c buttonProvider = initialAuthSource2 != null ? initialAuthSource2.getButtonProvider() : null;
            interfaceC3048aMo12172C.mo12271u(-1701785264);
            if (buttonProvider != null) {
                C9300p0.m36473N(C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "initialAuthContinueButton"), buttonProvider, c81767f0, interfaceC3048aMo12172C, (i15 << 3) & 896);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String strM259026s = initialAuthFormSuccessResponse != null ? C81781q.m259026s(initialAuthFormSuccessResponse) : null;
            interfaceC3048aMo12172C.mo12271u(-1701773554);
            if (strM259026s != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C9300p0.m36484S0(strM259026s, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 5, null), "otherwaysSeparatorText"), interfaceC3048aMo12172C, 0);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81783s initialAuthSource3 = c81767f0.getInitialAuthSource();
            InterfaceC6213q0 naverSigninProvider = initialAuthSource3 != null ? initialAuthSource3.getNaverSigninProvider() : null;
            interfaceC3048aMo12172C.mo12271u(-1701762234);
            if (naverSigninProvider != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C9300p0.m36460G0(naverSigninProvider, C3519q2.m15206a(companion2, "NaverSignInButton"), c81767f0, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 48);
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(companion2, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), "SocialSignInSpacer"), interfaceC3048aMo12172C, 0);
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81783s initialAuthSource4 = c81767f0.getInitialAuthSource();
            InterfaceC6213q0 facebookSigninProvider = initialAuthSource4 != null ? initialAuthSource4.getFacebookSigninProvider() : null;
            if (facebookSigninProvider != null) {
                C9300p0.m36460G0(facebookSigninProvider, C3519q2.m15206a(Modifier.INSTANCE, "facebookSign"), c81767f0, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m258994p(initialAuthFormSuccessResponse, c81767f0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m258994p(InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m258993o(initialAuthFormSuccessResponse, c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0208  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m258995q(final bw.InitialAuthFormQuery.Data r30, @org.jetbrains.annotations.NotNull x72.C81767f0 r31, kotlin.InterfaceC53426d3<t82.WebViewResult> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x72.C81780p.m258995q(bw.q$b, x72.f0, n0.d3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m258996r(InitialAuthFormQuery.Data data, C81767f0 c81767f0, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m258995q(data, c81767f0, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m258997s(@NotNull final DialogError dialogError, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogError, "dialogError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1431327967);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dialogError) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1431327967, i15, -1, "com.eg.shareduicomponents.identity.initialauth.InitialAuthErrorDialog (InitialAuthContent.kt:126)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String heading = dialogError.getHeading();
            if (heading == null) {
                heading = context.getString(C9257R.string.ul_naver_error_dialog_title);
                Intrinsics.checkNotNullExpressionValue(heading, "getString(...)");
            }
            String paragraph = dialogError.getParagraph();
            if (paragraph == null) {
                paragraph = context.getString(C9257R.string.ul_naver_error_dialog_paragraph);
                Intrinsics.checkNotNullExpressionValue(paragraph, "getString(...)");
            }
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            String buttonLabel = dialogError.getButtonLabel();
            if (buttonLabel == null) {
                buttonLabel = context.getString(C9257R.string.ul_naver_error_dialog_button_label);
                Intrinsics.checkNotNullExpressionValue(buttonLabel, "getString(...)");
            }
            interfaceC3048aMo12172C.mo12271u(-160395222);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: x72.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81780p.m259000v(dialogError);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(buttonLabel, false, (Function0) objMo12199O)};
            interfaceC3048aMo12172C.mo12271u(-160393340);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: x72.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81780p.m258998t(dialogError);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(heading, paragraph, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O2, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m258999u(dialogError, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m258998t(DialogError dialogError) {
        dialogError.m27392h().invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m258999u(DialogError dialogError, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258997s(dialogError, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m259000v(DialogError dialogError) {
        dialogError.m27391g().invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m259001w(@NotNull InterfaceC6223v0 toolbarProvider, @NotNull C81767f0 initialAuthViewModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final InterfaceC6223v0 interfaceC6223v0;
        final C81767f0 c81767f0;
        Intrinsics.checkNotNullParameter(toolbarProvider, "toolbarProvider");
        Intrinsics.checkNotNullParameter(initialAuthViewModel, "initialAuthViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1385840358);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(toolbarProvider) : interfaceC3048aMo12172C.mo12203Q(toolbarProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(initialAuthViewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC6223v0 = toolbarProvider;
            c81767f0 = initialAuthViewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1385840358, i15, -1, "com.eg.shareduicomponents.identity.initialauth.InitialAuthToolbar (InitialAuthContent.kt:144)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "initialAuthToolBar");
            EnumC54971t enumC54971tMo27438a = toolbarProvider.mo27438a();
            if (enumC54971tMo27438a == null) {
                enumC54971tMo27438a = EnumC54971t.f217476f;
            }
            int i16 = i15 << 6;
            interfaceC6223v0 = toolbarProvider;
            c81767f0 = initialAuthViewModel;
            C9300p0.m36488U0(modifierM15206a, enumC54971tMo27438a, interfaceC6223v0, c81767f0, new AbstractC6229y0.ToolbarIntent(null, 1, null), interfaceC3048aMo12172C, (i16 & 896) | 6 | (i16 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m259002x(interfaceC6223v0, c81767f0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m259002x(InterfaceC6223v0 interfaceC6223v0, C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m259001w(interfaceC6223v0, c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m259003y(final C81767f0 c81767f0, final InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DialogState dialogState;
        DialogState dialogState2;
        DialogState dialogState3;
        InterfaceC6206n legalPopupSheetProvider;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-824955637);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(initialAuthFormSuccessResponse) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-824955637, i15, -1, "com.eg.shareduicomponents.identity.initialauth.LegalContentPopup (InitialAuthContent.kt:193)");
            }
            C81783s initialAuthSource = c81767f0.getInitialAuthSource();
            InterfaceC5625s0<DialogState> state = (initialAuthSource == null || (legalPopupSheetProvider = initialAuthSource.getLegalPopupSheetProvider()) == null) ? null : legalPopupSheetProvider.getState();
            interfaceC3048aMo12172C.mo12271u(-94480886);
            InterfaceC53426d3 interfaceC53426d3M167615b = state == null ? null : C53493s2.m167615b(state, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            String identifier = (interfaceC53426d3M167615b == null || (dialogState3 = (DialogState) interfaceC53426d3M167615b.getValue()) == null) ? null : dialogState3.getIdentifier();
            if (identifier == null) {
                identifier = "";
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (interfaceC53426d3M167615b != null && (dialogState2 = (DialogState) interfaceC53426d3M167615b.getValue()) != null && dialogState2.getVisibility()) {
                C81783s initialAuthSource2 = c81767f0.getInitialAuthSource();
                InterfaceC6206n legalPopupSheetProvider2 = initialAuthSource2 != null ? initialAuthSource2.getLegalPopupSheetProvider() : null;
                if (legalPopupSheetProvider2 != null) {
                    C9300p0.m36494Y(legalPopupSheetProvider2, c81767f0, new AbstractC7990d.c(false, C76975c.m241308e(1416509053, true, new d(initialAuthFormSuccessResponse, c81767f0), interfaceC3048aMo12172C, 54), 1, null), interfaceC3048aMo12172C, ((i15 << 3) & 112) | (AbstractC7990d.c.f41033d << 6));
                }
            } else if (interfaceC53426d3M167615b != null && (dialogState = (DialogState) interfaceC53426d3M167615b.getValue()) != null && dialogState.getIsAccept()) {
                c81767f0.mo27344r1(context, new AbstractC6229y0.ActionIntent(identifier));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x72.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81780p.m259004z(c81767f0, initialAuthFormSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m259004z(C81767f0 c81767f0, InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259003y(c81767f0, initialAuthFormSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
