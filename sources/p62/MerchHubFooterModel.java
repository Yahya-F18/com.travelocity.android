package p62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hr.FlightsMerchHubPriceSummaryQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchHubFooterModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR'\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006\""}, m122960d2 = {"Lp62/a;", "", "Lkotlin/Function0;", "", "secondaryButtonOnPriceSummaryClick", "Lkotlin/Function1;", "", "checkoutWebLinkCallback", "errorPrimaryButtonCallback", "titleBackButtonAction", "Lhr/d$d;", "priceSummaryDataCallback", "refreshPageMutationCallback", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p62.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MerchHubFooterModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> secondaryButtonOnPriceSummaryClick;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Function1<String, Unit> checkoutWebLinkCallback;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorPrimaryButtonCallback;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> titleBackButtonAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> priceSummaryDataCallback;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> refreshPageMutationCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public MerchHubFooterModel(@NotNull Function0<Unit> secondaryButtonOnPriceSummaryClick, Function1<? super String, Unit> function1, @NotNull Function0<Unit> errorPrimaryButtonCallback, @NotNull Function0<Unit> titleBackButtonAction, Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12, @NotNull Function0<Unit> refreshPageMutationCallback) {
        Intrinsics.checkNotNullParameter(secondaryButtonOnPriceSummaryClick, "secondaryButtonOnPriceSummaryClick");
        Intrinsics.checkNotNullParameter(errorPrimaryButtonCallback, "errorPrimaryButtonCallback");
        Intrinsics.checkNotNullParameter(titleBackButtonAction, "titleBackButtonAction");
        Intrinsics.checkNotNullParameter(refreshPageMutationCallback, "refreshPageMutationCallback");
        this.secondaryButtonOnPriceSummaryClick = secondaryButtonOnPriceSummaryClick;
        this.checkoutWebLinkCallback = function1;
        this.errorPrimaryButtonCallback = errorPrimaryButtonCallback;
        this.titleBackButtonAction = titleBackButtonAction;
        this.priceSummaryDataCallback = function12;
        this.refreshPageMutationCallback = refreshPageMutationCallback;
    }

    /* renamed from: a */
    public final Function1<String, Unit> m186537a() {
        return this.checkoutWebLinkCallback;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m186538b() {
        return this.errorPrimaryButtonCallback;
    }

    /* renamed from: c */
    public final Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> m186539c() {
        return this.priceSummaryDataCallback;
    }

    @NotNull
    /* renamed from: d */
    public final Function0<Unit> m186540d() {
        return this.refreshPageMutationCallback;
    }

    @NotNull
    /* renamed from: e */
    public final Function0<Unit> m186541e() {
        return this.secondaryButtonOnPriceSummaryClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchHubFooterModel)) {
            return false;
        }
        MerchHubFooterModel merchHubFooterModel = (MerchHubFooterModel) other;
        return Intrinsics.m123810e(this.secondaryButtonOnPriceSummaryClick, merchHubFooterModel.secondaryButtonOnPriceSummaryClick) && Intrinsics.m123810e(this.checkoutWebLinkCallback, merchHubFooterModel.checkoutWebLinkCallback) && Intrinsics.m123810e(this.errorPrimaryButtonCallback, merchHubFooterModel.errorPrimaryButtonCallback) && Intrinsics.m123810e(this.titleBackButtonAction, merchHubFooterModel.titleBackButtonAction) && Intrinsics.m123810e(this.priceSummaryDataCallback, merchHubFooterModel.priceSummaryDataCallback) && Intrinsics.m123810e(this.refreshPageMutationCallback, merchHubFooterModel.refreshPageMutationCallback);
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m186542f() {
        return this.titleBackButtonAction;
    }

    public int hashCode() {
        int iHashCode = this.secondaryButtonOnPriceSummaryClick.hashCode() * 31;
        Function1<String, Unit> function1 = this.checkoutWebLinkCallback;
        int iHashCode2 = (((((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + this.errorPrimaryButtonCallback.hashCode()) * 31) + this.titleBackButtonAction.hashCode()) * 31;
        Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12 = this.priceSummaryDataCallback;
        return ((iHashCode2 + (function12 != null ? function12.hashCode() : 0)) * 31) + this.refreshPageMutationCallback.hashCode();
    }

    @NotNull
    public String toString() {
        return "MerchHubFooterModel(secondaryButtonOnPriceSummaryClick=" + this.secondaryButtonOnPriceSummaryClick + ", checkoutWebLinkCallback=" + this.checkoutWebLinkCallback + ", errorPrimaryButtonCallback=" + this.errorPrimaryButtonCallback + ", titleBackButtonAction=" + this.titleBackButtonAction + ", priceSummaryDataCallback=" + this.priceSummaryDataCallback + ", refreshPageMutationCallback=" + this.refreshPageMutationCallback + ")";
    }
}
