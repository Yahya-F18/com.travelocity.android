package h02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightOriginAndDestination.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lh02/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lh02/n$a;", "Lh02/n$b;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h02.n */
/* loaded from: classes19.dex */
public interface InterfaceC31153n {

    /* compiled from: FlightOriginAndDestination.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lh02/n$a;", "Lh02/n;", "", "separatorChar", "<init>", "(C)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "C", "()C", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h02.n$a, reason: from toString */
    public static final /* data */ class SeparatorChar implements InterfaceC31153n {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final char separatorChar;

        public SeparatorChar(char c14) {
            this.separatorChar = c14;
        }

        /* renamed from: a, reason: from getter */
        public final char getSeparatorChar() {
            return this.separatorChar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SeparatorChar) && this.separatorChar == ((SeparatorChar) other).separatorChar;
        }

        public int hashCode() {
            return Character.hashCode(this.separatorChar);
        }

        @NotNull
        public String toString() {
            return "SeparatorChar(separatorChar=" + this.separatorChar + ")";
        }
    }

    /* compiled from: FlightOriginAndDestination.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m122960d2 = {"Lh02/n$b;", "Lh02/n;", "", "separatorResId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h02.n$b, reason: from toString */
    public static final /* data */ class SeparatorResId implements InterfaceC31153n {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int separatorResId;

        public SeparatorResId(int i14) {
            this.separatorResId = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getSeparatorResId() {
            return this.separatorResId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SeparatorResId) && this.separatorResId == ((SeparatorResId) other).separatorResId;
        }

        public int hashCode() {
            return Integer.hashCode(this.separatorResId);
        }

        @NotNull
        public String toString() {
            return "SeparatorResId(separatorResId=" + this.separatorResId + ")";
        }
    }
}
