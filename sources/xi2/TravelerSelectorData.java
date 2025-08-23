package xi2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0014\u0010\u0015R*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lxi2/l;", "", "", "adults", "", "children", "", "pets", "<init>", "(ILjava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "setAdults", "(I)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "setPets", "(Z)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelerSelectorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<Integer> children;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public boolean pets;

    public TravelerSelectorData() {
        this(0, null, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    /* renamed from: b */
    public final List<Integer> m262159b() {
        return this.children;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getPets() {
        return this.pets;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerSelectorData)) {
            return false;
        }
        TravelerSelectorData travelerSelectorData = (TravelerSelectorData) other;
        return this.adults == travelerSelectorData.adults && Intrinsics.m123810e(this.children, travelerSelectorData.children) && this.pets == travelerSelectorData.pets;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.adults) * 31;
        List<Integer> list = this.children;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.pets);
    }

    @NotNull
    public String toString() {
        return "TravelerSelectorData(adults=" + this.adults + ", children=" + this.children + ", pets=" + this.pets + ")";
    }

    public TravelerSelectorData(int i14, List<Integer> list, boolean z14) {
        this.adults = i14;
        this.children = list;
        this.pets = z14;
    }

    public /* synthetic */ TravelerSelectorData(int i14, List list, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? null : list, (i15 & 4) != 0 ? false : z14);
    }
}
