package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.text.SDUIPlainText;
import com.expedia.bookings.data.sdui.text.SDUIPlainText$$serializer;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import rw3.C66302x2;

/* compiled from: SDUITripsOpenDrawerAction.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBW\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b&\u0010'JX\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b7\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010'¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;", "", "", "heading", "Lcom/expedia/bookings/data/sdui/SDUIImage;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;", "primaryText", "secondaryText", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", OTUXParamsKeys.OT_UX_BUTTONS, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "toolbar", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImage;Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImage;Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIImage;", "component3", "()Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;", "component4", "component5", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "component6", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImage;Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "getImage", "Lcom/expedia/bookings/data/sdui/text/SDUIPlainText;", "getPrimaryText", "getSecondaryText", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "getButtons", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "getToolbar", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsOpenDrawerAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final SDUITripsButton buttons;
    private final String heading;
    private final SDUIImage image;
    private final SDUIPlainText primaryText;
    private final SDUIPlainText secondaryText;
    private final SDUITripsToolbar toolbar;

    /* compiled from: SDUITripsOpenDrawerAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsOpenDrawerAction> serializer() {
            return SDUITripsOpenDrawerAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsOpenDrawerAction(int i14, String str, SDUIImage sDUIImage, SDUIPlainText sDUIPlainText, SDUIPlainText sDUIPlainText2, SDUITripsButton sDUITripsButton, SDUITripsToolbar sDUITripsToolbar, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUITripsOpenDrawerAction$$serializer.INSTANCE.getDescriptor());
        }
        this.heading = str;
        this.image = sDUIImage;
        this.primaryText = sDUIPlainText;
        this.secondaryText = sDUIPlainText2;
        this.buttons = sDUITripsButton;
        this.toolbar = sDUITripsToolbar;
    }

    public static /* synthetic */ SDUITripsOpenDrawerAction copy$default(SDUITripsOpenDrawerAction sDUITripsOpenDrawerAction, String str, SDUIImage sDUIImage, SDUIPlainText sDUIPlainText, SDUIPlainText sDUIPlainText2, SDUITripsButton sDUITripsButton, SDUITripsToolbar sDUITripsToolbar, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsOpenDrawerAction.heading;
        }
        if ((i14 & 2) != 0) {
            sDUIImage = sDUITripsOpenDrawerAction.image;
        }
        if ((i14 & 4) != 0) {
            sDUIPlainText = sDUITripsOpenDrawerAction.primaryText;
        }
        if ((i14 & 8) != 0) {
            sDUIPlainText2 = sDUITripsOpenDrawerAction.secondaryText;
        }
        if ((i14 & 16) != 0) {
            sDUITripsButton = sDUITripsOpenDrawerAction.buttons;
        }
        if ((i14 & 32) != 0) {
            sDUITripsToolbar = sDUITripsOpenDrawerAction.toolbar;
        }
        SDUITripsButton sDUITripsButton2 = sDUITripsButton;
        SDUITripsToolbar sDUITripsToolbar2 = sDUITripsToolbar;
        return sDUITripsOpenDrawerAction.copy(str, sDUIImage, sDUIPlainText, sDUIPlainText2, sDUITripsButton2, sDUITripsToolbar2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsOpenDrawerAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.heading);
        output.mo196987z(serialDesc, 1, SDUIImage$$serializer.INSTANCE, self.image);
        SDUIPlainText$$serializer sDUIPlainText$$serializer = SDUIPlainText$$serializer.INSTANCE;
        output.mo196987z(serialDesc, 2, sDUIPlainText$$serializer, self.primaryText);
        output.mo196987z(serialDesc, 3, sDUIPlainText$$serializer, self.secondaryText);
        output.mo196987z(serialDesc, 4, SDUITripsButton$$serializer.INSTANCE, self.buttons);
        output.mo196987z(serialDesc, 5, SDUITripsToolbar$$serializer.INSTANCE, self.toolbar);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIImage getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIPlainText getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIPlainText getSecondaryText() {
        return this.secondaryText;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUITripsButton getButtons() {
        return this.buttons;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUITripsToolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    public final SDUITripsOpenDrawerAction copy(String heading, SDUIImage image, SDUIPlainText primaryText, SDUIPlainText secondaryText, SDUITripsButton buttons, SDUITripsToolbar toolbar) {
        return new SDUITripsOpenDrawerAction(heading, image, primaryText, secondaryText, buttons, toolbar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsOpenDrawerAction)) {
            return false;
        }
        SDUITripsOpenDrawerAction sDUITripsOpenDrawerAction = (SDUITripsOpenDrawerAction) other;
        return Intrinsics.m123810e(this.heading, sDUITripsOpenDrawerAction.heading) && Intrinsics.m123810e(this.image, sDUITripsOpenDrawerAction.image) && Intrinsics.m123810e(this.primaryText, sDUITripsOpenDrawerAction.primaryText) && Intrinsics.m123810e(this.secondaryText, sDUITripsOpenDrawerAction.secondaryText) && Intrinsics.m123810e(this.buttons, sDUITripsOpenDrawerAction.buttons) && Intrinsics.m123810e(this.toolbar, sDUITripsOpenDrawerAction.toolbar);
    }

    public final SDUITripsButton getButtons() {
        return this.buttons;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final SDUIImage getImage() {
        return this.image;
    }

    public final SDUIPlainText getPrimaryText() {
        return this.primaryText;
    }

    public final SDUIPlainText getSecondaryText() {
        return this.secondaryText;
    }

    public final SDUITripsToolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SDUIImage sDUIImage = this.image;
        int iHashCode2 = (iHashCode + (sDUIImage == null ? 0 : sDUIImage.hashCode())) * 31;
        SDUIPlainText sDUIPlainText = this.primaryText;
        int iHashCode3 = (iHashCode2 + (sDUIPlainText == null ? 0 : sDUIPlainText.hashCode())) * 31;
        SDUIPlainText sDUIPlainText2 = this.secondaryText;
        int iHashCode4 = (iHashCode3 + (sDUIPlainText2 == null ? 0 : sDUIPlainText2.hashCode())) * 31;
        SDUITripsButton sDUITripsButton = this.buttons;
        int iHashCode5 = (iHashCode4 + (sDUITripsButton == null ? 0 : sDUITripsButton.hashCode())) * 31;
        SDUITripsToolbar sDUITripsToolbar = this.toolbar;
        return iHashCode5 + (sDUITripsToolbar != null ? sDUITripsToolbar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsOpenDrawerAction(heading=" + this.heading + ", image=" + this.image + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", buttons=" + this.buttons + ", toolbar=" + this.toolbar + ")";
    }

    public SDUITripsOpenDrawerAction(String str, SDUIImage sDUIImage, SDUIPlainText sDUIPlainText, SDUIPlainText sDUIPlainText2, SDUITripsButton sDUITripsButton, SDUITripsToolbar sDUITripsToolbar) {
        this.heading = str;
        this.image = sDUIImage;
        this.primaryText = sDUIPlainText;
        this.secondaryText = sDUIPlainText2;
        this.buttons = sDUITripsButton;
        this.toolbar = sDUITripsToolbar;
    }
}
