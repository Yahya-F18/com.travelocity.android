package gp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebounceInfo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lgp2/a;", "", "", "isFirstCall", "isDebounceOn", "", "debounceValue", "<init>", "(ZZJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZJ)Lgp2/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DebounceInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isFirstCall;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isDebounceOn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long debounceValue;

    public DebounceInfo() {
        this(false, false, 0L, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ DebounceInfo m91102b(DebounceInfo debounceInfo, boolean z14, boolean z15, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = debounceInfo.isFirstCall;
        }
        if ((i14 & 2) != 0) {
            z15 = debounceInfo.isDebounceOn;
        }
        if ((i14 & 4) != 0) {
            j14 = debounceInfo.debounceValue;
        }
        return debounceInfo.m91103a(z14, z15, j14);
    }

    @NotNull
    /* renamed from: a */
    public final DebounceInfo m91103a(boolean isFirstCall, boolean isDebounceOn, long debounceValue) {
        return new DebounceInfo(isFirstCall, isDebounceOn, debounceValue);
    }

    /* renamed from: c, reason: from getter */
    public final long getDebounceValue() {
        return this.debounceValue;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsDebounceOn() {
        return this.isDebounceOn;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsFirstCall() {
        return this.isFirstCall;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebounceInfo)) {
            return false;
        }
        DebounceInfo debounceInfo = (DebounceInfo) other;
        return this.isFirstCall == debounceInfo.isFirstCall && this.isDebounceOn == debounceInfo.isDebounceOn && this.debounceValue == debounceInfo.debounceValue;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isFirstCall) * 31) + Boolean.hashCode(this.isDebounceOn)) * 31) + Long.hashCode(this.debounceValue);
    }

    @NotNull
    public String toString() {
        return "DebounceInfo(isFirstCall=" + this.isFirstCall + ", isDebounceOn=" + this.isDebounceOn + ", debounceValue=" + this.debounceValue + ")";
    }

    public DebounceInfo(boolean z14, boolean z15, long j14) {
        this.isFirstCall = z14;
        this.isDebounceOn = z15;
        this.debounceValue = j14;
    }

    public /* synthetic */ DebounceInfo(boolean z14, boolean z15, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? 0L : j14);
    }
}
