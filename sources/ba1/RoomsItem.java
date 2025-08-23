package ba1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomsItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, m122960d2 = {"Lba1/e;", "", "", "Lba1/d;", "ratePlans", "<init>", "([Lba1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lba1/d;", "getRatePlans", "()[Lba1/d;", "setRatePlans", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ba1.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class RoomsItem {

    /* renamed from: c */
    public static final int f32599c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("rate_plans")
    public RatePlansItem[] ratePlans;

    /* JADX WARN: Multi-variable type inference failed */
    public RoomsItem() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RoomsItem) && Intrinsics.m123810e(this.ratePlans, ((RoomsItem) other).ratePlans);
    }

    public int hashCode() {
        RatePlansItem[] ratePlansItemArr = this.ratePlans;
        if (ratePlansItemArr == null) {
            return 0;
        }
        return Arrays.hashCode(ratePlansItemArr);
    }

    @NotNull
    public String toString() {
        return "RoomsItem(ratePlans=" + Arrays.toString(this.ratePlans) + ")";
    }

    public RoomsItem(RatePlansItem[] ratePlansItemArr) {
        this.ratePlans = ratePlansItemArr;
    }

    public /* synthetic */ RoomsItem(RatePlansItem[] ratePlansItemArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : ratePlansItemArr);
    }
}
