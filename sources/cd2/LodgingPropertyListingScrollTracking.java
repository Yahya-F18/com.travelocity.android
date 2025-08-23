package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingScrollTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcd2/u0;", "", "", "hasUserScrolled", "", "resultsShown", "resultsViewed", "resultClicked", "<init>", "(ZIILjava/lang/Integer;)V", "", "d", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZIILjava/lang/Integer;)Lcd2/u0;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "setHasUserScrolled", "(Z)V", "b", "I", "getResultsShown", "setResultsShown", "(I)V", "getResultsViewed", "setResultsViewed", "Ljava/lang/Integer;", "getResultClicked", "()Ljava/lang/Integer;", "e", "(Ljava/lang/Integer;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.u0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPropertyListingScrollTracking {

    /* renamed from: e */
    public static final int f40871e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean hasUserScrolled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int resultsShown;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int resultsViewed;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public Integer resultClicked;

    public LodgingPropertyListingScrollTracking() {
        this(false, 0, 0, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingPropertyListingScrollTracking m32796b(LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking, boolean z14, int i14, int i15, Integer num, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z14 = lodgingPropertyListingScrollTracking.hasUserScrolled;
        }
        if ((i16 & 2) != 0) {
            i14 = lodgingPropertyListingScrollTracking.resultsShown;
        }
        if ((i16 & 4) != 0) {
            i15 = lodgingPropertyListingScrollTracking.resultsViewed;
        }
        if ((i16 & 8) != 0) {
            num = lodgingPropertyListingScrollTracking.resultClicked;
        }
        return lodgingPropertyListingScrollTracking.m32797a(z14, i14, i15, num);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingPropertyListingScrollTracking m32797a(boolean hasUserScrolled, int resultsShown, int resultsViewed, Integer resultClicked) {
        return new LodgingPropertyListingScrollTracking(hasUserScrolled, resultsShown, resultsViewed, resultClicked);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHasUserScrolled() {
        return this.hasUserScrolled;
    }

    /* renamed from: d */
    public final void m32799d() {
        this.hasUserScrolled = false;
    }

    /* renamed from: e */
    public final void m32800e(Integer num) {
        this.resultClicked = num;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPropertyListingScrollTracking)) {
            return false;
        }
        LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking = (LodgingPropertyListingScrollTracking) other;
        return this.hasUserScrolled == lodgingPropertyListingScrollTracking.hasUserScrolled && this.resultsShown == lodgingPropertyListingScrollTracking.resultsShown && this.resultsViewed == lodgingPropertyListingScrollTracking.resultsViewed && Intrinsics.m123810e(this.resultClicked, lodgingPropertyListingScrollTracking.resultClicked);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.hasUserScrolled) * 31) + Integer.hashCode(this.resultsShown)) * 31) + Integer.hashCode(this.resultsViewed)) * 31;
        Integer num = this.resultClicked;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "LodgingPropertyListingScrollTracking(hasUserScrolled=" + this.hasUserScrolled + ", resultsShown=" + this.resultsShown + ", resultsViewed=" + this.resultsViewed + ", resultClicked=" + this.resultClicked + ")";
    }

    public LodgingPropertyListingScrollTracking(boolean z14, int i14, int i15, Integer num) {
        this.hasUserScrolled = z14;
        this.resultsShown = i14;
        this.resultsViewed = i15;
        this.resultClicked = num;
    }

    public /* synthetic */ LodgingPropertyListingScrollTracking(boolean z14, int i14, int i15, Integer num, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? false : z14, (i16 & 2) != 0 ? 0 : i14, (i16 & 4) != 0 ? 0 : i15, (i16 & 8) != 0 ? null : num);
    }
}
