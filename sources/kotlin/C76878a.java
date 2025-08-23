package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC76942q;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animatable.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B9\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ_\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u000f\u001a\u00028\u00002%\u0010\u0013\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\b\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001e\u0010\u001fJg\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010 \u001a\u00028\u00002\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010\u000f\u001a\u00028\u00002'\b\u0002\u0010\u0013\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\b\u0012H\u0086@¢\u0006\u0004\b#\u0010$J[\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010\u000f\u001a\u00028\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000%2'\b\u0002\u0010\u0013\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\b\u0012H\u0086@¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010 \u001a\u00028\u0000H\u0086@¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,¢\u0006\u0004\b-\u0010.R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R&\u0010>\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R+\u0010F\u001a\u00020?2\u0006\u0010@\u001a\u00020?8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER+\u0010 \u001a\u00028\u00002\u0006\u0010@\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010A\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010\u001c\u001a\u0004\u0018\u00018\u00002\b\u0010@\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u00104\u001a\u0004\bL\u0010HR(\u0010\u001d\u001a\u0004\u0018\u00018\u00002\b\u0010@\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\bM\u0010HR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010OR \u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010X\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b<\u0010V\u0012\u0004\bW\u0010\u001bR\u001a\u0010Z\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\bG\u0010V\u0012\u0004\bY\u0010\u001bR\u0016\u0010[\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010VR\u0016\u0010]\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010VR\u0011\u0010\u0017\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\\\u0010HR\u0011\u0010`\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0011\u0010b\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\ba\u0010H¨\u0006c"}, m122960d2 = {"Lv/a;", "T", "Lv/q;", "V", "", "initialValue", "Lv/z1;", "typeConverter", "visibilityThreshold", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/Object;Lv/z1;Ljava/lang/Object;Ljava/lang/String;)V", "Lv/d;", DialogElement.JSON_PROPERTY_ANIMATION, "initialVelocity", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lv/g;", "r", "(Lv/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "i", "(Ljava/lang/Object;)Ljava/lang/Object;", "j", "()V", "lowerBound", "upperBound", "w", "(Ljava/lang/Object;Ljava/lang/Object;)V", "targetValue", "Lv/i;", "animationSpec", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Lv/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/z;", "e", "(Ljava/lang/Object;Lv/z;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln0/d3;", "h", "()Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/z1;", "m", "()Lv/z1;", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lv/k;", "d", "Lv/k;", "k", "()Lv/k;", "internalState", "", "<set-?>", "Ln0/i1;", "q", "()Z", "s", "(Z)V", "isRunning", "l", "()Ljava/lang/Object;", "t", "(Ljava/lang/Object;)V", "g", "getLowerBound", "getUpperBound", "Lv/f1;", "Lv/f1;", "mutatorMutex", "Lv/o1;", "Lv/o1;", "getDefaultSpringSpec$animation_core_release", "()Lv/o1;", "defaultSpringSpec", "Lv/q;", "getNegativeInfinityBounds$annotations", "negativeInfinityBounds", "getPositiveInfinityBounds$annotations", "positiveInfinityBounds", "lowerBoundVector", "n", "upperBoundVector", "p", "()Lv/q;", "velocityVector", "o", "velocity", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.a */
/* loaded from: classes.dex */
public final class C76878a<T, V extends AbstractC76942q> {

    /* renamed from: o */
    public static final int f312035o = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76972z1<T, V> typeConverter;

    /* renamed from: b, reason: from kotlin metadata */
    public final T visibilityThreshold;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String label;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AnimationState<T, V> internalState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isRunning;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 targetValue;

    /* renamed from: g, reason: from kotlin metadata */
    public T lowerBound;

    /* renamed from: h, reason: from kotlin metadata */
    public T upperBound;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C76900f1 mutatorMutex;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C76936o1<T> defaultSpringSpec;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final V negativeInfinityBounds;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final V positiveInfinityBounds;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public V lowerBoundVector;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public V upperBoundVector;

    /* compiled from: Animatable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/g;", "<anonymous>", "()Lv/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.Animatable$runAnimation$2", m123675f = "Animatable.kt", m123676l = {312}, m123677m = "invokeSuspend")
    /* renamed from: v.a$a */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super AnimationResult<T, V>>, Object> {

        /* renamed from: d */
        public Object f312050d;

        /* renamed from: e */
        public Object f312051e;

        /* renamed from: f */
        public int f312052f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<T, V> f312053g;

        /* renamed from: h */
        public final /* synthetic */ T f312054h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC76890d<T, V> f312055i;

        /* renamed from: j */
        public final /* synthetic */ long f312056j;

        /* renamed from: k */
        public final /* synthetic */ Function1<C76878a<T, V>, Unit> f312057k;

        /* compiled from: Animatable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: v.a$a$a, reason: collision with other inner class name */
        public static final class C90207a extends Lambda implements Function1<C76906h<T, V>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C76878a<T, V> f312058d;

            /* renamed from: e */
            public final /* synthetic */ AnimationState<T, V> f312059e;

            /* renamed from: f */
            public final /* synthetic */ Function1<C76878a<T, V>, Unit> f312060f;

            /* renamed from: g */
            public final /* synthetic */ Ref.BooleanRef f312061g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90207a(C76878a<T, V> c76878a, AnimationState<T, V> animationState, Function1<? super C76878a<T, V>, Unit> function1, Ref.BooleanRef booleanRef) {
                super(1);
                this.f312058d = c76878a;
                this.f312059e = animationState;
                this.f312060f = function1;
                this.f312061g = booleanRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: a */
            public final void m240832a(@NotNull C76906h<T, V> c76906h) {
                C76954t1.m241118o(c76906h, this.f312058d.m240819k());
                Object objM240817i = this.f312058d.m240817i(c76906h.m240950e());
                if (Intrinsics.m123810e(objM240817i, c76906h.m240950e())) {
                    Function1<C76878a<T, V>, Unit> function1 = this.f312060f;
                    if (function1 != null) {
                        function1.invoke(this.f312058d);
                        return;
                    }
                    return;
                }
                this.f312058d.m240819k().m240989E(objM240817i);
                this.f312059e.m240989E(objM240817i);
                Function1<C76878a<T, V>, Unit> function12 = this.f312060f;
                if (function12 != null) {
                    function12.invoke(this.f312058d);
                }
                c76906h.m240946a();
                this.f312061g.f160321d = true;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m240832a((C76906h) obj);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C76878a<T, V> c76878a, T t14, InterfaceC76890d<T, V> interfaceC76890d, long j14, Function1<? super C76878a<T, V>, Unit> function1, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f312053g = c76878a;
            this.f312054h = t14;
            this.f312055i = interfaceC76890d;
            this.f312056j = j14;
            this.f312057k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new a(this.f312053g, this.f312054h, this.f312055i, this.f312056j, this.f312057k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            AnimationState animationState;
            Ref.BooleanRef booleanRef;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f312052f;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    this.f312053g.m240819k().m240990F(this.f312053g.m240821m().mo240839a().invoke(this.f312054h));
                    this.f312053g.m240828t(this.f312055i.mo240914f());
                    this.f312053g.m240827s(true);
                    AnimationState animationStateM241019h = C76922l.m241019h(this.f312053g.m240819k(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    InterfaceC76890d<T, V> interfaceC76890d = this.f312055i;
                    long j14 = this.f312056j;
                    C90207a c90207a = new C90207a(this.f312053g, animationStateM241019h, this.f312057k, booleanRef2);
                    this.f312050d = animationStateM241019h;
                    this.f312051e = booleanRef2;
                    this.f312052f = 1;
                    if (C76954t1.m241106c(animationStateM241019h, interfaceC76890d, j14, c90207a, this) == objM68194g) {
                        return objM68194g;
                    }
                    animationState = animationStateM241019h;
                    booleanRef = booleanRef2;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) this.f312051e;
                    animationState = (AnimationState) this.f312050d;
                    ResultKt.m122984b(obj);
                }
                EnumC76894e enumC76894e = booleanRef.f160321d ? EnumC76894e.BoundReached : EnumC76894e.Finished;
                this.f312053g.m240818j();
                return new AnimationResult(animationState, enumC76894e);
            } catch (CancellationException e14) {
                this.f312053g.m240818j();
                throw e14;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AnimationResult<T, V>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Animatable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "", "<anonymous>", "()V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.Animatable$snapTo$2", m123675f = "Animatable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v.a$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f312062d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<T, V> f312063e;

        /* renamed from: f */
        public final /* synthetic */ T f312064f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76878a<T, V> c76878a, T t14, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f312063e = c76878a;
            this.f312064f = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new b(this.f312063e, this.f312064f, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f312062d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f312063e.m240818j();
            Object objM240817i = this.f312063e.m240817i(this.f312064f);
            this.f312063e.m240819k().m240989E(objM240817i);
            this.f312063e.m240828t(objM240817i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Animatable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/q;", "V", "", "<anonymous>", "()V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.Animatable$stop$2", m123675f = "Animatable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v.a$c */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f312065d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<T, V> f312066e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C76878a<T, V> c76878a, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f312066e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new c(this.f312066e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f312065d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f312066e.m240818j();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C76878a(T t14, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t15, @NotNull String str) {
        this.typeConverter = interfaceC76972z1;
        this.visibilityThreshold = t15;
        this.label = str;
        this.internalState = new AnimationState<>(interfaceC76972z1, t14, null, 0L, 0L, false, 60, null);
        this.isRunning = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.targetValue = C53513x2.m167685f(t14, null, 2, null);
        this.mutatorMutex = new C76900f1();
        this.defaultSpringSpec = new C76936o1<>(0.0f, 0.0f, t15, 3, null);
        AbstractC76942q abstractC76942qM240824p = m240824p();
        V v14 = abstractC76942qM240824p instanceof C76926m ? C76882b.f312077e : abstractC76942qM240824p instanceof C76930n ? C76882b.f312078f : abstractC76942qM240824p instanceof C76934o ? C76882b.f312079g : C76882b.f312080h;
        Intrinsics.m123813h(v14, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.negativeInfinityBounds = v14;
        AbstractC76942q abstractC76942qM240824p2 = m240824p();
        V v15 = abstractC76942qM240824p2 instanceof C76926m ? C76882b.f312073a : abstractC76942qM240824p2 instanceof C76930n ? C76882b.f312074b : abstractC76942qM240824p2 instanceof C76934o ? C76882b.f312075c : C76882b.f312076d;
        Intrinsics.m123813h(v15, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.positiveInfinityBounds = v15;
        this.lowerBoundVector = v14;
        this.upperBoundVector = v15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ Object m240813g(C76878a c76878a, Object obj, InterfaceC76910i interfaceC76910i, Object obj2, Function1 function1, Continuation continuation, int i14, Object obj3) {
        if ((i14 & 2) != 0) {
            interfaceC76910i = c76878a.defaultSpringSpec;
        }
        InterfaceC76910i interfaceC76910i2 = interfaceC76910i;
        T tM240823o = obj2;
        if ((i14 & 4) != 0) {
            tM240823o = c76878a.m240823o();
        }
        T t14 = tM240823o;
        if ((i14 & 8) != 0) {
            function1 = null;
        }
        return c76878a.m240815f(obj, interfaceC76910i2, t14, function1, continuation);
    }

    /* renamed from: e */
    public final Object m240814e(T t14, @NotNull InterfaceC76970z<T> interfaceC76970z, Function1<? super C76878a<T, V>, Unit> function1, @NotNull Continuation<? super AnimationResult<T, V>> continuation) {
        return m240826r(new C76967y(interfaceC76970z, this.typeConverter, m240822n(), this.typeConverter.mo240839a().invoke(t14)), t14, function1, continuation);
    }

    /* renamed from: f */
    public final Object m240815f(T t14, @NotNull InterfaceC76910i<T> interfaceC76910i, T t15, Function1<? super C76878a<T, V>, Unit> function1, @NotNull Continuation<? super AnimationResult<T, V>> continuation) {
        return m240826r(C76898f.m240930a(interfaceC76910i, this.typeConverter, m240822n(), t14, t15), t15, function1, continuation);
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC53426d3<T> m240816h() {
        return this.internalState;
    }

    /* renamed from: i */
    public final T m240817i(T value) {
        if (!Intrinsics.m123810e(this.lowerBoundVector, this.negativeInfinityBounds) || !Intrinsics.m123810e(this.upperBoundVector, this.positiveInfinityBounds)) {
            V vInvoke = this.typeConverter.mo240839a().invoke(value);
            int size = vInvoke.getSize();
            boolean z14 = false;
            for (int i14 = 0; i14 < size; i14++) {
                if (vInvoke.mo241032a(i14) < this.lowerBoundVector.mo241032a(i14) || vInvoke.mo241032a(i14) > this.upperBoundVector.mo241032a(i14)) {
                    vInvoke.mo241036e(i14, C41123b.m123978p(vInvoke.mo241032a(i14), this.lowerBoundVector.mo241032a(i14), this.upperBoundVector.mo241032a(i14)));
                    z14 = true;
                }
            }
            if (z14) {
                return this.typeConverter.mo240840b().invoke(vInvoke);
            }
        }
        return value;
    }

    /* renamed from: j */
    public final void m240818j() {
        AnimationState<T, V> animationState = this.internalState;
        animationState.m240995y().mo241035d();
        animationState.m240987C(Long.MIN_VALUE);
        m240827s(false);
    }

    @NotNull
    /* renamed from: k */
    public final AnimationState<T, V> m240819k() {
        return this.internalState;
    }

    /* renamed from: l */
    public final T m240820l() {
        return this.targetValue.getValue();
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC76972z1<T, V> m240821m() {
        return this.typeConverter;
    }

    /* renamed from: n */
    public final T m240822n() {
        return this.internalState.getValue();
    }

    /* renamed from: o */
    public final T m240823o() {
        return (T) this.typeConverter.mo240840b().invoke(m240824p());
    }

    @NotNull
    /* renamed from: p */
    public final V m240824p() {
        return (V) this.internalState.m240995y();
    }

    /* renamed from: q */
    public final boolean m240825q() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    /* renamed from: r */
    public final Object m240826r(InterfaceC76890d<T, V> interfaceC76890d, T t14, Function1<? super C76878a<T, V>, Unit> function1, Continuation<? super AnimationResult<T, V>> continuation) {
        return C76900f1.m240935e(this.mutatorMutex, null, new a(this, t14, interfaceC76890d, this.internalState.getLastFrameTimeNanos(), function1, null), continuation, 1, null);
    }

    /* renamed from: s */
    public final void m240827s(boolean z14) {
        this.isRunning.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public final void m240828t(T t14) {
        this.targetValue.setValue(t14);
    }

    /* renamed from: u */
    public final Object m240829u(T t14, @NotNull Continuation<? super Unit> continuation) {
        Object objM240935e = C76900f1.m240935e(this.mutatorMutex, null, new b(this, t14, null), continuation, 1, null);
        return objM240935e == C23268a.m68194g() ? objM240935e : Unit.f159932a;
    }

    /* renamed from: v */
    public final Object m240830v(@NotNull Continuation<? super Unit> continuation) {
        Object objM240935e = C76900f1.m240935e(this.mutatorMutex, null, new c(this, null), continuation, 1, null);
        return objM240935e == C23268a.m68194g() ? objM240935e : Unit.f159932a;
    }

    /* renamed from: w */
    public final void m240831w(T lowerBound, T upperBound) {
        V vInvoke;
        V vInvoke2;
        if (lowerBound == null || (vInvoke = this.typeConverter.mo240839a().invoke(lowerBound)) == null) {
            vInvoke = this.negativeInfinityBounds;
        }
        if (upperBound == null || (vInvoke2 = this.typeConverter.mo240839a().invoke(upperBound)) == null) {
            vInvoke2 = this.positiveInfinityBounds;
        }
        int size = vInvoke.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            if (!(vInvoke.mo241032a(i14) <= vInvoke2.mo241032a(i14))) {
                C76904g1.m240945b("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + vInvoke + " is greater than upper bound " + vInvoke2 + " on index " + i14);
            }
        }
        this.lowerBoundVector = vInvoke;
        this.upperBoundVector = vInvoke2;
        this.upperBound = upperBound;
        this.lowerBound = lowerBound;
        if (m240825q()) {
            return;
        }
        T tM240817i = m240817i(m240822n());
        if (Intrinsics.m123810e(tM240817i, m240822n())) {
            return;
        }
        this.internalState.m240989E(tM240817i);
    }

    public /* synthetic */ C76878a(Object obj, InterfaceC76972z1 interfaceC76972z1, Object obj2, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, interfaceC76972z1, (i14 & 4) != 0 ? null : obj2, (i14 & 8) != 0 ? "Animatable" : str);
    }
}
