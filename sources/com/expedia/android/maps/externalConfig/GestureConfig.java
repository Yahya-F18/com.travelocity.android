package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66228i;
import rw3.C66281s2;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0081\b\u0018\u0000 +2\u00020\u0001:\u0002,+B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J@\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0018¨\u0006-"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/GestureConfig;", "", "", "mapRotation", "mapZoom", "mapScroll", "mapTilt", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/GestureConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/android/maps/externalConfig/GestureConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getMapRotation", "getMapZoom", "getMapScroll", "getMapTilt", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class GestureConfig {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean mapRotation;
    private final Boolean mapScroll;
    private final Boolean mapTilt;
    private final Boolean mapZoom;

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/GestureConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/GestureConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<GestureConfig> serializer() {
            return GestureConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public GestureConfig() {
        this((Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ GestureConfig copy$default(GestureConfig gestureConfig, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = gestureConfig.mapRotation;
        }
        if ((i14 & 2) != 0) {
            bool2 = gestureConfig.mapZoom;
        }
        if ((i14 & 4) != 0) {
            bool3 = gestureConfig.mapScroll;
        }
        if ((i14 & 8) != 0) {
            bool4 = gestureConfig.mapTilt;
        }
        return gestureConfig.copy(bool, bool2, bool3, bool4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(GestureConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || self.mapRotation != null) {
            output.mo196987z(serialDesc, 0, C66228i.f265743a, self.mapRotation);
        }
        if (output.mo196960F(serialDesc, 1) || self.mapZoom != null) {
            output.mo196987z(serialDesc, 1, C66228i.f265743a, self.mapZoom);
        }
        if (output.mo196960F(serialDesc, 2) || self.mapScroll != null) {
            output.mo196987z(serialDesc, 2, C66228i.f265743a, self.mapScroll);
        }
        if (!output.mo196960F(serialDesc, 3) && self.mapTilt == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, C66228i.f265743a, self.mapTilt);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getMapRotation() {
        return this.mapRotation;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getMapZoom() {
        return this.mapZoom;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getMapScroll() {
        return this.mapScroll;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getMapTilt() {
        return this.mapTilt;
    }

    @NotNull
    public final GestureConfig copy(Boolean mapRotation, Boolean mapZoom, Boolean mapScroll, Boolean mapTilt) {
        return new GestureConfig(mapRotation, mapZoom, mapScroll, mapTilt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GestureConfig)) {
            return false;
        }
        GestureConfig gestureConfig = (GestureConfig) other;
        return Intrinsics.m123810e(this.mapRotation, gestureConfig.mapRotation) && Intrinsics.m123810e(this.mapZoom, gestureConfig.mapZoom) && Intrinsics.m123810e(this.mapScroll, gestureConfig.mapScroll) && Intrinsics.m123810e(this.mapTilt, gestureConfig.mapTilt);
    }

    public final Boolean getMapRotation() {
        return this.mapRotation;
    }

    public final Boolean getMapScroll() {
        return this.mapScroll;
    }

    public final Boolean getMapTilt() {
        return this.mapTilt;
    }

    public final Boolean getMapZoom() {
        return this.mapZoom;
    }

    public int hashCode() {
        Boolean bool = this.mapRotation;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.mapZoom;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.mapScroll;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.mapTilt;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GestureConfig(mapRotation=" + this.mapRotation + ", mapZoom=" + this.mapZoom + ", mapScroll=" + this.mapScroll + ", mapTilt=" + this.mapTilt + ")";
    }

    public /* synthetic */ GestureConfig(int i14, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.mapRotation = null;
        } else {
            this.mapRotation = bool;
        }
        if ((i14 & 2) == 0) {
            this.mapZoom = null;
        } else {
            this.mapZoom = bool2;
        }
        if ((i14 & 4) == 0) {
            this.mapScroll = null;
        } else {
            this.mapScroll = bool3;
        }
        if ((i14 & 8) == 0) {
            this.mapTilt = null;
        } else {
            this.mapTilt = bool4;
        }
    }

    public GestureConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.mapRotation = bool;
        this.mapZoom = bool2;
        this.mapScroll = bool3;
        this.mapTilt = bool4;
    }

    public /* synthetic */ GestureConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : bool2, (i14 & 4) != 0 ? null : bool3, (i14 & 8) != 0 ? null : bool4);
    }
}
