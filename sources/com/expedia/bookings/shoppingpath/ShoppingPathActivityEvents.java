package com.expedia.bookings.shoppingpath;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathActivityEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/shoppingpath/ShoppingPathActivityEvents;", "", "<init>", "()V", "OnPreSearch", "Lcom/expedia/bookings/shoppingpath/ShoppingPathActivityEvents$OnPreSearch;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ShoppingPathActivityEvents {
    public static final int $stable = 0;

    /* compiled from: ShoppingPathActivityEvents.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/shoppingpath/ShoppingPathActivityEvents$OnPreSearch;", "Lcom/expedia/bookings/shoppingpath/ShoppingPathActivityEvents;", "Lmd0/w23;", "preSearchCriteriaInput", "<init>", "(Lmd0/w23;)V", "component1", "()Lmd0/w23;", "copy", "(Lmd0/w23;)Lcom/expedia/bookings/shoppingpath/ShoppingPathActivityEvents$OnPreSearch;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/w23;", "getPreSearchCriteriaInput", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnPreSearch extends ShoppingPathActivityEvents {
        public static final int $stable = 8;

        @NotNull
        private final PropertySearchCriteriaInput preSearchCriteriaInput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPreSearch(@NotNull PropertySearchCriteriaInput preSearchCriteriaInput) {
            super(null);
            Intrinsics.checkNotNullParameter(preSearchCriteriaInput, "preSearchCriteriaInput");
            this.preSearchCriteriaInput = preSearchCriteriaInput;
        }

        public static /* synthetic */ OnPreSearch copy$default(OnPreSearch onPreSearch, PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                propertySearchCriteriaInput = onPreSearch.preSearchCriteriaInput;
            }
            return onPreSearch.copy(propertySearchCriteriaInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PropertySearchCriteriaInput getPreSearchCriteriaInput() {
            return this.preSearchCriteriaInput;
        }

        @NotNull
        public final OnPreSearch copy(@NotNull PropertySearchCriteriaInput preSearchCriteriaInput) {
            Intrinsics.checkNotNullParameter(preSearchCriteriaInput, "preSearchCriteriaInput");
            return new OnPreSearch(preSearchCriteriaInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPreSearch) && Intrinsics.m123810e(this.preSearchCriteriaInput, ((OnPreSearch) other).preSearchCriteriaInput);
        }

        @NotNull
        public final PropertySearchCriteriaInput getPreSearchCriteriaInput() {
            return this.preSearchCriteriaInput;
        }

        public int hashCode() {
            return this.preSearchCriteriaInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPreSearch(preSearchCriteriaInput=" + this.preSearchCriteriaInput + ")";
        }
    }

    public /* synthetic */ ShoppingPathActivityEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ShoppingPathActivityEvents() {
    }
}
