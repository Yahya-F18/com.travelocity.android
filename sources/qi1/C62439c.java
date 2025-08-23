package qi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import r72.InterfaceC63813b;
import ri1.LXReviewsListData;
import sk.ActivityReviewsCommentQuery;

/* compiled from: LXReviewsListMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lqi1/c;", "Lr72/b;", "Lsk/h$d;", "Lri1/b;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/h$d;)Lri1/b;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qi1.c */
/* loaded from: classes18.dex */
public final class C62439c implements InterfaceC63813b<ActivityReviewsCommentQuery.Data, LXReviewsListData> {
    /* renamed from: b */
    public final LXReviewsListData m194508b(ActivityReviewsCommentQuery.Data dVar) {
        ActivityReviewsCommentQuery.ReviewsComponent eVarM215462a = dVar.getActivityReviews().getReviewsComponent();
        return new LXReviewsListData(C62437a.m194504c(eVarM215462a != null ? eVarM215462a.m215467a() : null));
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LXReviewsListData mo28671a(ActivityReviewsCommentQuery.Data remote) {
        if (remote != null) {
            return m194508b(remote);
        }
        return null;
    }
}
