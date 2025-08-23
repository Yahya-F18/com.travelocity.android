package i52;

import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import e52.C24071j0;
import i52.C33682e;
import kotlin.C20464f0;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.C81225c;
import p760y0.SnapshotStateMap;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DialogBase.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a]\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "dialogId", "Ly0/x;", "", "dialogState", "dialogTitle", "Lkotlin/Function0;", "", "onOpen", "onDismiss", "dialogContent", "d", "(Ljava/lang/String;Ly0/x;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i52.e */
/* loaded from: classes19.dex */
public final class C33682e {

    /* compiled from: DialogBase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.DialogBaseKt$DialogBase$1$1", m123675f = "DialogBase.kt", m123676l = {40}, m123677m = "invokeSuspend")
    /* renamed from: i52.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127112d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127113e;

        /* renamed from: f */
        public final /* synthetic */ String f127114f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f127115g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127116h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f127117i;

        /* compiled from: DialogBase.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: i52.e$a$a, reason: collision with other inner class name */
        public static final class C89786a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f127118d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f127119e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f127120f;

            public C89786a(Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function02) {
                this.f127118d = function0;
                this.f127119e = interfaceC53449i1;
                this.f127120f = function02;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                if (Intrinsics.m123810e(bool, Boxing.m123669a(false))) {
                    this.f127118d.invoke();
                    this.f127119e.setValue(Boxing.m123669a(false));
                } else {
                    this.f127120f.invoke();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function02, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f127113e = snapshotStateMap;
            this.f127114f = str;
            this.f127115g = function0;
            this.f127116h = interfaceC53449i1;
            this.f127117i = function02;
        }

        /* renamed from: n */
        public static final Boolean m99921n(SnapshotStateMap snapshotStateMap, String str) {
            return (Boolean) snapshotStateMap.get(str);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f127113e, this.f127114f, this.f127115g, this.f127116h, this.f127117i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f127112d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final SnapshotStateMap<String, Boolean> snapshotStateMap = this.f127113e;
                final String str = this.f127114f;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: i52.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33682e.a.m99921n(snapshotStateMap, str);
                    }
                }));
                C89786a c89786a = new C89786a(this.f127115g, this.f127116h, this.f127117i);
                this.f127112d = 1;
                if (interfaceC5604iM25707t.collect(c89786a, this) == objM68194g) {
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

    /* compiled from: DialogBase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.DialogBaseKt$DialogBase$2$1", m123675f = "DialogBase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i52.e$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127121d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127122e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f127122e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f127122e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f127121d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f127122e.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DialogBase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i52.e$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127123d;

        /* renamed from: e */
        public final /* synthetic */ String f127124e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f127125f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127126g;

        /* renamed from: h */
        public final /* synthetic */ String f127127h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f127128i;

        /* compiled from: DialogBase.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: i52.e$c$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f127129d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f127130e;

            /* renamed from: f */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f127131f;

            /* renamed from: g */
            public final /* synthetic */ String f127132g;

            /* renamed from: h */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f127133h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f127134i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f127129d = str;
                this.f127130e = interfaceC84103o0;
                this.f127131f = snapshotStateMap;
                this.f127132g = str2;
                this.f127133h = function2;
                this.f127134i = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m99925h(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
                C33682e.m99918h(interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m99926g(InterfaceC1813g FullScreenDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(FullScreenDialogAnimation, "$this$FullScreenDialogAnimation");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-182785259, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.DialogBase.<anonymous>.<anonymous> (DialogBase.kt:64)");
                }
                String str = this.f127129d;
                interfaceC3048a.mo12271u(-676704341);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f127130e) | interfaceC3048a.mo12268t(this.f127131f) | interfaceC3048a.mo12268t(this.f127132g);
                final InterfaceC84103o0 interfaceC84103o0 = this.f127130e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f127134i;
                final SnapshotStateMap<String, Boolean> snapshotStateMap = this.f127131f;
                final String str2 = this.f127132g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: i52.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33682e.c.a.m99925h(interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C20464f0.m59693i(new FullScreenDialogData(str, null, null, null, null, (Function0) objMo12199O, this.f127133h, 0, null, 414, null), interfaceC3048a, FullScreenDialogData.f70451j);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m99926g(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, String str, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f127123d = interfaceC53449i1;
            this.f127124e = str;
            this.f127125f = interfaceC84103o0;
            this.f127126g = snapshotStateMap;
            this.f127127h = str2;
            this.f127128i = function2;
        }

        /* renamed from: a */
        public final void m99923a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(63011001, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.DialogBase.<anonymous> (DialogBase.kt:61)");
            }
            C24071j0.m70910C(this.f127123d.getValue().booleanValue(), C76975c.m241308e(-182785259, true, new a(this.f127124e, this.f127125f, this.f127126g, this.f127127h, this.f127128i, this.f127123d), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m99923a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DialogBase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.DialogBaseKt$DialogBase$onDismissDialog$1", m123675f = "DialogBase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i52.e$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127135d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127136e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127137f;

        /* renamed from: g */
        public final /* synthetic */ String f127138g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f127136e = interfaceC53449i1;
            this.f127137f = snapshotStateMap;
            this.f127138g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f127136e, this.f127137f, this.f127138g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f127135d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f127136e.setValue(Boxing.m123669a(false));
            this.f127137f.put(this.f127138g, Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m99914d(@NotNull final String dialogId, @NotNull final SnapshotStateMap<String, Boolean> snapshotStateMap, @NotNull final String dialogTitle, @NotNull final Function0<Unit> onOpen, @NotNull final Function0<Unit> onDismiss, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> dialogContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object aVar;
        int i16;
        final InterfaceC53449i1 interfaceC53449i1;
        int i17;
        final String str;
        final SnapshotStateMap<String, Boolean> dialogState = snapshotStateMap;
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(501180075);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dialogId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogTitle) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onOpen) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(501180075, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.DialogBase (DialogBase.kt:26)");
            }
            Object[] objArr = {dialogState.get(dialogId)};
            interfaceC3048aMo12172C.mo12271u(2067594437);
            int i18 = i15 & 112;
            int i19 = i15 & 14;
            boolean z14 = (i18 == 32) | (i19 == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i52.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C33682e.m99915e(dialogState, dialogId));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean zBooleanValue = ((Boolean) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 6)).booleanValue();
            interfaceC3048aMo12172C.mo12271u(2067596326);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(2067604651);
            boolean z15 = ((i15 & 57344) == 16384) | (i18 == 32) | (i19 == 4) | ((i15 & 7168) == 2048);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O4 == companion.m12453a()) {
                i16 = i19;
                interfaceC53449i1 = interfaceC53449i12;
                i17 = 0;
                aVar = new a(dialogState, dialogId, onDismiss, interfaceC53449i1, onOpen, null);
                dialogState = dialogState;
                str = dialogId;
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                aVar = objMo12199O4;
                i16 = i19;
                interfaceC53449i1 = interfaceC53449i12;
                i17 = 0;
                str = dialogId;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) aVar, interfaceC3048aMo12172C, 6);
            if (zBooleanValue) {
                Boolean bool2 = dialogState.get(str);
                interfaceC3048aMo12172C.mo12271u(2067617303);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new b(interfaceC53449i1, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool2, (Function2) objMo12199O5, interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12271u(2067620469);
                int i24 = (interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 1 : 0) | (i18 == 32 ? 1 : i17);
                if (i16 == 4) {
                    i17 = 1;
                }
                int i25 = i24 | i17;
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (i25 != 0 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: i52.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33682e.m99916f(coroutineScope, interfaceC53449i1, dialogState, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                AndroidDialog_androidKt.m15483a((Function0) objMo12199O6, new C3632f(true, false, false, 2, (DefaultConstructorMarker) null), C76975c.m241308e(63011001, true, new c(interfaceC53449i1, dialogTitle, coroutineScope, dialogState, str, dialogContent), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 432, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i52.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33682e.m99917g(dialogId, snapshotStateMap, dialogTitle, onOpen, onDismiss, dialogContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m99915e(SnapshotStateMap snapshotStateMap, String str) {
        return Intrinsics.m123810e(snapshotStateMap.get(str), Boolean.TRUE);
    }

    /* renamed from: f */
    public static final Unit m99916f(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
        m99918h(interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m99917g(String str, SnapshotStateMap snapshotStateMap, String str2, Function0 function0, Function0 function02, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m99914d(str, snapshotStateMap, str2, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m99918h(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(interfaceC53449i1, snapshotStateMap, str, null), 3, null);
    }
}
