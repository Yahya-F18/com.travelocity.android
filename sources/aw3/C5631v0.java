package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20874c;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC7159c;
import kotlin.C7158b;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;

/* compiled from: StateFlow.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Law3/v0;", "Lbw3/c;", "Law3/t0;", "<init>", "()V", CancelUrlParams.flow, "", "d", "(Law3/t0;)Z", "", "Lkotlin/coroutines/Continuation;", "", PhoneLaunchActivity.TAG, "(Law3/t0;)[Lkotlin/coroutines/Continuation;", "g", "h", "()Z", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.v0 */
/* loaded from: classes11.dex */
public final class C5631v0 extends AbstractC7159c<C5627t0<?>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<Object> _state = new AtomicReference<>(null);

    @Override // kotlin.AbstractC7159c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo25727a(@NotNull C5627t0<?> flow) {
        if (C20874c.m61044a(this._state) != null) {
            return false;
        }
        C20874c.m61045b(this._state, C5629u0.f29925a);
        return true;
    }

    /* renamed from: e */
    public final Object m25796e(@NotNull Continuation<? super Unit> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        if (!C76896e1.m240924a(this._state, C5629u0.f29925a, c84106p)) {
            Result.Companion companion = Result.INSTANCE;
            c84106p.resumeWith(Result.m122974b(Unit.f159932a));
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    @Override // kotlin.AbstractC7159c
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Continuation<Unit>[] mo25728b(@NotNull C5627t0<?> flow) {
        C20874c.m61045b(this._state, null);
        return C7158b.f37300a;
    }

    /* renamed from: g */
    public final void m25798g() {
        AtomicReference<Object> atomicReference = this._state;
        while (true) {
            Object objM61044a = C20874c.m61044a(atomicReference);
            if (objM61044a == null || objM61044a == C5629u0.f29926b) {
                return;
            }
            if (objM61044a == C5629u0.f29925a) {
                if (C76896e1.m240924a(this._state, objM61044a, C5629u0.f29926b)) {
                    return;
                }
            } else if (C76896e1.m240924a(this._state, objM61044a, C5629u0.f29925a)) {
                Result.Companion companion = Result.INSTANCE;
                ((C84106p) objM61044a).resumeWith(Result.m122974b(Unit.f159932a));
                return;
            }
        }
    }

    /* renamed from: h */
    public final boolean m25799h() {
        Object andSet = this._state.getAndSet(C5629u0.f29925a);
        Intrinsics.m123812g(andSet);
        return andSet == C5629u0.f29926b;
    }
}
