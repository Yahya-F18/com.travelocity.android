package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompletionState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u000b\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¨\u0006\u0010"}, m122960d2 = {"Lxv3/c0;", "", "", "cause", "", "handled", "<init>", "(Ljava/lang/Throwable;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "_handled", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.c0 */
/* loaded from: classes11.dex */
public class C84049c0 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346712b = AtomicIntegerFieldUpdater.newUpdater(C84049c0.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Throwable cause;

    public C84049c0(@NotNull Throwable th4, boolean z14) {
        this.cause = th4;
        this._handled$volatile = z14 ? 1 : 0;
    }

    /* renamed from: a */
    public final boolean m264451a() {
        return f346712b.get(this) != 0;
    }

    /* renamed from: c */
    public final boolean m264452c() {
        return f346712b.compareAndSet(this, 0, 1);
    }

    @NotNull
    public String toString() {
        return C84119s0.m264733a(this) + '[' + this.cause + ']';
    }

    public /* synthetic */ C84049c0(Throwable th4, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(th4, (i14 & 2) != 0 ? false : z14);
    }
}
