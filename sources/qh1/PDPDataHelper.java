package qh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PDPDataHelper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lqh1/a;", "", "", "activityId", "Lmd0/d1;", "activityDateRangeInput", "Lmd0/jc3;", "shoppingPath", "<init>", "(Ljava/lang/String;Lmd0/d1;Lmd0/jc3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/d1;", "()Lmd0/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/jc3;", "()Lmd0/jc3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qh1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PDPDataHelper {

    /* renamed from: d */
    public static final int f248518d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityDateRangeInput activityDateRangeInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final jc3 shoppingPath;

    public PDPDataHelper(String str, ActivityDateRangeInput activityDateRangeInput, jc3 jc3Var) {
        this.activityId = str;
        this.activityDateRangeInput = activityDateRangeInput;
        this.shoppingPath = jc3Var;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityDateRangeInput getActivityDateRangeInput() {
        return this.activityDateRangeInput;
    }

    /* renamed from: b, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: c, reason: from getter */
    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PDPDataHelper)) {
            return false;
        }
        PDPDataHelper pDPDataHelper = (PDPDataHelper) other;
        return Intrinsics.m123810e(this.activityId, pDPDataHelper.activityId) && Intrinsics.m123810e(this.activityDateRangeInput, pDPDataHelper.activityDateRangeInput) && this.shoppingPath == pDPDataHelper.shoppingPath;
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActivityDateRangeInput activityDateRangeInput = this.activityDateRangeInput;
        int iHashCode2 = (iHashCode + (activityDateRangeInput == null ? 0 : activityDateRangeInput.hashCode())) * 31;
        jc3 jc3Var = this.shoppingPath;
        return iHashCode2 + (jc3Var != null ? jc3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PDPDataHelper(activityId=" + this.activityId + ", activityDateRangeInput=" + this.activityDateRangeInput + ", shoppingPath=" + this.shoppingPath + ")";
    }
}
