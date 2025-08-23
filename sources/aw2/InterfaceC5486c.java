package aw2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIBadgeText;
import t50.TripsUIEnrichedSecondary;

/* compiled from: TripsUIPlannedItemCard.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m122960d2 = {"Law2/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Law2/c$b;", "Law2/c$c;", "Law2/c$d;", "Law2/c$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw2.c */
/* loaded from: classes2.dex */
public interface InterfaceC5486c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f29446a;

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Law2/c$a;", "", "<init>", "()V", "Lt50/r2;", "secondary", "Law2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt50/r2;)Law2/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f29446a = new Companion();

        /* renamed from: a */
        public final InterfaceC5486c m25245a(@NotNull TripsUIEnrichedSecondary secondary) {
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            if (secondary.getEgdsGraphicText() != null) {
                return new EGDSGraphic(secondary.getEgdsGraphicText());
            }
            if (secondary.getEgdsPlainText() != null) {
                return new EGDSPlain(secondary.getEgdsPlainText().getText());
            }
            if (secondary.getTripsTruncatedText() != null) {
                return C5500e3.m25295H0(secondary.getTripsTruncatedText());
            }
            if (secondary.getTripsUIBadgeText() != null) {
                return new TripsUIBadgeText(secondary.getTripsUIBadgeText().getAccessibility(), secondary.getTripsUIBadgeText().getBadge(), secondary.getTripsUIBadgeText().getText());
            }
            return null;
        }
    }

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Law2/c$b;", "Law2/c;", "Lge/c4;", "graphicText", "<init>", "(Lge/c4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/c4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.c$b, reason: from toString */
    public static final /* data */ class EGDSGraphic implements InterfaceC5486c {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsGraphicText graphicText;

        public EGDSGraphic(@NotNull EgdsGraphicText graphicText) {
            Intrinsics.checkNotNullParameter(graphicText, "graphicText");
            this.graphicText = graphicText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getGraphicText() {
            return this.graphicText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSGraphic) && Intrinsics.m123810e(this.graphicText, ((EGDSGraphic) other).graphicText);
        }

        public int hashCode() {
            return this.graphicText.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSGraphic(graphicText=" + this.graphicText + ")";
        }
    }

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Law2/c$c;", "Law2/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.c$c, reason: from toString */
    public static final /* data */ class EGDSPlain implements InterfaceC5486c {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public EGDSPlain(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSPlain) && Intrinsics.m123810e(this.text, ((EGDSPlain) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSPlain(text=" + this.text + ")";
        }
    }

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Law2/c$d;", "Law2/c;", "Lge/c4;", "graphicText", "", "plainText", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lge/c4;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lge/c4;", "()Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.c$d, reason: from toString */
    public static final /* data */ class TripsTruncated implements InterfaceC5486c {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsGraphicText graphicText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String plainText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public TripsTruncated() {
            this(null, null, null, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsGraphicText getGraphicText() {
            return this.graphicText;
        }

        /* renamed from: c, reason: from getter */
        public final String getPlainText() {
            return this.plainText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsTruncated)) {
                return false;
            }
            TripsTruncated tripsTruncated = (TripsTruncated) other;
            return Intrinsics.m123810e(this.graphicText, tripsTruncated.graphicText) && Intrinsics.m123810e(this.plainText, tripsTruncated.plainText) && Intrinsics.m123810e(this.accessibility, tripsTruncated.accessibility);
        }

        public int hashCode() {
            EgdsGraphicText egdsGraphicText = this.graphicText;
            int iHashCode = (egdsGraphicText == null ? 0 : egdsGraphicText.hashCode()) * 31;
            String str = this.plainText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.accessibility;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsTruncated(graphicText=" + this.graphicText + ", plainText=" + this.plainText + ", accessibility=" + this.accessibility + ")";
        }

        public TripsTruncated(EgdsGraphicText egdsGraphicText, String str, String str2) {
            this.graphicText = egdsGraphicText;
            this.plainText = str;
            this.accessibility = str2;
        }

        public /* synthetic */ TripsTruncated(EgdsGraphicText egdsGraphicText, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : egdsGraphicText, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
        }
    }

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0016\u0010\n¨\u0006\u001a"}, m122960d2 = {"Law2/c$e;", "Law2/c;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lt50/z0$a;", "badge", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Lt50/z0$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt50/z0$a;", "()Lt50/z0$a;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.c$e, reason: from toString */
    public static final /* data */ class TripsUIBadgeText implements InterfaceC5486c {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIBadgeText.Badge badge;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String text;

        public TripsUIBadgeText() {
            this(null, null, null, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIBadgeText.Badge getBadge() {
            return this.badge;
        }

        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsUIBadgeText)) {
                return false;
            }
            TripsUIBadgeText tripsUIBadgeText = (TripsUIBadgeText) other;
            return Intrinsics.m123810e(this.accessibility, tripsUIBadgeText.accessibility) && Intrinsics.m123810e(this.badge, tripsUIBadgeText.badge) && Intrinsics.m123810e(this.text, tripsUIBadgeText.text);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            TripsUIBadgeText.Badge badge = this.badge;
            int iHashCode2 = (iHashCode + (badge == null ? 0 : badge.hashCode())) * 31;
            String str2 = this.text;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsUIBadgeText(accessibility=" + this.accessibility + ", badge=" + this.badge + ", text=" + this.text + ")";
        }

        public TripsUIBadgeText(String str, TripsUIBadgeText.Badge badge, String str2) {
            this.accessibility = str;
            this.badge = badge;
            this.text = str2;
        }

        public /* synthetic */ TripsUIBadgeText(String str, TripsUIBadgeText.Badge badge, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : badge, (i14 & 4) != 0 ? null : str2);
        }
    }
}
