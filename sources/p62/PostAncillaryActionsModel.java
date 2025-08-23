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

/* compiled from: PostAncillaryActionsModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0016\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b#\u0010!R'\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001e\u0010!R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006$"}, m122960d2 = {"Lp62/b;", "", "Lkotlin/Function0;", "", "titleBackButtonAction", "footerSecondaryButtonClick", "Lkotlin/Function1;", "", "webCheckoutLink", "errorButton", "urlErrorButton", "Lhr/d$d;", "priceSummaryData", "refreshMutationAction", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "d", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p62.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostAncillaryActionsModel {

    /* renamed from: h */
    public static final int f236989h = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> titleBackButtonAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> footerSecondaryButtonClick;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Function1<String, Unit> webCheckoutLink;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> urlErrorButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> priceSummaryData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> refreshMutationAction;

    /* JADX WARN: Multi-variable type inference failed */
    public PostAncillaryActionsModel(@NotNull Function0<Unit> titleBackButtonAction, @NotNull Function0<Unit> footerSecondaryButtonClick, Function1<? super String, Unit> function1, @NotNull Function0<Unit> errorButton, @NotNull Function1<? super String, Unit> urlErrorButton, Function1<? super FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12, @NotNull Function0<Unit> refreshMutationAction) {
        Intrinsics.checkNotNullParameter(titleBackButtonAction, "titleBackButtonAction");
        Intrinsics.checkNotNullParameter(footerSecondaryButtonClick, "footerSecondaryButtonClick");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        Intrinsics.checkNotNullParameter(urlErrorButton, "urlErrorButton");
        Intrinsics.checkNotNullParameter(refreshMutationAction, "refreshMutationAction");
        this.titleBackButtonAction = titleBackButtonAction;
        this.footerSecondaryButtonClick = footerSecondaryButtonClick;
        this.webCheckoutLink = function1;
        this.errorButton = errorButton;
        this.urlErrorButton = urlErrorButton;
        this.priceSummaryData = function12;
        this.refreshMutationAction = refreshMutationAction;
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m186543a() {
        return this.errorButton;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m186544b() {
        return this.footerSecondaryButtonClick;
    }

    /* renamed from: c */
    public final Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> m186545c() {
        return this.priceSummaryData;
    }

    @NotNull
    /* renamed from: d */
    public final Function0<Unit> m186546d() {
        return this.refreshMutationAction;
    }

    @NotNull
    /* renamed from: e */
    public final Function0<Unit> m186547e() {
        return this.titleBackButtonAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostAncillaryActionsModel)) {
            return false;
        }
        PostAncillaryActionsModel postAncillaryActionsModel = (PostAncillaryActionsModel) other;
        return Intrinsics.m123810e(this.titleBackButtonAction, postAncillaryActionsModel.titleBackButtonAction) && Intrinsics.m123810e(this.footerSecondaryButtonClick, postAncillaryActionsModel.footerSecondaryButtonClick) && Intrinsics.m123810e(this.webCheckoutLink, postAncillaryActionsModel.webCheckoutLink) && Intrinsics.m123810e(this.errorButton, postAncillaryActionsModel.errorButton) && Intrinsics.m123810e(this.urlErrorButton, postAncillaryActionsModel.urlErrorButton) && Intrinsics.m123810e(this.priceSummaryData, postAncillaryActionsModel.priceSummaryData) && Intrinsics.m123810e(this.refreshMutationAction, postAncillaryActionsModel.refreshMutationAction);
    }

    @NotNull
    /* renamed from: f */
    public final Function1<String, Unit> m186548f() {
        return this.urlErrorButton;
    }

    /* renamed from: g */
    public final Function1<String, Unit> m186549g() {
        return this.webCheckoutLink;
    }

    public int hashCode() {
        int iHashCode = ((this.titleBackButtonAction.hashCode() * 31) + this.footerSecondaryButtonClick.hashCode()) * 31;
        Function1<String, Unit> function1 = this.webCheckoutLink;
        int iHashCode2 = (((((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + this.errorButton.hashCode()) * 31) + this.urlErrorButton.hashCode()) * 31;
        Function1<FlightsMerchHubPriceSummaryQuery.PriceSummary, Unit> function12 = this.priceSummaryData;
        return ((iHashCode2 + (function12 != null ? function12.hashCode() : 0)) * 31) + this.refreshMutationAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostAncillaryActionsModel(titleBackButtonAction=" + this.titleBackButtonAction + ", footerSecondaryButtonClick=" + this.footerSecondaryButtonClick + ", webCheckoutLink=" + this.webCheckoutLink + ", errorButton=" + this.errorButton + ", urlErrorButton=" + this.urlErrorButton + ", priceSummaryData=" + this.priceSummaryData + ", refreshMutationAction=" + this.refreshMutationAction + ")";
    }
}
