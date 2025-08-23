package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIFloatingActionButton;
import com.expedia.bookings.data.sdui.SDUIFloatingActionButton$$serializer;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams$$serializer;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.sdui.SDUIPageInfo$$serializer;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.SDUITripsSideEffect;
import com.expedia.cars.utils.Navigation;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import nw3.C56347h;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66225h1;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUITripsView.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 Z2\u00020\u0001:\u0002[ZB\u0095\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019B\u0089\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0018\u0010\u001eJ'\u0010'\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010)J\u0012\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b/\u0010.J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010)J\u0012\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010)J\u0012\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b8\u00109J¬\u0001\u0010:\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010=\u001a\u00020<HÖ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b?\u0010@J\u001a\u0010C\u001a\u00020B2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bC\u0010DR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010E\u001a\u0004\bF\u0010)R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010G\u001a\u0004\bH\u0010+R!\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010E\u001a\u0004\bI\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bK\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bL\u0010.R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bM\u0010)R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010N\u001a\u0004\bO\u00102R(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010E\u0012\u0004\bQ\u0010R\u001a\u0004\bP\u0010)R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010S\u0012\u0004\bU\u0010R\u001a\u0004\bT\u00105R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010V\u001a\u0004\bW\u00107R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010X\u001a\u0004\bY\u00109¨\u0006\\"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "elements", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "header", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "fab", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "rafBanner", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;", "prefetchOperations", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;", "status", "Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "sideEffect", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "toast", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "surveyInputInfo", "", "creationTimestamp", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIToast;Lcom/expedia/bookings/data/sdui/SDUIPageInfo;Ljava/lang/Long;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;Lcom/expedia/bookings/data/sdui/SDUIPageInfo;Ljava/lang/Long;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "component5", "component6", "component7", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;", "component8", "component9", "()Lcom/expedia/bookings/data/sdui/SDUIToast;", "component10", "()Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "component11", "()Ljava/lang/Long;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIToast;Lcom/expedia/bookings/data/sdui/SDUIPageInfo;Ljava/lang/Long;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getElements", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "getHeader", "getFab", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "getParams", "getRafBanner", "getPrefetchOperations", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;", "getStatus", "getSideEffect", "getSideEffect$annotations", "()V", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "getToast", "getToast$annotations", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", "getSurveyInputInfo", "Ljava/lang/Long;", "getCreationTimestamp", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsView {
    private final Long creationTimestamp;

    @NotNull
    private final List<SDUITripsComposableElement> elements;
    private final List<SDUIFloatingActionButton> fab;
    private final SDUITripsViewHeader header;
    private final SDUIInlineNotificationQueryParams params;
    private final List<SDUITripsPrefetchOperation> prefetchOperations;
    private final SDUIInlineNotificationQueryParams rafBanner;
    private final List<SDUITripsSideEffect> sideEffect;
    private final SDUITripsResponseStatus status;
    private final SDUIPageInfo surveyInputInfo;
    private final SDUIToast toast;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(new C56347h(Reflection.m123839c(SDUITripsComposableElement.class), new Annotation[0])), null, new C66213f(C58471a.m182808u(SDUIFloatingActionButton$$serializer.INSTANCE)), null, null, new C66213f(SDUITripsPrefetchOperation.INSTANCE.serializer()), C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUITripsResponseStatus", SDUITripsResponseStatus.values()), null, null};

    /* compiled from: SDUITripsView.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsView$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsView> serializer() {
            return SDUITripsView$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsView(int i14, List list, SDUITripsViewHeader sDUITripsViewHeader, List list2, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams2, List list3, SDUITripsResponseStatus sDUITripsResponseStatus, SDUIPageInfo sDUIPageInfo, Long l14, C66281s2 c66281s2) {
        if (127 != (i14 & 127)) {
            C66206d2.m207664a(i14, 127, SDUITripsView$$serializer.INSTANCE.getDescriptor());
        }
        this.elements = list;
        this.header = sDUITripsViewHeader;
        this.fab = list2;
        this.params = sDUIInlineNotificationQueryParams;
        this.rafBanner = sDUIInlineNotificationQueryParams2;
        this.prefetchOperations = list3;
        this.status = sDUITripsResponseStatus;
        this.sideEffect = null;
        this.toast = null;
        if ((i14 & 128) == 0) {
            this.surveyInputInfo = null;
        } else {
            this.surveyInputInfo = sDUIPageInfo;
        }
        if ((i14 & 256) == 0) {
            this.creationTimestamp = null;
        } else {
            this.creationTimestamp = l14;
        }
    }

    public static /* synthetic */ SDUITripsView copy$default(SDUITripsView sDUITripsView, List list, SDUITripsViewHeader sDUITripsViewHeader, List list2, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams2, List list3, SDUITripsResponseStatus sDUITripsResponseStatus, List list4, SDUIToast sDUIToast, SDUIPageInfo sDUIPageInfo, Long l14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUITripsView.elements;
        }
        if ((i14 & 2) != 0) {
            sDUITripsViewHeader = sDUITripsView.header;
        }
        if ((i14 & 4) != 0) {
            list2 = sDUITripsView.fab;
        }
        if ((i14 & 8) != 0) {
            sDUIInlineNotificationQueryParams = sDUITripsView.params;
        }
        if ((i14 & 16) != 0) {
            sDUIInlineNotificationQueryParams2 = sDUITripsView.rafBanner;
        }
        if ((i14 & 32) != 0) {
            list3 = sDUITripsView.prefetchOperations;
        }
        if ((i14 & 64) != 0) {
            sDUITripsResponseStatus = sDUITripsView.status;
        }
        if ((i14 & 128) != 0) {
            list4 = sDUITripsView.sideEffect;
        }
        if ((i14 & 256) != 0) {
            sDUIToast = sDUITripsView.toast;
        }
        if ((i14 & 512) != 0) {
            sDUIPageInfo = sDUITripsView.surveyInputInfo;
        }
        if ((i14 & 1024) != 0) {
            l14 = sDUITripsView.creationTimestamp;
        }
        SDUIPageInfo sDUIPageInfo2 = sDUIPageInfo;
        Long l15 = l14;
        List list5 = list4;
        SDUIToast sDUIToast2 = sDUIToast;
        List list6 = list3;
        SDUITripsResponseStatus sDUITripsResponseStatus2 = sDUITripsResponseStatus;
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams3 = sDUIInlineNotificationQueryParams2;
        List list7 = list2;
        return sDUITripsView.copy(list, sDUITripsViewHeader, list7, sDUIInlineNotificationQueryParams, sDUIInlineNotificationQueryParams3, list6, sDUITripsResponseStatus2, list5, sDUIToast2, sDUIPageInfo2, l15);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsView self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.elements);
        output.mo196987z(serialDesc, 1, SDUITripsViewHeader$$serializer.INSTANCE, self.header);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.fab);
        SDUIInlineNotificationQueryParams$$serializer sDUIInlineNotificationQueryParams$$serializer = SDUIInlineNotificationQueryParams$$serializer.INSTANCE;
        output.mo196987z(serialDesc, 3, sDUIInlineNotificationQueryParams$$serializer, self.params);
        output.mo196987z(serialDesc, 4, sDUIInlineNotificationQueryParams$$serializer, self.rafBanner);
        output.mo196987z(serialDesc, 5, interfaceC56343dArr[5], self.prefetchOperations);
        output.mo196987z(serialDesc, 6, interfaceC56343dArr[6], self.status);
        if (output.mo196960F(serialDesc, 7) || self.surveyInputInfo != null) {
            output.mo196987z(serialDesc, 7, SDUIPageInfo$$serializer.INSTANCE, self.surveyInputInfo);
        }
        if (!output.mo196960F(serialDesc, 8) && self.creationTimestamp == null) {
            return;
        }
        output.mo196987z(serialDesc, 8, C66225h1.f265738a, self.creationTimestamp);
    }

    @NotNull
    public final List<SDUITripsComposableElement> component1() {
        return this.elements;
    }

    /* renamed from: component10, reason: from getter */
    public final SDUIPageInfo getSurveyInputInfo() {
        return this.surveyInputInfo;
    }

    /* renamed from: component11, reason: from getter */
    public final Long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUITripsViewHeader getHeader() {
        return this.header;
    }

    public final List<SDUIFloatingActionButton> component3() {
        return this.fab;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIInlineNotificationQueryParams getParams() {
        return this.params;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIInlineNotificationQueryParams getRafBanner() {
        return this.rafBanner;
    }

    public final List<SDUITripsPrefetchOperation> component6() {
        return this.prefetchOperations;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUITripsResponseStatus getStatus() {
        return this.status;
    }

    public final List<SDUITripsSideEffect> component8() {
        return this.sideEffect;
    }

    /* renamed from: component9, reason: from getter */
    public final SDUIToast getToast() {
        return this.toast;
    }

    @NotNull
    public final SDUITripsView copy(@NotNull List<? extends SDUITripsComposableElement> elements, SDUITripsViewHeader header, List<SDUIFloatingActionButton> fab, SDUIInlineNotificationQueryParams params, SDUIInlineNotificationQueryParams rafBanner, List<? extends SDUITripsPrefetchOperation> prefetchOperations, SDUITripsResponseStatus status, List<SDUITripsSideEffect> sideEffect, SDUIToast toast, SDUIPageInfo surveyInputInfo, Long creationTimestamp) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new SDUITripsView(elements, header, fab, params, rafBanner, prefetchOperations, status, sideEffect, toast, surveyInputInfo, creationTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsView)) {
            return false;
        }
        SDUITripsView sDUITripsView = (SDUITripsView) other;
        return Intrinsics.m123810e(this.elements, sDUITripsView.elements) && Intrinsics.m123810e(this.header, sDUITripsView.header) && Intrinsics.m123810e(this.fab, sDUITripsView.fab) && Intrinsics.m123810e(this.params, sDUITripsView.params) && Intrinsics.m123810e(this.rafBanner, sDUITripsView.rafBanner) && Intrinsics.m123810e(this.prefetchOperations, sDUITripsView.prefetchOperations) && this.status == sDUITripsView.status && Intrinsics.m123810e(this.sideEffect, sDUITripsView.sideEffect) && Intrinsics.m123810e(this.toast, sDUITripsView.toast) && Intrinsics.m123810e(this.surveyInputInfo, sDUITripsView.surveyInputInfo) && Intrinsics.m123810e(this.creationTimestamp, sDUITripsView.creationTimestamp);
    }

    public final Long getCreationTimestamp() {
        return this.creationTimestamp;
    }

    @NotNull
    public final List<SDUITripsComposableElement> getElements() {
        return this.elements;
    }

    public final List<SDUIFloatingActionButton> getFab() {
        return this.fab;
    }

    public final SDUITripsViewHeader getHeader() {
        return this.header;
    }

    public final SDUIInlineNotificationQueryParams getParams() {
        return this.params;
    }

    public final List<SDUITripsPrefetchOperation> getPrefetchOperations() {
        return this.prefetchOperations;
    }

    public final SDUIInlineNotificationQueryParams getRafBanner() {
        return this.rafBanner;
    }

    public final List<SDUITripsSideEffect> getSideEffect() {
        return this.sideEffect;
    }

    public final SDUITripsResponseStatus getStatus() {
        return this.status;
    }

    public final SDUIPageInfo getSurveyInputInfo() {
        return this.surveyInputInfo;
    }

    public final SDUIToast getToast() {
        return this.toast;
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        SDUITripsViewHeader sDUITripsViewHeader = this.header;
        int iHashCode2 = (iHashCode + (sDUITripsViewHeader == null ? 0 : sDUITripsViewHeader.hashCode())) * 31;
        List<SDUIFloatingActionButton> list = this.fab;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams = this.params;
        int iHashCode4 = (iHashCode3 + (sDUIInlineNotificationQueryParams == null ? 0 : sDUIInlineNotificationQueryParams.hashCode())) * 31;
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams2 = this.rafBanner;
        int iHashCode5 = (iHashCode4 + (sDUIInlineNotificationQueryParams2 == null ? 0 : sDUIInlineNotificationQueryParams2.hashCode())) * 31;
        List<SDUITripsPrefetchOperation> list2 = this.prefetchOperations;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SDUITripsResponseStatus sDUITripsResponseStatus = this.status;
        int iHashCode7 = (iHashCode6 + (sDUITripsResponseStatus == null ? 0 : sDUITripsResponseStatus.hashCode())) * 31;
        List<SDUITripsSideEffect> list3 = this.sideEffect;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        SDUIToast sDUIToast = this.toast;
        int iHashCode9 = (iHashCode8 + (sDUIToast == null ? 0 : sDUIToast.hashCode())) * 31;
        SDUIPageInfo sDUIPageInfo = this.surveyInputInfo;
        int iHashCode10 = (iHashCode9 + (sDUIPageInfo == null ? 0 : sDUIPageInfo.hashCode())) * 31;
        Long l14 = this.creationTimestamp;
        return iHashCode10 + (l14 != null ? l14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsView(elements=" + this.elements + ", header=" + this.header + ", fab=" + this.fab + ", params=" + this.params + ", rafBanner=" + this.rafBanner + ", prefetchOperations=" + this.prefetchOperations + ", status=" + this.status + ", sideEffect=" + this.sideEffect + ", toast=" + this.toast + ", surveyInputInfo=" + this.surveyInputInfo + ", creationTimestamp=" + this.creationTimestamp + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUITripsView(@NotNull List<? extends SDUITripsComposableElement> elements, SDUITripsViewHeader sDUITripsViewHeader, List<SDUIFloatingActionButton> list, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams2, List<? extends SDUITripsPrefetchOperation> list2, SDUITripsResponseStatus sDUITripsResponseStatus, List<SDUITripsSideEffect> list3, SDUIToast sDUIToast, SDUIPageInfo sDUIPageInfo, Long l14) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
        this.header = sDUITripsViewHeader;
        this.fab = list;
        this.params = sDUIInlineNotificationQueryParams;
        this.rafBanner = sDUIInlineNotificationQueryParams2;
        this.prefetchOperations = list2;
        this.status = sDUITripsResponseStatus;
        this.sideEffect = list3;
        this.toast = sDUIToast;
        this.surveyInputInfo = sDUIPageInfo;
        this.creationTimestamp = l14;
    }

    public /* synthetic */ SDUITripsView(List list, SDUITripsViewHeader sDUITripsViewHeader, List list2, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams2, List list3, SDUITripsResponseStatus sDUITripsResponseStatus, List list4, SDUIToast sDUIToast, SDUIPageInfo sDUIPageInfo, Long l14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends SDUITripsComposableElement>) list, sDUITripsViewHeader, (List<SDUIFloatingActionButton>) list2, sDUIInlineNotificationQueryParams, sDUIInlineNotificationQueryParams2, (List<? extends SDUITripsPrefetchOperation>) list3, sDUITripsResponseStatus, (List<SDUITripsSideEffect>) ((i14 & 128) != 0 ? null : list4), (i14 & 256) != 0 ? null : sDUIToast, (i14 & 512) != 0 ? null : sDUIPageInfo, (i14 & 1024) != 0 ? null : l14);
    }

    public static /* synthetic */ void getSideEffect$annotations() {
    }

    public static /* synthetic */ void getToast$annotations() {
    }
}
