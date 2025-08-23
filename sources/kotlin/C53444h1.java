package kotlin;

import androidx.collection.C1768n0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0083@\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0004¨\u0006\u001d"}, m122960d2 = {"Ln0/h1;", "K", "", "V", "Landroidx/collection/n0;", "map", "b", "(Landroidx/collection/n0;)Landroidx/collection/n0;", Element.JSON_PROPERTY_KEY, "value", "", PhoneLaunchActivity.TAG, "(Landroidx/collection/n0;Ljava/lang/Object;Ljava/lang/Object;)V", "e", "(Landroidx/collection/n0;Ljava/lang/Object;)Ljava/lang/Object;", "", "g", "(Landroidx/collection/n0;)Ljava/lang/String;", "", "d", "(Landroidx/collection/n0;)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/collection/n0;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/n0;", "getMap", "()Landroidx/collection/n0;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: n0.h1 */
/* loaded from: classes.dex */
public final class C53444h1<K, V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1768n0<K, Object> map;

    public /* synthetic */ C53444h1(C1768n0 c1768n0) {
        this.map = c1768n0;
    }

    /* renamed from: a */
    public static final /* synthetic */ C53444h1 m167435a(C1768n0 c1768n0) {
        return new C53444h1(c1768n0);
    }

    /* renamed from: c */
    public static boolean m167437c(C1768n0<K, Object> c1768n0, Object obj) {
        return (obj instanceof C53444h1) && Intrinsics.m123810e(c1768n0, ((C53444h1) obj).getMap());
    }

    /* renamed from: d */
    public static int m167438d(C1768n0<K, Object> c1768n0) {
        return c1768n0.hashCode();
    }

    /* renamed from: e */
    public static final V m167439e(C1768n0<K, Object> c1768n0, K k14) {
        V v14 = (V) c1768n0.m6268c(k14);
        if (v14 == null) {
            return null;
        }
        if (TypeIntrinsics.m123885n(v14)) {
            List listM123874c = TypeIntrinsics.m123874c(v14);
            Object objRemove = listM123874c.remove(0);
            if (listM123874c.isEmpty()) {
                c1768n0.m6174p(k14);
            }
            v14 = (V) objRemove;
        } else {
            c1768n0.m6174p(k14);
        }
        Intrinsics.m123813h(v14, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        return v14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final void m167440f(C1768n0<K, Object> c1768n0, K k14, @NotNull V v14) {
        int iM6170l = c1768n0.m6170l(k14);
        boolean z14 = iM6170l < 0;
        Object obj = z14 ? null : c1768n0.values[iM6170l];
        if (obj != null) {
            if (TypeIntrinsics.m123885n(obj)) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<V of androidx.compose.runtime.MutableScatterMultiMap.put_impl$lambda$0>");
                List listM123874c = TypeIntrinsics.m123874c(obj);
                listM123874c.add(v14);
                v14 = listM123874c;
            } else {
                v14 = (V) C41063f.m123533t(obj, v14);
            }
        }
        if (!z14) {
            c1768n0.values[iM6170l] = v14;
            return;
        }
        int i14 = ~iM6170l;
        c1768n0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i14] = k14;
        c1768n0.values[i14] = v14;
    }

    /* renamed from: g */
    public static String m167441g(C1768n0<K, Object> c1768n0) {
        return "MutableScatterMultiMap(map=" + c1768n0 + ')';
    }

    public boolean equals(Object obj) {
        return m167437c(this.map, obj);
    }

    /* renamed from: h, reason: from getter */
    public final /* synthetic */ C1768n0 getMap() {
        return this.map;
    }

    public int hashCode() {
        return m167438d(this.map);
    }

    public String toString() {
        return m167441g(this.map);
    }

    @NotNull
    /* renamed from: b */
    public static <K, V> C1768n0<K, Object> m167436b(@NotNull C1768n0<K, Object> c1768n0) {
        return c1768n0;
    }
}
