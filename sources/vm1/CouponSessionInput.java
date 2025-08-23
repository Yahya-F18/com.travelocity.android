package vm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.CheckoutSessionInfoInput;
import md0.CouponIdentifierInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponSessionInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lvm1/a;", "", "", "Lmd0/y50;", "couponIdentifierInputList", "Lmd0/l00;", "sessionInfoInput", "<init>", "(Ljava/util/List;Lmd0/l00;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmd0/l00;", "()Lmd0/l00;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vm1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CouponSessionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CouponIdentifierInput> couponIdentifierInputList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckoutSessionInfoInput sessionInfoInput;

    public CouponSessionInput(@NotNull List<CouponIdentifierInput> couponIdentifierInputList, @NotNull CheckoutSessionInfoInput sessionInfoInput) {
        Intrinsics.checkNotNullParameter(couponIdentifierInputList, "couponIdentifierInputList");
        Intrinsics.checkNotNullParameter(sessionInfoInput, "sessionInfoInput");
        this.couponIdentifierInputList = couponIdentifierInputList;
        this.sessionInfoInput = sessionInfoInput;
    }

    @NotNull
    /* renamed from: a */
    public final List<CouponIdentifierInput> m245229a() {
        return this.couponIdentifierInputList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CheckoutSessionInfoInput getSessionInfoInput() {
        return this.sessionInfoInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponSessionInput)) {
            return false;
        }
        CouponSessionInput couponSessionInput = (CouponSessionInput) other;
        return Intrinsics.m123810e(this.couponIdentifierInputList, couponSessionInput.couponIdentifierInputList) && Intrinsics.m123810e(this.sessionInfoInput, couponSessionInput.sessionInfoInput);
    }

    public int hashCode() {
        return (this.couponIdentifierInputList.hashCode() * 31) + this.sessionInfoInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "CouponSessionInput(couponIdentifierInputList=" + this.couponIdentifierInputList + ", sessionInfoInput=" + this.sessionInfoInput + ")";
    }
}
