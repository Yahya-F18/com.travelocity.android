package bj2;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bj2.C6644u;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p421m1.InterfaceC45853e0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileCompletenessBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a[\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001ai\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001aU\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0011\u0010\f\u001aA\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lbj2/a0;", "data", "", "sheetEnabledState", "Lkotlin/Function0;", "", "onPrimaryClick", "onDismissClick", "onMaybeLaterClick", "", "errorMessage", "x", "(Lbj2/a0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "onOverlayVisibilityChange", "s", "(Lbj2/a0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "I", "C", "(Lbj2/a0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bj2.u */
/* loaded from: classes2.dex */
public final class C6644u {

    /* compiled from: ProfileCompletenessBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.onboardingprofilecompleteness.ProfileCompletenessBottomSheetKt$PhoneLayout$2$1$1", m123675f = "ProfileCompletenessBottomSheet.kt", m123676l = {112}, m123677m = "invokeSuspend")
    /* renamed from: bj2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f34845d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f34846e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34846e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34846e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f34845d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f34846e;
                this.f34845d = 1;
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

    /* compiled from: ProfileCompletenessBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bj2.u$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProfileCompletenessData f34847d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f34848e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f34849f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f34850g;

        /* renamed from: h */
        public final /* synthetic */ C2738f2 f34851h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f34852i;

        /* renamed from: j */
        public final /* synthetic */ String f34853j;

        /* compiled from: ProfileCompletenessBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.onboardingprofilecompleteness.ProfileCompletenessBottomSheetKt$PhoneLayout$3$2$1$1", m123675f = "ProfileCompletenessBottomSheet.kt", m123676l = {123}, m123677m = "invokeSuspend")
        /* renamed from: bj2.u$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f34854d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f34855e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f34855e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f34855e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f34854d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f34855e;
                    this.f34854d = 1;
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

        /* JADX WARN: Multi-variable type inference failed */
        public b(ProfileCompletenessData profileCompletenessData, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0<Unit> function02, String str) {
            this.f34847d = profileCompletenessData;
            this.f34848e = function0;
            this.f34849f = function1;
            this.f34850g = interfaceC84103o0;
            this.f34851h = c2738f2;
            this.f34852i = function02;
            this.f34853j = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m28811i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m28812k(Function1 function1, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
            function1.invoke(Boolean.FALSE);
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m28813h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1728480883, i14, -1, "com.eg.shareduicomponents.onboardingprofilecompleteness.PhoneLayout.<anonymous> (ProfileCompletenessBottomSheet.kt:115)");
            }
            ProfileCompletenessData profileCompletenessData = this.f34847d;
            interfaceC3048a.mo12271u(813339647);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f34848e);
            final Function0<Unit> function0 = this.f34848e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bj2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6644u.b.m28811i(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(813342137);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f34849f) | interfaceC3048a.mo12203Q(this.f34850g) | interfaceC3048a.mo12203Q(this.f34851h) | interfaceC3048a.mo12268t(this.f34852i);
            final Function1<Boolean, Unit> function1 = this.f34849f;
            final InterfaceC84103o0 interfaceC84103o0 = this.f34850g;
            final Function0<Unit> function03 = this.f34852i;
            final C2738f2 c2738f2 = this.f34851h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: bj2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6644u.b.m28812k(function1, interfaceC84103o0, function03, c2738f2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C6644u.m28769C(profileCompletenessData, function02, (Function0) objMo12199O2, this.f34853j, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m28813h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProfileCompletenessBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.onboardingprofilecompleteness.ProfileCompletenessBottomSheetKt$PhoneLayout$4$1", m123675f = "ProfileCompletenessBottomSheet.kt", m123676l = {139}, m123677m = "invokeSuspend")
    /* renamed from: bj2.u$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f34856d;

        /* renamed from: e */
        public /* synthetic */ Object f34857e;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.f34857e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f34856d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f34857e;
                this.f34856d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, null, this, 15, null) == objM68194g) {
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
            return ((c) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProfileCompletenessBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bj2.u$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProfileCompletenessData f34858d;

        /* renamed from: e */
        public final /* synthetic */ boolean f34859e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f34860f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f34861g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f34862h;

        /* renamed from: i */
        public final /* synthetic */ String f34863i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f34864j;

        public d(ProfileCompletenessData profileCompletenessData, boolean z14, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f34858d = profileCompletenessData;
            this.f34859e = z14;
            this.f34860f = function0;
            this.f34861g = function02;
            this.f34862h = function03;
            this.f34863i = str;
            this.f34864j = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m28815h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m28816g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2027981995, i14, -1, "com.eg.shareduicomponents.onboardingprofilecompleteness.ProfileCompletenessBottomSheet.<anonymous> (ProfileCompletenessBottomSheet.kt:60)");
            }
            ProfileCompletenessData profileCompletenessData = this.f34858d;
            boolean z14 = this.f34859e;
            Function0<Unit> function0 = this.f34860f;
            Function0<Unit> function02 = this.f34861g;
            Function0<Unit> function03 = this.f34862h;
            String str = this.f34863i;
            interfaceC3048a.mo12271u(-426002440);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f34864j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: bj2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6644u.d.m28815h(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C6644u.m28801s(profileCompletenessData, z14, function0, function02, function03, str, (Function1) objMo12199O, interfaceC3048a, 1572864, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m28816g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProfileCompletenessBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bj2.u$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProfileCompletenessData f34865d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f34866e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f34867f;

        /* renamed from: g */
        public final /* synthetic */ String f34868g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f34869h;

        public e(ProfileCompletenessData profileCompletenessData, Function0<Unit> function0, Function0<Unit> function02, String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f34865d = profileCompletenessData;
            this.f34866e = function0;
            this.f34867f = function02;
            this.f34868g = str;
            this.f34869h = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m28819i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m28820k(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m28821h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1023893204, i14, -1, "com.eg.shareduicomponents.onboardingprofilecompleteness.TabletLayout.<anonymous> (ProfileCompletenessBottomSheet.kt:164)");
            }
            ProfileCompletenessData profileCompletenessData = this.f34865d;
            interfaceC3048a.mo12271u(154478195);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f34866e);
            final Function0<Unit> function0 = this.f34866e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bj2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6644u.e.m28819i(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(154479635);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f34867f);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f34869h;
            final Function0<Unit> function03 = this.f34867f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: bj2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6644u.e.m28820k(interfaceC53449i1, function03);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C6644u.m28769C(profileCompletenessData, function02, (Function0) objMo12199O2, this.f34868g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m28821h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m28767A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m28768B(ProfileCompletenessData profileCompletenessData, boolean z14, Function0 function0, Function0 function02, Function0 function03, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28806x(profileCompletenessData, z14, function0, function02, function03, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0274  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28769C(final bj2.ProfileCompletenessData r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, final java.lang.String r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bj2.C6644u.m28769C(bj2.a0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m28770D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m28771E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m28772F(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m28773G(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m28774H(ProfileCompletenessData profileCompletenessData, Function0 function0, Function0 function02, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28769C(profileCompletenessData, function0, function02, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0120  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28775I(final bj2.ProfileCompletenessData r27, final boolean r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, final kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, final java.lang.String r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bj2.C6644u.m28775I(bj2.a0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m28776J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m28777K(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m28778L(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m28779M() {
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m28780N(ProfileCompletenessData profileCompletenessData, boolean z14, Function0 function0, Function0 function02, Function0 function03, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28775I(profileCompletenessData, z14, function0, function02, function03, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013f  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28801s(final bj2.ProfileCompletenessData r32, final boolean r33, final kotlin.jvm.functions.Function0<kotlin.Unit> r34, final kotlin.jvm.functions.Function0<kotlin.Unit> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, final java.lang.String r37, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bj2.C6644u.m28801s(bj2.a0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final boolean m28802t(Function1 function1, Function0 function0, EnumC2743g2 newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != EnumC2743g2.Hidden) {
            return true;
        }
        function1.invoke(Boolean.FALSE);
        function0.invoke();
        return true;
    }

    /* renamed from: u */
    public static final Unit m28803u(Function1 function1, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
        function1.invoke(Boolean.FALSE);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m28804v(ProfileCompletenessData profileCompletenessData, boolean z14, Function0 function0, Function0 function02, Function0 function03, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28801s(profileCompletenessData, z14, function0, function02, function03, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m28805w() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013c  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28806x(@org.jetbrains.annotations.NotNull final bj2.ProfileCompletenessData r16, final boolean r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bj2.C6644u.m28806x(bj2.a0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m28807y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m28808z() {
        return Unit.f159932a;
    }
}
