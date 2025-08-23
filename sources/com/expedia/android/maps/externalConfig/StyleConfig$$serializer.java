package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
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
import rw3.C66281s2;
import rw3.InterfaceC66254n0;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/android/maps/externalConfig/StyleConfig.$serializer", "Lrw3/n0;", "Lcom/expedia/android/maps/externalConfig/StyleConfig;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/android/maps/externalConfig/StyleConfig;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/android/maps/externalConfig/StyleConfig;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class StyleConfig$$serializer implements InterfaceC66254n0<StyleConfig> {
    public static final int $stable;

    @NotNull
    public static final StyleConfig$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        StyleConfig$$serializer styleConfig$$serializer = new StyleConfig$$serializer();
        INSTANCE = styleConfig$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.android.maps.externalConfig.StyleConfig", styleConfig$$serializer, 5);
        c66231i2.m207728p("isCompassEnabled", true);
        c66231i2.m207728p("isIndoorEnabled", true);
        c66231i2.m207728p("isUserLocationEnabled", true);
        c66231i2.m207728p("isLocationButtonEnabled", true);
        c66231i2.m207728p("isBuildingEnabled", true);
        descriptor = c66231i2;
    }

    private StyleConfig$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66228i c66228i = C66228i.f265743a;
        return new InterfaceC56343d[]{C58471a.m182808u(c66228i), C58471a.m182808u(c66228i), C58471a.m182808u(c66228i), C58471a.m182808u(c66228i), C58471a.m182808u(c66228i)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final StyleConfig deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        Boolean bool6 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            C66228i c66228i = C66228i.f265743a;
            Boolean bool7 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, c66228i, null);
            Boolean bool8 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66228i, null);
            Boolean bool9 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66228i, null);
            Boolean bool10 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66228i, null);
            bool5 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66228i, null);
            bool4 = bool10;
            i14 = 31;
            bool3 = bool9;
            bool2 = bool8;
            bool = bool7;
        } else {
            boolean z14 = true;
            int i15 = 0;
            Boolean bool11 = null;
            Boolean bool12 = null;
            Boolean bool13 = null;
            Boolean bool14 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    bool6 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66228i.f265743a, bool6);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    bool11 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66228i.f265743a, bool11);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    bool12 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66228i.f265743a, bool12);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    bool13 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66228i.f265743a, bool13);
                    i15 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    bool14 = (Boolean) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66228i.f265743a, bool14);
                    i15 |= 16;
                }
            }
            i14 = i15;
            bool = bool6;
            bool2 = bool11;
            bool3 = bool12;
            bool4 = bool13;
            bool5 = bool14;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new StyleConfig(i14, bool, bool2, bool3, bool4, bool5, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull StyleConfig value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        StyleConfig.write$Self$com_expedia_android_maps(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
