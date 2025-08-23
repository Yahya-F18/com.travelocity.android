package nm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstant.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lnm1/c;", "", "Lnm1/d;", "eventName", "", "Lnm1/a;", "errors", "<init>", "(Lnm1/d;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnm1/d;", "b", "()Lnm1/d;", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nm1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CouponTrackingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC55431d eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<CouponFailedAttributes> errors;

    public CouponTrackingData(@NotNull EnumC55431d eventName, List<CouponFailedAttributes> list) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.errors = list;
    }

    /* renamed from: a */
    public final List<CouponFailedAttributes> m172630a() {
        return this.errors;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC55431d getEventName() {
        return this.eventName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponTrackingData)) {
            return false;
        }
        CouponTrackingData couponTrackingData = (CouponTrackingData) other;
        return this.eventName == couponTrackingData.eventName && Intrinsics.m123810e(this.errors, couponTrackingData.errors);
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        List<CouponFailedAttributes> list = this.errors;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "CouponTrackingData(eventName=" + this.eventName + ", errors=" + this.errors + ")";
    }

    public /* synthetic */ CouponTrackingData(EnumC55431d enumC55431d, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC55431d, (i14 & 2) != 0 ? null : list);
    }
}
