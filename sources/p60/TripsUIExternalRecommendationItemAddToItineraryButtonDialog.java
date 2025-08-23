package p60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIDialog;

/* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialog.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001f\u001d&*\u001bBA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Lp60/d1;", "Lma/m0;", "", "header", "Lp60/d1$a;", "dateOptions", "Lp60/d1$e;", "timeOptions", "Lp60/d1$c;", "disclaimer", "Lp60/d1$b;", "dialog", "", "Lp60/d1$d;", "footerButtons", "<init>", "(Ljava/lang/String;Lp60/d1$a;Lp60/d1$e;Lp60/d1$c;Lp60/d1$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lp60/d1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp60/d1$a;", PhoneLaunchActivity.TAG, "Lp60/d1$e;", "()Lp60/d1$e;", "g", "Lp60/d1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lp60/d1$c;", "h", "Lp60/d1$b;", "b", "()Lp60/d1$b;", "i", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.d1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIExternalRecommendationItemAddToItineraryButtonDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateOptions dateOptions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeOptions timeOptions;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Disclaimer disclaimer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dialog dialog;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FooterButton> footerButtons;

    /* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/d1$a;", "", "", "__typename", "Lp60/a3;", "tripsUISelect", "<init>", "(Ljava/lang/String;Lp60/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/a3;", "()Lp60/a3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.d1$a, reason: from toString */
    public static final /* data */ class DateOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISelect tripsUISelect;

        public DateOptions(@NotNull String __typename, @NotNull TripsUISelect tripsUISelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISelect, "tripsUISelect");
            this.__typename = __typename;
            this.tripsUISelect = tripsUISelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISelect getTripsUISelect() {
            return this.tripsUISelect;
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
            if (!(other instanceof DateOptions)) {
                return false;
            }
            DateOptions dateOptions = (DateOptions) other;
            return Intrinsics.m123810e(this.__typename, dateOptions.__typename) && Intrinsics.m123810e(this.tripsUISelect, dateOptions.tripsUISelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateOptions(__typename=" + this.__typename + ", tripsUISelect=" + this.tripsUISelect + ")";
        }
    }

    /* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/d1$b;", "", "", "__typename", "Lt50/j2;", "tripsUIDialog", "<init>", "(Ljava/lang/String;Lt50/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/j2;", "()Lt50/j2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.d1$b, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDialog tripsUIDialog;

        public Dialog(@NotNull String __typename, @NotNull TripsUIDialog tripsUIDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDialog, "tripsUIDialog");
            this.__typename = __typename;
            this.tripsUIDialog = tripsUIDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDialog getTripsUIDialog() {
            return this.tripsUIDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.tripsUIDialog, dialog.tripsUIDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", tripsUIDialog=" + this.tripsUIDialog + ")";
        }
    }

    /* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/d1$c;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "<init>", "(Ljava/lang/String;Lge/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c4;", "()Lge/c4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.d1$c, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsGraphicText egdsGraphicText;

        public Disclaimer(@NotNull String __typename, @NotNull EgdsGraphicText egdsGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsGraphicText, "egdsGraphicText");
            this.__typename = __typename;
            this.egdsGraphicText = egdsGraphicText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getEgdsGraphicText() {
            return this.egdsGraphicText;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.egdsGraphicText, disclaimer.egdsGraphicText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsGraphicText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", egdsGraphicText=" + this.egdsGraphicText + ")";
        }
    }

    /* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/d1$d;", "", "", "__typename", "Lp60/n1;", "tripsUIExternalRecommendationItemDialogFooterButton", "<init>", "(Ljava/lang/String;Lp60/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/n1;", "()Lp60/n1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.d1$d, reason: from toString */
    public static final /* data */ class FooterButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIExternalRecommendationItemDialogFooterButton tripsUIExternalRecommendationItemDialogFooterButton;

        public FooterButton(@NotNull String __typename, @NotNull TripsUIExternalRecommendationItemDialogFooterButton tripsUIExternalRecommendationItemDialogFooterButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIExternalRecommendationItemDialogFooterButton, "tripsUIExternalRecommendationItemDialogFooterButton");
            this.__typename = __typename;
            this.tripsUIExternalRecommendationItemDialogFooterButton = tripsUIExternalRecommendationItemDialogFooterButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIExternalRecommendationItemDialogFooterButton getTripsUIExternalRecommendationItemDialogFooterButton() {
            return this.tripsUIExternalRecommendationItemDialogFooterButton;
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
            if (!(other instanceof FooterButton)) {
                return false;
            }
            FooterButton footerButton = (FooterButton) other;
            return Intrinsics.m123810e(this.__typename, footerButton.__typename) && Intrinsics.m123810e(this.tripsUIExternalRecommendationItemDialogFooterButton, footerButton.tripsUIExternalRecommendationItemDialogFooterButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIExternalRecommendationItemDialogFooterButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterButton(__typename=" + this.__typename + ", tripsUIExternalRecommendationItemDialogFooterButton=" + this.tripsUIExternalRecommendationItemDialogFooterButton + ")";
        }
    }

    /* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/d1$e;", "", "", "__typename", "Lp60/a3;", "tripsUISelect", "<init>", "(Ljava/lang/String;Lp60/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/a3;", "()Lp60/a3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.d1$e, reason: from toString */
    public static final /* data */ class TimeOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISelect tripsUISelect;

        public TimeOptions(@NotNull String __typename, @NotNull TripsUISelect tripsUISelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISelect, "tripsUISelect");
            this.__typename = __typename;
            this.tripsUISelect = tripsUISelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISelect getTripsUISelect() {
            return this.tripsUISelect;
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
            if (!(other instanceof TimeOptions)) {
                return false;
            }
            TimeOptions timeOptions = (TimeOptions) other;
            return Intrinsics.m123810e(this.__typename, timeOptions.__typename) && Intrinsics.m123810e(this.tripsUISelect, timeOptions.tripsUISelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimeOptions(__typename=" + this.__typename + ", tripsUISelect=" + this.tripsUISelect + ")";
        }
    }

    public TripsUIExternalRecommendationItemAddToItineraryButtonDialog(String str, @NotNull DateOptions dateOptions, @NotNull TimeOptions timeOptions, Disclaimer disclaimer, @NotNull Dialog dialog, @NotNull List<FooterButton> footerButtons) {
        Intrinsics.checkNotNullParameter(dateOptions, "dateOptions");
        Intrinsics.checkNotNullParameter(timeOptions, "timeOptions");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(footerButtons, "footerButtons");
        this.header = str;
        this.dateOptions = dateOptions;
        this.timeOptions = timeOptions;
        this.disclaimer = disclaimer;
        this.dialog = dialog;
        this.footerButtons = footerButtons;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DateOptions getDateOptions() {
        return this.dateOptions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    /* renamed from: c, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: d */
    public final List<FooterButton> m186142d() {
        return this.footerButtons;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIExternalRecommendationItemAddToItineraryButtonDialog)) {
            return false;
        }
        TripsUIExternalRecommendationItemAddToItineraryButtonDialog tripsUIExternalRecommendationItemAddToItineraryButtonDialog = (TripsUIExternalRecommendationItemAddToItineraryButtonDialog) other;
        return Intrinsics.m123810e(this.header, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.header) && Intrinsics.m123810e(this.dateOptions, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.dateOptions) && Intrinsics.m123810e(this.timeOptions, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.timeOptions) && Intrinsics.m123810e(this.disclaimer, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.disclaimer) && Intrinsics.m123810e(this.dialog, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.dialog) && Intrinsics.m123810e(this.footerButtons, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.footerButtons);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TimeOptions getTimeOptions() {
        return this.timeOptions;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.dateOptions.hashCode()) * 31) + this.timeOptions.hashCode()) * 31;
        Disclaimer disclaimer = this.disclaimer;
        return ((((iHashCode + (disclaimer != null ? disclaimer.hashCode() : 0)) * 31) + this.dialog.hashCode()) * 31) + this.footerButtons.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIExternalRecommendationItemAddToItineraryButtonDialog(header=" + this.header + ", dateOptions=" + this.dateOptions + ", timeOptions=" + this.timeOptions + ", disclaimer=" + this.disclaimer + ", dialog=" + this.dialog + ", footerButtons=" + this.footerButtons + ")";
    }
}
