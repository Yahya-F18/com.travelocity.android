package androidx.fragment.app;

import android.view.View;
import androidx.collection.C1737a;
import androidx.core.app.AbstractC3754x;
import androidx.transition.C4804c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentTransition.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u0004\u0018\u00010\u0005*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\f\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJC\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\"¨\u0006%"}, m122960d2 = {"Landroidx/fragment/app/n0;", "", "<init>", "()V", "Landroidx/collection/a;", "", "value", "b", "(Landroidx/collection/a;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/View;", "namedViews", "", "d", "(Landroidx/collection/a;Landroidx/collection/a;)V", "Landroidx/fragment/app/Fragment;", "inFragment", "outFragment", "", "isPop", "sharedElements", "isStart", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;ZLandroidx/collection/a;Z)V", "", "views", "", "visibility", "e", "(Ljava/util/List;I)V", PhoneLaunchActivity.TAG, "()Z", "Landroidx/fragment/app/p0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/fragment/app/p0;", "Landroidx/fragment/app/p0;", "PLATFORM_IMPL", "SUPPORT_IMPL", "fragment_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.fragment.app.n0 */
/* loaded from: classes.dex */
public final class C4022n0 {

    /* renamed from: a */
    @NotNull
    public static final C4022n0 f22254a;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public static final AbstractC4026p0 PLATFORM_IMPL;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    public static final AbstractC4026p0 SUPPORT_IMPL;

    static {
        C4022n0 c4022n0 = new C4022n0();
        f22254a = c4022n0;
        PLATFORM_IMPL = new C4024o0();
        SUPPORT_IMPL = c4022n0.m18398c();
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m18393a(@NotNull Fragment inFragment, @NotNull Fragment outFragment, boolean isPop, @NotNull C1737a<String, View> sharedElements, boolean isStart) {
        Intrinsics.checkNotNullParameter(inFragment, "inFragment");
        Intrinsics.checkNotNullParameter(outFragment, "outFragment");
        Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
        AbstractC3754x enterTransitionCallback = isPop ? outFragment.getEnterTransitionCallback() : inFragment.getEnterTransitionCallback();
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList(sharedElements.size());
            Iterator<Map.Entry<String, View>> it = sharedElements.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            ArrayList arrayList2 = new ArrayList(sharedElements.size());
            Iterator<Map.Entry<String, View>> it4 = sharedElements.entrySet().iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().getKey());
            }
            if (isStart) {
                enterTransitionCallback.m16482g(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.m16481f(arrayList2, arrayList, null);
            }
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final String m18394b(@NotNull C1737a<String, String> c1737a, @NotNull String value) {
        Intrinsics.checkNotNullParameter(c1737a, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : c1737a.entrySet()) {
            if (Intrinsics.m123810e(entry.getValue(), value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) CollectionsKt.firstOrNull(arrayList);
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m18395d(@NotNull C1737a<String, String> c1737a, @NotNull C1737a<String, View> namedViews) {
        Intrinsics.checkNotNullParameter(c1737a, "<this>");
        Intrinsics.checkNotNullParameter(namedViews, "namedViews");
        int size = c1737a.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!namedViews.containsKey(c1737a.valueAt(size))) {
                c1737a.removeAt(size);
            }
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m18396e(@NotNull List<? extends View> views, int visibility) {
        Intrinsics.checkNotNullParameter(views, "views");
        Iterator<T> it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(visibility);
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m18397f() {
        return (PLATFORM_IMPL == null && SUPPORT_IMPL == null) ? false : true;
    }

    /* renamed from: c */
    public final AbstractC4026p0 m18398c() {
        try {
            Intrinsics.m123813h(C4804c.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (AbstractC4026p0) C4804c.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
