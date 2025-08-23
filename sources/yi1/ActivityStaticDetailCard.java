package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lyi1/e;", "", "", "Lyi1/q;", "content", "Lge/g4;", "heading", "<init>", "(Ljava/util/List;Lge/g4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lge/g4;", "()Lge/g4;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityStaticDetailCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<StaticDetailsContent> content;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsHeading heading;

    public ActivityStaticDetailCard(@NotNull List<StaticDetailsContent> content, @NotNull EgdsHeading heading) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(heading, "heading");
        this.content = content;
        this.heading = heading;
    }

    @NotNull
    /* renamed from: a */
    public final List<StaticDetailsContent> m268659a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityStaticDetailCard)) {
            return false;
        }
        ActivityStaticDetailCard activityStaticDetailCard = (ActivityStaticDetailCard) other;
        return Intrinsics.m123810e(this.content, activityStaticDetailCard.content) && Intrinsics.m123810e(this.heading, activityStaticDetailCard.heading);
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.heading.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityStaticDetailCard(content=" + this.content + ", heading=" + this.heading + ")";
    }
}
