package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2383g0;
import androidx.compose.foundation.text.C2649x0;
import androidx.compose.foundation.text.C2652z;
import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p307i2.EnumC33518i;
import p396l2.C42769r;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: TextFieldSelectionManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"", "isStartHandle", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Landroidx/compose/foundation/text/selection/q0;", "manager", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLi2/i;Landroidx/compose/foundation/text/selection/q0;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/selection/q0;Z)Z", "Ll2/r;", "magnifierSize", "Ld1/g;", "b", "(Landroidx/compose/foundation/text/selection/q0;J)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.r0 */
/* loaded from: classes.dex */
public final class C2627r0 {

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "<anonymous>", "()Ld1/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.r0$a */
    public static final class a implements InterfaceC2618n {

        /* renamed from: d */
        public final /* synthetic */ C2625q0 f13542d;

        /* renamed from: e */
        public final /* synthetic */ boolean f13543e;

        public a(C2625q0 c2625q0, boolean z14) {
            this.f13542d = c2625q0;
            this.f13543e = z14;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2618n
        /* renamed from: a */
        public final long mo8796a() {
            return this.f13542d.m10261G(this.f13543e);
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1", m123675f = "TextFieldSelectionManager.kt", m123676l = {1012}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.r0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13544d;

        /* renamed from: e */
        public /* synthetic */ Object f13545e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2395i0 f13546f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2395i0 interfaceC2395i0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13546f = interfaceC2395i0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f13546f, continuation);
            bVar.f13545e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13544d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f13545e;
                InterfaceC2395i0 interfaceC2395i0 = this.f13546f;
                this.f13544d = 1;
                if (C2652z.m10471c(interfaceC45853e0, interfaceC2395i0, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.r0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f13547d;

        /* renamed from: e */
        public final /* synthetic */ EnumC33518i f13548e;

        /* renamed from: f */
        public final /* synthetic */ C2625q0 f13549f;

        /* renamed from: g */
        public final /* synthetic */ int f13550g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, EnumC33518i enumC33518i, C2625q0 c2625q0, int i14) {
            super(2);
            this.f13547d = z14;
            this.f13548e = enumC33518i;
            this.f13549f = c2625q0;
            this.f13550g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2627r0.m10308a(this.f13547d, this.f13548e, this.f13549f, interfaceC3048a, C53512x1.m167679a(this.f13550g | 1));
        }
    }

    /* compiled from: TextFieldSelectionManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.r0$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13551a;

        static {
            int[] iArr = new int[EnumC2569k.values().length];
            try {
                iArr[EnumC2569k.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2569k.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2569k.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13551a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m10308a(boolean z14, @NotNull EnumC33518i enumC33518i, @NotNull C2625q0 c2625q0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        boolean z15;
        EnumC33518i enumC33518i2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1344558920);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC33518i) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c2625q0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            enumC33518i2 = enumC33518i;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1344558920, i15, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1000)");
            }
            int i16 = i15 & 14;
            boolean zMo12268t = (i16 == 4) | interfaceC3048aMo12172C.mo12268t(c2625q0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = c2625q0.m10271Q(z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC2395i0 interfaceC2395i0 = (InterfaceC2395i0) objMo12199O;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2625q0) | (i16 == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c2625q0, z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC2618n interfaceC2618n = (InterfaceC2618n) objMo12199O2;
            boolean zM257766m = C81433t0.m257766m(c2625q0.m10269O().getSelection());
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC2395i0);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new b(interfaceC2395i0, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            z15 = z14;
            enumC33518i2 = enumC33518i;
            C2592a.m9922b(interfaceC2618n, z15, enumC33518i2, zM257766m, 0L, C45869m0.m144485d(companion, interfaceC2395i0, (Function2) objMo12199O3), interfaceC3048aMo12172C, (i15 << 3) & 1008, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(z15, enumC33518i2, c2625q0, i14));
        }
    }

    /* renamed from: b */
    public static final long m10309b(@NotNull C2625q0 c2625q0, long j14) {
        int iM257767n;
        C2649x0 c2649x0M8825j;
        C2383g0 textDelegate;
        C81400d text;
        C21061g c21061gM10255A = c2625q0.m10255A();
        if (c21061gM10255A == null) {
            return C21061g.INSTANCE.m61907b();
        }
        long packedValue = c21061gM10255A.getPackedValue();
        C81400d c81400dM10268N = c2625q0.m10268N();
        if (c81400dM10268N == null || c81400dM10268N.length() == 0) {
            return C21061g.INSTANCE.m61907b();
        }
        EnumC2569k enumC2569kM10257C = c2625q0.m10257C();
        int i14 = enumC2569kM10257C == null ? -1 : d.f13551a[enumC2569kM10257C.ordinal()];
        if (i14 == -1) {
            return C21061g.INSTANCE.m61907b();
        }
        if (i14 == 1 || i14 == 2) {
            iM257767n = C81433t0.m257767n(c2625q0.m10269O().getSelection());
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iM257767n = C81433t0.m257762i(c2625q0.m10269O().getSelection());
        }
        LegacyTextFieldState state = c2625q0.getState();
        if (state == null || (c2649x0M8825j = state.m8825j()) == null) {
            return C21061g.INSTANCE.m61907b();
        }
        LegacyTextFieldState state2 = c2625q0.getState();
        if (state2 == null || (textDelegate = state2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return C21061g.INSTANCE.m61907b();
        }
        int iM123979q = C41123b.m123979q(c2625q0.getOffsetMapping().mo9798b(iM257767n), 0, text.length());
        float fM61896m = C21061g.m61896m(c2649x0M8825j.m10456j(packedValue));
        TextLayoutResult value = c2649x0M8825j.getValue();
        int iM257705q = value.m257705q(iM123979q);
        float fM257707s = value.m257707s(iM257705q);
        float fM257708t = value.m257708t(iM257705q);
        float fM123978p = C41123b.m123978p(fM61896m, Math.min(fM257707s, fM257708t), Math.max(fM257707s, fM257708t));
        if (!C42769r.m134844e(j14, C42769r.INSTANCE.m134850a()) && Math.abs(fM61896m - fM123978p) > C42769r.m134846g(j14) / 2) {
            return C21061g.INSTANCE.m61907b();
        }
        float fM257710v = value.m257710v(iM257705q);
        return C21062h.m61909a(fM123978p, ((value.m257702m(iM257705q) - fM257710v) / 2) + fM257710v);
    }

    /* renamed from: c */
    public static final boolean m10310c(@NotNull C2625q0 c2625q0, boolean z14) {
        InterfaceC3348w interfaceC3348wM8824i;
        C21063i c21063iM10135i;
        LegacyTextFieldState state = c2625q0.getState();
        if (state == null || (interfaceC3348wM8824i = state.m8824i()) == null || (c21063iM10135i = C2609i0.m10135i(interfaceC3348wM8824i)) == null) {
            return false;
        }
        return C2609i0.m10130d(c21063iM10135i, c2625q0.m10261G(z14));
    }
}
