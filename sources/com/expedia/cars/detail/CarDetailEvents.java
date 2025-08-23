package com.expedia.cars.detail;

import com.expedia.cars.analytics.clickstream.CarsTrackingEvent;
import com.expedia.cars.common.ViewEvent;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.data.details.Accessory;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.CommonDialog;
import com.expedia.cars.data.details.PriceSummary;
import com.expedia.cars.utils.RewardsPointSelection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC52003zu;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;
import tl.RentalProtectionCard;

/* compiled from: DetailViewState.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents;", "Lcom/expedia/cars/common/ViewEvent;", "<init>", "()V", "HideNoInternetDialogue", "HideErrorDialogue", "FirePrepareCheckoutMutation", "FetchDetails", "CommonDialogEvent", "ShowPriceDetails", "HandleAction", "AccessoryUpdated", "SendAnalytics", "SendClickStreamAnalytics", "ShowRentalProtectionInfo", "OneKey", "MapLinkClick", "Lcom/expedia/cars/detail/CarDetailEvents$AccessoryUpdated;", "Lcom/expedia/cars/detail/CarDetailEvents$CommonDialogEvent;", "Lcom/expedia/cars/detail/CarDetailEvents$FetchDetails;", "Lcom/expedia/cars/detail/CarDetailEvents$FirePrepareCheckoutMutation;", "Lcom/expedia/cars/detail/CarDetailEvents$HandleAction;", "Lcom/expedia/cars/detail/CarDetailEvents$HideErrorDialogue;", "Lcom/expedia/cars/detail/CarDetailEvents$HideNoInternetDialogue;", "Lcom/expedia/cars/detail/CarDetailEvents$MapLinkClick;", "Lcom/expedia/cars/detail/CarDetailEvents$OneKey;", "Lcom/expedia/cars/detail/CarDetailEvents$SendAnalytics;", "Lcom/expedia/cars/detail/CarDetailEvents$SendClickStreamAnalytics;", "Lcom/expedia/cars/detail/CarDetailEvents$ShowPriceDetails;", "Lcom/expedia/cars/detail/CarDetailEvents$ShowRentalProtectionInfo;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarDetailEvents implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JH\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0012¨\u0006%"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$AccessoryUpdated;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "", "selectedAccessories", "Lcom/expedia/cars/data/details/Accessory;", "accessories", "optionToken", "Lmd0/zu;", "optionAction", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lmd0/zu;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lmd0/zu;", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lmd0/zu;)Lcom/expedia/cars/detail/CarDetailEvents$AccessoryUpdated;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSelectedAccessories", "getAccessories", "Ljava/lang/String;", "getOptionToken", "Lmd0/zu;", "getOptionAction", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AccessoryUpdated extends CarDetailEvents {
        public static final int $stable = 0;

        @NotNull
        private final List<Accessory> accessories;
        private final EnumC52003zu optionAction;
        private final String optionToken;

        @NotNull
        private final List<String> selectedAccessories;

        public /* synthetic */ AccessoryUpdated(List list, List list2, String str, EnumC52003zu enumC52003zu, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : enumC52003zu);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AccessoryUpdated copy$default(AccessoryUpdated accessoryUpdated, List list, List list2, String str, EnumC52003zu enumC52003zu, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = accessoryUpdated.selectedAccessories;
            }
            if ((i14 & 2) != 0) {
                list2 = accessoryUpdated.accessories;
            }
            if ((i14 & 4) != 0) {
                str = accessoryUpdated.optionToken;
            }
            if ((i14 & 8) != 0) {
                enumC52003zu = accessoryUpdated.optionAction;
            }
            return accessoryUpdated.copy(list, list2, str, enumC52003zu);
        }

        @NotNull
        public final List<String> component1() {
            return this.selectedAccessories;
        }

        @NotNull
        public final List<Accessory> component2() {
            return this.accessories;
        }

        /* renamed from: component3, reason: from getter */
        public final String getOptionToken() {
            return this.optionToken;
        }

        /* renamed from: component4, reason: from getter */
        public final EnumC52003zu getOptionAction() {
            return this.optionAction;
        }

        @NotNull
        public final AccessoryUpdated copy(@NotNull List<String> selectedAccessories, @NotNull List<Accessory> accessories, String optionToken, EnumC52003zu optionAction) {
            Intrinsics.checkNotNullParameter(selectedAccessories, "selectedAccessories");
            Intrinsics.checkNotNullParameter(accessories, "accessories");
            return new AccessoryUpdated(selectedAccessories, accessories, optionToken, optionAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessoryUpdated)) {
                return false;
            }
            AccessoryUpdated accessoryUpdated = (AccessoryUpdated) other;
            return Intrinsics.m123810e(this.selectedAccessories, accessoryUpdated.selectedAccessories) && Intrinsics.m123810e(this.accessories, accessoryUpdated.accessories) && Intrinsics.m123810e(this.optionToken, accessoryUpdated.optionToken) && this.optionAction == accessoryUpdated.optionAction;
        }

        @NotNull
        public final List<Accessory> getAccessories() {
            return this.accessories;
        }

        public final EnumC52003zu getOptionAction() {
            return this.optionAction;
        }

        public final String getOptionToken() {
            return this.optionToken;
        }

        @NotNull
        public final List<String> getSelectedAccessories() {
            return this.selectedAccessories;
        }

        public int hashCode() {
            int iHashCode = ((this.selectedAccessories.hashCode() * 31) + this.accessories.hashCode()) * 31;
            String str = this.optionToken;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            EnumC52003zu enumC52003zu = this.optionAction;
            return iHashCode2 + (enumC52003zu != null ? enumC52003zu.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AccessoryUpdated(selectedAccessories=" + this.selectedAccessories + ", accessories=" + this.accessories + ", optionToken=" + this.optionToken + ", optionAction=" + this.optionAction + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessoryUpdated(@NotNull List<String> selectedAccessories, @NotNull List<Accessory> accessories, String str, EnumC52003zu enumC52003zu) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedAccessories, "selectedAccessories");
            Intrinsics.checkNotNullParameter(accessories, "accessories");
            this.selectedAccessories = selectedAccessories;
            this.accessories = accessories;
            this.optionToken = str;
            this.optionAction = enumC52003zu;
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$CommonDialogEvent;", "Lcom/expedia/cars/detail/CarDetailEvents;", "showDialog", "", "commonDialog", "Lcom/expedia/cars/data/details/CommonDialog;", "<init>", "(ZLcom/expedia/cars/data/details/CommonDialog;)V", "getShowDialog", "()Z", "getCommonDialog", "()Lcom/expedia/cars/data/details/CommonDialog;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CommonDialogEvent extends CarDetailEvents {
        public static final int $stable = 0;
        private final CommonDialog commonDialog;
        private final boolean showDialog;

        /* JADX WARN: Multi-variable type inference failed */
        public CommonDialogEvent() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ CommonDialogEvent copy$default(CommonDialogEvent commonDialogEvent, boolean z14, CommonDialog commonDialog, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = commonDialogEvent.showDialog;
            }
            if ((i14 & 2) != 0) {
                commonDialog = commonDialogEvent.commonDialog;
            }
            return commonDialogEvent.copy(z14, commonDialog);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowDialog() {
            return this.showDialog;
        }

        /* renamed from: component2, reason: from getter */
        public final CommonDialog getCommonDialog() {
            return this.commonDialog;
        }

        @NotNull
        public final CommonDialogEvent copy(boolean showDialog, CommonDialog commonDialog) {
            return new CommonDialogEvent(showDialog, commonDialog);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommonDialogEvent)) {
                return false;
            }
            CommonDialogEvent commonDialogEvent = (CommonDialogEvent) other;
            return this.showDialog == commonDialogEvent.showDialog && Intrinsics.m123810e(this.commonDialog, commonDialogEvent.commonDialog);
        }

        public final CommonDialog getCommonDialog() {
            return this.commonDialog;
        }

        public final boolean getShowDialog() {
            return this.showDialog;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.showDialog) * 31;
            CommonDialog commonDialog = this.commonDialog;
            return iHashCode + (commonDialog == null ? 0 : commonDialog.hashCode());
        }

        @NotNull
        public String toString() {
            return "CommonDialogEvent(showDialog=" + this.showDialog + ", commonDialog=" + this.commonDialog + ")";
        }

        public /* synthetic */ CommonDialogEvent(boolean z14, CommonDialog commonDialog, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : commonDialog);
        }

        public CommonDialogEvent(boolean z14, CommonDialog commonDialog) {
            super(null);
            this.showDialog = z14;
            this.commonDialog = commonDialog;
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006,"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$FetchDetails;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "triggeredOnScreenLaunch", "Lcom/expedia/cars/utils/RewardsPointSelection;", "rewardsPointSelection", "", "", "selectedAccessories", "Lmd0/zu;", "optionAction", "optionToken", "<init>", "(ZLcom/expedia/cars/utils/RewardsPointSelection;Ljava/util/List;Lmd0/zu;Ljava/lang/String;)V", "component1", "()Z", "component2", "()Lcom/expedia/cars/utils/RewardsPointSelection;", "component3", "()Ljava/util/List;", "component4", "()Lmd0/zu;", "component5", "()Ljava/lang/String;", "copy", "(ZLcom/expedia/cars/utils/RewardsPointSelection;Ljava/util/List;Lmd0/zu;Ljava/lang/String;)Lcom/expedia/cars/detail/CarDetailEvents$FetchDetails;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getTriggeredOnScreenLaunch", "Lcom/expedia/cars/utils/RewardsPointSelection;", "getRewardsPointSelection", "Ljava/util/List;", "getSelectedAccessories", "Lmd0/zu;", "getOptionAction", "Ljava/lang/String;", "getOptionToken", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FetchDetails extends CarDetailEvents {
        public static final int $stable = 0;
        private final EnumC52003zu optionAction;
        private final String optionToken;
        private final RewardsPointSelection rewardsPointSelection;
        private final List<String> selectedAccessories;
        private final boolean triggeredOnScreenLaunch;

        public FetchDetails() {
            this(false, null, null, null, null, 31, null);
        }

        public static /* synthetic */ FetchDetails copy$default(FetchDetails fetchDetails, boolean z14, RewardsPointSelection rewardsPointSelection, List list, EnumC52003zu enumC52003zu, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = fetchDetails.triggeredOnScreenLaunch;
            }
            if ((i14 & 2) != 0) {
                rewardsPointSelection = fetchDetails.rewardsPointSelection;
            }
            if ((i14 & 4) != 0) {
                list = fetchDetails.selectedAccessories;
            }
            if ((i14 & 8) != 0) {
                enumC52003zu = fetchDetails.optionAction;
            }
            if ((i14 & 16) != 0) {
                str = fetchDetails.optionToken;
            }
            String str2 = str;
            List list2 = list;
            return fetchDetails.copy(z14, rewardsPointSelection, list2, enumC52003zu, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getTriggeredOnScreenLaunch() {
            return this.triggeredOnScreenLaunch;
        }

        /* renamed from: component2, reason: from getter */
        public final RewardsPointSelection getRewardsPointSelection() {
            return this.rewardsPointSelection;
        }

        public final List<String> component3() {
            return this.selectedAccessories;
        }

        /* renamed from: component4, reason: from getter */
        public final EnumC52003zu getOptionAction() {
            return this.optionAction;
        }

        /* renamed from: component5, reason: from getter */
        public final String getOptionToken() {
            return this.optionToken;
        }

        @NotNull
        public final FetchDetails copy(boolean triggeredOnScreenLaunch, RewardsPointSelection rewardsPointSelection, List<String> selectedAccessories, EnumC52003zu optionAction, String optionToken) {
            return new FetchDetails(triggeredOnScreenLaunch, rewardsPointSelection, selectedAccessories, optionAction, optionToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FetchDetails)) {
                return false;
            }
            FetchDetails fetchDetails = (FetchDetails) other;
            return this.triggeredOnScreenLaunch == fetchDetails.triggeredOnScreenLaunch && this.rewardsPointSelection == fetchDetails.rewardsPointSelection && Intrinsics.m123810e(this.selectedAccessories, fetchDetails.selectedAccessories) && this.optionAction == fetchDetails.optionAction && Intrinsics.m123810e(this.optionToken, fetchDetails.optionToken);
        }

        public final EnumC52003zu getOptionAction() {
            return this.optionAction;
        }

        public final String getOptionToken() {
            return this.optionToken;
        }

        public final RewardsPointSelection getRewardsPointSelection() {
            return this.rewardsPointSelection;
        }

        public final List<String> getSelectedAccessories() {
            return this.selectedAccessories;
        }

        public final boolean getTriggeredOnScreenLaunch() {
            return this.triggeredOnScreenLaunch;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.triggeredOnScreenLaunch) * 31;
            RewardsPointSelection rewardsPointSelection = this.rewardsPointSelection;
            int iHashCode2 = (iHashCode + (rewardsPointSelection == null ? 0 : rewardsPointSelection.hashCode())) * 31;
            List<String> list = this.selectedAccessories;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            EnumC52003zu enumC52003zu = this.optionAction;
            int iHashCode4 = (iHashCode3 + (enumC52003zu == null ? 0 : enumC52003zu.hashCode())) * 31;
            String str = this.optionToken;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FetchDetails(triggeredOnScreenLaunch=" + this.triggeredOnScreenLaunch + ", rewardsPointSelection=" + this.rewardsPointSelection + ", selectedAccessories=" + this.selectedAccessories + ", optionAction=" + this.optionAction + ", optionToken=" + this.optionToken + ")";
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ FetchDetails(boolean r2, com.expedia.cars.utils.RewardsPointSelection r3, java.util.List r4, md0.EnumC52003zu r5, java.lang.String r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L5
                r2 = 0
            L5:
                r8 = r7 & 2
                r0 = 0
                if (r8 == 0) goto Lb
                r3 = r0
            Lb:
                r8 = r7 & 4
                if (r8 == 0) goto L10
                r4 = r0
            L10:
                r8 = r7 & 8
                if (r8 == 0) goto L15
                r5 = r0
            L15:
                r7 = r7 & 16
                if (r7 == 0) goto L20
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L26
            L20:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L26:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.detail.CarDetailEvents.FetchDetails.<init>(boolean, com.expedia.cars.utils.RewardsPointSelection, java.util.List, md0.zu, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public FetchDetails(boolean z14, RewardsPointSelection rewardsPointSelection, List<String> list, EnumC52003zu enumC52003zu, String str) {
            super(null);
            this.triggeredOnScreenLaunch = z14;
            this.rewardsPointSelection = rewardsPointSelection;
            this.selectedAccessories = list;
            this.optionAction = enumC52003zu;
            this.optionToken = str;
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$FirePrepareCheckoutMutation;", "Lcom/expedia/cars/detail/CarDetailEvents;", "offerToken", "", "priceSummary", "Lcom/expedia/cars/data/details/PriceSummary;", "reserveAction", "Lcom/expedia/cars/data/details/CarActionableItem;", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/CarActionableItem;)V", "getOfferToken", "()Ljava/lang/String;", "getPriceSummary", "()Lcom/expedia/cars/data/details/PriceSummary;", "getReserveAction", "()Lcom/expedia/cars/data/details/CarActionableItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FirePrepareCheckoutMutation extends CarDetailEvents {
        public static final int $stable = 0;
        private final String offerToken;

        @NotNull
        private final PriceSummary priceSummary;
        private final CarActionableItem reserveAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirePrepareCheckoutMutation(String str, @NotNull PriceSummary priceSummary, CarActionableItem carActionableItem) {
            super(null);
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            this.offerToken = str;
            this.priceSummary = priceSummary;
            this.reserveAction = carActionableItem;
        }

        public static /* synthetic */ FirePrepareCheckoutMutation copy$default(FirePrepareCheckoutMutation firePrepareCheckoutMutation, String str, PriceSummary priceSummary, CarActionableItem carActionableItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = firePrepareCheckoutMutation.offerToken;
            }
            if ((i14 & 2) != 0) {
                priceSummary = firePrepareCheckoutMutation.priceSummary;
            }
            if ((i14 & 4) != 0) {
                carActionableItem = firePrepareCheckoutMutation.reserveAction;
            }
            return firePrepareCheckoutMutation.copy(str, priceSummary, carActionableItem);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        /* renamed from: component3, reason: from getter */
        public final CarActionableItem getReserveAction() {
            return this.reserveAction;
        }

        @NotNull
        public final FirePrepareCheckoutMutation copy(String offerToken, @NotNull PriceSummary priceSummary, CarActionableItem reserveAction) {
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            return new FirePrepareCheckoutMutation(offerToken, priceSummary, reserveAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirePrepareCheckoutMutation)) {
                return false;
            }
            FirePrepareCheckoutMutation firePrepareCheckoutMutation = (FirePrepareCheckoutMutation) other;
            return Intrinsics.m123810e(this.offerToken, firePrepareCheckoutMutation.offerToken) && Intrinsics.m123810e(this.priceSummary, firePrepareCheckoutMutation.priceSummary) && Intrinsics.m123810e(this.reserveAction, firePrepareCheckoutMutation.reserveAction);
        }

        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        public final CarActionableItem getReserveAction() {
            return this.reserveAction;
        }

        public int hashCode() {
            String str = this.offerToken;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.priceSummary.hashCode()) * 31;
            CarActionableItem carActionableItem = this.reserveAction;
            return iHashCode + (carActionableItem != null ? carActionableItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FirePrepareCheckoutMutation(offerToken=" + this.offerToken + ", priceSummary=" + this.priceSummary + ", reserveAction=" + this.reserveAction + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$HandleAction;", "Lcom/expedia/cars/detail/CarDetailEvents;", "action", "Lcom/expedia/cars/data/details/Action;", "args", "", "<init>", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getArgs", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HandleAction extends CarDetailEvents {
        public static final int $stable = 0;

        @NotNull
        private final Action action;
        private final Object args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandleAction(@NotNull Action action, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.args = obj;
        }

        public static /* synthetic */ HandleAction copy$default(HandleAction handleAction, Action action, Object obj, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                action = handleAction.action;
            }
            if ((i14 & 2) != 0) {
                obj = handleAction.args;
            }
            return handleAction.copy(action, obj);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getArgs() {
            return this.args;
        }

        @NotNull
        public final HandleAction copy(@NotNull Action action, Object args) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new HandleAction(action, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandleAction)) {
                return false;
            }
            HandleAction handleAction = (HandleAction) other;
            return Intrinsics.m123810e(this.action, handleAction.action) && Intrinsics.m123810e(this.args, handleAction.args);
        }

        @NotNull
        public final Action getAction() {
            return this.action;
        }

        public final Object getArgs() {
            return this.args;
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            Object obj = this.args;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @NotNull
        public String toString() {
            return "HandleAction(action=" + this.action + ", args=" + this.args + ")";
        }

        public /* synthetic */ HandleAction(Action action, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(action, (i14 & 2) != 0 ? null : obj);
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$HideErrorDialogue;", "Lcom/expedia/cars/detail/CarDetailEvents;", "showErrorDialogue", "", "<init>", "(Z)V", "getShowErrorDialogue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HideErrorDialogue extends CarDetailEvents {
        public static final int $stable = 0;
        private final boolean showErrorDialogue;

        public HideErrorDialogue() {
            this(false, 1, null);
        }

        public static /* synthetic */ HideErrorDialogue copy$default(HideErrorDialogue hideErrorDialogue, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = hideErrorDialogue.showErrorDialogue;
            }
            return hideErrorDialogue.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowErrorDialogue() {
            return this.showErrorDialogue;
        }

        @NotNull
        public final HideErrorDialogue copy(boolean showErrorDialogue) {
            return new HideErrorDialogue(showErrorDialogue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideErrorDialogue) && this.showErrorDialogue == ((HideErrorDialogue) other).showErrorDialogue;
        }

        public final boolean getShowErrorDialogue() {
            return this.showErrorDialogue;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showErrorDialogue);
        }

        @NotNull
        public String toString() {
            return "HideErrorDialogue(showErrorDialogue=" + this.showErrorDialogue + ")";
        }

        public /* synthetic */ HideErrorDialogue(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }

        public HideErrorDialogue(boolean z14) {
            super(null);
            this.showErrorDialogue = z14;
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$HideNoInternetDialogue;", "Lcom/expedia/cars/detail/CarDetailEvents;", "showNoInternetDialogue", "", "<init>", "(Z)V", "getShowNoInternetDialogue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HideNoInternetDialogue extends CarDetailEvents {
        public static final int $stable = 0;
        private final boolean showNoInternetDialogue;

        public HideNoInternetDialogue() {
            this(false, 1, null);
        }

        public static /* synthetic */ HideNoInternetDialogue copy$default(HideNoInternetDialogue hideNoInternetDialogue, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = hideNoInternetDialogue.showNoInternetDialogue;
            }
            return hideNoInternetDialogue.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowNoInternetDialogue() {
            return this.showNoInternetDialogue;
        }

        @NotNull
        public final HideNoInternetDialogue copy(boolean showNoInternetDialogue) {
            return new HideNoInternetDialogue(showNoInternetDialogue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideNoInternetDialogue) && this.showNoInternetDialogue == ((HideNoInternetDialogue) other).showNoInternetDialogue;
        }

        public final boolean getShowNoInternetDialogue() {
            return this.showNoInternetDialogue;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showNoInternetDialogue);
        }

        @NotNull
        public String toString() {
            return "HideNoInternetDialogue(showNoInternetDialogue=" + this.showNoInternetDialogue + ")";
        }

        public /* synthetic */ HideNoInternetDialogue(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }

        public HideNoInternetDialogue(boolean z14) {
            super(null);
            this.showNoInternetDialogue = z14;
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$MapLinkClick;", "Lcom/expedia/cars/detail/CarDetailEvents;", "mapDetails", "Lcom/expedia/cars/data/details/CarDetailsMap;", "<init>", "(Lcom/expedia/cars/data/details/CarDetailsMap;)V", "getMapDetails", "()Lcom/expedia/cars/data/details/CarDetailsMap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class MapLinkClick extends CarDetailEvents {
        public static final int $stable = 0;
        private final CarDetailsMap mapDetails;

        public MapLinkClick(CarDetailsMap carDetailsMap) {
            super(null);
            this.mapDetails = carDetailsMap;
        }

        public static /* synthetic */ MapLinkClick copy$default(MapLinkClick mapLinkClick, CarDetailsMap carDetailsMap, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carDetailsMap = mapLinkClick.mapDetails;
            }
            return mapLinkClick.copy(carDetailsMap);
        }

        /* renamed from: component1, reason: from getter */
        public final CarDetailsMap getMapDetails() {
            return this.mapDetails;
        }

        @NotNull
        public final MapLinkClick copy(CarDetailsMap mapDetails) {
            return new MapLinkClick(mapDetails);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapLinkClick) && Intrinsics.m123810e(this.mapDetails, ((MapLinkClick) other).mapDetails);
        }

        public final CarDetailsMap getMapDetails() {
            return this.mapDetails;
        }

        public int hashCode() {
            CarDetailsMap carDetailsMap = this.mapDetails;
            if (carDetailsMap == null) {
                return 0;
            }
            return carDetailsMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapLinkClick(mapDetails=" + this.mapDetails + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$OneKey;", "Lcom/expedia/cars/detail/CarDetailEvents;", "event", "Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "<init>", "(Lcom/expedia/cars/components/oneKey/OneKeyEvents;)V", "getEvent", "()Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OneKey extends CarDetailEvents {
        public static final int $stable = 0;

        @NotNull
        private final OneKeyEvents event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneKey(@NotNull OneKeyEvents event) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
        }

        public static /* synthetic */ OneKey copy$default(OneKey oneKey, OneKeyEvents oneKeyEvents, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                oneKeyEvents = oneKey.event;
            }
            return oneKey.copy(oneKeyEvents);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final OneKeyEvents getEvent() {
            return this.event;
        }

        @NotNull
        public final OneKey copy(@NotNull OneKeyEvents event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new OneKey(event);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OneKey) && Intrinsics.m123810e(this.event, ((OneKey) other).event);
        }

        @NotNull
        public final OneKeyEvents getEvent() {
            return this.event;
        }

        public int hashCode() {
            return this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKey(event=" + this.event + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$SendAnalytics;", "Lcom/expedia/cars/detail/CarDetailEvents;", "Ltl/j;", "carAnalytics", "<init>", "(Ltl/j;)V", "component1", "()Ltl/j;", "copy", "(Ltl/j;)Lcom/expedia/cars/detail/CarDetailEvents$SendAnalytics;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getCarAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendAnalytics extends CarDetailEvents {
        public static final int $stable = 0;

        @NotNull
        private final CarAnalytics carAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendAnalytics(@NotNull CarAnalytics carAnalytics) {
            super(null);
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.carAnalytics = carAnalytics;
        }

        public static /* synthetic */ SendAnalytics copy$default(SendAnalytics sendAnalytics, CarAnalytics carAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carAnalytics = sendAnalytics.carAnalytics;
            }
            return sendAnalytics.copy(carAnalytics);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        @NotNull
        public final SendAnalytics copy(@NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            return new SendAnalytics(carAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendAnalytics) && Intrinsics.m123810e(this.carAnalytics, ((SendAnalytics) other).carAnalytics);
        }

        @NotNull
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        public int hashCode() {
            return this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendAnalytics(carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$SendClickStreamAnalytics;", "Lcom/expedia/cars/detail/CarDetailEvents;", "event", "Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;", "<init>", "(Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;)V", "getEvent", "()Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendClickStreamAnalytics extends CarDetailEvents {
        public static final int $stable = 0;

        @NotNull
        private final CarsTrackingEvent event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendClickStreamAnalytics(@NotNull CarsTrackingEvent event) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
        }

        public static /* synthetic */ SendClickStreamAnalytics copy$default(SendClickStreamAnalytics sendClickStreamAnalytics, CarsTrackingEvent carsTrackingEvent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carsTrackingEvent = sendClickStreamAnalytics.event;
            }
            return sendClickStreamAnalytics.copy(carsTrackingEvent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final CarsTrackingEvent getEvent() {
            return this.event;
        }

        @NotNull
        public final SendClickStreamAnalytics copy(@NotNull CarsTrackingEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new SendClickStreamAnalytics(event);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendClickStreamAnalytics) && Intrinsics.m123810e(this.event, ((SendClickStreamAnalytics) other).event);
        }

        @NotNull
        public final CarsTrackingEvent getEvent() {
            return this.event;
        }

        public int hashCode() {
            return this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendClickStreamAnalytics(event=" + this.event + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$ShowPriceDetails;", "Lcom/expedia/cars/detail/CarDetailEvents;", "showDetails", "", "<init>", "(Z)V", "getShowDetails", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ShowPriceDetails extends CarDetailEvents {
        public static final int $stable = 0;
        private final boolean showDetails;

        public ShowPriceDetails(boolean z14) {
            super(null);
            this.showDetails = z14;
        }

        public static /* synthetic */ ShowPriceDetails copy$default(ShowPriceDetails showPriceDetails, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = showPriceDetails.showDetails;
            }
            return showPriceDetails.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowDetails() {
            return this.showDetails;
        }

        @NotNull
        public final ShowPriceDetails copy(boolean showDetails) {
            return new ShowPriceDetails(showDetails);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowPriceDetails) && this.showDetails == ((ShowPriceDetails) other).showDetails;
        }

        public final boolean getShowDetails() {
            return this.showDetails;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showDetails);
        }

        @NotNull
        public String toString() {
            return "ShowPriceDetails(showDetails=" + this.showDetails + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailEvents$ShowRentalProtectionInfo;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "shouldShow", "Ltl/u9$d;", "dialog", "<init>", "(ZLtl/u9$d;)V", "component1", "()Z", "component2", "()Ltl/u9$d;", "copy", "(ZLtl/u9$d;)Lcom/expedia/cars/detail/CarDetailEvents$ShowRentalProtectionInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShouldShow", "Ltl/u9$d;", "getDialog", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ShowRentalProtectionInfo extends CarDetailEvents {
        public static final int $stable = 0;
        private final RentalProtectionCard.Dialog dialog;
        private final boolean shouldShow;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowRentalProtectionInfo() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ShowRentalProtectionInfo copy$default(ShowRentalProtectionInfo showRentalProtectionInfo, boolean z14, RentalProtectionCard.Dialog dialog, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = showRentalProtectionInfo.shouldShow;
            }
            if ((i14 & 2) != 0) {
                dialog = showRentalProtectionInfo.dialog;
            }
            return showRentalProtectionInfo.copy(z14, dialog);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShouldShow() {
            return this.shouldShow;
        }

        /* renamed from: component2, reason: from getter */
        public final RentalProtectionCard.Dialog getDialog() {
            return this.dialog;
        }

        @NotNull
        public final ShowRentalProtectionInfo copy(boolean shouldShow, RentalProtectionCard.Dialog dialog) {
            return new ShowRentalProtectionInfo(shouldShow, dialog);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowRentalProtectionInfo)) {
                return false;
            }
            ShowRentalProtectionInfo showRentalProtectionInfo = (ShowRentalProtectionInfo) other;
            return this.shouldShow == showRentalProtectionInfo.shouldShow && Intrinsics.m123810e(this.dialog, showRentalProtectionInfo.dialog);
        }

        public final RentalProtectionCard.Dialog getDialog() {
            return this.dialog;
        }

        public final boolean getShouldShow() {
            return this.shouldShow;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.shouldShow) * 31;
            RentalProtectionCard.Dialog dialog = this.dialog;
            return iHashCode + (dialog == null ? 0 : dialog.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShowRentalProtectionInfo(shouldShow=" + this.shouldShow + ", dialog=" + this.dialog + ")";
        }

        public /* synthetic */ ShowRentalProtectionInfo(boolean z14, RentalProtectionCard.Dialog dialog, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : dialog);
        }

        public ShowRentalProtectionInfo(boolean z14, RentalProtectionCard.Dialog dialog) {
            super(null);
            this.shouldShow = z14;
            this.dialog = dialog;
        }
    }

    public /* synthetic */ CarDetailEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CarDetailEvents() {
    }
}
