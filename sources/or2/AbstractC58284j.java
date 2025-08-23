package or2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.UiToolbar;

/* compiled from: SortAndFilterState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lor2/j;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lor2/j$a;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: or2.j */
/* loaded from: classes2.dex */
public abstract class AbstractC58284j {

    /* compiled from: SortAndFilterState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor2/j$a;", "Lor2/j;", "Lzj/fd;", "toolbar", "<init>", "(Lzj/fd;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/fd;)Lor2/j$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzj/fd;", "b", "()Lzj/fd;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or2.j$a, reason: from toString */
    public static final /* data */ class Default extends AbstractC58284j {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final UiToolbar toolbar;

        public Default(UiToolbar uiToolbar) {
            super(null);
            this.toolbar = uiToolbar;
        }

        @NotNull
        /* renamed from: a */
        public final Default m182400a(UiToolbar toolbar) {
            return new Default(toolbar);
        }

        /* renamed from: b, reason: from getter */
        public final UiToolbar getToolbar() {
            return this.toolbar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Default) && Intrinsics.m123810e(this.toolbar, ((Default) other).toolbar);
        }

        public int hashCode() {
            UiToolbar uiToolbar = this.toolbar;
            if (uiToolbar == null) {
                return 0;
            }
            return uiToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Default(toolbar=" + this.toolbar + ")";
        }
    }

    public /* synthetic */ AbstractC58284j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC58284j() {
    }
}
