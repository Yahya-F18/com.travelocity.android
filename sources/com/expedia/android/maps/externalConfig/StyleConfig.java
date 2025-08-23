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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0081\b\u0018\u0000 )2\u00020\u0001:\u0002*)BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019JL\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b\u0003\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b\u0004\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b\u0005\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b\u0006\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b\u0007\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/StyleConfig;", "", "", "isCompassEnabled", "isIndoorEnabled", "isUserLocationEnabled", "isLocationButtonEnabled", "isBuildingEnabled", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/StyleConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/android/maps/externalConfig/StyleConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class StyleConfig {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean isBuildingEnabled;
    private final Boolean isCompassEnabled;
    private final Boolean isIndoorEnabled;
    private final Boolean isLocationButtonEnabled;
    private final Boolean isUserLocationEnabled;

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/StyleConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/StyleConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<StyleConfig> serializer() {
            return StyleConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public StyleConfig() {
        this((Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ StyleConfig copy$default(StyleConfig styleConfig, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = styleConfig.isCompassEnabled;
        }
        if ((i14 & 2) != 0) {
            bool2 = styleConfig.isIndoorEnabled;
        }
        if ((i14 & 4) != 0) {
            bool3 = styleConfig.isUserLocationEnabled;
        }
        if ((i14 & 8) != 0) {
            bool4 = styleConfig.isLocationButtonEnabled;
        }
        if ((i14 & 16) != 0) {
            bool5 = styleConfig.isBuildingEnabled;
        }
        Boolean bool6 = bool5;
        Boolean bool7 = bool3;
        return styleConfig.copy(bool, bool2, bool7, bool4, bool6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(StyleConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || self.isCompassEnabled != null) {
            output.mo196987z(serialDesc, 0, C66228i.f265743a, self.isCompassEnabled);
        }
        if (output.mo196960F(serialDesc, 1) || self.isIndoorEnabled != null) {
            output.mo196987z(serialDesc, 1, C66228i.f265743a, self.isIndoorEnabled);
        }
        if (output.mo196960F(serialDesc, 2) || self.isUserLocationEnabled != null) {
            output.mo196987z(serialDesc, 2, C66228i.f265743a, self.isUserLocationEnabled);
        }
        if (output.mo196960F(serialDesc, 3) || self.isLocationButtonEnabled != null) {
            output.mo196987z(serialDesc, 3, C66228i.f265743a, self.isLocationButtonEnabled);
        }
        if (!output.mo196960F(serialDesc, 4) && self.isBuildingEnabled == null) {
            return;
        }
        output.mo196987z(serialDesc, 4, C66228i.f265743a, self.isBuildingEnabled);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsCompassEnabled() {
        return this.isCompassEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsIndoorEnabled() {
        return this.isIndoorEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsUserLocationEnabled() {
        return this.isUserLocationEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsLocationButtonEnabled() {
        return this.isLocationButtonEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getIsBuildingEnabled() {
        return this.isBuildingEnabled;
    }

    @NotNull
    public final StyleConfig copy(Boolean isCompassEnabled, Boolean isIndoorEnabled, Boolean isUserLocationEnabled, Boolean isLocationButtonEnabled, Boolean isBuildingEnabled) {
        return new StyleConfig(isCompassEnabled, isIndoorEnabled, isUserLocationEnabled, isLocationButtonEnabled, isBuildingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleConfig)) {
            return false;
        }
        StyleConfig styleConfig = (StyleConfig) other;
        return Intrinsics.m123810e(this.isCompassEnabled, styleConfig.isCompassEnabled) && Intrinsics.m123810e(this.isIndoorEnabled, styleConfig.isIndoorEnabled) && Intrinsics.m123810e(this.isUserLocationEnabled, styleConfig.isUserLocationEnabled) && Intrinsics.m123810e(this.isLocationButtonEnabled, styleConfig.isLocationButtonEnabled) && Intrinsics.m123810e(this.isBuildingEnabled, styleConfig.isBuildingEnabled);
    }

    public int hashCode() {
        Boolean bool = this.isCompassEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isIndoorEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isUserLocationEnabled;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isLocationButtonEnabled;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isBuildingEnabled;
        return iHashCode4 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public final Boolean isBuildingEnabled() {
        return this.isBuildingEnabled;
    }

    public final Boolean isCompassEnabled() {
        return this.isCompassEnabled;
    }

    public final Boolean isIndoorEnabled() {
        return this.isIndoorEnabled;
    }

    public final Boolean isLocationButtonEnabled() {
        return this.isLocationButtonEnabled;
    }

    public final Boolean isUserLocationEnabled() {
        return this.isUserLocationEnabled;
    }

    @NotNull
    public String toString() {
        return "StyleConfig(isCompassEnabled=" + this.isCompassEnabled + ", isIndoorEnabled=" + this.isIndoorEnabled + ", isUserLocationEnabled=" + this.isUserLocationEnabled + ", isLocationButtonEnabled=" + this.isLocationButtonEnabled + ", isBuildingEnabled=" + this.isBuildingEnabled + ")";
    }

    public /* synthetic */ StyleConfig(int i14, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.isCompassEnabled = null;
        } else {
            this.isCompassEnabled = bool;
        }
        if ((i14 & 2) == 0) {
            this.isIndoorEnabled = null;
        } else {
            this.isIndoorEnabled = bool2;
        }
        if ((i14 & 4) == 0) {
            this.isUserLocationEnabled = null;
        } else {
            this.isUserLocationEnabled = bool3;
        }
        if ((i14 & 8) == 0) {
            this.isLocationButtonEnabled = null;
        } else {
            this.isLocationButtonEnabled = bool4;
        }
        if ((i14 & 16) == 0) {
            this.isBuildingEnabled = null;
        } else {
            this.isBuildingEnabled = bool5;
        }
    }

    public StyleConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.isCompassEnabled = bool;
        this.isIndoorEnabled = bool2;
        this.isUserLocationEnabled = bool3;
        this.isLocationButtonEnabled = bool4;
        this.isBuildingEnabled = bool5;
    }

    public /* synthetic */ StyleConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : bool2, (i14 & 4) != 0 ? null : bool3, (i14 & 8) != 0 ? null : bool4, (i14 & 16) != 0 ? null : bool5);
    }
}
