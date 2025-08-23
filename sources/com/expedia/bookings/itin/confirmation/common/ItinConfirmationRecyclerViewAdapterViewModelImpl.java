package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationRecyclerViewAdapterViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B¡\u0002\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020#H\u0016J\b\u00109\u001a\u000206H\u0016J\u0010\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u000206H\u0016J\u000e\u0010<\u001a\b\u0012\u0004\u0012\u00020#0(H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R,\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0(\u0012\u0004\u0012\u00020)0'X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\b\u0012\u0004\u0012\u00020)0/X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "celebratoryHeaderDelegate", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "slimConfirmationDelegate", "productTitleDelegate", "itineraryNumberTextDelegate", "dividerDelegate", "timingInfoDelegate", "pricingRewardsDelegate", "failedSplitTicketDelegate", "spacingDelegate", "timingInfoHeaderDelegate", "imageChevronBannerDelegate", "rightChevronViewDelegate", "productVendorDelegate", "productAddressDelegate", "collisionProtectionDelegate", "couponInfoDelegate", "lxCrossSellDelegate", "carOnlineCheckinDelegate", "earnedMessagingDelegate", "rafDelegate", "oneKeyBannerDelegate", "shareItineraryButtonDelegate", "tripsAttachSavingsDelegate", "itinAncillaryErrorDelegate", "attachBannerDelegate", "walletButtonDelegate", "optionalityDelegate", "oneKeyPrenotBannerDelegate", "<init>", "(Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;)V", "listItems", "", "", "getListItems", "()Ljava/util/List;", "updateListItems", "Lkotlin/Function1;", "", "", "getUpdateListItems", "()Lkotlin/jvm/functions/Function1;", "setUpdateListItems", "(Lkotlin/jvm/functions/Function1;)V", "notifyAdapterOfChange", "Lkotlin/Function0;", "getNotifyAdapterOfChange", "()Lkotlin/jvm/functions/Function0;", "setNotifyAdapterOfChange", "(Lkotlin/jvm/functions/Function0;)V", "getDelegateForViewType", "itemViewType", "", "getDelegateForItem", "item", "getItemCount", "getItemAt", "position", "getList", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationRecyclerViewAdapterViewModelImpl implements ItinConfirmationRecyclerViewAdapterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final IViewAdapterDelegate attachBannerDelegate;

    @NotNull
    private final IViewAdapterDelegate carOnlineCheckinDelegate;

    @NotNull
    private final IViewAdapterDelegate celebratoryHeaderDelegate;

    @NotNull
    private final IViewAdapterDelegate collisionProtectionDelegate;

    @NotNull
    private final IViewAdapterDelegate couponInfoDelegate;

    @NotNull
    private final IViewAdapterDelegate dividerDelegate;

    @NotNull
    private final IViewAdapterDelegate earnedMessagingDelegate;

    @NotNull
    private final IViewAdapterDelegate failedSplitTicketDelegate;

    @NotNull
    private final IViewAdapterDelegate imageChevronBannerDelegate;

    @NotNull
    private final IViewAdapterDelegate itinAncillaryErrorDelegate;

    @NotNull
    private final IViewAdapterDelegate itineraryNumberTextDelegate;

    @NotNull
    private final List<Object> listItems;

    @NotNull
    private final IViewAdapterDelegate lxCrossSellDelegate;

    @NotNull
    private Function0<Unit> notifyAdapterOfChange;

    @NotNull
    private final IViewAdapterDelegate oneKeyBannerDelegate;

    @NotNull
    private final IViewAdapterDelegate oneKeyPrenotBannerDelegate;

    @NotNull
    private final IViewAdapterDelegate optionalityDelegate;

    @NotNull
    private final IViewAdapterDelegate pricingRewardsDelegate;

    @NotNull
    private final IViewAdapterDelegate productAddressDelegate;

    @NotNull
    private final IViewAdapterDelegate productTitleDelegate;

    @NotNull
    private final IViewAdapterDelegate productVendorDelegate;

    @NotNull
    private final IViewAdapterDelegate rafDelegate;

    @NotNull
    private final IViewAdapterDelegate rightChevronViewDelegate;

    @NotNull
    private final IViewAdapterDelegate shareItineraryButtonDelegate;

    @NotNull
    private final IViewAdapterDelegate slimConfirmationDelegate;

    @NotNull
    private final IViewAdapterDelegate spacingDelegate;

    @NotNull
    private final IViewAdapterDelegate timingInfoDelegate;

    @NotNull
    private final IViewAdapterDelegate timingInfoHeaderDelegate;

    @NotNull
    private final IViewAdapterDelegate tripsAttachSavingsDelegate;

    @NotNull
    private Function1<? super List<? extends Object>, Unit> updateListItems;

    @NotNull
    private final IViewAdapterDelegate walletButtonDelegate;

    public ItinConfirmationRecyclerViewAdapterViewModelImpl(@NotNull IViewAdapterDelegate celebratoryHeaderDelegate, @NotNull IViewAdapterDelegate slimConfirmationDelegate, @NotNull IViewAdapterDelegate productTitleDelegate, @NotNull IViewAdapterDelegate itineraryNumberTextDelegate, @NotNull IViewAdapterDelegate dividerDelegate, @NotNull IViewAdapterDelegate timingInfoDelegate, @NotNull IViewAdapterDelegate pricingRewardsDelegate, @NotNull IViewAdapterDelegate failedSplitTicketDelegate, @NotNull IViewAdapterDelegate spacingDelegate, @NotNull IViewAdapterDelegate timingInfoHeaderDelegate, @NotNull IViewAdapterDelegate imageChevronBannerDelegate, @NotNull IViewAdapterDelegate rightChevronViewDelegate, @NotNull IViewAdapterDelegate productVendorDelegate, @NotNull IViewAdapterDelegate productAddressDelegate, @NotNull IViewAdapterDelegate collisionProtectionDelegate, @NotNull IViewAdapterDelegate couponInfoDelegate, @NotNull IViewAdapterDelegate lxCrossSellDelegate, @NotNull IViewAdapterDelegate carOnlineCheckinDelegate, @NotNull IViewAdapterDelegate earnedMessagingDelegate, @NotNull IViewAdapterDelegate rafDelegate, @NotNull IViewAdapterDelegate oneKeyBannerDelegate, @NotNull IViewAdapterDelegate shareItineraryButtonDelegate, @NotNull IViewAdapterDelegate tripsAttachSavingsDelegate, @NotNull IViewAdapterDelegate itinAncillaryErrorDelegate, @NotNull IViewAdapterDelegate attachBannerDelegate, @NotNull IViewAdapterDelegate walletButtonDelegate, @NotNull IViewAdapterDelegate optionalityDelegate, @NotNull IViewAdapterDelegate oneKeyPrenotBannerDelegate) {
        Intrinsics.checkNotNullParameter(celebratoryHeaderDelegate, "celebratoryHeaderDelegate");
        Intrinsics.checkNotNullParameter(slimConfirmationDelegate, "slimConfirmationDelegate");
        Intrinsics.checkNotNullParameter(productTitleDelegate, "productTitleDelegate");
        Intrinsics.checkNotNullParameter(itineraryNumberTextDelegate, "itineraryNumberTextDelegate");
        Intrinsics.checkNotNullParameter(dividerDelegate, "dividerDelegate");
        Intrinsics.checkNotNullParameter(timingInfoDelegate, "timingInfoDelegate");
        Intrinsics.checkNotNullParameter(pricingRewardsDelegate, "pricingRewardsDelegate");
        Intrinsics.checkNotNullParameter(failedSplitTicketDelegate, "failedSplitTicketDelegate");
        Intrinsics.checkNotNullParameter(spacingDelegate, "spacingDelegate");
        Intrinsics.checkNotNullParameter(timingInfoHeaderDelegate, "timingInfoHeaderDelegate");
        Intrinsics.checkNotNullParameter(imageChevronBannerDelegate, "imageChevronBannerDelegate");
        Intrinsics.checkNotNullParameter(rightChevronViewDelegate, "rightChevronViewDelegate");
        Intrinsics.checkNotNullParameter(productVendorDelegate, "productVendorDelegate");
        Intrinsics.checkNotNullParameter(productAddressDelegate, "productAddressDelegate");
        Intrinsics.checkNotNullParameter(collisionProtectionDelegate, "collisionProtectionDelegate");
        Intrinsics.checkNotNullParameter(couponInfoDelegate, "couponInfoDelegate");
        Intrinsics.checkNotNullParameter(lxCrossSellDelegate, "lxCrossSellDelegate");
        Intrinsics.checkNotNullParameter(carOnlineCheckinDelegate, "carOnlineCheckinDelegate");
        Intrinsics.checkNotNullParameter(earnedMessagingDelegate, "earnedMessagingDelegate");
        Intrinsics.checkNotNullParameter(rafDelegate, "rafDelegate");
        Intrinsics.checkNotNullParameter(oneKeyBannerDelegate, "oneKeyBannerDelegate");
        Intrinsics.checkNotNullParameter(shareItineraryButtonDelegate, "shareItineraryButtonDelegate");
        Intrinsics.checkNotNullParameter(tripsAttachSavingsDelegate, "tripsAttachSavingsDelegate");
        Intrinsics.checkNotNullParameter(itinAncillaryErrorDelegate, "itinAncillaryErrorDelegate");
        Intrinsics.checkNotNullParameter(attachBannerDelegate, "attachBannerDelegate");
        Intrinsics.checkNotNullParameter(walletButtonDelegate, "walletButtonDelegate");
        Intrinsics.checkNotNullParameter(optionalityDelegate, "optionalityDelegate");
        Intrinsics.checkNotNullParameter(oneKeyPrenotBannerDelegate, "oneKeyPrenotBannerDelegate");
        this.celebratoryHeaderDelegate = celebratoryHeaderDelegate;
        this.slimConfirmationDelegate = slimConfirmationDelegate;
        this.productTitleDelegate = productTitleDelegate;
        this.itineraryNumberTextDelegate = itineraryNumberTextDelegate;
        this.dividerDelegate = dividerDelegate;
        this.timingInfoDelegate = timingInfoDelegate;
        this.pricingRewardsDelegate = pricingRewardsDelegate;
        this.failedSplitTicketDelegate = failedSplitTicketDelegate;
        this.spacingDelegate = spacingDelegate;
        this.timingInfoHeaderDelegate = timingInfoHeaderDelegate;
        this.imageChevronBannerDelegate = imageChevronBannerDelegate;
        this.rightChevronViewDelegate = rightChevronViewDelegate;
        this.productVendorDelegate = productVendorDelegate;
        this.productAddressDelegate = productAddressDelegate;
        this.collisionProtectionDelegate = collisionProtectionDelegate;
        this.couponInfoDelegate = couponInfoDelegate;
        this.lxCrossSellDelegate = lxCrossSellDelegate;
        this.carOnlineCheckinDelegate = carOnlineCheckinDelegate;
        this.earnedMessagingDelegate = earnedMessagingDelegate;
        this.rafDelegate = rafDelegate;
        this.oneKeyBannerDelegate = oneKeyBannerDelegate;
        this.shareItineraryButtonDelegate = shareItineraryButtonDelegate;
        this.tripsAttachSavingsDelegate = tripsAttachSavingsDelegate;
        this.itinAncillaryErrorDelegate = itinAncillaryErrorDelegate;
        this.attachBannerDelegate = attachBannerDelegate;
        this.walletButtonDelegate = walletButtonDelegate;
        this.optionalityDelegate = optionalityDelegate;
        this.oneKeyPrenotBannerDelegate = oneKeyPrenotBannerDelegate;
        this.listItems = new ArrayList();
        this.updateListItems = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItinConfirmationRecyclerViewAdapterViewModelImpl.updateListItems$lambda$0((List) obj);
            }
        };
        this.notifyAdapterOfChange = new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        setUpdateListItems(new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItinConfirmationRecyclerViewAdapterViewModelImpl._init_$lambda$2(this.f48527d, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(ItinConfirmationRecyclerViewAdapterViewModelImpl itinConfirmationRecyclerViewAdapterViewModelImpl, List newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        itinConfirmationRecyclerViewAdapterViewModelImpl.listItems.clear();
        itinConfirmationRecyclerViewAdapterViewModelImpl.listItems.addAll(newItems);
        itinConfirmationRecyclerViewAdapterViewModelImpl.getNotifyAdapterOfChange().invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateListItems$lambda$0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    @NotNull
    public IViewAdapterDelegate getDelegateForItem(@NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.itinAncillaryErrorDelegate.isItemForView(item) ? this.itinAncillaryErrorDelegate : this.celebratoryHeaderDelegate.isItemForView(item) ? this.celebratoryHeaderDelegate : this.slimConfirmationDelegate.isItemForView(item) ? this.slimConfirmationDelegate : this.productTitleDelegate.isItemForView(item) ? this.productTitleDelegate : this.itineraryNumberTextDelegate.isItemForView(item) ? this.itineraryNumberTextDelegate : this.timingInfoDelegate.isItemForView(item) ? this.timingInfoDelegate : this.pricingRewardsDelegate.isItemForView(item) ? this.pricingRewardsDelegate : this.failedSplitTicketDelegate.isItemForView(item) ? this.failedSplitTicketDelegate : this.spacingDelegate.isItemForView(item) ? this.spacingDelegate : this.timingInfoHeaderDelegate.isItemForView(item) ? this.timingInfoHeaderDelegate : this.imageChevronBannerDelegate.isItemForView(item) ? this.imageChevronBannerDelegate : this.rightChevronViewDelegate.isItemForView(item) ? this.rightChevronViewDelegate : this.productVendorDelegate.isItemForView(item) ? this.productVendorDelegate : this.productAddressDelegate.isItemForView(item) ? this.productAddressDelegate : this.collisionProtectionDelegate.isItemForView(item) ? this.collisionProtectionDelegate : this.couponInfoDelegate.isItemForView(item) ? this.couponInfoDelegate : this.lxCrossSellDelegate.isItemForView(item) ? this.lxCrossSellDelegate : this.carOnlineCheckinDelegate.isItemForView(item) ? this.carOnlineCheckinDelegate : this.earnedMessagingDelegate.isItemForView(item) ? this.earnedMessagingDelegate : this.rafDelegate.isItemForView(item) ? this.rafDelegate : this.oneKeyBannerDelegate.isItemForView(item) ? this.oneKeyBannerDelegate : this.shareItineraryButtonDelegate.isItemForView(item) ? this.shareItineraryButtonDelegate : this.tripsAttachSavingsDelegate.isItemForView(item) ? this.tripsAttachSavingsDelegate : this.attachBannerDelegate.isItemForView(item) ? this.attachBannerDelegate : this.walletButtonDelegate.isItemForView(item) ? this.walletButtonDelegate : this.optionalityDelegate.isItemForView(item) ? this.optionalityDelegate : this.oneKeyPrenotBannerDelegate.isItemForView(item) ? this.oneKeyPrenotBannerDelegate : this.dividerDelegate;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    @NotNull
    public IViewAdapterDelegate getDelegateForViewType(int itemViewType) {
        return itemViewType == this.itinAncillaryErrorDelegate.getViewType() ? this.itinAncillaryErrorDelegate : itemViewType == this.celebratoryHeaderDelegate.getViewType() ? this.celebratoryHeaderDelegate : itemViewType == this.slimConfirmationDelegate.getViewType() ? this.slimConfirmationDelegate : itemViewType == this.productTitleDelegate.getViewType() ? this.productTitleDelegate : itemViewType == this.itineraryNumberTextDelegate.getViewType() ? this.itineraryNumberTextDelegate : itemViewType == this.timingInfoDelegate.getViewType() ? this.timingInfoDelegate : itemViewType == this.pricingRewardsDelegate.getViewType() ? this.pricingRewardsDelegate : itemViewType == this.failedSplitTicketDelegate.getViewType() ? this.failedSplitTicketDelegate : itemViewType == this.spacingDelegate.getViewType() ? this.spacingDelegate : itemViewType == this.timingInfoHeaderDelegate.getViewType() ? this.timingInfoHeaderDelegate : itemViewType == this.imageChevronBannerDelegate.getViewType() ? this.imageChevronBannerDelegate : itemViewType == this.rightChevronViewDelegate.getViewType() ? this.rightChevronViewDelegate : itemViewType == this.productVendorDelegate.getViewType() ? this.productVendorDelegate : itemViewType == this.productAddressDelegate.getViewType() ? this.productAddressDelegate : itemViewType == this.collisionProtectionDelegate.getViewType() ? this.collisionProtectionDelegate : itemViewType == this.couponInfoDelegate.getViewType() ? this.couponInfoDelegate : itemViewType == this.lxCrossSellDelegate.getViewType() ? this.lxCrossSellDelegate : itemViewType == this.carOnlineCheckinDelegate.getViewType() ? this.carOnlineCheckinDelegate : itemViewType == this.earnedMessagingDelegate.getViewType() ? this.earnedMessagingDelegate : itemViewType == this.rafDelegate.getViewType() ? this.rafDelegate : itemViewType == this.oneKeyBannerDelegate.getViewType() ? this.oneKeyBannerDelegate : itemViewType == this.shareItineraryButtonDelegate.getViewType() ? this.shareItineraryButtonDelegate : itemViewType == this.tripsAttachSavingsDelegate.getViewType() ? this.tripsAttachSavingsDelegate : itemViewType == this.attachBannerDelegate.getViewType() ? this.attachBannerDelegate : itemViewType == this.walletButtonDelegate.getViewType() ? this.walletButtonDelegate : itemViewType == this.optionalityDelegate.getViewType() ? this.optionalityDelegate : itemViewType == this.oneKeyPrenotBannerDelegate.getViewType() ? this.oneKeyPrenotBannerDelegate : this.dividerDelegate;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    @NotNull
    public Object getItemAt(int position) {
        return this.listItems.get(position);
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    public int getItemCount() {
        return this.listItems.size();
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    @NotNull
    public List<Object> getList() {
        return this.listItems;
    }

    @NotNull
    public final List<Object> getListItems() {
        return this.listItems;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    @NotNull
    public Function0<Unit> getNotifyAdapterOfChange() {
        return this.notifyAdapterOfChange;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    @NotNull
    public Function1<List<? extends Object>, Unit> getUpdateListItems() {
        return this.updateListItems;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    public void setNotifyAdapterOfChange(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.notifyAdapterOfChange = function0;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel
    public void setUpdateListItems(@NotNull Function1<? super List<? extends Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.updateListItems = function1;
    }
}
