package kotlin;

import android.app.Activity;
import android.view.View;
import androidx.core.app.C3731a;
import androidx.navigation.C4603R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: Navigation.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, m122960d2 = {"Li7/i0;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "viewId", "Li7/p;", "b", "(Landroid/app/Activity;I)Li7/p;", "Landroid/view/View;", "view", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;)Li7/p;", "controller", "", PhoneLaunchActivity.TAG, "(Landroid/view/View;Li7/p;)V", "d", "e", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.i0 */
/* loaded from: classes12.dex */
public final class C33735i0 {

    /* renamed from: a */
    @NotNull
    public static final C33735i0 f127403a = new C33735i0();

    /* compiled from: Navigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/view/View;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroid/view/View;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.i0$a */
    public static final class a extends Lambda implements Function1<View, View> {

        /* renamed from: d */
        public static final a f127404d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object parent = it.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* compiled from: Navigation.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "it", "Li7/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Li7/p;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.i0$b */
    public static final class b extends Lambda implements Function1<View, C33747p> {

        /* renamed from: d */
        public static final b f127405d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33747p invoke(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C33735i0.f127403a.m100158e(it);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final C33747p m100154b(@NotNull Activity activity, int viewId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewM16209g = C3731a.m16209g(activity, viewId);
        Intrinsics.checkNotNullExpressionValue(viewM16209g, "requireViewById<View>(activity, viewId)");
        C33747p c33747pM100157d = f127403a.m100157d(viewM16209g);
        if (c33747pM100157d != null) {
            return c33747pM100157d;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + viewId);
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final C33747p m100155c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C33747p c33747pM100157d = f127403a.m100157d(view);
        if (c33747pM100157d != null) {
            return c33747pM100157d;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    @JvmStatic
    /* renamed from: f */
    public static final void m100156f(@NotNull View view, C33747p controller) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(C4603R.id.nav_controller_view_tag, controller);
    }

    /* renamed from: d */
    public final C33747p m100157d(View view) {
        return (C33747p) SequencesKt___SequencesKt.m130141u(SequencesKt___SequencesKt.m130122B(SequencesKt__SequencesKt.m130115i(view, a.f127404d), b.f127405d));
    }

    /* renamed from: e */
    public final C33747p m100158e(View view) {
        Object tag = view.getTag(C4603R.id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (C33747p) ((WeakReference) tag).get();
        }
        if (tag instanceof C33747p) {
            return (C33747p) tag;
        }
        return null;
    }
}
