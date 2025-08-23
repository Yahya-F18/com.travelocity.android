package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentLifecycleCallbacksDispatcher.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0018J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013J\u001d\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b \u0010\u0013J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0013J\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0013J%\u0010#\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0018J\u001d\u0010$\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0013J\u001d\u0010%\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0013J\u001d\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010*¨\u0006,"}, m122960d2 = {"Landroidx/fragment/app/z;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "Landroidx/fragment/app/FragmentManager$l;", "cb", "", "recursive", "", "o", "(Landroidx/fragment/app/FragmentManager$l;Z)V", "p", "(Landroidx/fragment/app/FragmentManager$l;)V", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "onlyRecursive", "g", "(Landroidx/fragment/app/Fragment;Z)V", "b", "Landroid/os/Bundle;", "savedInstanceState", "h", "(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "m", "(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V", "k", "i", "l", "outState", "j", "n", "d", "e", "Landroidx/fragment/app/FragmentManager;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/fragment/app/z$a;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "lifecycleCallbacks", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.fragment.app.z */
/* loaded from: classes.dex */
public final class C4045z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FragmentManager fragmentManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<a> lifecycleCallbacks;

    /* compiled from: FragmentLifecycleCallbacksDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/fragment/app/z$a;", "", "Landroidx/fragment/app/FragmentManager$l;", "callback", "", "recursive", "<init>", "(Landroidx/fragment/app/FragmentManager$l;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/fragment/app/FragmentManager$l;", "()Landroidx/fragment/app/FragmentManager$l;", "b", "Z", "()Z", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.fragment.app.z$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FragmentManager.AbstractC3984l callback;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean recursive;

        public a(@NotNull FragmentManager.AbstractC3984l callback, boolean z14) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
            this.recursive = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FragmentManager.AbstractC3984l getCallback() {
            return this.callback;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getRecursive() {
            return this.recursive;
        }
    }

    public C4045z(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
        this.lifecycleCallbacks = new CopyOnWriteArrayList<>();
    }

    /* renamed from: a */
    public final void m18526a(@NotNull Fragment f14, Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18526a(f14, savedInstanceState, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentActivityCreated(this.fragmentManager, f14, savedInstanceState);
            }
        }
    }

    /* renamed from: b */
    public final void m18527b(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Context context = this.fragmentManager.m18093E0().getContext();
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18527b(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentAttached(this.fragmentManager, f14, context);
            }
        }
    }

    /* renamed from: c */
    public final void m18528c(@NotNull Fragment f14, Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18528c(f14, savedInstanceState, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentCreated(this.fragmentManager, f14, savedInstanceState);
            }
        }
    }

    /* renamed from: d */
    public final void m18529d(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18529d(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentDestroyed(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: e */
    public final void m18530e(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18530e(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentDetached(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: f */
    public final void m18531f(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18531f(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentPaused(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: g */
    public final void m18532g(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Context context = this.fragmentManager.m18093E0().getContext();
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18532g(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentPreAttached(this.fragmentManager, f14, context);
            }
        }
    }

    /* renamed from: h */
    public final void m18533h(@NotNull Fragment f14, Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18533h(f14, savedInstanceState, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentPreCreated(this.fragmentManager, f14, savedInstanceState);
            }
        }
    }

    /* renamed from: i */
    public final void m18534i(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18534i(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentResumed(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: j */
    public final void m18535j(@NotNull Fragment f14, @NotNull Bundle outState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18535j(f14, outState, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentSaveInstanceState(this.fragmentManager, f14, outState);
            }
        }
    }

    /* renamed from: k */
    public final void m18536k(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18536k(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentStarted(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: l */
    public final void m18537l(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18537l(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentStopped(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: m */
    public final void m18538m(@NotNull Fragment f14, @NotNull View v14, Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(v14, "v");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18538m(f14, v14, savedInstanceState, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentViewCreated(this.fragmentManager, f14, v14, savedInstanceState);
            }
        }
    }

    /* renamed from: n */
    public final void m18539n(@NotNull Fragment f14, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f14, "f");
        Fragment fragmentM18102H0 = this.fragmentManager.m18102H0();
        if (fragmentM18102H0 != null) {
            FragmentManager parentFragmentManager = fragmentM18102H0.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.m18099G0().m18539n(f14, true);
        }
        Iterator<a> it = this.lifecycleCallbacks.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!onlyRecursive || next.getRecursive()) {
                next.getCallback().onFragmentViewDestroyed(this.fragmentManager, f14);
            }
        }
    }

    /* renamed from: o */
    public final void m18540o(@NotNull FragmentManager.AbstractC3984l cb4, boolean recursive) {
        Intrinsics.checkNotNullParameter(cb4, "cb");
        this.lifecycleCallbacks.add(new a(cb4, recursive));
    }

    /* renamed from: p */
    public final void m18541p(@NotNull FragmentManager.AbstractC3984l cb4) {
        Intrinsics.checkNotNullParameter(cb4, "cb");
        synchronized (this.lifecycleCallbacks) {
            try {
                int size = this.lifecycleCallbacks.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size) {
                        break;
                    }
                    if (this.lifecycleCallbacks.get(i14).getCallback() == cb4) {
                        this.lifecycleCallbacks.remove(i14);
                        break;
                    }
                    i14++;
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
