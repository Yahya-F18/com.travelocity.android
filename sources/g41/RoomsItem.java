package g41;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomsItem.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0012B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lg41/e;", "", "", "typeCode", "", "Lg41/d;", "ratePlans", "<init>", "(Ljava/lang/String;[Lg41/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getTypeCode", "setTypeCode", "(Ljava/lang/String;)V", "b", "[Lg41/d;", "getRatePlans", "()[Lg41/d;", "setRatePlans", "([Lg41/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g41.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class RoomsItem {

    /* renamed from: d */
    public static final int f107079d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("type_code")
    public String typeCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("rate_plans")
    public RatePlansItem[] ratePlans;

    /* JADX WARN: Multi-variable type inference failed */
    public RoomsItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomsItem)) {
            return false;
        }
        RoomsItem roomsItem = (RoomsItem) other;
        return Intrinsics.m123810e(this.typeCode, roomsItem.typeCode) && Intrinsics.m123810e(this.ratePlans, roomsItem.ratePlans);
    }

    public int hashCode() {
        String str = this.typeCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        RatePlansItem[] ratePlansItemArr = this.ratePlans;
        return iHashCode + (ratePlansItemArr != null ? Arrays.hashCode(ratePlansItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "RoomsItem(typeCode=" + this.typeCode + ", ratePlans=" + Arrays.toString(this.ratePlans) + ")";
    }

    public RoomsItem(String str, RatePlansItem[] ratePlansItemArr) {
        this.typeCode = str;
        this.ratePlans = ratePlansItemArr;
    }

    public /* synthetic */ RoomsItem(String str, RatePlansItem[] ratePlansItemArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : ratePlansItemArr);
    }
}
