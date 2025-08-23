package p485oo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BreakpointConfig.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0013\u0010\r¨\u0006\u001b"}, m122960d2 = {"Loo/a;", "Lma/m0;", "", "lg", "md", "sm", "xl", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BreakpointConfig implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int lg;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int md;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int sm;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int xl;

    public BreakpointConfig(int i14, int i15, int i16, int i17) {
        this.lg = i14;
        this.md = i15;
        this.sm = i16;
        this.xl = i17;
    }

    /* renamed from: a, reason: from getter */
    public final int getLg() {
        return this.lg;
    }

    /* renamed from: b, reason: from getter */
    public final int getMd() {
        return this.md;
    }

    /* renamed from: c, reason: from getter */
    public final int getSm() {
        return this.sm;
    }

    /* renamed from: d, reason: from getter */
    public final int getXl() {
        return this.xl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakpointConfig)) {
            return false;
        }
        BreakpointConfig breakpointConfig = (BreakpointConfig) other;
        return this.lg == breakpointConfig.lg && this.md == breakpointConfig.md && this.sm == breakpointConfig.sm && this.xl == breakpointConfig.xl;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.lg) * 31) + Integer.hashCode(this.md)) * 31) + Integer.hashCode(this.sm)) * 31) + Integer.hashCode(this.xl);
    }

    @NotNull
    public String toString() {
        return "BreakpointConfig(lg=" + this.lg + ", md=" + this.md + ", sm=" + this.sm + ", xl=" + this.xl + ")";
    }
}
