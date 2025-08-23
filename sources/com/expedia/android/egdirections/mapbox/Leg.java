package com.expedia.android.egdirections.mapbox;

import com.expedia.android.maps.BuildConfig;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66281s2;

/* compiled from: MapBoxDirectionsAPIResponse.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B#\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/android/egdirections/mapbox/Leg;", "", "<init>", "()V", "", "seen0", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "Lrw3/s2;", "serializationConstructorMarker", "(IDLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/egdirections/mapbox/Leg;Lqw3/d;Lpw3/f;)V", "write$Self", "D", "getDuration", "()D", "setDuration", "(D)V", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final class Leg {
    private double duration;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: MapBoxDirectionsAPIResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/mapbox/Leg$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/egdirections/mapbox/Leg;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<Leg> serializer() {
            return Leg$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Leg() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(Leg self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (!output.mo196960F(serialDesc, 0) && Double.compare(self.duration, MapConstants.DEFAULT_COORDINATE) == 0) {
            return;
        }
        output.mo196959E(serialDesc, 0, self.duration);
    }

    public final double getDuration() {
        return this.duration;
    }

    public final void setDuration(double d14) {
        this.duration = d14;
    }

    public /* synthetic */ Leg(int i14, double d14, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.duration = MapConstants.DEFAULT_COORDINATE;
        } else {
            this.duration = d14;
        }
    }
}
