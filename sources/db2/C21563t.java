package db2;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import db2.AbstractC21564u;
import db2.C21563t;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lb2.C43389d;
import lb2.C43391f;
import ma.AbstractC46506w0;
import mb2.C46591c;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.TripCreationMetadataInput;
import md0.TripsPlanInput;
import nb2.C53921c;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: TripsDrawer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001at\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "contextInput", "Ln0/d3;", "Landroidx/lifecycle/q$a;", "lifecycleState", "Ldb2/u;", "view", "Lkotlin/Function0;", "", "dismissDrawer", "Lkotlin/Function1;", "Lkb2/k2;", "Lkotlin/ParameterName;", "name", "tripsViewData", "onDrawerResult", "onActionPerformed", "l", "(Lmd0/u40;Ln0/d3;Ldb2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "q", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "isAuthenticated", "showDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: db2.t */
/* loaded from: classes19.dex */
public final class C21563t {

    /* compiled from: TripsDrawer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: db2.t$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC4126q.a> f74465d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f74466e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f74467f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f74468g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f74469h;

        /* compiled from: TripsDrawer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.TripsDrawerKt$TripsDrawer$2$1$1", m123675f = "TripsDrawer.kt", m123676l = {67}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: db2.t$a$a, reason: collision with other inner class name */
        public static final class C89627a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f74470d;

            /* renamed from: e */
            public final /* synthetic */ ContextInput f74471e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f74472f;

            /* compiled from: TripsDrawer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: db2.t$a$a$a, reason: collision with other inner class name */
            public static final class C89628a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f74473d;

                public C89628a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    this.f74473d = interfaceC53449i1;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(EnumC49272mm enumC49272mm, Continuation<? super Unit> continuation) {
                    C21563t.m63322o(this.f74473d, enumC49272mm == EnumC49272mm.f195810h);
                    return Unit.f159932a;
                }
            }

            /* compiled from: SafeCollector.common.kt */
            @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: db2.t$a$a$b */
            public static final class b implements InterfaceC5604i<EnumC49272mm> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5604i f74474d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: db2.t$a$a$b$a, reason: collision with other inner class name */
                public static final class C89629a<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC5606j f74475d;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.TripsDrawerKt$TripsDrawer$2$1$1$invokeSuspend$$inlined$mapNotNull$1$2", m123675f = "TripsDrawer.kt", m123676l = {52}, m123677m = "emit")
                    /* renamed from: db2.t$a$a$b$a$a, reason: collision with other inner class name */
                    public static final class C89630a extends ContinuationImpl {

                        /* renamed from: d */
                        public /* synthetic */ Object f74476d;

                        /* renamed from: e */
                        public int f74477e;

                        public C89630a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f74476d = obj;
                            this.f74477e |= Integer.MIN_VALUE;
                            return C89629a.this.emit(null, this);
                        }
                    }

                    public C89629a(InterfaceC5606j interfaceC5606j) {
                        this.f74475d = interfaceC5606j;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof db2.C21563t.a.C89627a.b.C89629a.C89630a
                            if (r0 == 0) goto L13
                            r0 = r6
                            db2.t$a$a$b$a$a r0 = (db2.C21563t.a.C89627a.b.C89629a.C89630a) r0
                            int r1 = r0.f74477e
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f74477e = r1
                            goto L18
                        L13:
                            db2.t$a$a$b$a$a r0 = new db2.t$a$a$b$a$a
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.f74476d
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.f74477e
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L53
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r4 = r4.f74475d
                            md0.ck1 r5 = (md0.IdentityInput) r5
                            if (r5 == 0) goto L47
                            ma.w0 r5 = r5.m148362a()
                            if (r5 == 0) goto L47
                            java.lang.Object r5 = r5.m146515a()
                            md0.mm r5 = (md0.EnumC49272mm) r5
                            goto L48
                        L47:
                            r5 = 0
                        L48:
                            if (r5 == 0) goto L53
                            r0.f74477e = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L53
                            return r1
                        L53:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: db2.C21563t.a.C89627a.b.C89629a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                public b(InterfaceC5604i interfaceC5604i) {
                    this.f74474d = interfaceC5604i;
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super EnumC49272mm> interfaceC5606j, Continuation continuation) {
                    Object objCollect = this.f74474d.collect(new C89629a(interfaceC5606j), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89627a(ContextInput contextInput, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C89627a> continuation) {
                super(2, continuation);
                this.f74471e = contextInput;
                this.f74472f = interfaceC53449i1;
            }

            /* renamed from: n */
            public static final IdentityInput m63335n(ContextInput contextInput) {
                return contextInput.m158964h().m146515a();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89627a(this.f74471e, this.f74472f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f74470d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    final ContextInput contextInput = this.f74471e;
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(new b(C53493s2.m167632s(new Function0() { // from class: db2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21563t.a.C89627a.m63335n(contextInput);
                        }
                    })));
                    C89628a c89628a = new C89628a(this.f74472f);
                    this.f74470d = 1;
                    if (interfaceC5604iM25707t.collect(c89628a, this) == objM68194g) {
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
                return ((C89627a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC4126q.a> interfaceC53426d3, ContextInput contextInput, Function0<Unit> function0, Function0<Unit> function02, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f74465d = interfaceC53426d3;
            this.f74466e = contextInput;
            this.f74467f = function0;
            this.f74468g = function02;
            this.f74469h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m63333a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(529497338, i14, -1, "com.eg.shareduicomponents.legacy.trips.TripsDrawer.<anonymous> (TripsDrawer.kt:58)");
            }
            AbstractC4126q.a value = this.f74465d.getValue();
            interfaceC3048a.mo12271u(-1819168426);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f74466e);
            ContextInput contextInput = this.f74466e;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f74469h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89627a(contextInput, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O, interfaceC3048a, 0);
            C21563t.m63324q(C21563t.m63321n(this.f74469h) ? C3519q2.m15206a(Modifier.INSTANCE, "authenticated") : C3519q2.m15206a(Modifier.INSTANCE, "anonymous"), this.f74467f, this.f74468g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m63333a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsDrawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.TripsDrawerKt$TripsDrawerView$1$1$1", m123675f = "TripsDrawer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: db2.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f74479d;

        /* renamed from: e */
        public final /* synthetic */ boolean f74480e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f74481f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f74482g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f74480e = z14;
            this.f74481f = function0;
            this.f74482g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f74480e, this.f74481f, this.f74482g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f74479d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f74480e) {
                C21563t.m63327t(this.f74482g, false);
                this.f74481f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsDrawer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db2.t$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f74483d;

        public c(Function0<Unit> function0) {
            this.f74483d = function0;
        }

        /* renamed from: a */
        public final void m63337a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(296791055, i14, -1, "com.eg.shareduicomponents.legacy.trips.TripsDrawerView.<anonymous>.<anonymous> (TripsDrawer.kt:108)");
            }
            C21563t.m63315h(null, this.f74483d, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m63337a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m63315h(Modifier modifier, @NotNull final Function0<Unit> dismissDrawer, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        boolean z14;
        Intrinsics.checkNotNullParameter(dismissDrawer, "dismissDrawer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-960829450);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(dismissDrawer) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-960829450, i16, -1, "com.eg.shareduicomponents.legacy.trips.DialogView (TripsDrawer.kt:118)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7569d(C2043r1.m7573h(modifier4, 0.0f, 1, null), 0.0f, 1, null), Color.INSTANCE.m13137g(), null, 2, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC21564u abstractC21564uM136790b = ((C43389d) interfaceC3048aMo12172C.mo12231e(C43391f.m136796c())).m136790b();
            if (abstractC21564uM136790b instanceof AbstractC21564u.Plan) {
                interfaceC3048aMo12172C.mo12271u(1169760810);
                float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp);
                AbstractC21564u.Plan plan = (AbstractC21564u.Plan) abstractC21564uM136790b;
                if (plan.getShowHalfSheet()) {
                    fM134762p = C42759h.m134762p(fM134762p / 2);
                }
                Modifier modifierMo7508d = c2024l.mo7508d(C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, plan.getShowHalfSheet() ? "Half Sheet Drawer" : "Full Sheet Drawer"), 0.0f, 1, null), fM134762p), companion.m12799b());
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                TripsPlanInput input = plan.getInput();
                interfaceC3048aMo12172C.mo12271u(-999838390);
                z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: db2.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21563t.m63316i(dismissDrawer);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier4;
                C53921c.m168923b(null, input, null, null, null, false, null, null, null, function0, interfaceC3048aMo12172C, 0, 509);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier3 = modifier4;
                if (abstractC21564uM136790b instanceof AbstractC21564u.Creation) {
                    interfaceC3048aMo12172C.mo12271u(1170554658);
                    AbstractC46506w0<TripCreationMetadataInput> abstractC46506w0M63338a = ((AbstractC21564u.Creation) abstractC21564uM136790b).m63338a();
                    interfaceC3048aMo12172C.mo12271u(453405419);
                    z14 = (i16 & 112) == 32;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: db2.q
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C21563t.m63317j(dismissDrawer);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C46591c.m146812b(abstractC46506w0M63338a, null, null, null, null, false, null, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 510);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (abstractC21564uM136790b instanceof AbstractC21564u.a) {
                    interfaceC3048aMo12172C.mo12271u(1170765179);
                    interfaceC3048aMo12172C.mo12262r();
                    dismissDrawer.invoke();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1170837967);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: db2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21563t.m63318k(modifier3, dismissDrawer, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m63316i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m63317j(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m63318k(Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63315h(modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0151  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63319l(md0.ContextInput r14, kotlin.InterfaceC53426d3<? extends androidx.view.AbstractC4126q.a> r15, @org.jetbrains.annotations.NotNull final db2.AbstractC21564u r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: db2.C21563t.m63319l(md0.u40, n0.d3, db2.u, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m63320m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m63321n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m63322o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m63323p(ContextInput contextInput, InterfaceC53426d3 interfaceC53426d3, AbstractC21564u abstractC21564u, Function0 function0, Function1 function1, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63319l(contextInput, interfaceC53426d3, abstractC21564u, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m63324q(Modifier modifier, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1388494649);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1388494649, i16, -1, "com.eg.shareduicomponents.legacy.trips.TripsDrawerView (TripsDrawer.kt:86)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-709529293);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Boolean value = ((C43389d) interfaceC3048aMo12172C.mo12231e(C43391f.m136796c())).m136791c().getValue();
            boolean zBooleanValue = value.booleanValue();
            interfaceC3048aMo12172C.mo12271u(-709524094);
            boolean zMo12274v = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12274v(zBooleanValue);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new b(zBooleanValue, function02, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-709519316);
            if (m63326s(interfaceC53449i1)) {
                C3632f c3632f = new C3632f(false, true, false, 1, (DefaultConstructorMarker) null);
                interfaceC3048aMo12172C.mo12271u(-709511912);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: db2.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21563t.m63325r(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                AndroidDialog_androidKt.m15483a((Function0) objMo12199O3, c3632f, C76975c.m241308e(296791055, true, new c(function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 432, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: db2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21563t.m63328u(modifier3, function0, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m63325r(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m63326s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m63327t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final Unit m63328u(Modifier modifier, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m63324q(modifier, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
