package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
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
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUIImageTopCard.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0002?>BG\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fB]\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010!J\\\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b+\u0010!J\u0010\u0010,\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b1\u00102R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b4\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b=\u0010!¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "Lcom/expedia/bookings/data/sdui/SDUIImage;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "contentDescription", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImage;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIImage;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIImage;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "component6", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIImage;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "getImage", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "getContentDescription", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIImageTopCard implements SDUITripsComposableElement, SDUITripsCard {
    private final SDUITripsAction action;
    private final String contentDescription;
    private final SDUIImage image;
    private final SDUIImpressionAnalytics impressionAnalytics;
    private final String primary;

    @NotNull
    private final List<String> secondaries;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(C66302x2.f265857a), SDUITripsAction.INSTANCE.serializer(), null, null};

    /* compiled from: SDUIImageTopCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIImageTopCard> serializer() {
            return SDUIImageTopCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIImageTopCard(int i14, SDUIImage sDUIImage, String str, List list, SDUITripsAction sDUITripsAction, SDUIImpressionAnalytics sDUIImpressionAnalytics, String str2, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUIImageTopCard$$serializer.INSTANCE.getDescriptor());
        }
        this.image = sDUIImage;
        this.primary = str;
        this.secondaries = list;
        this.action = sDUITripsAction;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.contentDescription = str2;
    }

    public static /* synthetic */ SDUIImageTopCard copy$default(SDUIImageTopCard sDUIImageTopCard, SDUIImage sDUIImage, String str, List list, SDUITripsAction sDUITripsAction, SDUIImpressionAnalytics sDUIImpressionAnalytics, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIImage = sDUIImageTopCard.image;
        }
        if ((i14 & 2) != 0) {
            str = sDUIImageTopCard.primary;
        }
        if ((i14 & 4) != 0) {
            list = sDUIImageTopCard.secondaries;
        }
        if ((i14 & 8) != 0) {
            sDUITripsAction = sDUIImageTopCard.action;
        }
        if ((i14 & 16) != 0) {
            sDUIImpressionAnalytics = sDUIImageTopCard.impressionAnalytics;
        }
        if ((i14 & 32) != 0) {
            str2 = sDUIImageTopCard.contentDescription;
        }
        SDUIImpressionAnalytics sDUIImpressionAnalytics2 = sDUIImpressionAnalytics;
        String str3 = str2;
        return sDUIImageTopCard.copy(sDUIImage, str, list, sDUITripsAction, sDUIImpressionAnalytics2, str3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIImageTopCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, SDUIImage$$serializer.INSTANCE, self.image);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 1, c66302x2, self.primary);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.secondaries);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.action);
        output.mo196987z(serialDesc, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
        output.mo196987z(serialDesc, 5, c66302x2, self.contentDescription);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIImage getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> component3() {
        return this.secondaries;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component6, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final SDUIImageTopCard copy(SDUIImage image, String primary, @NotNull List<String> secondaries, SDUITripsAction action, SDUIImpressionAnalytics impressionAnalytics, String contentDescription) {
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        return new SDUIImageTopCard(image, primary, secondaries, action, impressionAnalytics, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIImageTopCard)) {
            return false;
        }
        SDUIImageTopCard sDUIImageTopCard = (SDUIImageTopCard) other;
        return Intrinsics.m123810e(this.image, sDUIImageTopCard.image) && Intrinsics.m123810e(this.primary, sDUIImageTopCard.primary) && Intrinsics.m123810e(this.secondaries, sDUIImageTopCard.secondaries) && Intrinsics.m123810e(this.action, sDUIImageTopCard.action) && Intrinsics.m123810e(this.impressionAnalytics, sDUIImageTopCard.impressionAnalytics) && Intrinsics.m123810e(this.contentDescription, sDUIImageTopCard.contentDescription);
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final SDUIImage getImage() {
        return this.image;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        SDUIImage sDUIImage = this.image;
        int iHashCode = (sDUIImage == null ? 0 : sDUIImage.hashCode()) * 31;
        String str = this.primary;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.secondaries.hashCode()) * 31;
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode3 = (iHashCode2 + (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode())) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        int iHashCode4 = (iHashCode3 + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31;
        String str2 = this.contentDescription;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIImageTopCard(image=" + this.image + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", action=" + this.action + ", impressionAnalytics=" + this.impressionAnalytics + ", contentDescription=" + this.contentDescription + ")";
    }

    public SDUIImageTopCard(SDUIImage sDUIImage, String str, @NotNull List<String> secondaries, SDUITripsAction sDUITripsAction, SDUIImpressionAnalytics sDUIImpressionAnalytics, String str2) {
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.image = sDUIImage;
        this.primary = str;
        this.secondaries = secondaries;
        this.action = sDUITripsAction;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.contentDescription = str2;
    }
}
