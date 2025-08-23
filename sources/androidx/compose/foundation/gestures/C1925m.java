package androidx.compose.foundation.gestures;

import androidx.compose.foundation.C2659w0;
import androidx.compose.foundation.EnumC2657v0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TransformableState.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001BT\u0012K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0002¢\u0006\u0004\b\f\u0010\rJA\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\\\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/gestures/m;", "Landroidx/compose/foundation/gestures/z0;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "zoomChange", "Ld1/g;", "panChange", "rotationChange", "", "onTransformation", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/foundation/v0;", "transformPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/w0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function3;", "e", "()Lkotlin/jvm/functions/Function3;", "b", "Landroidx/compose/foundation/gestures/w0;", "transformScope", "Landroidx/compose/foundation/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/w0;", "transformMutex", "Ln0/i1;", "", "d", "Ln0/i1;", "isTransformingState", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.m */
/* loaded from: classes.dex */
public final class C1925m implements InterfaceC1952z0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function3<Float, C21061g, Float, Unit> onTransformation;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1946w0 transformScope = new b();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 transformMutex = new C2659w0();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isTransformingState = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* compiled from: TransformableState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2", m123675f = "TransformableState.kt", m123676l = {249}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9416d;

        /* renamed from: f */
        public final /* synthetic */ EnumC2657v0 f9418f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC1946w0, Continuation<? super Unit>, Object> f9419g;

        /* compiled from: TransformableState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/w0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/w0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2$1", m123675f = "TransformableState.kt", m123676l = {252}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.m$a$a, reason: collision with other inner class name */
        public static final class C89077a extends SuspendLambda implements Function2<InterfaceC1946w0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9420d;

            /* renamed from: e */
            public /* synthetic */ Object f9421e;

            /* renamed from: f */
            public final /* synthetic */ C1925m f9422f;

            /* renamed from: g */
            public final /* synthetic */ Function2<InterfaceC1946w0, Continuation<? super Unit>, Object> f9423g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89077a(C1925m c1925m, Function2<? super InterfaceC1946w0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C89077a> continuation) {
                super(2, continuation);
                this.f9422f = c1925m;
                this.f9423g = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89077a c89077a = new C89077a(this.f9422f, this.f9423g, continuation);
                c89077a.f9421e = obj;
                return c89077a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, kotlin.Unit] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f9420d;
                try {
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC1946w0 interfaceC1946w0 = (InterfaceC1946w0) this.f9421e;
                        this.f9422f.isTransformingState.setValue(Boxing.m123669a(true));
                        Function2<InterfaceC1946w0, Continuation<? super Unit>, Object> function2 = this.f9423g;
                        this.f9420d = 1;
                        if (function2.invoke(interfaceC1946w0, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    this.f9422f.isTransformingState.setValue(Boxing.m123669a(false));
                    this = Unit.f159932a;
                    return this;
                } catch (Throwable th4) {
                    this.f9422f.isTransformingState.setValue(Boxing.m123669a(false));
                    throw th4;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC1946w0 interfaceC1946w0, Continuation<? super Unit> continuation) {
                return ((C89077a) create(interfaceC1946w0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC2657v0 enumC2657v0, Function2<? super InterfaceC1946w0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9418f = enumC2657v0;
            this.f9419g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1925m.this.new a(this.f9418f, this.f9419g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9416d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2659w0 c2659w0 = C1925m.this.transformMutex;
                InterfaceC1946w0 interfaceC1946w0 = C1925m.this.transformScope;
                EnumC2657v0 enumC2657v0 = this.f9418f;
                C89077a c89077a = new C89077a(C1925m.this, this.f9419g, null);
                this.f9416d = 1;
                if (c2659w0.m10492f(interfaceC1946w0, enumC2657v0, c89077a, this) == objM68194g) {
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

    /* compiled from: TransformableState.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"androidx/compose/foundation/gestures/m$b", "Landroidx/compose/foundation/gestures/w0;", "", "zoomChange", "Ld1/g;", "panChange", "rotationChange", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJF)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.m$b */
    public static final class b implements InterfaceC1946w0 {
        public b() {
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1946w0
        /* renamed from: a */
        public void mo6955a(float zoomChange, long panChange, float rotationChange) {
            C1925m.this.m6953e().invoke(Float.valueOf(zoomChange), C21061g.m61887d(panChange), Float.valueOf(rotationChange));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1925m(@NotNull Function3<? super Float, ? super C21061g, ? super Float, Unit> function3) {
        this.onTransformation = function3;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1952z0
    /* renamed from: a */
    public Object mo6952a(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1946w0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new a(enumC2657v0, function2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    @NotNull
    /* renamed from: e */
    public final Function3<Float, C21061g, Float, Unit> m6953e() {
        return this.onTransformation;
    }
}
