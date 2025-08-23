package bj2;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;

/* compiled from: ProfileCompletenessBottomSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bj2.a */
/* loaded from: classes2.dex */
public final class C6623a {

    /* renamed from: a */
    @NotNull
    public static final C6623a f34784a = new C6623a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f34785b = C76975c.m241306c(1946492752, false, a.f34786d);

    /* compiled from: ProfileCompletenessBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bj2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f34786d = new a();

        /* compiled from: ProfileCompletenessBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.onboardingprofilecompleteness.ComposableSingletons$ProfileCompletenessBottomSheetKt$lambda-1$1$1$1", m123675f = "ProfileCompletenessBottomSheet.kt", m123676l = {187}, m123677m = "invokeSuspend")
        /* renamed from: bj2.a$a$a, reason: collision with other inner class name */
        public static final class C89326a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f34787d;

            /* renamed from: e */
            public /* synthetic */ Object f34788e;

            public C89326a(Continuation<? super C89326a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89326a c89326a = new C89326a(continuation);
                c89326a.f34788e = obj;
                return c89326a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f34787d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f34788e;
                    this.f34787d = 1;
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
                return ((C89326a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* renamed from: a */
        public final void m28761a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1946492752, i14, -1, "com.eg.shareduicomponents.onboardingprofilecompleteness.ComposableSingletons$ProfileCompletenessBottomSheetKt.lambda-1.<anonymous> (ProfileCompletenessBottomSheet.kt:182)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(-151370976);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89326a(null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            BoxKt.m7200a(C45869m0.m144485d(modifierM7571f, unit, (Function2) objMo12199O), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m28761a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m28760a() {
        return f34785b;
    }
}
