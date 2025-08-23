package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lyi1/d;", "", "Lyi1/h;", "hopOffContentFragment", "Lyi1/p;", "standardContentFragment", "Lyi1/o;", "multiDayContentFragment", "<init>", "(Lyi1/h;Lyi1/p;Lyi1/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyi1/h;", "()Lyi1/h;", "b", "Lyi1/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyi1/p;", "Lyi1/o;", "()Lyi1/o;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityItenaryCardContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final HopOffContent hopOffContentFragment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final StandardContent standardContentFragment;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MultiDayContent multiDayContentFragment;

    public ActivityItenaryCardContent(HopOffContent hopOffContent, StandardContent standardContent, MultiDayContent multiDayContent) {
        this.hopOffContentFragment = hopOffContent;
        this.standardContentFragment = standardContent;
        this.multiDayContentFragment = multiDayContent;
    }

    /* renamed from: a, reason: from getter */
    public final HopOffContent getHopOffContentFragment() {
        return this.hopOffContentFragment;
    }

    /* renamed from: b, reason: from getter */
    public final MultiDayContent getMultiDayContentFragment() {
        return this.multiDayContentFragment;
    }

    /* renamed from: c, reason: from getter */
    public final StandardContent getStandardContentFragment() {
        return this.standardContentFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityItenaryCardContent)) {
            return false;
        }
        ActivityItenaryCardContent activityItenaryCardContent = (ActivityItenaryCardContent) other;
        return Intrinsics.m123810e(this.hopOffContentFragment, activityItenaryCardContent.hopOffContentFragment) && Intrinsics.m123810e(this.standardContentFragment, activityItenaryCardContent.standardContentFragment) && Intrinsics.m123810e(this.multiDayContentFragment, activityItenaryCardContent.multiDayContentFragment);
    }

    public int hashCode() {
        HopOffContent hopOffContent = this.hopOffContentFragment;
        int iHashCode = (hopOffContent == null ? 0 : hopOffContent.hashCode()) * 31;
        StandardContent standardContent = this.standardContentFragment;
        int iHashCode2 = (iHashCode + (standardContent == null ? 0 : standardContent.hashCode())) * 31;
        MultiDayContent multiDayContent = this.multiDayContentFragment;
        return iHashCode2 + (multiDayContent != null ? multiDayContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityItenaryCardContent(hopOffContentFragment=" + this.hopOffContentFragment + ", standardContentFragment=" + this.standardContentFragment + ", multiDayContentFragment=" + this.multiDayContentFragment + ")";
    }
}
