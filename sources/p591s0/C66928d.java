package p591s0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.AbstractMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61730b;
import p523q0.InterfaceC61732d;
import p523q0.InterfaceC61734f;
import p591s0.C66944t;

/* compiled from: PersistentHashMap.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000 -*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001.B#\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001fR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, m122960d2 = {"Ls0/d;", "K", "V", "Lkotlin/collections/AbstractMap;", "Lq0/f;", "Ls0/t;", "node", "", "size", "<init>", "(Ls0/t;I)V", "", "", "e", "()Ljava/util/Set;", Element.JSON_PROPERTY_KEY, "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "u", "(Ljava/lang/Object;Ljava/lang/Object;)Ls0/d;", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Object;)Ls0/d;", "Ls0/f;", "p", "()Ls0/f;", "Lq0/d;", "q", "()Lq0/d;", "g", "Ls0/t;", "s", "()Ls0/t;", "h", "I", "()I", "r", C20312i.a.f69511n, "Lq0/b;", "t", "()Lq0/b;", "values", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s0.d */
/* loaded from: classes.dex */
public class C66928d<K, V> extends AbstractMap<K, V> implements InterfaceC61734f<K, V> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f267926j = 8;

    /* renamed from: k */
    @NotNull
    public static final C66928d f267927k = new C66928d(C66944t.INSTANCE.m209851a(), 0);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C66944t<K, V> node;

    /* renamed from: h, reason: from kotlin metadata */
    public final int size;

    /* compiled from: PersistentHashMap.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ls0/d$a;", "", "<init>", "()V", "K", "V", "Ls0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls0/d;", "", "EMPTY", "Ls0/d;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s0.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final <K, V> C66928d<K, V> m209779a() {
            C66928d<K, V> c66928d = C66928d.f267927k;
            Intrinsics.m123813h(c66928d, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return c66928d;
        }

        public Companion() {
        }
    }

    public C66928d(@NotNull C66944t<K, V> c66944t, int i14) {
        this.node = c66944t;
        this.size = i14;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public boolean containsKey(K key) {
        return this.node.m209835k(key != null ? key.hashCode() : 0, key, 0);
    }

    @Override // kotlin.collections.AbstractMap
    @PublishedApi
    @NotNull
    /* renamed from: e */
    public final Set<Map.Entry<K, V>> mo123108e() {
        return m209773q();
    }

    @Override // kotlin.collections.AbstractMap
    /* renamed from: g, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public V get(K key) {
        return this.node.m209839o(key != null ? key.hashCode() : 0, key, 0);
    }

    @Override // p523q0.InterfaceC61734f
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C66930f<K, V> builder2() {
        return new C66930f<>(this);
    }

    /* renamed from: q */
    public final InterfaceC61732d<Map.Entry<K, V>> m209773q() {
        return new C66938n(this);
    }

    @Override // kotlin.collections.AbstractMap
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public InterfaceC61732d<K> mo123109f() {
        return new C66940p(this);
    }

    @NotNull
    /* renamed from: s */
    public final C66944t<K, V> m209775s() {
        return this.node;
    }

    @Override // kotlin.collections.AbstractMap
    @NotNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public InterfaceC61730b<V> mo123111h() {
        return new C66942r(this);
    }

    @NotNull
    /* renamed from: u */
    public C66928d<K, V> m209777u(K key, V value) {
        C66944t.b<K, V> bVarM209818P = this.node.m209818P(key != null ? key.hashCode() : 0, key, value, 0);
        return bVarM209818P == null ? this : new C66928d<>(bVarM209818P.m209852a(), size() + bVarM209818P.getSizeDelta());
    }

    @NotNull
    /* renamed from: v */
    public C66928d<K, V> m209778v(K key) {
        C66944t<K, V> c66944tM209819Q = this.node.m209819Q(key != null ? key.hashCode() : 0, key, 0);
        return this.node == c66944tM209819Q ? this : c66944tM209819Q == null ? INSTANCE.m209779a() : new C66928d<>(c66944tM209819Q, size() - 1);
    }
}
