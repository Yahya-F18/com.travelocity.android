package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ActionOnClusterClickSerializer;
import java.util.List;
import java.util.Map;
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
import rw3.C66195b1;
import rw3.C66213f;
import rw3.C66249m0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u0000 )2\u00020\u0001:\u0002*)B=\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJF\u0010\u001c\u001a\u00020\u00002\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R+\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u001aR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b(\u0010\u001a¨\u0006+"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;", "", "", "", "", "Lcom/expedia/android/maps/clustering/ActionOnClusterClick;", "actionOnClick", "", "zIndex", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/Map;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/Map;", "component2", "copy", "(Ljava/util/Map;Ljava/util/Map;)Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getActionOnClick", "getZIndex", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class ClusterActionConfig {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;
    private final Map<String, List<ActionOnClusterClick>> actionOnClick;
    private final Map<String, Float> zIndex;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ClusterActionConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ClusterActionConfig> serializer() {
            return ClusterActionConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{new C66195b1(c66302x2, new C66213f(ActionOnClusterClickSerializer.INSTANCE)), new C66195b1(c66302x2, C66249m0.f265788a)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClusterActionConfig() {
        this((Map) null, (Map) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClusterActionConfig copy$default(ClusterActionConfig clusterActionConfig, Map map, Map map2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = clusterActionConfig.actionOnClick;
        }
        if ((i14 & 2) != 0) {
            map2 = clusterActionConfig.zIndex;
        }
        return clusterActionConfig.copy(map, map2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(ClusterActionConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.actionOnClick != null) {
            output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.actionOnClick);
        }
        if (!output.mo196960F(serialDesc, 1) && self.zIndex == null) {
            return;
        }
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.zIndex);
    }

    public final Map<String, List<ActionOnClusterClick>> component1() {
        return this.actionOnClick;
    }

    public final Map<String, Float> component2() {
        return this.zIndex;
    }

    @NotNull
    public final ClusterActionConfig copy(Map<String, ? extends List<? extends ActionOnClusterClick>> actionOnClick, Map<String, Float> zIndex) {
        return new ClusterActionConfig(actionOnClick, zIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClusterActionConfig)) {
            return false;
        }
        ClusterActionConfig clusterActionConfig = (ClusterActionConfig) other;
        return Intrinsics.m123810e(this.actionOnClick, clusterActionConfig.actionOnClick) && Intrinsics.m123810e(this.zIndex, clusterActionConfig.zIndex);
    }

    public final Map<String, List<ActionOnClusterClick>> getActionOnClick() {
        return this.actionOnClick;
    }

    public final Map<String, Float> getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        Map<String, List<ActionOnClusterClick>> map = this.actionOnClick;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Float> map2 = this.zIndex;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClusterActionConfig(actionOnClick=" + this.actionOnClick + ", zIndex=" + this.zIndex + ")";
    }

    public /* synthetic */ ClusterActionConfig(int i14, Map map, Map map2, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.actionOnClick = null;
        } else {
            this.actionOnClick = map;
        }
        if ((i14 & 2) == 0) {
            this.zIndex = null;
        } else {
            this.zIndex = map2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClusterActionConfig(Map<String, ? extends List<? extends ActionOnClusterClick>> map, Map<String, Float> map2) {
        this.actionOnClick = map;
        this.zIndex = map2;
    }

    public /* synthetic */ ClusterActionConfig(Map map, Map map2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : map, (i14 & 2) != 0 ? null : map2);
    }
}
