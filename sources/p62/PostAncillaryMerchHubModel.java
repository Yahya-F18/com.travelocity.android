package p62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hr.FlightsMerchHubLoadedQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nd3.EGDSToolBarTitleItem;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: PostAncillaryMerchHubModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\"R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R*\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010.\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00104\u001a\u0004\b)\u00105\"\u0004\b6\u00107R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00104\u001a\u0004\b\u001e\u00105\"\u0004\b8\u00107R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00109\u001a\u0004\b#\u0010:\"\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lp62/g;", "", "", "tripId", "Lnd3/w;", "titleItem", "Lp62/f;", "postAncillaryLoadedModel", "Luz2/d;", "headerText", "subHeaderText", "", "Lhr/b$d;", "footerMessagingCard", "Lhr/b$f;", "alertMessageAttribute", "Lkotlin/Function0;", "", "errorButton", "<init>", "(Ljava/lang/String;Lnd3/w;Lp62/f;Luz2/d;Luz2/d;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "setTripId", "(Ljava/lang/String;)V", "b", "Lnd3/w;", "g", "()Lnd3/w;", "setTitleItem", "(Lnd3/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp62/f;", "e", "()Lp62/f;", "d", "Luz2/d;", "()Luz2/d;", "setHeaderText", "(Luz2/d;)V", PhoneLaunchActivity.TAG, "setSubHeaderText", "Ljava/util/List;", "()Ljava/util/List;", "setFooterMessagingCard", "(Ljava/util/List;)V", "setAlertMessageAttribute", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "setErrorButton", "(Lkotlin/jvm/functions/Function0;)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p62.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostAncillaryMerchHubModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String tripId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public EGDSToolBarTitleItem titleItem;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PostAncillaryLoadedModel postAncillaryLoadedModel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public AbstractC76863d<String> headerText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public AbstractC76863d<String> subHeaderText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public List<FlightsMerchHubLoadedQuery.MessagingCard> footerMessagingCard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public List<FlightsMerchHubLoadedQuery.Placard> alertMessageAttribute;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public Function0<Unit> errorButton;

    public PostAncillaryMerchHubModel(@NotNull String tripId, EGDSToolBarTitleItem eGDSToolBarTitleItem, @NotNull PostAncillaryLoadedModel postAncillaryLoadedModel, @NotNull AbstractC76863d<String> headerText, @NotNull AbstractC76863d<String> subHeaderText, List<FlightsMerchHubLoadedQuery.MessagingCard> list, List<FlightsMerchHubLoadedQuery.Placard> list2, @NotNull Function0<Unit> errorButton) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(postAncillaryLoadedModel, "postAncillaryLoadedModel");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(subHeaderText, "subHeaderText");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        this.tripId = tripId;
        this.titleItem = eGDSToolBarTitleItem;
        this.postAncillaryLoadedModel = postAncillaryLoadedModel;
        this.headerText = headerText;
        this.subHeaderText = subHeaderText;
        this.footerMessagingCard = list;
        this.alertMessageAttribute = list2;
        this.errorButton = errorButton;
    }

    /* renamed from: a */
    public final List<FlightsMerchHubLoadedQuery.Placard> m186577a() {
        return this.alertMessageAttribute;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m186578b() {
        return this.errorButton;
    }

    /* renamed from: c */
    public final List<FlightsMerchHubLoadedQuery.MessagingCard> m186579c() {
        return this.footerMessagingCard;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC76863d<String> m186580d() {
        return this.headerText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final PostAncillaryLoadedModel getPostAncillaryLoadedModel() {
        return this.postAncillaryLoadedModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostAncillaryMerchHubModel)) {
            return false;
        }
        PostAncillaryMerchHubModel postAncillaryMerchHubModel = (PostAncillaryMerchHubModel) other;
        return Intrinsics.m123810e(this.tripId, postAncillaryMerchHubModel.tripId) && Intrinsics.m123810e(this.titleItem, postAncillaryMerchHubModel.titleItem) && Intrinsics.m123810e(this.postAncillaryLoadedModel, postAncillaryMerchHubModel.postAncillaryLoadedModel) && Intrinsics.m123810e(this.headerText, postAncillaryMerchHubModel.headerText) && Intrinsics.m123810e(this.subHeaderText, postAncillaryMerchHubModel.subHeaderText) && Intrinsics.m123810e(this.footerMessagingCard, postAncillaryMerchHubModel.footerMessagingCard) && Intrinsics.m123810e(this.alertMessageAttribute, postAncillaryMerchHubModel.alertMessageAttribute) && Intrinsics.m123810e(this.errorButton, postAncillaryMerchHubModel.errorButton);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC76863d<String> m186582f() {
        return this.subHeaderText;
    }

    /* renamed from: g, reason: from getter */
    public final EGDSToolBarTitleItem getTitleItem() {
        return this.titleItem;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        int iHashCode = this.tripId.hashCode() * 31;
        EGDSToolBarTitleItem eGDSToolBarTitleItem = this.titleItem;
        int iHashCode2 = (((((((iHashCode + (eGDSToolBarTitleItem == null ? 0 : eGDSToolBarTitleItem.hashCode())) * 31) + this.postAncillaryLoadedModel.hashCode()) * 31) + this.headerText.hashCode()) * 31) + this.subHeaderText.hashCode()) * 31;
        List<FlightsMerchHubLoadedQuery.MessagingCard> list = this.footerMessagingCard;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<FlightsMerchHubLoadedQuery.Placard> list2 = this.alertMessageAttribute;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.errorButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostAncillaryMerchHubModel(tripId=" + this.tripId + ", titleItem=" + this.titleItem + ", postAncillaryLoadedModel=" + this.postAncillaryLoadedModel + ", headerText=" + this.headerText + ", subHeaderText=" + this.subHeaderText + ", footerMessagingCard=" + this.footerMessagingCard + ", alertMessageAttribute=" + this.alertMessageAttribute + ", errorButton=" + this.errorButton + ")";
    }
}
