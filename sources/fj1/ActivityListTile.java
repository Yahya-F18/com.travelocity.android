package fj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchResult.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\r¨\u0006 "}, m122960d2 = {"Lfj1/d;", "", "Lfj1/e;", "activityMessageTile", "Lfj1/a;", "activityAssortedTile", "Lfj1/b;", "activityTile", "", "id", "<init>", "(Lfj1/e;Lfj1/a;Lfj1/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfj1/e;", "b", "()Lfj1/e;", "Lfj1/a;", "()Lfj1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfj1/b;", "()Lfj1/b;", "d", "Ljava/lang/String;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityListTile {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivityMessageCard activityMessageTile;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityAssortedCard activityAssortedTile;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityCard activityTile;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    public ActivityListTile(ActivityMessageCard activityMessageCard, ActivityAssortedCard activityAssortedCard, ActivityCard c27342b, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.activityMessageTile = activityMessageCard;
        this.activityAssortedTile = activityAssortedCard;
        this.activityTile = c27342b;
        this.id = id4;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityAssortedCard getActivityAssortedTile() {
        return this.activityAssortedTile;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityMessageCard getActivityMessageTile() {
        return this.activityMessageTile;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityCard getActivityTile() {
        return this.activityTile;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityListTile)) {
            return false;
        }
        ActivityListTile activityListTile = (ActivityListTile) other;
        return Intrinsics.m123810e(this.activityMessageTile, activityListTile.activityMessageTile) && Intrinsics.m123810e(this.activityAssortedTile, activityListTile.activityAssortedTile) && Intrinsics.m123810e(this.activityTile, activityListTile.activityTile) && Intrinsics.m123810e(this.id, activityListTile.id);
    }

    public int hashCode() {
        ActivityMessageCard activityMessageCard = this.activityMessageTile;
        int iHashCode = (activityMessageCard == null ? 0 : activityMessageCard.hashCode()) * 31;
        ActivityAssortedCard activityAssortedCard = this.activityAssortedTile;
        int iHashCode2 = (iHashCode + (activityAssortedCard == null ? 0 : activityAssortedCard.hashCode())) * 31;
        ActivityCard c27342b = this.activityTile;
        return ((iHashCode2 + (c27342b != null ? c27342b.hashCode() : 0)) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityListTile(activityMessageTile=" + this.activityMessageTile + ", activityAssortedTile=" + this.activityAssortedTile + ", activityTile=" + this.activityTile + ", id=" + this.id + ")";
    }

    public /* synthetic */ ActivityListTile(ActivityMessageCard activityMessageCard, ActivityAssortedCard activityAssortedCard, ActivityCard c27342b, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(activityMessageCard, activityAssortedCard, c27342b, (i14 & 8) != 0 ? UUID.randomUUID().toString() : str);
    }
}
