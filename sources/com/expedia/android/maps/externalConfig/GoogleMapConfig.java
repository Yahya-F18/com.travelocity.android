package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66281s2;
import rw3.C66296w0;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006*"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/GoogleMapConfig;", "", "", SpacingElement.JSON_PROPERTY_PADDING, "Lcom/expedia/android/maps/externalConfig/GoogleMapsAdditionalConfig;", "gmapsAddConfig", "<init>", "(Ljava/lang/Integer;Lcom/expedia/android/maps/externalConfig/GoogleMapsAdditionalConfig;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/Integer;Lcom/expedia/android/maps/externalConfig/GoogleMapsAdditionalConfig;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/GoogleMapConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "()Lcom/expedia/android/maps/externalConfig/GoogleMapsAdditionalConfig;", "copy", "(Ljava/lang/Integer;Lcom/expedia/android/maps/externalConfig/GoogleMapsAdditionalConfig;)Lcom/expedia/android/maps/externalConfig/GoogleMapConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getPadding", "Lcom/expedia/android/maps/externalConfig/GoogleMapsAdditionalConfig;", "getGmapsAddConfig", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class GoogleMapConfig {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final GoogleMapsAdditionalConfig gmapsAddConfig;
    private final Integer padding;

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/GoogleMapConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/GoogleMapConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<GoogleMapConfig> serializer() {
            return GoogleMapConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoogleMapConfig() {
        this((Integer) null, (GoogleMapsAdditionalConfig) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GoogleMapConfig copy$default(GoogleMapConfig googleMapConfig, Integer num, GoogleMapsAdditionalConfig googleMapsAdditionalConfig, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = googleMapConfig.padding;
        }
        if ((i14 & 2) != 0) {
            googleMapsAdditionalConfig = googleMapConfig.gmapsAddConfig;
        }
        return googleMapConfig.copy(num, googleMapsAdditionalConfig);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(GoogleMapConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || self.padding != null) {
            output.mo196987z(serialDesc, 0, C66296w0.f265848a, self.padding);
        }
        if (!output.mo196960F(serialDesc, 1) && self.gmapsAddConfig == null) {
            return;
        }
        output.mo196987z(serialDesc, 1, GoogleMapsAdditionalConfig$$serializer.INSTANCE, self.gmapsAddConfig);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getPadding() {
        return this.padding;
    }

    /* renamed from: component2, reason: from getter */
    public final GoogleMapsAdditionalConfig getGmapsAddConfig() {
        return this.gmapsAddConfig;
    }

    @NotNull
    public final GoogleMapConfig copy(Integer padding, GoogleMapsAdditionalConfig gmapsAddConfig) {
        return new GoogleMapConfig(padding, gmapsAddConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleMapConfig)) {
            return false;
        }
        GoogleMapConfig googleMapConfig = (GoogleMapConfig) other;
        return Intrinsics.m123810e(this.padding, googleMapConfig.padding) && Intrinsics.m123810e(this.gmapsAddConfig, googleMapConfig.gmapsAddConfig);
    }

    public final GoogleMapsAdditionalConfig getGmapsAddConfig() {
        return this.gmapsAddConfig;
    }

    public final Integer getPadding() {
        return this.padding;
    }

    public int hashCode() {
        Integer num = this.padding;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        GoogleMapsAdditionalConfig googleMapsAdditionalConfig = this.gmapsAddConfig;
        return iHashCode + (googleMapsAdditionalConfig != null ? googleMapsAdditionalConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GoogleMapConfig(padding=" + this.padding + ", gmapsAddConfig=" + this.gmapsAddConfig + ")";
    }

    public /* synthetic */ GoogleMapConfig(int i14, Integer num, GoogleMapsAdditionalConfig googleMapsAdditionalConfig, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.padding = null;
        } else {
            this.padding = num;
        }
        if ((i14 & 2) == 0) {
            this.gmapsAddConfig = null;
        } else {
            this.gmapsAddConfig = googleMapsAdditionalConfig;
        }
    }

    public GoogleMapConfig(Integer num, GoogleMapsAdditionalConfig googleMapsAdditionalConfig) {
        this.padding = num;
        this.gmapsAddConfig = googleMapsAdditionalConfig;
    }

    public /* synthetic */ GoogleMapConfig(Integer num, GoogleMapsAdditionalConfig googleMapsAdditionalConfig, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : googleMapsAdditionalConfig);
    }
}
