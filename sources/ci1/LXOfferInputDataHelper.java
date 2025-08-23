package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.EnumC47699f1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferInputDataHelper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001a\u0010#R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b!\u0010\u001d¨\u0006$"}, m122960d2 = {"Lci1/i;", "", "", "activityId", "", "Lmd0/f1;", "detailsViewOptions", "Lmd0/jc3;", "shoppingPath", "Lmd0/d1;", "dateRangeInput", "Lmd0/d3;", "selectedOffers", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmd0/jc3;Lmd0/d1;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lmd0/jc3;", "e", "()Lmd0/jc3;", "d", "Lmd0/d1;", "()Lmd0/d1;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.i, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXOfferInputDataHelper {

    /* renamed from: f */
    public static final int f42177f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EnumC47699f1> detailsViewOptions;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final jc3 shoppingPath;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityDateRangeInput dateRangeInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ActivityOfferNaturalKeyInput> selectedOffers;

    /* JADX WARN: Multi-variable type inference failed */
    public LXOfferInputDataHelper(@NotNull String activityId, List<? extends EnumC47699f1> list, jc3 jc3Var, ActivityDateRangeInput activityDateRangeInput, List<ActivityOfferNaturalKeyInput> list2) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.activityId = activityId;
        this.detailsViewOptions = list;
        this.shoppingPath = jc3Var;
        this.dateRangeInput = activityDateRangeInput;
        this.selectedOffers = list2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityDateRangeInput getDateRangeInput() {
        return this.dateRangeInput;
    }

    /* renamed from: c */
    public final List<EnumC47699f1> m33657c() {
        return this.detailsViewOptions;
    }

    /* renamed from: d */
    public final List<ActivityOfferNaturalKeyInput> m33658d() {
        return this.selectedOffers;
    }

    /* renamed from: e, reason: from getter */
    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXOfferInputDataHelper)) {
            return false;
        }
        LXOfferInputDataHelper lXOfferInputDataHelper = (LXOfferInputDataHelper) other;
        return Intrinsics.m123810e(this.activityId, lXOfferInputDataHelper.activityId) && Intrinsics.m123810e(this.detailsViewOptions, lXOfferInputDataHelper.detailsViewOptions) && this.shoppingPath == lXOfferInputDataHelper.shoppingPath && Intrinsics.m123810e(this.dateRangeInput, lXOfferInputDataHelper.dateRangeInput) && Intrinsics.m123810e(this.selectedOffers, lXOfferInputDataHelper.selectedOffers);
    }

    public int hashCode() {
        int iHashCode = this.activityId.hashCode() * 31;
        List<EnumC47699f1> list = this.detailsViewOptions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        jc3 jc3Var = this.shoppingPath;
        int iHashCode3 = (iHashCode2 + (jc3Var == null ? 0 : jc3Var.hashCode())) * 31;
        ActivityDateRangeInput activityDateRangeInput = this.dateRangeInput;
        int iHashCode4 = (iHashCode3 + (activityDateRangeInput == null ? 0 : activityDateRangeInput.hashCode())) * 31;
        List<ActivityOfferNaturalKeyInput> list2 = this.selectedOffers;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXOfferInputDataHelper(activityId=" + this.activityId + ", detailsViewOptions=" + this.detailsViewOptions + ", shoppingPath=" + this.shoppingPath + ", dateRangeInput=" + this.dateRangeInput + ", selectedOffers=" + this.selectedOffers + ")";
    }

    public /* synthetic */ LXOfferInputDataHelper(String str, List list, jc3 jc3Var, ActivityDateRangeInput activityDateRangeInput, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : jc3Var, (i14 & 8) != 0 ? null : activityDateRangeInput, (i14 & 16) != 0 ? null : list2);
    }
}
