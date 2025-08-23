package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expedia.android.maps.clustering.ClusterAlgorithmSerializer;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66231i2;
import rw3.C66249m0;
import rw3.C66281s2;
import rw3.C66296w0;
import rw3.InterfaceC66254n0;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/android/maps/externalConfig/ClusterFeatureConfig.$serializer", "Lrw3/n0;", "Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class ClusterFeatureConfig$$serializer implements InterfaceC66254n0<ClusterFeatureConfig> {
    public static final int $stable;

    @NotNull
    public static final ClusterFeatureConfig$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        ClusterFeatureConfig$$serializer clusterFeatureConfig$$serializer = new ClusterFeatureConfig$$serializer();
        INSTANCE = clusterFeatureConfig$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.android.maps.externalConfig.ClusterFeatureConfig", clusterFeatureConfig$$serializer, 6);
        c66231i2.m207728p("minZoom", true);
        c66231i2.m207728p("type", true);
        c66231i2.m207728p("maxZoom", true);
        c66231i2.m207728p("minPoints", true);
        c66231i2.m207728p("maxDistance", true);
        c66231i2.m207728p("excludedQualifiers", true);
        descriptor = c66231i2;
    }

    private ClusterFeatureConfig$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = ClusterFeatureConfig.$childSerializers;
        C66249m0 c66249m0 = C66249m0.f265788a;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(c66249m0);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(c66249m0);
        C66296w0 c66296w0 = C66296w0.f265848a;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, ClusterAlgorithmSerializer.INSTANCE, interfaceC56343dM182808u2, C58471a.m182808u(c66296w0), C58471a.m182808u(c66296w0), C58471a.m182808u(interfaceC56343dArr[5])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final ClusterFeatureConfig deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        Float f14;
        ClusterAlgorithm clusterAlgorithm;
        Float f15;
        Integer num;
        Integer num2;
        Set set;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = ClusterFeatureConfig.$childSerializers;
        int i15 = 3;
        Float f16 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            C66249m0 c66249m0 = C66249m0.f265788a;
            Float f17 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, c66249m0, null);
            ClusterAlgorithm clusterAlgorithm2 = (ClusterAlgorithm) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, ClusterAlgorithmSerializer.INSTANCE, null);
            Float f18 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66249m0, null);
            C66296w0 c66296w0 = C66296w0.f265848a;
            Integer num3 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66296w0, null);
            Integer num4 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66296w0, null);
            set = (Set) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            f15 = f18;
            num = num3;
            num2 = num4;
            i14 = 63;
            clusterAlgorithm = clusterAlgorithm2;
            f14 = f17;
        } else {
            boolean z14 = true;
            int i16 = 0;
            ClusterAlgorithm clusterAlgorithm3 = null;
            Float f19 = null;
            Integer num5 = null;
            Integer num6 = null;
            Set set2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i15 = 3;
                    case 0:
                        f16 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66249m0.f265788a, f16);
                        i16 |= 1;
                        i15 = 3;
                    case 1:
                        clusterAlgorithm3 = (ClusterAlgorithm) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, ClusterAlgorithmSerializer.INSTANCE, clusterAlgorithm3);
                        i16 |= 2;
                    case 2:
                        f19 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66249m0.f265788a, f19);
                        i16 |= 4;
                    case 3:
                        num5 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66296w0.f265848a, num5);
                        i16 |= 8;
                    case 4:
                        num6 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66296w0.f265848a, num6);
                        i16 |= 16;
                    case 5:
                        set2 = (Set) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], set2);
                        i16 |= 32;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i16;
            f14 = f16;
            clusterAlgorithm = clusterAlgorithm3;
            f15 = f19;
            num = num5;
            num2 = num6;
            set = set2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new ClusterFeatureConfig(i14, f14, clusterAlgorithm, f15, num, num2, set, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull ClusterFeatureConfig value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        ClusterFeatureConfig.write$Self$com_expedia_android_maps(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
