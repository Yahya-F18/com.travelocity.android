package aw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e60.TripsUIItemCardCommentActionCount;
import e60.TripsUIItemCardVoteActionCount;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemCommentsAndVotes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Law2/a;", "", "Le60/v1;", "commentActionCount", "Le60/z2;", "votesActionCount", "<init>", "(Le60/v1;Le60/z2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le60/v1;", "()Le60/v1;", "b", "Le60/z2;", "()Le60/z2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CommentsAndVote {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardCommentActionCount commentActionCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardVoteActionCount votesActionCount;

    public CommentsAndVote(TripsUIItemCardCommentActionCount tripsUIItemCardCommentActionCount, TripsUIItemCardVoteActionCount tripsUIItemCardVoteActionCount) {
        this.commentActionCount = tripsUIItemCardCommentActionCount;
        this.votesActionCount = tripsUIItemCardVoteActionCount;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIItemCardCommentActionCount getCommentActionCount() {
        return this.commentActionCount;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIItemCardVoteActionCount getVotesActionCount() {
        return this.votesActionCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentsAndVote)) {
            return false;
        }
        CommentsAndVote commentsAndVote = (CommentsAndVote) other;
        return Intrinsics.m123810e(this.commentActionCount, commentsAndVote.commentActionCount) && Intrinsics.m123810e(this.votesActionCount, commentsAndVote.votesActionCount);
    }

    public int hashCode() {
        TripsUIItemCardCommentActionCount tripsUIItemCardCommentActionCount = this.commentActionCount;
        int iHashCode = (tripsUIItemCardCommentActionCount == null ? 0 : tripsUIItemCardCommentActionCount.hashCode()) * 31;
        TripsUIItemCardVoteActionCount tripsUIItemCardVoteActionCount = this.votesActionCount;
        return iHashCode + (tripsUIItemCardVoteActionCount != null ? tripsUIItemCardVoteActionCount.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentsAndVote(commentActionCount=" + this.commentActionCount + ", votesActionCount=" + this.votesActionCount + ")";
    }

    public /* synthetic */ CommentsAndVote(TripsUIItemCardCommentActionCount tripsUIItemCardCommentActionCount, TripsUIItemCardVoteActionCount tripsUIItemCardVoteActionCount, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(tripsUIItemCardCommentActionCount, (i14 & 2) != 0 ? null : tripsUIItemCardVoteActionCount);
    }
}
