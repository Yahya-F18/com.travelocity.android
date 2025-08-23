package ar2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSelectedFiltersField;

/* compiled from: FilterSelection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lar2/i;", "Lar2/c;", "Lzj/x7;", "field", "<init>", "(Lzj/x7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzj/x7;", "()Lzj/x7;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ar2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SelectedFiltersSelection extends AbstractC5120c {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSelectedFiltersField field;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectedFiltersSelection(@NotNull ShoppingSelectedFiltersField field) {
        super(null);
        Intrinsics.checkNotNullParameter(field, "field");
        this.field = field;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ShoppingSelectedFiltersField getField() {
        return this.field;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SelectedFiltersSelection) && Intrinsics.m123810e(this.field, ((SelectedFiltersSelection) other).field);
    }

    public int hashCode() {
        return this.field.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedFiltersSelection(field=" + this.field + ")";
    }
}
