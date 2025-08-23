package or2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilterSection;

/* compiled from: SortAndFilterState.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ6\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lor2/c;", "", "", "Lzj/pa;", "sections", "Lor2/j;", "toolbar", "Lor2/b;", "footer", "<init>", "(Ljava/util/List;Lor2/j;Lor2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lor2/j;Lor2/b;)Lor2/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Lor2/j;", "e", "()Lor2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lor2/b;", "()Lor2/b;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: or2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SortAndFilterState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShoppingSortAndFilterSection> sections;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AbstractC58284j toolbar;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC58276b footer;

    public SortAndFilterState(@NotNull List<ShoppingSortAndFilterSection> sections, AbstractC58284j abstractC58284j, @NotNull AbstractC58276b footer) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.sections = sections;
        this.toolbar = abstractC58284j;
        this.footer = footer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ SortAndFilterState m182312b(SortAndFilterState sortAndFilterState, List list, AbstractC58284j abstractC58284j, AbstractC58276b abstractC58276b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sortAndFilterState.sections;
        }
        if ((i14 & 2) != 0) {
            abstractC58284j = sortAndFilterState.toolbar;
        }
        if ((i14 & 4) != 0) {
            abstractC58276b = sortAndFilterState.footer;
        }
        return sortAndFilterState.m182313a(list, abstractC58284j, abstractC58276b);
    }

    @NotNull
    /* renamed from: a */
    public final SortAndFilterState m182313a(@NotNull List<ShoppingSortAndFilterSection> sections, AbstractC58284j toolbar, @NotNull AbstractC58276b footer) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(footer, "footer");
        return new SortAndFilterState(sections, toolbar, footer);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC58276b getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: d */
    public final List<ShoppingSortAndFilterSection> m182315d() {
        return this.sections;
    }

    /* renamed from: e, reason: from getter */
    public final AbstractC58284j getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilterState)) {
            return false;
        }
        SortAndFilterState sortAndFilterState = (SortAndFilterState) other;
        return Intrinsics.m123810e(this.sections, sortAndFilterState.sections) && Intrinsics.m123810e(this.toolbar, sortAndFilterState.toolbar) && Intrinsics.m123810e(this.footer, sortAndFilterState.footer);
    }

    public int hashCode() {
        int iHashCode = this.sections.hashCode() * 31;
        AbstractC58284j abstractC58284j = this.toolbar;
        return ((iHashCode + (abstractC58284j == null ? 0 : abstractC58284j.hashCode())) * 31) + this.footer.hashCode();
    }

    @NotNull
    public String toString() {
        return "SortAndFilterState(sections=" + this.sections + ", toolbar=" + this.toolbar + ", footer=" + this.footer + ")";
    }
}
