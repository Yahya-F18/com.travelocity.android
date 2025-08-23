package rg1;

import android.content.res.Resources;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53473n2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C77494a;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import og1.C57482a;
import org.jetbrains.annotations.NotNull;
import p003a1.EnumC0101j;
import p166d2.C21173r;
import p396l2.C42759h;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p662v4.C77246a;
import pg1.AbstractC60026a;
import sb3.EnumC68191p;
import sb3.IconData;
import sg1.AbstractC68674f;
import sg1.C68669a;
import sg1.C68673e;
import tg1.C72529a;
import tg1.ValidationError;
import vd0.EgdsMaxLengthInputValidation;
import vd0.EgdsTextInputField;
import vd0.Icon;
import vd0.PaymentCardDetailsCVVField;
import vd0.PaymentIconDialog;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87007g;

/* compiled from: SecurePaymentCvvField.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+²\u0006\u000e\u0010&\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Lrg1/c;", "Lpg1/a;", "Lvd0/v;", "data", "", "isPositiveValidationEnabled", "Lkotlin/Function1;", "Lsg1/f;", "", "onInteraction", "<init>", "(Lvd0/v;ZLkotlin/jvm/functions/Function1;)V", "", "errorMessage", "cvvInputValue", "y", "(Ljava/lang/String;Ljava/lang/String;)Z", "Landroidx/compose/ui/Modifier;", "modifier", "", "tnlValueMap", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/util/Map;Landroidx/compose/runtime/a;I)V", "", "Ltg1/b;", "z", "()Ljava/util/List;", "Ll2/d;", "density", "", "x", "(Ll2/d;Landroidx/compose/runtime/a;I)I", "w", "b", "Lvd0/v;", "Z", "d", "Lkotlin/jvm/functions/Function1;", "isFirstInput", "cvvFieldWidth", "focusRequested", "showDialog", "isLargeScreenSize", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rg1.c */
/* loaded from: classes17.dex */
public final class C65409c extends AbstractC60026a {

    /* renamed from: e */
    public static final int f262139e = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PaymentCardDetailsCVVField data;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC68674f, Unit> onInteraction;

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f262143d;

        /* renamed from: e */
        public final /* synthetic */ C65409c f262144e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262145f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, C65409c c65409c, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "onValueChange", "Content$onValueChange(Ljava/lang/Integer;Lcom/eg/securePaymentFields/components/cvv/SecurePaymentCvvField;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f262143d = num;
            this.f262144e = c65409c;
            this.f262145f = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C65409c.m204641m(this.f262143d, this.f262144e, this.f262145f, p04);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262146d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0);
            this.f262146d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C65409c.m204634f(this.f262146d, false);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentIconDialog f262147d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PaymentIconDialog paymentIconDialog) {
            super(2);
            this.f262147d = paymentIconDialog;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1371150051, i14, -1, "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField.Content.<anonymous>.<anonymous> (SecurePaymentCvvField.kt:293)");
            }
            C65407a.m204630a(this.f262147d, null, interfaceC3048a, 8, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262148d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0);
            this.f262148d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C65409c.m204634f(this.f262148d, false);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262149d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0);
            this.f262149d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C65409c.m204634f(this.f262149d, false);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier f262151e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, Boolean> f262152f;

        /* renamed from: g */
        public final /* synthetic */ int f262153g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Modifier modifier, Map<String, Boolean> map, int i14) {
            super(2);
            this.f262151e = modifier;
            this.f262152f = map;
            this.f262153g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C65409c.this.m204652c(this.f262151e, this.f262152f, interfaceC3048a, C53512x1.m167679a(this.f262153g | 1));
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField$Content$1", m123675f = "SecurePaymentCvvField.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rg1.c$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262154d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<String> f262156f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<String> f262157g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f262156f = interfaceC53426d3;
            this.f262157g = interfaceC53426d32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C65409c.this.new g(this.f262156f, this.f262157g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f262154d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C65409c c65409c = C65409c.this;
            c65409c.m187488b(c65409c.m204651y(this.f262156f.getValue(), this.f262157g.getValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField$Content$2", m123675f = "SecurePaymentCvvField.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rg1.c$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262158d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f262159e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262160f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2738f2 c2738f2, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f262159e = c2738f2;
            this.f262160f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new h(this.f262159e, this.f262160f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f262158d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f262159e.m10812l() && this.f262159e.m10808h() == EnumC2743g2.Hidden) {
                C65409c.m204634f(this.f262160f, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.c$i */
    public static final class i extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f262162e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m204656a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C65409c.this.onInteraction.invoke(new AbstractC68674f.b("payment_cvv_code"));
            } else if (C65409c.m204639k(this.f262162e)) {
                if (C65409c.this.m204655z().isEmpty()) {
                    C65409c.this.onInteraction.invoke(new AbstractC68674f.a("payment_cvv_code", true));
                } else {
                    C65409c.this.onInteraction.invoke(new AbstractC68674f.a("payment_cvv_code", false));
                }
                C65409c.this.m187488b(true);
            }
            C65409c.m204640l(this.f262162e, it.mo12972a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m204656a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.c$j */
    public static final class j extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53434f1 f262163d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC53434f1 interfaceC53434f1) {
            super(1);
            this.f262163d = interfaceC53434f1;
        }

        /* renamed from: a */
        public final void m204657a(@NotNull InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C65409c.m204638j(this.f262163d, C42769r.m134846g(it.mo14052b()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m204657a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3127m f262164d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f262165e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262166f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262167g;

        /* renamed from: h */
        public final /* synthetic */ C2738f2 f262168h;

        /* compiled from: SecurePaymentCvvField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField$Content$5$1", m123675f = "SecurePaymentCvvField.kt", m123676l = {214}, m123677m = "invokeSuspend")
        /* renamed from: rg1.c$k$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f262169d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f262170e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f262170e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f262170e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f262169d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f262170e;
                    this.f262169d = 1;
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC3127m interfaceC3127m, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, C2738f2 c2738f2) {
            super(0);
            this.f262164d = interfaceC3127m;
            this.f262165e = interfaceC84103o0;
            this.f262166f = interfaceC53449i1;
            this.f262167g = interfaceC53449i12;
            this.f262168h = c2738f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f262164d.mo12901p(true);
            C65409c.m204634f(this.f262166f, true);
            if (C65409c.m204635g(this.f262167g)) {
                return;
            }
            C84086k.m264625d(this.f262165e, null, null, new a(this.f262168h, null), 3, null);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$l */
    public /* synthetic */ class l extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f262171d;

        /* renamed from: e */
        public final /* synthetic */ C65409c f262172e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262173f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Integer num, C65409c c65409c, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "onValueChange", "Content$onValueChange(Ljava/lang/Integer;Lcom/eg/securePaymentFields/components/cvv/SecurePaymentCvvField;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f262171d = num;
            this.f262172e = c65409c;
            this.f262173f = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C65409c.m204641m(this.f262171d, this.f262172e, this.f262173f, p04);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.c$m */
    public static final class m extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262175e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f262175e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m204658a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C65409c.this.onInteraction.invoke(new AbstractC68674f.b("payment_cvv_code"));
            } else if (C65409c.m204639k(this.f262175e)) {
                if (C65409c.this.m204655z().isEmpty()) {
                    C65409c.this.onInteraction.invoke(new AbstractC68674f.a("payment_cvv_code", true));
                } else {
                    C65409c.this.onInteraction.invoke(new AbstractC68674f.a("payment_cvv_code", false));
                }
                C65409c.this.m187488b(true);
            }
            C65409c.m204640l(this.f262175e, it.mo12972a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m204658a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.c$n */
    public static final class n extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53434f1 f262176d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC53434f1 interfaceC53434f1) {
            super(1);
            this.f262176d = interfaceC53434f1;
        }

        /* renamed from: a */
        public final void m204659a(@NotNull InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C65409c.m204638j(this.f262176d, C42769r.m134846g(it.mo14052b()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m204659a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$o */
    public static final class o extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3127m f262177d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f262178e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262179f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262180g;

        /* renamed from: h */
        public final /* synthetic */ C2738f2 f262181h;

        /* compiled from: SecurePaymentCvvField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField$Content$9$1", m123675f = "SecurePaymentCvvField.kt", m123676l = {279}, m123677m = "invokeSuspend")
        /* renamed from: rg1.c$o$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f262182d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f262183e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f262183e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f262183e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f262182d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f262183e;
                    this.f262182d = 1;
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC3127m interfaceC3127m, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, C2738f2 c2738f2) {
            super(0);
            this.f262177d = interfaceC3127m;
            this.f262178e = interfaceC84103o0;
            this.f262179f = interfaceC53449i1;
            this.f262180g = interfaceC53449i12;
            this.f262181h = c2738f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f262177d.mo12901p(true);
            C65409c.m204634f(this.f262179f, true);
            if (C65409c.m204635g(this.f262180g)) {
                return;
            }
            C84086k.m264625d(this.f262178e, null, null, new a(this.f262181h, null), 3, null);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "filledValue", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.c$p */
    public static final class p extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f262184d;

        /* renamed from: e */
        public final /* synthetic */ C65409c f262185e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262186f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Integer num, C65409c c65409c, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f262184d = num;
            this.f262185e = c65409c;
            this.f262186f = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String filledValue) {
            Intrinsics.checkNotNullParameter(filledValue, "filledValue");
            C65409c.m204641m(this.f262184d, this.f262185e, this.f262186f, filledValue);
        }
    }

    /* compiled from: SecurePaymentCvvField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/g2;", "it", "", "invoke", "(Landroidx/compose/material/g2;)Ljava/lang/Boolean;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.c$q */
    public static final class q extends Lambda implements Function1<EnumC2743g2, Boolean> {

        /* renamed from: d */
        public static final q f262187d = new q();

        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull EnumC2743g2 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C65409c(@NotNull PaymentCardDetailsCVVField data, boolean z14, @NotNull Function1<? super AbstractC68674f, Unit> onInteraction) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onInteraction, "onInteraction");
        this.data = data;
        this.isPositiveValidationEnabled = z14;
        this.onInteraction = onInteraction;
        String errorMessage = data.getContent().getEgdsTextInputField().getErrorMessage();
        if (errorMessage != null && errorMessage.length() != 0) {
            C57482a.INSTANCE.m179589m(data.getContent().getEgdsTextInputField().getErrorMessage());
        }
        String value = data.getContent().getEgdsTextInputField().getValue();
        if (value == null || value.length() == 0) {
            return;
        }
        C57482a.INSTANCE.m179593q(data.getContent().getEgdsTextInputField().getValue());
    }

    /* renamed from: d */
    private static final boolean m204632d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final boolean m204633e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m204634f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final boolean m204635g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    private static final void m204636h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final int m204637i(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: j */
    public static final void m204638j(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: k */
    public static final boolean m204639k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m204640l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final void m204641m(Integer num, C65409c c65409c, InterfaceC53449i1<Boolean> interfaceC53449i1, String str) {
        if (num == null || str.length() <= num.intValue()) {
            if (m204632d(interfaceC53449i1)) {
                c65409c.onInteraction.invoke(new AbstractC68674f.c("payment_cvv_code"));
                m204636h(interfaceC53449i1, false);
            }
            C57482a.INSTANCE.m179593q(str);
            if (c65409c.m187487a()) {
                c65409c.m204655z();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public final boolean m204651y(String errorMessage, String cvvInputValue) {
        return (errorMessage == null && cvvInputValue == null) ? false : true;
    }

    /* renamed from: c */
    public void m204652c(@NotNull Modifier modifier, Map<String, Boolean> map, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsTextInputField.Validation validation;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;
        Object next;
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC53449i1 interfaceC53449i12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53426d3 interfaceC53426d3;
        Integer num;
        String str;
        Modifier modifierM214669c;
        int i15;
        InterfaceC53449i1 interfaceC53449i13;
        InterfaceC53434f1 interfaceC53434f1;
        C2738f2 c2738f2;
        String str2;
        boolean z14;
        InterfaceC53449i1 interfaceC53449i14;
        InterfaceC3048a interfaceC3048a3;
        PaymentIconDialog.Icon icon;
        Icon icon2;
        PaymentIconDialog.Icon icon3;
        Icon icon4;
        C2738f2 c2738f22;
        String token;
        PaymentIconDialog.Icon icon5;
        Icon icon6;
        PaymentIconDialog.Icon icon7;
        Icon icon8;
        Boolean bool;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1450500094);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1450500094, i14, -1, "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField.Content (SecurePaymentCvvField.kt:80)");
        }
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O;
        InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
            interfaceC3048aMo12172C.mo12187I(c53498u);
            objMo12199O2 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        C57482a.Companion companion2 = C57482a.INSTANCE;
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(companion2.m179584h(), null, null, null, interfaceC3048aMo12172C, 8, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(companion2.m179579c(), null, null, null, interfaceC3048aMo12172C, 8, 7);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C53473n2.m167575a(0);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O3;
        C90423g0.m167427g(Unit.f159932a, new g(interfaceC53426d3M242495c2, interfaceC53426d3M242495c, null), interfaceC3048aMo12172C, 70);
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
        }
        InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O4;
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(this.data.getContent().getEgdsTextInputField().m243670g());
        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O5 == companion.m12453a()) {
            List<EgdsTextInputField.Validation> listM243670g = this.data.getContent().getEgdsTextInputField().m243670g();
            if (listM243670g != null) {
                Iterator<T> it = listM243670g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((EgdsTextInputField.Validation) next).getEgdsMaxLengthInputValidation() != null) {
                            break;
                        }
                    }
                }
                validation = (EgdsTextInputField.Validation) next;
            } else {
                validation = null;
            }
            objMo12199O5 = (validation == null || (egdsMaxLengthInputValidation = validation.getEgdsMaxLengthInputValidation()) == null) ? null : Integer.valueOf(egdsMaxLengthInputValidation.getMaxLength());
            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
        }
        Integer num2 = (Integer) objMo12199O5;
        Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
        if (objMo12199O6 == companion3.m12453a()) {
            objMo12199O6 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O6);
        }
        InterfaceC53449i1 interfaceC53449i17 = (InterfaceC53449i1) objMo12199O6;
        C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, q.f262187d, false, interfaceC3048aMo12172C, 390, 10);
        EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
        C90423g0.m167426f(Boolean.valueOf(c2738f2M10779j.m10812l()), c2738f2M10779j.m10808h(), new h(c2738f2M10779j, interfaceC53449i17, null), interfaceC3048aMo12172C, 512);
        int iM204654x = m204654x(interfaceC42755d, interfaceC3048aMo12172C, 64);
        int iM204653w = m204653w(interfaceC42755d, interfaceC3048aMo12172C, 64);
        Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O7 == companion3.m12453a()) {
            objMo12199O7 = C53513x2.m167685f(Boolean.valueOf((enumC43634cM137068a == EnumC43634c.f174738d || enumC43634cM137068a == EnumC43634c.f174739e) ? false : true), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O7);
        }
        InterfaceC53449i1 interfaceC53449i18 = (InterfaceC53449i1) objMo12199O7;
        boolean zBooleanValue = (map == null || (bool = map.get("isOneClickAutofillEnabled")) == null) ? false : bool.booleanValue();
        interfaceC3048aMo12172C.mo12197N(473372018);
        if (zBooleanValue) {
            interfaceC53449i12 = interfaceC53449i17;
            interfaceC53449i1 = interfaceC53449i15;
            num = num2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str = null;
            interfaceC53426d3 = interfaceC53426d3M242495c;
            modifierM214669c = C68669a.m214669c(modifier, C41062e.m123518e(EnumC0101j.CreditCardSecurityCode), new p(num2, this, interfaceC53449i15), null, interfaceC3048a2, (i14 & 14) | 48, 4);
        } else {
            interfaceC53449i1 = interfaceC53449i15;
            interfaceC53449i12 = interfaceC53449i17;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC53426d3 = interfaceC53426d3M242495c;
            num = num2;
            str = null;
            modifierM214669c = modifier;
        }
        interfaceC3048a2.mo12221Z();
        if (this.isPositiveValidationEnabled) {
            interfaceC3048a2.mo12197N(473372333);
            Modifier modifierM12936a = C3107c.m12936a(C3519q2.m15206a(modifierM214669c, "SecurePaymentCvvInputField"), new i(interfaceC53449i16));
            interfaceC53434f1 = interfaceC53434f12;
            boolean zMo12268t2 = interfaceC3048a2.mo12268t(interfaceC53434f1);
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (zMo12268t2 || objMo12199O8 == companion3.m12453a()) {
                objMo12199O8 = new j(interfaceC53434f1);
                interfaceC3048a2.mo12187I(objMo12199O8);
            }
            Modifier modifierM14150a = C3343t0.m14150a(modifierM12936a, (Function1) objMo12199O8);
            String label = this.data.getContent().getEgdsTextInputField().getLabel();
            Boolean required = this.data.getContent().getEgdsTextInputField().getRequired();
            boolean zBooleanValue2 = required != null ? required.booleanValue() : true;
            EnumC68191p enumC68191p = EnumC68191p.f272823k;
            String str3 = (String) interfaceC53426d3.getValue();
            String placeholder = this.data.getContent().getEgdsTextInputField().getPlaceholder();
            String str4 = (String) interfaceC53426d3M242495c2.getValue();
            String str5 = str4 != null ? str4 : "";
            PaymentIconDialog paymentIconDialog = this.data.getInteractiveIcon().getPaymentIconDialog();
            if (paymentIconDialog == null || (icon7 = paymentIconDialog.getIcon()) == null || (icon8 = icon7.getIcon()) == null) {
                c2738f22 = c2738f2M10779j;
                token = str;
            } else {
                c2738f22 = c2738f2M10779j;
                token = icon8.getToken();
            }
            Integer num3 = num;
            InterfaceC53449i1 interfaceC53449i19 = interfaceC53449i1;
            String str6 = str5;
            i15 = iM204654x;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            int iM214678b = C68673e.m214678b(token, "icon__", C18376R.drawable.icon__info_outline, interfaceC3048a4, 48, 0);
            PaymentIconDialog paymentIconDialog2 = this.data.getInteractiveIcon().getPaymentIconDialog();
            InterfaceC53449i1 interfaceC53449i110 = interfaceC53449i12;
            interfaceC53449i13 = interfaceC53449i18;
            c2738f2 = c2738f22;
            C77494a.m243076c(label, modifierM14150a, enumC68191p, str3, placeholder, str6, null, null, new IconData(iM214678b, (paymentIconDialog2 == null || (icon5 = paymentIconDialog2.getIcon()) == null || (icon6 = icon5.getIcon()) == null) ? str : icon6.getDescription(), new k(interfaceC3127m, coroutineScope, interfaceC53449i110, interfaceC53449i18, c2738f22)), false, zBooleanValue2, false, C21173r.INSTANCE.m62155d(), null, null, null, null, new l(num3, this, interfaceC53449i19), interfaceC3048a4, (IconData.f272847d << 24) | 384, 384, 125632);
            interfaceC3048a3 = interfaceC3048a4;
            interfaceC3048a3.mo12221Z();
            interfaceC53449i14 = interfaceC53449i110;
        } else {
            i15 = iM204654x;
            interfaceC53449i13 = interfaceC53449i18;
            interfaceC53434f1 = interfaceC53434f12;
            c2738f2 = c2738f2M10779j;
            InterfaceC53449i1 interfaceC53449i111 = interfaceC53449i12;
            Integer num4 = num;
            InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
            InterfaceC53449i1 interfaceC53449i112 = interfaceC53449i1;
            interfaceC3048a5.mo12197N(473375724);
            Modifier modifierM12936a2 = C3107c.m12936a(C3519q2.m15206a(modifierM214669c, "SecurePaymentCvvInputField"), new m(interfaceC53449i16));
            boolean zMo12268t3 = interfaceC3048a5.mo12268t(interfaceC53434f1);
            Object objMo12199O9 = interfaceC3048a5.mo12199O();
            if (zMo12268t3 || objMo12199O9 == companion3.m12453a()) {
                objMo12199O9 = new n(interfaceC53434f1);
                interfaceC3048a5.mo12187I(objMo12199O9);
            }
            Modifier modifierM14150a2 = C3343t0.m14150a(modifierM12936a2, (Function1) objMo12199O9);
            String label2 = this.data.getContent().getEgdsTextInputField().getLabel();
            Boolean required2 = this.data.getContent().getEgdsTextInputField().getRequired();
            if (required2 != null) {
                boolean zBooleanValue3 = required2.booleanValue();
                str2 = str;
                z14 = zBooleanValue3;
            } else {
                str2 = str;
                z14 = true;
            }
            EnumC68191p enumC68191p2 = EnumC68191p.f272823k;
            String str7 = (String) interfaceC53426d3.getValue();
            String placeholder2 = this.data.getContent().getEgdsTextInputField().getPlaceholder();
            String str8 = (String) interfaceC53426d3M242495c2.getValue();
            String str9 = str8 == null ? "" : str8;
            PaymentIconDialog paymentIconDialog3 = this.data.getInteractiveIcon().getPaymentIconDialog();
            int iM214678b2 = C68673e.m214678b((paymentIconDialog3 == null || (icon3 = paymentIconDialog3.getIcon()) == null || (icon4 = icon3.getIcon()) == null) ? str2 : icon4.getToken(), "icon__", C18376R.drawable.icon__info_outline, interfaceC3048a5, 48, 0);
            PaymentIconDialog paymentIconDialog4 = this.data.getInteractiveIcon().getPaymentIconDialog();
            interfaceC53449i14 = interfaceC53449i111;
            C75356c.m236281d(label2, modifierM14150a2, enumC68191p2, str7, placeholder2, str9, null, null, new IconData(iM214678b2, (paymentIconDialog4 == null || (icon = paymentIconDialog4.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getDescription(), new o(interfaceC3127m, coroutineScope, interfaceC53449i111, interfaceC53449i13, c2738f2)), false, z14, false, C21173r.INSTANCE.m62155d(), null, null, null, null, new a(num4, this, interfaceC53449i112), interfaceC3048a5, (IconData.f272847d << 24) | 384, 384, 125632);
            interfaceC3048a3 = interfaceC3048a5;
            interfaceC3048a3.mo12221Z();
        }
        PaymentIconDialog paymentIconDialog5 = this.data.getInteractiveIcon().getPaymentIconDialog();
        if (paymentIconDialog5 != null) {
            if (m204635g(interfaceC53449i13) && m204633e(interfaceC53449i14)) {
                interfaceC3048a3.mo12197N(1760995357);
                boolean zMo12268t4 = interfaceC3048a3.mo12268t(interfaceC53449i14);
                Object objMo12199O10 = interfaceC3048a3.mo12199O();
                if (zMo12268t4 || objMo12199O10 == companion3.m12453a()) {
                    objMo12199O10 = new b(interfaceC53449i14);
                    interfaceC3048a3.mo12187I(objMo12199O10);
                }
                AbstractC7990d.a aVar = new AbstractC7990d.a((Function0) objMo12199O10, null, false, C76975c.m241305b(interfaceC3048a3, 1371150051, true, new c(paymentIconDialog5)), 6, null);
                float fM48436p4 = C18518c.f60317a.m48436p4(interfaceC3048a3, C18518c.f60318b);
                long jM134819a = C42766o.m134819a(m204637i(interfaceC53434f1) - iM204653w, i15);
                boolean zMo12268t5 = interfaceC3048a3.mo12268t(interfaceC53449i14);
                Object objMo12199O11 = interfaceC3048a3.mo12199O();
                if (zMo12268t5 || objMo12199O11 == companion3.m12453a()) {
                    objMo12199O11 = new d(interfaceC53449i14);
                    interfaceC3048a3.mo12187I(objMo12199O11);
                }
                InterfaceC3048a interfaceC3048a6 = interfaceC3048a3;
                C87007g.m273062c(aVar, (Function0) objMo12199O11, null, jM134819a, null, 0.0f, fM48436p4, interfaceC3048a6, AbstractC7990d.a.f41025f, 52);
                interfaceC3048a3 = interfaceC3048a6;
                interfaceC3048a3.mo12221Z();
            } else if (m204635g(interfaceC53449i13) || !m204633e(interfaceC53449i14)) {
                interfaceC3048a3.mo12197N(1760996356);
                interfaceC3048a3.mo12221Z();
            } else {
                interfaceC3048a3.mo12197N(1760996120);
                boolean zMo12268t6 = interfaceC3048a3.mo12268t(interfaceC53449i14);
                Object objMo12199O12 = interfaceC3048a3.mo12199O();
                if (zMo12268t6 || objMo12199O12 == companion3.m12453a()) {
                    objMo12199O12 = new e(interfaceC53449i14);
                    interfaceC3048a3.mo12187I(objMo12199O12);
                }
                InterfaceC3048a interfaceC3048a7 = interfaceC3048a3;
                C65408b.m204631a(paymentIconDialog5, c2738f2, (Function0) objMo12199O12, interfaceC3048a7, (C2738f2.f14586e << 3) | 8, 0);
                interfaceC3048a3 = interfaceC3048a7;
                interfaceC3048a3.mo12221Z();
            }
            Unit unit = Unit.f159932a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new f(modifier, map, i14));
    }

    /* renamed from: w */
    public final int m204653w(InterfaceC42755d interfaceC42755d, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1632245591);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1632245591, i14, -1, "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField.getPopOverXOffset (SecurePaymentCvvField.kt:352)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        int iMo6757S0 = interfaceC42755d.mo6757S0(C42759h.m134762p(C42759h.m134762p(c18518c.m48418n2(interfaceC3048a, i15) + c18518c.m48426o2(interfaceC3048a, i15)) * C68673e.m214677a(interfaceC3048a, 0))) / 2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return iMo6757S0;
    }

    /* renamed from: x */
    public final int m204654x(InterfaceC42755d interfaceC42755d, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1201328790);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1201328790, i14, -1, "com.eg.securePaymentFields.components.cvv.SecurePaymentCvvField.getPopOverYOffset (SecurePaymentCvvField.kt:343)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        int iMo6757S0 = interfaceC42755d.mo6757S0(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(c18518c.m48418n2(interfaceC3048a, i15) + c18518c.m48426o2(interfaceC3048a, i15)) * C68673e.m214677a(interfaceC3048a, 0)) / 2) + c18518c.m48120B5(interfaceC3048a, i15)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return iMo6757S0;
    }

    @NotNull
    /* renamed from: z */
    public List<ValidationError> m204655z() {
        List<EgdsTextInputField.Validation> listM243670g = this.data.getContent().getEgdsTextInputField().m243670g();
        if (listM243670g == null) {
            listM243670g = C41063f.m123527n();
        }
        List<EgdsTextInputField.Validation> list = listM243670g;
        C72529a c72529a = C72529a.f292924a;
        C57482a.Companion companion = C57482a.INSTANCE;
        String value = companion.m179584h().getValue();
        if (value == null) {
            value = "";
        }
        String errorMessage = C72529a.m228562b(c72529a, list, value, null, new Pair(companion.m179581e(), companion.m179582f()), true, 4, null).getErrorMessage();
        if (errorMessage != null) {
            companion.m179589m(errorMessage);
            if (!m187487a()) {
                m187488b(true);
            }
            List<ValidationError> listM123533t = C41063f.m123533t(new ValidationError("payment_cvv_code"));
            if (listM123533t != null) {
                return listM123533t;
            }
        }
        companion.m179589m(null);
        return C41063f.m123527n();
    }
}
