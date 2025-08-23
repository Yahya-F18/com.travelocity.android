package com.expedia.bookings.mia.arch;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import com.expedia.bookings.merchandising.MerchandisingCampaignServices;
import com.expedia.bookings.mia.CampaignDetails;
import com.expedia.bookings.mia.MerchandisingDataItem;
import com.expedia.bookings.mia.MerchandisingDataItemFactory;
import com.expedia.bookings.utils.MerchandisingCampaignUtil;
import com.expedia.cars.utils.ReqResponseLog;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: MerchandisingArchViewModel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R$\u0010*\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100,8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/mia/arch/MerchandisingArchViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;", "service", "Lcom/expedia/bookings/mia/MerchandisingDataItemFactory;", "merchandisingDataItemFactory", "Lcom/expedia/bookings/utils/MerchandisingCampaignUtil;", "merchandisingCampaignUtil", "<init>", "(Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;Lcom/expedia/bookings/mia/MerchandisingDataItemFactory;Lcom/expedia/bookings/utils/MerchandisingCampaignUtil;)V", "Lio/reactivex/rxjava3/observers/c;", "", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "createObserverForCampaignOffersResponse", "()Lio/reactivex/rxjava3/observers/c;", ReqResponseLog.KEY_RESPONSE, "", "fetchCampaignDetailsCallback", "(Ljava/util/List;)V", "campaigns", "Lcom/expedia/bookings/mia/CampaignDetails;", "campaignDetails", "Lcom/expedia/bookings/mia/MerchandisingDataItem;", "convertCampaignDetailsAndOffersToDataItems", "(Ljava/util/List;Lcom/expedia/bookings/mia/CampaignDetails;)Ljava/util/List;", "showLoadingDataItems", "()V", "", "campaignId", "fetchCampaignWithOffersByCampaignId", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;", "Lcom/expedia/bookings/mia/MerchandisingDataItemFactory;", "Lcom/expedia/bookings/utils/MerchandisingCampaignUtil;", "Landroidx/lifecycle/j0;", "_campaignDetailsWithOffersResponseLiveData", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "campaignDetailsWithOffersResponseLiveData", "Landroidx/lifecycle/e0;", "getCampaignDetailsWithOffersResponseLiveData", "()Landroidx/lifecycle/e0;", "campaignWithOffersQueryResponseObserver", "Lio/reactivex/rxjava3/observers/c;", "Lvt3/b;", "campaignDetailsResponseSubject", "Lvt3/b;", "getCampaignDetailsResponseSubject", "()Lvt3/b;", "showNoResultsDialog", "getShowNoResultsDialog", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class MerchandisingArchViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<List<MerchandisingDataItem>> _campaignDetailsWithOffersResponseLiveData;

    @NotNull
    private final C78332b<CampaignDetails> campaignDetailsResponseSubject;

    @NotNull
    private final AbstractC4088e0<List<MerchandisingDataItem>> campaignDetailsWithOffersResponseLiveData;
    private AbstractC35179c<List<MerchandisingCampaignOffersQuery.Campaign>> campaignWithOffersQueryResponseObserver;

    @NotNull
    private final MerchandisingCampaignUtil merchandisingCampaignUtil;

    @NotNull
    private final MerchandisingDataItemFactory merchandisingDataItemFactory;

    @NotNull
    private final MerchandisingCampaignServices service;

    @NotNull
    private final C78332b<Unit> showNoResultsDialog;

    public MerchandisingArchViewModel(@NotNull MerchandisingCampaignServices service, @NotNull MerchandisingDataItemFactory merchandisingDataItemFactory, @NotNull MerchandisingCampaignUtil merchandisingCampaignUtil) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(merchandisingDataItemFactory, "merchandisingDataItemFactory");
        Intrinsics.checkNotNullParameter(merchandisingCampaignUtil, "merchandisingCampaignUtil");
        this.service = service;
        this.merchandisingDataItemFactory = merchandisingDataItemFactory;
        this.merchandisingCampaignUtil = merchandisingCampaignUtil;
        C4103j0<List<MerchandisingDataItem>> c4103j0 = new C4103j0<>();
        this._campaignDetailsWithOffersResponseLiveData = c4103j0;
        this.campaignDetailsWithOffersResponseLiveData = c4103j0;
        C78332b<CampaignDetails> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.campaignDetailsResponseSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showNoResultsDialog = c78332bM246056c2;
    }

    private final List<MerchandisingDataItem> convertCampaignDetailsAndOffersToDataItems(List<MerchandisingCampaignOffersQuery.Campaign> campaigns, CampaignDetails campaignDetails) {
        MerchandisingCampaignOffersQuery.Campaign campaign = (MerchandisingCampaignOffersQuery.Campaign) CollectionsKt.m123361v0(campaigns);
        ArrayList arrayListM123521h = C41063f.m123521h(this.merchandisingDataItemFactory.createHeaderDataItem(campaignDetails));
        List<MerchandisingCampaignOffersQuery.Offer> offers = campaign.getOffers();
        if (offers == null) {
            offers = C41063f.m123527n();
        }
        int i14 = 0;
        for (Object obj : offers) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            MerchandisingCampaignOffersQuery.Offer offer = (MerchandisingCampaignOffersQuery.Offer) obj;
            MerchandisingCampaignOffersQuery.OnHotelOfferItem onHotelOfferItem = offer.getOnHotelOfferItem();
            if (onHotelOfferItem != null) {
                arrayListM123521h.add(this.merchandisingDataItemFactory.createHotelOfferDataItem(onHotelOfferItem, i14, campaignDetails));
            }
            MerchandisingCampaignOffersQuery.OnDestinationOfferItem onDestinationOfferItem = offer.getOnDestinationOfferItem();
            if (onDestinationOfferItem != null) {
                arrayListM123521h.add(this.merchandisingDataItemFactory.createDestinationOfferDataItem(onDestinationOfferItem, i14, campaignDetails));
            }
            i14 = i15;
        }
        return arrayListM123521h;
    }

    private final AbstractC35179c<List<MerchandisingCampaignOffersQuery.Campaign>> createObserverForCampaignOffersResponse() {
        return new AbstractC35179c<List<? extends MerchandisingCampaignOffersQuery.Campaign>>() { // from class: com.expedia.bookings.mia.arch.MerchandisingArchViewModel.createObserverForCampaignOffersResponse.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                MerchandisingArchViewModel.this.getShowNoResultsDialog().onNext(Unit.f159932a);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(List<MerchandisingCampaignOffersQuery.Campaign> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                MerchandisingArchViewModel.this.fetchCampaignDetailsCallback(response);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchCampaignDetailsCallback(List<MerchandisingCampaignOffersQuery.Campaign> response) {
        CampaignDetails campaignDetailsBuildCampaignDetails = this.merchandisingCampaignUtil.buildCampaignDetails((MerchandisingCampaignOffersQuery.Campaign) CollectionsKt.firstOrNull(response));
        if (campaignDetailsBuildCampaignDetails == null) {
            this.showNoResultsDialog.onNext(Unit.f159932a);
        } else {
            this._campaignDetailsWithOffersResponseLiveData.mo18675p(convertCampaignDetailsAndOffersToDataItems(response, campaignDetailsBuildCampaignDetails));
            this.campaignDetailsResponseSubject.onNext(campaignDetailsBuildCampaignDetails);
        }
    }

    public final void fetchCampaignWithOffersByCampaignId(@NotNull String campaignId) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        AbstractC35179c<List<MerchandisingCampaignOffersQuery.Campaign>> abstractC35179c = this.campaignWithOffersQueryResponseObserver;
        if (abstractC35179c != null) {
            abstractC35179c.dispose();
        }
        AbstractC35179c<List<MerchandisingCampaignOffersQuery.Campaign>> abstractC35179cCreateObserverForCampaignOffersResponse = createObserverForCampaignOffersResponse();
        this.service.fetchCampaignsWithOffers(C41062e.m123518e(campaignId), abstractC35179cCreateObserverForCampaignOffersResponse);
        this.campaignWithOffersQueryResponseObserver = abstractC35179cCreateObserverForCampaignOffersResponse;
    }

    @NotNull
    public final C78332b<CampaignDetails> getCampaignDetailsResponseSubject() {
        return this.campaignDetailsResponseSubject;
    }

    @NotNull
    public final AbstractC4088e0<List<MerchandisingDataItem>> getCampaignDetailsWithOffersResponseLiveData() {
        return this.campaignDetailsWithOffersResponseLiveData;
    }

    @NotNull
    public final C78332b<Unit> getShowNoResultsDialog() {
        return this.showNoResultsDialog;
    }

    public final void showLoadingDataItems() {
        this._campaignDetailsWithOffersResponseLiveData.mo18675p(C41063f.m123521h(this.merchandisingDataItemFactory.createLoadingDataItems(), this.merchandisingDataItemFactory.createLoadingDataItems(), this.merchandisingDataItemFactory.createLoadingDataItems()));
    }
}
