package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expedia.android.maps.clustering.ClusterAlgorithmSerializer;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66205d1;
import rw3.C66249m0;
import rw3.C66281s2;
import rw3.C66296w0;
import rw3.C66302x2;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u0000 ;2\u00020\u0001:\u0002<;B_\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fB]\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010#J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&Jh\u0010'\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u001f\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010 R\u001f\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b5\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b8\u0010#R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b:\u0010&¨\u0006="}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;", "", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "minZoom", "Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "type", "maxZoom", "", "minPoints", "maxDistance", "", "", "excludedQualifiers", "<init>", "(Ljava/lang/Float;Lcom/expedia/android/maps/clustering/ClusterAlgorithm;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Set;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/Float;Lcom/expedia/android/maps/clustering/ClusterAlgorithm;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Set;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/Float;", "component2", "()Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "()Ljava/util/Set;", "copy", "(Ljava/lang/Float;Lcom/expedia/android/maps/clustering/ClusterAlgorithm;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Set;)Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Float;", "getMinZoom", "Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "getType", "getMaxZoom", "Ljava/lang/Integer;", "getMinPoints", "getMaxDistance", "Ljava/util/Set;", "getExcludedQualifiers", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class ClusterFeatureConfig {
    private final Set<String> excludedQualifiers;
    private final Integer maxDistance;
    private final Float maxZoom;
    private final Integer minPoints;
    private final Float minZoom;

    @NotNull
    private final ClusterAlgorithm type;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, null, null, new C66205d1(C66302x2.f265857a)};

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ClusterFeatureConfig> serializer() {
            return ClusterFeatureConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ClusterFeatureConfig() {
        this((Float) null, (ClusterAlgorithm) null, (Float) null, (Integer) null, (Integer) null, (Set) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ClusterFeatureConfig copy$default(ClusterFeatureConfig clusterFeatureConfig, Float f14, ClusterAlgorithm clusterAlgorithm, Float f15, Integer num, Integer num2, Set set, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = clusterFeatureConfig.minZoom;
        }
        if ((i14 & 2) != 0) {
            clusterAlgorithm = clusterFeatureConfig.type;
        }
        if ((i14 & 4) != 0) {
            f15 = clusterFeatureConfig.maxZoom;
        }
        if ((i14 & 8) != 0) {
            num = clusterFeatureConfig.minPoints;
        }
        if ((i14 & 16) != 0) {
            num2 = clusterFeatureConfig.maxDistance;
        }
        if ((i14 & 32) != 0) {
            set = clusterFeatureConfig.excludedQualifiers;
        }
        Integer num3 = num2;
        Set set2 = set;
        return clusterFeatureConfig.copy(f14, clusterAlgorithm, f15, num, num3, set2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(ClusterFeatureConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.minZoom != null) {
            output.mo196987z(serialDesc, 0, C66249m0.f265788a, self.minZoom);
        }
        if (output.mo196960F(serialDesc, 1) || self.type != ClusterAlgorithm.NONE) {
            output.mo196976o(serialDesc, 1, ClusterAlgorithmSerializer.INSTANCE, self.type);
        }
        if (output.mo196960F(serialDesc, 2) || self.maxZoom != null) {
            output.mo196987z(serialDesc, 2, C66249m0.f265788a, self.maxZoom);
        }
        if (output.mo196960F(serialDesc, 3) || self.minPoints != null) {
            output.mo196987z(serialDesc, 3, C66296w0.f265848a, self.minPoints);
        }
        if (output.mo196960F(serialDesc, 4) || self.maxDistance != null) {
            output.mo196987z(serialDesc, 4, C66296w0.f265848a, self.maxDistance);
        }
        if (!output.mo196960F(serialDesc, 5) && self.excludedQualifiers == null) {
            return;
        }
        output.mo196987z(serialDesc, 5, interfaceC56343dArr[5], self.excludedQualifiers);
    }

    /* renamed from: component1, reason: from getter */
    public final Float getMinZoom() {
        return this.minZoom;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ClusterAlgorithm getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getMaxZoom() {
        return this.maxZoom;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getMinPoints() {
        return this.minPoints;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getMaxDistance() {
        return this.maxDistance;
    }

    public final Set<String> component6() {
        return this.excludedQualifiers;
    }

    @NotNull
    public final ClusterFeatureConfig copy(Float minZoom, @NotNull ClusterAlgorithm type, Float maxZoom, Integer minPoints, Integer maxDistance, Set<String> excludedQualifiers) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ClusterFeatureConfig(minZoom, type, maxZoom, minPoints, maxDistance, excludedQualifiers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClusterFeatureConfig)) {
            return false;
        }
        ClusterFeatureConfig clusterFeatureConfig = (ClusterFeatureConfig) other;
        return Intrinsics.m123810e(this.minZoom, clusterFeatureConfig.minZoom) && this.type == clusterFeatureConfig.type && Intrinsics.m123810e(this.maxZoom, clusterFeatureConfig.maxZoom) && Intrinsics.m123810e(this.minPoints, clusterFeatureConfig.minPoints) && Intrinsics.m123810e(this.maxDistance, clusterFeatureConfig.maxDistance) && Intrinsics.m123810e(this.excludedQualifiers, clusterFeatureConfig.excludedQualifiers);
    }

    public final Set<String> getExcludedQualifiers() {
        return this.excludedQualifiers;
    }

    public final Integer getMaxDistance() {
        return this.maxDistance;
    }

    public final Float getMaxZoom() {
        return this.maxZoom;
    }

    public final Integer getMinPoints() {
        return this.minPoints;
    }

    public final Float getMinZoom() {
        return this.minZoom;
    }

    @NotNull
    public final ClusterAlgorithm getType() {
        return this.type;
    }

    public int hashCode() {
        Float f14 = this.minZoom;
        int iHashCode = (((f14 == null ? 0 : f14.hashCode()) * 31) + this.type.hashCode()) * 31;
        Float f15 = this.maxZoom;
        int iHashCode2 = (iHashCode + (f15 == null ? 0 : f15.hashCode())) * 31;
        Integer num = this.minPoints;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxDistance;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Set<String> set = this.excludedQualifiers;
        return iHashCode4 + (set != null ? set.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClusterFeatureConfig(minZoom=" + this.minZoom + ", type=" + this.type + ", maxZoom=" + this.maxZoom + ", minPoints=" + this.minPoints + ", maxDistance=" + this.maxDistance + ", excludedQualifiers=" + this.excludedQualifiers + ")";
    }

    public /* synthetic */ ClusterFeatureConfig(int i14, Float f14, ClusterAlgorithm clusterAlgorithm, Float f15, Integer num, Integer num2, Set set, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.minZoom = null;
        } else {
            this.minZoom = f14;
        }
        if ((i14 & 2) == 0) {
            this.type = ClusterAlgorithm.NONE;
        } else {
            this.type = clusterAlgorithm;
        }
        if ((i14 & 4) == 0) {
            this.maxZoom = null;
        } else {
            this.maxZoom = f15;
        }
        if ((i14 & 8) == 0) {
            this.minPoints = null;
        } else {
            this.minPoints = num;
        }
        if ((i14 & 16) == 0) {
            this.maxDistance = null;
        } else {
            this.maxDistance = num2;
        }
        if ((i14 & 32) == 0) {
            this.excludedQualifiers = null;
        } else {
            this.excludedQualifiers = set;
        }
    }

    public ClusterFeatureConfig(Float f14, @NotNull ClusterAlgorithm type, Float f15, Integer num, Integer num2, Set<String> set) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.minZoom = f14;
        this.type = type;
        this.maxZoom = f15;
        this.minPoints = num;
        this.maxDistance = num2;
        this.excludedQualifiers = set;
    }

    public /* synthetic */ ClusterFeatureConfig(Float f14, ClusterAlgorithm clusterAlgorithm, Float f15, Integer num, Integer num2, Set set, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : f14, (i14 & 2) != 0 ? ClusterAlgorithm.NONE : clusterAlgorithm, (i14 & 4) != 0 ? null : f15, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : num2, (i14 & 32) != 0 ? null : set);
    }
}
