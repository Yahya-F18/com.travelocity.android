package bc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingStatusBarUiState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lbc2/d;", "", "", "isBarTransparent", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Lbc2/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bc2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingStatusBarUiState {

    /* renamed from: b */
    public static final int f33155b = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isBarTransparent;

    public LodgingStatusBarUiState() {
        this(false, 1, null);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingStatusBarUiState m27718a(boolean isBarTransparent) {
        return new LodgingStatusBarUiState(isBarTransparent);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsBarTransparent() {
        return this.isBarTransparent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LodgingStatusBarUiState) && this.isBarTransparent == ((LodgingStatusBarUiState) other).isBarTransparent;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBarTransparent);
    }

    @NotNull
    public String toString() {
        return "LodgingStatusBarUiState(isBarTransparent=" + this.isBarTransparent + ")";
    }

    public LodgingStatusBarUiState(boolean z14) {
        this.isBarTransparent = z14;
    }

    public /* synthetic */ LodgingStatusBarUiState(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14);
    }
}
