package androidx.window.layout.adapter.sidecar;

import android.app.Activity;
import android.content.Context;
import androidx.window.layout.adapter.sidecar.C4883b;
import androidx.window.layout.adapter.sidecar.InterfaceC4882a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p339j8.C36236k;
import p397l3.InterfaceC42819b;
import p402l8.C43237k;
import p428m8.InterfaceC46403a;

/* compiled from: SidecarWindowBackend.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 %2\u00020\u0001:\u0003\u000e\u0010%B\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0005R&\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!¨\u0006&"}, m122960d2 = {"Landroidx/window/layout/adapter/sidecar/b;", "Lm8/a;", "Landroidx/window/layout/adapter/sidecar/a;", "windowExtension", "<init>", "(Landroidx/window/layout/adapter/sidecar/a;)V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Ll3/b;", "Ll8/k;", "callback", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ll3/b;)V", "b", "(Ll3/b;)V", "Landroid/app/Activity;", "activity", "", "h", "(Landroid/app/Activity;)Z", PhoneLaunchActivity.TAG, "(Landroid/app/Activity;)V", "Landroidx/window/layout/adapter/sidecar/a;", "getWindowExtension", "()Landroidx/window/layout/adapter/sidecar/a;", "setWindowExtension", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/window/layout/adapter/sidecar/b$c;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "g", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "getWindowLayoutChangeCallbacks$annotations", "()V", "windowLayoutChangeCallbacks", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.window.layout.adapter.sidecar.b */
/* loaded from: classes12.dex */
public final class C4883b implements InterfaceC46403a {

    /* renamed from: d */
    public static volatile C4883b f26766d;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC4882a windowExtension;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<c> windowLayoutChangeCallbacks = new CopyOnWriteArrayList<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final ReentrantLock f26767e = new ReentrantLock();

    /* compiled from: SidecarWindowBackend.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/window/layout/adapter/sidecar/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/layout/adapter/sidecar/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/window/layout/adapter/sidecar/b;", "Landroidx/window/layout/adapter/sidecar/a;", "b", "(Landroid/content/Context;)Landroidx/window/layout/adapter/sidecar/a;", "Lj8/k;", "sidecarVersion", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj8/k;)Z", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "globalInstance", "Landroidx/window/layout/adapter/sidecar/b;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.window.layout.adapter.sidecar.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4883b m23299a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C4883b.f26766d == null) {
                ReentrantLock reentrantLock = C4883b.f26767e;
                reentrantLock.lock();
                try {
                    if (C4883b.f26766d == null) {
                        C4883b.f26766d = new C4883b(C4883b.INSTANCE.m23300b(context));
                    }
                    Unit unit = Unit.f159932a;
                    reentrantLock.unlock();
                } catch (Throwable th4) {
                    reentrantLock.unlock();
                    throw th4;
                }
            }
            C4883b c4883b = C4883b.f26766d;
            Intrinsics.m123812g(c4883b);
            return c4883b;
        }

        /* renamed from: b */
        public final InterfaceC4882a m23300b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (m23301c(SidecarCompat.INSTANCE.m23288c())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.m23285n()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m23301c(C36236k sidecarVersion) {
            return sidecarVersion != null && sidecarVersion.compareTo(C36236k.INSTANCE.m108376a()) >= 0;
        }

        public Companion() {
        }
    }

    /* compiled from: SidecarWindowBackend.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0081\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/window/layout/adapter/sidecar/b$b;", "Landroidx/window/layout/adapter/sidecar/a$a;", "<init>", "(Landroidx/window/layout/adapter/sidecar/b;)V", "Landroid/app/Activity;", "activity", "Ll8/k;", "newLayout", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;Ll8/k;)V", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.window.layout.adapter.sidecar.b$b */
    public final class b implements InterfaceC4882a.a {
        public b() {
        }

        @Override // androidx.window.layout.adapter.sidecar.InterfaceC4882a.a
        /* renamed from: a */
        public void mo23289a(@NotNull Activity activity, @NotNull C43237k newLayout) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(newLayout, "newLayout");
            Iterator<c> it = C4883b.this.m23297g().iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (Intrinsics.m123810e(next.getActivity(), activity)) {
                    next.m23304b(newLayout);
                }
            }
        }
    }

    /* compiled from: SidecarWindowBackend.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000e¨\u0006\u001d"}, m122960d2 = {"Landroidx/window/layout/adapter/sidecar/b$c;", "", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Ll3/b;", "Ll8/k;", "callback", "<init>", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Ll3/b;)V", "newLayoutInfo", "", "b", "(Ll8/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/app/Activity;", "d", "()Landroid/app/Activity;", "Ljava/util/concurrent/Executor;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll3/b;", "e", "()Ll3/b;", "Ll8/k;", PhoneLaunchActivity.TAG, "()Ll8/k;", "setLastInfo", "lastInfo", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.window.layout.adapter.sidecar.b$c */
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Activity activity;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Executor executor;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC42819b<C43237k> callback;

        /* renamed from: d, reason: from kotlin metadata */
        public C43237k lastInfo;

        public c(@NotNull Activity activity, @NotNull Executor executor, @NotNull InterfaceC42819b<C43237k> callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.activity = activity;
            this.executor = executor;
            this.callback = callback;
        }

        /* renamed from: c */
        public static final void m23303c(c this$0, C43237k newLayoutInfo) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(newLayoutInfo, "$newLayoutInfo");
            this$0.callback.accept(newLayoutInfo);
        }

        /* renamed from: b */
        public final void m23304b(@NotNull final C43237k newLayoutInfo) {
            Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayoutInfo");
            this.lastInfo = newLayoutInfo;
            this.executor.execute(new Runnable() { // from class: o8.c
                @Override // java.lang.Runnable
                public final void run() {
                    C4883b.c.m23303c(this.f226377d, newLayoutInfo);
                }
            });
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Activity getActivity() {
            return this.activity;
        }

        @NotNull
        /* renamed from: e */
        public final InterfaceC42819b<C43237k> m23306e() {
            return this.callback;
        }

        /* renamed from: f, reason: from getter */
        public final C43237k getLastInfo() {
            return this.lastInfo;
        }
    }

    public C4883b(InterfaceC4882a interfaceC4882a) {
        this.windowExtension = interfaceC4882a;
        InterfaceC4882a interfaceC4882a2 = this.windowExtension;
        if (interfaceC4882a2 != null) {
            interfaceC4882a2.mo23277a(new b());
        }
    }

    @Override // p428m8.InterfaceC46403a
    /* renamed from: a */
    public void mo23294a(@NotNull Context context, @NotNull Executor executor, @NotNull InterfaceC42819b<C43237k> callback) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ReentrantLock reentrantLock = f26767e;
            reentrantLock.lock();
            try {
                InterfaceC4882a interfaceC4882a = this.windowExtension;
                if (interfaceC4882a == null) {
                    callback.accept(new C43237k(C41063f.m123527n()));
                    return;
                }
                boolean zM23298h = m23298h(activity);
                c cVar = new c(activity, executor, callback);
                this.windowLayoutChangeCallbacks.add(cVar);
                if (zM23298h) {
                    Iterator<T> it = this.windowLayoutChangeCallbacks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (Intrinsics.m123810e(activity, ((c) next).getActivity())) {
                                break;
                            }
                        }
                    }
                    c cVar2 = (c) next;
                    C43237k lastInfo = cVar2 != null ? cVar2.getLastInfo() : null;
                    if (lastInfo != null) {
                        cVar.m23304b(lastInfo);
                    }
                } else {
                    interfaceC4882a.mo23278b(activity);
                }
                Unit unit2 = Unit.f159932a;
                reentrantLock.unlock();
                unit = Unit.f159932a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (unit == null) {
            callback.accept(new C43237k(C41063f.m123527n()));
        }
    }

    @Override // p428m8.InterfaceC46403a
    /* renamed from: b */
    public void mo23295b(@NotNull InterfaceC42819b<C43237k> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (f26767e) {
            try {
                if (this.windowExtension == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<c> it = this.windowLayoutChangeCallbacks.iterator();
                while (it.hasNext()) {
                    c callbackWrapper = it.next();
                    if (callbackWrapper.m23306e() == callback) {
                        Intrinsics.checkNotNullExpressionValue(callbackWrapper, "callbackWrapper");
                        arrayList.add(callbackWrapper);
                    }
                }
                this.windowLayoutChangeCallbacks.removeAll(arrayList);
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    m23296f(((c) it4.next()).getActivity());
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public final void m23296f(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.windowLayoutChangeCallbacks;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(((c) it.next()).getActivity(), activity)) {
                    return;
                }
            }
        }
        InterfaceC4882a interfaceC4882a = this.windowExtension;
        if (interfaceC4882a != null) {
            interfaceC4882a.mo23279c(activity);
        }
    }

    @NotNull
    /* renamed from: g */
    public final CopyOnWriteArrayList<c> m23297g() {
        return this.windowLayoutChangeCallbacks;
    }

    /* renamed from: h */
    public final boolean m23298h(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.windowLayoutChangeCallbacks;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(((c) it.next()).getActivity(), activity)) {
                return true;
            }
        }
        return false;
    }
}
