package com.expedia.cars.recommendation;

import com.expedia.cars.data.details.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CustomerRecommendationViewEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent;", "", "<init>", "()V", "SendAnalytics", "HandleAction", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent$HandleAction;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent$SendAnalytics;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CustomerRecommendationViewEvent {
    public static final int $stable = 0;

    /* compiled from: CustomerRecommendationViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent$HandleAction;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent;", "action", "Lcom/expedia/cars/data/details/Action;", "args", "", "<init>", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getArgs", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HandleAction extends CustomerRecommendationViewEvent {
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

    /* compiled from: CustomerRecommendationViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent$SendAnalytics;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent;", "Ltl/j;", "carAnalytics", "<init>", "(Ltl/j;)V", "component1", "()Ltl/j;", "copy", "(Ltl/j;)Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent$SendAnalytics;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getCarAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendAnalytics extends CustomerRecommendationViewEvent {
        public static final int $stable = CarAnalytics.f294720g;
        private final CarAnalytics carAnalytics;

        public SendAnalytics(CarAnalytics carAnalytics) {
            super(null);
            this.carAnalytics = carAnalytics;
        }

        public static /* synthetic */ SendAnalytics copy$default(SendAnalytics sendAnalytics, CarAnalytics carAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carAnalytics = sendAnalytics.carAnalytics;
            }
            return sendAnalytics.copy(carAnalytics);
        }

        /* renamed from: component1, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        @NotNull
        public final SendAnalytics copy(CarAnalytics carAnalytics) {
            return new SendAnalytics(carAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendAnalytics) && Intrinsics.m123810e(this.carAnalytics, ((SendAnalytics) other).carAnalytics);
        }

        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        public int hashCode() {
            CarAnalytics carAnalytics = this.carAnalytics;
            if (carAnalytics == null) {
                return 0;
            }
            return carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendAnalytics(carAnalytics=" + this.carAnalytics + ")";
        }
    }

    public /* synthetic */ CustomerRecommendationViewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CustomerRecommendationViewEvent() {
    }
}
