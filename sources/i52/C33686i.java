package i52;

import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import e52.C24071j0;
import ge.EgdsPlainText;
import i52.C33686i;
import kotlin.C20464f0;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p415lq.FlightsDetailEGDSDialogToolbar;
import p415lq.FlightsDetailEGDSFullScreenDialog;
import p415lq.FlightsDetailsAndFaresDialog;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsDetailsAndFaresDialog.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Llq/p4;", "data", "Ly0/x;", "", "", "dialogState", "useDynamicDialogId", "Lkotlin/Function0;", "", "dialogContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llq/p4;Ly0/x;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i52.i */
/* loaded from: classes19.dex */
public final class C33686i {

    /* compiled from: FlightsDetailsAndFaresDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.FlightsDetailsAndFaresDialogKt$FlightsDetailsAndFaresDialog$1$1", m123675f = "FlightsDetailsAndFaresDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i52.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127155d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127156e;

        /* renamed from: f */
        public final /* synthetic */ String f127157f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127158g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f127159h;

        /* renamed from: i */
        public final /* synthetic */ FlightsDetailsAndFaresDialog f127160i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f127156e = snapshotStateMap;
            this.f127157f = str;
            this.f127158g = interfaceC53449i1;
            this.f127159h = interfaceC74590v;
            this.f127160i = flightsDetailsAndFaresDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f127156e, this.f127157f, this.f127158g, this.f127159h, this.f127160i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f127155d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (Intrinsics.m123810e(this.f127156e.get(this.f127157f), Boxing.m123669a(true))) {
                this.f127158g.setValue(Boxing.m123669a(true));
                InterfaceC74590v interfaceC74590v = this.f127159h;
                FlightsDetailsAndFaresDialog.DisplayAnalytics displayAnalytics = this.f127160i.getDisplayAnalytics();
                C68042r.m213549l(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDetailsAndFaresDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i52.i$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127161d;

        /* renamed from: e */
        public final /* synthetic */ FlightsDetailsAndFaresDialog f127162e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f127163f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f127164g;

        /* renamed from: h */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127165h;

        /* renamed from: i */
        public final /* synthetic */ String f127166i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f127167j;

        /* compiled from: FlightsDetailsAndFaresDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: i52.i$b$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsDetailsAndFaresDialog f127168d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f127169e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f127170f;

            /* renamed from: g */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f127171g;

            /* renamed from: h */
            public final /* synthetic */ String f127172h;

            /* renamed from: i */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f127173i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f127174j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f127168d = flightsDetailsAndFaresDialog;
                this.f127169e = interfaceC74590v;
                this.f127170f = interfaceC84103o0;
                this.f127171g = snapshotStateMap;
                this.f127172h = str;
                this.f127173i = function2;
                this.f127174j = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m99936h(InterfaceC74590v interfaceC74590v, FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
                C33686i.m99932f(interfaceC74590v, flightsDetailsAndFaresDialog, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m99937g(InterfaceC1813g FullScreenDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                FlightsDetailEGDSFullScreenDialog.Toolbar toolbar;
                FlightsDetailEGDSDialogToolbar flightsDetailEGDSDialogToolbar;
                FlightsDetailEGDSDialogToolbar.SubTitle subTitle;
                EgdsPlainText egdsPlainText;
                FlightsDetailEGDSFullScreenDialog.Toolbar toolbar2;
                FlightsDetailEGDSDialogToolbar flightsDetailEGDSDialogToolbar2;
                Intrinsics.checkNotNullParameter(FullScreenDialogAnimation, "$this$FullScreenDialogAnimation");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(608432244, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.FlightsDetailsAndFaresDialog.<anonymous>.<anonymous> (FlightsDetailsAndFaresDialog.kt:61)");
                }
                FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog = this.f127168d.getDialog().getOnEGDSDialog().getFlightsDetailEGDSFullScreenDialog();
                String text = null;
                String title = (flightsDetailEGDSFullScreenDialog == null || (toolbar2 = flightsDetailEGDSFullScreenDialog.getToolbar()) == null || (flightsDetailEGDSDialogToolbar2 = toolbar2.getFlightsDetailEGDSDialogToolbar()) == null) ? null : flightsDetailEGDSDialogToolbar2.getTitle();
                if (title == null) {
                    title = "";
                }
                String str = title;
                FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog2 = this.f127168d.getDialog().getOnEGDSDialog().getFlightsDetailEGDSFullScreenDialog();
                if (flightsDetailEGDSFullScreenDialog2 != null && (toolbar = flightsDetailEGDSFullScreenDialog2.getToolbar()) != null && (flightsDetailEGDSDialogToolbar = toolbar.getFlightsDetailEGDSDialogToolbar()) != null && (subTitle = flightsDetailEGDSDialogToolbar.getSubTitle()) != null && (egdsPlainText = subTitle.getEgdsPlainText()) != null) {
                    text = egdsPlainText.getText();
                }
                String str2 = text;
                interfaceC3048a.mo12271u(671201281);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f127169e) | interfaceC3048a.mo12203Q(this.f127168d) | interfaceC3048a.mo12203Q(this.f127170f) | interfaceC3048a.mo12268t(this.f127171g) | interfaceC3048a.mo12268t(this.f127172h);
                final InterfaceC74590v interfaceC74590v = this.f127169e;
                final FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog = this.f127168d;
                final InterfaceC84103o0 interfaceC84103o0 = this.f127170f;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f127174j;
                final SnapshotStateMap<String, Boolean> snapshotStateMap = this.f127171g;
                final String str3 = this.f127172h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: i52.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33686i.b.a.m99936h(interfaceC74590v, flightsDetailsAndFaresDialog, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str3);
                        }
                    };
                    interfaceC3048a.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048a.mo12262r();
                C20464f0.m59693i(new FullScreenDialogData(str, str2, null, null, null, (Function0) objMo12199O, this.f127173i, 0, null, 412, null), interfaceC3048a, FullScreenDialogData.f70451j);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m99937g(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f127161d = interfaceC53449i1;
            this.f127162e = flightsDetailsAndFaresDialog;
            this.f127163f = interfaceC74590v;
            this.f127164g = interfaceC84103o0;
            this.f127165h = snapshotStateMap;
            this.f127166i = str;
            this.f127167j = function2;
        }

        /* renamed from: a */
        public final void m99934a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-742976944, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.FlightsDetailsAndFaresDialog.<anonymous> (FlightsDetailsAndFaresDialog.kt:58)");
            }
            C24071j0.m70910C(this.f127161d.getValue().booleanValue(), C76975c.m241308e(608432244, true, new a(this.f127162e, this.f127163f, this.f127164g, this.f127165h, this.f127166i, this.f127167j, this.f127161d), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m99934a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDetailsAndFaresDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.FlightsDetailsAndFaresDialogKt$FlightsDetailsAndFaresDialog$onDismiss$1", m123675f = "FlightsDetailsAndFaresDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i52.i$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127175d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f127176e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127177f;

        /* renamed from: g */
        public final /* synthetic */ String f127178g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f127176e = interfaceC53449i1;
            this.f127177f = snapshotStateMap;
            this.f127178g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f127176e, this.f127177f, this.f127178g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f127175d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f127176e.setValue(Boxing.m123669a(false));
            this.f127177f.put(this.f127178g, Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m99929c(@org.jetbrains.annotations.NotNull final p415lq.FlightsDetailsAndFaresDialog r19, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r20, java.lang.Boolean r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i52.C33686i.m99929c(lq.p4, y0.x, java.lang.Boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m99930d(InterfaceC74590v interfaceC74590v, FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
        m99932f(interfaceC74590v, flightsDetailsAndFaresDialog, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m99931e(FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, SnapshotStateMap snapshotStateMap, Boolean bool, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99929c(flightsDetailsAndFaresDialog, snapshotStateMap, bool, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m99932f(InterfaceC74590v interfaceC74590v, FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str) {
        FlightsDetailEGDSFullScreenDialog.CloseAnalytics closeAnalytics;
        FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog = flightsDetailsAndFaresDialog.getDialog().getOnEGDSDialog().getFlightsDetailEGDSFullScreenDialog();
        C68042r.m213549l(interfaceC74590v, (flightsDetailEGDSFullScreenDialog == null || (closeAnalytics = flightsDetailEGDSFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        C84086k.m264625d(interfaceC84103o0, null, null, new c(interfaceC53449i1, snapshotStateMap, str, null), 3, null);
    }
}
