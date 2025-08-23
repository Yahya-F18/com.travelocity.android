package p397l3;

import android.util.LongSparseArray;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.collections.LongIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LongSparseArray.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"T", "Landroid/util/LongSparseArray;", "Lkotlin/collections/LongIterator;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/util/LongSparseArray;)Lkotlin/collections/LongIterator;", "core-ktx_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l3.c */
/* loaded from: classes.dex */
public final class C42820c {

    /* compiled from: LongSparseArray.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"l3/c$a", "Lkotlin/collections/LongIterator;", "", "hasNext", "()Z", "", "nextLong", "()J", "", "d", "I", "getIndex", "()I", "setIndex", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "core-ktx_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l3.c$a */
    public static final class a extends LongIterator {

        /* renamed from: d, reason: from kotlin metadata */
        public int index;

        /* renamed from: e */
        final /* synthetic */ LongSparseArray<T> f170658e;

        public a(LongSparseArray<T> longSparseArray) {
            this.f170658e = longSparseArray;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.f170658e.size();
        }

        @Override // kotlin.collections.LongIterator
        public long nextLong() {
            LongSparseArray<T> longSparseArray = this.f170658e;
            int i14 = this.index;
            this.index = i14 + 1;
            return longSparseArray.keyAt(i14);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> LongIterator m135044a(@NotNull LongSparseArray<T> longSparseArray) {
        return new a(longSparseArray);
    }
}
