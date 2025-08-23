package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Delay.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0003*\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/time/Duration;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "(J)J", "Lkotlin/coroutines/CoroutineContext;", "Lxv3/x0;", "d", "(Lkotlin/coroutines/CoroutineContext;)Lxv3/x0;", "delay", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.y0 */
/* loaded from: classes11.dex */
public final class C84143y0 {

    /* compiled from: Delay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.DelayKt", m123675f = "Delay.kt", m123676l = {160}, m123677m = "awaitCancellation")
    /* renamed from: xv3.y0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f346826d;

        /* renamed from: e */
        public int f346827e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f346826d = obj;
            this.f346827e |= Integer.MIN_VALUE;
            return C84143y0.m264759a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m264759a(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r4) {
        /*
            boolean r0 = r4 instanceof xv3.C84143y0.a
            if (r0 == 0) goto L13
            r0 = r4
            xv3.y0$a r0 = (xv3.C84143y0.a) r0
            int r1 = r0.f346827e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f346827e = r1
            goto L18
        L13:
            xv3.y0$a r0 = new xv3.y0$a
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f346826d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f346827e
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r4)
            goto L52
        L31:
            kotlin.ResultKt.m122984b(r4)
            r0.f346827e = r3
            xv3.p r4 = new xv3.p
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)
            r4.<init>(r2, r3)
            r4.m264689B()
            java.lang.Object r4 = r4.m264711u()
            java.lang.Object r2 = du3.C23268a.m68194g()
            if (r4 != r2) goto L4f
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        L4f:
            if (r4 != r1) goto L52
            return r1
        L52:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xv3.C84143y0.m264759a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final Object m264760b(long j14, @NotNull Continuation<? super Unit> continuation) {
        if (j14 <= 0) {
            return Unit.f159932a;
        }
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        if (j14 < Long.MAX_VALUE) {
            m264762d(c84106p.getF93709d()).mo61087e(j14, c84106p);
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* renamed from: c */
    public static final Object m264761c(long j14, @NotNull Continuation<? super Unit> continuation) {
        Object objM264760b = m264760b(m264763e(j14), continuation);
        return objM264760b == C23268a.m68194g() ? objM264760b : Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC84139x0 m264762d(@NotNull CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(ContinuationInterceptor.INSTANCE);
        InterfaceC84139x0 interfaceC84139x0 = element instanceof InterfaceC84139x0 ? (InterfaceC84139x0) element : null;
        return interfaceC84139x0 == null ? C84127u0.m264746a() : interfaceC84139x0;
    }

    /* renamed from: e */
    public static final long m264763e(long j14) {
        boolean zM130457O = Duration.m130457O(j14);
        if (zM130457O) {
            return Duration.m130482z(Duration.m130459Q(j14, DurationKt.m130509t(999999L, DurationUnit.f164531e)));
        }
        if (zM130457O) {
            throw new NoWhenBranchMatchedException();
        }
        return 0L;
    }
}
