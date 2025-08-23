package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Leb2/a0;", "", "Leb2/p;", "dialogButtonAction", "Leb2/w;", "tripsButtonFields", "<init>", "(Leb2/p;Leb2/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leb2/p;", "getDialogButtonAction", "()Leb2/p;", "b", "Leb2/w;", "getTripsButtonFields", "()Leb2/w;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.a0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsDialogButtonVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AbstractC24458p dialogButtonAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsButtonFieldsVM tripsButtonFields;

    public TripsDialogButtonVM(AbstractC24458p abstractC24458p, @NotNull TripsButtonFieldsVM tripsButtonFields) {
        Intrinsics.checkNotNullParameter(tripsButtonFields, "tripsButtonFields");
        this.dialogButtonAction = abstractC24458p;
        this.tripsButtonFields = tripsButtonFields;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDialogButtonVM)) {
            return false;
        }
        TripsDialogButtonVM tripsDialogButtonVM = (TripsDialogButtonVM) other;
        return Intrinsics.m123810e(this.dialogButtonAction, tripsDialogButtonVM.dialogButtonAction) && Intrinsics.m123810e(this.tripsButtonFields, tripsDialogButtonVM.tripsButtonFields);
    }

    public int hashCode() {
        AbstractC24458p abstractC24458p = this.dialogButtonAction;
        return ((abstractC24458p == null ? 0 : abstractC24458p.hashCode()) * 31) + this.tripsButtonFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsDialogButtonVM(dialogButtonAction=" + this.dialogButtonAction + ", tripsButtonFields=" + this.tripsButtonFields + ")";
    }
}
