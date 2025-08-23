package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardTextContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lyi1/b;", "", "", "Luk/x$c;", "items", "Lge/g4;", "heading", "Luk/x$a;", "expando", "<init>", "(Ljava/util/List;Lge/g4;Luk/x$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lge/g4;", "()Lge/g4;", "Luk/x$a;", "()Luk/x$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityCardText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ActivityCardTextContentFragment.Item> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityCardTextContentFragment.Expando expando;

    public ActivityCardText(@NotNull List<ActivityCardTextContentFragment.Item> items, EgdsHeading egdsHeading, ActivityCardTextContentFragment.Expando aVar) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.heading = egdsHeading;
        this.expando = aVar;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityCardTextContentFragment.Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c */
    public final List<ActivityCardTextContentFragment.Item> m268653c() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityCardText)) {
            return false;
        }
        ActivityCardText activityCardText = (ActivityCardText) other;
        return Intrinsics.m123810e(this.items, activityCardText.items) && Intrinsics.m123810e(this.heading, activityCardText.heading) && Intrinsics.m123810e(this.expando, activityCardText.expando);
    }

    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        EgdsHeading egdsHeading = this.heading;
        int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
        ActivityCardTextContentFragment.Expando aVar = this.expando;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityCardText(items=" + this.items + ", heading=" + this.heading + ", expando=" + this.expando + ")";
    }
}
