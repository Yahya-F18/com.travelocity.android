package p500p0;

import androidx.collection.C1768n0;
import androidx.collection.C1770o0;
import androidx.collection.C1788x0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScopeMap.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b\f\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0005J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00168\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lp0/f;", "", "Key", "Scope", "<init>", "()V", Element.JSON_PROPERTY_KEY, "scope", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)V", "value", "h", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Z", "b", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "g", "(Ljava/lang/Object;)V", "Landroidx/collection/n0;", "Landroidx/collection/n0;", "d", "()Landroidx/collection/n0;", "map", "", "e", "()I", "size", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p0.f */
/* loaded from: classes.dex */
public final class C59142f<Key, Scope> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1768n0<Object, Object> map = C1788x0.m6277d();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.collection.o0] */
    /* renamed from: a */
    public final void m185100a(@NotNull Key key, @NotNull Scope scope) {
        C1768n0<Object, Object> c1768n0 = this.map;
        int iM6170l = c1768n0.m6170l(key);
        boolean z14 = iM6170l < 0;
        Scope scope2 = z14 ? null : c1768n0.values[iM6170l];
        if (scope2 != null) {
            if (scope2 instanceof C1770o0) {
                Intrinsics.m123813h(scope2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>");
                ((C1770o0) scope2).m6185h(scope);
            } else if (scope2 != scope) {
                ?? c1770o0 = new C1770o0(0, 1, null);
                Intrinsics.m123813h(scope2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0");
                c1770o0.m6185h(scope2);
                c1770o0.m6185h(scope);
                scope = c1770o0;
            }
            scope = scope2;
        }
        if (!z14) {
            c1768n0.values[iM6170l] = scope;
            return;
        }
        int i14 = ~iM6170l;
        c1768n0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i14] = key;
        c1768n0.values[i14] = scope;
    }

    /* renamed from: b */
    public final void m185101b() {
        this.map.m6167i();
    }

    /* renamed from: c */
    public final boolean m185102c(@NotNull Key element) {
        return this.map.m6267b(element);
    }

    @NotNull
    /* renamed from: d */
    public final C1768n0<Object, Object> m185103d() {
        return this.map;
    }

    /* renamed from: e */
    public final int m185104e() {
        return this.map.get_size();
    }

    /* renamed from: f */
    public final boolean m185105f(@NotNull Key key, @NotNull Scope scope) {
        Object objM6268c = this.map.m6268c(key);
        if (objM6268c == null) {
            return false;
        }
        if (!(objM6268c instanceof C1770o0)) {
            if (!Intrinsics.m123810e(objM6268c, scope)) {
                return false;
            }
            this.map.m6174p(key);
            return true;
        }
        C1770o0 c1770o0 = (C1770o0) objM6268c;
        boolean zM6201x = c1770o0.m6201x(scope);
        if (zM6201x && c1770o0.m6297d()) {
            this.map.m6174p(key);
        }
        return zM6201x;
    }

    /* renamed from: g */
    public final void m185106g(@NotNull Scope scope) {
        boolean zM6297d;
        C1768n0<Object, Object> c1768n0 = this.map;
        long[] jArr = c1768n0.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        int i17 = (i14 << 3) + i16;
                        Object obj = c1768n0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i17];
                        Object obj2 = c1768n0.values[i17];
                        if (obj2 instanceof C1770o0) {
                            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            C1770o0 c1770o0 = (C1770o0) obj2;
                            c1770o0.m6201x(scope);
                            zM6297d = c1770o0.m6297d();
                        } else {
                            zM6297d = obj2 == scope;
                        }
                        if (zM6297d) {
                            c1768n0.m6175q(i17);
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: h */
    public final void m185107h(@NotNull Key key, @NotNull Scope value) {
        this.map.m6177s(key, value);
    }
}
