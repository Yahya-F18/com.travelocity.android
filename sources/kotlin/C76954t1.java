package kotlin;

import androidx.compose.p019ui.InterfaceC3250i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import du3.C23268a;
import kotlin.C53515y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuspendAnimation.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0098\u0001\u0010\u0014\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015\u001ay\u0010\u001c\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00172%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001ao\u0010\u001f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 \u001au\u0010%\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!2\b\b\u0002\u0010$\u001a\u00020#2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0080@¢\u0006\u0004\b%\u0010&\u001aY\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010\u000f\"\b\b\u0002\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020!2!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b((\u0012\u0004\u0012\u00028\u00000\u0019H\u0082@¢\u0006\u0004\b*\u0010+\u001aC\u0010-\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016H\u0000¢\u0006\u0004\b-\u0010.\u001a\u008c\u0001\u00101\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010(\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00002\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b1\u00102\u001a\u008c\u0001\u00104\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010(\u001a\u00020#2\u0006\u00103\u001a\u00020#2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b4\u00105\"\u0018\u0010/\u001a\u00020\u0000*\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, m122960d2 = {"", "initialValue", "targetValue", "initialVelocity", "Lv/i;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "velocity", "", "block", "b", "(FFFLv/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lv/q;", "V", "Lv/z1;", "typeConverter", "d", "(Lv/z1;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lv/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/k;", "", "sequentialAnimation", "Lkotlin/Function1;", "Lv/h;", "Lkotlin/ExtensionFunctionType;", "i", "(Lv/k;Ljava/lang/Object;Lv/i;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/z;", "g", "(Lv/k;Lv/z;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/d;", DialogElement.JSON_PROPERTY_ANIMATION, "", "startTimeNanos", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/k;Lv/d;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "frameTimeNanos", "onFrame", "k", "(Lv/d;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "o", "(Lv/h;Lv/k;)V", "durationScale", "anim", "m", "(Lv/h;JFLv/d;Lv/k;Lkotlin/jvm/functions/Function1;)V", "playTimeNanos", "l", "(Lv/h;JJLv/d;Lv/k;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/CoroutineContext;", "n", "(Lkotlin/coroutines/CoroutineContext;)F", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.t1 */
/* loaded from: classes.dex */
public final class C76954t1 {

    /* JADX INFO: Add missing generic type declarations: [T, V] */
    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$a */
    public static final class a<T, V> extends Lambda implements Function1<C76906h<T, V>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<T, T, Unit> f312326d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76972z1<T, V> f312327e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super T, ? super T, Unit> function2, InterfaceC76972z1<T, V> interfaceC76972z1) {
            super(1);
            this.f312326d = function2;
            this.f312327e = interfaceC76972z1;
        }

        /* renamed from: a */
        public final void m241119a(@NotNull C76906h<T, V> c76906h) {
            this.f312326d.invoke(c76906h.m240950e(), this.f312327e.mo240840b().invoke(c76906h.m240952g()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m241119a((C76906h) obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.animation.core.SuspendAnimationKt", m123675f = "SuspendAnimation.kt", m123676l = {239, 278}, m123677m = "animate")
    /* renamed from: v.t1$b */
    public static final class b<T, V extends AbstractC76942q> extends ContinuationImpl {

        /* renamed from: d */
        public Object f312328d;

        /* renamed from: e */
        public Object f312329e;

        /* renamed from: f */
        public Object f312330f;

        /* renamed from: g */
        public Object f312331g;

        /* renamed from: h */
        public /* synthetic */ Object f312332h;

        /* renamed from: i */
        public int f312333i;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f312332h = obj;
            this.f312333i |= Integer.MIN_VALUE;
            return C76954t1.m241106c(null, null, 0L, null, this);
        }
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Lv/q;", "V", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$d */
    public static final class d extends Lambda implements Function1<Long, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C76906h<T, V>> f312335d;

        /* renamed from: e */
        public final /* synthetic */ T f312336e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76890d<T, V> f312337f;

        /* renamed from: g */
        /* JADX INFO: Incorrect field signature: TV; */
        public final /* synthetic */ AbstractC76942q f312338g;

        /* renamed from: h */
        public final /* synthetic */ AnimationState<T, V> f312339h;

        /* renamed from: i */
        public final /* synthetic */ float f312340i;

        /* renamed from: j */
        public final /* synthetic */ Function1<C76906h<T, V>, Unit> f312341j;

        /* compiled from: SuspendAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: v.t1$d$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AnimationState<T, V> f312342d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationState<T, V> animationState) {
                super(0);
                this.f312342d = animationState;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f312342d.m240988D(false);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lkotlin/jvm/internal/Ref$ObjectRef<Lv/h<TT;TV;>;>;TT;Lv/d<TT;TV;>;TV;Lv/k<TT;TV;>;FLkotlin/jvm/functions/Function1<-Lv/h<TT;TV;>;Lkotlin/Unit;>;)V */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Ref.ObjectRef objectRef, Object obj, InterfaceC76890d interfaceC76890d, AbstractC76942q abstractC76942q, AnimationState animationState, float f14, Function1 function1) {
            super(1);
            this.f312335d = objectRef;
            this.f312336e = obj;
            this.f312337f = interfaceC76890d;
            this.f312338g = abstractC76942q;
            this.f312339h = animationState;
            this.f312340i = f14;
            this.f312341j = function1;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, v.h] */
        /* renamed from: a */
        public final void m241121a(long j14) {
            Ref.ObjectRef<C76906h<T, V>> objectRef = this.f312335d;
            ?? c76906h = new C76906h(this.f312336e, this.f312337f.mo240912d(), this.f312338g, j14, this.f312337f.mo240914f(), j14, true, new a(this.f312339h));
            C76954t1.m241116m(c76906h, j14, this.f312340i, this.f312337f, this.f312339h, this.f312341j);
            objectRef.f160328d = c76906h;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m241121a(l14.longValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AnimationState<T, V> f312343d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AnimationState<T, V> animationState) {
            super(0);
            this.f312343d = animationState;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f312343d.m240988D(false);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Lv/q;", "V", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$f */
    public static final class f extends Lambda implements Function1<Long, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C76906h<T, V>> f312344d;

        /* renamed from: e */
        public final /* synthetic */ float f312345e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76890d<T, V> f312346f;

        /* renamed from: g */
        public final /* synthetic */ AnimationState<T, V> f312347g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C76906h<T, V>, Unit> f312348h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Ref.ObjectRef<C76906h<T, V>> objectRef, float f14, InterfaceC76890d<T, V> interfaceC76890d, AnimationState<T, V> animationState, Function1<? super C76906h<T, V>, Unit> function1) {
            super(1);
            this.f312344d = objectRef;
            this.f312345e = f14;
            this.f312346f = interfaceC76890d;
            this.f312347g = animationState;
            this.f312348h = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m241122a(long j14) {
            T t14 = this.f312344d.f160328d;
            Intrinsics.m123812g(t14);
            C76954t1.m241116m((C76906h) t14, j14, this.f312345e, this.f312346f, this.f312347g, this.f312348h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m241122a(l14.longValue());
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Lv/q;", "V", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$i */
    public static final class i<R> extends Lambda implements Function1<Long, R> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Long, R> f312351d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Function1<? super Long, ? extends R> function1) {
            super(1);
            this.f312351d = function1;
        }

        /* renamed from: a */
        public final R m241125a(long j14) {
            return this.f312351d.invoke(Long.valueOf(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Long l14) {
            return m241125a(l14.longValue());
        }
    }

    /* renamed from: b */
    public static final Object m241105b(float f14, float f15, float f16, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Function2<? super Float, ? super Float, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM241107d = m241107d(C76885b2.m240862e(FloatCompanionObject.f160314a), Boxing.m123671c(f14), Boxing.m123671c(f15), Boxing.m123671c(f16), interfaceC76910i, function2, continuation);
        return objM241107d == C23268a.m68194g() ? objM241107d : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, v.h] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, V extends kotlin.AbstractC76942q> java.lang.Object m241106c(@org.jetbrains.annotations.NotNull kotlin.AnimationState<T, V> r23, @org.jetbrains.annotations.NotNull kotlin.InterfaceC76890d<T, V> r24, long r25, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.C76906h<T, V>, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C76954t1.m241106c(v.k, v.d, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public static final <T, V extends AbstractC76942q> Object m241107d(@NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, T t15, T t16, @NotNull InterfaceC76910i<T> interfaceC76910i, @NotNull Function2<? super T, ? super T, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        V vM241087g;
        if (t16 == null || (vM241087g = interfaceC76972z1.mo240839a().invoke(t16)) == null) {
            vM241087g = C76946r.m241087g(interfaceC76972z1.mo240839a().invoke(t14));
        }
        AbstractC76942q abstractC76942q = vM241087g;
        Object objM241109f = m241109f(new AnimationState(interfaceC76972z1, t14, abstractC76942q, 0L, 0L, false, 56, null), new C76957u1(interfaceC76910i, interfaceC76972z1, t14, t15, abstractC76942q), 0L, new a(function2, interfaceC76972z1), continuation, 2, null);
        return objM241109f == C23268a.m68194g() ? objM241109f : Unit.f159932a;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m241108e(float f14, float f15, float f16, InterfaceC76910i interfaceC76910i, Function2 function2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            f16 = 0.0f;
        }
        if ((i14 & 8) != 0) {
            interfaceC76910i = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
        }
        return m241105b(f14, f15, f16, interfaceC76910i, function2, continuation);
    }

    /* renamed from: f */
    public static /* synthetic */ Object m241109f(AnimationState animationState, InterfaceC76890d interfaceC76890d, long j14, Function1 function1, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            j14 = Long.MIN_VALUE;
        }
        long j15 = j14;
        if ((i14 & 4) != 0) {
            function1 = c.f312334d;
        }
        return m241106c(animationState, interfaceC76890d, j15, function1, continuation);
    }

    /* renamed from: g */
    public static final <T, V extends AbstractC76942q> Object m241110g(@NotNull AnimationState<T, V> animationState, @NotNull InterfaceC76970z<T> interfaceC76970z, boolean z14, @NotNull Function1<? super C76906h<T, V>, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objM241106c = m241106c(animationState, new C76967y(interfaceC76970z, animationState.m240993s(), animationState.getValue(), animationState.m240995y()), z14 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, function1, continuation);
        return objM241106c == C23268a.m68194g() ? objM241106c : Unit.f159932a;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m241111h(AnimationState animationState, InterfaceC76970z interfaceC76970z, boolean z14, Function1 function1, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            function1 = g.f312349d;
        }
        return m241110g(animationState, interfaceC76970z, z14, function1, continuation);
    }

    /* renamed from: i */
    public static final <T, V extends AbstractC76942q> Object m241112i(@NotNull AnimationState<T, V> animationState, T t14, @NotNull InterfaceC76910i<T> interfaceC76910i, boolean z14, @NotNull Function1<? super C76906h<T, V>, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objM241106c = m241106c(animationState, new C76957u1(interfaceC76910i, animationState.m240993s(), animationState.getValue(), t14, animationState.m240995y()), z14 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, function1, continuation);
        return objM241106c == C23268a.m68194g() ? objM241106c : Unit.f159932a;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m241113j(AnimationState animationState, Object obj, InterfaceC76910i interfaceC76910i, boolean z14, Function1 function1, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            interfaceC76910i = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
        }
        InterfaceC76910i interfaceC76910i2 = interfaceC76910i;
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i14 & 8) != 0) {
            function1 = h.f312350d;
        }
        return m241112i(animationState, obj, interfaceC76910i2, z15, function1, continuation);
    }

    /* renamed from: k */
    public static final <R, T, V extends AbstractC76942q> Object m241114k(InterfaceC76890d<T, V> interfaceC76890d, Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        return interfaceC76890d.getIsInfinite() ? C76953t0.m241103a(function1, continuation) : C53515y0.m167691c(new i(function1), continuation);
    }

    /* renamed from: l */
    public static final <T, V extends AbstractC76942q> void m241115l(C76906h<T, V> c76906h, long j14, long j15, InterfaceC76890d<T, V> interfaceC76890d, AnimationState<T, V> animationState, Function1<? super C76906h<T, V>, Unit> function1) {
        c76906h.m240955j(j14);
        c76906h.m240957l(interfaceC76890d.mo240913e(j15));
        c76906h.m240958m(interfaceC76890d.mo240915g(j15));
        if (interfaceC76890d.m240910b(j15)) {
            c76906h.m240954i(c76906h.getLastFrameTimeNanos());
            c76906h.m240956k(false);
        }
        m241118o(c76906h, animationState);
        function1.invoke(c76906h);
    }

    /* renamed from: m */
    public static final <T, V extends AbstractC76942q> void m241116m(C76906h<T, V> c76906h, long j14, float f14, InterfaceC76890d<T, V> interfaceC76890d, AnimationState<T, V> animationState, Function1<? super C76906h<T, V>, Unit> function1) {
        m241115l(c76906h, j14, f14 == 0.0f ? interfaceC76890d.getDurationNanos() : (long) ((j14 - c76906h.getStartTimeNanos()) / f14), interfaceC76890d, animationState, function1);
    }

    /* renamed from: n */
    public static final float m241117n(@NotNull CoroutineContext coroutineContext) {
        InterfaceC3250i interfaceC3250i = (InterfaceC3250i) coroutineContext.get(InterfaceC3250i.INSTANCE);
        float fMo6711c0 = interfaceC3250i != null ? interfaceC3250i.mo6711c0() : 1.0f;
        if (!(fMo6711c0 >= 0.0f)) {
            C76904g1.m240945b("negative scale factor");
        }
        return fMo6711c0;
    }

    /* renamed from: o */
    public static final <T, V extends AbstractC76942q> void m241118o(@NotNull C76906h<T, V> c76906h, @NotNull AnimationState<T, V> animationState) {
        animationState.m240989E(c76906h.m240950e());
        C76946r.m241086f(animationState.m240995y(), c76906h.m240952g());
        animationState.m240986B(c76906h.getFinishedTimeNanos());
        animationState.m240987C(c76906h.getLastFrameTimeNanos());
        animationState.m240988D(c76906h.m240953h());
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$c */
    public static final class c extends Lambda implements Function1 {

        /* renamed from: d */
        public static final c f312334d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m241120a((C76906h) obj);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m241120a(@NotNull C76906h c76906h) {
        }
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$g */
    public static final class g extends Lambda implements Function1 {

        /* renamed from: d */
        public static final g f312349d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m241123a((C76906h) obj);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m241123a(@NotNull C76906h c76906h) {
        }
    }

    /* compiled from: SuspendAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.t1$h */
    public static final class h extends Lambda implements Function1 {

        /* renamed from: d */
        public static final h f312350d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m241124a((C76906h) obj);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m241124a(@NotNull C76906h c76906h) {
        }
    }
}
