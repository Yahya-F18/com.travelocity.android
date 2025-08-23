package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsPriceLockup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsTextFragment;

/* compiled from: PricingInformation.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001e %\u001c#-BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b#\u00101R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b \u00101¨\u00063"}, m122960d2 = {"Lwr/zi;", "Lma/m0;", "Lwr/zi$b;", "mainPrice", "Lwr/zi$e;", "subPrice", "Lwr/zi$a;", "loyaltyEarnMessage", "", "tripType", "Lwr/zi$d;", "priceLockup", "", "Lwr/zi$f;", "subTexts", "subText", "<init>", "(Lwr/zi$b;Lwr/zi$e;Lwr/zi$a;Ljava/lang/String;Lwr/zi$d;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/zi$b;", "b", "()Lwr/zi$b;", "e", "Lwr/zi$e;", "()Lwr/zi$e;", PhoneLaunchActivity.TAG, "Lwr/zi$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/zi$a;", "g", "Ljava/lang/String;", "getTripType$annotations", "()V", "h", "Lwr/zi$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/zi$d;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.zi, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PricingInformation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final MainPrice mainPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SubPrice subPrice;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LoyaltyEarnMessage loyaltyEarnMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String tripType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceLockup priceLockup;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<SubText> subTexts;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<String> subText;

    /* compiled from: PricingInformation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lwr/zi$a;", "", "", PillElement.JSON_PROPERTY_LABEL, "subLabel", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lwr/zi$c;", "mark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwr/zi$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/zi$c;", "()Lwr/zi$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.zi$a, reason: from toString */
    public static final /* data */ class LoyaltyEarnMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Mark mark;

        public LoyaltyEarnMessage(@NotNull String label, String str, String str2, Mark mark) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.subLabel = str;
            this.accessibility = str2;
            this.mark = mark;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: c, reason: from getter */
        public final Mark getMark() {
            return this.mark;
        }

        /* renamed from: d, reason: from getter */
        public final String getSubLabel() {
            return this.subLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyEarnMessage)) {
                return false;
            }
            LoyaltyEarnMessage loyaltyEarnMessage = (LoyaltyEarnMessage) other;
            return Intrinsics.m123810e(this.label, loyaltyEarnMessage.label) && Intrinsics.m123810e(this.subLabel, loyaltyEarnMessage.subLabel) && Intrinsics.m123810e(this.accessibility, loyaltyEarnMessage.accessibility) && Intrinsics.m123810e(this.mark, loyaltyEarnMessage.mark);
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            String str = this.subLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.accessibility;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Mark mark = this.mark;
            return iHashCode3 + (mark != null ? mark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LoyaltyEarnMessage(label=" + this.label + ", subLabel=" + this.subLabel + ", accessibility=" + this.accessibility + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: PricingInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/zi$b;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.zi$b, reason: from toString */
    public static final /* data */ class MainPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public MainPrice(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MainPrice) && Intrinsics.m123810e(this.completeText, ((MainPrice) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "MainPrice(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: PricingInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/zi$c;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.zi$c, reason: from toString */
    public static final /* data */ class Mark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Mark mark;

        public Mark(@NotNull String __typename, @NotNull ke.Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Mark getMark() {
            return this.mark;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.m123810e(this.__typename, mark.__typename) && Intrinsics.m123810e(this.mark, mark.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: PricingInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/zi$d;", "", "", "__typename", "Lge/r6;", "egdsPriceLockup", "<init>", "(Ljava/lang/String;Lge/r6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r6;", "()Lge/r6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.zi$d, reason: from toString */
    public static final /* data */ class PriceLockup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPriceLockup egdsPriceLockup;

        public PriceLockup(@NotNull String __typename, @NotNull EgdsPriceLockup egdsPriceLockup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPriceLockup, "egdsPriceLockup");
            this.__typename = __typename;
            this.egdsPriceLockup = egdsPriceLockup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPriceLockup getEgdsPriceLockup() {
            return this.egdsPriceLockup;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceLockup)) {
                return false;
            }
            PriceLockup priceLockup = (PriceLockup) other;
            return Intrinsics.m123810e(this.__typename, priceLockup.__typename) && Intrinsics.m123810e(this.egdsPriceLockup, priceLockup.egdsPriceLockup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPriceLockup.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceLockup(__typename=" + this.__typename + ", egdsPriceLockup=" + this.egdsPriceLockup + ")";
        }
    }

    /* compiled from: PricingInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/zi$e;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.zi$e, reason: from toString */
    public static final /* data */ class SubPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public SubPrice(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubPrice) && Intrinsics.m123810e(this.completeText, ((SubPrice) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubPrice(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: PricingInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/zi$f;", "", "", "__typename", "Lre/hu;", "egdsTextFragment", "<init>", "(Ljava/lang/String;Lre/hu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hu;", "()Lre/hu;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.zi$f, reason: from toString */
    public static final /* data */ class SubText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextFragment egdsTextFragment;

        public SubText(@NotNull String __typename, @NotNull EgdsTextFragment egdsTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextFragment, "egdsTextFragment");
            this.__typename = __typename;
            this.egdsTextFragment = egdsTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextFragment getEgdsTextFragment() {
            return this.egdsTextFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubText)) {
                return false;
            }
            SubText subText = (SubText) other;
            return Intrinsics.m123810e(this.__typename, subText.__typename) && Intrinsics.m123810e(this.egdsTextFragment, subText.egdsTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubText(__typename=" + this.__typename + ", egdsTextFragment=" + this.egdsTextFragment + ")";
        }
    }

    public PricingInformation(@NotNull MainPrice mainPrice, SubPrice subPrice, LoyaltyEarnMessage loyaltyEarnMessage, String str, @NotNull PriceLockup priceLockup, List<SubText> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(mainPrice, "mainPrice");
        Intrinsics.checkNotNullParameter(priceLockup, "priceLockup");
        this.mainPrice = mainPrice;
        this.subPrice = subPrice;
        this.loyaltyEarnMessage = loyaltyEarnMessage;
        this.tripType = str;
        this.priceLockup = priceLockup;
        this.subTexts = list;
        this.subText = list2;
    }

    /* renamed from: a, reason: from getter */
    public final LoyaltyEarnMessage getLoyaltyEarnMessage() {
        return this.loyaltyEarnMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final MainPrice getMainPrice() {
        return this.mainPrice;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PriceLockup getPriceLockup() {
        return this.priceLockup;
    }

    /* renamed from: d, reason: from getter */
    public final SubPrice getSubPrice() {
        return this.subPrice;
    }

    /* renamed from: e */
    public final List<String> m255663e() {
        return this.subText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricingInformation)) {
            return false;
        }
        PricingInformation pricingInformation = (PricingInformation) other;
        return Intrinsics.m123810e(this.mainPrice, pricingInformation.mainPrice) && Intrinsics.m123810e(this.subPrice, pricingInformation.subPrice) && Intrinsics.m123810e(this.loyaltyEarnMessage, pricingInformation.loyaltyEarnMessage) && Intrinsics.m123810e(this.tripType, pricingInformation.tripType) && Intrinsics.m123810e(this.priceLockup, pricingInformation.priceLockup) && Intrinsics.m123810e(this.subTexts, pricingInformation.subTexts) && Intrinsics.m123810e(this.subText, pricingInformation.subText);
    }

    /* renamed from: f */
    public final List<SubText> m255664f() {
        return this.subTexts;
    }

    /* renamed from: g, reason: from getter */
    public final String getTripType() {
        return this.tripType;
    }

    public int hashCode() {
        int iHashCode = this.mainPrice.hashCode() * 31;
        SubPrice subPrice = this.subPrice;
        int iHashCode2 = (iHashCode + (subPrice == null ? 0 : subPrice.hashCode())) * 31;
        LoyaltyEarnMessage loyaltyEarnMessage = this.loyaltyEarnMessage;
        int iHashCode3 = (iHashCode2 + (loyaltyEarnMessage == null ? 0 : loyaltyEarnMessage.hashCode())) * 31;
        String str = this.tripType;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.priceLockup.hashCode()) * 31;
        List<SubText> list = this.subTexts;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.subText;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PricingInformation(mainPrice=" + this.mainPrice + ", subPrice=" + this.subPrice + ", loyaltyEarnMessage=" + this.loyaltyEarnMessage + ", tripType=" + this.tripType + ", priceLockup=" + this.priceLockup + ", subTexts=" + this.subTexts + ", subText=" + this.subText + ")";
    }
}
