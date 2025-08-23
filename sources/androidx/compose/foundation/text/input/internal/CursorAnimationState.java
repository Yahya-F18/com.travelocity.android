package androidx.compose.foundation.text.input.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C53480p1;
import kotlin.C76896e1;
import kotlin.InterfaceC53429e1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CursorAnimationState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003R*\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\n\u0012\u0006\u0012\u0004\u0018\u00010\t`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR+\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "", "<init>", "()V", "", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "Lxv3/b2;", "Landroidx/compose/foundation/AtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "animationJob", "", "<set-?>", "b", "Ln0/e1;", "d", "()F", "e", "(F)V", "cursorAlpha", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class CursorAnimationState {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AtomicReference<InterfaceC84046b2> animationJob = new AtomicReference<>(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 cursorAlpha = C53480p1.m167583a(0.0f);

    /* compiled from: CursorAnimationState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", m123675f = "CursorAnimationState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$a */
    public static final class C2405a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f12456d;

        /* renamed from: e */
        public /* synthetic */ Object f12457e;

        /* compiled from: CursorAnimationState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", m123675f = "CursorAnimationState.kt", m123676l = {69, 77, 79}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$a$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12459d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84046b2 f12460e;

            /* renamed from: f */
            public final /* synthetic */ CursorAnimationState f12461f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC84046b2 interfaceC84046b2, CursorAnimationState cursorAnimationState, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12460e = interfaceC84046b2;
                this.f12461f = cursorAnimationState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f12460e, this.f12461f, continuation);
            }

            /* JADX WARN: Path cross not found for [B:18:0x0031, B:21:0x003a], limit reached: 27 */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004a A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:7:0x0014, B:21:0x003a, B:24:0x004a, B:13:0x0022), top: B:29:0x000c }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r8.f12459d
                    r2 = 0
                    r3 = 500(0x1f4, double:2.47E-321)
                    r5 = 3
                    r6 = 2
                    r7 = 1
                    if (r1 == 0) goto L2a
                    if (r1 == r7) goto L26
                    if (r1 == r6) goto L22
                    if (r1 != r5) goto L1a
                    kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L18
                    goto L3a
                L18:
                    r9 = move-exception
                    goto L58
                L1a:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L22:
                    kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L18
                    goto L4a
                L26:
                    kotlin.ResultKt.m122984b(r9)
                    goto L3a
                L2a:
                    kotlin.ResultKt.m122984b(r9)
                    xv3.b2 r9 = r8.f12460e
                    if (r9 == 0) goto L3a
                    r8.f12459d = r7
                    java.lang.Object r9 = xv3.C84056d2.m264470g(r9, r8)
                    if (r9 != r0) goto L3a
                    goto L57
                L3a:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r9 = r8.f12461f     // Catch: java.lang.Throwable -> L18
                    r1 = 1065353216(0x3f800000, float:1.0)
                    androidx.compose.foundation.text.input.internal.CursorAnimationState.m9103b(r9, r1)     // Catch: java.lang.Throwable -> L18
                    r8.f12459d = r6     // Catch: java.lang.Throwable -> L18
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r3, r8)     // Catch: java.lang.Throwable -> L18
                    if (r9 != r0) goto L4a
                    goto L57
                L4a:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r9 = r8.f12461f     // Catch: java.lang.Throwable -> L18
                    androidx.compose.foundation.text.input.internal.CursorAnimationState.m9103b(r9, r2)     // Catch: java.lang.Throwable -> L18
                    r8.f12459d = r5     // Catch: java.lang.Throwable -> L18
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r3, r8)     // Catch: java.lang.Throwable -> L18
                    if (r9 != r0) goto L3a
                L57:
                    return r0
                L58:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r8 = r8.f12461f
                    androidx.compose.foundation.text.input.internal.CursorAnimationState.m9103b(r8, r2)
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.CursorAnimationState.C2405a.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C2405a(Continuation<? super C2405a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2405a c2405a = CursorAnimationState.this.new C2405a(continuation);
            c2405a.f12457e = obj;
            return c2405a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f12456d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(C76896e1.m240924a(CursorAnimationState.this.animationJob, null, C84086k.m264625d((InterfaceC84103o0) this.f12457e, null, null, new a((InterfaceC84046b2) CursorAnimationState.this.animationJob.getAndSet(null), CursorAnimationState.this, null), 3, null)));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
            return ((C2405a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public final void m9104c() {
        InterfaceC84046b2 andSet = this.animationJob.getAndSet(null);
        if (andSet != null) {
            InterfaceC84046b2.a.m264439a(andSet, null, 1, null);
        }
    }

    /* renamed from: d */
    public final float m9105d() {
        return this.cursorAlpha.mo12771a();
    }

    /* renamed from: e */
    public final void m9106e(float f14) {
        this.cursorAlpha.mo12772k(f14);
    }

    /* renamed from: f */
    public final Object m9107f(@NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C2405a(null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }
}
