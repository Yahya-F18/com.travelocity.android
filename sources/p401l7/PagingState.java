package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43179n0;

/* compiled from: PagingState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B=\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Ll7/o0;", "", "Key", "Value", "", "Ll7/n0$b$b;", "pages", "", "anchorPosition", "Ll7/k0;", "config", "leadingPlaceholderCount", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ll7/k0;I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "(I)Ll7/n0$b$b;", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "e", "()Ljava/util/List;", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "Ll7/k0;", "d", "()Ll7/k0;", "I", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.o0, reason: from toString */
/* loaded from: classes12.dex */
public final class PagingState<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC43179n0.b.C89925b<Key, Value>> pages;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer anchorPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final C43173k0 config;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int leadingPlaceholderCount;

    public PagingState(@NotNull List<AbstractC43179n0.b.C89925b<Key, Value>> pages, Integer num, @NotNull C43173k0 config, int i14) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(config, "config");
        this.pages = pages;
        this.anchorPosition = num;
        this.config = config;
        this.leadingPlaceholderCount = i14;
    }

    /* renamed from: b */
    public final AbstractC43179n0.b.C89925b<Key, Value> m136312b(int anchorPosition) {
        List<AbstractC43179n0.b.C89925b<Key, Value>> list = this.pages;
        if ((list instanceof Collection) && list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((AbstractC43179n0.b.C89925b) it.next()).m136292b().isEmpty()) {
                int size = anchorPosition - this.leadingPlaceholderCount;
                int i14 = 0;
                while (i14 < C41063f.m123529p(m136315e()) && size > C41063f.m123529p(m136315e().get(i14).m136292b())) {
                    size -= m136315e().get(i14).m136292b().size();
                    i14++;
                }
                return size < 0 ? (AbstractC43179n0.b.C89925b) CollectionsKt.m123361v0(this.pages) : this.pages.get(i14);
            }
        }
        return null;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getAnchorPosition() {
        return this.anchorPosition;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C43173k0 getConfig() {
        return this.config;
    }

    @NotNull
    /* renamed from: e */
    public final List<AbstractC43179n0.b.C89925b<Key, Value>> m136315e() {
        return this.pages;
    }

    public boolean equals(Object other) {
        if (!(other instanceof PagingState)) {
            return false;
        }
        PagingState pagingState = (PagingState) other;
        return Intrinsics.m123810e(this.pages, pagingState.pages) && Intrinsics.m123810e(this.anchorPosition, pagingState.anchorPosition) && Intrinsics.m123810e(this.config, pagingState.config) && this.leadingPlaceholderCount == pagingState.leadingPlaceholderCount;
    }

    public int hashCode() {
        int iHashCode = this.pages.hashCode();
        Integer num = this.anchorPosition;
        return iHashCode + (num != null ? num.hashCode() : 0) + this.config.hashCode() + Integer.hashCode(this.leadingPlaceholderCount);
    }

    @NotNull
    public String toString() {
        return "PagingState(pages=" + this.pages + ", anchorPosition=" + this.anchorPosition + ", config=" + this.config + ", leadingPlaceholderCount=" + this.leadingPlaceholderCount + ')';
    }
}
