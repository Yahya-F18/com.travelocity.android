package p501p1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.AbstractC3386l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: HitTestResult.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0013\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002N\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u0004J\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0004\b\u001b\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\rJ\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010(J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020.2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b/\u00101J%\u00104\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0005¢\u0006\u0004\b6\u0010\u0004R\u001e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u000108078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010G\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bD\u0010A\u001a\u0004\bE\u0010FR\"\u0010M\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\r\"\u0004\bK\u0010L\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006O"}, m122960d2 = {"Lp1/r;", "", "Landroidx/compose/ui/Modifier$a;", "<init>", "()V", "", "D", "Lp1/n;", "q", "()J", "p", "", Defaults.ABLY_VERSION_PARAM, "()Z", "b", "", "distanceFromEdge", "isInLayer", "B", "(FZ)Z", "node", "Lkotlin/Function0;", "childHitTest", "w", "(Landroidx/compose/ui/Modifier$a;ZLkotlin/jvm/functions/Function0;)V", "y", "(Landroidx/compose/ui/Modifier$a;FZLkotlin/jvm/functions/Function0;)V", "E", ModuleResponse.JSON_PROPERTY_ELEMENT, "o", "(Landroidx/compose/ui/Modifier$a;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "s", "(I)Landroidx/compose/ui/Modifier$a;", "A", "(Landroidx/compose/ui/Modifier$a;)I", "isEmpty", "", "iterator", "()Ljava/util/Iterator;", "C", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "clear", "", "", "d", "[Ljava/lang/Object;", "values", "", "e", "[J", "distanceFromEdgeAndInLayer", PhoneLaunchActivity.TAG, "I", "hitDepth", "<set-?>", "g", "u", "()I", "size", "h", "Z", "t", "setShouldSharePointerInputWithSibling", "(Z)V", "shouldSharePointerInputWithSibling", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.r */
/* loaded from: classes.dex */
public final class C59296r implements List<Modifier.AbstractC3066a>, KMappedMarker {

    /* renamed from: g, reason: from kotlin metadata */
    public int size;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Object[] values = new Object[16];

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public long[] distanceFromEdgeAndInLayer = new long[16];

    /* renamed from: f, reason: from kotlin metadata */
    public int hitDepth = -1;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean shouldSharePointerInputWithSibling = true;

    /* compiled from: HitTestResult.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u0014\u0010*\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010&¨\u0006+"}, m122960d2 = {"Lp1/r$b;", "", "Landroidx/compose/ui/Modifier$a;", "", "minIndex", "maxIndex", "<init>", "(Lp1/r;II)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "b", "(Landroidx/compose/ui/Modifier$a;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "j", "(I)Landroidx/compose/ui/Modifier$a;", "n", "(Landroidx/compose/ui/Modifier$a;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "o", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "d", "I", "getMinIndex", "()I", "e", "getMaxIndex", "k", "size", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: p1.r$b */
    public final class b implements List<Modifier.AbstractC3066a>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        public final int minIndex;

        /* renamed from: e, reason: from kotlin metadata */
        public final int maxIndex;

        public b(int i14, int i15) {
            this.minIndex = i14;
            this.maxIndex = i15;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i14, Modifier.AbstractC3066a abstractC3066a) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i14, Collection<? extends Modifier.AbstractC3066a> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: b */
        public boolean m185419b(@NotNull Modifier.AbstractC3066a element) {
            return indexOf(element) != -1;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Modifier.AbstractC3066a) {
                return m185419b((Modifier.AbstractC3066a) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> elements) {
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (!contains((Modifier.AbstractC3066a) it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Modifier.AbstractC3066a) {
                return m185422n((Modifier.AbstractC3066a) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<Modifier.AbstractC3066a> iterator() {
            C59296r c59296r = C59296r.this;
            int i14 = this.minIndex;
            return c59296r.new a(i14, i14, this.maxIndex);
        }

        @Override // java.util.List
        @NotNull
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Modifier.AbstractC3066a get(int index) {
            Object obj = C59296r.this.values[index + this.minIndex];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (Modifier.AbstractC3066a) obj;
        }

        /* renamed from: k */
        public int m185421k() {
            return this.maxIndex - this.minIndex;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Modifier.AbstractC3066a) {
                return m185423o((Modifier.AbstractC3066a) obj);
            }
            return -1;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Modifier.AbstractC3066a> listIterator() {
            C59296r c59296r = C59296r.this;
            int i14 = this.minIndex;
            return c59296r.new a(i14, i14, this.maxIndex);
        }

        /* renamed from: n */
        public int m185422n(@NotNull Modifier.AbstractC3066a element) {
            int i14 = this.minIndex;
            int i15 = this.maxIndex;
            if (i14 > i15) {
                return -1;
            }
            while (!Intrinsics.m123810e(C59296r.this.values[i14], element)) {
                if (i14 == i15) {
                    return -1;
                }
                i14++;
            }
            return i14 - this.minIndex;
        }

        /* renamed from: o */
        public int m185423o(@NotNull Modifier.AbstractC3066a element) {
            int i14 = this.maxIndex;
            int i15 = this.minIndex;
            if (i15 > i14) {
                return -1;
            }
            while (!Intrinsics.m123810e(C59296r.this.values[i14], element)) {
                if (i14 == i15) {
                    return -1;
                }
                i14--;
            }
            return i14 - this.minIndex;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Modifier.AbstractC3066a remove(int i14) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<Modifier.AbstractC3066a> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Modifier.AbstractC3066a set(int i14, Modifier.AbstractC3066a abstractC3066a) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return m185421k();
        }

        @Override // java.util.List
        public void sort(Comparator<? super Modifier.AbstractC3066a> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public List<Modifier.AbstractC3066a> subList(int fromIndex, int toIndex) {
            C59296r c59296r = C59296r.this;
            int i14 = this.minIndex;
            return c59296r.new b(fromIndex + i14, i14 + toIndex);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.m123798a(this);
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends Modifier.AbstractC3066a> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Modifier.AbstractC3066a> listIterator(int index) {
            C59296r c59296r = C59296r.this;
            int i14 = this.minIndex;
            return c59296r.new a(index + i14, i14, this.maxIndex);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.m123799b(this, tArr);
        }
    }

    /* renamed from: A */
    public int m185402A(@NotNull Modifier.AbstractC3066a element) {
        int iM123529p = C41063f.m123529p(this);
        if (iM123529p < 0) {
            return -1;
        }
        int i14 = 0;
        while (!Intrinsics.m123810e(this.values[i14], element)) {
            if (i14 == iM123529p) {
                return -1;
            }
            i14++;
        }
        return i14;
    }

    /* renamed from: B */
    public final boolean m185403B(float distanceFromEdge, boolean isInLayer) {
        if (this.hitDepth == C41063f.m123529p(this)) {
            return true;
        }
        return C59287n.m185372a(m185410q(), C59298s.m185434a(distanceFromEdge, isInLayer)) > 0;
    }

    /* renamed from: C */
    public int m185404C(@NotNull Modifier.AbstractC3066a element) {
        for (int iM123529p = C41063f.m123529p(this); -1 < iM123529p; iM123529p--) {
            if (Intrinsics.m123810e(this.values[iM123529p], element)) {
                return iM123529p;
            }
        }
        return -1;
    }

    /* renamed from: D */
    public final void m185405D() {
        int i14 = this.hitDepth + 1;
        int iM123529p = C41063f.m123529p(this);
        if (i14 <= iM123529p) {
            while (true) {
                this.values[i14] = null;
                if (i14 == iM123529p) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.size = this.hitDepth + 1;
    }

    /* renamed from: E */
    public final void m185406E(@NotNull Modifier.AbstractC3066a node, float distanceFromEdge, boolean isInLayer, @NotNull Function0<Unit> childHitTest) {
        if (this.hitDepth == C41063f.m123529p(this)) {
            m185416y(node, distanceFromEdge, isInLayer, childHitTest);
            if (this.hitDepth + 1 == C41063f.m123529p(this)) {
                m185405D();
                return;
            }
            return;
        }
        long jM185410q = m185410q();
        int i14 = this.hitDepth;
        this.hitDepth = C41063f.m123529p(this);
        m185416y(node, distanceFromEdge, isInLayer, childHitTest);
        if (this.hitDepth + 1 < C41063f.m123529p(this) && C59287n.m185372a(jM185410q, m185410q()) > 0) {
            int i15 = this.hitDepth + 1;
            int i16 = i14 + 1;
            Object[] objArr = this.values;
            ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, i16, i15, size());
            long[] jArr = this.distanceFromEdgeAndInLayer;
            ArraysKt___ArraysJvmKt.m123153k(jArr, jArr, i16, i15, size());
            this.hitDepth = ((size() + i14) - this.hitDepth) - 1;
        }
        m185405D();
        this.hitDepth = i14;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i14, Modifier.AbstractC3066a abstractC3066a) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i14, Collection<? extends Modifier.AbstractC3066a> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: b */
    public final void m185407b() {
        this.hitDepth = size() - 1;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.hitDepth = -1;
        m185405D();
        this.shouldSharePointerInputWithSibling = true;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Modifier.AbstractC3066a) {
            return m185408o((Modifier.AbstractC3066a) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains((Modifier.AbstractC3066a) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Modifier.AbstractC3066a) {
            return m185402A((Modifier.AbstractC3066a) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<Modifier.AbstractC3066a> iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Modifier.AbstractC3066a) {
            return m185404C((Modifier.AbstractC3066a) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Modifier.AbstractC3066a> listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    /* renamed from: o */
    public boolean m185408o(@NotNull Modifier.AbstractC3066a element) {
        return indexOf(element) != -1;
    }

    /* renamed from: p */
    public final void m185409p() {
        int i14 = this.hitDepth;
        Object[] objArr = this.values;
        if (i14 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.distanceFromEdgeAndInLayer, length);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.distanceFromEdgeAndInLayer = jArrCopyOf;
        }
    }

    /* renamed from: q */
    public final long m185410q() {
        long jM185434a = C59298s.m185434a(Float.POSITIVE_INFINITY, false);
        int i14 = this.hitDepth + 1;
        int iM123529p = C41063f.m123529p(this);
        if (i14 <= iM123529p) {
            while (true) {
                long jM185373b = C59287n.m185373b(this.distanceFromEdgeAndInLayer[i14]);
                if (C59287n.m185372a(jM185373b, jM185434a) < 0) {
                    jM185434a = jM185373b;
                }
                if ((C59287n.m185374c(jM185434a) < 0.0f && C59287n.m185375d(jM185434a)) || i14 == iM123529p) {
                    break;
                }
                i14++;
            }
        }
        return jM185434a;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Modifier.AbstractC3066a remove(int i14) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<Modifier.AbstractC3066a> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Modifier.AbstractC3066a get(int index) {
        Object obj = this.values[index];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (Modifier.AbstractC3066a) obj;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Modifier.AbstractC3066a set(int i14, Modifier.AbstractC3066a abstractC3066a) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    public void sort(Comparator<? super Modifier.AbstractC3066a> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<Modifier.AbstractC3066a> subList(int fromIndex, int toIndex) {
        return new b(fromIndex, toIndex);
    }

    /* renamed from: t, reason: from getter */
    public final boolean getShouldSharePointerInputWithSibling() {
        return this.shouldSharePointerInputWithSibling;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m123798a(this);
    }

    /* renamed from: u, reason: from getter */
    public int getSize() {
        return this.size;
    }

    /* renamed from: v */
    public final boolean m185414v() {
        long jM185410q = m185410q();
        return C59287n.m185374c(jM185410q) < 0.0f && C59287n.m185375d(jM185410q);
    }

    /* renamed from: w */
    public final void m185415w(@NotNull Modifier.AbstractC3066a node, boolean isInLayer, @NotNull Function0<Unit> childHitTest) {
        m185416y(node, -1.0f, isInLayer, childHitTest);
        AbstractC3386l coordinator = node.getCoordinator();
        if (coordinator == null || coordinator.m14672s3()) {
            return;
        }
        this.shouldSharePointerInputWithSibling = false;
    }

    /* renamed from: y */
    public final void m185416y(@NotNull Modifier.AbstractC3066a node, float distanceFromEdge, boolean isInLayer, @NotNull Function0<Unit> childHitTest) {
        int i14 = this.hitDepth;
        this.hitDepth = i14 + 1;
        m185409p();
        Object[] objArr = this.values;
        int i15 = this.hitDepth;
        objArr[i15] = node;
        this.distanceFromEdgeAndInLayer[i15] = C59298s.m185434a(distanceFromEdge, isInLayer);
        m185405D();
        childHitTest.invoke();
        this.hitDepth = i14;
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends Modifier.AbstractC3066a> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Modifier.AbstractC3066a> listIterator(int index) {
        return new a(this, index, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.m123799b(this, tArr);
    }

    /* compiled from: HitTestResult.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lp1/r$a;", "", "Landroidx/compose/ui/Modifier$a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "minIndex", "maxIndex", "<init>", "(Lp1/r;III)V", "", "hasNext", "()Z", "hasPrevious", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/Modifier$a;", "nextIndex", "()I", "d", "previousIndex", "I", "getIndex", "setIndex", "(I)V", "e", "getMinIndex", PhoneLaunchActivity.TAG, "getMaxIndex", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r$a */
    public final class a implements ListIterator<Modifier.AbstractC3066a>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        public int index;

        /* renamed from: e, reason: from kotlin metadata */
        public final int minIndex;

        /* renamed from: f, reason: from kotlin metadata */
        public final int maxIndex;

        public a(int i14, int i15, int i16) {
            this.index = i14;
            this.minIndex = i15;
            this.maxIndex = i16;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Modifier.AbstractC3066a next() {
            Object[] objArr = C59296r.this.values;
            int i14 = this.index;
            this.index = i14 + 1;
            Object obj = objArr[i14];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (Modifier.AbstractC3066a) obj;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Modifier.AbstractC3066a abstractC3066a) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        @NotNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Modifier.AbstractC3066a previous() {
            Object[] objArr = C59296r.this.values;
            int i14 = this.index - 1;
            this.index = i14;
            Object obj = objArr[i14];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (Modifier.AbstractC3066a) obj;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.index < this.maxIndex;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.index > this.minIndex;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.index - this.minIndex;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.index - this.minIndex) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Modifier.AbstractC3066a abstractC3066a) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(C59296r c59296r, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
            this((i17 & 1) != 0 ? 0 : i14, (i17 & 2) != 0 ? 0 : i15, (i17 & 4) != 0 ? c59296r.size() : i16);
        }
    }
}
