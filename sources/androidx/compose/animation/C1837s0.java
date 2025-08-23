package androidx.compose.animation;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import kotlin.AnimationResult;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76885b2;
import kotlin.C76930n;
import kotlin.EnumC76894e;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42769r;
import p396l2.C42770s;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AnimationModifier.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001:\u0001HB[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J&\u0010\u001b\u001a\u00020\u0018*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010\u001eR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,RT\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00105\u001a\u00020\u00038\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b3\u00104R*\u0010:\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00168\u0002@BX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b7\u00104\"\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R/\u0010G\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006I"}, m122960d2 = {"Landroidx/compose/animation/s0;", "Landroidx/compose/animation/c0;", "Lv/i;", "Ll2/r;", "animationSpec", "Landroidx/compose/ui/c;", "alignment", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startSize", "endSize", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lv/i;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function2;)V", "onReset", "()V", "onAttach", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "targetSize", "H1", "(J)J", "default", "R1", "d", "Lv/i;", "K1", "()Lv/i;", "O1", "(Lv/i;)V", "e", "Landroidx/compose/ui/c;", "I1", "()Landroidx/compose/ui/c;", "M1", "(Landroidx/compose/ui/c;)V", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function2;", "L1", "()Lkotlin/jvm/functions/Function2;", "P1", "(Lkotlin/jvm/functions/Function2;)V", "g", "J", "lookaheadSize", "value", "h", "Q1", "(J)V", "lookaheadConstraints", "", "i", "Z", "lookaheadConstraintsAvailable", "Landroidx/compose/animation/s0$a;", "<set-?>", "j", "Ln0/i1;", "J1", "()Landroidx/compose/animation/s0$a;", "N1", "(Landroidx/compose/animation/s0$a;)V", "animData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.s0 */
/* loaded from: classes.dex */
public final class C1837s0 extends AbstractC1805c0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC76910i<C42769r> animationSpec;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3070c alignment;

    /* renamed from: f, reason: from kotlin metadata */
    public Function2<? super C42769r, ? super C42769r, Unit> listener;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean lookaheadConstraintsAvailable;

    /* renamed from: g, reason: from kotlin metadata */
    public long lookaheadSize = C1817i.m6415c();

    /* renamed from: h, reason: from kotlin metadata */
    public long lookaheadConstraints = C42754c.m134740b(0, 0, 0, 0, 15, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 animData = C53513x2.m167685f(null, null, 2, null);

    /* compiled from: AnimationModifier.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R(\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/animation/s0$a;", "", "Lv/a;", "Ll2/r;", "Lv/n;", "anim", "startSize", "<init>", "(Lv/a;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/a;", "()Lv/a;", "b", "J", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)V", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.s0$a, reason: from toString */
    public static final /* data */ class AnimData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final C76878a<C42769r, C76930n> anim;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public long startSize;

        public /* synthetic */ AnimData(C76878a c76878a, long j14, DefaultConstructorMarker defaultConstructorMarker) {
            this(c76878a, j14);
        }

        @NotNull
        /* renamed from: a */
        public final C76878a<C42769r, C76930n> m6573a() {
            return this.anim;
        }

        /* renamed from: b, reason: from getter */
        public final long getStartSize() {
            return this.startSize;
        }

        /* renamed from: c */
        public final void m6575c(long j14) {
            this.startSize = j14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) other;
            return Intrinsics.m123810e(this.anim, animData.anim) && C42769r.m134844e(this.startSize, animData.startSize);
        }

        public int hashCode() {
            return (this.anim.hashCode() * 31) + C42769r.m134847h(this.startSize);
        }

        @NotNull
        public String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) C42769r.m134848i(this.startSize)) + ')';
        }

        public AnimData(C76878a<C42769r, C76930n> c76878a, long j14) {
            this.anim = c76878a;
            this.startSize = j14;
        }
    }

    /* compiled from: AnimationModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", m123675f = "AnimationModifier.kt", m123676l = {228}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.animation.s0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f8946d;

        /* renamed from: e */
        public final /* synthetic */ AnimData f8947e;

        /* renamed from: f */
        public final /* synthetic */ long f8948f;

        /* renamed from: g */
        public final /* synthetic */ C1837s0 f8949g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AnimData animData, long j14, C1837s0 c1837s0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8947e = animData;
            this.f8948f = j14;
            this.f8949g = c1837s0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f8947e, this.f8948f, this.f8949g, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            b bVar;
            Function2<C42769r, C42769r, Unit> function2M6567L1;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f8946d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<C42769r, C76930n> c76878aM6573a = this.f8947e.m6573a();
                C42769r c42769rM134841b = C42769r.m134841b(this.f8948f);
                InterfaceC76910i<C42769r> interfaceC76910iM6566K1 = this.f8949g.m6566K1();
                this.f8946d = 1;
                bVar = this;
                obj = C76878a.m240813g(c76878aM6573a, c42769rM134841b, interfaceC76910iM6566K1, null, null, bVar, 12, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                bVar = this;
            }
            AnimationResult animationResult = (AnimationResult) obj;
            if (animationResult.getEndReason() == EnumC76894e.Finished && (function2M6567L1 = bVar.f8949g.m6567L1()) != 0) {
                function2M6567L1.invoke(C42769r.m134841b(bVar.f8947e.getStartSize()), animationResult.m240943b().getValue());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnimationModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s0$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ long f8951e;

        /* renamed from: f */
        public final /* synthetic */ int f8952f;

        /* renamed from: g */
        public final /* synthetic */ int f8953g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3327m0 f8954h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f8955i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, int i14, int i15, InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f8951e = j14;
            this.f8952f = i14;
            this.f8953g = i15;
            this.f8954h = interfaceC3327m0;
            this.f8955i = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m6576a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14005k(aVar, this.f8955i, C1837s0.this.getAlignment().mo12797a(this.f8951e, C42770s.m134851a(this.f8952f, this.f8953g), this.f8954h.getLayoutDirection()), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6576a(aVar);
            return Unit.f159932a;
        }
    }

    public C1837s0(@NotNull InterfaceC76910i<C42769r> interfaceC76910i, @NotNull InterfaceC3070c interfaceC3070c, Function2<? super C42769r, ? super C42769r, Unit> function2) {
        this.animationSpec = interfaceC76910i;
        this.alignment = interfaceC3070c;
        this.listener = function2;
    }

    /* renamed from: Q1 */
    private final void m6562Q1(long j14) {
        this.lookaheadConstraints = j14;
        this.lookaheadConstraintsAvailable = true;
    }

    /* renamed from: H1 */
    public final long m6563H1(long targetSize) {
        AnimData animDataM6565J1 = m6565J1();
        if (animDataM6565J1 != null) {
            boolean z14 = (C42769r.m134844e(targetSize, animDataM6565J1.m6573a().m240822n().getPackedValue()) || animDataM6565J1.m6573a().m240825q()) ? false : true;
            if (!C42769r.m134844e(targetSize, animDataM6565J1.m6573a().m240820l().getPackedValue()) || z14) {
                animDataM6565J1.m6575c(animDataM6565J1.m6573a().m240822n().getPackedValue());
                C84086k.m264625d(getCoroutineScope(), null, null, new b(animDataM6565J1, targetSize, this, null), 3, null);
            }
        } else {
            animDataM6565J1 = new AnimData(new C76878a(C42769r.m134841b(targetSize), C76885b2.m240867j(C42769r.INSTANCE), C42769r.m134841b(C42770s.m134851a(1, 1)), null, 8, null), targetSize, null);
        }
        m6569N1(animDataM6565J1);
        return animDataM6565J1.m6573a().m240822n().getPackedValue();
    }

    @NotNull
    /* renamed from: I1, reason: from getter */
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J1 */
    public final AnimData m6565J1() {
        return (AnimData) this.animData.getValue();
    }

    @NotNull
    /* renamed from: K1 */
    public final InterfaceC76910i<C42769r> m6566K1() {
        return this.animationSpec;
    }

    /* renamed from: L1 */
    public final Function2<C42769r, C42769r, Unit> m6567L1() {
        return this.listener;
    }

    /* renamed from: M1 */
    public final void m6568M1(@NotNull InterfaceC3070c interfaceC3070c) {
        this.alignment = interfaceC3070c;
    }

    /* renamed from: N1 */
    public final void m6569N1(AnimData animData) {
        this.animData.setValue(animData);
    }

    /* renamed from: O1 */
    public final void m6570O1(@NotNull InterfaceC76910i<C42769r> interfaceC76910i) {
        this.animationSpec = interfaceC76910i;
    }

    /* renamed from: P1 */
    public final void m6571P1(Function2<? super C42769r, ? super C42769r, Unit> function2) {
        this.listener = function2;
    }

    /* renamed from: R1 */
    public final long m6572R1(long j14) {
        return this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j14;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0;
        long jM134744f;
        if (interfaceC3327m0.mo8220N0()) {
            m6562Q1(j14);
            abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        } else {
            abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(m6572R1(j14));
        }
        AbstractC3298c1 abstractC3298c1 = abstractC3298c1Mo14089Y0;
        long jM134851a = C42770s.m134851a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        if (interfaceC3327m0.mo8220N0()) {
            this.lookaheadSize = jM134851a;
            jM134744f = jM134851a;
        } else {
            jM134744f = C42754c.m134744f(j14, m6563H1(C1817i.m6416d(this.lookaheadSize) ? this.lookaheadSize : jM134851a));
        }
        int iM134846g = C42769r.m134846g(jM134744f);
        int iM134845f = C42769r.m134845f(jM134744f);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134846g, iM134845f, null, new c(jM134851a, iM134846g, iM134845f, interfaceC3327m0, abstractC3298c1), 4, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        super.onAttach();
        this.lookaheadSize = C1817i.m6415c();
        this.lookaheadConstraintsAvailable = false;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onReset() {
        super.onReset();
        m6569N1(null);
    }
}
