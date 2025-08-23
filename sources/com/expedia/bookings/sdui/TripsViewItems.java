package com.expedia.bookings.sdui;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.sdui.SDUIPageLoadTracking;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: TripsViewItems.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0086\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016R!\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u0018R!\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b3\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b7\u0010\u001dR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b8\u0010\u0018R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\b<\u0010\"¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsViewItems;", "", "Lx43/k;", "topNav", "", "Lj23/d;", "listItems", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "fab", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "analytics", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "toast", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "sideEffects", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "surveyInputInfo", "", "creationTimestamp", "<init>", "(Lx43/k;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIPageInfo;Ljava/lang/Long;)V", "component1", "()Lx43/k;", "component2", "()Ljava/util/List;", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "component5", "()Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "component6", "component7", "()Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "component8", "()Ljava/lang/Long;", "copy", "(Lx43/k;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIPageInfo;Ljava/lang/Long;)Lcom/expedia/bookings/sdui/TripsViewItems;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lx43/k;", "getTopNav", "Ljava/util/List;", "getListItems", "getFab", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "getAnalytics", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "getToast", "getSideEffects", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "getSurveyInputInfo", "Ljava/lang/Long;", "getCreationTimestamp", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsViewItems {
    public static final int $stable = 8;
    private final SDUIPageLoadTracking analytics;
    private final Long creationTimestamp;
    private final List<TripsFabViewModel> fab;

    @NotNull
    private final List<AbstractC36062d<?>> listItems;
    private final List<TripsAction> sideEffects;
    private final SDUIPageInfo surveyInputInfo;
    private final SnackbarViewModel toast;
    private final InterfaceViewOnClickListenerC81572k topNav;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsViewItems(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, @NotNull List<? extends AbstractC36062d<?>> listItems, List<? extends TripsFabViewModel> list, SDUIPageLoadTracking sDUIPageLoadTracking, SnackbarViewModel snackbarViewModel, List<? extends TripsAction> list2, SDUIPageInfo sDUIPageInfo, Long l14) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        this.topNav = interfaceViewOnClickListenerC81572k;
        this.listItems = listItems;
        this.fab = list;
        this.analytics = sDUIPageLoadTracking;
        this.toast = snackbarViewModel;
        this.sideEffects = list2;
        this.surveyInputInfo = sDUIPageInfo;
        this.creationTimestamp = l14;
    }

    public static /* synthetic */ TripsViewItems copy$default(TripsViewItems tripsViewItems, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, List list, List list2, SDUIPageLoadTracking sDUIPageLoadTracking, SnackbarViewModel snackbarViewModel, List list3, SDUIPageInfo sDUIPageInfo, Long l14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceViewOnClickListenerC81572k = tripsViewItems.topNav;
        }
        if ((i14 & 2) != 0) {
            list = tripsViewItems.listItems;
        }
        if ((i14 & 4) != 0) {
            list2 = tripsViewItems.fab;
        }
        if ((i14 & 8) != 0) {
            sDUIPageLoadTracking = tripsViewItems.analytics;
        }
        if ((i14 & 16) != 0) {
            snackbarViewModel = tripsViewItems.toast;
        }
        if ((i14 & 32) != 0) {
            list3 = tripsViewItems.sideEffects;
        }
        if ((i14 & 64) != 0) {
            sDUIPageInfo = tripsViewItems.surveyInputInfo;
        }
        if ((i14 & 128) != 0) {
            l14 = tripsViewItems.creationTimestamp;
        }
        SDUIPageInfo sDUIPageInfo2 = sDUIPageInfo;
        Long l15 = l14;
        SnackbarViewModel snackbarViewModel2 = snackbarViewModel;
        List list4 = list3;
        return tripsViewItems.copy(interfaceViewOnClickListenerC81572k, list, list2, sDUIPageLoadTracking, snackbarViewModel2, list4, sDUIPageInfo2, l15);
    }

    /* renamed from: component1, reason: from getter */
    public final InterfaceViewOnClickListenerC81572k getTopNav() {
        return this.topNav;
    }

    @NotNull
    public final List<AbstractC36062d<?>> component2() {
        return this.listItems;
    }

    public final List<TripsFabViewModel> component3() {
        return this.fab;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIPageLoadTracking getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component5, reason: from getter */
    public final SnackbarViewModel getToast() {
        return this.toast;
    }

    public final List<TripsAction> component6() {
        return this.sideEffects;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUIPageInfo getSurveyInputInfo() {
        return this.surveyInputInfo;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    @NotNull
    public final TripsViewItems copy(InterfaceViewOnClickListenerC81572k topNav, @NotNull List<? extends AbstractC36062d<?>> listItems, List<? extends TripsFabViewModel> fab, SDUIPageLoadTracking analytics, SnackbarViewModel toast, List<? extends TripsAction> sideEffects, SDUIPageInfo surveyInputInfo, Long creationTimestamp) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        return new TripsViewItems(topNav, listItems, fab, analytics, toast, sideEffects, surveyInputInfo, creationTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsViewItems)) {
            return false;
        }
        TripsViewItems tripsViewItems = (TripsViewItems) other;
        return Intrinsics.m123810e(this.topNav, tripsViewItems.topNav) && Intrinsics.m123810e(this.listItems, tripsViewItems.listItems) && Intrinsics.m123810e(this.fab, tripsViewItems.fab) && Intrinsics.m123810e(this.analytics, tripsViewItems.analytics) && Intrinsics.m123810e(this.toast, tripsViewItems.toast) && Intrinsics.m123810e(this.sideEffects, tripsViewItems.sideEffects) && Intrinsics.m123810e(this.surveyInputInfo, tripsViewItems.surveyInputInfo) && Intrinsics.m123810e(this.creationTimestamp, tripsViewItems.creationTimestamp);
    }

    public final SDUIPageLoadTracking getAnalytics() {
        return this.analytics;
    }

    public final Long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public final List<TripsFabViewModel> getFab() {
        return this.fab;
    }

    @NotNull
    public final List<AbstractC36062d<?>> getListItems() {
        return this.listItems;
    }

    public final List<TripsAction> getSideEffects() {
        return this.sideEffects;
    }

    public final SDUIPageInfo getSurveyInputInfo() {
        return this.surveyInputInfo;
    }

    public final SnackbarViewModel getToast() {
        return this.toast;
    }

    public final InterfaceViewOnClickListenerC81572k getTopNav() {
        return this.topNav;
    }

    public int hashCode() {
        InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k = this.topNav;
        int iHashCode = (((interfaceViewOnClickListenerC81572k == null ? 0 : interfaceViewOnClickListenerC81572k.hashCode()) * 31) + this.listItems.hashCode()) * 31;
        List<TripsFabViewModel> list = this.fab;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SDUIPageLoadTracking sDUIPageLoadTracking = this.analytics;
        int iHashCode3 = (iHashCode2 + (sDUIPageLoadTracking == null ? 0 : sDUIPageLoadTracking.hashCode())) * 31;
        SnackbarViewModel snackbarViewModel = this.toast;
        int iHashCode4 = (iHashCode3 + (snackbarViewModel == null ? 0 : snackbarViewModel.hashCode())) * 31;
        List<TripsAction> list2 = this.sideEffects;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SDUIPageInfo sDUIPageInfo = this.surveyInputInfo;
        int iHashCode6 = (iHashCode5 + (sDUIPageInfo == null ? 0 : sDUIPageInfo.hashCode())) * 31;
        Long l14 = this.creationTimestamp;
        return iHashCode6 + (l14 != null ? l14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsViewItems(topNav=" + this.topNav + ", listItems=" + this.listItems + ", fab=" + this.fab + ", analytics=" + this.analytics + ", toast=" + this.toast + ", sideEffects=" + this.sideEffects + ", surveyInputInfo=" + this.surveyInputInfo + ", creationTimestamp=" + this.creationTimestamp + ")";
    }

    public /* synthetic */ TripsViewItems(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, List list, List list2, SDUIPageLoadTracking sDUIPageLoadTracking, SnackbarViewModel snackbarViewModel, List list3, SDUIPageInfo sDUIPageInfo, Long l14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceViewOnClickListenerC81572k, list, list2, sDUIPageLoadTracking, snackbarViewModel, list3, (i14 & 64) != 0 ? null : sDUIPageInfo, (i14 & 128) != 0 ? null : l14);
    }
}
