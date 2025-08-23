package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationSizedHeading.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lre/im;", "Lma/m0;", "", "sizedHeadingText", "Lmd0/m70;", "sizedHeadingSize", "<init>", "(Ljava/lang/String;Lmd0/m70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lmd0/m70;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/m70;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.im, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationSizedHeading implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sizedHeadingText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final md0.m70 sizedHeadingSize;

    public CreditCardApplicationSizedHeading(@NotNull String sizedHeadingText, @NotNull md0.m70 sizedHeadingSize) {
        Intrinsics.checkNotNullParameter(sizedHeadingText, "sizedHeadingText");
        Intrinsics.checkNotNullParameter(sizedHeadingSize, "sizedHeadingSize");
        this.sizedHeadingText = sizedHeadingText;
        this.sizedHeadingSize = sizedHeadingSize;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final md0.m70 getSizedHeadingSize() {
        return this.sizedHeadingSize;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSizedHeadingText() {
        return this.sizedHeadingText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationSizedHeading)) {
            return false;
        }
        CreditCardApplicationSizedHeading creditCardApplicationSizedHeading = (CreditCardApplicationSizedHeading) other;
        return Intrinsics.m123810e(this.sizedHeadingText, creditCardApplicationSizedHeading.sizedHeadingText) && this.sizedHeadingSize == creditCardApplicationSizedHeading.sizedHeadingSize;
    }

    public int hashCode() {
        return (this.sizedHeadingText.hashCode() * 31) + this.sizedHeadingSize.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationSizedHeading(sizedHeadingText=" + this.sizedHeadingText + ", sizedHeadingSize=" + this.sizedHeadingSize + ")";
    }
}
