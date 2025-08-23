package com.expedia.cars.dropoff;

import com.expedia.cars.common.ViewEvent;
import com.expedia.cars.data.details.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;
import tl.CarOfferCard;

/* compiled from: DropOffSelectionViewState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "Lcom/expedia/cars/common/ViewEvent;", "<init>", "()V", "FetchDropOffData", "HandleAction", "ViewMap", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$FetchDropOffData;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$HandleAction;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$ViewMap;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class DropOffSelectionViewEvents implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: DropOffSelectionViewState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$FetchDropOffData;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "Ltl/c3$f;", "infoSiteUrl", "<init>", "(Ltl/c3$f;)V", "component1", "()Ltl/c3$f;", "copy", "(Ltl/c3$f;)Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$FetchDropOffData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/c3$f;", "getInfoSiteUrl", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FetchDropOffData extends DropOffSelectionViewEvents {
        public static final int $stable = CarOfferCard.InfositeURL.f294371c;
        private final CarOfferCard.InfositeURL infoSiteUrl;

        public FetchDropOffData(CarOfferCard.InfositeURL infositeURL) {
            super(null);
            this.infoSiteUrl = infositeURL;
        }

        public static /* synthetic */ FetchDropOffData copy$default(FetchDropOffData fetchDropOffData, CarOfferCard.InfositeURL infositeURL, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                infositeURL = fetchDropOffData.infoSiteUrl;
            }
            return fetchDropOffData.copy(infositeURL);
        }

        /* renamed from: component1, reason: from getter */
        public final CarOfferCard.InfositeURL getInfoSiteUrl() {
            return this.infoSiteUrl;
        }

        @NotNull
        public final FetchDropOffData copy(CarOfferCard.InfositeURL infoSiteUrl) {
            return new FetchDropOffData(infoSiteUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FetchDropOffData) && Intrinsics.m123810e(this.infoSiteUrl, ((FetchDropOffData) other).infoSiteUrl);
        }

        public final CarOfferCard.InfositeURL getInfoSiteUrl() {
            return this.infoSiteUrl;
        }

        public int hashCode() {
            CarOfferCard.InfositeURL infositeURL = this.infoSiteUrl;
            if (infositeURL == null) {
                return 0;
            }
            return infositeURL.hashCode();
        }

        @NotNull
        public String toString() {
            return "FetchDropOffData(infoSiteUrl=" + this.infoSiteUrl + ")";
        }
    }

    /* compiled from: DropOffSelectionViewState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$HandleAction;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "action", "Lcom/expedia/cars/data/details/Action;", "args", "", "<init>", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getArgs", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HandleAction extends DropOffSelectionViewEvents {
        public static final int $stable = 8;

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

    /* compiled from: DropOffSelectionViewState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$ViewMap;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "Ltl/j;", "carAnalytics", "", "vendorLocationId", "<init>", "(Ltl/j;Ljava/lang/String;)V", "component1", "()Ltl/j;", "component2", "()Ljava/lang/String;", "copy", "(Ltl/j;Ljava/lang/String;)Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$ViewMap;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getCarAnalytics", "Ljava/lang/String;", "getVendorLocationId", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ViewMap extends DropOffSelectionViewEvents {
        public static final int $stable = CarAnalytics.f294720g;
        private final CarAnalytics carAnalytics;
        private final String vendorLocationId;

        public ViewMap(CarAnalytics carAnalytics, String str) {
            super(null);
            this.carAnalytics = carAnalytics;
            this.vendorLocationId = str;
        }

        public static /* synthetic */ ViewMap copy$default(ViewMap viewMap, CarAnalytics carAnalytics, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carAnalytics = viewMap.carAnalytics;
            }
            if ((i14 & 2) != 0) {
                str = viewMap.vendorLocationId;
            }
            return viewMap.copy(carAnalytics, str);
        }

        /* renamed from: component1, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        /* renamed from: component2, reason: from getter */
        public final String getVendorLocationId() {
            return this.vendorLocationId;
        }

        @NotNull
        public final ViewMap copy(CarAnalytics carAnalytics, String vendorLocationId) {
            return new ViewMap(carAnalytics, vendorLocationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewMap)) {
                return false;
            }
            ViewMap viewMap = (ViewMap) other;
            return Intrinsics.m123810e(this.carAnalytics, viewMap.carAnalytics) && Intrinsics.m123810e(this.vendorLocationId, viewMap.vendorLocationId);
        }

        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        public final String getVendorLocationId() {
            return this.vendorLocationId;
        }

        public int hashCode() {
            CarAnalytics carAnalytics = this.carAnalytics;
            int iHashCode = (carAnalytics == null ? 0 : carAnalytics.hashCode()) * 31;
            String str = this.vendorLocationId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ViewMap(carAnalytics=" + this.carAnalytics + ", vendorLocationId=" + this.vendorLocationId + ")";
        }
    }

    public /* synthetic */ DropOffSelectionViewEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DropOffSelectionViewEvents() {
    }
}
