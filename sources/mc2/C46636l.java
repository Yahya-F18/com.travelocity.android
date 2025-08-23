package mc2;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expediagroup.egds.components.core.composables.C18424f;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gb3.C29275d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.nr0;
import nc2.C53941d;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import oc2.C57275c;
import oc2.C57280h;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p689w1.EnumC78664a;
import pc2.C59866a;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import qc2.LodgingTravelerBasicSelectionData;
import qc2.LodgingTravelerValidationData;
import sb3.EGDSErrorSummaryAttributes;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingTravelerBasicSelector.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\f\u0010\r\u001a5\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0014H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001b²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, m122960d2 = {"Lq10/i;", "basicTravelerSelector", "Lkotlin/Function1;", "", "onDoneClick", "onCloseClick", "l", "(Lq10/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lpc2/a;", "viewModel", "o", "(Lpc2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "t", "(Lpc2/a;Landroidx/compose/runtime/a;I)V", "A", "(Lq10/i;Lkotlin/jvm/functions/Function1;Lpc2/a;Landroidx/compose/runtime/a;I)V", "", "heading", "r", "(Ljava/lang/String;Lpc2/a;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "D", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lqc2/a;", "basicData", "Lqc2/b;", "validationCallback", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mc2.l */
/* loaded from: classes19.dex */
public final class C46636l {

    /* compiled from: LodgingTravelerBasicSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerBasicSelectorKt$LodgingTravelerSelectorErrorSummary$1$1", m123675f = "LodgingTravelerBasicSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mc2.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f187419d;

        /* renamed from: e */
        public final /* synthetic */ C59866a f187420e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3127m f187421f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f187422g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C59866a c59866a, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f187420e = c59866a;
            this.f187421f = interfaceC3127m;
            this.f187422g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f187420e, this.f187421f, this.f187422g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f187419d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f187420e.m187153D3()) {
                InterfaceC3127m.m13023e(this.f187421f, false, 1, null);
                this.f187422g.m13095g();
                this.f187420e.m187157J3();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingTravelerBasicSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerBasicSelectorKt$disableSplitMotionEvents$1", m123675f = "LodgingTravelerBasicSelector.kt", m123676l = {235}, m123677m = "invokeSuspend")
    /* renamed from: mc2.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f187423d;

        /* renamed from: e */
        public /* synthetic */ Object f187424e;

        /* compiled from: LodgingTravelerBasicSelector.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerBasicSelectorKt$disableSplitMotionEvents$1$1", m123675f = "LodgingTravelerBasicSelector.kt", m123676l = {237}, m123677m = "invokeSuspend")
        /* renamed from: mc2.l$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f187425d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f187426e;

            /* compiled from: LodgingTravelerBasicSelector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerBasicSelectorKt$disableSplitMotionEvents$1$1$1", m123675f = "LodgingTravelerBasicSelector.kt", m123676l = {239}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: mc2.l$b$a$a, reason: collision with other inner class name */
            public static final class C89972a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f187427d;

                /* renamed from: e */
                public /* synthetic */ Object f187428e;

                /* renamed from: f */
                public final /* synthetic */ Ref.LongRef f187429f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89972a(Ref.LongRef longRef, Continuation<? super C89972a> continuation) {
                    super(2, continuation);
                    this.f187429f = longRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C89972a c89972a = new C89972a(this.f187429f, continuation);
                    c89972a.f187428e = obj;
                    return c89972a;
                }

                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    /*
                        r12 = this;
                        java.lang.Object r0 = du3.C23268a.m68194g()
                        int r1 = r12.f187427d
                        r2 = 1
                        if (r1 == 0) goto L1b
                        if (r1 != r2) goto L13
                        java.lang.Object r1 = r12.f187428e
                        m1.c r1 = (p421m1.InterfaceC45848c) r1
                        kotlin.ResultKt.m122984b(r13)
                        goto L30
                    L13:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L1b:
                        kotlin.ResultKt.m122984b(r13)
                        java.lang.Object r13 = r12.f187428e
                        m1.c r13 = (p421m1.InterfaceC45848c) r13
                        r1 = r13
                    L23:
                        m1.o r13 = p421m1.EnumC45872o.Initial
                        r12.f187428e = r1
                        r12.f187427d = r2
                        java.lang.Object r13 = r1.mo144396b0(r13, r12)
                        if (r13 != r0) goto L30
                        return r0
                    L30:
                        m1.m r13 = (p421m1.C45868m) r13
                        java.util.List r13 = r13.m144477c()
                        java.lang.Iterable r13 = (java.lang.Iterable) r13
                        kotlin.jvm.internal.Ref$LongRef r3 = r12.f187429f
                        java.util.Iterator r13 = r13.iterator()
                    L3e:
                        boolean r4 = r13.hasNext()
                        if (r4 == 0) goto L23
                        java.lang.Object r4 = r13.next()
                        m1.x r4 = (p421m1.PointerInputChange) r4
                        boolean r5 = r4.getPressed()
                        r6 = -1
                        if (r5 == 0) goto L5f
                        long r8 = r3.f160327d
                        int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                        if (r5 != 0) goto L5f
                        long r4 = r4.getId()
                        r3.f160327d = r4
                        goto L3e
                    L5f:
                        boolean r5 = r4.getPressed()
                        if (r5 != 0) goto L72
                        long r8 = r3.f160327d
                        long r10 = r4.getId()
                        int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                        if (r5 != 0) goto L72
                        r3.f160327d = r6
                        goto L3e
                    L72:
                        long r8 = r4.getId()
                        long r10 = r3.f160327d
                        int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                        if (r5 == 0) goto L3e
                        int r5 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                        if (r5 == 0) goto L3e
                        r4.m144570a()
                        goto L3e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: mc2.C46636l.b.a.C89972a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((C89972a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC45853e0 interfaceC45853e0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f187426e = interfaceC45853e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f187426e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f187425d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Ref.LongRef longRef = new Ref.LongRef();
                    longRef.f160327d = -1L;
                    InterfaceC45853e0 interfaceC45853e0 = this.f187426e;
                    C89972a c89972a = new C89972a(longRef, null);
                    this.f187425d = 1;
                    if (interfaceC45853e0.mo6756F0(c89972a, this) == objM68194g) {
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

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f187424e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f187423d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC45853e0) this.f187424e, null);
                this.f187423d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m146863A(final EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, final Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, final C59866a c59866a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1469717071);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSBasicTravelerSelectorFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59866a) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1469717071, i15, -1, "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerSelectorToolbar (LodgingTravelerBasicSelector.kt:188)");
            }
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(eGDSBasicTravelerSelectorFragment.getTitle(), null, null, 6, null);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(1578679762);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59866a) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mc2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46636l.m146864B(c59866a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O, 14, null), eGDSToolBarTitleItem, null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "BasicTravelerSelectorToolBar"), null, interfaceC3048aMo12172C, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mc2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46636l.m146865C(eGDSBasicTravelerSelectorFragment, function1, c59866a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m146864B(C59866a c59866a, Function1 function1) {
        c59866a.m187163r3();
        function1.invoke(c59866a.m187167w3());
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m146865C(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, Function1 function1, C59866a c59866a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146863A(eGDSBasicTravelerSelectorFragment, function1, c59866a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    @SuppressLint({"ModifierFactoryUnreferencedReceiver"})
    /* renamed from: D */
    public static final Modifier m146866D(Modifier modifier) {
        return C45869m0.m144485d(modifier, Unit.f159932a, new b(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146878l(@org.jetbrains.annotations.NotNull final q10.EGDSBasicTravelerSelectorFragment r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r32, kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mc2.C46636l.m146878l(q10.i, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m146879m(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m146880n(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m146878l(eGDSBasicTravelerSelectorFragment, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m146881o(final C59866a c59866a, final Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1877578513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c59866a) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1877578513, i15, -1, "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerSelectorDoneButton (LodgingTravelerBasicSelector.kt:97)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            int i16 = i15;
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            String strM187152C3 = c59866a.m187152C3();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(c2024l.mo7508d(C1998d1.m7351n(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17)), companion2.m12799b()), 0.0f, 1, null), "BasicTravelerSelectorDoneButton");
            interfaceC3048aMo12172C.mo12271u(-631564121);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59866a) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mc2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46636l.m146882p(c59866a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM15206a, null, strM187152C3, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mc2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46636l.m146883q(c59866a, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m146882p(C59866a c59866a, Function1 function1) {
        c59866a.m187164s3();
        if (c59866a.m187165t3(true)) {
            function1.invoke(c59866a.m187167w3());
        } else {
            c59866a.m187158N3();
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m146883q(C59866a c59866a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146881o(c59866a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m146884r(final String str, final C59866a c59866a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(772549111);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59866a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(772549111, i15, -1, "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerSelectorErrorSummary (LodgingTravelerBasicSelector.kt:209)");
            }
            interfaceC3048aMo12172C.mo12271u(1365754744);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            Boolean boolValueOf = Boolean.valueOf(c59866a.m187153D3());
            interfaceC3048aMo12172C.mo12271u(1365758975);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59866a) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(c59866a, interfaceC3127m, c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            C18424f.m45871b(new EGDSErrorSummaryAttributes(str, null, 2, null), FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(Modifier.INSTANCE, "TravelerSelectorErrorMessage"), c3143y), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mc2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46636l.m146885s(str, c59866a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m146885s(String str, C59866a c59866a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146884r(str, c59866a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m146886t(final C59866a c59866a, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1534877126);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c59866a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1534877126, i15, -1, "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerSelectorSelectionSections (LodgingTravelerBasicSelector.kt:131)");
            }
            interfaceC3048aMo12172C.mo12271u(1059273213);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = c59866a.m187168x3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1059275242);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = c59866a.m187156H3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM146866D = m146866D(companion2);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM146866D);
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
            interfaceC3048aMo12172C.mo12271u(1044897804);
            if (m146888v(interfaceC53426d32).getShowValidationError()) {
                String errorMessage = m146888v(interfaceC53426d32).getErrorMessage();
                if (errorMessage == null || StringsKt.m130339n0(errorMessage)) {
                    errorMessage = null;
                }
                if (errorMessage != null) {
                    C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    m146884r(errorMessage, c59866a, interfaceC3048aMo12172C, (i15 << 3) & 112);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1044910109);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC53449i12.setValue(Boolean.valueOf(m146888v(interfaceC53426d32).getValidationType() != nr0.f196550j));
            EGDSTravelerStepInputFragment adults = m146887u(interfaceC53426d3).getAdults();
            interfaceC3048aMo12172C.mo12271u(1044916426);
            if (adults == null) {
                interfaceC53449i1 = interfaceC53449i12;
            } else {
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                boolean zBooleanValue = ((Boolean) interfaceC53449i12.getValue()).booleanValue();
                interfaceC3048aMo12172C.mo12271u(-1475869430);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59866a);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: mc2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C46636l.m146889w(c59866a, (EGDSTravelerStepInputFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC53449i1 = interfaceC53449i12;
                C57275c.m178573c(adults, null, 0, 0, zBooleanValue, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0, 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSTravelerChildrenFragment children = m146887u(interfaceC53426d3).getChildren();
            interfaceC3048aMo12172C.mo12271u(1044929161);
            if (children != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                boolean zBooleanValue2 = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                interfaceC3048aMo12172C.mo12271u(-1475854383);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c59866a);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: mc2.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C46636l.m146890x(c59866a, (EGDSTravelerChildrenFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function1 function1 = (Function1) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                EGDSTravelersFragment.TravelerNote travelerNote = m146887u(interfaceC53426d3).getTravelerNote();
                C57280h.m178582f(children, null, 0, 0, zBooleanValue2, function1, travelerNote != null ? travelerNote.getEgdsLocalizedText() : null, interfaceC3048aMo12172C, 0, 14);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSBasicCheckBoxFragment pets = m146887u(interfaceC53426d3).getPets();
            interfaceC3048aMo12172C.mo12271u(1044943560);
            if (pets != null) {
                interfaceC3048aMo12172C.mo12271u(1044944356);
                if (pets.getEnabled()) {
                    C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12271u(-1475841925);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c59866a);
                    Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                        objMo12199O6 = new Function1() { // from class: mc2.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C46636l.m146891y(c59866a, (EnumC78664a) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C53941d.m168970d(pets, (Function1) objMo12199O6, interfaceC3048aMo12172C, 0, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mc2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46636l.m146892z(c59866a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final LodgingTravelerBasicSelectionData m146887u(InterfaceC53426d3<LodgingTravelerBasicSelectionData> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: v */
    public static final LodgingTravelerValidationData m146888v(InterfaceC53426d3<LodgingTravelerValidationData> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: w */
    public static final Unit m146889w(C59866a c59866a, EGDSTravelerStepInputFragment adults) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        c59866a.m187159O3(adults);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m146890x(C59866a c59866a, EGDSTravelerChildrenFragment children) {
        Intrinsics.checkNotNullParameter(children, "children");
        c59866a.m187160P3(children);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m146891y(C59866a c59866a, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c59866a.m187161Q3(it);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m146892z(C59866a c59866a, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m146886t(c59866a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
