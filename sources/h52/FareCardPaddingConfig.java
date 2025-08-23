package h52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailsAndFaresContent.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Lh52/d;", "", "", "fareHeadingBottomPadding", "fareDetailsBottomPadding", "footNoteTopPadding", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FareCardPaddingConfig {

    /* renamed from: d */
    public static final int f117529d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int fareHeadingBottomPadding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int fareDetailsBottomPadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int footNoteTopPadding;

    public FareCardPaddingConfig(int i14, int i15, int i16) {
        this.fareHeadingBottomPadding = i14;
        this.fareDetailsBottomPadding = i15;
        this.footNoteTopPadding = i16;
    }

    /* renamed from: a, reason: from getter */
    public final int getFareDetailsBottomPadding() {
        return this.fareDetailsBottomPadding;
    }

    /* renamed from: b, reason: from getter */
    public final int getFareHeadingBottomPadding() {
        return this.fareHeadingBottomPadding;
    }

    /* renamed from: c, reason: from getter */
    public final int getFootNoteTopPadding() {
        return this.footNoteTopPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareCardPaddingConfig)) {
            return false;
        }
        FareCardPaddingConfig fareCardPaddingConfig = (FareCardPaddingConfig) other;
        return this.fareHeadingBottomPadding == fareCardPaddingConfig.fareHeadingBottomPadding && this.fareDetailsBottomPadding == fareCardPaddingConfig.fareDetailsBottomPadding && this.footNoteTopPadding == fareCardPaddingConfig.footNoteTopPadding;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.fareHeadingBottomPadding) * 31) + Integer.hashCode(this.fareDetailsBottomPadding)) * 31) + Integer.hashCode(this.footNoteTopPadding);
    }

    @NotNull
    public String toString() {
        return "FareCardPaddingConfig(fareHeadingBottomPadding=" + this.fareHeadingBottomPadding + ", fareDetailsBottomPadding=" + this.fareDetailsBottomPadding + ", footNoteTopPadding=" + this.footNoteTopPadding + ")";
    }
}
