package zr3;

import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53513x2;
import kotlin.C76883b0;
import kotlin.C76906h;
import kotlin.C76926m;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapperFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u007f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012<\u0010\u000f\u001a8\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013Bo\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012>\b\u0002\u0010\u000f\u001a8\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0012\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010 \u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!J1\u0010\"\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#JR\u0010)\u001a\u00020\u001e*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\n2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00050\u0010H\u0002¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u00020\u001e*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010+\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106RJ\u0010\u000f\u001a8\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R/\u0010B\u001a\u0004\u0018\u00010\n2\b\u0010;\u001a\u0004\u0018\u00010\n8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006C"}, m122960d2 = {"Lzr3/e;", "Landroidx/compose/foundation/gestures/z;", "Lzr3/h;", "layoutInfo", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "springAnimationSpec", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "startIndex", "targetIndex", "snapIndex", "Lkotlin/Function1;", "maximumFlingDistance", "<init>", "(Lzr3/h;Lv/z;Lv/i;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "(Lzr3/h;Lv/z;Lv/i;Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/foundation/gestures/h0;", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/h0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "l", "(Landroidx/compose/foundation/gestures/h0;IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzr3/i;", "initialItem", "", "flingThenSpring", "n", "(Landroidx/compose/foundation/gestures/h0;Lzr3/i;IFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Landroidx/compose/foundation/gestures/h0;Lzr3/i;IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/h;", "Lv/m;", "currentItem", "pixels", "scrollBy", "p", "(Lv/h;Lzr3/i;ILkotlin/jvm/functions/Function1;)Z", "velocity", "j", "(Lv/z;FLzr3/i;)Z", "i", "(FLzr3/i;I)I", "k", "(F)F", "Lzr3/h;", "b", "Lv/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/i;", "d", "Lkotlin/jvm/functions/Function3;", "e", "Lkotlin/jvm/functions/Function1;", "<set-?>", PhoneLaunchActivity.TAG, "Ln0/i1;", "m", "()Ljava/lang/Integer;", "r", "(Ljava/lang/Integer;)V", "animationTarget", "lib_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.e */
/* loaded from: classes11.dex */
public final class C88489e implements InterfaceC1951z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC88492h layoutInfo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76970z<Float> decayAnimationSpec;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> springAnimationSpec;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function3<AbstractC88492h, Integer, Integer, Integer> snapIndex;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC88492h, Float> maximumFlingDistance;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 animationTarget;

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "dev.chrisbanes.snapper.SnapperFlingBehavior", m123675f = "SnapperFlingBehavior.kt", m123676l = {406, 416}, m123677m = "flingToIndex")
    /* renamed from: zr3.e$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f366303d;

        /* renamed from: e */
        public Object f366304e;

        /* renamed from: f */
        public int f366305f;

        /* renamed from: g */
        public float f366306g;

        /* renamed from: h */
        public /* synthetic */ Object f366307h;

        /* renamed from: j */
        public int f366309j;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f366307h = obj;
            this.f366309j |= Integer.MIN_VALUE;
            return C88489e.this.m278353l(null, 0, 0.0f, this);
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "dev.chrisbanes.snapper.SnapperFlingBehavior", m123675f = "SnapperFlingBehavior.kt", m123676l = {477}, m123677m = "performDecayFling")
    /* renamed from: zr3.e$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f366310d;

        /* renamed from: e */
        public Object f366311e;

        /* renamed from: f */
        public /* synthetic */ Object f366312f;

        /* renamed from: h */
        public int f366314h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f366312f = obj;
            this.f366314h |= Integer.MIN_VALUE;
            return C88489e.this.m278355n(null, null, 0, 0.0f, false, this);
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.e$c */
    public static final class c extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f366315d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1916h0 f366316e;

        /* renamed from: f */
        public final /* synthetic */ Ref.FloatRef f366317f;

        /* renamed from: g */
        public final /* synthetic */ C88489e f366318g;

        /* renamed from: h */
        public final /* synthetic */ boolean f366319h;

        /* renamed from: i */
        public final /* synthetic */ int f366320i;

        /* compiled from: SnapperFlingBehavior.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: zr3.e$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {
            public a(Object obj) {
                super(1, obj, InterfaceC1916h0.class, "scrollBy", "scrollBy(F)F", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f14) {
                return m278360r(f14.floatValue());
            }

            @NotNull
            /* renamed from: r */
            public final Float m278360r(float f14) {
                return Float.valueOf(((InterfaceC1916h0) this.receiver).mo6809a(f14));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0, Ref.FloatRef floatRef2, C88489e c88489e, boolean z14, int i14) {
            super(1);
            this.f366315d = floatRef;
            this.f366316e = interfaceC1916h0;
            this.f366317f = floatRef2;
            this.f366318g = c88489e;
            this.f366319h = z14;
            this.f366320i = i14;
        }

        /* renamed from: a */
        public final void m278359a(@NotNull C76906h<Float, C76926m> animateDecay) {
            Intrinsics.checkNotNullParameter(animateDecay, "$this$animateDecay");
            float fFloatValue = animateDecay.m240950e().floatValue() - this.f366315d.f160325d;
            float fMo6809a = this.f366316e.mo6809a(fFloatValue);
            this.f366315d.f160325d = animateDecay.m240950e().floatValue();
            this.f366317f.f160325d = animateDecay.m240951f().floatValue();
            if (Math.abs(fFloatValue - fMo6809a) > 0.5f) {
                animateDecay.m240946a();
            }
            SnapperLayoutItemInfo snapperLayoutItemInfoMo278326e = this.f366318g.layoutInfo.mo278326e();
            if (snapperLayoutItemInfoMo278326e == null) {
                animateDecay.m240946a();
                return;
            }
            if (animateDecay.m240953h() && this.f366319h) {
                if (animateDecay.m240951f().floatValue() > 0.0f && snapperLayoutItemInfoMo278326e.mo278336a() == this.f366320i - 1) {
                    animateDecay.m240946a();
                } else if (animateDecay.m240951f().floatValue() < 0.0f && snapperLayoutItemInfoMo278326e.mo278336a() == this.f366320i) {
                    animateDecay.m240946a();
                }
            }
            if (animateDecay.m240953h() && this.f366318g.m278356p(animateDecay, snapperLayoutItemInfoMo278326e, this.f366320i, new a(this.f366316e))) {
                animateDecay.m240946a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
            m278359a(c76906h);
            return Unit.f159932a;
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "dev.chrisbanes.snapper.SnapperFlingBehavior", m123675f = "SnapperFlingBehavior.kt", m123676l = {551}, m123677m = "performSpringFling")
    /* renamed from: zr3.e$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f366321d;

        /* renamed from: e */
        public Object f366322e;

        /* renamed from: f */
        public /* synthetic */ Object f366323f;

        /* renamed from: h */
        public int f366325h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f366323f = obj;
            this.f366325h |= Integer.MIN_VALUE;
            return C88489e.this.m278357q(null, null, 0, 0.0f, this);
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.e$e */
    public static final class e extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f366326d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1916h0 f366327e;

        /* renamed from: f */
        public final /* synthetic */ Ref.FloatRef f366328f;

        /* renamed from: g */
        public final /* synthetic */ C88489e f366329g;

        /* renamed from: h */
        public final /* synthetic */ int f366330h;

        /* compiled from: SnapperFlingBehavior.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: zr3.e$e$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {
            public a(Object obj) {
                super(1, obj, InterfaceC1916h0.class, "scrollBy", "scrollBy(F)F", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f14) {
                return m278362r(f14.floatValue());
            }

            @NotNull
            /* renamed from: r */
            public final Float m278362r(float f14) {
                return Float.valueOf(((InterfaceC1916h0) this.receiver).mo6809a(f14));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0, Ref.FloatRef floatRef2, C88489e c88489e, int i14) {
            super(1);
            this.f366326d = floatRef;
            this.f366327e = interfaceC1916h0;
            this.f366328f = floatRef2;
            this.f366329g = c88489e;
            this.f366330h = i14;
        }

        /* renamed from: a */
        public final void m278361a(@NotNull C76906h<Float, C76926m> animateTo) {
            Intrinsics.checkNotNullParameter(animateTo, "$this$animateTo");
            float fFloatValue = animateTo.m240950e().floatValue() - this.f366326d.f160325d;
            float fMo6809a = this.f366327e.mo6809a(fFloatValue);
            this.f366326d.f160325d = animateTo.m240950e().floatValue();
            this.f366328f.f160325d = animateTo.m240951f().floatValue();
            SnapperLayoutItemInfo snapperLayoutItemInfoMo278326e = this.f366329g.layoutInfo.mo278326e();
            if (snapperLayoutItemInfoMo278326e == null) {
                animateTo.m240946a();
            } else if (this.f366329g.m278356p(animateTo, snapperLayoutItemInfoMo278326e, this.f366330h, new a(this.f366327e))) {
                animateTo.m240946a();
            } else if (Math.abs(fFloatValue - fMo6809a) > 0.5f) {
                animateTo.m240946a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
            m278361a(c76906h);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C88489e(AbstractC88492h abstractC88492h, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, Function3<? super AbstractC88492h, ? super Integer, ? super Integer, Integer> function3, Function1<? super AbstractC88492h, Float> function1) {
        this.layoutInfo = abstractC88492h;
        this.decayAnimationSpec = interfaceC76970z;
        this.springAnimationSpec = interfaceC76910i;
        this.snapIndex = function3;
        this.maximumFlingDistance = function1;
        this.animationTarget = C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: o */
    public static /* synthetic */ Object m278349o(C88489e c88489e, InterfaceC1916h0 interfaceC1916h0, SnapperLayoutItemInfo snapperLayoutItemInfo, int i14, float f14, boolean z14, Continuation continuation, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            z14 = true;
        }
        return c88489e.m278355n(interfaceC1916h0, snapperLayoutItemInfo, i14, f14, z14, continuation);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1951z
    /* renamed from: a */
    public Object mo6942a(@NotNull InterfaceC1916h0 interfaceC1916h0, float f14, @NotNull Continuation<? super Float> continuation) {
        if (!this.layoutInfo.mo278323b() || !this.layoutInfo.mo278322a()) {
            return Boxing.m123671c(f14);
        }
        C88494j c88494j = C88494j.f366338a;
        float fFloatValue = this.maximumFlingDistance.invoke(this.layoutInfo).floatValue();
        if (fFloatValue <= 0.0f) {
            throw new IllegalArgumentException("Distance returned by maximumFlingDistance should be greater than 0");
        }
        SnapperLayoutItemInfo snapperLayoutItemInfoMo278326e = this.layoutInfo.mo278326e();
        if (snapperLayoutItemInfoMo278326e == null) {
            return Boxing.m123671c(f14);
        }
        int iIntValue = this.snapIndex.invoke(this.layoutInfo, Boxing.m123672d(f14 < 0.0f ? snapperLayoutItemInfoMo278326e.mo278336a() + 1 : snapperLayoutItemInfoMo278326e.mo278336a()), Boxing.m123672d(this.layoutInfo.mo278324c(f14, this.decayAnimationSpec, fFloatValue))).intValue();
        if (iIntValue < 0 || iIntValue >= this.layoutInfo.mo278329h()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return m278353l(interfaceC1916h0, iIntValue, f14, continuation);
    }

    /* renamed from: i */
    public final int m278350i(float initialVelocity, SnapperLayoutItemInfo currentItem, int targetIndex) {
        if (initialVelocity > 0.0f && currentItem.mo278336a() >= targetIndex) {
            return this.layoutInfo.mo278325d(currentItem.mo278336a());
        }
        if (initialVelocity >= 0.0f || currentItem.mo278336a() > targetIndex - 1) {
            return 0;
        }
        return this.layoutInfo.mo278325d(currentItem.mo278336a() + 1);
    }

    /* renamed from: j */
    public final boolean m278351j(InterfaceC76970z<Float> interfaceC76970z, float f14, SnapperLayoutItemInfo snapperLayoutItemInfo) {
        if (Math.abs(f14) < 0.5f) {
            return false;
        }
        float fM240851a = C76883b0.m240851a(interfaceC76970z, 0.0f, f14);
        C88494j c88494j = C88494j.f366338a;
        return f14 < 0.0f ? fM240851a <= ((float) this.layoutInfo.mo278325d(snapperLayoutItemInfo.mo278336a())) : fM240851a >= ((float) this.layoutInfo.mo278325d(snapperLayoutItemInfo.mo278336a() + 1));
    }

    /* renamed from: k */
    public final float m278352k(float velocity) {
        if ((velocity >= 0.0f || this.layoutInfo.mo278323b()) && (velocity <= 0.0f || this.layoutInfo.mo278322a())) {
            return 0.0f;
        }
        return velocity;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m278353l(androidx.compose.foundation.gestures.InterfaceC1916h0 r12, int r13, float r14, kotlin.coroutines.Continuation<? super java.lang.Float> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr3.C88489e.m278353l(androidx.compose.foundation.gestures.h0, int, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final Integer m278354m() {
        return (Integer) this.animationTarget.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m278355n(androidx.compose.foundation.gestures.InterfaceC1916h0 r19, zr3.SnapperLayoutItemInfo r20, int r21, float r22, boolean r23, kotlin.coroutines.Continuation<? super java.lang.Float> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr3.C88489e.m278355n(androidx.compose.foundation.gestures.h0, zr3.i, int, float, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: p */
    public final boolean m278356p(C76906h<Float, C76926m> c76906h, SnapperLayoutItemInfo snapperLayoutItemInfo, int i14, Function1<? super Float, Float> function1) {
        C88494j c88494j = C88494j.f366338a;
        int iM278350i = m278350i(c76906h.m240951f().floatValue(), snapperLayoutItemInfo, i14);
        if (iM278350i == 0) {
            return false;
        }
        function1.invoke(Float.valueOf(iM278350i));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m278357q(androidx.compose.foundation.gestures.InterfaceC1916h0 r22, zr3.SnapperLayoutItemInfo r23, int r24, float r25, kotlin.coroutines.Continuation<? super java.lang.Float> r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zr3.C88489e.m278357q(androidx.compose.foundation.gestures.h0, zr3.i, int, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: r */
    public final void m278358r(Integer num) {
        this.animationTarget.setValue(num);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C88489e(@NotNull AbstractC88492h layoutInfo, @NotNull InterfaceC76970z<Float> decayAnimationSpec, @NotNull InterfaceC76910i<Float> springAnimationSpec, @NotNull Function3<? super AbstractC88492h, ? super Integer, ? super Integer, Integer> snapIndex) {
        this(layoutInfo, decayAnimationSpec, springAnimationSpec, snapIndex, C88490f.f366331a.m278363a());
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        Intrinsics.checkNotNullParameter(decayAnimationSpec, "decayAnimationSpec");
        Intrinsics.checkNotNullParameter(springAnimationSpec, "springAnimationSpec");
        Intrinsics.checkNotNullParameter(snapIndex, "snapIndex");
    }
}
