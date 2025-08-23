package ld2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomSheetStateM2.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lld2/c;", "", "", "stateCarouselVisible", "stateContentExpanded", "stateCompareBtnVisible", "stateCompareBtnEnabled", "<init>", "(ZZZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZZ)Lld2/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", PhoneLaunchActivity.TAG, "e", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ld2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BottomSheetStateM2 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean stateCarouselVisible;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean stateContentExpanded;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean stateCompareBtnVisible;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean stateCompareBtnEnabled;

    public BottomSheetStateM2() {
        this(false, false, false, false, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ BottomSheetStateM2 m137053b(BottomSheetStateM2 bottomSheetStateM2, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = bottomSheetStateM2.stateCarouselVisible;
        }
        if ((i14 & 2) != 0) {
            z15 = bottomSheetStateM2.stateContentExpanded;
        }
        if ((i14 & 4) != 0) {
            z16 = bottomSheetStateM2.stateCompareBtnVisible;
        }
        if ((i14 & 8) != 0) {
            z17 = bottomSheetStateM2.stateCompareBtnEnabled;
        }
        return bottomSheetStateM2.m137054a(z14, z15, z16, z17);
    }

    @NotNull
    /* renamed from: a */
    public final BottomSheetStateM2 m137054a(boolean stateCarouselVisible, boolean stateContentExpanded, boolean stateCompareBtnVisible, boolean stateCompareBtnEnabled) {
        return new BottomSheetStateM2(stateCarouselVisible, stateContentExpanded, stateCompareBtnVisible, stateCompareBtnEnabled);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getStateCarouselVisible() {
        return this.stateCarouselVisible;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getStateCompareBtnEnabled() {
        return this.stateCompareBtnEnabled;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getStateCompareBtnVisible() {
        return this.stateCompareBtnVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheetStateM2)) {
            return false;
        }
        BottomSheetStateM2 bottomSheetStateM2 = (BottomSheetStateM2) other;
        return this.stateCarouselVisible == bottomSheetStateM2.stateCarouselVisible && this.stateContentExpanded == bottomSheetStateM2.stateContentExpanded && this.stateCompareBtnVisible == bottomSheetStateM2.stateCompareBtnVisible && this.stateCompareBtnEnabled == bottomSheetStateM2.stateCompareBtnEnabled;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getStateContentExpanded() {
        return this.stateContentExpanded;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.stateCarouselVisible) * 31) + Boolean.hashCode(this.stateContentExpanded)) * 31) + Boolean.hashCode(this.stateCompareBtnVisible)) * 31) + Boolean.hashCode(this.stateCompareBtnEnabled);
    }

    @NotNull
    public String toString() {
        return "BottomSheetStateM2(stateCarouselVisible=" + this.stateCarouselVisible + ", stateContentExpanded=" + this.stateContentExpanded + ", stateCompareBtnVisible=" + this.stateCompareBtnVisible + ", stateCompareBtnEnabled=" + this.stateCompareBtnEnabled + ")";
    }

    public BottomSheetStateM2(boolean z14, boolean z15, boolean z16, boolean z17) {
        this.stateCarouselVisible = z14;
        this.stateContentExpanded = z15;
        this.stateCompareBtnVisible = z16;
        this.stateCompareBtnEnabled = z17;
    }

    public /* synthetic */ BottomSheetStateM2(boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? true : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17);
    }
}
