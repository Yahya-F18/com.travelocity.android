package p305i0;

import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p437n2.C53612b;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84146z;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84138x;

/* compiled from: RippleAnimation.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0012\u001a\u00020\n*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0015\u0010\fR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R+\u0010/\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.R+\u00101\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b&\u0010,\"\u0004\b0\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m122960d2 = {"Li0/h;", "", "Ld1/g;", "origin", "", "radius", "", "bounded", "<init>", "(Ld1/g;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "()V", "Lf1/f;", "Landroidx/compose/ui/graphics/Color;", "color", "e", "(Lf1/f;J)V", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/g;", "b", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "Ljava/lang/Float;", "startRadius", "targetCenter", "Lv/a;", "Lv/m;", "Lv/a;", "animatedAlpha", "animatedRadiusPercent", "animatedCenterPercent", "Lxv3/x;", "i", "Lxv3/x;", "finishSignalDeferred", "<set-?>", "j", "Ln0/i1;", "()Z", "l", "(Z)V", "finishedFadingIn", "k", "finishRequested", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.h */
/* loaded from: classes.dex */
public final class C33427h {

    /* renamed from: a, reason: from kotlin metadata */
    public C21061g origin;

    /* renamed from: b, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: d, reason: from kotlin metadata */
    public Float startRadius;

    /* renamed from: e, reason: from kotlin metadata */
    public C21061g targetCenter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatedAlpha;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatedRadiusPercent;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatedCenterPercent;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84138x<Unit> finishSignalDeferred;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 finishedFadingIn;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 finishRequested;

    /* compiled from: RippleAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation", m123675f = "RippleAnimation.kt", m123676l = {77, 79, 80}, m123677m = "animate")
    /* renamed from: i0.h$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f126114d;

        /* renamed from: e */
        public /* synthetic */ Object f126115e;

        /* renamed from: g */
        public int f126117g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f126115e = obj;
            this.f126117g |= Integer.MIN_VALUE;
            return C33427h.this.m99056d(this);
        }
    }

    /* compiled from: RippleAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2", m123675f = "RippleAnimation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i0.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f126118d;

        /* renamed from: e */
        public /* synthetic */ Object f126119e;

        /* compiled from: RippleAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$1", m123675f = "RippleAnimation.kt", m123676l = {86}, m123677m = "invokeSuspend")
        /* renamed from: i0.h$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f126121d;

            /* renamed from: e */
            public final /* synthetic */ C33427h f126122e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C33427h c33427h, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f126122e = c33427h;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f126122e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f126121d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a c76878a = this.f126122e.animatedAlpha;
                    Float fM123671c = Boxing.m123671c(1.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(75, 0, C76927m0.m241043e(), 2, null);
                    this.f126121d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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

        /* compiled from: RippleAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$2", m123675f = "RippleAnimation.kt", m123676l = {92}, m123677m = "invokeSuspend")
        /* renamed from: i0.h$b$b, reason: collision with other inner class name */
        public static final class C89774b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f126123d;

            /* renamed from: e */
            public final /* synthetic */ C33427h f126124e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89774b(C33427h c33427h, Continuation<? super C89774b> continuation) {
                super(2, continuation);
                this.f126124e = c33427h;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89774b(this.f126124e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f126123d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a c76878a = this.f126124e.animatedRadiusPercent;
                    Float fM123671c = Boxing.m123671c(1.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(225, 0, C76927m0.m241042d(), 2, null);
                    this.f126123d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
                return ((C89774b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: RippleAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$3", m123675f = "RippleAnimation.kt", m123676l = {98}, m123677m = "invokeSuspend")
        /* renamed from: i0.h$b$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f126125d;

            /* renamed from: e */
            public final /* synthetic */ C33427h f126126e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C33427h c33427h, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f126126e = c33427h;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f126126e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f126125d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a c76878a = this.f126126e.animatedCenterPercent;
                    Float fM123671c = Boxing.m123671c(1.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(225, 0, C76927m0.m241043e(), 2, null);
                    this.f126125d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C33427h.this.new b(continuation);
            bVar.f126119e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f126118d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f126119e;
            C84086k.m264625d(interfaceC84103o0, null, null, new a(C33427h.this, null), 3, null);
            C84086k.m264625d(interfaceC84103o0, null, null, new C89774b(C33427h.this, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new c(C33427h.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RippleAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation$fadeOut$2", m123675f = "RippleAnimation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i0.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f126127d;

        /* renamed from: e */
        public /* synthetic */ Object f126128e;

        /* compiled from: RippleAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.ripple.RippleAnimation$fadeOut$2$1", m123675f = "RippleAnimation.kt", m123676l = {109}, m123677m = "invokeSuspend")
        /* renamed from: i0.h$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f126130d;

            /* renamed from: e */
            public final /* synthetic */ C33427h f126131e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C33427h c33427h, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f126131e = c33427h;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f126131e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f126130d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a c76878a = this.f126131e.animatedAlpha;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(150, 0, C76927m0.m241043e(), 2, null);
                    this.f126130d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = C33427h.this.new c(continuation);
            cVar.f126128e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f126127d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return C84086k.m264625d((InterfaceC84103o0) this.f126128e, null, null, new a(C33427h.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C33427h(C21061g c21061g, float f14, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c21061g, f14, z14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r6.m99059g(r0) != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m99056d(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p305i0.C33427h.a
            if (r0 == 0) goto L13
            r0 = r7
            i0.h$a r0 = (p305i0.C33427h.a) r0
            int r1 = r0.f126117g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f126117g = r1
            goto L18
        L13:
            i0.h$a r0 = new i0.h$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f126115e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f126117g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.m122984b(r7)
            goto L71
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.f126114d
            i0.h r6 = (p305i0.C33427h) r6
            kotlin.ResultKt.m122984b(r7)
            goto L65
        L3f:
            java.lang.Object r6 = r0.f126114d
            i0.h r6 = (p305i0.C33427h) r6
            kotlin.ResultKt.m122984b(r7)
            goto L55
        L47:
            kotlin.ResultKt.m122984b(r7)
            r0.f126114d = r6
            r0.f126117g = r5
            java.lang.Object r7 = r6.m99058f(r0)
            if (r7 != r1) goto L55
            goto L70
        L55:
            r6.m99064l(r5)
            xv3.x<kotlin.Unit> r7 = r6.finishSignalDeferred
            r0.f126114d = r6
            r0.f126117g = r4
            java.lang.Object r7 = r7.mo264749l(r0)
            if (r7 != r1) goto L65
            goto L70
        L65:
            r7 = 0
            r0.f126114d = r7
            r0.f126117g = r3
            java.lang.Object r6 = r6.m99059g(r0)
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p305i0.C33427h.m99056d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final void m99057e(@NotNull InterfaceC26244f interfaceC26244f, long j14) {
        if (this.startRadius == null) {
            this.startRadius = Float.valueOf(C33428i.m99066b(interfaceC26244f.mo77893d()));
        }
        if (this.origin == null) {
            this.origin = C21061g.m61887d(interfaceC26244f.mo77895v0());
        }
        if (this.targetCenter == null) {
            this.targetCenter = C21061g.m61887d(C21062h.m61909a(C21067m.m61968i(interfaceC26244f.mo77893d()) / 2.0f, C21067m.m61966g(interfaceC26244f.mo77893d()) / 2.0f));
        }
        float fFloatValue = (!m99061i() || m99062j()) ? this.animatedAlpha.m240822n().floatValue() : 1.0f;
        Float f14 = this.startRadius;
        Intrinsics.m123812g(f14);
        float fM168073b = C53612b.m168073b(f14.floatValue(), this.radius, this.animatedRadiusPercent.m240822n().floatValue());
        C21061g c21061g = this.origin;
        Intrinsics.m123812g(c21061g);
        float fM61896m = C21061g.m61896m(c21061g.getPackedValue());
        C21061g c21061g2 = this.targetCenter;
        Intrinsics.m123812g(c21061g2);
        float fM168073b2 = C53612b.m168073b(fM61896m, C21061g.m61896m(c21061g2.getPackedValue()), this.animatedCenterPercent.m240822n().floatValue());
        C21061g c21061g3 = this.origin;
        Intrinsics.m123812g(c21061g3);
        float fM61897n = C21061g.m61897n(c21061g3.getPackedValue());
        C21061g c21061g4 = this.targetCenter;
        Intrinsics.m123812g(c21061g4);
        long jM61909a = C21062h.m61909a(fM168073b2, C53612b.m168073b(fM61897n, C21061g.m61897n(c21061g4.getPackedValue()), this.animatedCenterPercent.m240822n().floatValue()));
        long jM13120n = Color.m13120n(j14, Color.m13123q(j14) * fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.bounded) {
            InterfaceC26244f.m77887a1(interfaceC26244f, jM13120n, fM168073b, jM61909a, 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
            return;
        }
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d());
        float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
        int iM13369b = C3182i0.INSTANCE.m13369b();
        InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            drawContext.getTransform().mo77867a(0.0f, 0.0f, fM61968i, fM61966g, iM13369b);
            InterfaceC26244f.m77887a1(interfaceC26244f, jM13120n, fM168073b, jM61909a, 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        } finally {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        }
    }

    /* renamed from: f */
    public final Object m99058f(Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new b(null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: g */
    public final Object m99059g(Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new c(null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: h */
    public final void m99060h() {
        m99063k(true);
        this.finishSignalDeferred.mo264754A(Unit.f159932a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final boolean m99061i() {
        return ((Boolean) this.finishRequested.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final boolean m99062j() {
        return ((Boolean) this.finishedFadingIn.getValue()).booleanValue();
    }

    /* renamed from: k */
    public final void m99063k(boolean z14) {
        this.finishRequested.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public final void m99064l(boolean z14) {
        this.finishedFadingIn.setValue(Boolean.valueOf(z14));
    }

    public C33427h(C21061g c21061g, float f14, boolean z14) {
        this.origin = c21061g;
        this.radius = f14;
        this.bounded = z14;
        this.animatedAlpha = C76882b.m240842b(0.0f, 0.0f, 2, null);
        this.animatedRadiusPercent = C76882b.m240842b(0.0f, 0.0f, 2, null);
        this.animatedCenterPercent = C76882b.m240842b(0.0f, 0.0f, 2, null);
        this.finishSignalDeferred = C84146z.m264772a(null);
        Boolean bool = Boolean.FALSE;
        this.finishedFadingIn = C53513x2.m167685f(bool, null, 2, null);
        this.finishRequested = C53513x2.m167685f(bool, null, 2, null);
    }
}
