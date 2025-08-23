package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.SDUIDateRange$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66296w0;

/* compiled from: SDUITripsDatePickerAttributes.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fBQ\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJP\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010\u001fJ\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010!R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b4\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b5\u0010\u001f¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "itemDates", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", "daysBookableInAdvance", "midnightBookingOffset", "maxDateRange", "minDateRange", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIDateRange;Ljava/lang/String;ILjava/lang/Integer;II)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIDateRange;Ljava/lang/String;ILjava/lang/Integer;IILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "()Ljava/lang/Integer;", "component5", "component6", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIDateRange;Ljava/lang/String;ILjava/lang/Integer;II)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "getItemDates", "Ljava/lang/String;", "getButtonText", "I", "getDaysBookableInAdvance", "Ljava/lang/Integer;", "getMidnightBookingOffset", "getMaxDateRange", "getMinDateRange", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsDatePickerAttributes {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String buttonText;
    private final int daysBookableInAdvance;
    private final SDUIDateRange itemDates;
    private final int maxDateRange;
    private final Integer midnightBookingOffset;
    private final int minDateRange;

    /* compiled from: SDUITripsDatePickerAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsDatePickerAttributes> serializer() {
            return SDUITripsDatePickerAttributes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsDatePickerAttributes(int i14, SDUIDateRange sDUIDateRange, String str, int i15, Integer num, int i16, int i17, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUITripsDatePickerAttributes$$serializer.INSTANCE.getDescriptor());
        }
        this.itemDates = sDUIDateRange;
        this.buttonText = str;
        this.daysBookableInAdvance = i15;
        this.midnightBookingOffset = num;
        this.maxDateRange = i16;
        this.minDateRange = i17;
    }

    public static /* synthetic */ SDUITripsDatePickerAttributes copy$default(SDUITripsDatePickerAttributes sDUITripsDatePickerAttributes, SDUIDateRange sDUIDateRange, String str, int i14, Integer num, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            sDUIDateRange = sDUITripsDatePickerAttributes.itemDates;
        }
        if ((i17 & 2) != 0) {
            str = sDUITripsDatePickerAttributes.buttonText;
        }
        if ((i17 & 4) != 0) {
            i14 = sDUITripsDatePickerAttributes.daysBookableInAdvance;
        }
        if ((i17 & 8) != 0) {
            num = sDUITripsDatePickerAttributes.midnightBookingOffset;
        }
        if ((i17 & 16) != 0) {
            i15 = sDUITripsDatePickerAttributes.maxDateRange;
        }
        if ((i17 & 32) != 0) {
            i16 = sDUITripsDatePickerAttributes.minDateRange;
        }
        int i18 = i15;
        int i19 = i16;
        return sDUITripsDatePickerAttributes.copy(sDUIDateRange, str, i14, num, i18, i19);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsDatePickerAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, SDUIDateRange$$serializer.INSTANCE, self.itemDates);
        output.mo196984w(serialDesc, 1, self.buttonText);
        output.mo196971j(serialDesc, 2, self.daysBookableInAdvance);
        output.mo196987z(serialDesc, 3, C66296w0.f265848a, self.midnightBookingOffset);
        output.mo196971j(serialDesc, 4, self.maxDateRange);
        output.mo196971j(serialDesc, 5, self.minDateRange);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIDateRange getItemDates() {
        return this.itemDates;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDaysBookableInAdvance() {
        return this.daysBookableInAdvance;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getMidnightBookingOffset() {
        return this.midnightBookingOffset;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMaxDateRange() {
        return this.maxDateRange;
    }

    /* renamed from: component6, reason: from getter */
    public final int getMinDateRange() {
        return this.minDateRange;
    }

    @NotNull
    public final SDUITripsDatePickerAttributes copy(SDUIDateRange itemDates, @NotNull String buttonText, int daysBookableInAdvance, Integer midnightBookingOffset, int maxDateRange, int minDateRange) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        return new SDUITripsDatePickerAttributes(itemDates, buttonText, daysBookableInAdvance, midnightBookingOffset, maxDateRange, minDateRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsDatePickerAttributes)) {
            return false;
        }
        SDUITripsDatePickerAttributes sDUITripsDatePickerAttributes = (SDUITripsDatePickerAttributes) other;
        return Intrinsics.m123810e(this.itemDates, sDUITripsDatePickerAttributes.itemDates) && Intrinsics.m123810e(this.buttonText, sDUITripsDatePickerAttributes.buttonText) && this.daysBookableInAdvance == sDUITripsDatePickerAttributes.daysBookableInAdvance && Intrinsics.m123810e(this.midnightBookingOffset, sDUITripsDatePickerAttributes.midnightBookingOffset) && this.maxDateRange == sDUITripsDatePickerAttributes.maxDateRange && this.minDateRange == sDUITripsDatePickerAttributes.minDateRange;
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
    }

    public final int getDaysBookableInAdvance() {
        return this.daysBookableInAdvance;
    }

    public final SDUIDateRange getItemDates() {
        return this.itemDates;
    }

    public final int getMaxDateRange() {
        return this.maxDateRange;
    }

    public final Integer getMidnightBookingOffset() {
        return this.midnightBookingOffset;
    }

    public final int getMinDateRange() {
        return this.minDateRange;
    }

    public int hashCode() {
        SDUIDateRange sDUIDateRange = this.itemDates;
        int iHashCode = (((((sDUIDateRange == null ? 0 : sDUIDateRange.hashCode()) * 31) + this.buttonText.hashCode()) * 31) + Integer.hashCode(this.daysBookableInAdvance)) * 31;
        Integer num = this.midnightBookingOffset;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.maxDateRange)) * 31) + Integer.hashCode(this.minDateRange);
    }

    @NotNull
    public String toString() {
        return "SDUITripsDatePickerAttributes(itemDates=" + this.itemDates + ", buttonText=" + this.buttonText + ", daysBookableInAdvance=" + this.daysBookableInAdvance + ", midnightBookingOffset=" + this.midnightBookingOffset + ", maxDateRange=" + this.maxDateRange + ", minDateRange=" + this.minDateRange + ")";
    }

    public SDUITripsDatePickerAttributes(SDUIDateRange sDUIDateRange, @NotNull String buttonText, int i14, Integer num, int i15, int i16) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.itemDates = sDUIDateRange;
        this.buttonText = buttonText;
        this.daysBookableInAdvance = i14;
        this.midnightBookingOffset = num;
        this.maxDateRange = i15;
        this.minDateRange = i16;
    }
}
