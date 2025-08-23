package com.expedia.android.egdirections.google;

import com.expedia.android.maps.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: GoogleMapsDirectionsAPIResponse.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, m122960d2 = {"Lcom/expedia/android/egdirections/google/Routes;", "", "<init>", "()V", "", "seen0", "Lcom/expedia/android/egdirections/google/OverviewPolyline;", "overviewPolyline", "", "Lcom/expedia/android/egdirections/google/Leg;", "legs", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/android/egdirections/google/OverviewPolyline;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/egdirections/google/Routes;Lqw3/d;Lpw3/f;)V", "write$Self", "Lcom/expedia/android/egdirections/google/OverviewPolyline;", "getOverviewPolyline", "()Lcom/expedia/android/egdirections/google/OverviewPolyline;", "setOverviewPolyline", "(Lcom/expedia/android/egdirections/google/OverviewPolyline;)V", "getOverviewPolyline$annotations", "Ljava/util/List;", "getLegs", "()Ljava/util/List;", "setLegs", "(Ljava/util/List;)V", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final class Routes {
    public List<Leg> legs;
    public OverviewPolyline overviewPolyline;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(Leg$$serializer.INSTANCE)};

    /* compiled from: GoogleMapsDirectionsAPIResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/google/Routes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/egdirections/google/Routes;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<Routes> serializer() {
            return Routes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Routes() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(Routes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, OverviewPolyline$$serializer.INSTANCE, self.getOverviewPolyline());
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.getLegs());
    }

    @NotNull
    public final List<Leg> getLegs() {
        List<Leg> list = this.legs;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("legs");
        return null;
    }

    @NotNull
    public final OverviewPolyline getOverviewPolyline() {
        OverviewPolyline overviewPolyline = this.overviewPolyline;
        if (overviewPolyline != null) {
            return overviewPolyline;
        }
        Intrinsics.m123828w("overviewPolyline");
        return null;
    }

    public final void setLegs(@NotNull List<Leg> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.legs = list;
    }

    public final void setOverviewPolyline(@NotNull OverviewPolyline overviewPolyline) {
        Intrinsics.checkNotNullParameter(overviewPolyline, "<set-?>");
        this.overviewPolyline = overviewPolyline;
    }

    public /* synthetic */ Routes(int i14, OverviewPolyline overviewPolyline, List list, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, Routes$$serializer.INSTANCE.getDescriptor());
        }
        this.overviewPolyline = overviewPolyline;
        this.legs = list;
    }

    @InterfaceC56354o("overview_polyline")
    public static /* synthetic */ void getOverviewPolyline$annotations() {
    }
}
