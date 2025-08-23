package androidx.room;

import android.annotation.SuppressLint;
import androidx.room.C4750q;
import androidx.view.AbstractC4088e0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p393l.C42536c;

/* compiled from: RoomTrackingLiveData.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t\u0012\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010.\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u0017\u00101\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u00109\u001a\u0002028\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b/\u00106R\u0011\u0010<\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b3\u0010;¨\u0006="}, m122960d2 = {"Landroidx/room/d0;", "T", "Landroidx/lifecycle/e0;", "Landroidx/room/x;", "database", "Landroidx/room/o;", "container", "", "inTransaction", "Ljava/util/concurrent/Callable;", "computeFunction", "", "", "tableNames", "<init>", "(Landroidx/room/x;Landroidx/room/o;ZLjava/util/concurrent/Callable;[Ljava/lang/String;)V", "", "l", "()V", "m", "Landroidx/room/x;", "getDatabase", "()Landroidx/room/x;", "Landroidx/room/o;", "n", "Z", "getInTransaction", "()Z", "o", "Ljava/util/concurrent/Callable;", "getComputeFunction", "()Ljava/util/concurrent/Callable;", "Landroidx/room/q$c;", "p", "Landroidx/room/q$c;", "getObserver", "()Landroidx/room/q$c;", "observer", "Ljava/util/concurrent/atomic/AtomicBoolean;", "q", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInvalid", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "r", "getComputing", "computing", "s", "getRegisteredObserver", "registeredObserver", "Ljava/lang/Runnable;", "t", "Ljava/lang/Runnable;", "getRefreshRunnable", "()Ljava/lang/Runnable;", "refreshRunnable", "u", "invalidationRunnable", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "queryExecutor", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SuppressLint({"RestrictedApi"})
/* renamed from: androidx.room.d0 */
/* loaded from: classes12.dex */
public final class C4729d0<T> extends AbstractC4088e0<T> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4758x database;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C4748o container;

    /* renamed from: n, reason: from kotlin metadata */
    public final boolean inTransaction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Callable<T> computeFunction;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C4750q.c observer;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean invalid;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean computing;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean registeredObserver;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Runnable refreshRunnable;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Runnable invalidationRunnable;

    /* compiled from: RoomTrackingLiveData.kt */
    @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/room/d0$a", "Landroidx/room/q$c;", "", "", "tables", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;)V", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.d0$a */
    public static final class a extends C4750q.c {

        /* renamed from: b */
        public final /* synthetic */ C4729d0<T> f26116b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String[] strArr, C4729d0<T> c4729d0) {
            super(strArr);
            this.f26116b = c4729d0;
        }

        @Override // androidx.room.C4750q.c
        /* renamed from: c */
        public void mo22713c(@NotNull Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            C42536c.m133906h().m133912b(this.f26116b.getInvalidationRunnable());
        }
    }

    public C4729d0(@NotNull AbstractC4758x database, @NotNull C4748o container, boolean z14, @NotNull Callable<T> computeFunction, @NotNull String[] tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.database = database;
        this.container = container;
        this.inTransaction = z14;
        this.computeFunction = computeFunction;
        this.observer = new a(tableNames, this);
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.refreshRunnable = new Runnable() { // from class: androidx.room.b0
            @Override // java.lang.Runnable
            public final void run() {
                C4729d0.m22710v(this.f26065d);
            }
        };
        this.invalidationRunnable = new Runnable() { // from class: androidx.room.c0
            @Override // java.lang.Runnable
            public final void run() {
                C4729d0.m22709u(this.f26079d);
            }
        };
    }

    /* renamed from: u */
    public static final void m22709u(C4729d0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean zM18667h = this$0.m18667h();
        if (this$0.invalid.compareAndSet(false, true) && zM18667h) {
            this$0.m22712t().execute(this$0.refreshRunnable);
        }
    }

    /* renamed from: v */
    public static final void m22710v(C4729d0 this$0) {
        boolean z14;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.registeredObserver.compareAndSet(false, true)) {
            this$0.database.getInvalidationTracker().m22746d(this$0.observer);
        }
        do {
            if (this$0.computing.compareAndSet(false, true)) {
                T tCall = null;
                z14 = false;
                while (this$0.invalid.compareAndSet(true, false)) {
                    try {
                        try {
                            tCall = this$0.computeFunction.call();
                            z14 = true;
                        } catch (Exception e14) {
                            throw new RuntimeException("Exception while computing database live data.", e14);
                        }
                    } finally {
                        this$0.computing.set(false);
                    }
                }
                if (z14) {
                    this$0.mo18673n(tCall);
                }
            } else {
                z14 = false;
            }
            if (!z14) {
                return;
            }
        } while (this$0.invalid.get());
    }

    @Override // androidx.view.AbstractC4088e0
    /* renamed from: l */
    public void mo18671l() {
        super.mo18671l();
        C4748o c4748o = this.container;
        Intrinsics.m123813h(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        c4748o.m22741b(this);
        m22712t().execute(this.refreshRunnable);
    }

    @Override // androidx.view.AbstractC4088e0
    /* renamed from: m */
    public void mo18672m() {
        super.mo18672m();
        C4748o c4748o = this.container;
        Intrinsics.m123813h(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        c4748o.m22742c(this);
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final Runnable getInvalidationRunnable() {
        return this.invalidationRunnable;
    }

    @NotNull
    /* renamed from: t */
    public final Executor m22712t() {
        return this.inTransaction ? this.database.getTransactionExecutor() : this.database.getQueryExecutor();
    }
}
