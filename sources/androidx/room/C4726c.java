package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* compiled from: AutoCloser.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u000eR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010,\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u001dR\u0014\u0010.\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010:\u001a\u0002048\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0013\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010@\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b;\u0010/\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010D\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b \u0010A\u001a\u0004\b;\u0010\u0016\"\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u0014\u0010H\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u0014\u0010J\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010(R\u0011\u0010L\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bI\u0010K¨\u0006M"}, m122960d2 = {"Landroidx/room/c;", "", "", "autoCloseTimeoutAmount", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Ljava/util/concurrent/Executor;", "autoCloseExecutor", "<init>", "(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/Executor;)V", "Ly7/h;", "delegateOpenHelper", "", "k", "(Ly7/h;)V", "V", "Lkotlin/Function1;", "Ly7/g;", "block", "g", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "j", "()Ly7/g;", "e", "()V", "d", "Ljava/lang/Runnable;", "onAutoClose", "m", "(Ljava/lang/Runnable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly7/h;", "i", "()Ly7/h;", "n", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Runnable;", "getOnAutoCloseCallback$room_runtime_release", "()Ljava/lang/Runnable;", "setOnAutoCloseCallback$room_runtime_release", "onAutoCloseCallback", "Ljava/lang/Object;", "lock", "J", "autoCloseTimeoutInMs", PhoneLaunchActivity.TAG, "Ljava/util/concurrent/Executor;", "executor", "", "I", "getRefCount$room_runtime_release", "()I", "setRefCount$room_runtime_release", "(I)V", "refCount", "h", "getLastDecrementRefCountTimeStamp$room_runtime_release", "()J", "setLastDecrementRefCountTimeStamp$room_runtime_release", "(J)V", "lastDecrementRefCountTimeStamp", "Ly7/g;", "setDelegateDatabase$room_runtime_release", "(Ly7/g;)V", "delegateDatabase", "", "Z", "manuallyClosed", "executeAutoCloser", "l", "autoCloser", "()Z", "isActive", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.c */
/* loaded from: classes12.dex */
public final class C4726c {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC84912h delegateOpenHelper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: c, reason: from kotlin metadata */
    public Runnable onAutoCloseCallback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* renamed from: e, reason: from kotlin metadata */
    public long autoCloseTimeoutInMs;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Executor executor;

    /* renamed from: g, reason: from kotlin metadata */
    public int refCount;

    /* renamed from: h, reason: from kotlin metadata */
    public long lastDecrementRefCountTimeStamp;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC84911g delegateDatabase;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean manuallyClosed;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Runnable executeAutoCloser;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Runnable autoCloser;

    public C4726c(long j14, @NotNull TimeUnit autoCloseTimeUnit, @NotNull Executor autoCloseExecutor) {
        Intrinsics.checkNotNullParameter(autoCloseTimeUnit, "autoCloseTimeUnit");
        Intrinsics.checkNotNullParameter(autoCloseExecutor, "autoCloseExecutor");
        this.handler = new Handler(Looper.getMainLooper());
        this.lock = new Object();
        this.autoCloseTimeoutInMs = autoCloseTimeUnit.toMillis(j14);
        this.executor = autoCloseExecutor;
        this.lastDecrementRefCountTimeStamp = SystemClock.uptimeMillis();
        this.executeAutoCloser = new Runnable() { // from class: androidx.room.a
            @Override // java.lang.Runnable
            public final void run() {
                C4726c.m22662f(this.f26053d);
            }
        };
        this.autoCloser = new Runnable() { // from class: androidx.room.b
            @Override // java.lang.Runnable
            public final void run() {
                C4726c.m22661c(this.f26064d);
            }
        };
    }

    /* renamed from: c */
    public static final void m22661c(C4726c this$0) {
        Unit unit;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.lock) {
            try {
                if (SystemClock.uptimeMillis() - this$0.lastDecrementRefCountTimeStamp < this$0.autoCloseTimeoutInMs) {
                    return;
                }
                if (this$0.refCount != 0) {
                    return;
                }
                Runnable runnable = this$0.onAutoCloseCallback;
                if (runnable != null) {
                    runnable.run();
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                InterfaceC84911g interfaceC84911g = this$0.delegateDatabase;
                if (interfaceC84911g != null && interfaceC84911g.isOpen()) {
                    interfaceC84911g.close();
                }
                this$0.delegateDatabase = null;
                Unit unit2 = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public static final void m22662f(C4726c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.executor.execute(this$0.autoCloser);
    }

    /* renamed from: d */
    public final void m22663d() throws IOException {
        synchronized (this.lock) {
            try {
                this.manuallyClosed = true;
                InterfaceC84911g interfaceC84911g = this.delegateDatabase;
                if (interfaceC84911g != null) {
                    interfaceC84911g.close();
                }
                this.delegateDatabase = null;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public final void m22664e() {
        synchronized (this.lock) {
            try {
                int i14 = this.refCount;
                if (i14 <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i15 = i14 - 1;
                this.refCount = i15;
                if (i15 == 0) {
                    if (this.delegateDatabase == null) {
                        return;
                    } else {
                        this.handler.postDelayed(this.executeAutoCloser, this.autoCloseTimeoutInMs);
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final <V> V m22665g(@NotNull Function1<? super InterfaceC84911g, ? extends V> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(m22668j());
        } finally {
            m22664e();
        }
    }

    /* renamed from: h, reason: from getter */
    public final InterfaceC84911g getDelegateDatabase() {
        return this.delegateDatabase;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC84912h m22667i() {
        InterfaceC84912h interfaceC84912h = this.delegateOpenHelper;
        if (interfaceC84912h != null) {
            return interfaceC84912h;
        }
        Intrinsics.m123828w("delegateOpenHelper");
        return null;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC84911g m22668j() {
        synchronized (this.lock) {
            this.handler.removeCallbacks(this.executeAutoCloser);
            this.refCount++;
            if (this.manuallyClosed) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            InterfaceC84911g interfaceC84911g = this.delegateDatabase;
            if (interfaceC84911g != null && interfaceC84911g.isOpen()) {
                return interfaceC84911g;
            }
            InterfaceC84911g writableDatabase = m22667i().getWritableDatabase();
            this.delegateDatabase = writableDatabase;
            return writableDatabase;
        }
    }

    /* renamed from: k */
    public final void m22669k(@NotNull InterfaceC84912h delegateOpenHelper) {
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        m22672n(delegateOpenHelper);
    }

    /* renamed from: l */
    public final boolean m22670l() {
        return !this.manuallyClosed;
    }

    /* renamed from: m */
    public final void m22671m(@NotNull Runnable onAutoClose) {
        Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
        this.onAutoCloseCallback = onAutoClose;
    }

    /* renamed from: n */
    public final void m22672n(@NotNull InterfaceC84912h interfaceC84912h) {
        Intrinsics.checkNotNullParameter(interfaceC84912h, "<set-?>");
        this.delegateOpenHelper = interfaceC84912h;
    }
}
