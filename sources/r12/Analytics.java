package r12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesHowToPlayData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lr12/a;", "", "Lke/l;", "impression", "clickNext", "clickClose", "<init>", "(Lke/l;Lke/l;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/l;", "b", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Analytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics impression;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics clickNext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics clickClose;

    public Analytics(@NotNull ClientSideAnalytics impression, @NotNull ClientSideAnalytics clickNext, @NotNull ClientSideAnalytics clickClose) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(clickNext, "clickNext");
        Intrinsics.checkNotNullParameter(clickClose, "clickClose");
        this.impression = impression;
        this.clickNext = clickNext;
        this.clickClose = clickClose;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClickClose() {
        return this.clickClose;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClickNext() {
        return this.clickNext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getImpression() {
        return this.impression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Analytics)) {
            return false;
        }
        Analytics analytics = (Analytics) other;
        return Intrinsics.m123810e(this.impression, analytics.impression) && Intrinsics.m123810e(this.clickNext, analytics.clickNext) && Intrinsics.m123810e(this.clickClose, analytics.clickClose);
    }

    public int hashCode() {
        return (((this.impression.hashCode() * 31) + this.clickNext.hashCode()) * 31) + this.clickClose.hashCode();
    }

    @NotNull
    public String toString() {
        return "Analytics(impression=" + this.impression + ", clickNext=" + this.clickNext + ", clickClose=" + this.clickClose + ")";
    }
}
