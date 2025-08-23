package o22;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryDetailsFooterData.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lo22/a;", "", "<init>", "()V", "", "b", "()Z", "isSeatAncillaryDetailsFooter", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isBaggageAncillaryDetailsFooter", "Lo22/a$a;", "Lo22/a$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o22.a */
/* loaded from: classes19.dex */
public abstract class AbstractC56850a {

    /* compiled from: AncillaryDetailsFooterData.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u001d\u0010#\"\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lo22/a$a;", "Lo22/a;", "", "accessibilityMessage", PillElement.JSON_PROPERTY_LABEL, GrowthMobileProviderImpl.MESSAGE, "Lo22/q;", "eGDSPriceLockup", "", "Lo22/r;", "button", "", "isCombinedMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo22/q;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibilityMessage", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Lo22/q;", "()Lo22/q;", "Ljava/util/List;", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "Z", "g", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o22.a$a, reason: from toString */
    public static final /* data */ class BaggageAncillaryDetailsFooterData extends AbstractC56850a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSPriceLockup eGDSPriceLockup;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public List<JourneyFooterButton> button;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isCombinedMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaggageAncillaryDetailsFooterData(@NotNull String accessibilityMessage, String str, String str2, @NotNull EGDSPriceLockup eGDSPriceLockup, @NotNull List<JourneyFooterButton> button, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            Intrinsics.checkNotNullParameter(eGDSPriceLockup, "eGDSPriceLockup");
            Intrinsics.checkNotNullParameter(button, "button");
            this.accessibilityMessage = accessibilityMessage;
            this.label = str;
            this.message = str2;
            this.eGDSPriceLockup = eGDSPriceLockup;
            this.button = button;
            this.isCombinedMessage = z14;
        }

        @NotNull
        /* renamed from: c */
        public final List<JourneyFooterButton> m177273c() {
            return this.button;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EGDSPriceLockup getEGDSPriceLockup() {
            return this.eGDSPriceLockup;
        }

        /* renamed from: e, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaggageAncillaryDetailsFooterData)) {
                return false;
            }
            BaggageAncillaryDetailsFooterData baggageAncillaryDetailsFooterData = (BaggageAncillaryDetailsFooterData) other;
            return Intrinsics.m123810e(this.accessibilityMessage, baggageAncillaryDetailsFooterData.accessibilityMessage) && Intrinsics.m123810e(this.label, baggageAncillaryDetailsFooterData.label) && Intrinsics.m123810e(this.message, baggageAncillaryDetailsFooterData.message) && Intrinsics.m123810e(this.eGDSPriceLockup, baggageAncillaryDetailsFooterData.eGDSPriceLockup) && Intrinsics.m123810e(this.button, baggageAncillaryDetailsFooterData.button) && this.isCombinedMessage == baggageAncillaryDetailsFooterData.isCombinedMessage;
        }

        /* renamed from: f, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsCombinedMessage() {
            return this.isCombinedMessage;
        }

        /* renamed from: h */
        public final void m177278h(@NotNull List<JourneyFooterButton> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.button = list;
        }

        public int hashCode() {
            int iHashCode = this.accessibilityMessage.hashCode() * 31;
            String str = this.label;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.message;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eGDSPriceLockup.hashCode()) * 31) + this.button.hashCode()) * 31) + Boolean.hashCode(this.isCombinedMessage);
        }

        @NotNull
        public String toString() {
            return "BaggageAncillaryDetailsFooterData(accessibilityMessage=" + this.accessibilityMessage + ", label=" + this.label + ", message=" + this.message + ", eGDSPriceLockup=" + this.eGDSPriceLockup + ", button=" + this.button + ", isCombinedMessage=" + this.isCombinedMessage + ")";
        }
    }

    /* compiled from: AncillaryDetailsFooterData.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010!\u001a\u0004\b\u001c\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lo22/a$b;", "Lo22/a;", "", "accessibilityMessage", PillElement.JSON_PROPERTY_LABEL, GrowthMobileProviderImpl.MESSAGE, "Lo22/q;", "eGDSPriceLockup", "Lo22/r;", "button", "", "isCombinedMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo22/q;Lo22/r;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibilityMessage", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Lo22/q;", "()Lo22/q;", "Lo22/r;", "()Lo22/r;", "setButton", "(Lo22/r;)V", "Z", "g", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o22.a$b, reason: from toString */
    public static final /* data */ class SeatAncillaryDetailsFooterData extends AbstractC56850a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSPriceLockup eGDSPriceLockup;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public JourneyFooterButton button;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isCombinedMessage;

        public /* synthetic */ SeatAncillaryDetailsFooterData(String str, String str2, String str3, EGDSPriceLockup eGDSPriceLockup, JourneyFooterButton c56867r, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, eGDSPriceLockup, c56867r, (i14 & 32) != 0 ? false : z14);
        }

        /* renamed from: c, reason: from getter */
        public final JourneyFooterButton getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EGDSPriceLockup getEGDSPriceLockup() {
            return this.eGDSPriceLockup;
        }

        /* renamed from: e, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatAncillaryDetailsFooterData)) {
                return false;
            }
            SeatAncillaryDetailsFooterData seatAncillaryDetailsFooterData = (SeatAncillaryDetailsFooterData) other;
            return Intrinsics.m123810e(this.accessibilityMessage, seatAncillaryDetailsFooterData.accessibilityMessage) && Intrinsics.m123810e(this.label, seatAncillaryDetailsFooterData.label) && Intrinsics.m123810e(this.message, seatAncillaryDetailsFooterData.message) && Intrinsics.m123810e(this.eGDSPriceLockup, seatAncillaryDetailsFooterData.eGDSPriceLockup) && Intrinsics.m123810e(this.button, seatAncillaryDetailsFooterData.button) && this.isCombinedMessage == seatAncillaryDetailsFooterData.isCombinedMessage;
        }

        /* renamed from: f, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsCombinedMessage() {
            return this.isCombinedMessage;
        }

        public int hashCode() {
            int iHashCode = this.accessibilityMessage.hashCode() * 31;
            String str = this.label;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.message;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.eGDSPriceLockup.hashCode()) * 31;
            JourneyFooterButton c56867r = this.button;
            return ((iHashCode3 + (c56867r != null ? c56867r.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCombinedMessage);
        }

        @NotNull
        public String toString() {
            return "SeatAncillaryDetailsFooterData(accessibilityMessage=" + this.accessibilityMessage + ", label=" + this.label + ", message=" + this.message + ", eGDSPriceLockup=" + this.eGDSPriceLockup + ", button=" + this.button + ", isCombinedMessage=" + this.isCombinedMessage + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeatAncillaryDetailsFooterData(@NotNull String accessibilityMessage, String str, String str2, @NotNull EGDSPriceLockup eGDSPriceLockup, JourneyFooterButton c56867r, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            Intrinsics.checkNotNullParameter(eGDSPriceLockup, "eGDSPriceLockup");
            this.accessibilityMessage = accessibilityMessage;
            this.label = str;
            this.message = str2;
            this.eGDSPriceLockup = eGDSPriceLockup;
            this.button = c56867r;
            this.isCombinedMessage = z14;
        }
    }

    public /* synthetic */ AbstractC56850a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public final boolean m177271a() {
        return this instanceof BaggageAncillaryDetailsFooterData;
    }

    /* renamed from: b */
    public final boolean m177272b() {
        return this instanceof SeatAncillaryDetailsFooterData;
    }

    public AbstractC56850a() {
    }
}
