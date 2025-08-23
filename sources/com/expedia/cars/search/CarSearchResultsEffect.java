package com.expedia.cars.search;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.common.ViewEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAction;

/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/search/CarSearchResultsEffect;", "Lcom/expedia/cars/common/ViewEffect;", "<init>", "()V", "Navigate", "UserInactivityToast", "Lcom/expedia/cars/search/CarSearchResultsEffect$Navigate;", "Lcom/expedia/cars/search/CarSearchResultsEffect$UserInactivityToast;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarSearchResultsEffect implements ViewEffect {
    public static final int $stable = 0;

    /* compiled from: CarSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/cars/search/CarSearchResultsEffect$Navigate;", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "Ltl/a;", "action", "", "args", "<init>", "(Ltl/a;Ljava/lang/Object;)V", "component1", "()Ltl/a;", "component2", "()Ljava/lang/Object;", "copy", "(Ltl/a;Ljava/lang/Object;)Lcom/expedia/cars/search/CarSearchResultsEffect$Navigate;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/a;", "getAction", "Ljava/lang/Object;", "getArgs", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Navigate extends CarSearchResultsEffect {
        public static final int $stable = 0;

        @NotNull
        private final CarAction action;
        private final Object args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Navigate(@NotNull CarAction action, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.args = obj;
        }

        public static /* synthetic */ Navigate copy$default(Navigate navigate, CarAction carAction, Object obj, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                carAction = navigate.action;
            }
            if ((i14 & 2) != 0) {
                obj = navigate.args;
            }
            return navigate.copy(carAction, obj);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final CarAction getAction() {
            return this.action;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getArgs() {
            return this.args;
        }

        @NotNull
        public final Navigate copy(@NotNull CarAction action, Object args) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Navigate(action, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigate)) {
                return false;
            }
            Navigate navigate = (Navigate) other;
            return Intrinsics.m123810e(this.action, navigate.action) && Intrinsics.m123810e(this.args, navigate.args);
        }

        @NotNull
        public final CarAction getAction() {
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
            return "Navigate(action=" + this.action + ", args=" + this.args + ")";
        }

        public /* synthetic */ Navigate(CarAction carAction, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(carAction, (i14 & 2) != 0 ? null : obj);
        }
    }

    /* compiled from: CarSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/search/CarSearchResultsEffect$UserInactivityToast;", "Lcom/expedia/cars/search/CarSearchResultsEffect;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UserInactivityToast extends CarSearchResultsEffect {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserInactivityToast(@NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ UserInactivityToast copy$default(UserInactivityToast userInactivityToast, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = userInactivityToast.message;
            }
            return userInactivityToast.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final UserInactivityToast copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new UserInactivityToast(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserInactivityToast) && Intrinsics.m123810e(this.message, ((UserInactivityToast) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserInactivityToast(message=" + this.message + ")";
        }
    }

    public /* synthetic */ CarSearchResultsEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CarSearchResultsEffect() {
    }
}
