package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import p760y0.SnapshotStateMap;

/* compiled from: SnapshotState.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u00122*\u0010\u0017\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00160\n\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u0012*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00160\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u001d\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"T", "value", "Ln0/r2;", "policy", "Ln0/i1;", "e", "(Ljava/lang/Object;Ln0/r2;)Ln0/i1;", "Ly0/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly0/v;", "", "elements", "b", "([Ljava/lang/Object;)Ly0/v;", "", "h", "(Ljava/util/Collection;)Ly0/v;", "K", "V", "Ly0/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ly0/x;", "Lkotlin/Pair;", "pairs", "d", "([Lkotlin/Pair;)Ly0/x;", "", "i", "(Ljava/lang/Iterable;)Ly0/x;", "newValue", "Ln0/d3;", "g", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)Ln0/d3;", "runtime_release"}, m122961k = 5, m122962mv = {1, 8, 0}, m122964xi = 48, m122965xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension
/* renamed from: n0.x2 */
/* loaded from: classes.dex */
public final /* synthetic */ class C53513x2 {
    @NotNull
    /* renamed from: a */
    public static final <T> SnapshotStateList<T> m167680a() {
        return new SnapshotStateList<>();
    }

    @NotNull
    /* renamed from: b */
    public static final <T> SnapshotStateList<T> m167681b(@NotNull T... tArr) {
        SnapshotStateList<T> c84467v = new SnapshotStateList<>();
        c84467v.addAll(ArraysKt___ArraysKt.m123250c1(tArr));
        return c84467v;
    }

    @NotNull
    /* renamed from: c */
    public static final <K, V> SnapshotStateMap<K, V> m167682c() {
        return new SnapshotStateMap<>();
    }

    @NotNull
    /* renamed from: d */
    public static final <K, V> SnapshotStateMap<K, V> m167683d(@NotNull Pair<? extends K, ? extends V>... pairArr) {
        SnapshotStateMap<K, V> c84469x = new SnapshotStateMap<>();
        c84469x.putAll(C41077t.m123606z(pairArr));
        return c84469x;
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC53449i1<T> m167684e(T t14, @NotNull InterfaceC53489r2<T> interfaceC53489r2) {
        return C53407a.m167359d(t14, interfaceC53489r2);
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC53449i1 m167685f(Object obj, InterfaceC53489r2 interfaceC53489r2, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            interfaceC53489r2 = C53493s2.m167633t();
        }
        return C53493s2.m167623j(obj, interfaceC53489r2);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC53426d3<T> m167686g(T t14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1058319986, i14, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:309)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m167685f(t14, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC53449i1.setValue(t14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53449i1;
    }

    @NotNull
    /* renamed from: h */
    public static final <T> SnapshotStateList<T> m167687h(@NotNull Collection<? extends T> collection) {
        SnapshotStateList<T> c84467v = new SnapshotStateList<>();
        c84467v.addAll(collection);
        return c84467v;
    }

    @NotNull
    /* renamed from: i */
    public static final <K, V> SnapshotStateMap<K, V> m167688i(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        SnapshotStateMap<K, V> c84469x = new SnapshotStateMap<>();
        c84469x.putAll(C41077t.m123602v(iterable));
        return c84469x;
    }
}
