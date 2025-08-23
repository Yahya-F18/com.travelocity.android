package c60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ge.EgdsPlainText;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUILinkActionButton;
import t50.TripsUISheetToolbar;

/* compiled from: TripsUIThirdPartyConsentSheet.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001:\u0006&\u001f#159B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010\u0016R&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b(\u0010+R \u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010'\u0012\u0004\b.\u0010-\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lc60/a;", "Lma/m0;", "Lc60/a$f;", "toolbar", "Lc60/a$d;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "primary", "", "secondaries", "Lc60/a$e;", "redirectInstructions", "footerText", "Lc60/a$c;", "footer", "Lc60/a$b;", "consentButton", "Lc60/a$a;", "analytics", "<init>", "(Lc60/a$f;Lc60/a$d;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lc60/a$c;Lc60/a$b;Lc60/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lc60/a$f;", "i", "()Lc60/a$f;", "e", "Lc60/a$d;", "()Lc60/a$d;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Ljava/util/List;", "h", "()Ljava/util/List;", "getSecondaries$annotations", "()V", "getFooterText$annotations", "j", "Lc60/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lc60/a$c;", "k", "Lc60/a$b;", "b", "()Lc60/a$b;", "l", "Lc60/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc60/a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c60.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIThirdPartyConsentSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Image image;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RedirectInstruction> redirectInstructions;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String footerText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Footer footer;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConsentButton consentButton;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* compiled from: TripsUIThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc60/a$a;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c60.a$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public Analytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, analytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsUIThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc60/a$b;", "", "", "__typename", "Lt50/f3;", "tripsUILinkActionButton", "<init>", "(Ljava/lang/String;Lt50/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/f3;", "()Lt50/f3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c60.a$b, reason: from toString */
    public static final /* data */ class ConsentButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUILinkActionButton tripsUILinkActionButton;

        public ConsentButton(@NotNull String __typename, @NotNull TripsUILinkActionButton tripsUILinkActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUILinkActionButton, "tripsUILinkActionButton");
            this.__typename = __typename;
            this.tripsUILinkActionButton = tripsUILinkActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUILinkActionButton getTripsUILinkActionButton() {
            return this.tripsUILinkActionButton;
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
            if (!(other instanceof ConsentButton)) {
                return false;
            }
            ConsentButton consentButton = (ConsentButton) other;
            return Intrinsics.m123810e(this.__typename, consentButton.__typename) && Intrinsics.m123810e(this.tripsUILinkActionButton, consentButton.tripsUILinkActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUILinkActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsentButton(__typename=" + this.__typename + ", tripsUILinkActionButton=" + this.tripsUILinkActionButton + ")";
        }
    }

    /* compiled from: TripsUIThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc60/a$c;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "<init>", "(Ljava/lang/String;Lge/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/p6;", "()Lge/p6;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c60.a$c, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPlainText egdsPlainText;

        public Footer(@NotNull String __typename, @NotNull EgdsPlainText egdsPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPlainText, "egdsPlainText");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.egdsPlainText, footer.egdsPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ")";
        }
    }

    /* compiled from: TripsUIThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lc60/a$d;", "", "", "url", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c60.a$d, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public Image(@NotNull String url, @NotNull String description) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(description, "description");
            this.url = url;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.url, image.url) && Intrinsics.m123810e(this.description, image.description);
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(url=" + this.url + ", description=" + this.description + ")";
        }
    }

    /* compiled from: TripsUIThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc60/a$e;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "<init>", "(Ljava/lang/String;Lge/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/p6;", "()Lge/p6;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c60.a$e, reason: from toString */
    public static final /* data */ class RedirectInstruction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPlainText egdsPlainText;

        public RedirectInstruction(@NotNull String __typename, @NotNull EgdsPlainText egdsPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPlainText, "egdsPlainText");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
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
            if (!(other instanceof RedirectInstruction)) {
                return false;
            }
            RedirectInstruction redirectInstruction = (RedirectInstruction) other;
            return Intrinsics.m123810e(this.__typename, redirectInstruction.__typename) && Intrinsics.m123810e(this.egdsPlainText, redirectInstruction.egdsPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedirectInstruction(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ")";
        }
    }

    /* compiled from: TripsUIThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc60/a$f;", "", "", "__typename", "Lt50/g4;", "tripsUISheetToolbar", "<init>", "(Ljava/lang/String;Lt50/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/g4;", "()Lt50/g4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c60.a$f, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISheetToolbar tripsUISheetToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUISheetToolbar tripsUISheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISheetToolbar, "tripsUISheetToolbar");
            this.__typename = __typename;
            this.tripsUISheetToolbar = tripsUISheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISheetToolbar getTripsUISheetToolbar() {
            return this.tripsUISheetToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUISheetToolbar, toolbar.tripsUISheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUISheetToolbar=" + this.tripsUISheetToolbar + ")";
        }
    }

    public TripsUIThirdPartyConsentSheet(@NotNull Toolbar toolbar, @NotNull Image image, @NotNull String primary, @NotNull List<String> secondaries, @NotNull List<RedirectInstruction> redirectInstructions, @NotNull String footerText, @NotNull Footer footer, @NotNull ConsentButton consentButton, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(redirectInstructions, "redirectInstructions");
        Intrinsics.checkNotNullParameter(footerText, "footerText");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(consentButton, "consentButton");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.toolbar = toolbar;
        this.image = image;
        this.primary = primary;
        this.secondaries = secondaries;
        this.redirectInstructions = redirectInstructions;
        this.footerText = footerText;
        this.footer = footer;
        this.consentButton = consentButton;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ConsentButton getConsentButton() {
        return this.consentButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIThirdPartyConsentSheet)) {
            return false;
        }
        TripsUIThirdPartyConsentSheet tripsUIThirdPartyConsentSheet = (TripsUIThirdPartyConsentSheet) other;
        return Intrinsics.m123810e(this.toolbar, tripsUIThirdPartyConsentSheet.toolbar) && Intrinsics.m123810e(this.image, tripsUIThirdPartyConsentSheet.image) && Intrinsics.m123810e(this.primary, tripsUIThirdPartyConsentSheet.primary) && Intrinsics.m123810e(this.secondaries, tripsUIThirdPartyConsentSheet.secondaries) && Intrinsics.m123810e(this.redirectInstructions, tripsUIThirdPartyConsentSheet.redirectInstructions) && Intrinsics.m123810e(this.footerText, tripsUIThirdPartyConsentSheet.footerText) && Intrinsics.m123810e(this.footer, tripsUIThirdPartyConsentSheet.footer) && Intrinsics.m123810e(this.consentButton, tripsUIThirdPartyConsentSheet.consentButton) && Intrinsics.m123810e(this.analytics, tripsUIThirdPartyConsentSheet.analytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: g */
    public final List<RedirectInstruction> m31563g() {
        return this.redirectInstructions;
    }

    @NotNull
    /* renamed from: h */
    public final List<String> m31564h() {
        return this.secondaries;
    }

    public int hashCode() {
        return (((((((((((((((this.toolbar.hashCode() * 31) + this.image.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.redirectInstructions.hashCode()) * 31) + this.footerText.hashCode()) * 31) + this.footer.hashCode()) * 31) + this.consentButton.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    public String toString() {
        return "TripsUIThirdPartyConsentSheet(toolbar=" + this.toolbar + ", image=" + this.image + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", redirectInstructions=" + this.redirectInstructions + ", footerText=" + this.footerText + ", footer=" + this.footer + ", consentButton=" + this.consentButton + ", analytics=" + this.analytics + ")";
    }
}
