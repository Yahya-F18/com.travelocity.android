package dr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySortAndFilterAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldr2/c;", "Ldr2/e;", "Lma/w0;", "Lmd0/ge3;", "criterialInput", "<init>", "(Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dr2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OnDoneClick extends AbstractC23031e {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> criterialInput;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDoneClick(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> criterialInput) {
        super(null);
        Intrinsics.checkNotNullParameter(criterialInput, "criterialInput");
        this.criterialInput = criterialInput;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m67440a() {
        return this.criterialInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnDoneClick) && Intrinsics.m123810e(this.criterialInput, ((OnDoneClick) other).criterialInput);
    }

    public int hashCode() {
        return this.criterialInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnDoneClick(criterialInput=" + this.criterialInput + ")";
    }
}
