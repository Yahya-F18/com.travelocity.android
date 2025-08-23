package qg1;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C77494a;
import kotlin.C77495b;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import og1.C57482a;
import org.jetbrains.annotations.NotNull;
import p003a1.EnumC0101j;
import p166d2.C21173r;
import p166d2.InterfaceC21142b1;
import p166d2.TransformedText;
import p662v4.C77246a;
import p724x1.C81400d;
import pg1.AbstractC60026a;
import sb3.EnumC68191p;
import sb3.IconData;
import sg1.AbstractC68674f;
import sg1.C68669a;
import sg1.C68671c;
import sg1.C68673e;
import tg1.C72529a;
import tg1.ValidationError;
import vd0.CreditCardPaymentMethodAttribute;
import vd0.EgdsTextInputField;
import vd0.Icon;
import vd0.PaymentCardConfiguration;
import vd0.PaymentCardDetailsNumberField;
import vd0.PaymentCardFormatPatterns;
import vd0.UpdatedFops;
import xv3.InterfaceC84103o0;

/* compiled from: SecurePaymentCardNumberField.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010#0\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001f2\u0006\u0010!\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B²\u0006\u000e\u0010=\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u001c\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010#0\"8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010@\u001a\u0004\u0018\u00010#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u0002058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lqg1/a;", "Lpg1/a;", "Lvd0/w;", "data", "", "isSavedCardFlow", "isPositiveValidationEnabled", "isVariantForMasterBatchTest", "Lkotlin/Function1;", "Lsg1/f;", "", "onInteraction", "<init>", "(Lvd0/w;ZZZLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "tnlValueMap", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/util/Map;Landroidx/compose/runtime/a;I)V", "", "Ltg1/b;", "B", "()Ljava/util/List;", "errorMessage", "cardNumberInputValue", "A", "(Ljava/lang/String;Ljava/lang/String;)Z", "Log1/a;", "securePaymentFields", "Ln0/d3;", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "Lsb3/s;", "z", "(Log1/a;Ln0/d3;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lvd0/w;", "Z", "d", "e", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "Lvd0/e0$a;", "g", "Lvd0/e0$a;", "cardTypeData", "Lvd0/d$a;", "h", "Lvd0/d$a;", "savedCardTypeData", "Lkotlin/text/Regex;", "i", "Lkotlin/text/Regex;", "fallbackCardPattern", "Lvd0/u$a;", "j", "Lvd0/u$a;", "cardPatternsField", "focusRequested", "isFirstInput", "oldCardBinValue", "trailingIcon", "cardNumberPattern", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qg1.a */
/* loaded from: classes17.dex */
public final class C62324a extends AbstractC60026a {

    /* renamed from: k */
    public static final int f248287k = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PaymentCardDetailsNumberField data;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isSavedCardFlow;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isVariantForMasterBatchTest;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC68674f, Unit> onInteraction;

    /* renamed from: g, reason: from kotlin metadata */
    public UpdatedFops.BinSpec cardTypeData;

    /* renamed from: h, reason: from kotlin metadata */
    public CreditCardPaymentMethodAttribute.BinSpec savedCardTypeData;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Regex fallbackCardPattern;

    /* renamed from: j, reason: from kotlin metadata */
    public final PaymentCardConfiguration.CardPatterns cardPatternsField;

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "it", "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qg1.a$a */
    public static final class a implements InterfaceC21142b1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248297b;

        public a(InterfaceC53449i1<Regex> interfaceC53449i1) {
            this.f248297b = interfaceC53449i1;
        }

        @Override // p166d2.InterfaceC21142b1
        @NotNull
        /* renamed from: a */
        public final TransformedText mo28191a(@NotNull C81400d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C68671c.m214675a(it, C62324a.m194190g(this.f248297b));
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qg1.a$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248299e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248300f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Regex> interfaceC53449i12) {
            super(1, Intrinsics.Kotlin.class, "onValueChange", "Content$onValueChange(Lcom/eg/securePaymentFields/components/cardnumber/SecurePaymentCardNumberField;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f248299e = interfaceC53449i1;
            this.f248300f = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C62324a.m194197n(C62324a.this, this.f248299e, this.f248300f, p04);
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qg1.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier f248302e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, Boolean> f248303f;

        /* renamed from: g */
        public final /* synthetic */ int f248304g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, Map<String, Boolean> map, int i14) {
            super(2);
            this.f248302e = modifier;
            this.f248303f = map;
            this.f248304g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62324a.this.m194211c(this.f248302e, this.f248303f, interfaceC3048a, C53512x1.m167679a(this.f248304g | 1));
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cardnumber.SecurePaymentCardNumberField$Content$1", m123675f = "SecurePaymentCardNumberField.kt", m123676l = {108}, m123677m = "invokeSuspend")
    /* renamed from: qg1.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f248305d;

        /* renamed from: e */
        public Object f248306e;

        /* renamed from: f */
        public int f248307f;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<String> f248309h;

        /* renamed from: i */
        public final /* synthetic */ Context f248310i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Pair<String, IconData>> f248311j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<IconData> f248312k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53426d3<String> interfaceC53426d3, Context context, InterfaceC53449i1<Pair<String, IconData>> interfaceC53449i1, InterfaceC53449i1<IconData> interfaceC53449i12, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f248309h = interfaceC53426d3;
            this.f248310i = context;
            this.f248311j = interfaceC53449i1;
            this.f248312k = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C62324a.this.new d(this.f248309h, this.f248310i, this.f248311j, this.f248312k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC53449i1<Pair<String, IconData>> interfaceC53449i1;
            InterfaceC53449i1<IconData> interfaceC53449i12;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f248307f;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C57482a.Companion companion = C57482a.INSTANCE;
                if (companion.m179585i() == null) {
                    throw new IllegalStateException("Please initialize the sdk before trying to access fields");
                }
                C57482a c57482aM179585i = companion.m179585i();
                if (c57482aM179585i != null) {
                    C62324a c62324a = C62324a.this;
                    InterfaceC53426d3<String> interfaceC53426d3 = this.f248309h;
                    Context context = this.f248310i;
                    InterfaceC53449i1<Pair<String, IconData>> interfaceC53449i13 = this.f248311j;
                    InterfaceC53449i1<IconData> interfaceC53449i14 = this.f248312k;
                    this.f248305d = interfaceC53449i13;
                    this.f248306e = interfaceC53449i14;
                    this.f248307f = 1;
                    obj = c62324a.m194212z(c57482aM179585i, interfaceC53426d3, context, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                    interfaceC53449i1 = interfaceC53449i13;
                    interfaceC53449i12 = interfaceC53449i14;
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC53449i12 = (InterfaceC53449i1) this.f248306e;
            interfaceC53449i1 = (InterfaceC53449i1) this.f248305d;
            ResultKt.m122984b(obj);
            Pair pair = (Pair) obj;
            String str = (String) pair.m122967a();
            IconData iconData = (IconData) pair.m122968b();
            C62324a.m194196m(interfaceC53449i1, new Pair(str, iconData));
            C62324a.m194189f(interfaceC53449i12, iconData);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cardnumber.SecurePaymentCardNumberField$Content$2", m123675f = "SecurePaymentCardNumberField.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qg1.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f248313d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<String> f248315f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<String> f248316g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f248315f = interfaceC53426d3;
            this.f248316g = interfaceC53426d32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C62324a.this.new e(this.f248315f, this.f248316g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f248313d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C62324a c62324a = C62324a.this;
            c62324a.m187488b(c62324a.m194209A(this.f248315f.getValue(), this.f248316g.getValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qg1.a$f */
    public static final class f extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248318e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f248318e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m194213a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C62324a.this.onInteraction.invoke(new AbstractC68674f.b("payment_credit_card"));
            } else if (C62324a.m194187d(this.f248318e)) {
                if (C62324a.this.m194210B().isEmpty()) {
                    C62324a.this.onInteraction.invoke(new AbstractC68674f.a("payment_credit_card", true));
                } else {
                    C62324a.this.onInteraction.invoke(new AbstractC68674f.a("payment_credit_card", false));
                }
                C62324a.this.m187488b(true);
            }
            C62324a.m194192i(this.f248318e, it.mo12972a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m194213a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "it", "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qg1.a$g */
    public static final class g implements InterfaceC21142b1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248319b;

        public g(InterfaceC53449i1<Regex> interfaceC53449i1) {
            this.f248319b = interfaceC53449i1;
        }

        @Override // p166d2.InterfaceC21142b1
        @NotNull
        /* renamed from: a */
        public final TransformedText mo28191a(@NotNull C81400d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C68671c.m214675a(it, C62324a.m194190g(this.f248319b));
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qg1.a$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248321e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248322f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Regex> interfaceC53449i12) {
            super(1, Intrinsics.Kotlin.class, "onValueChange", "Content$onValueChange(Lcom/eg/securePaymentFields/components/cardnumber/SecurePaymentCardNumberField;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f248321e = interfaceC53449i1;
            this.f248322f = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C62324a.m194197n(C62324a.this, this.f248321e, this.f248322f, p04);
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qg1.a$i */
    public static final class i extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f248324e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m194214a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C62324a.this.onInteraction.invoke(new AbstractC68674f.b("payment_credit_card"));
            } else if (C62324a.m194187d(this.f248324e)) {
                if (C62324a.this.m194210B().isEmpty()) {
                    C62324a.this.onInteraction.invoke(new AbstractC68674f.a("payment_credit_card", true));
                } else {
                    C62324a.this.onInteraction.invoke(new AbstractC68674f.a("payment_credit_card", false));
                }
                C62324a.this.m187488b(true);
            }
            C62324a.m194192i(this.f248324e, it.mo12972a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m194214a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "it", "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qg1.a$j */
    public static final class j implements InterfaceC21142b1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248325b;

        public j(InterfaceC53449i1<Regex> interfaceC53449i1) {
            this.f248325b = interfaceC53449i1;
        }

        @Override // p166d2.InterfaceC21142b1
        @NotNull
        /* renamed from: a */
        public final TransformedText mo28191a(@NotNull C81400d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C68671c.m214675a(it, C62324a.m194190g(this.f248325b));
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qg1.a$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248327e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248328f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Regex> interfaceC53449i12) {
            super(1, Intrinsics.Kotlin.class, "onValueChange", "Content$onValueChange(Lcom/eg/securePaymentFields/components/cardnumber/SecurePaymentCardNumberField;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f248327e = interfaceC53449i1;
            this.f248328f = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C62324a.m194197n(C62324a.this, this.f248327e, this.f248328f, p04);
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qg1.a$l */
    public static final class l extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248330e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f248330e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m194215a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C62324a.this.onInteraction.invoke(new AbstractC68674f.b("payment_credit_card"));
            } else if (C62324a.m194187d(this.f248330e)) {
                if (C62324a.this.m194210B().isEmpty()) {
                    C62324a.this.onInteraction.invoke(new AbstractC68674f.a("payment_credit_card", true));
                } else {
                    C62324a.this.onInteraction.invoke(new AbstractC68674f.a("payment_credit_card", false));
                }
                C62324a.this.m187488b(true);
            }
            C62324a.m194192i(this.f248330e, it.mo12972a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m194215a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "filledValue", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qg1.a$m */
    public static final class m extends Lambda implements Function1<String, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248332e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Regex> f248333f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Regex> interfaceC53449i12) {
            super(1);
            this.f248332e = interfaceC53449i1;
            this.f248333f = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String filledValue) {
            Intrinsics.checkNotNullParameter(filledValue, "filledValue");
            C62324a.m194197n(C62324a.this, this.f248332e, this.f248333f, filledValue);
        }
    }

    /* compiled from: SecurePaymentCardNumberField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.cardnumber.SecurePaymentCardNumberField", m123675f = "SecurePaymentCardNumberField.kt", m123676l = {308, 323}, m123677m = "performCardTypeMutation")
    /* renamed from: qg1.a$n */
    public static final class n extends ContinuationImpl {

        /* renamed from: d */
        public Object f248334d;

        /* renamed from: e */
        public Object f248335e;

        /* renamed from: f */
        public Object f248336f;

        /* renamed from: g */
        public Object f248337g;

        /* renamed from: h */
        public /* synthetic */ Object f248338h;

        /* renamed from: j */
        public int f248340j;

        public n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f248338h = obj;
            this.f248340j |= Integer.MIN_VALUE;
            return C62324a.this.m194212z(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C62324a(@NotNull PaymentCardDetailsNumberField data, boolean z14, boolean z15, boolean z16, @NotNull Function1<? super AbstractC68674f, Unit> onInteraction) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onInteraction, "onInteraction");
        this.data = data;
        this.isSavedCardFlow = z14;
        this.isPositiveValidationEnabled = z15;
        this.isVariantForMasterBatchTest = z16;
        this.onInteraction = onInteraction;
        this.fallbackCardPattern = new Regex("(.{0,4})(.{0,4})(.{0,4})(.{0,4})(.{0})");
        this.cardPatternsField = data.getCardConfig().getPaymentCardConfiguration().getCardPatterns();
        String errorMessage = data.getContent().getEgdsTextInputField().getErrorMessage();
        if (errorMessage != null && errorMessage.length() != 0) {
            C57482a.INSTANCE.m179590n(data.getContent().getEgdsTextInputField().getErrorMessage());
        }
        String value = data.getContent().getEgdsTextInputField().getValue();
        if (value == null || value.length() == 0) {
            return;
        }
        C57482a.INSTANCE.m179592p(data.getContent().getEgdsTextInputField().getValue());
    }

    /* renamed from: d */
    public static final boolean m194187d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final IconData m194188e(InterfaceC53449i1<IconData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: f */
    public static final void m194189f(InterfaceC53449i1<IconData> interfaceC53449i1, IconData iconData) {
        interfaceC53449i1.setValue(iconData);
    }

    /* renamed from: g */
    public static final Regex m194190g(InterfaceC53449i1<Regex> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: h */
    public static final void m194191h(InterfaceC53449i1<Regex> interfaceC53449i1, Regex regex) {
        interfaceC53449i1.setValue(regex);
    }

    /* renamed from: i */
    public static final void m194192i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final boolean m194193j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m194194k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Pair<String, IconData> m194195l(InterfaceC53449i1<Pair<String, IconData>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m194196m(InterfaceC53449i1<Pair<String, IconData>> interfaceC53449i1, Pair<String, IconData> pair) {
        interfaceC53449i1.setValue(pair);
    }

    /* renamed from: n */
    public static final void m194197n(C62324a c62324a, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Regex> interfaceC53449i12, String str) {
        if (m194193j(interfaceC53449i1)) {
            c62324a.onInteraction.invoke(new AbstractC68674f.c("payment_credit_card"));
            m194194k(interfaceC53449i1, false);
        }
        PaymentCardConfiguration.CardPatterns cardPatterns = c62324a.cardPatternsField;
        if (cardPatterns != null) {
            m194191h(interfaceC53449i12, C57482a.INSTANCE.m179578b(str, cardPatterns));
        }
        if (m194190g(interfaceC53449i12).m130253h(str) && TextUtils.isDigitsOnly(str)) {
            C57482a.INSTANCE.m179592p(str);
        }
        if (c62324a.m187487a()) {
            c62324a.m194210B();
        }
    }

    /* renamed from: A */
    public final boolean m194209A(String errorMessage, String cardNumberInputValue) {
        return (errorMessage == null && cardNumberInputValue == null) ? false : true;
    }

    @NotNull
    /* renamed from: B */
    public List<ValidationError> m194210B() {
        String brand;
        String str;
        List<EgdsTextInputField.Validation> listM243670g = this.data.getContent().getEgdsTextInputField().m243670g();
        if (listM243670g == null) {
            listM243670g = C41063f.m123527n();
        }
        List<EgdsTextInputField.Validation> list = listM243670g;
        if (this.isSavedCardFlow) {
            CreditCardPaymentMethodAttribute.BinSpec binSpec = this.savedCardTypeData;
            if (binSpec != null) {
                brand = binSpec.getBrand();
                str = brand;
            }
            str = null;
        } else {
            UpdatedFops.BinSpec binSpec2 = this.cardTypeData;
            if (binSpec2 != null) {
                brand = binSpec2.getBrand();
                str = brand;
            }
            str = null;
        }
        C72529a c72529a = C72529a.f292924a;
        C57482a.Companion companion = C57482a.INSTANCE;
        String value = companion.m179583g().getValue();
        if (value == null) {
            value = "";
        }
        String errorMessage = C72529a.m228562b(c72529a, list, value, str, null, false, 24, null).getErrorMessage();
        if (errorMessage != null) {
            companion.m179590n(errorMessage);
            if (!m187487a()) {
                m187488b(true);
            }
            List<ValidationError> listM123533t = C41063f.m123533t(new ValidationError("payment_credit_card"));
            if (listM123533t != null) {
                return listM123533t;
            }
        }
        companion.m179590n(null);
        return C41063f.m123527n();
    }

    /* renamed from: c */
    public void m194211c(@NotNull Modifier modifier, Map<String, Boolean> map, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC53449i1 interfaceC53449i1;
        C62324a c62324a;
        InterfaceC53449i1 interfaceC53449i12;
        InterfaceC53449i1 interfaceC53449i13;
        InterfaceC53449i1 interfaceC53449i14;
        InterfaceC53426d3 interfaceC53426d3;
        Continuation continuation;
        C62324a c62324a2;
        Modifier modifier2;
        InterfaceC53449i1 interfaceC53449i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53426d3 interfaceC53426d32;
        Modifier modifierM214669c;
        InterfaceC3048a interfaceC3048a3;
        String strSubstring;
        Boolean bool;
        PaymentCardFormatPatterns paymentCardFormatPatterns;
        String str;
        Icon icon;
        String token;
        Integer numM214679c;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1719907532);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1719907532, i14, -1, "com.eg.securePaymentFields.components.cardnumber.SecurePaymentCardNumberField.Content (SecurePaymentCardNumberField.kt:78)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O;
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1 interfaceC53449i17 = (InterfaceC53449i1) objMo12199O2;
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(new Pair("", null), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        InterfaceC53449i1 interfaceC53449i18 = (InterfaceC53449i1) objMo12199O3;
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
        }
        InterfaceC53449i1 interfaceC53449i19 = (InterfaceC53449i1) objMo12199O4;
        EgdsTextInputField.LeftIcon leftIcon = this.data.getContent().getEgdsTextInputField().getLeftIcon();
        IconData iconData = (leftIcon == null || (icon = leftIcon.getIcon()) == null || (token = icon.getToken()) == null || (numM214679c = C68673e.m214679c(token, context, "icon__")) == null) ? null : new IconData(numM214679c.intValue(), null, null, 6, null);
        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            PaymentCardConfiguration.CardPatterns cardPatterns = this.cardPatternsField;
            objMo12199O5 = C53513x2.m167685f((cardPatterns == null || (paymentCardFormatPatterns = cardPatterns.getPaymentCardFormatPatterns()) == null || (str = paymentCardFormatPatterns.getDefault()) == null) ? this.fallbackCardPattern : new Regex(str), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
        }
        InterfaceC53449i1 interfaceC53449i110 = (InterfaceC53449i1) objMo12199O5;
        boolean zBooleanValue = (map == null || (bool = map.get("isOneClickAutofillEnabled")) == null) ? false : bool.booleanValue();
        C57482a.Companion companion2 = C57482a.INSTANCE;
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(companion2.m179583g(), null, null, null, interfaceC3048aMo12172C, 8, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(companion2.m179580d(), null, null, null, interfaceC3048aMo12172C, 8, 7);
        String str2 = (String) interfaceC53426d3M242495c.getValue();
        int length = str2 != null ? str2.length() : 0;
        interfaceC3048aMo12172C.mo12197N(1353093331);
        if (length >= 6) {
            String strM122970e = m194195l(interfaceC53449i18).m122970e();
            String str3 = (String) interfaceC53426d3M242495c.getValue();
            if (str3 != null) {
                strSubstring = str3.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            if (Intrinsics.m123810e(strM122970e, strSubstring)) {
                interfaceC53449i1 = interfaceC53449i16;
                c62324a = this;
                interfaceC53449i12 = interfaceC53449i17;
                interfaceC53449i13 = interfaceC53449i110;
                interfaceC53449i14 = interfaceC53449i19;
                interfaceC53426d3 = interfaceC53426d3M242495c;
                continuation = null;
                m194189f(interfaceC53449i14, m194195l(interfaceC53449i18).m122971f());
            } else {
                interfaceC53449i12 = interfaceC53449i17;
                interfaceC53449i13 = interfaceC53449i110;
                interfaceC53426d3 = interfaceC53426d3M242495c;
                continuation = null;
                interfaceC53449i1 = interfaceC53449i16;
                c62324a = this;
                interfaceC53449i14 = interfaceC53449i19;
                C90423g0.m167427g(interfaceC53426d3, new d(interfaceC53426d3, context, interfaceC53449i18, interfaceC53449i19, null), interfaceC3048aMo12172C, 64);
            }
        } else {
            interfaceC53449i1 = interfaceC53449i16;
            c62324a = this;
            interfaceC53449i12 = interfaceC53449i17;
            interfaceC53449i13 = interfaceC53449i110;
            interfaceC53449i14 = interfaceC53449i19;
            interfaceC53426d3 = interfaceC53426d3M242495c;
            continuation = null;
            m194189f(interfaceC53449i14, null);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C90423g0.m167427g(Unit.f159932a, c62324a.new e(interfaceC53426d3M242495c2, interfaceC53426d3, continuation), interfaceC3048aMo12172C, 70);
        interfaceC3048aMo12172C.mo12197N(1353095241);
        if (zBooleanValue) {
            interfaceC53449i15 = interfaceC53449i14;
            c62324a2 = c62324a;
            modifier2 = modifier;
            interfaceC53426d32 = interfaceC53426d3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifierM214669c = C68669a.m214669c(modifier2, C41062e.m123518e(EnumC0101j.CreditCardNumber), c62324a.new m(interfaceC53449i12, interfaceC53449i13), null, interfaceC3048a2, (i14 & 14) | 48, 4);
        } else {
            c62324a2 = c62324a;
            modifier2 = modifier;
            interfaceC53449i15 = interfaceC53449i14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC53426d32 = interfaceC53426d3;
            modifierM214669c = modifier2;
        }
        interfaceC3048a2.mo12221Z();
        if (c62324a2.isVariantForMasterBatchTest) {
            interfaceC3048a2.mo12197N(1353095549);
            Modifier modifierM12936a = C3107c.m12936a(C3519q2.m15206a(modifierM214669c, "EGDSTeamLeadingIconInputText"), c62324a2.new f(interfaceC53449i1));
            String label = c62324a2.data.getContent().getEgdsTextInputField().getLabel();
            EnumC68191p enumC68191p = EnumC68191p.f272821i;
            String placeholder = c62324a2.data.getContent().getEgdsTextInputField().getPlaceholder();
            Boolean required = c62324a2.data.getContent().getEgdsTextInputField().getRequired();
            boolean zBooleanValue2 = required != null ? required.booleanValue() : true;
            String str4 = (String) interfaceC53426d32.getValue();
            String str5 = (String) interfaceC53426d3M242495c2.getValue();
            if (str5 == null) {
                str5 = "";
            }
            IconData iconDataM194188e = m194188e(interfaceC53449i15);
            boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC53449i13);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new g(interfaceC53449i13);
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            int iM62155d = C21173r.INSTANCE.m62155d();
            h hVar = c62324a2.new h(interfaceC53449i12, interfaceC53449i13);
            int i15 = IconData.f272847d;
            interfaceC3048a3 = interfaceC3048a2;
            C77495b.m243142b(label, modifierM12936a, enumC68191p, str4, placeholder, str5, null, iconData, iconDataM194188e, false, zBooleanValue2, false, iM62155d, null, (InterfaceC21142b1) objMo12199O6, null, null, hVar, interfaceC3048a3, (i15 << 21) | 384 | (i15 << 24), 384, 109120);
            interfaceC3048a2.mo12221Z();
        } else if (c62324a2.isPositiveValidationEnabled) {
            interfaceC3048a2.mo12197N(1353098150);
            Modifier modifierM12936a2 = C3107c.m12936a(C3519q2.m15206a(modifierM214669c, "EGDSTeamInputPositiveValidation"), c62324a2.new i(interfaceC53449i1));
            String label2 = c62324a2.data.getContent().getEgdsTextInputField().getLabel();
            EnumC68191p enumC68191p2 = EnumC68191p.f272821i;
            String placeholder2 = c62324a2.data.getContent().getEgdsTextInputField().getPlaceholder();
            Boolean required2 = c62324a2.data.getContent().getEgdsTextInputField().getRequired();
            boolean zBooleanValue3 = required2 != null ? required2.booleanValue() : true;
            String str6 = (String) interfaceC53426d32.getValue();
            String str7 = (String) interfaceC53426d3M242495c2.getValue();
            if (str7 == null) {
                str7 = "";
            }
            IconData iconDataM194188e2 = m194188e(interfaceC53449i15);
            boolean zMo12268t2 = interfaceC3048a2.mo12268t(interfaceC53449i13);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12268t2 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new j(interfaceC53449i13);
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            interfaceC3048a3 = interfaceC3048a2;
            C77494a.m243076c(label2, modifierM12936a2, enumC68191p2, str6, placeholder2, str7, null, null, iconDataM194188e2, false, zBooleanValue3, false, C21173r.INSTANCE.m62155d(), null, (InterfaceC21142b1) objMo12199O7, null, null, c62324a2.new k(interfaceC53449i12, interfaceC53449i13), interfaceC3048a3, (IconData.f272847d << 24) | 384, 384, 109248);
            interfaceC3048a2.mo12221Z();
        } else {
            interfaceC3048a2.mo12197N(1353100681);
            Modifier modifierM12936a3 = C3107c.m12936a(C3519q2.m15206a(modifierM214669c, "SecurePaymentCardNumberField"), c62324a2.new l(interfaceC53449i1));
            String label3 = c62324a2.data.getContent().getEgdsTextInputField().getLabel();
            EnumC68191p enumC68191p3 = EnumC68191p.f272821i;
            String placeholder3 = c62324a2.data.getContent().getEgdsTextInputField().getPlaceholder();
            Boolean required3 = c62324a2.data.getContent().getEgdsTextInputField().getRequired();
            boolean zBooleanValue4 = required3 != null ? required3.booleanValue() : true;
            String str8 = (String) interfaceC53426d32.getValue();
            String str9 = (String) interfaceC53426d3M242495c2.getValue();
            if (str9 == null) {
                str9 = "";
            }
            IconData iconDataM194188e3 = m194188e(interfaceC53449i15);
            boolean zMo12268t3 = interfaceC3048a2.mo12268t(interfaceC53449i13);
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (zMo12268t3 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new a(interfaceC53449i13);
                interfaceC3048a2.mo12187I(objMo12199O8);
            }
            interfaceC3048a3 = interfaceC3048a2;
            C75356c.m236281d(label3, modifierM12936a3, enumC68191p3, str8, placeholder3, str9, null, null, iconDataM194188e3, false, zBooleanValue4, false, C21173r.INSTANCE.m62155d(), null, (InterfaceC21142b1) objMo12199O8, null, null, c62324a2.new b(interfaceC53449i12, interfaceC53449i13), interfaceC3048a3, (IconData.f272847d << 24) | 384, 384, 109248);
            interfaceC3048a3.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(c62324a2.new c(modifier2, map, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m194212z(og1.C57482a r12, kotlin.InterfaceC53426d3<java.lang.String> r13, android.content.Context r14, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, sb3.IconData>> r15) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qg1.C62324a.m194212z(og1.a, n0.d3, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
