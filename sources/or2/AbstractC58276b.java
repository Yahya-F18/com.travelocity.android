package or2;

import br2.C6916a;
import br2.SortAndFilterApplyAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import or2.AbstractC58275a;
import org.jetbrains.annotations.NotNull;
import p813zj.QuickAccessFooter;
import p813zj.ShoppingSortAndFilterFooter;

/* compiled from: SortAndFilterState.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u001e2\u00020\u0001:\u0004\u0013\u001e\u0015\rB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0018R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0001\u0003\f!\u0010¨\u0006\""}, m122960d2 = {"Lor2/b;", "", "Lor2/a;", "footer", "", "quickFilterIndex", "<init>", "(Lor2/a;Ljava/lang/Integer;)V", "", "isDoneButtonDisabled", "e", "(Z)Lor2/b;", "Lor2/b$b;", "d", "()Lor2/b$b;", "filterFooter", "Lor2/b$d;", PhoneLaunchActivity.TAG, "(Lor2/a;)Lor2/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lor2/a;", "b", "Ljava/lang/Integer;", "Lbr2/i;", "()Lbr2/i;", "applyAction", "", "()Ljava/lang/String;", "footerLabel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "quickFilterIDs", "Lor2/b$c;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: or2.b */
/* loaded from: classes2.dex */
public abstract class AbstractC58276b {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC58275a footer;

    /* renamed from: b, reason: from kotlin metadata */
    public final Integer quickFilterIndex;

    /* compiled from: SortAndFilterState.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lor2/b$a;", "", "<init>", "()V", "Lor2/a;", "footer", "", "quickFilterIndex", "Lor2/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lor2/a;Ljava/lang/Integer;)Lor2/b$d;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or2.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Success m182311a(@NotNull AbstractC58275a footer, Integer quickFilterIndex) {
            Intrinsics.checkNotNullParameter(footer, "footer");
            return new Success(footer, quickFilterIndex);
        }

        public Companion() {
        }
    }

    /* compiled from: SortAndFilterState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor2/b$b;", "Lor2/b;", "Lor2/a;", "footer", "", "quickFilterIndex", "<init>", "(Lor2/a;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lor2/a;", "e", "Ljava/lang/Integer;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or2.b$b, reason: from toString */
    public static final /* data */ class Error extends AbstractC58276b {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC58275a footer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Integer quickFilterIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull AbstractC58275a footer, Integer num) {
            super(footer, num, null);
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.footer = footer;
            this.quickFilterIndex = num;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.footer, error.footer) && Intrinsics.m123810e(this.quickFilterIndex, error.quickFilterIndex);
        }

        public int hashCode() {
            int iHashCode = this.footer.hashCode() * 31;
            Integer num = this.quickFilterIndex;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Error(footer=" + this.footer + ", quickFilterIndex=" + this.quickFilterIndex + ")";
        }
    }

    /* compiled from: SortAndFilterState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor2/b$c;", "Lor2/b;", "Lor2/a;", "footer", "", "quickFilterIndex", "<init>", "(Lor2/a;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lor2/a;", "e", "Ljava/lang/Integer;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or2.b$c, reason: from toString */
    public static final /* data */ class Loading extends AbstractC58276b {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC58275a footer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Integer quickFilterIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(@NotNull AbstractC58275a footer, Integer num) {
            super(footer, num, null);
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.footer = footer;
            this.quickFilterIndex = num;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.m123810e(this.footer, loading.footer) && Intrinsics.m123810e(this.quickFilterIndex, loading.quickFilterIndex);
        }

        public int hashCode() {
            int iHashCode = this.footer.hashCode() * 31;
            Integer num = this.quickFilterIndex;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Loading(footer=" + this.footer + ", quickFilterIndex=" + this.quickFilterIndex + ")";
        }
    }

    /* compiled from: SortAndFilterState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor2/b$d;", "Lor2/b;", "Lor2/a;", "footer", "", "quickFilterIndex", "<init>", "(Lor2/a;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lor2/a;", "e", "Ljava/lang/Integer;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or2.b$d, reason: from toString */
    public static final /* data */ class Success extends AbstractC58276b {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC58275a footer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Integer quickFilterIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull AbstractC58275a footer, Integer num) {
            super(footer, num, null);
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.footer = footer;
            this.quickFilterIndex = num;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.footer, success.footer) && Intrinsics.m123810e(this.quickFilterIndex, success.quickFilterIndex);
        }

        public int hashCode() {
            int iHashCode = this.footer.hashCode() * 31;
            Integer num = this.quickFilterIndex;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Success(footer=" + this.footer + ", quickFilterIndex=" + this.quickFilterIndex + ")";
        }
    }

    public /* synthetic */ AbstractC58276b(AbstractC58275a abstractC58275a, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC58275a, num);
    }

    /* renamed from: a */
    public final SortAndFilterApplyAction m182305a() {
        AbstractC58275a abstractC58275a = this.footer;
        if ((abstractC58275a instanceof AbstractC58275a.DefaultFilterFooter) && this.quickFilterIndex != null) {
            return C6916a.m29703c(((AbstractC58275a.DefaultFilterFooter) abstractC58275a).getData(), this.quickFilterIndex.intValue());
        }
        if (abstractC58275a instanceof AbstractC58275a.DefaultFilterFooter) {
            return C6916a.m29702b(((AbstractC58275a.DefaultFilterFooter) abstractC58275a).getData());
        }
        return null;
    }

    /* renamed from: b */
    public final String m182306b() {
        AbstractC58275a abstractC58275a = this.footer;
        if ((abstractC58275a instanceof AbstractC58275a.DefaultFilterFooter) && this.quickFilterIndex != null) {
            return C6916a.m29704d(((AbstractC58275a.DefaultFilterFooter) abstractC58275a).getData(), this.quickFilterIndex.intValue());
        }
        if (abstractC58275a instanceof AbstractC58275a.DefaultFilterFooter) {
            return ((AbstractC58275a.DefaultFilterFooter) abstractC58275a).getData().getSortAndFilterModalFooter().getFooterLabel();
        }
        return null;
    }

    /* renamed from: c */
    public final List<String> m182307c() {
        List<QuickAccessFooter.QuickAccessFilter> listM274987b;
        QuickAccessFooter.FilterPill filterPill;
        AbstractC58275a abstractC58275a = this.footer;
        if (!(abstractC58275a instanceof AbstractC58275a.DefaultFilterFooter) || (listM274987b = ((AbstractC58275a.DefaultFilterFooter) abstractC58275a).getData().getQuickAccessFooter().m274987b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM274987b.iterator();
        while (it.hasNext()) {
            QuickAccessFooter.OnShoppingSortAndFilterQuickFilter onShoppingSortAndFilterQuickFilter = ((QuickAccessFooter.QuickAccessFilter) it.next()).getOnShoppingSortAndFilterQuickFilter();
            String id4 = (onShoppingSortAndFilterQuickFilter == null || (filterPill = onShoppingSortAndFilterQuickFilter.getFilterPill()) == null) ? null : filterPill.getId();
            if (id4 != null) {
                arrayList.add(id4);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final Error m182308d() {
        if (this.footer instanceof AbstractC58275a.DefaultFilterFooter) {
            return new Error(new AbstractC58275a.DefaultFilterFooter(C6916a.m29706f(((AbstractC58275a.DefaultFilterFooter) this.footer).getData())), this.quickFilterIndex);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC58276b m182309e(boolean isDoneButtonDisabled) {
        if (this.footer instanceof AbstractC58275a.DefaultFilterFooter) {
            return new Loading(new AbstractC58275a.DefaultFilterFooter(C6916a.m29707g(((AbstractC58275a.DefaultFilterFooter) this.footer).getData(), isDoneButtonDisabled)), this.quickFilterIndex);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: f */
    public final Success m182310f(@NotNull AbstractC58275a filterFooter) {
        Intrinsics.checkNotNullParameter(filterFooter, "filterFooter");
        if (!(this.footer instanceof AbstractC58275a.DefaultFilterFooter)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC58275a.DefaultFilterFooter defaultFilterFooter = (AbstractC58275a.DefaultFilterFooter) filterFooter;
        return new Success(new AbstractC58275a.DefaultFilterFooter(ShoppingSortAndFilterFooter.m275298b(((AbstractC58275a.DefaultFilterFooter) this.footer).getData(), null, defaultFilterFooter.getData().getSortAndFilterModalFooter(), C6916a.m29708h(((AbstractC58275a.DefaultFilterFooter) this.footer).getData().getQuickAccessFooter(), defaultFilterFooter.getData().getQuickAccessFooter()), 1, null)), this.quickFilterIndex);
    }

    public AbstractC58276b(AbstractC58275a abstractC58275a, Integer num) {
        this.footer = abstractC58275a;
        this.quickFilterIndex = num;
    }
}
