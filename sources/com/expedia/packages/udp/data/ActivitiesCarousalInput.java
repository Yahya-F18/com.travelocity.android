package com.expedia.packages.udp.data;

import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.util.List;
import jh1.EnumC36643j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivityXsellTravelerInfoInput;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitiesCarousalInput.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ^\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0014R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001c¨\u00065"}, m122960d2 = {"Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;", "", "Lmd0/d1;", "dateRange", "Lmd0/e1;", "destination", "", "Lmd0/d3;", "selectedOffers", "Ljh1/j;", CarouselElement.JSON_PROPERTY_CAROUSEL_TYPE, "Lmd0/fc0;", "selectedDate", "Lmd0/m5;", "travelersInfoInput", "<init>", "(Lmd0/d1;Lmd0/e1;Ljava/util/List;Ljh1/j;Lmd0/fc0;Lmd0/m5;)V", "component1", "()Lmd0/d1;", "component2", "()Lmd0/e1;", "component3", "()Ljava/util/List;", "component4", "()Ljh1/j;", "component5", "()Lmd0/fc0;", "component6", "()Lmd0/m5;", "copy", "(Lmd0/d1;Lmd0/e1;Ljava/util/List;Ljh1/j;Lmd0/fc0;Lmd0/m5;)Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/d1;", "getDateRange", "Lmd0/e1;", "getDestination", "Ljava/util/List;", "getSelectedOffers", "Ljh1/j;", "getCarouselType", "Lmd0/fc0;", "getSelectedDate", "Lmd0/m5;", "getTravelersInfoInput", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ActivitiesCarousalInput {
    public static final int $stable = 8;
    private final EnumC36643j carouselType;
    private final ActivityDateRangeInput dateRange;
    private final ActivityDestinationInput destination;
    private final DateInput selectedDate;
    private final List<ActivityOfferNaturalKeyInput> selectedOffers;
    private final ActivityXsellTravelerInfoInput travelersInfoInput;

    public ActivitiesCarousalInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ActivitiesCarousalInput copy$default(ActivitiesCarousalInput activitiesCarousalInput, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, List list, EnumC36643j enumC36643j, DateInput dateInput, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            activityDateRangeInput = activitiesCarousalInput.dateRange;
        }
        if ((i14 & 2) != 0) {
            activityDestinationInput = activitiesCarousalInput.destination;
        }
        if ((i14 & 4) != 0) {
            list = activitiesCarousalInput.selectedOffers;
        }
        if ((i14 & 8) != 0) {
            enumC36643j = activitiesCarousalInput.carouselType;
        }
        if ((i14 & 16) != 0) {
            dateInput = activitiesCarousalInput.selectedDate;
        }
        if ((i14 & 32) != 0) {
            activityXsellTravelerInfoInput = activitiesCarousalInput.travelersInfoInput;
        }
        DateInput dateInput2 = dateInput;
        ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput2 = activityXsellTravelerInfoInput;
        return activitiesCarousalInput.copy(activityDateRangeInput, activityDestinationInput, list, enumC36643j, dateInput2, activityXsellTravelerInfoInput2);
    }

    /* renamed from: component1, reason: from getter */
    public final ActivityDateRangeInput getDateRange() {
        return this.dateRange;
    }

    /* renamed from: component2, reason: from getter */
    public final ActivityDestinationInput getDestination() {
        return this.destination;
    }

    public final List<ActivityOfferNaturalKeyInput> component3() {
        return this.selectedOffers;
    }

    /* renamed from: component4, reason: from getter */
    public final EnumC36643j getCarouselType() {
        return this.carouselType;
    }

    /* renamed from: component5, reason: from getter */
    public final DateInput getSelectedDate() {
        return this.selectedDate;
    }

    /* renamed from: component6, reason: from getter */
    public final ActivityXsellTravelerInfoInput getTravelersInfoInput() {
        return this.travelersInfoInput;
    }

    @NotNull
    public final ActivitiesCarousalInput copy(ActivityDateRangeInput dateRange, ActivityDestinationInput destination, List<ActivityOfferNaturalKeyInput> selectedOffers, EnumC36643j carouselType, DateInput selectedDate, ActivityXsellTravelerInfoInput travelersInfoInput) {
        return new ActivitiesCarousalInput(dateRange, destination, selectedOffers, carouselType, selectedDate, travelersInfoInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivitiesCarousalInput)) {
            return false;
        }
        ActivitiesCarousalInput activitiesCarousalInput = (ActivitiesCarousalInput) other;
        return Intrinsics.m123810e(this.dateRange, activitiesCarousalInput.dateRange) && Intrinsics.m123810e(this.destination, activitiesCarousalInput.destination) && Intrinsics.m123810e(this.selectedOffers, activitiesCarousalInput.selectedOffers) && this.carouselType == activitiesCarousalInput.carouselType && Intrinsics.m123810e(this.selectedDate, activitiesCarousalInput.selectedDate) && Intrinsics.m123810e(this.travelersInfoInput, activitiesCarousalInput.travelersInfoInput);
    }

    public final EnumC36643j getCarouselType() {
        return this.carouselType;
    }

    public final ActivityDateRangeInput getDateRange() {
        return this.dateRange;
    }

    public final ActivityDestinationInput getDestination() {
        return this.destination;
    }

    public final DateInput getSelectedDate() {
        return this.selectedDate;
    }

    public final List<ActivityOfferNaturalKeyInput> getSelectedOffers() {
        return this.selectedOffers;
    }

    public final ActivityXsellTravelerInfoInput getTravelersInfoInput() {
        return this.travelersInfoInput;
    }

    public int hashCode() {
        ActivityDateRangeInput activityDateRangeInput = this.dateRange;
        int iHashCode = (activityDateRangeInput == null ? 0 : activityDateRangeInput.hashCode()) * 31;
        ActivityDestinationInput activityDestinationInput = this.destination;
        int iHashCode2 = (iHashCode + (activityDestinationInput == null ? 0 : activityDestinationInput.hashCode())) * 31;
        List<ActivityOfferNaturalKeyInput> list = this.selectedOffers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        EnumC36643j enumC36643j = this.carouselType;
        int iHashCode4 = (iHashCode3 + (enumC36643j == null ? 0 : enumC36643j.hashCode())) * 31;
        DateInput dateInput = this.selectedDate;
        int iHashCode5 = (iHashCode4 + (dateInput == null ? 0 : dateInput.hashCode())) * 31;
        ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput = this.travelersInfoInput;
        return iHashCode5 + (activityXsellTravelerInfoInput != null ? activityXsellTravelerInfoInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivitiesCarousalInput(dateRange=" + this.dateRange + ", destination=" + this.destination + ", selectedOffers=" + this.selectedOffers + ", carouselType=" + this.carouselType + ", selectedDate=" + this.selectedDate + ", travelersInfoInput=" + this.travelersInfoInput + ")";
    }

    public ActivitiesCarousalInput(ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, List<ActivityOfferNaturalKeyInput> list, EnumC36643j enumC36643j, DateInput dateInput, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput) {
        this.dateRange = activityDateRangeInput;
        this.destination = activityDestinationInput;
        this.selectedOffers = list;
        this.carouselType = enumC36643j;
        this.selectedDate = dateInput;
        this.travelersInfoInput = activityXsellTravelerInfoInput;
    }

    public /* synthetic */ ActivitiesCarousalInput(ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, List list, EnumC36643j enumC36643j, DateInput dateInput, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : activityDateRangeInput, (i14 & 2) != 0 ? null : activityDestinationInput, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? null : enumC36643j, (i14 & 16) != 0 ? null : dateInput, (i14 & 32) != 0 ? null : activityXsellTravelerInfoInput);
    }
}
