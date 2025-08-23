package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import java.util.Map;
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
import rw3.C66281s2;
import rw3.InterfaceC66254n0;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/android/maps/externalConfig/FeatureConfig.$serializer", "Lrw3/n0;", "Lcom/expedia/android/maps/externalConfig/FeatureConfig;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/android/maps/externalConfig/FeatureConfig;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/android/maps/externalConfig/FeatureConfig;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class FeatureConfig$$serializer implements InterfaceC66254n0<FeatureConfig> {
    public static final int $stable;

    @NotNull
    public static final FeatureConfig$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        FeatureConfig$$serializer featureConfig$$serializer = new FeatureConfig$$serializer();
        INSTANCE = featureConfig$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.android.maps.externalConfig.FeatureConfig", featureConfig$$serializer, 12);
        c66231i2.m207728p("show", true);
        c66231i2.m207728p("markerType", true);
        c66231i2.m207728p("zIndex", true);
        c66231i2.m207728p("obfuscateMarkers", true);
        c66231i2.m207728p("actionOnClick", true);
        c66231i2.m207728p("actionOnFeatureSelect", true);
        c66231i2.m207728p("actionOnFeatureDeselect", true);
        c66231i2.m207728p("clustering", true);
        c66231i2.m207728p("threshold", true);
        c66231i2.m207728p("maxZoomForCount", true);
        c66231i2.m207728p("minZoomForDisplay", true);
        c66231i2.m207728p("popup", true);
        descriptor = c66231i2;
    }

    private FeatureConfig$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = FeatureConfig.$childSerializers;
        return new InterfaceC56343d[]{C58471a.m182808u(interfaceC56343dArr[0]), C58471a.m182808u(interfaceC56343dArr[1]), C58471a.m182808u(interfaceC56343dArr[2]), C58471a.m182808u(ObfuscateMarkerConfig$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[4]), C58471a.m182808u(interfaceC56343dArr[5]), C58471a.m182808u(interfaceC56343dArr[6]), C58471a.m182808u(interfaceC56343dArr[7]), C58471a.m182808u(interfaceC56343dArr[8]), C58471a.m182808u(interfaceC56343dArr[9]), C58471a.m182808u(interfaceC56343dArr[10]), C58471a.m182808u(PopupConfig$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final FeatureConfig deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        Map map;
        Map map2;
        PopupConfig popupConfig;
        Map map3;
        Map map4;
        Map map5;
        Map map6;
        Map map7;
        Map map8;
        ObfuscateMarkerConfig obfuscateMarkerConfig;
        Map map9;
        Map map10;
        Map map11;
        Map map12;
        Map map13;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = FeatureConfig.$childSerializers;
        Map map14 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            Map map15 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            Map map16 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            Map map17 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            ObfuscateMarkerConfig obfuscateMarkerConfig2 = (ObfuscateMarkerConfig) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, ObfuscateMarkerConfig$$serializer.INSTANCE, null);
            Map map18 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            Map map19 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            Map map20 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, interfaceC56343dArr[6], null);
            Map map21 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, interfaceC56343dArr[7], null);
            Map map22 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, interfaceC56343dArr[8], null);
            Map map23 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, interfaceC56343dArr[9], null);
            i14 = 4095;
            map6 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 10, interfaceC56343dArr[10], null);
            map = map15;
            popupConfig = (PopupConfig) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 11, PopupConfig$$serializer.INSTANCE, null);
            obfuscateMarkerConfig = obfuscateMarkerConfig2;
            map3 = map23;
            map5 = map21;
            map7 = map20;
            map2 = map19;
            map4 = map22;
            map8 = map18;
            map9 = map17;
            map10 = map16;
        } else {
            Map map24 = null;
            Map map25 = null;
            int i15 = 10;
            int i16 = 9;
            int i17 = 7;
            int i18 = 6;
            int i19 = 5;
            int i24 = 8;
            int i25 = 4;
            int i26 = 2;
            int i27 = 1;
            boolean z14 = true;
            i14 = 0;
            PopupConfig popupConfig2 = null;
            Map map26 = null;
            Map map27 = null;
            Map map28 = null;
            Map map29 = null;
            Map map30 = null;
            Map map31 = null;
            ObfuscateMarkerConfig obfuscateMarkerConfig3 = null;
            Map map32 = null;
            while (z14) {
                InterfaceC56343d[] interfaceC56343dArr2 = interfaceC56343dArr;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        map12 = map24;
                        z14 = false;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map24 = map12;
                        i27 = 1;
                        i26 = 2;
                        i25 = 4;
                        i19 = 5;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 0:
                        map12 = map24;
                        map14 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr2[0], map14);
                        i14 |= 1;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map24 = map12;
                        i27 = 1;
                        i26 = 2;
                        i25 = 4;
                        i19 = 5;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 1:
                        map24 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i27, interfaceC56343dArr2[i27], map24);
                        i14 |= 2;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i26 = 2;
                        i25 = 4;
                        i19 = 5;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 2:
                        map13 = map14;
                        map32 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i26, interfaceC56343dArr2[i26], map32);
                        i14 |= 4;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map13;
                        i25 = 4;
                        i19 = 5;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 3:
                        map13 = map14;
                        obfuscateMarkerConfig3 = (ObfuscateMarkerConfig) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, ObfuscateMarkerConfig$$serializer.INSTANCE, obfuscateMarkerConfig3);
                        i14 |= 8;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map13;
                        i25 = 4;
                        i19 = 5;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 4:
                        map31 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i25, interfaceC56343dArr2[i25], map31);
                        i14 |= 16;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i19 = 5;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 5:
                        map25 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i19, interfaceC56343dArr2[i19], map25);
                        i14 |= 32;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i18 = 6;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 6:
                        map30 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i18, interfaceC56343dArr2[i18], map30);
                        i14 |= 64;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i17 = 7;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 7:
                        map28 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i17, interfaceC56343dArr2[i17], map28);
                        i14 |= 128;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i24 = 8;
                        i16 = 9;
                        i15 = 10;
                    case 8:
                        map27 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i24, interfaceC56343dArr2[i24], map27);
                        i14 |= 256;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i16 = 9;
                        i15 = 10;
                    case 9:
                        map26 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i16, interfaceC56343dArr2[i16], map26);
                        i14 |= 512;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map14;
                        i15 = 10;
                    case 10:
                        map11 = map14;
                        map29 = (Map) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, interfaceC56343dArr2[i15], map29);
                        i14 |= 1024;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map11;
                    case 11:
                        map11 = map14;
                        popupConfig2 = (PopupConfig) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 11, PopupConfig$$serializer.INSTANCE, popupConfig2);
                        i14 |= 2048;
                        interfaceC56343dArr = interfaceC56343dArr2;
                        map14 = map11;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            map = map14;
            map2 = map25;
            popupConfig = popupConfig2;
            map3 = map26;
            map4 = map27;
            map5 = map28;
            map6 = map29;
            map7 = map30;
            map8 = map31;
            obfuscateMarkerConfig = obfuscateMarkerConfig3;
            map9 = map32;
            map10 = map24;
        }
        int i28 = i14;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new FeatureConfig(i28, map, map10, map9, obfuscateMarkerConfig, map8, map2, map7, map5, map4, map3, map6, popupConfig, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull FeatureConfig value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        FeatureConfig.write$Self$com_expedia_android_maps(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
