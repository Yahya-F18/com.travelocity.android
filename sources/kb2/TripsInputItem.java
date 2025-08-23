package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.AbstractC86999s;

/* compiled from: TripsInputItem.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000e¨\u0006 "}, m122960d2 = {"Lkb2/e1;", "T", "", "", "id", "", "Lza2/s;", "validations", "Ln0/i1;", "value", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/util/List;Ln0/i1;Ln0/i1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "()Ln0/i1;", "stringValue", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.e1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsInputItem<T> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<AbstractC86999s> validations;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<T> value;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final InterfaceC53449i1<String> errorMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsInputItem(@NotNull String id4, List<? extends AbstractC86999s> list, @NotNull InterfaceC53449i1<T> value, InterfaceC53449i1<String> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        this.id = id4;
        this.validations = list;
        this.value = value;
        this.errorMessage = interfaceC53449i1;
    }

    /* renamed from: a */
    public final InterfaceC53449i1<String> m116631a() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: c */
    public final String m116633c() {
        return String.valueOf(this.value.getValue());
    }

    /* renamed from: d */
    public final List<AbstractC86999s> m116634d() {
        return this.validations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsInputItem)) {
            return false;
        }
        TripsInputItem tripsInputItem = (TripsInputItem) other;
        return Intrinsics.m123810e(this.id, tripsInputItem.id) && Intrinsics.m123810e(this.validations, tripsInputItem.validations) && Intrinsics.m123810e(this.value, tripsInputItem.value) && Intrinsics.m123810e(this.errorMessage, tripsInputItem.errorMessage);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        List<AbstractC86999s> list = this.validations;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.value.hashCode()) * 31;
        InterfaceC53449i1<String> interfaceC53449i1 = this.errorMessage;
        return iHashCode2 + (interfaceC53449i1 != null ? interfaceC53449i1.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsInputItem(id=" + this.id + ", validations=" + this.validations + ", value=" + this.value + ", errorMessage=" + this.errorMessage + ")";
    }
}
