package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.apollographql.type.TextWeight;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIGraphic$$serializer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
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
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: PriceLineText.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002@?BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fBW\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b(\u0010)JV\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b<\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010)¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "", "", "primary", "Lcom/expedia/bookings/apollographql/type/TextTheme;", "theme", "Lcom/expedia/bookings/apollographql/type/TextWeight;", TextElement.JSON_PROPERTY_WEIGHT, "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "additionalInfo", "Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "additionalInformation", "Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "graphic", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/TextTheme;Lcom/expedia/bookings/apollographql/type/TextWeight;Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;Lcom/expedia/bookings/data/sdui/SDUIGraphic;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/apollographql/type/TextTheme;Lcom/expedia/bookings/apollographql/type/TextWeight;Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;Lcom/expedia/bookings/data/sdui/SDUIGraphic;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineText;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/type/TextTheme;", "component3", "()Lcom/expedia/bookings/apollographql/type/TextWeight;", "component4", "()Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "component5", "()Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "component6", "()Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/TextTheme;Lcom/expedia/bookings/apollographql/type/TextWeight;Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;Lcom/expedia/bookings/data/sdui/SDUIGraphic;)Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Lcom/expedia/bookings/apollographql/type/TextTheme;", "getTheme", "Lcom/expedia/bookings/apollographql/type/TextWeight;", "getWeight", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "getAdditionalInfo", "Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "getAdditionalInformation", "Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "getGraphic", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PriceLineText {
    private final AdditionalInformation additionalInfo;
    private final PriceAdditionalInformationItem additionalInformation;
    private final SDUIGraphic graphic;

    @NotNull
    private final String primary;
    private final TextTheme theme;
    private final TextWeight weight;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, C66234j0.m207739b("com.expedia.bookings.apollographql.type.TextTheme", TextTheme.values()), C66234j0.m207739b("com.expedia.bookings.apollographql.type.TextWeight", TextWeight.values()), null, null, null};

    /* compiled from: PriceLineText.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PriceLineText$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PriceLineText> serializer() {
            return PriceLineText$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PriceLineText(int i14, String str, TextTheme textTheme, TextWeight textWeight, AdditionalInformation additionalInformation, PriceAdditionalInformationItem priceAdditionalInformationItem, SDUIGraphic sDUIGraphic, C66281s2 c66281s2) {
        if (47 != (i14 & 47)) {
            C66206d2.m207664a(i14, 47, PriceLineText$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = str;
        this.theme = textTheme;
        this.weight = textWeight;
        this.additionalInfo = additionalInformation;
        if ((i14 & 16) == 0) {
            this.additionalInformation = null;
        } else {
            this.additionalInformation = priceAdditionalInformationItem;
        }
        this.graphic = sDUIGraphic;
    }

    public static /* synthetic */ PriceLineText copy$default(PriceLineText priceLineText, String str, TextTheme textTheme, TextWeight textWeight, AdditionalInformation additionalInformation, PriceAdditionalInformationItem priceAdditionalInformationItem, SDUIGraphic sDUIGraphic, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceLineText.primary;
        }
        if ((i14 & 2) != 0) {
            textTheme = priceLineText.theme;
        }
        if ((i14 & 4) != 0) {
            textWeight = priceLineText.weight;
        }
        if ((i14 & 8) != 0) {
            additionalInformation = priceLineText.additionalInfo;
        }
        if ((i14 & 16) != 0) {
            priceAdditionalInformationItem = priceLineText.additionalInformation;
        }
        if ((i14 & 32) != 0) {
            sDUIGraphic = priceLineText.graphic;
        }
        PriceAdditionalInformationItem priceAdditionalInformationItem2 = priceAdditionalInformationItem;
        SDUIGraphic sDUIGraphic2 = sDUIGraphic;
        return priceLineText.copy(str, textTheme, textWeight, additionalInformation, priceAdditionalInformationItem2, sDUIGraphic2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PriceLineText self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.primary);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.theme);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.weight);
        output.mo196987z(serialDesc, 3, AdditionalInformation$$serializer.INSTANCE, self.additionalInfo);
        if (output.mo196960F(serialDesc, 4) || self.additionalInformation != null) {
            output.mo196987z(serialDesc, 4, PriceAdditionalInformationItem$$serializer.INSTANCE, self.additionalInformation);
        }
        output.mo196987z(serialDesc, 5, SDUIGraphic$$serializer.INSTANCE, self.graphic);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final TextTheme getTheme() {
        return this.theme;
    }

    /* renamed from: component3, reason: from getter */
    public final TextWeight getWeight() {
        return this.weight;
    }

    /* renamed from: component4, reason: from getter */
    public final AdditionalInformation getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final PriceAdditionalInformationItem getAdditionalInformation() {
        return this.additionalInformation;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUIGraphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    public final PriceLineText copy(@NotNull String primary, TextTheme theme, TextWeight weight, AdditionalInformation additionalInfo, PriceAdditionalInformationItem additionalInformation, SDUIGraphic graphic) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        return new PriceLineText(primary, theme, weight, additionalInfo, additionalInformation, graphic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceLineText)) {
            return false;
        }
        PriceLineText priceLineText = (PriceLineText) other;
        return Intrinsics.m123810e(this.primary, priceLineText.primary) && this.theme == priceLineText.theme && this.weight == priceLineText.weight && Intrinsics.m123810e(this.additionalInfo, priceLineText.additionalInfo) && Intrinsics.m123810e(this.additionalInformation, priceLineText.additionalInformation) && Intrinsics.m123810e(this.graphic, priceLineText.graphic);
    }

    public final AdditionalInformation getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final PriceAdditionalInformationItem getAdditionalInformation() {
        return this.additionalInformation;
    }

    public final SDUIGraphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    public final TextTheme getTheme() {
        return this.theme;
    }

    public final TextWeight getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        TextTheme textTheme = this.theme;
        int iHashCode2 = (iHashCode + (textTheme == null ? 0 : textTheme.hashCode())) * 31;
        TextWeight textWeight = this.weight;
        int iHashCode3 = (iHashCode2 + (textWeight == null ? 0 : textWeight.hashCode())) * 31;
        AdditionalInformation additionalInformation = this.additionalInfo;
        int iHashCode4 = (iHashCode3 + (additionalInformation == null ? 0 : additionalInformation.hashCode())) * 31;
        PriceAdditionalInformationItem priceAdditionalInformationItem = this.additionalInformation;
        int iHashCode5 = (iHashCode4 + (priceAdditionalInformationItem == null ? 0 : priceAdditionalInformationItem.hashCode())) * 31;
        SDUIGraphic sDUIGraphic = this.graphic;
        return iHashCode5 + (sDUIGraphic != null ? sDUIGraphic.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceLineText(primary=" + this.primary + ", theme=" + this.theme + ", weight=" + this.weight + ", additionalInfo=" + this.additionalInfo + ", additionalInformation=" + this.additionalInformation + ", graphic=" + this.graphic + ")";
    }

    public PriceLineText(@NotNull String primary, TextTheme textTheme, TextWeight textWeight, AdditionalInformation additionalInformation, PriceAdditionalInformationItem priceAdditionalInformationItem, SDUIGraphic sDUIGraphic) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.primary = primary;
        this.theme = textTheme;
        this.weight = textWeight;
        this.additionalInfo = additionalInformation;
        this.additionalInformation = priceAdditionalInformationItem;
        this.graphic = sDUIGraphic;
    }

    public /* synthetic */ PriceLineText(String str, TextTheme textTheme, TextWeight textWeight, AdditionalInformation additionalInformation, PriceAdditionalInformationItem priceAdditionalInformationItem, SDUIGraphic sDUIGraphic, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textTheme, textWeight, additionalInformation, (i14 & 16) != 0 ? null : priceAdditionalInformationItem, sDUIGraphic);
    }
}
