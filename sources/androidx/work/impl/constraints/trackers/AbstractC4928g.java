package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.AbstractC4957v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p011a9.InterfaceC0345b;
import p635u8.InterfaceC75054a;

/* compiled from: ConstraintTracker.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR$\u0010%\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Landroidx/work/impl/constraints/trackers/g;", "T", "", "Landroid/content/Context;", "context", "La9/b;", "taskExecutor", "<init>", "(Landroid/content/Context;La9/b;)V", "Lu8/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lu8/a;)V", PhoneLaunchActivity.TAG, "e", "()Ljava/lang/Object;", "h", "()V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La9/b;", "b", "Landroid/content/Context;", "d", "()Landroid/content/Context;", "appContext", "Ljava/lang/Object;", "lock", "Ljava/util/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "listeners", "currentState", "newState", "getState", "g", "(Ljava/lang/Object;)V", "state", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.work.impl.constraints.trackers.g */
/* loaded from: classes12.dex */
public abstract class AbstractC4928g<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0345b taskExecutor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<InterfaceC75054a<T>> listeners;

    /* renamed from: e, reason: from kotlin metadata */
    public T currentState;

    public AbstractC4928g(@NotNull Context context, @NotNull InterfaceC0345b taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.taskExecutor = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.appContext = applicationContext;
        this.lock = new Object();
        this.listeners = new LinkedHashSet<>();
    }

    /* renamed from: b */
    public static final void m23527b(List listenersList, AbstractC4928g this$0) {
        Intrinsics.checkNotNullParameter(listenersList, "$listenersList");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator<T> it = listenersList.iterator();
        while (it.hasNext()) {
            ((InterfaceC75054a) it.next()).mo235291a(this$0.currentState);
        }
    }

    /* renamed from: c */
    public final void m23528c(@NotNull InterfaceC75054a<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.lock) {
            try {
                if (this.listeners.add(listener)) {
                    if (this.listeners.size() == 1) {
                        this.currentState = mo23519e();
                        AbstractC4957v.m23598e().mo23601a(C4929h.f26981a, getClass().getSimpleName() + ": initial state = " + this.currentState);
                        mo23515h();
                    }
                    listener.mo235291a(this.currentState);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Context getAppContext() {
        return this.appContext;
    }

    /* renamed from: e */
    public abstract T mo23519e();

    /* renamed from: f */
    public final void m23530f(@NotNull InterfaceC75054a<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.lock) {
            try {
                if (this.listeners.remove(listener) && this.listeners.isEmpty()) {
                    mo23516i();
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final void m23531g(T t14) {
        synchronized (this.lock) {
            T t15 = this.currentState;
            if (t15 == null || !Intrinsics.m123810e(t15, t14)) {
                this.currentState = t14;
                final List listQ1 = CollectionsKt.m123352q1(this.listeners);
                this.taskExecutor.mo954c().execute(new Runnable() { // from class: androidx.work.impl.constraints.trackers.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4928g.m23527b(listQ1, this);
                    }
                });
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* renamed from: h */
    public abstract void mo23515h();

    /* renamed from: i */
    public abstract void mo23516i();
}
