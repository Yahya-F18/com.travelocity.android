package com.expedia.android.maps.externalConfig;

import com.expedia.android.egdirections.ModeOfTravel;
import com.expedia.android.egdirections.ModeOfTravelSerializer;
import com.expedia.android.maps.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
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
import rw3.C66281s2;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u0018\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0017¨\u0006'"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/RoutesConfig;", "", "", "Lcom/expedia/android/egdirections/ModeOfTravel;", "Lcom/expedia/android/maps/externalConfig/RoutesFeatureConfig;", "style", "<init>", "(Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$com_expedia_android_maps", "(Lcom/expedia/android/maps/externalConfig/RoutesConfig;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lcom/expedia/android/maps/externalConfig/RoutesConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getStyle", "Companion", "$serializer", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class RoutesConfig {

    @NotNull
    private final Map<ModeOfTravel, RoutesFeatureConfig> style;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66195b1(ModeOfTravelSerializer.INSTANCE, RoutesFeatureConfig$$serializer.INSTANCE)};

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/RoutesConfig$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/android/maps/externalConfig/RoutesConfig;", "serializer", "()Lnw3/d;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<RoutesConfig> serializer() {
            return RoutesConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoutesConfig() {
        this((Map) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoutesConfig copy$default(RoutesConfig routesConfig, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = routesConfig.style;
        }
        return routesConfig.copy(map);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_expedia_android_maps(RoutesConfig self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (!output.mo196960F(serialDesc, 0) && Intrinsics.m123810e(self.style, C41077t.m123590j())) {
            return;
        }
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.style);
    }

    @NotNull
    public final Map<ModeOfTravel, RoutesFeatureConfig> component1() {
        return this.style;
    }

    @NotNull
    public final RoutesConfig copy(@NotNull Map<ModeOfTravel, RoutesFeatureConfig> style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new RoutesConfig(style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RoutesConfig) && Intrinsics.m123810e(this.style, ((RoutesConfig) other).style);
    }

    @NotNull
    public final Map<ModeOfTravel, RoutesFeatureConfig> getStyle() {
        return this.style;
    }

    public int hashCode() {
        return this.style.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesConfig(style=" + this.style + ")";
    }

    public /* synthetic */ RoutesConfig(int i14, Map map, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.style = C41077t.m123590j();
        } else {
            this.style = map;
        }
    }

    public RoutesConfig(@NotNull Map<ModeOfTravel, RoutesFeatureConfig> style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
    }

    public /* synthetic */ RoutesConfig(Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41077t.m123590j() : map);
    }
}
