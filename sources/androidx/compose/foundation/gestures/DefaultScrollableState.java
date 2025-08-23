package androidx.compose.foundation.gestures;

import androidx.compose.foundation.C2659w0;
import androidx.compose.foundation.EnumC2657v0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ScrollableState.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JA\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t¢\u0006\u0002\b\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010(\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Landroidx/compose/foundation/gestures/DefaultScrollableState;", "Landroidx/compose/foundation/gestures/n0;", "Lkotlin/Function1;", "", "onDelta", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "dispatchRawDelta", "(F)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "b", "Landroidx/compose/foundation/gestures/h0;", "scrollScope", "Landroidx/compose/foundation/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/w0;", "scrollMutex", "Ln0/i1;", "", "isScrollingState", "Ln0/i1;", "d", "isLastScrollForwardState", "e", "isLastScrollBackwardState", "isScrollInProgress", "()Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class DefaultScrollableState implements InterfaceC1928n0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Float> onDelta;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1916h0 scrollScope = new C1892b();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 scrollMutex = new C2659w0();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLastScrollForwardState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLastScrollBackwardState;

    @NotNull
    private final InterfaceC53449i1<Boolean> isScrollingState;

    /* compiled from: ScrollableState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", m123675f = "ScrollableState.kt", m123676l = {201}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.DefaultScrollableState$a */
    public static final class C1891a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9209d;

        /* renamed from: f */
        public final /* synthetic */ EnumC2657v0 f9211f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> f9212g;

        /* compiled from: ScrollableState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", m123675f = "ScrollableState.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.DefaultScrollableState$a$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9213d;

            /* renamed from: e */
            public /* synthetic */ Object f9214e;

            /* renamed from: f */
            public final /* synthetic */ DefaultScrollableState f9215f;

            /* renamed from: g */
            public final /* synthetic */ Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> f9216g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(DefaultScrollableState defaultScrollableState, Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9215f = defaultScrollableState;
                this.f9216g = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9215f, this.f9216g, continuation);
                aVar.f9214e = obj;
                return aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, kotlin.Unit] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f9213d;
                try {
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC1916h0 interfaceC1916h0 = (InterfaceC1916h0) this.f9214e;
                        this.f9215f.isScrollingState.setValue(Boxing.m123669a(true));
                        Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> function2 = this.f9216g;
                        this.f9213d = 1;
                        if (function2.invoke(interfaceC1916h0, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    this.f9215f.isScrollingState.setValue(Boxing.m123669a(false));
                    this = Unit.f159932a;
                    return this;
                } catch (Throwable th4) {
                    this.f9215f.isScrollingState.setValue(Boxing.m123669a(false));
                    throw th4;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1891a(EnumC2657v0 enumC2657v0, Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C1891a> continuation) {
            super(2, continuation);
            this.f9211f = enumC2657v0;
            this.f9212g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return DefaultScrollableState.this.new C1891a(this.f9211f, this.f9212g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9209d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2659w0 c2659w0 = DefaultScrollableState.this.scrollMutex;
                InterfaceC1916h0 interfaceC1916h0 = DefaultScrollableState.this.scrollScope;
                EnumC2657v0 enumC2657v0 = this.f9211f;
                a aVar = new a(DefaultScrollableState.this, this.f9212g, null);
                this.f9209d = 1;
                if (c2659w0.m10492f(interfaceC1916h0, enumC2657v0, aVar, this) == objM68194g) {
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
            return ((C1891a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ScrollableState.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"androidx/compose/foundation/gestures/DefaultScrollableState$b", "Landroidx/compose/foundation/gestures/h0;", "", "pixels", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.DefaultScrollableState$b */
    public static final class C1892b implements InterfaceC1916h0 {
        public C1892b() {
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1916h0
        /* renamed from: a */
        public float mo6809a(float pixels) {
            if (Float.isNaN(pixels)) {
                return 0.0f;
            }
            float fFloatValue = DefaultScrollableState.this.m6807g().invoke(Float.valueOf(pixels)).floatValue();
            DefaultScrollableState.this.isLastScrollForwardState.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            DefaultScrollableState.this.isLastScrollBackwardState.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultScrollableState(@NotNull Function1<? super Float, Float> function1) {
        this.onDelta = function1;
        Boolean bool = Boolean.FALSE;
        this.isScrollingState = C53513x2.m167685f(bool, null, 2, null);
        this.isLastScrollForwardState = C53513x2.m167685f(bool, null, 2, null);
        this.isLastScrollBackwardState = C53513x2.m167685f(bool, null, 2, null);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.onDelta.invoke(Float.valueOf(delta)).floatValue();
    }

    @NotNull
    /* renamed from: g */
    public final Function1<Float, Float> m6807g() {
        return this.onDelta;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.isScrollingState.getValue().booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public Object scroll(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C1891a(enumC2657v0, function2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }
}
