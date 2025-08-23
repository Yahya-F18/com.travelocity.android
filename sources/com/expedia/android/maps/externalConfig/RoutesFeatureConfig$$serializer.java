package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Route;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import rw3.C66228i;
import rw3.C66231i2;
import rw3.C66249m0;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/android/maps/externalConfig/RoutesFeatureConfig.$serializer", "Lrw3/n0;", "Lcom/expedia/android/maps/externalConfig/RoutesFeatureConfig;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/android/maps/externalConfig/RoutesFeatureConfig;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/android/maps/externalConfig/RoutesFeatureConfig;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class RoutesFeatureConfig$$serializer implements InterfaceC66254n0<RoutesFeatureConfig> {
    public static final int $stable;

    @NotNull
    public static final RoutesFeatureConfig$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        RoutesFeatureConfig$$serializer routesFeatureConfig$$serializer = new RoutesFeatureConfig$$serializer();
        INSTANCE = routesFeatureConfig$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.android.maps.externalConfig.RoutesFeatureConfig", routesFeatureConfig$$serializer, 9);
        c66231i2.m207728p("lineStyle", true);
        c66231i2.m207728p("lineType", true);
        c66231i2.m207728p("color", true);
        c66231i2.m207728p("opacity", true);
        c66231i2.m207728p(OTUXParamsKeys.OT_UX_WIDTH, true);
        c66231i2.m207728p("show", true);
        c66231i2.m207728p("dashLength", true);
        c66231i2.m207728p("gapLength", true);
        c66231i2.m207728p("zIndex", true);
        descriptor = c66231i2;
    }

    private RoutesFeatureConfig$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = RoutesFeatureConfig.$childSerializers;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(interfaceC56343dArr[0]);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(interfaceC56343dArr[1]);
        InterfaceC56343d<?> interfaceC56343dM182808u3 = C58471a.m182808u(C66302x2.f265857a);
        C66249m0 c66249m0 = C66249m0.f265788a;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, interfaceC56343dM182808u2, interfaceC56343dM182808u3, c66249m0, C58471a.m182808u(c66249m0), C58471a.m182808u(C66228i.f265743a), C58471a.m182808u(c66249m0), C58471a.m182808u(c66249m0), C58471a.m182808u(c66249m0)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final RoutesFeatureConfig deserialize(@NotNull InterfaceC63335e decoder) {
        float f14;
        Float f15;
        Float f16;
        Float f17;
        Boolean bool;
        Float f18;
        String str;
        int i14;
        Route.LineStyle lineStyle;
        Route.LineType lineType;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = RoutesFeatureConfig.$childSerializers;
        int i15 = 7;
        if (interfaceC63333cMo196933c.mo196938i()) {
            Route.LineStyle lineStyle2 = (Route.LineStyle) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            Route.LineType lineType2 = (Route.LineType) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            String str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, null);
            float fMo196954z = interfaceC63333cMo196933c.mo196954z(interfaceC61517f, 3);
            C66249m0 c66249m0 = C66249m0.f265788a;
            Float f19 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66249m0, null);
            Boolean bool2 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, C66228i.f265743a, null);
            Float f24 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, c66249m0, null);
            lineType = lineType2;
            lineStyle = lineStyle2;
            f17 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, c66249m0, null);
            f16 = f24;
            bool = bool2;
            f14 = fMo196954z;
            f15 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, c66249m0, null);
            f18 = f19;
            str = str2;
            i14 = 511;
        } else {
            float fMo196954z2 = 0.0f;
            int i16 = 1;
            boolean z14 = true;
            Float f25 = null;
            Float f26 = null;
            Float f27 = null;
            Boolean bool3 = null;
            Float f28 = null;
            Route.LineStyle lineStyle3 = null;
            Route.LineType lineType3 = null;
            int i17 = 0;
            String str3 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i16 = 1;
                    case 0:
                        lineStyle3 = (Route.LineStyle) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], lineStyle3);
                        i17 |= 1;
                        i16 = 1;
                        i15 = 7;
                    case 1:
                        lineType3 = (Route.LineType) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i16, interfaceC56343dArr[i16], lineType3);
                        i17 |= 2;
                        i15 = 7;
                    case 2:
                        str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str3);
                        i17 |= 4;
                        i15 = 7;
                    case 3:
                        fMo196954z2 = interfaceC63333cMo196933c.mo196954z(interfaceC61517f, 3);
                        i17 |= 8;
                        i15 = 7;
                    case 4:
                        f28 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66249m0.f265788a, f28);
                        i17 |= 16;
                        i15 = 7;
                    case 5:
                        bool3 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, C66228i.f265743a, bool3);
                        i17 |= 32;
                        i15 = 7;
                    case 6:
                        f26 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, C66249m0.f265788a, f26);
                        i17 |= 64;
                        i15 = 7;
                    case 7:
                        f27 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66249m0.f265788a, f27);
                        i17 |= 128;
                    case 8:
                        f25 = (Float) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, C66249m0.f265788a, f25);
                        i17 |= 256;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            f14 = fMo196954z2;
            f15 = f25;
            f16 = f26;
            f17 = f27;
            bool = bool3;
            f18 = f28;
            str = str3;
            i14 = i17;
            lineStyle = lineStyle3;
            lineType = lineType3;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new RoutesFeatureConfig(i14, lineStyle, lineType, str, f14, f18, bool, f16, f17, f15, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull RoutesFeatureConfig value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        RoutesFeatureConfig.write$Self$com_expedia_android_maps(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
