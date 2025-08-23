package yh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AvailabilityParserTypes.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, m122960d2 = {"Lyh2/f;", "", "", "daysSinceCheckIn", "", "isAfterCheckIn", "minStayMet", "maxStayWindowExceeded", "<init>", "(IZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PhoneLaunchActivity.TAG, "(I)V", "b", "Z", "d", "()Z", "e", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AvailabilityParserTimeProgression {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int daysSinceCheckIn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isAfterCheckIn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public boolean minStayMet;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public boolean maxStayWindowExceeded;

    public AvailabilityParserTimeProgression() {
        this(0, false, false, false, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getDaysSinceCheckIn() {
        return this.daysSinceCheckIn;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getMaxStayWindowExceeded() {
        return this.maxStayWindowExceeded;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getMinStayMet() {
        return this.minStayMet;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsAfterCheckIn() {
        return this.isAfterCheckIn;
    }

    /* renamed from: e */
    public final void m268472e(boolean z14) {
        this.isAfterCheckIn = z14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityParserTimeProgression)) {
            return false;
        }
        AvailabilityParserTimeProgression availabilityParserTimeProgression = (AvailabilityParserTimeProgression) other;
        return this.daysSinceCheckIn == availabilityParserTimeProgression.daysSinceCheckIn && this.isAfterCheckIn == availabilityParserTimeProgression.isAfterCheckIn && this.minStayMet == availabilityParserTimeProgression.minStayMet && this.maxStayWindowExceeded == availabilityParserTimeProgression.maxStayWindowExceeded;
    }

    /* renamed from: f */
    public final void m268473f(int i14) {
        this.daysSinceCheckIn = i14;
    }

    /* renamed from: g */
    public final void m268474g(boolean z14) {
        this.maxStayWindowExceeded = z14;
    }

    /* renamed from: h */
    public final void m268475h(boolean z14) {
        this.minStayMet = z14;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.daysSinceCheckIn) * 31) + Boolean.hashCode(this.isAfterCheckIn)) * 31) + Boolean.hashCode(this.minStayMet)) * 31) + Boolean.hashCode(this.maxStayWindowExceeded);
    }

    @NotNull
    public String toString() {
        return "AvailabilityParserTimeProgression(daysSinceCheckIn=" + this.daysSinceCheckIn + ", isAfterCheckIn=" + this.isAfterCheckIn + ", minStayMet=" + this.minStayMet + ", maxStayWindowExceeded=" + this.maxStayWindowExceeded + ")";
    }

    public AvailabilityParserTimeProgression(int i14, boolean z14, boolean z15, boolean z16) {
        this.daysSinceCheckIn = i14;
        this.isAfterCheckIn = z14;
        this.minStayMet = z15;
        this.maxStayWindowExceeded = z16;
    }

    public /* synthetic */ AvailabilityParserTimeProgression(int i14, boolean z14, boolean z15, boolean z16, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? -1 : i14, (i15 & 2) != 0 ? false : z14, (i15 & 4) != 0 ? false : z15, (i15 & 8) != 0 ? false : z16);
    }
}
