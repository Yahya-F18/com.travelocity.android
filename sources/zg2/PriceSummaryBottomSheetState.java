package zg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.EnumC73855f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.RatePlan;

/* compiled from: PropertyPriceSummaryBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m122960d2 = {"Lzg2/r;", "", "", "openSheet", "Lsy/qt;", "ratePlan", "Ltp1/f;", "lodgingTemplate", "<init>", "(ZLsy/qt;Ltp1/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLsy/qt;Ltp1/f;)Lzg2/r;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "setOpenSheet", "(Z)V", "b", "Lsy/qt;", "d", "()Lsy/qt;", "Ltp1/f;", "()Ltp1/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg2.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceSummaryBottomSheetState {

    /* renamed from: d */
    public static final int f361432d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean openSheet;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final RatePlan ratePlan;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC73855f lodgingTemplate;

    public PriceSummaryBottomSheetState(boolean z14, RatePlan ratePlan, @NotNull EnumC73855f lodgingTemplate) {
        Intrinsics.checkNotNullParameter(lodgingTemplate, "lodgingTemplate");
        this.openSheet = z14;
        this.ratePlan = ratePlan;
        this.lodgingTemplate = lodgingTemplate;
    }

    @NotNull
    /* renamed from: a */
    public final PriceSummaryBottomSheetState m274272a(boolean openSheet, RatePlan ratePlan, @NotNull EnumC73855f lodgingTemplate) {
        Intrinsics.checkNotNullParameter(lodgingTemplate, "lodgingTemplate");
        return new PriceSummaryBottomSheetState(openSheet, ratePlan, lodgingTemplate);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC73855f getLodgingTemplate() {
        return this.lodgingTemplate;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getOpenSheet() {
        return this.openSheet;
    }

    /* renamed from: d, reason: from getter */
    public final RatePlan getRatePlan() {
        return this.ratePlan;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryBottomSheetState)) {
            return false;
        }
        PriceSummaryBottomSheetState priceSummaryBottomSheetState = (PriceSummaryBottomSheetState) other;
        return this.openSheet == priceSummaryBottomSheetState.openSheet && Intrinsics.m123810e(this.ratePlan, priceSummaryBottomSheetState.ratePlan) && this.lodgingTemplate == priceSummaryBottomSheetState.lodgingTemplate;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.openSheet) * 31;
        RatePlan ratePlan = this.ratePlan;
        return ((iHashCode + (ratePlan == null ? 0 : ratePlan.hashCode())) * 31) + this.lodgingTemplate.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceSummaryBottomSheetState(openSheet=" + this.openSheet + ", ratePlan=" + this.ratePlan + ", lodgingTemplate=" + this.lodgingTemplate + ")";
    }

    public /* synthetic */ PriceSummaryBottomSheetState(boolean z14, RatePlan ratePlan, EnumC73855f enumC73855f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : ratePlan, enumC73855f);
    }
}
