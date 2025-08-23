package li1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.jc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOverviewDataHelper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lli1/e;", "", "", "activityId", "Lkotlin/Function0;", "", "onReviewsClick", "Lmd0/jc3;", "shoppingPath", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lmd0/jc3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkotlin/jvm/functions/Function0;", "getOnReviewsClick", "()Lkotlin/jvm/functions/Function0;", "Lmd0/jc3;", "d", "()Lmd0/jc3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXOverviewDataHelper {

    /* renamed from: d */
    public static final int f176629d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onReviewsClick;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final jc3 shoppingPath;

    public LXOverviewDataHelper(String str, @NotNull Function0<Unit> onReviewsClick, jc3 jc3Var) {
        Intrinsics.checkNotNullParameter(onReviewsClick, "onReviewsClick");
        this.activityId = str;
        this.onReviewsClick = onReviewsClick;
        this.shoppingPath = jc3Var;
    }

    /* renamed from: b */
    public static final Unit m138440b() {
        return Unit.f159932a;
    }

    /* renamed from: c, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: d, reason: from getter */
    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXOverviewDataHelper)) {
            return false;
        }
        LXOverviewDataHelper lXOverviewDataHelper = (LXOverviewDataHelper) other;
        return Intrinsics.m123810e(this.activityId, lXOverviewDataHelper.activityId) && Intrinsics.m123810e(this.onReviewsClick, lXOverviewDataHelper.onReviewsClick) && this.shoppingPath == lXOverviewDataHelper.shoppingPath;
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.onReviewsClick.hashCode()) * 31;
        jc3 jc3Var = this.shoppingPath;
        return iHashCode + (jc3Var != null ? jc3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXOverviewDataHelper(activityId=" + this.activityId + ", onReviewsClick=" + this.onReviewsClick + ", shoppingPath=" + this.shoppingPath + ")";
    }

    public /* synthetic */ LXOverviewDataHelper(String str, Function0 function0, jc3 jc3Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? new Function0() { // from class: li1.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXOverviewDataHelper.m138440b();
            }
        } : function0, (i14 & 4) != 0 ? null : jc3Var);
    }
}
