package com.expedia.cars.recommendation;

import com.expedia.cars.common.ViewEffect;
import com.expedia.cars.data.details.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerRecommendationViewEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;", "Lcom/expedia/cars/common/ViewEffect;", "<init>", "()V", "Navigate", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect$Navigate;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CustomerRecommendationViewEffect implements ViewEffect {
    public static final int $stable = 0;

    /* compiled from: CustomerRecommendationViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect$Navigate;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;", "action", "Lcom/expedia/cars/data/details/Action;", "args", "", "<init>", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getArgs", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Navigate extends CustomerRecommendationViewEffect {
        public static final int $stable = 8;

        @NotNull
        private final Action action;
        private final Object args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Navigate(@NotNull Action action, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.args = obj;
        }

        public static /* synthetic */ Navigate copy$default(Navigate navigate, Action action, Object obj, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                action = navigate.action;
            }
            if ((i14 & 2) != 0) {
                obj = navigate.args;
            }
            return navigate.copy(action, obj);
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
        public final Navigate copy(@NotNull Action action, Object args) {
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
            return "Navigate(action=" + this.action + ", args=" + this.args + ")";
        }
    }

    public /* synthetic */ CustomerRecommendationViewEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CustomerRecommendationViewEffect() {
    }
}
