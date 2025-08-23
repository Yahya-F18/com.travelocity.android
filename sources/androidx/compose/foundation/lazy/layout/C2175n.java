package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76885b2;
import kotlin.C76926m;
import kotlin.C76930n;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42766o;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LazyLayoutItemAnimation.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 E2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00108\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00101\"\u0004\b6\u00107R+\u0010<\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00101\"\u0004\b;\u00107R+\u0010@\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u00104\u001a\u0004\b>\u00101\"\u0004\b?\u00107R+\u0010C\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u00104\u001a\u0004\bA\u00101\"\u0004\bB\u00107R(\u0010H\u001a\u00020\r8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0014\u0010D\u001a\u0004\bE\u0010F\"\u0004\bD\u0010GR(\u0010K\u001a\u00020\r8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0011\u0010D\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010GR(\u0010P\u001a\u0004\u0018\u00010L2\b\u0010-\u001a\u0004\u0018\u00010L8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010M\u001a\u0004\bN\u0010OR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010SR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020U0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010SR1\u0010Z\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r8F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bW\u00104\u001a\u0004\bX\u0010F\"\u0004\bY\u0010GR(\u0010\\\u001a\u00020\r8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bX\u0010D\u001a\u0004\bW\u0010F\"\u0004\b[\u0010G\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006]"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/n;", "", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Lkotlin/Function0;", "", "onLayerPropertyChanged", "<init>", "(Lxv3/o0;Landroidx/compose/ui/graphics/x0;Lkotlin/jvm/functions/Function0;)V", "n", "()V", "Ll2/n;", "delta", "", "isMovingAway", "m", "(JZ)V", "k", "l", "y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/o0;", "b", "Landroidx/compose/ui/graphics/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "Lv/n0;", "", "d", "Lv/n0;", "getFadeInSpec", "()Lv/n0;", "C", "(Lv/n0;)V", "fadeInSpec", "e", "getPlacementSpec", "I", "placementSpec", PhoneLaunchActivity.TAG, "getFadeOutSpec", "D", "fadeOutSpec", "<set-?>", "g", "Z", "x", "()Z", "isRunningMovingAwayAnimation", "h", "Ln0/i1;", "w", "G", "(Z)V", "isPlacementAnimationInProgress", "i", "t", "z", "isAppearanceAnimationInProgress", "j", Defaults.ABLY_VERSION_PARAM, "B", "isDisappearanceAnimationInProgress", "u", "A", "isDisappearanceAnimationFinished", "J", "s", "()J", "(J)V", "rawOffset", "o", "E", "finalOffset", "Lg1/c;", "Lg1/c;", "p", "()Lg1/c;", "layer", "Lv/a;", "Lv/n;", "Lv/a;", "placementDeltaAnimation", "Lv/m;", "visibilityAnimation", "q", "r", "H", "placementDelta", "F", "lookaheadOffset", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.n */
/* loaded from: classes.dex */
public final class C2175n {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t */
    public static final int f10869t = 8;

    /* renamed from: u */
    public static final long f10870u = C42766o.m134819a(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC3241x0 graphicsContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onLayerPropertyChanged;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC76931n0<Float> fadeInSpec;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC76931n0<C42765n> placementSpec;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC76931n0<Float> fadeOutSpec;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isRunningMovingAwayAnimation;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isPlacementAnimationInProgress;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isAppearanceAnimationInProgress;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isDisappearanceAnimationInProgress;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isDisappearanceAnimationFinished;

    /* renamed from: l, reason: from kotlin metadata */
    public long rawOffset;

    /* renamed from: m, reason: from kotlin metadata */
    public long finalOffset;

    /* renamed from: n, reason: from kotlin metadata */
    public C28691c layer;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C76878a<C42765n, C76930n> placementDeltaAnimation;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> visibilityAnimation;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 placementDelta;

    /* renamed from: r, reason: from kotlin metadata */
    public long lookaheadOffset;

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/n$a;", "", "<init>", "()V", "Ll2/n;", "NotInitialized", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.layout.n$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m8150a() {
            return C2175n.f10870u;
        }

        public Companion() {
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {182}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10889d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10889d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2175n.this.visibilityAnimation;
                Float fM123671c = Boxing.m123671c(1.0f);
                this.f10889d = 1;
                if (c76878a.m240829u(fM123671c, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {195, 197}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10891d;

        /* renamed from: e */
        public final /* synthetic */ boolean f10892e;

        /* renamed from: f */
        public final /* synthetic */ C2175n f10893f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76931n0<Float> f10894g;

        /* renamed from: h */
        public final /* synthetic */ C28691c f10895h;

        /* compiled from: LazyLayoutItemAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/a;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.n$c$a */
        public static final class a extends Lambda implements Function1<C76878a<Float, C76926m>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C28691c f10896d;

            /* renamed from: e */
            public final /* synthetic */ C2175n f10897e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C28691c c28691c, C2175n c2175n) {
                super(1);
                this.f10896d = c28691c;
                this.f10897e = c2175n;
            }

            /* renamed from: a */
            public final void m8151a(@NotNull C76878a<Float, C76926m> c76878a) {
                this.f10896d.m85475J(c76878a.m240822n().floatValue());
                this.f10897e.onLayerPropertyChanged.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76878a<Float, C76926m> c76878a) {
                m8151a(c76878a);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, C2175n c2175n, InterfaceC76931n0<Float> interfaceC76931n0, C28691c c28691c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10892e = z14;
            this.f10893f = c2175n;
            this.f10894g = interfaceC76931n0;
            this.f10895h = c28691c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f10892e, this.f10893f, this.f10894g, this.f10895h, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|33|(1:(1:(4:6|7|25|26)(2:10|11))(1:12))(6:14|36|15|(3:17|(0)|24)|31|32)|20|21|34|22|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
        
            if (kotlin.C76878a.m240813g(r4, r5, r6, null, r8, r9, 4, null) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
        
            r0 = th;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) throws java.lang.Throwable {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f10891d
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                kotlin.ResultKt.m122984b(r13)     // Catch: java.lang.Throwable -> L14
                r9 = r12
                goto L63
            L14:
                r0 = move-exception
                r13 = r0
                r9 = r12
                goto L71
            L18:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L20:
                kotlin.ResultKt.m122984b(r13)     // Catch: java.lang.Throwable -> L14
                goto L3f
            L24:
                kotlin.ResultKt.m122984b(r13)
                boolean r13 = r12.f10892e     // Catch: java.lang.Throwable -> L6e
                if (r13 == 0) goto L3f
                androidx.compose.foundation.lazy.layout.n r13 = r12.f10893f     // Catch: java.lang.Throwable -> L14
                v.a r13 = androidx.compose.foundation.lazy.layout.C2175n.m8117d(r13)     // Catch: java.lang.Throwable -> L14
                r1 = 0
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)     // Catch: java.lang.Throwable -> L14
                r12.f10891d = r4     // Catch: java.lang.Throwable -> L14
                java.lang.Object r13 = r13.m240829u(r1, r12)     // Catch: java.lang.Throwable -> L14
                if (r13 != r0) goto L3f
                goto L62
            L3f:
                androidx.compose.foundation.lazy.layout.n r13 = r12.f10893f     // Catch: java.lang.Throwable -> L6e
                v.a r4 = androidx.compose.foundation.lazy.layout.C2175n.m8117d(r13)     // Catch: java.lang.Throwable -> L6e
                r13 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r13)     // Catch: java.lang.Throwable -> L6e
                v.n0<java.lang.Float> r6 = r12.f10894g     // Catch: java.lang.Throwable -> L6e
                androidx.compose.foundation.lazy.layout.n$c$a r8 = new androidx.compose.foundation.lazy.layout.n$c$a     // Catch: java.lang.Throwable -> L6e
                g1.c r13 = r12.f10895h     // Catch: java.lang.Throwable -> L6e
                androidx.compose.foundation.lazy.layout.n r1 = r12.f10893f     // Catch: java.lang.Throwable -> L6e
                r8.<init>(r13, r1)     // Catch: java.lang.Throwable -> L6e
                r12.f10891d = r3     // Catch: java.lang.Throwable -> L6e
                r7 = 0
                r10 = 4
                r11 = 0
                r9 = r12
                java.lang.Object r12 = kotlin.C76878a.m240813g(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6b
                if (r12 != r0) goto L63
            L62:
                return r0
            L63:
                androidx.compose.foundation.lazy.layout.n r12 = r9.f10893f
                androidx.compose.foundation.lazy.layout.C2175n.m8118e(r12, r2)
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            L6b:
                r0 = move-exception
            L6c:
                r13 = r0
                goto L71
            L6e:
                r0 = move-exception
                r9 = r12
                goto L6c
            L71:
                androidx.compose.foundation.lazy.layout.n r12 = r9.f10893f
                androidx.compose.foundation.lazy.layout.C2175n.m8118e(r12, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.C2175n.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {216}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10898d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76931n0<Float> f10900f;

        /* renamed from: g */
        public final /* synthetic */ C28691c f10901g;

        /* compiled from: LazyLayoutItemAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/a;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.n$d$a */
        public static final class a extends Lambda implements Function1<C76878a<Float, C76926m>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C28691c f10902d;

            /* renamed from: e */
            public final /* synthetic */ C2175n f10903e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C28691c c28691c, C2175n c2175n) {
                super(1);
                this.f10902d = c28691c;
                this.f10903e = c2175n;
            }

            /* renamed from: a */
            public final void m8152a(@NotNull C76878a<Float, C76926m> c76878a) {
                this.f10902d.m85475J(c76878a.m240822n().floatValue());
                this.f10903e.onLayerPropertyChanged.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76878a<Float, C76926m> c76878a) {
                m8152a(c76878a);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC76931n0<Float> interfaceC76931n0, C28691c c28691c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f10900f = interfaceC76931n0;
            this.f10901g = c28691c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new d(this.f10900f, this.f10901g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            d dVar;
            Throwable th4;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10898d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                try {
                    C76878a c76878a = C2175n.this.visibilityAnimation;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    InterfaceC76931n0<Float> interfaceC76931n0 = this.f10900f;
                    a aVar = new a(this.f10901g, C2175n.this);
                    this.f10898d = 1;
                    dVar = this;
                    try {
                        if (C76878a.m240813g(c76878a, fM123671c, interfaceC76931n0, null, aVar, dVar, 4, null) == objM68194g) {
                            return objM68194g;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        th4 = th;
                        C2175n.this.m8125B(false);
                        throw th4;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    dVar = this;
                    th4 = th;
                    C2175n.this.m8125B(false);
                    throw th4;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.m122984b(obj);
                    dVar = this;
                } catch (Throwable th7) {
                    th4 = th7;
                    dVar = this;
                    C2175n.this.m8125B(false);
                    throw th4;
                }
            }
            C2175n.this.m8124A(true);
            C2175n.this.m8125B(false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {151, 158}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f10904d;

        /* renamed from: e */
        public int f10905e;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76931n0<C42765n> f10907g;

        /* renamed from: h */
        public final /* synthetic */ long f10908h;

        /* compiled from: LazyLayoutItemAnimation.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/a;", "Ll2/n;", "Lv/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.n$e$a */
        public static final class a extends Lambda implements Function1<C76878a<C42765n, C76930n>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2175n f10909d;

            /* renamed from: e */
            public final /* synthetic */ long f10910e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2175n c2175n, long j14) {
                super(1);
                this.f10909d = c2175n;
                this.f10910e = j14;
            }

            /* renamed from: a */
            public final void m8153a(@NotNull C76878a<C42765n, C76930n> c76878a) {
                this.f10909d.m8131H(C42765n.m134813m(c76878a.m240822n().getPackedValue(), this.f10910e));
                this.f10909d.onLayerPropertyChanged.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76878a<C42765n, C76930n> c76878a) {
                m8153a(c76878a);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC76931n0<C42765n> interfaceC76931n0, long j14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f10907g = interfaceC76931n0;
            this.f10908h = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new e(this.f10907g, this.f10908h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
        
            if (kotlin.C76878a.m240813g(r12, r4, r5, null, r7, r8, 4, null) != r0) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f10905e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.m122984b(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r8 = r11
                goto Lac
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1c:
                java.lang.Object r1 = r11.f10904d
                v.n0 r1 = (kotlin.InterfaceC76931n0) r1
                kotlin.ResultKt.m122984b(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                goto L68
            L24:
                kotlin.ResultKt.m122984b(r12)
                androidx.compose.foundation.lazy.layout.n r12 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                v.a r12 = androidx.compose.foundation.lazy.layout.C2175n.m8116c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                boolean r12 = r12.m240825q()     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r12 == 0) goto L42
                v.n0<l2.n> r12 = r11.f10907g     // Catch: java.util.concurrent.CancellationException -> Lb7
                boolean r1 = r12 instanceof kotlin.C76936o1     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r1 == 0) goto L3c
                v.o1 r12 = (kotlin.C76936o1) r12     // Catch: java.util.concurrent.CancellationException -> Lb7
                goto L40
            L3c:
                v.o1 r12 = androidx.compose.foundation.lazy.layout.C2177o.m8158a()     // Catch: java.util.concurrent.CancellationException -> Lb7
            L40:
                r1 = r12
                goto L45
            L42:
                v.n0<l2.n> r12 = r11.f10907g     // Catch: java.util.concurrent.CancellationException -> Lb7
                goto L40
            L45:
                androidx.compose.foundation.lazy.layout.n r12 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                v.a r12 = androidx.compose.foundation.lazy.layout.C2175n.m8116c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                boolean r12 = r12.m240825q()     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r12 != 0) goto L71
                androidx.compose.foundation.lazy.layout.n r12 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                v.a r12 = androidx.compose.foundation.lazy.layout.C2175n.m8116c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r4 = r11.f10908h     // Catch: java.util.concurrent.CancellationException -> Lb7
                l2.n r4 = p396l2.C42765n.m134802b(r4)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r11.f10904d = r1     // Catch: java.util.concurrent.CancellationException -> Lb7
                r11.f10905e = r3     // Catch: java.util.concurrent.CancellationException -> Lb7
                java.lang.Object r12 = r12.m240829u(r4, r11)     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r12 != r0) goto L68
                goto Lab
            L68:
                androidx.compose.foundation.lazy.layout.n r12 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                kotlin.jvm.functions.Function0 r12 = androidx.compose.foundation.lazy.layout.C2175n.m8115b(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r12.invoke()     // Catch: java.util.concurrent.CancellationException -> Lb7
            L71:
                r5 = r1
                androidx.compose.foundation.lazy.layout.n r12 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                v.a r12 = androidx.compose.foundation.lazy.layout.C2175n.m8116c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                java.lang.Object r12 = r12.m240822n()     // Catch: java.util.concurrent.CancellationException -> Lb7
                l2.n r12 = (p396l2.C42765n) r12     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r3 = r12.getPackedValue()     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r6 = r11.f10908h     // Catch: java.util.concurrent.CancellationException -> Lb7
                long r3 = p396l2.C42765n.m134813m(r3, r6)     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.n r12 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                v.a r12 = androidx.compose.foundation.lazy.layout.C2175n.m8116c(r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r6 = r3
                l2.n r4 = p396l2.C42765n.m134802b(r6)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r8 = r6
                androidx.compose.foundation.lazy.layout.n$e$a r7 = new androidx.compose.foundation.lazy.layout.n$e$a     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.n r1 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                r7.<init>(r1, r8)     // Catch: java.util.concurrent.CancellationException -> Lb7
                r1 = 0
                r11.f10904d = r1     // Catch: java.util.concurrent.CancellationException -> Lb7
                r11.f10905e = r2     // Catch: java.util.concurrent.CancellationException -> Lb7
                r6 = 0
                r9 = 4
                r10 = 0
                r8 = r11
                r3 = r12
                java.lang.Object r11 = kotlin.C76878a.m240813g(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> Lb7
                if (r11 != r0) goto Lac
            Lab:
                return r0
            Lac:
                androidx.compose.foundation.lazy.layout.n r11 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                r12 = 0
                androidx.compose.foundation.lazy.layout.C2175n.m8121h(r11, r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.n r11 = androidx.compose.foundation.lazy.layout.C2175n.this     // Catch: java.util.concurrent.CancellationException -> Lb7
                androidx.compose.foundation.lazy.layout.C2175n.m8123j(r11, r12)     // Catch: java.util.concurrent.CancellationException -> Lb7
            Lb7:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.C2175n.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {115}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10911d;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10911d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2175n.this.placementDeltaAnimation;
                C42765n c42765nM134802b = C42765n.m134802b(C42765n.INSTANCE.m134818a());
                this.f10911d = 1;
                if (c76878a.m240829u(c42765nM134802b, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C2175n.this.m8131H(C42765n.INSTANCE.m134818a());
            C2175n.this.m8130G(false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {MFADialogViewModel.CHALLENGE}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10913d;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10913d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2175n.this.placementDeltaAnimation;
                this.f10913d = 1;
                if (c76878a.m240830v(this) == objM68194g) {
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {237}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10915d;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10915d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2175n.this.visibilityAnimation;
                this.f10915d = 1;
                if (c76878a.m240830v(this) == objM68194g) {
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", m123675f = "LazyLayoutItemAnimation.kt", m123676l = {243}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.layout.n$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10917d;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2175n.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10917d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a c76878a = C2175n.this.visibilityAnimation;
                this.f10917d = 1;
                if (c76878a.m240830v(this) == objM68194g) {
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C2175n(@NotNull InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0, @NotNull Function0<Unit> function0) {
        this.coroutineScope = interfaceC84103o0;
        this.graphicsContext = interfaceC3241x0;
        this.onLayerPropertyChanged = function0;
        Boolean bool = Boolean.FALSE;
        this.isPlacementAnimationInProgress = C53513x2.m167685f(bool, null, 2, null);
        this.isAppearanceAnimationInProgress = C53513x2.m167685f(bool, null, 2, null);
        this.isDisappearanceAnimationInProgress = C53513x2.m167685f(bool, null, 2, null);
        this.isDisappearanceAnimationFinished = C53513x2.m167685f(bool, null, 2, null);
        long j14 = f10870u;
        this.rawOffset = j14;
        C42765n.Companion companion = C42765n.INSTANCE;
        this.finalOffset = companion.m134818a();
        this.layer = interfaceC3241x0 != null ? interfaceC3241x0.mo12871a() : null;
        String str = null;
        this.placementDeltaAnimation = new C76878a<>(C42765n.m134802b(companion.m134818a()), C76885b2.m240866i(companion), null, str, 12, null);
        this.visibilityAnimation = new C76878a<>(Float.valueOf(1.0f), C76885b2.m240862e(FloatCompanionObject.f160314a), str, null, 12, null);
        this.placementDelta = C53513x2.m167685f(C42765n.m134802b(companion.m134818a()), null, 2, null);
        this.lookaheadOffset = j14;
    }

    /* renamed from: A */
    public final void m8124A(boolean z14) {
        this.isDisappearanceAnimationFinished.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public final void m8125B(boolean z14) {
        this.isDisappearanceAnimationInProgress.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public final void m8126C(InterfaceC76931n0<Float> interfaceC76931n0) {
        this.fadeInSpec = interfaceC76931n0;
    }

    /* renamed from: D */
    public final void m8127D(InterfaceC76931n0<Float> interfaceC76931n0) {
        this.fadeOutSpec = interfaceC76931n0;
    }

    /* renamed from: E */
    public final void m8128E(long j14) {
        this.finalOffset = j14;
    }

    /* renamed from: F */
    public final void m8129F(long j14) {
        this.lookaheadOffset = j14;
    }

    /* renamed from: G */
    public final void m8130G(boolean z14) {
        this.isPlacementAnimationInProgress.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public final void m8131H(long j14) {
        this.placementDelta.setValue(C42765n.m134802b(j14));
    }

    /* renamed from: I */
    public final void m8132I(InterfaceC76931n0<C42765n> interfaceC76931n0) {
        this.placementSpec = interfaceC76931n0;
    }

    /* renamed from: J */
    public final void m8133J(long j14) {
        this.rawOffset = j14;
    }

    /* renamed from: k */
    public final void m8134k() {
        C28691c c28691c = this.layer;
        InterfaceC76931n0<Float> interfaceC76931n0 = this.fadeInSpec;
        if (m8143t() || interfaceC76931n0 == null || c28691c == null) {
            if (m8145v()) {
                if (c28691c != null) {
                    c28691c.m85475J(1.0f);
                }
                C84086k.m264625d(this.coroutineScope, null, null, new b(null), 3, null);
                return;
            }
            return;
        }
        m8149z(true);
        boolean zM8145v = m8145v();
        boolean z14 = !zM8145v;
        if (!zM8145v) {
            c28691c.m85475J(0.0f);
        }
        C84086k.m264625d(this.coroutineScope, null, null, new c(z14, this, interfaceC76931n0, c28691c, null), 3, null);
    }

    /* renamed from: l */
    public final void m8135l() {
        C28691c c28691c = this.layer;
        InterfaceC76931n0<Float> interfaceC76931n0 = this.fadeOutSpec;
        if (c28691c == null || m8145v() || interfaceC76931n0 == null) {
            return;
        }
        m8125B(true);
        C84086k.m264625d(this.coroutineScope, null, null, new d(interfaceC76931n0, c28691c, null), 3, null);
    }

    /* renamed from: m */
    public final void m8136m(long delta, boolean isMovingAway) {
        InterfaceC76931n0<C42765n> interfaceC76931n0 = this.placementSpec;
        if (interfaceC76931n0 == null) {
            return;
        }
        long jM134813m = C42765n.m134813m(m8141r(), delta);
        m8131H(jM134813m);
        m8130G(true);
        this.isRunningMovingAwayAnimation = isMovingAway;
        C84086k.m264625d(this.coroutineScope, null, null, new e(interfaceC76931n0, jM134813m, null), 3, null);
    }

    /* renamed from: n */
    public final void m8137n() {
        if (m8146w()) {
            C84086k.m264625d(this.coroutineScope, null, null, new f(null), 3, null);
        }
    }

    /* renamed from: o, reason: from getter */
    public final long getFinalOffset() {
        return this.finalOffset;
    }

    /* renamed from: p, reason: from getter */
    public final C28691c getLayer() {
        return this.layer;
    }

    /* renamed from: q, reason: from getter */
    public final long getLookaheadOffset() {
        return this.lookaheadOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final long m8141r() {
        return ((C42765n) this.placementDelta.getValue()).getPackedValue();
    }

    /* renamed from: s, reason: from getter */
    public final long getRawOffset() {
        return this.rawOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final boolean m8143t() {
        return ((Boolean) this.isAppearanceAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final boolean m8144u() {
        return ((Boolean) this.isDisappearanceAnimationFinished.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final boolean m8145v() {
        return ((Boolean) this.isDisappearanceAnimationInProgress.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final boolean m8146w() {
        return ((Boolean) this.isPlacementAnimationInProgress.getValue()).booleanValue();
    }

    /* renamed from: x, reason: from getter */
    public final boolean getIsRunningMovingAwayAnimation() {
        return this.isRunningMovingAwayAnimation;
    }

    /* renamed from: y */
    public final void m8148y() {
        InterfaceC3241x0 interfaceC3241x0;
        if (m8146w()) {
            m8130G(false);
            C84086k.m264625d(this.coroutineScope, null, null, new g(null), 3, null);
        }
        if (m8143t()) {
            m8149z(false);
            C84086k.m264625d(this.coroutineScope, null, null, new h(null), 3, null);
        }
        if (m8145v()) {
            m8125B(false);
            C84086k.m264625d(this.coroutineScope, null, null, new i(null), 3, null);
        }
        this.isRunningMovingAwayAnimation = false;
        m8131H(C42765n.INSTANCE.m134818a());
        this.rawOffset = f10870u;
        C28691c c28691c = this.layer;
        if (c28691c != null && (interfaceC3241x0 = this.graphicsContext) != null) {
            interfaceC3241x0.mo12872b(c28691c);
        }
        this.layer = null;
        this.fadeInSpec = null;
        this.fadeOutSpec = null;
        this.placementSpec = null;
    }

    /* renamed from: z */
    public final void m8149z(boolean z14) {
        this.isAppearanceAnimationInProgress.setValue(Boolean.valueOf(z14));
    }
}
