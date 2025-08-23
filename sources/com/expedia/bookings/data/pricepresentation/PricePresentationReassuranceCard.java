package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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

/* compiled from: PricePresentationReassuranceCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!JT\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010!¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "", "", "header", GrowthMobileProviderImpl.MESSAGE, MJExtensionShareKt.SHARE_TRIP_ICON_ID, "iconUrl", "background", "", "showBorder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "getMessage", "getIconId", "getIconUrl", "getBackground", "Z", "getShowBorder", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationReassuranceCard {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String background;
    private final String header;
    private final String iconId;
    private final String iconUrl;

    @NotNull
    private final String message;
    private final boolean showBorder;

    /* compiled from: PricePresentationReassuranceCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PricePresentationReassuranceCard> serializer() {
            return PricePresentationReassuranceCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PricePresentationReassuranceCard(int i14, String str, String str2, String str3, String str4, String str5, boolean z14, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, PricePresentationReassuranceCard$$serializer.INSTANCE.getDescriptor());
        }
        this.header = str;
        this.message = str2;
        this.iconId = str3;
        this.iconUrl = str4;
        this.background = str5;
        this.showBorder = z14;
    }

    public static /* synthetic */ PricePresentationReassuranceCard copy$default(PricePresentationReassuranceCard pricePresentationReassuranceCard, String str, String str2, String str3, String str4, String str5, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pricePresentationReassuranceCard.header;
        }
        if ((i14 & 2) != 0) {
            str2 = pricePresentationReassuranceCard.message;
        }
        if ((i14 & 4) != 0) {
            str3 = pricePresentationReassuranceCard.iconId;
        }
        if ((i14 & 8) != 0) {
            str4 = pricePresentationReassuranceCard.iconUrl;
        }
        if ((i14 & 16) != 0) {
            str5 = pricePresentationReassuranceCard.background;
        }
        if ((i14 & 32) != 0) {
            z14 = pricePresentationReassuranceCard.showBorder;
        }
        String str6 = str5;
        boolean z15 = z14;
        return pricePresentationReassuranceCard.copy(str, str2, str3, str4, str6, z15);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PricePresentationReassuranceCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.header);
        output.mo196984w(serialDesc, 1, self.message);
        output.mo196987z(serialDesc, 2, c66302x2, self.iconId);
        output.mo196987z(serialDesc, 3, c66302x2, self.iconUrl);
        output.mo196987z(serialDesc, 4, c66302x2, self.background);
        output.mo196970i(serialDesc, 5, self.showBorder);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getShowBorder() {
        return this.showBorder;
    }

    @NotNull
    public final PricePresentationReassuranceCard copy(String header, @NotNull String message, String iconId, String iconUrl, String background, boolean showBorder) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new PricePresentationReassuranceCard(header, message, iconId, iconUrl, background, showBorder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationReassuranceCard)) {
            return false;
        }
        PricePresentationReassuranceCard pricePresentationReassuranceCard = (PricePresentationReassuranceCard) other;
        return Intrinsics.m123810e(this.header, pricePresentationReassuranceCard.header) && Intrinsics.m123810e(this.message, pricePresentationReassuranceCard.message) && Intrinsics.m123810e(this.iconId, pricePresentationReassuranceCard.iconId) && Intrinsics.m123810e(this.iconUrl, pricePresentationReassuranceCard.iconUrl) && Intrinsics.m123810e(this.background, pricePresentationReassuranceCard.background) && this.showBorder == pricePresentationReassuranceCard.showBorder;
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getIconId() {
        return this.iconId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
        String str2 = this.iconId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.background;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.showBorder);
    }

    @NotNull
    public String toString() {
        return "PricePresentationReassuranceCard(header=" + this.header + ", message=" + this.message + ", iconId=" + this.iconId + ", iconUrl=" + this.iconUrl + ", background=" + this.background + ", showBorder=" + this.showBorder + ")";
    }

    public PricePresentationReassuranceCard(String str, @NotNull String message, String str2, String str3, String str4, boolean z14) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.header = str;
        this.message = message;
        this.iconId = str2;
        this.iconUrl = str3;
        this.background = str4;
        this.showBorder = z14;
    }
}
