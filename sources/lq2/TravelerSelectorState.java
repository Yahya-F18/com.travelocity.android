package lq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;

/* compiled from: TravelerSelectorState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Llq2/t;", "", "Lq10/k1;", "travelerSelectorField", "<init>", "(Lq10/k1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/k1;)Llq2/t;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq10/k1;", "b", "()Lq10/k1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.t, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelerSelectorState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormTravelersField travelerSelectorField;

    /* JADX WARN: Multi-variable type inference failed */
    public TravelerSelectorState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final TravelerSelectorState m142341a(EgdsSearchFormTravelersField travelerSelectorField) {
        return new TravelerSelectorState(travelerSelectorField);
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSearchFormTravelersField getTravelerSelectorField() {
        return this.travelerSelectorField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TravelerSelectorState) && Intrinsics.m123810e(this.travelerSelectorField, ((TravelerSelectorState) other).travelerSelectorField);
    }

    public int hashCode() {
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.travelerSelectorField;
        if (egdsSearchFormTravelersField == null) {
            return 0;
        }
        return egdsSearchFormTravelersField.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerSelectorState(travelerSelectorField=" + this.travelerSelectorField + ")";
    }

    public TravelerSelectorState(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        this.travelerSelectorField = egdsSearchFormTravelersField;
    }

    public /* synthetic */ TravelerSelectorState(EgdsSearchFormTravelersField egdsSearchFormTravelersField, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormTravelersField);
    }
}
