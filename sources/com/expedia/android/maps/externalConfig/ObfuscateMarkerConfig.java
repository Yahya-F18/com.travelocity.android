package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66199c0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u0000 (2\u00020\u0001:\u0002)(BE\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBU\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019JN\u0010\u001b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0019R3\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b'\u0010\u0019¨\u0006*"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerConfig;", "", "", "", "", "radiusInM", "Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerBackgroundConfig;", "style", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/Map;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/Map;", "component2", "copy", "(Ljava/util/Map;Ljava/util/Map;)Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerConfig;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getRadiusInM", "getStyle", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class ObfuscateMarkerConfig {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;
    private final Map<String, Double> radiusInM;
    private final Map<String, Map<String, ObfuscateMarkerBackgroundConfig>> style;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ObfuscateMarkerConfig> serializer() {
            return ObfuscateMarkerConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{new C66195b1(c66302x2, C66199c0.f265698a), new C66195b1(c66302x2, C58471a.m182808u(new C66195b1(c66302x2, ObfuscateMarkerBackgroundConfig$$serializer.INSTANCE)))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ObfuscateMarkerConfig() {
        this((Map) null, (Map) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ObfuscateMarkerConfig copy$default(ObfuscateMarkerConfig obfuscateMarkerConfig, Map map, Map map2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = obfuscateMarkerConfig.radiusInM;
        }
        if ((i14 & 2) != 0) {
            map2 = obfuscateMarkerConfig.style;
        }
        return obfuscateMarkerConfig.copy(map, map2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(ObfuscateMarkerConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.radiusInM != null) {
            output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.radiusInM);
        }
        if (!output.mo196960F(serialDesc, 1) && self.style == null) {
            return;
        }
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.style);
    }

    public final Map<String, Double> component1() {
        return this.radiusInM;
    }

    public final Map<String, Map<String, ObfuscateMarkerBackgroundConfig>> component2() {
        return this.style;
    }

    @NotNull
    public final ObfuscateMarkerConfig copy(Map<String, Double> radiusInM, Map<String, ? extends Map<String, ObfuscateMarkerBackgroundConfig>> style) {
        return new ObfuscateMarkerConfig(radiusInM, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObfuscateMarkerConfig)) {
            return false;
        }
        ObfuscateMarkerConfig obfuscateMarkerConfig = (ObfuscateMarkerConfig) other;
        return Intrinsics.m123810e(this.radiusInM, obfuscateMarkerConfig.radiusInM) && Intrinsics.m123810e(this.style, obfuscateMarkerConfig.style);
    }

    public final Map<String, Double> getRadiusInM() {
        return this.radiusInM;
    }

    public final Map<String, Map<String, ObfuscateMarkerBackgroundConfig>> getStyle() {
        return this.style;
    }

    public int hashCode() {
        Map<String, Double> map = this.radiusInM;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Map<String, ObfuscateMarkerBackgroundConfig>> map2 = this.style;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ObfuscateMarkerConfig(radiusInM=" + this.radiusInM + ", style=" + this.style + ")";
    }

    public /* synthetic */ ObfuscateMarkerConfig(int i14, Map map, Map map2, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.radiusInM = null;
        } else {
            this.radiusInM = map;
        }
        if ((i14 & 2) == 0) {
            this.style = null;
        } else {
            this.style = map2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ObfuscateMarkerConfig(Map<String, Double> map, Map<String, ? extends Map<String, ObfuscateMarkerBackgroundConfig>> map2) {
        this.radiusInM = map;
        this.style = map2;
    }

    public /* synthetic */ ObfuscateMarkerConfig(Map map, Map map2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : map, (i14 & 2) != 0 ? null : map2);
    }
}
