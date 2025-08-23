package z62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import us.HomeOverlayButton;

/* compiled from: VerticalPagerIndicators.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lz62/b;", "", "Lus/a0;", "prevButton", "nextButton", "<init>", "(Lus/a0;Lus/a0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lus/a0;", "b", "()Lus/a0;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z62.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class VerticalPagerIndicators {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final HomeOverlayButton prevButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final HomeOverlayButton nextButton;

    public VerticalPagerIndicators(HomeOverlayButton homeOverlayButton, HomeOverlayButton homeOverlayButton2) {
        this.prevButton = homeOverlayButton;
        this.nextButton = homeOverlayButton2;
    }

    /* renamed from: a, reason: from getter */
    public final HomeOverlayButton getNextButton() {
        return this.nextButton;
    }

    /* renamed from: b, reason: from getter */
    public final HomeOverlayButton getPrevButton() {
        return this.prevButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalPagerIndicators)) {
            return false;
        }
        VerticalPagerIndicators verticalPagerIndicators = (VerticalPagerIndicators) other;
        return Intrinsics.m123810e(this.prevButton, verticalPagerIndicators.prevButton) && Intrinsics.m123810e(this.nextButton, verticalPagerIndicators.nextButton);
    }

    public int hashCode() {
        HomeOverlayButton homeOverlayButton = this.prevButton;
        int iHashCode = (homeOverlayButton == null ? 0 : homeOverlayButton.hashCode()) * 31;
        HomeOverlayButton homeOverlayButton2 = this.nextButton;
        return iHashCode + (homeOverlayButton2 != null ? homeOverlayButton2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VerticalPagerIndicators(prevButton=" + this.prevButton + ", nextButton=" + this.nextButton + ")";
    }
}
