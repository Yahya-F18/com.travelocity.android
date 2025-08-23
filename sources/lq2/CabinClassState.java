package lq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.EgdsSearchFormInputField;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: CabinClassState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Llq2/a;", "", "", "showCabinClass", "Lsb3/t;", "selectedCabinClass", "Ll10/q1;", "cabinClassField", "<init>", "(ZLsb3/t;Ll10/q1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLsb3/t;Ll10/q1;)Llq2/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "Lsb3/t;", "d", "()Lsb3/t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll10/q1;", "()Ll10/q1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CabinClassState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showCabinClass;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Option selectedCabinClass;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormInputField cabinClassField;

    public CabinClassState() {
        this(false, null, null, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ CabinClassState m142177b(CabinClassState cabinClassState, boolean z14, Option option, EgdsSearchFormInputField egdsSearchFormInputField, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = cabinClassState.showCabinClass;
        }
        if ((i14 & 2) != 0) {
            option = cabinClassState.selectedCabinClass;
        }
        if ((i14 & 4) != 0) {
            egdsSearchFormInputField = cabinClassState.cabinClassField;
        }
        return cabinClassState.m142178a(z14, option, egdsSearchFormInputField);
    }

    @NotNull
    /* renamed from: a */
    public final CabinClassState m142178a(boolean showCabinClass, @NotNull Option selectedCabinClass, EgdsSearchFormInputField cabinClassField) {
        Intrinsics.checkNotNullParameter(selectedCabinClass, "selectedCabinClass");
        return new CabinClassState(showCabinClass, selectedCabinClass, cabinClassField);
    }

    /* renamed from: c, reason: from getter */
    public final EgdsSearchFormInputField getCabinClassField() {
        return this.cabinClassField;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Option getSelectedCabinClass() {
        return this.selectedCabinClass;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowCabinClass() {
        return this.showCabinClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CabinClassState)) {
            return false;
        }
        CabinClassState cabinClassState = (CabinClassState) other;
        return this.showCabinClass == cabinClassState.showCabinClass && Intrinsics.m123810e(this.selectedCabinClass, cabinClassState.selectedCabinClass) && Intrinsics.m123810e(this.cabinClassField, cabinClassState.cabinClassField);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.showCabinClass) * 31) + this.selectedCabinClass.hashCode()) * 31;
        EgdsSearchFormInputField egdsSearchFormInputField = this.cabinClassField;
        return iHashCode + (egdsSearchFormInputField == null ? 0 : egdsSearchFormInputField.hashCode());
    }

    @NotNull
    public String toString() {
        return "CabinClassState(showCabinClass=" + this.showCabinClass + ", selectedCabinClass=" + this.selectedCabinClass + ", cabinClassField=" + this.cabinClassField + ")";
    }

    public CabinClassState(boolean z14, @NotNull Option selectedCabinClass, EgdsSearchFormInputField egdsSearchFormInputField) {
        Intrinsics.checkNotNullParameter(selectedCabinClass, "selectedCabinClass");
        this.showCabinClass = z14;
        this.selectedCabinClass = selectedCabinClass;
        this.cabinClassField = egdsSearchFormInputField;
    }

    public /* synthetic */ CabinClassState(boolean z14, Option option, EgdsSearchFormInputField egdsSearchFormInputField, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? C45069b.m142182a() : option, (i14 & 4) != 0 ? null : egdsSearchFormInputField);
    }
}
