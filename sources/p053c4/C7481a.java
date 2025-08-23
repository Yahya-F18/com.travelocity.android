package p053c4;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.poolingcontainer.C3853R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46047i1;
import p423m3.C46051j1;

/* compiled from: PoolingContainer.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\u0003*\u00020\t¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r\"(\u0010\u0016\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0010*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroid/view/View;", "Lc4/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;Lc4/b;)V", "g", "b", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/ViewGroup;)V", "", "I", "PoolingContainerListenerHolderTag", "IsPoolingContainerTag", "", "value", "e", "(Landroid/view/View;)Z", "h", "(Landroid/view/View;Z)V", "isPoolingContainer", PhoneLaunchActivity.TAG, "isWithinPoolingContainer", "Lc4/c;", "d", "(Landroid/view/View;)Lc4/c;", "poolingContainerListenerHolder", "customview-poolingcontainer_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
@JvmName
/* renamed from: c4.a */
/* loaded from: classes.dex */
public final class C7481a {

    /* renamed from: a */
    public static final int f38630a = C3853R.id.pooling_container_listener_holder_tag;

    /* renamed from: b */
    public static final int f38631b = C3853R.id.is_pooling_container_tag;

    @SuppressLint({"ExecutorRegistration"})
    /* renamed from: a */
    public static final void m31361a(@NotNull View view, @NotNull InterfaceC7482b listener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        m31364d(view).m31369a(listener);
    }

    /* renamed from: b */
    public static final void m31362b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Iterator<View> it = C46051j1.m145305a(view).iterator();
        while (it.hasNext()) {
            m31364d(it.next()).m31370b();
        }
    }

    /* renamed from: c */
    public static final void m31363c(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Iterator<View> it = C46047i1.m145298a(viewGroup).iterator();
        while (it.hasNext()) {
            m31364d(it.next()).m31370b();
        }
    }

    /* renamed from: d */
    public static final C7483c m31364d(View view) {
        int i14 = f38630a;
        C7483c c7483c = (C7483c) view.getTag(i14);
        if (c7483c != null) {
            return c7483c;
        }
        C7483c c7483c2 = new C7483c();
        view.setTag(i14, c7483c2);
        return c7483c2;
    }

    /* renamed from: e */
    public static final boolean m31365e(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(f38631b);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: f */
    public static final boolean m31366f(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Object obj : C46051j1.m145306b(view)) {
            if ((obj instanceof View) && m31365e((View) obj)) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"ExecutorRegistration"})
    /* renamed from: g */
    public static final void m31367g(@NotNull View view, @NotNull InterfaceC7482b listener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        m31364d(view).m31371c(listener);
    }

    /* renamed from: h */
    public static final void m31368h(@NotNull View view, boolean z14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(f38631b, Boolean.valueOf(z14));
    }
}
