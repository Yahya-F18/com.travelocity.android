package com.expedia.bookings.sdui.lodgingupgrades;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.LodgingPrepareChangeCheckoutInput;
import md0.PrepareChangeCheckoutOptionInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import p755xw.PropertyNaturalKey;
import p789yv.LodgingTripUpgradeCallToAction;
import p789yv.LodgingTripUpgradePrepareChangeCheckout;
import p789yv.LodgingTripUpgradeRedirectAction;

/* compiled from: LodgingUpgradesViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\b\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\b\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\b\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lyv/b$a;", "Landroid/view/View;", "view", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesAction;", "toLodgingUpgradesAction", "(Lyv/b$a;Landroid/view/View;)Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesAction;", "Lyv/s$a;", "Lmd0/i22;", "toMutationInput", "(Lyv/s$a;)Lmd0/i22;", "Lxw/y2;", "Lmd0/t13;", "(Lxw/y2;)Lmd0/t13;", "Lke/z;", "Lmd0/fc0;", "toDateInput", "(Lke/z;)Lmd0/fc0;", "Lyv/s$b;", "Lmd0/es2;", "(Lyv/s$b;)Lmd0/es2;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class LodgingUpgradesViewModelImplKt {
    private static final DateInput toDateInput(Date date) {
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LodgingUpgradesAction toLodgingUpgradesAction(LodgingTripUpgradeCallToAction.Action action, View view) {
        List<LodgingTripUpgradePrepareChangeCheckout.Option> listM270498b;
        LodgingTripUpgradePrepareChangeCheckout.LodgingInput lodgingInput;
        ArrayList arrayList = null;
        arrayList = null;
        if (action.getLodgingTripUpgradeRedirectAction() != null) {
            LodgingTripUpgradeRedirectAction lodgingTripUpgradeRedirectAction = action.getLodgingTripUpgradeRedirectAction();
            String url = lodgingTripUpgradeRedirectAction != null ? lodgingTripUpgradeRedirectAction.getUrl() : null;
            return new LodgingRedirectionAction(view, url != null ? url : "");
        }
        if (action.getLodgingTripUpgradePrepareChangeCheckout() == null) {
            return NoAction.INSTANCE;
        }
        LodgingTripUpgradePrepareChangeCheckout lodgingTripUpgradePrepareChangeCheckout = action.getLodgingTripUpgradePrepareChangeCheckout();
        String tripId = lodgingTripUpgradePrepareChangeCheckout != null ? lodgingTripUpgradePrepareChangeCheckout.getTripId() : null;
        String str = tripId != null ? tripId : "";
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        LodgingTripUpgradePrepareChangeCheckout lodgingTripUpgradePrepareChangeCheckout2 = action.getLodgingTripUpgradePrepareChangeCheckout();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((lodgingTripUpgradePrepareChangeCheckout2 == null || (lodgingInput = lodgingTripUpgradePrepareChangeCheckout2.getLodgingInput()) == null) ? null : toMutationInput(lodgingInput));
        LodgingTripUpgradePrepareChangeCheckout lodgingTripUpgradePrepareChangeCheckout3 = action.getLodgingTripUpgradePrepareChangeCheckout();
        if (lodgingTripUpgradePrepareChangeCheckout3 != null && (listM270498b = lodgingTripUpgradePrepareChangeCheckout3.m270498b()) != null) {
            List<LodgingTripUpgradePrepareChangeCheckout.Option> list = listM270498b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toMutationInput((LodgingTripUpgradePrepareChangeCheckout.Option) it.next()));
            }
        }
        return new LodgingBreakfastUpgradeAction(view, str, companion.m146519c(arrayList), abstractC46506w0M146519c);
    }

    private static final LodgingPrepareChangeCheckoutInput toMutationInput(LodgingTripUpgradePrepareChangeCheckout.LodgingInput lodgingInput) {
        return new LodgingPrepareChangeCheckoutInput(lodgingInput.getOrderLineGuid(), lodgingInput.getOrderNumber(), toMutationInput(lodgingInput.getPropertyNaturalKey().getPropertyNaturalKey()));
    }

    private static final PropertyNaturalKeyInput toMutationInput(PropertyNaturalKey propertyNaturalKey) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(null);
        DateInput dateInput = toDateInput(propertyNaturalKey.getCheckIn().getDate());
        DateInput dateInput2 = toDateInput(propertyNaturalKey.getCheckOut().getDate());
        String id4 = propertyNaturalKey.getId();
        ax1 inventoryType = propertyNaturalKey.getInventoryType();
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(propertyNaturalKey.getNoCreditCard());
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(null);
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        AbstractC46506w0.Present presentM146518b4 = companion.m146518b(propertyNaturalKey.getRatePlanType());
        String roomTypeId = propertyNaturalKey.getRoomTypeId();
        List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey.m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        for (PropertyNaturalKey.Room room : listM265126j) {
            arrayList.add(new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null));
        }
        return new PropertyNaturalKeyInput(presentM146518b, dateInput, dateInput2, null, id4, inventoryType, null, null, null, presentM146518b2, presentM146518b3, ratePlanId, presentM146518b4, arrayList, roomTypeId, AbstractC46506w0.INSTANCE.m146518b(propertyNaturalKey.getShoppingPath()), 456, null);
    }

    private static final PrepareChangeCheckoutOptionInput toMutationInput(LodgingTripUpgradePrepareChangeCheckout.Option option) {
        return new PrepareChangeCheckoutOptionInput(option.getType(), option.getValue());
    }
}
