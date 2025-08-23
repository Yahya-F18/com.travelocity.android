package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.apollographql.type.TextWeight;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIGraphic$$serializer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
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
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: PriceLineText.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/pricepresentation/PriceLineText.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/pricepresentation/PriceLineText;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class PriceLineText$$serializer implements InterfaceC66254n0<PriceLineText> {

    @NotNull
    public static final PriceLineText$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        PriceLineText$$serializer priceLineText$$serializer = new PriceLineText$$serializer();
        INSTANCE = priceLineText$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.pricepresentation.PriceLineText", priceLineText$$serializer, 6);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p("theme", false);
        c66231i2.m207728p(TextElement.JSON_PROPERTY_WEIGHT, false);
        c66231i2.m207728p("additionalInfo", false);
        c66231i2.m207728p("additionalInformation", true);
        c66231i2.m207728p("graphic", false);
        descriptor = c66231i2;
    }

    private PriceLineText$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = PriceLineText.$childSerializers;
        return new InterfaceC56343d[]{C66302x2.f265857a, C58471a.m182808u(interfaceC56343dArr[1]), C58471a.m182808u(interfaceC56343dArr[2]), C58471a.m182808u(AdditionalInformation$$serializer.INSTANCE), C58471a.m182808u(PriceAdditionalInformationItem$$serializer.INSTANCE), C58471a.m182808u(SDUIGraphic$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final PriceLineText deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        TextTheme textTheme;
        TextWeight textWeight;
        AdditionalInformation additionalInformation;
        PriceAdditionalInformationItem priceAdditionalInformationItem;
        SDUIGraphic sDUIGraphic;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = PriceLineText.$childSerializers;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            TextTheme textTheme2 = (TextTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            TextWeight textWeight2 = (TextWeight) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            AdditionalInformation additionalInformation2 = (AdditionalInformation) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, AdditionalInformation$$serializer.INSTANCE, null);
            PriceAdditionalInformationItem priceAdditionalInformationItem2 = (PriceAdditionalInformationItem) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, PriceAdditionalInformationItem$$serializer.INSTANCE, null);
            textWeight = textWeight2;
            str = strMo196948s2;
            sDUIGraphic = (SDUIGraphic) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIGraphic$$serializer.INSTANCE, null);
            additionalInformation = additionalInformation2;
            priceAdditionalInformationItem = priceAdditionalInformationItem2;
            i14 = 63;
            textTheme = textTheme2;
        } else {
            boolean z14 = true;
            int i15 = 0;
            TextTheme textTheme3 = null;
            TextWeight textWeight3 = null;
            AdditionalInformation additionalInformation3 = null;
            PriceAdditionalInformationItem priceAdditionalInformationItem3 = null;
            SDUIGraphic sDUIGraphic2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        continue;
                    case 0:
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i15 |= 1;
                        continue;
                    case 1:
                        textTheme3 = (TextTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], textTheme3);
                        i15 |= 2;
                        break;
                    case 2:
                        textWeight3 = (TextWeight) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], textWeight3);
                        i15 |= 4;
                        break;
                    case 3:
                        additionalInformation3 = (AdditionalInformation) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, AdditionalInformation$$serializer.INSTANCE, additionalInformation3);
                        i15 |= 8;
                        break;
                    case 4:
                        priceAdditionalInformationItem3 = (PriceAdditionalInformationItem) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, PriceAdditionalInformationItem$$serializer.INSTANCE, priceAdditionalInformationItem3);
                        i15 |= 16;
                        break;
                    case 5:
                        sDUIGraphic2 = (SDUIGraphic) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIGraphic$$serializer.INSTANCE, sDUIGraphic2);
                        i15 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i15;
            str = strMo196948s;
            textTheme = textTheme3;
            textWeight = textWeight3;
            additionalInformation = additionalInformation3;
            priceAdditionalInformationItem = priceAdditionalInformationItem3;
            sDUIGraphic = sDUIGraphic2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new PriceLineText(i14, str, textTheme, textWeight, additionalInformation, priceAdditionalInformationItem, sDUIGraphic, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull PriceLineText value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        PriceLineText.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
