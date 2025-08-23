package com.expedia.flights.rateDetails.messagingcard.ckoreassurance;

import a52.FlightsBadgePlacardModel;
import a52.FlightsGraphicPlacardModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CkoMessagingCardItem.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel;", "", "<init>", "()V", "Badge", "Graphic", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel$Badge;", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel$Graphic;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CkoReassuranceModel {
    public static final int $stable = 0;

    /* compiled from: CkoMessagingCardItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel$Badge;", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel;", "La52/k;", "data", "<init>", "(La52/k;)V", "component1", "()La52/k;", "copy", "(La52/k;)Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel$Badge;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La52/k;", "getData", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Badge extends CkoReassuranceModel {
        public static final int $stable = FlightsBadgePlacardModel.f1240c;

        @NotNull
        private final FlightsBadgePlacardModel data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Badge(@NotNull FlightsBadgePlacardModel data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ Badge copy$default(Badge badge, FlightsBadgePlacardModel flightsBadgePlacardModel, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                flightsBadgePlacardModel = badge.data;
            }
            return badge.copy(flightsBadgePlacardModel);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final FlightsBadgePlacardModel getData() {
            return this.data;
        }

        @NotNull
        public final Badge copy(@NotNull FlightsBadgePlacardModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Badge(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Badge) && Intrinsics.m123810e(this.data, ((Badge) other).data);
        }

        @NotNull
        public final FlightsBadgePlacardModel getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(data=" + this.data + ")";
        }
    }

    /* compiled from: CkoMessagingCardItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel$Graphic;", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel;", "La52/l;", "data", "<init>", "(La52/l;)V", "component1", "()La52/l;", "copy", "(La52/l;)Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel$Graphic;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La52/l;", "getData", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Graphic extends CkoReassuranceModel {
        public static final int $stable = FlightsGraphicPlacardModel.f1243c;

        @NotNull
        private final FlightsGraphicPlacardModel data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Graphic(@NotNull FlightsGraphicPlacardModel data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ Graphic copy$default(Graphic graphic, FlightsGraphicPlacardModel flightsGraphicPlacardModel, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                flightsGraphicPlacardModel = graphic.data;
            }
            return graphic.copy(flightsGraphicPlacardModel);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final FlightsGraphicPlacardModel getData() {
            return this.data;
        }

        @NotNull
        public final Graphic copy(@NotNull FlightsGraphicPlacardModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Graphic(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Graphic) && Intrinsics.m123810e(this.data, ((Graphic) other).data);
        }

        @NotNull
        public final FlightsGraphicPlacardModel getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(data=" + this.data + ")";
        }
    }

    public /* synthetic */ CkoReassuranceModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CkoReassuranceModel() {
    }
}
