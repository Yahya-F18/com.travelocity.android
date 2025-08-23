package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardTextListContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lyi1/n;", "", "Luk/c0;", "activityCardTextListContentFragment", "<init>", "(Luk/c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luk/c0;", "()Luk/c0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.n, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class MenuLocation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityCardTextListContentFragment activityCardTextListContentFragment;

    public MenuLocation(@NotNull ActivityCardTextListContentFragment activityCardTextListContentFragment) {
        Intrinsics.checkNotNullParameter(activityCardTextListContentFragment, "activityCardTextListContentFragment");
        this.activityCardTextListContentFragment = activityCardTextListContentFragment;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ActivityCardTextListContentFragment getActivityCardTextListContentFragment() {
        return this.activityCardTextListContentFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MenuLocation) && Intrinsics.m123810e(this.activityCardTextListContentFragment, ((MenuLocation) other).activityCardTextListContentFragment);
    }

    public int hashCode() {
        return this.activityCardTextListContentFragment.hashCode();
    }

    @NotNull
    public String toString() {
        return "MenuLocation(activityCardTextListContentFragment=" + this.activityCardTextListContentFragment + ")";
    }
}
