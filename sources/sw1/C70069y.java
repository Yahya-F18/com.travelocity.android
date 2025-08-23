package sw1;

import android.content.res.Resources;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import sw1.AbstractC70070z;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SettingsBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lsw1/a0;", "viewModel", "Lkotlin/Function0;", "", "onRefresh", "k", "(Lsw1/a0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/f2;", "modalBottomSheetState", PhoneLaunchActivity.TAG, "(Lsw1/a0;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lsw1/z;", "state", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw1.y */
/* loaded from: classes18.dex */
public final class C70069y {

    /* compiled from: SettingsBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetKt$SettingsBottomSheet$1$1", m123675f = "SettingsBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sw1.y$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280551d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f280552e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f280553f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f280554g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<AbstractC70070z> f280555h;

        /* compiled from: SettingsBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sw1.y$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90141a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f280556a;

            static {
                int[] iArr = new int[EnumC70063s.values().length];
                try {
                    iArr[EnumC70063s.f280536f.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC70063s.f280534d.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC70063s.f280535e.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f280556a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, InterfaceC53426d3<? extends AbstractC70070z> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f280552e = function0;
            this.f280553f = function02;
            this.f280554g = function03;
            this.f280555h = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f280552e, this.f280553f, this.f280554g, this.f280555h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f280551d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int i14 = C90141a.f280556a[C70069y.m218649j(this.f280555h).getAction().ordinal()];
            if (i14 == 1) {
                this.f280552e.invoke();
            } else if (i14 == 2) {
                this.f280553f.invoke();
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f280553f.invoke();
                this.f280554g.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetKt$SettingsBottomSheet$hideBottomSheet$1$1$1", m123675f = "SettingsBottomSheet.kt", m123676l = {74}, m123677m = "invokeSuspend")
    /* renamed from: sw1.y$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280557d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f280558e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f280558e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f280558e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f280557d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f280558e;
                this.f280557d = 1;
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetKt$SettingsBottomSheet$showBottomSheet$1$1$1", m123675f = "SettingsBottomSheet.kt", m123676l = {78}, m123677m = "invokeSuspend")
    /* renamed from: sw1.y$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280559d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f280560e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f280560e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f280560e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f280559d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f280560e;
                this.f280559d = 1;
                if (c2738f2.m10814n(this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetKt$SettingsBottomSheetDialog$1$1", m123675f = "SettingsBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sw1.y$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280561d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f280562e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC70044a0 f280563f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, InterfaceC70044a0 interfaceC70044a0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f280562e = c2738f2;
            this.f280563f = interfaceC70044a0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f280562e, this.f280563f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f280561d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f280562e.m10812l()) {
                this.f280563f.mo207413J();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetKt$SettingsBottomSheetDialog$2$1", m123675f = "SettingsBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sw1.y$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280564d;

        /* renamed from: e */
        public final /* synthetic */ boolean f280565e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f280566f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC70044a0 f280567g;

        /* renamed from: h */
        public final /* synthetic */ C2738f2 f280568h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f280569i;

        /* compiled from: SettingsBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sw1.y$e$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC70044a0 f280570d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f280571e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f280572f;

            public a(InterfaceC70044a0 interfaceC70044a0, C2738f2 c2738f2, Function0<Unit> function0) {
                this.f280570d = interfaceC70044a0;
                this.f280571e = c2738f2;
                this.f280572f = function0;
            }

            /* renamed from: a */
            public final void m218655a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(800059041, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (SettingsBottomSheet.kt:47)");
                }
                C70069y.m218645f(this.f280570d, this.f280571e, this.f280572f, interfaceC3048a, C2738f2.f14586e << 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m218655a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, C20475j c20475j, InterfaceC70044a0 interfaceC70044a0, C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f280565e = z14;
            this.f280566f = c20475j;
            this.f280567g = interfaceC70044a0;
            this.f280568h = c2738f2;
            this.f280569i = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f280565e, this.f280566f, this.f280567g, this.f280568h, this.f280569i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f280564d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f280565e) {
                C20475j.m59705i(this.f280566f, new BottomSheetDialogData(null, C76975c.m241306c(800059041, true, new a(this.f280567g, this.f280568h, this.f280569i)), 0, 5, null), false, false, 4, null);
            } else {
                this.f280566f.m59708g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m218645f(@NotNull final InterfaceC70044a0 viewModel, @NotNull final C2738f2 modalBottomSheetState, @NotNull final Function0<Unit> onRefresh, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Object aVar;
        InterfaceC53426d3 interfaceC53426d3;
        int i16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1818023897);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRefresh) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1818023897, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheet (SettingsBottomSheet.kt:68)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.mo207415d1(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(72966636);
            int i17 = i15 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i17 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState)));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sw1.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70069y.m218646g(coroutineScope, modalBottomSheetState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(72969868);
            boolean zMo12203Q2 = (i17 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: sw1.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70069y.m218647h(coroutineScope, modalBottomSheetState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            EnumC70063s action = m218649j(interfaceC53426d3M242495c).getAction();
            interfaceC3048aMo12172C.mo12271u(72973254);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12268t(function02) | interfaceC3048aMo12172C.mo12268t(function0) | ((i15 & 896) == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                interfaceC53426d3 = interfaceC53426d3M242495c;
                i16 = i15;
                aVar = new a(function02, function0, onRefresh, interfaceC53426d3, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                aVar = objMo12199O4;
                interfaceC53426d3 = interfaceC53426d3M242495c;
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(action, (Function2) aVar, interfaceC3048aMo12172C, 0);
            AbstractC70070z abstractC70070zM218649j = m218649j(interfaceC53426d3);
            if (abstractC70070zM218649j instanceof AbstractC70070z.DeleteMobileNumberBottomSheetState) {
                AbstractC70070z abstractC70070zM218649j2 = m218649j(interfaceC53426d3);
                Intrinsics.m123813h(abstractC70070zM218649j2, "null cannot be cast to non-null type com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetState.DeleteMobileNumberBottomSheetState");
                int i18 = i16 << 3;
                C70060p.m218600s((AbstractC70070z.DeleteMobileNumberBottomSheetState) abstractC70070zM218649j2, viewModel, modalBottomSheetState, interfaceC3048aMo12172C, (i18 & 896) | (i18 & 112) | (C2738f2.f14586e << 6));
            } else if (!(abstractC70070zM218649j instanceof AbstractC70070z.b)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70069y.m218648i(viewModel, modalBottomSheetState, onRefresh, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m218646g(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m218647h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new c(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m218648i(InterfaceC70044a0 interfaceC70044a0, C2738f2 c2738f2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m218645f(interfaceC70044a0, c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final AbstractC70070z m218649j(InterfaceC53426d3<? extends AbstractC70070z> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: k */
    public static final void m218650k(@NotNull final InterfaceC70044a0 viewModel, @NotNull final Function0<Unit> onRefresh, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(488457011);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRefresh) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(488457011, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.bottomsheet.SettingsBottomSheetDialog (SettingsBottomSheet.kt:21)");
            }
            interfaceC3048aMo12172C.mo12271u(958940873);
            interfaceC3048aMo12172C.mo12271u(958939645);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C20475j();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C20475j c20475j = (C20475j) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.mo207415d1(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Hidden;
            boolean skipHalfExpanded = m218651l(interfaceC53426d3M242495c).getSkipHalfExpanded();
            interfaceC3048aMo12172C.mo12271u(958950026);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sw1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C70069y.m218652m(interfaceC53426d3M242495c, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O2, skipHalfExpanded, interfaceC3048aMo12172C, 6, 2);
            Boolean boolValueOf = Boolean.valueOf(c2738f2M10779j.m10812l());
            interfaceC3048aMo12172C.mo12271u(958953638);
            int i16 = i15 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel)));
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new d(c2738f2M10779j, viewModel, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            boolean z14 = !Intrinsics.m123810e(m218651l(interfaceC53426d3M242495c), AbstractC70070z.b.f280579a);
            Boolean boolValueOf2 = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(958961057);
            boolean zMo12274v = (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel))) | interfaceC3048aMo12172C.mo12274v(z14) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | ((i15 & 112) == 32);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O4 == companion.m12453a()) {
                Object eVar = new e(z14, c20475j, viewModel, c2738f2M10779j, onRefresh, null);
                interfaceC3048aMo12172C.mo12187I(eVar);
                objMo12199O4 = eVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf2, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70069y.m218653n(viewModel, onRefresh, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final AbstractC70070z m218651l(InterfaceC53426d3<? extends AbstractC70070z> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: m */
    public static final boolean m218652m(InterfaceC53426d3 interfaceC53426d3, EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !m218651l(interfaceC53426d3).getIsInteractionBlocked();
    }

    /* renamed from: n */
    public static final Unit m218653n(InterfaceC70044a0 interfaceC70044a0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218650k(interfaceC70044a0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
