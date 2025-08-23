package kotlin;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Arrays;
import kotlin.AbstractC7159c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractSharedFlow.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lbw3/a;", "Lbw3/c;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", PhoneLaunchActivity.TAG, "()Lbw3/c;", "", "size", "", "j", "(I)[Lbw3/c;", "e", "slot", "", "k", "(Lbw3/c;)V", "value", "d", "[Lbw3/c;", "m", "()[Lbw3/c;", "slots", "I", "l", "()I", "nCollectors", "nextIndex", "Lbw3/z;", "g", "Lbw3/z;", "_subscriptionCount", "Law3/s0;", "i", "()Law3/s0;", "subscriptionCount", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC7156a<S extends AbstractC7159c<?>> {

    /* renamed from: d, reason: from kotlin metadata */
    public S[] slots;

    /* renamed from: e, reason: from kotlin metadata */
    public int nCollectors;

    /* renamed from: f, reason: from kotlin metadata */
    public int nextIndex;

    /* renamed from: g, reason: from kotlin metadata */
    public C7182z _subscriptionCount;

    @NotNull
    /* renamed from: e */
    public final S m30378e() {
        S s14;
        C7182z c7182z;
        synchronized (this) {
            try {
                S[] sArr = this.slots;
                if (sArr == null) {
                    sArr = (S[]) mo25646j(2);
                    this.slots = sArr;
                } else if (this.nCollectors >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.slots = (S[]) ((AbstractC7159c[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC7159c[]) objArrCopyOf);
                }
                int i14 = this.nextIndex;
                do {
                    s14 = sArr[i14];
                    if (s14 == null) {
                        s14 = (S) mo25645f();
                        sArr[i14] = s14;
                    }
                    i14++;
                    if (i14 >= sArr.length) {
                        i14 = 0;
                    }
                    Intrinsics.m123813h(s14, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s14.mo25727a(this));
                this.nextIndex = i14;
                this.nCollectors++;
                c7182z = this._subscriptionCount;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (c7182z != null) {
            c7182z.m30415Z(1);
        }
        return s14;
    }

    @NotNull
    /* renamed from: f */
    public abstract S mo25645f();

    @NotNull
    /* renamed from: i */
    public final InterfaceC5625s0<Integer> m30379i() {
        C7182z c7182z;
        synchronized (this) {
            c7182z = this._subscriptionCount;
            if (c7182z == null) {
                c7182z = new C7182z(this.nCollectors);
                this._subscriptionCount = c7182z;
            }
        }
        return c7182z;
    }

    @NotNull
    /* renamed from: j */
    public abstract S[] mo25646j(int size);

    /* renamed from: k */
    public final void m30380k(@NotNull S slot) {
        C7182z c7182z;
        int i14;
        Continuation<Unit>[] continuationArrMo25728b;
        synchronized (this) {
            try {
                int i15 = this.nCollectors - 1;
                this.nCollectors = i15;
                c7182z = this._subscriptionCount;
                if (i15 == 0) {
                    this.nextIndex = 0;
                }
                Intrinsics.m123813h(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo25728b = slot.mo25728b(this);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        for (Continuation<Unit> continuation : continuationArrMo25728b) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m122974b(Unit.f159932a));
            }
        }
        if (c7182z != null) {
            c7182z.m30415Z(-1);
        }
    }

    /* renamed from: l, reason: from getter */
    public final int getNCollectors() {
        return this.nCollectors;
    }

    /* renamed from: m */
    public final S[] m30382m() {
        return this.slots;
    }
}
