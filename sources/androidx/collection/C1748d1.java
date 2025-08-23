package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SparseArray.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"T", "Landroidx/collection/b1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/collection/b1;)Ljava/util/Iterator;", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.collection.d1 */
/* loaded from: classes.dex */
public final class C1748d1 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SparseArray.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"androidx/collection/d1$a", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "d", "I", "getIndex", "()I", "setIndex", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.collection.d1$a */
    public static final class a<T> implements Iterator<T>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        public int index;

        /* renamed from: e */
        public final /* synthetic */ C1742b1<T> f8516e;

        public a(C1742b1<T> c1742b1) {
            this.f8516e = c1742b1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.f8516e.m6002o();
        }

        @Override // java.util.Iterator
        public T next() {
            C1742b1<T> c1742b1 = this.f8516e;
            int i14 = this.index;
            this.index = i14 + 1;
            return c1742b1.m6003p(i14);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Iterator<T> m6032a(@NotNull C1742b1<T> c1742b1) {
        Intrinsics.checkNotNullParameter(c1742b1, "<this>");
        return new a(c1742b1);
    }
}
