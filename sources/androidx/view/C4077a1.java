package androidx.view;

import android.os.Handler;
import androidx.view.AbstractC4126q;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServiceLifecycleDispatcher.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/lifecycle/a1;", "", "Landroidx/lifecycle/x;", "provider", "<init>", "(Landroidx/lifecycle/x;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "b", "e", "d", "Landroidx/lifecycle/q$a;", "event", PhoneLaunchActivity.TAG, "(Landroidx/lifecycle/q$a;)V", "Landroidx/lifecycle/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/lifecycle/z;", "registry", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/lifecycle/a1$a;", "Landroidx/lifecycle/a1$a;", "lastDispatchRunnable", "Landroidx/lifecycle/q;", "()Landroidx/lifecycle/q;", "lifecycle", "lifecycle-service_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.a1 */
/* loaded from: classes.dex */
public class C4077a1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4153z registry;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: c, reason: from kotlin metadata */
    public a lastDispatchRunnable;

    /* compiled from: ServiceLifecycleDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Landroidx/lifecycle/a1$a;", "Ljava/lang/Runnable;", "Landroidx/lifecycle/z;", "registry", "Landroidx/lifecycle/q$a;", "event", "<init>", "(Landroidx/lifecycle/z;Landroidx/lifecycle/q$a;)V", "", "run", "()V", "d", "Landroidx/lifecycle/z;", "e", "Landroidx/lifecycle/q$a;", "getEvent", "()Landroidx/lifecycle/q$a;", "", PhoneLaunchActivity.TAG, "Z", "wasExecuted", "lifecycle-service_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.a1$a */
    public static final class a implements Runnable {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C4153z registry;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final AbstractC4126q.a event;

        /* renamed from: f, reason: from kotlin metadata */
        public boolean wasExecuted;

        public a(@NotNull C4153z registry, @NotNull AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.registry = registry;
            this.event = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wasExecuted) {
                return;
            }
            this.registry.m18803i(this.event);
            this.wasExecuted = true;
        }
    }

    public C4077a1(@NotNull InterfaceC4149x provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.registry = new C4153z(provider);
        this.handler = new Handler();
    }

    @NotNull
    /* renamed from: a */
    public AbstractC4126q m18624a() {
        return this.registry;
    }

    /* renamed from: b */
    public void m18625b() {
        m18629f(AbstractC4126q.a.ON_START);
    }

    /* renamed from: c */
    public void m18626c() {
        m18629f(AbstractC4126q.a.ON_CREATE);
    }

    /* renamed from: d */
    public void m18627d() {
        m18629f(AbstractC4126q.a.ON_STOP);
        m18629f(AbstractC4126q.a.ON_DESTROY);
    }

    /* renamed from: e */
    public void m18628e() {
        m18629f(AbstractC4126q.a.ON_START);
    }

    /* renamed from: f */
    public final void m18629f(AbstractC4126q.a event) {
        a aVar = this.lastDispatchRunnable;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.registry, event);
        this.lastDispatchRunnable = aVar2;
        Handler handler = this.handler;
        Intrinsics.m123812g(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }
}
