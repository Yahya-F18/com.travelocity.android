package od0;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsStandardBadge;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.EnumC46996bm;
import md0.EnumC51124vm;
import md0.VideoExperienceCarousalRequestInput;
import md0.fn1;
import md0.hz2;
import md0.uh1;
import md0.v33;
import md0.vh1;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;
import pd0.C59908m;
import pd0.C59929w0;
import qa.InterfaceC62145g;
import qd0.VideoExperienceAnalyticEvent;
import qd0.VideoExperienceCarousalImpressesionAnalyticsV2Fragment;
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;
import qd0.VideoExperienceImpressionAnalyticEventV2Fragment;
import sd0.C68262a;

/* compiled from: VideoExperienceCarousalQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b9\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:1,-./0123456789:;<=>?@A%B+CDEFGHIJKLMNOPQR(STUVWXYB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006Z"}, m122960d2 = {"Lod0/a;", "Lma/y0;", "Lod0/a$n;", "Lmd0/u40;", "context", "Lmd0/e05;", "videoExperienceCarousalRequest", "<init>", "(Lmd0/u40;Lmd0/e05;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/e05;", "()Lmd0/e05;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "n", "v0", "m", "t", "g", PhoneLaunchActivity.TAG, "k0", "f0", "z", "h0", "b0", "i", "x", "i0", "s0", "w0", "u0", "r0", "e", "j", "w", Defaults.ABLY_VERSION_PARAM, "d0", "s", "r", "k", "u", "p", "j0", "l0", "t0", "m0", "n0", "o0", "q0", "d", "p0", "c0", "h", "q", "o", "e0", "y", "g0", "a0", "l", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VideoExperienceCarousalQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f227777d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final VideoExperienceCarousalRequestInput videoExperienceCarousalRequest;

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b#\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b$\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b%\u0010\u0011R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b \u0010'¨\u0006*"}, m122960d2 = {"Lod0/a$a;", "", "Lod0/a$d0;", "interactionAnalytics", "Lod0/a$c;", "avatar", "", "shopName", "shopUrl", "avatarAccessibility", "legalDisclaimer", "legalDisclaimerAccessibility", "Lod0/a$k;", "clickAnalytics", "<init>", "(Lod0/a$d0;Lod0/a$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lod0/a$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$d0;", "d", "()Lod0/a$d0;", "b", "Lod0/a$c;", "()Lod0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "g", "h", "e", PhoneLaunchActivity.TAG, "Lod0/a$k;", "()Lod0/a$k;", "getClickAnalytics$annotations", "()V", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$a, reason: from toString */
    public static final /* data */ class AffiliateProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final InteractionAnalytics interactionAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Avatar avatar;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String shopName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String shopUrl;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String avatarAccessibility;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String legalDisclaimer;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String legalDisclaimerAccessibility;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickAnalytics clickAnalytics;

        public AffiliateProfile(InteractionAnalytics interactionAnalytics, @NotNull Avatar avatar, String str, String str2, String str3, String str4, String str5, @NotNull ClickAnalytics clickAnalytics) {
            Intrinsics.checkNotNullParameter(avatar, "avatar");
            Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
            this.interactionAnalytics = interactionAnalytics;
            this.avatar = avatar;
            this.shopName = str;
            this.shopUrl = str2;
            this.avatarAccessibility = str3;
            this.legalDisclaimer = str4;
            this.legalDisclaimerAccessibility = str5;
            this.clickAnalytics = clickAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Avatar getAvatar() {
            return this.avatar;
        }

        /* renamed from: b, reason: from getter */
        public final String getAvatarAccessibility() {
            return this.avatarAccessibility;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final InteractionAnalytics getInteractionAnalytics() {
            return this.interactionAnalytics;
        }

        /* renamed from: e, reason: from getter */
        public final String getLegalDisclaimer() {
            return this.legalDisclaimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AffiliateProfile)) {
                return false;
            }
            AffiliateProfile affiliateProfile = (AffiliateProfile) other;
            return Intrinsics.m123810e(this.interactionAnalytics, affiliateProfile.interactionAnalytics) && Intrinsics.m123810e(this.avatar, affiliateProfile.avatar) && Intrinsics.m123810e(this.shopName, affiliateProfile.shopName) && Intrinsics.m123810e(this.shopUrl, affiliateProfile.shopUrl) && Intrinsics.m123810e(this.avatarAccessibility, affiliateProfile.avatarAccessibility) && Intrinsics.m123810e(this.legalDisclaimer, affiliateProfile.legalDisclaimer) && Intrinsics.m123810e(this.legalDisclaimerAccessibility, affiliateProfile.legalDisclaimerAccessibility) && Intrinsics.m123810e(this.clickAnalytics, affiliateProfile.clickAnalytics);
        }

        /* renamed from: f, reason: from getter */
        public final String getLegalDisclaimerAccessibility() {
            return this.legalDisclaimerAccessibility;
        }

        /* renamed from: g, reason: from getter */
        public final String getShopName() {
            return this.shopName;
        }

        /* renamed from: h, reason: from getter */
        public final String getShopUrl() {
            return this.shopUrl;
        }

        public int hashCode() {
            InteractionAnalytics interactionAnalytics = this.interactionAnalytics;
            int iHashCode = (((interactionAnalytics == null ? 0 : interactionAnalytics.hashCode()) * 31) + this.avatar.hashCode()) * 31;
            String str = this.shopName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.shopUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.avatarAccessibility;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.legalDisclaimer;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.legalDisclaimerAccessibility;
            return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.clickAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliateProfile(interactionAnalytics=" + this.interactionAnalytics + ", avatar=" + this.avatar + ", shopName=" + this.shopName + ", shopUrl=" + this.shopUrl + ", avatarAccessibility=" + this.avatarAccessibility + ", legalDisclaimer=" + this.legalDisclaimer + ", legalDisclaimerAccessibility=" + this.legalDisclaimerAccessibility + ", clickAnalytics=" + this.clickAnalytics + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$a0;", "", "", "__typename", "Lqd0/e;", "videoExperienceCarousalImpressesionAnalyticsV2Fragment", "<init>", "(Ljava/lang/String;Lqd0/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/e;", "()Lqd0/e;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$a0, reason: from toString */
    public static final /* data */ class ImpressionAnalyticsV21 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment;

        public ImpressionAnalyticsV21(@NotNull String __typename, @NotNull VideoExperienceCarousalImpressesionAnalyticsV2Fragment videoExperienceCarousalImpressesionAnalyticsV2Fragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceCarousalImpressesionAnalyticsV2Fragment, "videoExperienceCarousalImpressesionAnalyticsV2Fragment");
            this.__typename = __typename;
            this.videoExperienceCarousalImpressesionAnalyticsV2Fragment = videoExperienceCarousalImpressesionAnalyticsV2Fragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceCarousalImpressesionAnalyticsV2Fragment getVideoExperienceCarousalImpressesionAnalyticsV2Fragment() {
            return this.videoExperienceCarousalImpressesionAnalyticsV2Fragment;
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
            if (!(other instanceof ImpressionAnalyticsV21)) {
                return false;
            }
            ImpressionAnalyticsV21 impressionAnalyticsV21 = (ImpressionAnalyticsV21) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalyticsV21.__typename) && Intrinsics.m123810e(this.videoExperienceCarousalImpressesionAnalyticsV2Fragment, impressionAnalyticsV21.videoExperienceCarousalImpressesionAnalyticsV2Fragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceCarousalImpressesionAnalyticsV2Fragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalyticsV21(__typename=" + this.__typename + ", videoExperienceCarousalImpressesionAnalyticsV2Fragment=" + this.videoExperienceCarousalImpressesionAnalyticsV2Fragment + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod0/a$b;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public Analytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.eventType = vr0Var;
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return this.eventType == analytics.eventType && Intrinsics.m123810e(this.linkName, analytics.linkName) && Intrinsics.m123810e(this.referrerId, analytics.referrerId);
        }

        public int hashCode() {
            vr0 vr0Var = this.eventType;
            return ((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lod0/a$b0;", "", "Lod0/a$i;", "carouselPresented", "<init>", "(Lod0/a$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$i;", "()Lod0/a$i;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$b0, reason: from toString */
    public static final /* data */ class ImpressionAnalyticsV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CarouselPresented carouselPresented;

        public ImpressionAnalyticsV2(CarouselPresented carouselPresented) {
            this.carouselPresented = carouselPresented;
        }

        /* renamed from: a, reason: from getter */
        public final CarouselPresented getCarouselPresented() {
            return this.carouselPresented;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImpressionAnalyticsV2) && Intrinsics.m123810e(this.carouselPresented, ((ImpressionAnalyticsV2) other).carouselPresented);
        }

        public int hashCode() {
            CarouselPresented carouselPresented = this.carouselPresented;
            if (carouselPresented == null) {
                return 0;
            }
            return carouselPresented.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalyticsV2(carouselPresented=" + this.carouselPresented + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, m122960d2 = {"Lod0/a$c;", "", "Lod0/a$s;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "border", "Lod0/a$r;", IconElement.JSON_PROPERTY_ICON, "Lmd0/vm;", "size", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lod0/a$s;ZLod0/a$r;Lmd0/vm;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lod0/a$s;", "b", "Z", "()Z", "Lod0/a$r;", "()Lod0/a$r;", "d", "Lmd0/vm;", "()Lmd0/vm;", "e", "Ljava/lang/String;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$c, reason: from toString */
    public static final /* data */ class Avatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean border;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EnumC51124vm size;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String text;

        public Avatar(Image image, boolean z14, Icon icon, EnumC51124vm enumC51124vm, String str) {
            this.image = image;
            this.border = z14;
            this.icon = icon;
            this.size = enumC51124vm;
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getBorder() {
            return this.border;
        }

        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* renamed from: d, reason: from getter */
        public final EnumC51124vm getSize() {
            return this.size;
        }

        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Avatar)) {
                return false;
            }
            Avatar avatar = (Avatar) other;
            return Intrinsics.m123810e(this.image, avatar.image) && this.border == avatar.border && Intrinsics.m123810e(this.icon, avatar.icon) && this.size == avatar.size && Intrinsics.m123810e(this.text, avatar.text);
        }

        public int hashCode() {
            Image image = this.image;
            int iHashCode = (((image == null ? 0 : image.hashCode()) * 31) + Boolean.hashCode(this.border)) * 31;
            Icon icon = this.icon;
            int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
            EnumC51124vm enumC51124vm = this.size;
            int iHashCode3 = (iHashCode2 + (enumC51124vm == null ? 0 : enumC51124vm.hashCode())) * 31;
            String str = this.text;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Avatar(image=" + this.image + ", border=" + this.border + ", icon=" + this.icon + ", size=" + this.size + ", text=" + this.text + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$c0;", "", "", "__typename", "Lqd0/a;", "videoExperienceAnalyticEvent", "<init>", "(Ljava/lang/String;Lqd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/a;", "()Lqd0/a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$c0, reason: from toString */
    public static final /* data */ class InteractionAnalytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceAnalyticEvent videoExperienceAnalyticEvent;

        public InteractionAnalytics1(@NotNull String __typename, @NotNull VideoExperienceAnalyticEvent videoExperienceAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceAnalyticEvent, "videoExperienceAnalyticEvent");
            this.__typename = __typename;
            this.videoExperienceAnalyticEvent = videoExperienceAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceAnalyticEvent getVideoExperienceAnalyticEvent() {
            return this.videoExperienceAnalyticEvent;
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
            if (!(other instanceof InteractionAnalytics1)) {
                return false;
            }
            InteractionAnalytics1 interactionAnalytics1 = (InteractionAnalytics1) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalytics1.__typename) && Intrinsics.m123810e(this.videoExperienceAnalyticEvent, interactionAnalytics1.videoExperienceAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalytics1(__typename=" + this.__typename + ", videoExperienceAnalyticEvent=" + this.videoExperienceAnalyticEvent + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$d;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$d, reason: from toString */
    public static final /* data */ class Badge1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge1(@NotNull String __typename, EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof Badge1)) {
                return false;
            }
            Badge1 badge1 = (Badge1) other;
            return Intrinsics.m123810e(this.__typename, badge1.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge1.egdsStandardBadge);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStandardBadge egdsStandardBadge = this.egdsStandardBadge;
            return iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode());
        }

        @NotNull
        public String toString() {
            return "Badge1(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$d0;", "", "", "__typename", "Lqd0/a;", "videoExperienceAnalyticEvent", "<init>", "(Ljava/lang/String;Lqd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/a;", "()Lqd0/a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$d0, reason: from toString */
    public static final /* data */ class InteractionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceAnalyticEvent videoExperienceAnalyticEvent;

        public InteractionAnalytics(@NotNull String __typename, @NotNull VideoExperienceAnalyticEvent videoExperienceAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceAnalyticEvent, "videoExperienceAnalyticEvent");
            this.__typename = __typename;
            this.videoExperienceAnalyticEvent = videoExperienceAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceAnalyticEvent getVideoExperienceAnalyticEvent() {
            return this.videoExperienceAnalyticEvent;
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
            if (!(other instanceof InteractionAnalytics)) {
                return false;
            }
            InteractionAnalytics interactionAnalytics = (InteractionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalytics.__typename) && Intrinsics.m123810e(this.videoExperienceAnalyticEvent, interactionAnalytics.videoExperienceAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalytics(__typename=" + this.__typename + ", videoExperienceAnalyticEvent=" + this.videoExperienceAnalyticEvent + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$e;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$e, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge(@NotNull String __typename, EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge.egdsStandardBadge);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStandardBadge egdsStandardBadge = this.egdsStandardBadge;
            return iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode());
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$e0;", "", "", "__typename", "Lqd0/a;", "videoExperienceAnalyticEvent", "<init>", "(Ljava/lang/String;Lqd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/a;", "()Lqd0/a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$e0, reason: from toString */
    public static final /* data */ class InteractionAnalyticsList1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceAnalyticEvent videoExperienceAnalyticEvent;

        public InteractionAnalyticsList1(@NotNull String __typename, @NotNull VideoExperienceAnalyticEvent videoExperienceAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceAnalyticEvent, "videoExperienceAnalyticEvent");
            this.__typename = __typename;
            this.videoExperienceAnalyticEvent = videoExperienceAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceAnalyticEvent getVideoExperienceAnalyticEvent() {
            return this.videoExperienceAnalyticEvent;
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
            if (!(other instanceof InteractionAnalyticsList1)) {
                return false;
            }
            InteractionAnalyticsList1 interactionAnalyticsList1 = (InteractionAnalyticsList1) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalyticsList1.__typename) && Intrinsics.m123810e(this.videoExperienceAnalyticEvent, interactionAnalyticsList1.videoExperienceAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalyticsList1(__typename=" + this.__typename + ", videoExperienceAnalyticEvent=" + this.videoExperienceAnalyticEvent + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$f;", "", "", "__typename", "Lod0/a$k0;", "onMark", "<init>", "(Ljava/lang/String;Lod0/a$k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lod0/a$k0;", "()Lod0/a$k0;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$f, reason: from toString */
    public static final /* data */ class Brand {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMark onMark;

        public Brand(@NotNull String __typename, OnMark onMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMark = onMark;
        }

        /* renamed from: a, reason: from getter */
        public final OnMark getOnMark() {
            return this.onMark;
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
            if (!(other instanceof Brand)) {
                return false;
            }
            Brand brand = (Brand) other;
            return Intrinsics.m123810e(this.__typename, brand.__typename) && Intrinsics.m123810e(this.onMark, brand.onMark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMark onMark = this.onMark;
            return iHashCode + (onMark == null ? 0 : onMark.hashCode());
        }

        @NotNull
        public String toString() {
            return "Brand(__typename=" + this.__typename + ", onMark=" + this.onMark + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$f0;", "", "", "__typename", "Lqd0/a;", "videoExperienceAnalyticEvent", "<init>", "(Ljava/lang/String;Lqd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/a;", "()Lqd0/a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$f0, reason: from toString */
    public static final /* data */ class InteractionAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceAnalyticEvent videoExperienceAnalyticEvent;

        public InteractionAnalyticsList(@NotNull String __typename, @NotNull VideoExperienceAnalyticEvent videoExperienceAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceAnalyticEvent, "videoExperienceAnalyticEvent");
            this.__typename = __typename;
            this.videoExperienceAnalyticEvent = videoExperienceAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceAnalyticEvent getVideoExperienceAnalyticEvent() {
            return this.videoExperienceAnalyticEvent;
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
            if (!(other instanceof InteractionAnalyticsList)) {
                return false;
            }
            InteractionAnalyticsList interactionAnalyticsList = (InteractionAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalyticsList.__typename) && Intrinsics.m123810e(this.videoExperienceAnalyticEvent, interactionAnalyticsList.videoExperienceAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalyticsList(__typename=" + this.__typename + ", videoExperienceAnalyticEvent=" + this.videoExperienceAnalyticEvent + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lod0/a$g;", "", "Lod0/a$f;", "brand", "", "subTitle", "<init>", "(Lod0/a$f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$f;", "()Lod0/a$f;", "b", "Ljava/lang/String;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$g, reason: from toString */
    public static final /* data */ class BrandLogo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Brand brand;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subTitle;

        public BrandLogo(@NotNull Brand brand, @NotNull String subTitle) {
            Intrinsics.checkNotNullParameter(brand, "brand");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            this.brand = brand;
            this.subTitle = subTitle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Brand getBrand() {
            return this.brand;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrandLogo)) {
                return false;
            }
            BrandLogo brandLogo = (BrandLogo) other;
            return Intrinsics.m123810e(this.brand, brandLogo.brand) && Intrinsics.m123810e(this.subTitle, brandLogo.subTitle);
        }

        public int hashCode() {
            return (this.brand.hashCode() * 31) + this.subTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandLogo(brand=" + this.brand + ", subTitle=" + this.subTitle + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$g0;", "", "", "__typename", "Lqd0/l;", "videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment", "<init>", "(Ljava/lang/String;Lqd0/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/l;", "()Lqd0/l;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$g0, reason: from toString */
    public static final /* data */ class InteractionAnalyticsV21 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;

        public InteractionAnalyticsV21(@NotNull String __typename, @NotNull VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment, "videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment");
            this.__typename = __typename;
            this.videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment() {
            return this.videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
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
            if (!(other instanceof InteractionAnalyticsV21)) {
                return false;
            }
            InteractionAnalyticsV21 interactionAnalyticsV21 = (InteractionAnalyticsV21) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalyticsV21.__typename) && Intrinsics.m123810e(this.videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment, interactionAnalyticsV21.videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalyticsV21(__typename=" + this.__typename + ", videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment=" + this.videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lod0/a$h;", "", "", "primary", "Lod0/a$b;", "analytics", "Lod0/a$q;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lod0/a$b;Lod0/a$q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lod0/a$b;", "()Lod0/a$b;", "Lod0/a$q;", "()Lod0/a$q;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$h, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon1 icon;

        public Button(String str, Analytics analytics, Icon1 icon1) {
            this.primary = str;
            this.analytics = analytics;
            this.icon = icon1;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.primary, button.primary) && Intrinsics.m123810e(this.analytics, button.analytics) && Intrinsics.m123810e(this.icon, button.icon);
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Analytics analytics = this.analytics;
            int iHashCode2 = (iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31;
            Icon1 icon1 = this.icon;
            return iHashCode2 + (icon1 != null ? icon1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(primary=" + this.primary + ", analytics=" + this.analytics + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$h0;", "", "", "__typename", "Lqd0/y;", "videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment", "<init>", "(Ljava/lang/String;Lqd0/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/y;", "()Lqd0/y;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$h0, reason: from toString */
    public static final /* data */ class InteractionAnalyticsV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;

        public InteractionAnalyticsV2(@NotNull String __typename, @NotNull VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment, "videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment");
            this.__typename = __typename;
            this.videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment = videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment getVideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment() {
            return this.videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;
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
            if (!(other instanceof InteractionAnalyticsV2)) {
                return false;
            }
            InteractionAnalyticsV2 interactionAnalyticsV2 = (InteractionAnalyticsV2) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalyticsV2.__typename) && Intrinsics.m123810e(this.videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment, interactionAnalyticsV2.videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalyticsV2(__typename=" + this.__typename + ", videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment=" + this.videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$i;", "", "", "__typename", "Lqd0/d0;", "videoExperienceImpressionAnalyticEventV2Fragment", "<init>", "(Ljava/lang/String;Lqd0/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/d0;", "()Lqd0/d0;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$i, reason: from toString */
    public static final /* data */ class CarouselPresented {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment;

        public CarouselPresented(@NotNull String __typename, @NotNull VideoExperienceImpressionAnalyticEventV2Fragment videoExperienceImpressionAnalyticEventV2Fragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceImpressionAnalyticEventV2Fragment, "videoExperienceImpressionAnalyticEventV2Fragment");
            this.__typename = __typename;
            this.videoExperienceImpressionAnalyticEventV2Fragment = videoExperienceImpressionAnalyticEventV2Fragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceImpressionAnalyticEventV2Fragment getVideoExperienceImpressionAnalyticEventV2Fragment() {
            return this.videoExperienceImpressionAnalyticEventV2Fragment;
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
            if (!(other instanceof CarouselPresented)) {
                return false;
            }
            CarouselPresented carouselPresented = (CarouselPresented) other;
            return Intrinsics.m123810e(this.__typename, carouselPresented.__typename) && Intrinsics.m123810e(this.videoExperienceImpressionAnalyticEventV2Fragment, carouselPresented.videoExperienceImpressionAnalyticEventV2Fragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceImpressionAnalyticEventV2Fragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarouselPresented(__typename=" + this.__typename + ", videoExperienceImpressionAnalyticEventV2Fragment=" + this.videoExperienceImpressionAnalyticEventV2Fragment + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod0/a$i0;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$i0, reason: from toString */
    public static final /* data */ class LeftSwipeAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public LeftSwipeAnalytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.eventType = vr0Var;
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LeftSwipeAnalytics)) {
                return false;
            }
            LeftSwipeAnalytics leftSwipeAnalytics = (LeftSwipeAnalytics) other;
            return this.eventType == leftSwipeAnalytics.eventType && Intrinsics.m123810e(this.linkName, leftSwipeAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, leftSwipeAnalytics.referrerId);
        }

        public int hashCode() {
            vr0 vr0Var = this.eventType;
            return ((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftSwipeAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod0/a$j;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$j, reason: from toString */
    public static final /* data */ class ClickAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public ClickAnalytic(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.eventType = vr0Var;
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickAnalytic)) {
                return false;
            }
            ClickAnalytic clickAnalytic = (ClickAnalytic) other;
            return this.eventType == clickAnalytic.eventType && Intrinsics.m123810e(this.linkName, clickAnalytic.linkName) && Intrinsics.m123810e(this.referrerId, clickAnalytic.referrerId);
        }

        public int hashCode() {
            vr0 vr0Var = this.eventType;
            return ((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytic(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lod0/a$j0;", "", "", "closeAccessibility", "hideAccessibility", "hideAccessibleControlsText", "hideActionAccessibility", "showAccessibility", "showAccessibleControlsText", "showActionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$j0, reason: from toString */
    public static final /* data */ class MoreOptionControls {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String closeAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String hideAccessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String hideAccessibleControlsText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String hideActionAccessibility;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String showAccessibility;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String showAccessibleControlsText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String showActionAccessibility;

        public MoreOptionControls(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.closeAccessibility = str;
            this.hideAccessibility = str2;
            this.hideAccessibleControlsText = str3;
            this.hideActionAccessibility = str4;
            this.showAccessibility = str5;
            this.showAccessibleControlsText = str6;
            this.showActionAccessibility = str7;
        }

        /* renamed from: a, reason: from getter */
        public final String getCloseAccessibility() {
            return this.closeAccessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getHideAccessibility() {
            return this.hideAccessibility;
        }

        /* renamed from: c, reason: from getter */
        public final String getHideAccessibleControlsText() {
            return this.hideAccessibleControlsText;
        }

        /* renamed from: d, reason: from getter */
        public final String getHideActionAccessibility() {
            return this.hideActionAccessibility;
        }

        /* renamed from: e, reason: from getter */
        public final String getShowAccessibility() {
            return this.showAccessibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreOptionControls)) {
                return false;
            }
            MoreOptionControls moreOptionControls = (MoreOptionControls) other;
            return Intrinsics.m123810e(this.closeAccessibility, moreOptionControls.closeAccessibility) && Intrinsics.m123810e(this.hideAccessibility, moreOptionControls.hideAccessibility) && Intrinsics.m123810e(this.hideAccessibleControlsText, moreOptionControls.hideAccessibleControlsText) && Intrinsics.m123810e(this.hideActionAccessibility, moreOptionControls.hideActionAccessibility) && Intrinsics.m123810e(this.showAccessibility, moreOptionControls.showAccessibility) && Intrinsics.m123810e(this.showAccessibleControlsText, moreOptionControls.showAccessibleControlsText) && Intrinsics.m123810e(this.showActionAccessibility, moreOptionControls.showActionAccessibility);
        }

        /* renamed from: f, reason: from getter */
        public final String getShowAccessibleControlsText() {
            return this.showAccessibleControlsText;
        }

        /* renamed from: g, reason: from getter */
        public final String getShowActionAccessibility() {
            return this.showActionAccessibility;
        }

        public int hashCode() {
            String str = this.closeAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.hideAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.hideAccessibleControlsText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.hideActionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.showAccessibility;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.showAccessibleControlsText;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.showActionAccessibility;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MoreOptionControls(closeAccessibility=" + this.closeAccessibility + ", hideAccessibility=" + this.hideAccessibility + ", hideAccessibleControlsText=" + this.hideAccessibleControlsText + ", hideActionAccessibility=" + this.hideActionAccessibility + ", showAccessibility=" + this.showAccessibility + ", showAccessibleControlsText=" + this.showAccessibleControlsText + ", showActionAccessibility=" + this.showActionAccessibility + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod0/a$k;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$k, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public ClickAnalytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.eventType = vr0Var;
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return this.eventType == clickAnalytics.eventType && Intrinsics.m123810e(this.linkName, clickAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, clickAnalytics.referrerId);
        }

        public int hashCode() {
            vr0 vr0Var = this.eventType;
            return ((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lod0/a$k0;", "", "", "id", "token", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$k0, reason: from toString */
    public static final /* data */ class OnMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public OnMark(@NotNull String id4, @NotNull String token, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.token = token;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMark)) {
                return false;
            }
            OnMark onMark = (OnMark) other;
            return Intrinsics.m123810e(this.id, onMark.id) && Intrinsics.m123810e(this.token, onMark.token) && Intrinsics.m123810e(this.description, onMark.description);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.token.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMark(id=" + this.id + ", token=" + this.token + ", description=" + this.description + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lod0/a$l;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$l, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m179022a() {
            return "query VideoExperienceCarousal($context: ContextInput!, $videoExperienceCarousalRequest: VideoExperienceCarousalRequestInput!) { videoExperienceCarousal(context: $context, videoExperienceCarousalRequest: $videoExperienceCarousalRequest) { videoIndex watchAllText cta { relativePath value } description heading accessibility immersiveView { autoPlayEnabled brandLogo { brand { __typename ... on Mark { id token description } } subTitle } height helperScreenText helperScreenUrl navigationType width } interactionAnalyticsList { __typename ...videoExperienceAnalyticEvent } impressionAnalyticsList { __typename ...videoExperienceAnalyticEvent } interactionAnalyticsV2 { __typename ...VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment } impressionAnalyticsV2 { carouselPresented { __typename ...VideoExperienceImpressionAnalyticEventV2Fragment } } impressionAnalytics { event linkName referrerId } leftSwipeAnalytics { eventType linkName referrerId } rightSwipeAnalytics { eventType linkName referrerId } watchAllAnalytics { eventType linkName referrerId } videoElements { accessibility fullVideoUrl numberOfViews price propertyName propertyId videoId rating { badge { __typename ...egdsStandardBadge } description } regionName shortVideoUrl videoTitle clickAnalytics { eventType linkName referrerId } impressionAnalytics { event linkName referrerId } immersiveViewElement { contentOverlayAccessibility accessibility actionAccessibility affiliateProfile { interactionAnalytics { __typename ...videoExperienceAnalyticEvent } avatar { image { description url aspectRatio } border icon { description spotLight id title token size } size text } shopName shopUrl avatarAccessibility legalDisclaimer legalDisclaimerAccessibility clickAnalytics { eventType linkName referrerId } } immersiveViewControls { closeAccessibility helperScreenControls { closeActionAccessibility openActionAccessibility } moreOptionControls { closeAccessibility hideAccessibility hideAccessibleControlsText hideActionAccessibility showAccessibility showAccessibleControlsText showActionAccessibility } pagingControls { accessibility nextAccessibility nextDisabledAccessibility previousAccessibility previousDisabledAccessibility } videoControls { accessibility moreOptionsAccessibility soundOffAccessibility soundOnAccessibility videoPausedAccessibility videoPlayingAccessibility } } postSummary { description price { accessibility duration price priceDescription totalPrice } priceInfo { __typename ...lodgingPriceSection } accessibility primaryText rating { badge { __typename ...egdsStandardBadge } description } secondaryText } progressionBar { interactionAnalytics { __typename ...videoExperienceAnalyticEvent } accessibility action button { primary analytics { eventType linkName referrerId } icon { id token description } } deeplink { value } } } interactionAnalyticsList { __typename ...videoExperienceAnalyticEvent } impressionAnalyticsList { __typename ...videoExperienceAnalyticEvent } interactionAnalyticsV2 { __typename ...VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment } impressionAnalyticsV2 { __typename ...VideoExperienceCarousalImpressesionAnalyticsV2Fragment } } } }  fragment videoExperienceAnalyticEvent on VideoExperienceAnalyticEvent { eventName eventVersion payload }  fragment VideoExperienceAnalyticEventV2Fragment on VideoExperienceInteractionAnalyticEvent { eventName eventVersion payload }  fragment VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment on InteractionAnalyticsV2 { scrollRight { __typename ...VideoExperienceAnalyticEventV2Fragment } scrollLeft { __typename ...VideoExperienceAnalyticEventV2Fragment } watchAllSelected { __typename ...VideoExperienceAnalyticEventV2Fragment } }  fragment VideoExperienceImpressionAnalyticEventV2Fragment on VideoExperienceImpressionAnalyticEvent { eventName eventVersion payload }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment lodgingPriceSection on LodgingCardPriceSection { badge { __typename ...egdsStandardBadge } standardBadge { standardBadge { __typename ...egdsStandardBadge } } priceSummary { displayMessagesV2: displayMessages { __typename ...priceDisplayMessage } optionsV2: options { __typename ...propertyPriceOption } priceMessagingV2: priceMessaging { __typename ...lodgingEnrichedMessage } displayMessages { lineItems { __typename ... on DisplayPrice { role price { formatted accessibilityLabel } disclaimer { content primaryUIButton { accessibility primary } } } ... on LodgingEnrichedMessage { value state icon { __typename ...icon } actions { __typename ...lodgingEnrichedMessageActionTrigger } } } } options { displayPrice { formatted } accessibilityLabel priceDisclaimer { content primaryUIButton { accessibility primary } } strikeOut { formatted } } priceMessaging { value } reassuranceMessage { __typename ...lodgingEnrichedMessage } } }  fragment VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment on InteractionAnalyticsV2 { carouselItemSelected { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewItemClosed { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewItemMute { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewItemUnmute { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewItemPlay { __typename ...VideoExperienceAnalyticEventV2Fragment } scrollUp { __typename ...VideoExperienceAnalyticEventV2Fragment } scrollDown { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewItemPaused { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewAvatarSelected { __typename ...VideoExperienceAnalyticEventV2Fragment } immersiveViewCallToAction { __typename ...VideoExperienceAnalyticEventV2Fragment } moreOptions { __typename ...VideoExperienceAnalyticEventV2Fragment } }  fragment VideoExperienceCarousalImpressesionAnalyticsV2Fragment on ImpressionAnalyticsV2 { immersiveViewItemViewedFirstQuartile { __typename ...VideoExperienceImpressionAnalyticEventV2Fragment } immersiveViewItemViewedFullQuartile { __typename ...VideoExperienceImpressionAnalyticEventV2Fragment } immersiveViewItemViewedMidQuartile { __typename ...VideoExperienceImpressionAnalyticEventV2Fragment } immersiveViewItemViewedStartQuartile { __typename ...VideoExperienceImpressionAnalyticEventV2Fragment } immersiveViewItemViewedThirdQuartile { __typename ...VideoExperienceImpressionAnalyticEventV2Fragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lod0/a$l0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "nextAccessibility", "nextDisabledAccessibility", "previousAccessibility", "previousDisabledAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getNextDisabledAccessibility$annotations", "()V", "d", "e", "getPreviousDisabledAccessibility$annotations", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$l0, reason: from toString */
    public static final /* data */ class PagingControls {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String nextAccessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String nextDisabledAccessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String previousAccessibility;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String previousDisabledAccessibility;

        public PagingControls(String str, String str2, String str3, String str4, String str5) {
            this.accessibility = str;
            this.nextAccessibility = str2;
            this.nextDisabledAccessibility = str3;
            this.previousAccessibility = str4;
            this.previousDisabledAccessibility = str5;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getNextAccessibility() {
            return this.nextAccessibility;
        }

        /* renamed from: c, reason: from getter */
        public final String getNextDisabledAccessibility() {
            return this.nextDisabledAccessibility;
        }

        /* renamed from: d, reason: from getter */
        public final String getPreviousAccessibility() {
            return this.previousAccessibility;
        }

        /* renamed from: e, reason: from getter */
        public final String getPreviousDisabledAccessibility() {
            return this.previousDisabledAccessibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PagingControls)) {
                return false;
            }
            PagingControls pagingControls = (PagingControls) other;
            return Intrinsics.m123810e(this.accessibility, pagingControls.accessibility) && Intrinsics.m123810e(this.nextAccessibility, pagingControls.nextAccessibility) && Intrinsics.m123810e(this.nextDisabledAccessibility, pagingControls.nextDisabledAccessibility) && Intrinsics.m123810e(this.previousAccessibility, pagingControls.previousAccessibility) && Intrinsics.m123810e(this.previousDisabledAccessibility, pagingControls.previousDisabledAccessibility);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.nextAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.nextDisabledAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.previousAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.previousDisabledAccessibility;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PagingControls(accessibility=" + this.accessibility + ", nextAccessibility=" + this.nextAccessibility + ", nextDisabledAccessibility=" + this.nextDisabledAccessibility + ", previousAccessibility=" + this.previousAccessibility + ", previousDisabledAccessibility=" + this.previousDisabledAccessibility + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lod0/a$m;", "", "", "relativePath", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$m, reason: from toString */
    public static final /* data */ class Cta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativePath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Cta(@NotNull String relativePath, @NotNull String value) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            Intrinsics.checkNotNullParameter(value, "value");
            this.relativePath = relativePath;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRelativePath() {
            return this.relativePath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cta)) {
                return false;
            }
            Cta cta = (Cta) other;
            return Intrinsics.m123810e(this.relativePath, cta.relativePath) && Intrinsics.m123810e(this.value, cta.value);
        }

        public int hashCode() {
            return (this.relativePath.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Cta(relativePath=" + this.relativePath + ", value=" + this.value + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b!\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b%\u0010\u0010¨\u0006&"}, m122960d2 = {"Lod0/a$m0;", "", "", "description", "Lod0/a$n0;", AppsFlyerConstants.PRICE, "Lod0/a$o0;", "priceInfo", Constants.HOTEL_FILTER_ACCESSIBILITY, "primaryText", "Lod0/a$q0;", "rating", "secondaryText", "<init>", "(Ljava/lang/String;Lod0/a$n0;Lod0/a$o0;Ljava/lang/String;Ljava/lang/String;Lod0/a$q0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lod0/a$n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lod0/a$n0;", "Lod0/a$o0;", "d", "()Lod0/a$o0;", "e", PhoneLaunchActivity.TAG, "Lod0/a$q0;", "()Lod0/a$q0;", "g", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$m0, reason: from toString */
    public static final /* data */ class PostSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Price price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PriceInfo priceInfo;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String primaryText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Rating1 rating;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String secondaryText;

        public PostSummary(String str, Price price, PriceInfo priceInfo, String str2, String str3, Rating1 rating1, String str4) {
            this.description = str;
            this.price = price;
            this.priceInfo = priceInfo;
            this.accessibility = str2;
            this.primaryText = str3;
            this.rating = rating1;
            this.secondaryText = str4;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: c, reason: from getter */
        public final Price getPrice() {
            return this.price;
        }

        /* renamed from: d, reason: from getter */
        public final PriceInfo getPriceInfo() {
            return this.priceInfo;
        }

        /* renamed from: e, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostSummary)) {
                return false;
            }
            PostSummary postSummary = (PostSummary) other;
            return Intrinsics.m123810e(this.description, postSummary.description) && Intrinsics.m123810e(this.price, postSummary.price) && Intrinsics.m123810e(this.priceInfo, postSummary.priceInfo) && Intrinsics.m123810e(this.accessibility, postSummary.accessibility) && Intrinsics.m123810e(this.primaryText, postSummary.primaryText) && Intrinsics.m123810e(this.rating, postSummary.rating) && Intrinsics.m123810e(this.secondaryText, postSummary.secondaryText);
        }

        /* renamed from: f, reason: from getter */
        public final Rating1 getRating() {
            return this.rating;
        }

        /* renamed from: g, reason: from getter */
        public final String getSecondaryText() {
            return this.secondaryText;
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Price price = this.price;
            int iHashCode2 = (iHashCode + (price == null ? 0 : price.hashCode())) * 31;
            PriceInfo priceInfo = this.priceInfo;
            int iHashCode3 = (iHashCode2 + (priceInfo == null ? 0 : priceInfo.hashCode())) * 31;
            String str2 = this.accessibility;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.primaryText;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Rating1 rating1 = this.rating;
            int iHashCode6 = (iHashCode5 + (rating1 == null ? 0 : rating1.hashCode())) * 31;
            String str4 = this.secondaryText;
            return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PostSummary(description=" + this.description + ", price=" + this.price + ", priceInfo=" + this.priceInfo + ", accessibility=" + this.accessibility + ", primaryText=" + this.primaryText + ", rating=" + this.rating + ", secondaryText=" + this.secondaryText + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lod0/a$n;", "Lma/y0$a;", "Lod0/a$v0;", "videoExperienceCarousal", "<init>", "(Lod0/a$v0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lod0/a$v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lod0/a$v0;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$n, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VideoExperienceCarousal videoExperienceCarousal;

        public Data(VideoExperienceCarousal videoExperienceCarousal) {
            this.videoExperienceCarousal = videoExperienceCarousal;
        }

        /* renamed from: a, reason: from getter */
        public final VideoExperienceCarousal getVideoExperienceCarousal() {
            return this.videoExperienceCarousal;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.videoExperienceCarousal, ((Data) other).videoExperienceCarousal);
        }

        public int hashCode() {
            VideoExperienceCarousal videoExperienceCarousal = this.videoExperienceCarousal;
            if (videoExperienceCarousal == null) {
                return 0;
            }
            return videoExperienceCarousal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(videoExperienceCarousal=" + this.videoExperienceCarousal + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lod0/a$n0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, AppsFlyerConstants.PRICE, "priceDescription", "totalPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$n0, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String duration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String price;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String priceDescription;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String totalPrice;

        public Price(String str, String str2, String str3, String str4, String str5) {
            this.accessibility = str;
            this.duration = str2;
            this.price = str3;
            this.priceDescription = str4;
            this.totalPrice = str5;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        /* renamed from: c, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        /* renamed from: d, reason: from getter */
        public final String getPriceDescription() {
            return this.priceDescription;
        }

        /* renamed from: e, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.accessibility, price.accessibility) && Intrinsics.m123810e(this.duration, price.duration) && Intrinsics.m123810e(this.price, price.price) && Intrinsics.m123810e(this.priceDescription, price.priceDescription) && Intrinsics.m123810e(this.totalPrice, price.totalPrice);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.duration;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.price;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.priceDescription;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.totalPrice;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Price(accessibility=" + this.accessibility + ", duration=" + this.duration + ", price=" + this.price + ", priceDescription=" + this.priceDescription + ", totalPrice=" + this.totalPrice + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lod0/a$o;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$o, reason: from toString */
    public static final /* data */ class Deeplink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Deeplink(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deeplink) && Intrinsics.m123810e(this.value, ((Deeplink) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Deeplink(value=" + this.value + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$o0;", "", "", "__typename", "Loy/v8;", "lodgingPriceSection", "<init>", "(Ljava/lang/String;Loy/v8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/v8;", "()Loy/v8;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$o0, reason: from toString */
    public static final /* data */ class PriceInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPriceSection lodgingPriceSection;

        public PriceInfo(@NotNull String __typename, @NotNull LodgingPriceSection lodgingPriceSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPriceSection, "lodgingPriceSection");
            this.__typename = __typename;
            this.lodgingPriceSection = lodgingPriceSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingPriceSection getLodgingPriceSection() {
            return this.lodgingPriceSection;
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
            if (!(other instanceof PriceInfo)) {
                return false;
            }
            PriceInfo priceInfo = (PriceInfo) other;
            return Intrinsics.m123810e(this.__typename, priceInfo.__typename) && Intrinsics.m123810e(this.lodgingPriceSection, priceInfo.lodgingPriceSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPriceSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInfo(__typename=" + this.__typename + ", lodgingPriceSection=" + this.lodgingPriceSection + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lod0/a$p;", "", "", "closeActionAccessibility", "openActionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$p, reason: from toString */
    public static final /* data */ class HelperScreenControls {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String closeActionAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String openActionAccessibility;

        public HelperScreenControls(String str, String str2) {
            this.closeActionAccessibility = str;
            this.openActionAccessibility = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getCloseActionAccessibility() {
            return this.closeActionAccessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getOpenActionAccessibility() {
            return this.openActionAccessibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HelperScreenControls)) {
                return false;
            }
            HelperScreenControls helperScreenControls = (HelperScreenControls) other;
            return Intrinsics.m123810e(this.closeActionAccessibility, helperScreenControls.closeActionAccessibility) && Intrinsics.m123810e(this.openActionAccessibility, helperScreenControls.openActionAccessibility);
        }

        public int hashCode() {
            String str = this.closeActionAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.openActionAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HelperScreenControls(closeActionAccessibility=" + this.closeActionAccessibility + ", openActionAccessibility=" + this.openActionAccessibility + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Lod0/a$p0;", "", "Lod0/a$c0;", "interactionAnalytics", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd0/hz2;", "action", "Lod0/a$h;", "button", "Lod0/a$o;", "deeplink", "<init>", "(Lod0/a$c0;Ljava/lang/String;Lmd0/hz2;Lod0/a$h;Lod0/a$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$c0;", "e", "()Lod0/a$c0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/hz2;", "()Lmd0/hz2;", "d", "Lod0/a$h;", "()Lod0/a$h;", "Lod0/a$o;", "()Lod0/a$o;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$p0, reason: from toString */
    public static final /* data */ class ProgressionBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final InteractionAnalytics1 interactionAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final hz2 action;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Deeplink deeplink;

        public ProgressionBar(InteractionAnalytics1 interactionAnalytics1, @NotNull String accessibility, @NotNull hz2 action, @NotNull Button button, Deeplink deeplink) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(button, "button");
            this.interactionAnalytics = interactionAnalytics1;
            this.accessibility = accessibility;
            this.action = action;
            this.button = button;
            this.deeplink = deeplink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final hz2 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: d, reason: from getter */
        public final Deeplink getDeeplink() {
            return this.deeplink;
        }

        /* renamed from: e, reason: from getter */
        public final InteractionAnalytics1 getInteractionAnalytics() {
            return this.interactionAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProgressionBar)) {
                return false;
            }
            ProgressionBar progressionBar = (ProgressionBar) other;
            return Intrinsics.m123810e(this.interactionAnalytics, progressionBar.interactionAnalytics) && Intrinsics.m123810e(this.accessibility, progressionBar.accessibility) && this.action == progressionBar.action && Intrinsics.m123810e(this.button, progressionBar.button) && Intrinsics.m123810e(this.deeplink, progressionBar.deeplink);
        }

        public int hashCode() {
            InteractionAnalytics1 interactionAnalytics1 = this.interactionAnalytics;
            int iHashCode = (((((((interactionAnalytics1 == null ? 0 : interactionAnalytics1.hashCode()) * 31) + this.accessibility.hashCode()) * 31) + this.action.hashCode()) * 31) + this.button.hashCode()) * 31;
            Deeplink deeplink = this.deeplink;
            return iHashCode + (deeplink != null ? deeplink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProgressionBar(interactionAnalytics=" + this.interactionAnalytics + ", accessibility=" + this.accessibility + ", action=" + this.action + ", button=" + this.button + ", deeplink=" + this.deeplink + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lod0/a$q;", "", "", "id", "token", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$q, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public Icon1(@NotNull String id4, @NotNull String token, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.token = token;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.id, icon1.id) && Intrinsics.m123810e(this.token, icon1.token) && Intrinsics.m123810e(this.description, icon1.description);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.token.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(id=" + this.id + ", token=" + this.token + ", description=" + this.description + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lod0/a$q0;", "", "Lod0/a$d;", "badge", "", "description", "<init>", "(Lod0/a$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$d;", "()Lod0/a$d;", "b", "Ljava/lang/String;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$q0, reason: from toString */
    public static final /* data */ class Rating1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Badge1 badge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        public Rating1(@NotNull Badge1 badge, String str) {
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
            this.description = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Badge1 getBadge() {
            return this.badge;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating1)) {
                return false;
            }
            Rating1 rating1 = (Rating1) other;
            return Intrinsics.m123810e(this.badge, rating1.badge) && Intrinsics.m123810e(this.description, rating1.description);
        }

        public int hashCode() {
            int iHashCode = this.badge.hashCode() * 31;
            String str = this.description;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating1(badge=" + this.badge + ", description=" + this.description + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lod0/a$r;", "", "", "description", "Lmd0/vh1;", "spotLight", "id", "title", "token", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Lmd0/vh1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/vh1;", "d", "()Lmd0/vh1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "Lmd0/uh1;", "()Lmd0/uh1;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$r, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final vh1 spotLight;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public Icon(@NotNull String description, vh1 vh1Var, @NotNull String id4, String str, @NotNull String token, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.spotLight = vh1Var;
            this.id = id4;
            this.title = str;
            this.token = token;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: d, reason: from getter */
        public final vh1 getSpotLight() {
            return this.spotLight;
        }

        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.description, icon.description) && this.spotLight == icon.spotLight && Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.title, icon.title) && Intrinsics.m123810e(this.token, icon.token) && this.size == icon.size;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            int iHashCode = this.description.hashCode() * 31;
            vh1 vh1Var = this.spotLight;
            int iHashCode2 = (((iHashCode + (vh1Var == null ? 0 : vh1Var.hashCode())) * 31) + this.id.hashCode()) * 31;
            String str = this.title;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.token.hashCode()) * 31;
            uh1 uh1Var = this.size;
            return iHashCode3 + (uh1Var != null ? uh1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Icon(description=" + this.description + ", spotLight=" + this.spotLight + ", id=" + this.id + ", title=" + this.title + ", token=" + this.token + ", size=" + this.size + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lod0/a$r0;", "", "Lod0/a$e;", "badge", "", "description", "<init>", "(Lod0/a$e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod0/a$e;", "()Lod0/a$e;", "b", "Ljava/lang/String;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$r0, reason: from toString */
    public static final /* data */ class Rating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Badge badge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        public Rating(@NotNull Badge badge, String str) {
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
            this.description = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.m123810e(this.badge, rating.badge) && Intrinsics.m123810e(this.description, rating.description);
        }

        public int hashCode() {
            int iHashCode = this.badge.hashCode() * 31;
            String str = this.description;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating(badge=" + this.badge + ", description=" + this.description + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lod0/a$s;", "", "", "description", "url", "Lmd0/bm;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/bm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bm;", "()Lmd0/bm;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$s, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EnumC46996bm aspectRatio;

        public Image(@NotNull String description, @NotNull String url, EnumC46996bm enumC46996bm) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            this.description = description;
            this.url = url;
            this.aspectRatio = enumC46996bm;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC46996bm getAspectRatio() {
            return this.aspectRatio;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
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
            return Intrinsics.m123810e(this.description, image.description) && Intrinsics.m123810e(this.url, image.url) && this.aspectRatio == image.aspectRatio;
        }

        public int hashCode() {
            int iHashCode = ((this.description.hashCode() * 31) + this.url.hashCode()) * 31;
            EnumC46996bm enumC46996bm = this.aspectRatio;
            return iHashCode + (enumC46996bm == null ? 0 : enumC46996bm.hashCode());
        }

        @NotNull
        public String toString() {
            return "Image(description=" + this.description + ", url=" + this.url + ", aspectRatio=" + this.aspectRatio + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod0/a$s0;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$s0, reason: from toString */
    public static final /* data */ class RightSwipeAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public RightSwipeAnalytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.eventType = vr0Var;
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightSwipeAnalytics)) {
                return false;
            }
            RightSwipeAnalytics rightSwipeAnalytics = (RightSwipeAnalytics) other;
            return this.eventType == rightSwipeAnalytics.eventType && Intrinsics.m123810e(this.linkName, rightSwipeAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, rightSwipeAnalytics.referrerId);
        }

        public int hashCode() {
            vr0 vr0Var = this.eventType;
            return ((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightSwipeAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b&\u0010\u001f¨\u0006'"}, m122960d2 = {"Lod0/a$t;", "", "", "autoPlayEnabled", "Lod0/a$g;", "brandLogo", "", OTUXParamsKeys.OT_UX_HEIGHT, "", "helperScreenText", "helperScreenUrl", "Lmd0/fn1;", "navigationType", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(Ljava/lang/Boolean;Lod0/a$g;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lmd0/fn1;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "b", "Lod0/a$g;", "()Lod0/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "Lmd0/fn1;", "()Lmd0/fn1;", "g", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$t, reason: from toString */
    public static final /* data */ class ImmersiveView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean autoPlayEnabled;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BrandLogo brandLogo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer height;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String helperScreenText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String helperScreenUrl;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final fn1 navigationType;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Integer width;

        public ImmersiveView(Boolean bool, BrandLogo brandLogo, Integer num, String str, String str2, fn1 fn1Var, Integer num2) {
            this.autoPlayEnabled = bool;
            this.brandLogo = brandLogo;
            this.height = num;
            this.helperScreenText = str;
            this.helperScreenUrl = str2;
            this.navigationType = fn1Var;
            this.width = num2;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getAutoPlayEnabled() {
            return this.autoPlayEnabled;
        }

        /* renamed from: b, reason: from getter */
        public final BrandLogo getBrandLogo() {
            return this.brandLogo;
        }

        /* renamed from: c, reason: from getter */
        public final Integer getHeight() {
            return this.height;
        }

        /* renamed from: d, reason: from getter */
        public final String getHelperScreenText() {
            return this.helperScreenText;
        }

        /* renamed from: e, reason: from getter */
        public final String getHelperScreenUrl() {
            return this.helperScreenUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImmersiveView)) {
                return false;
            }
            ImmersiveView immersiveView = (ImmersiveView) other;
            return Intrinsics.m123810e(this.autoPlayEnabled, immersiveView.autoPlayEnabled) && Intrinsics.m123810e(this.brandLogo, immersiveView.brandLogo) && Intrinsics.m123810e(this.height, immersiveView.height) && Intrinsics.m123810e(this.helperScreenText, immersiveView.helperScreenText) && Intrinsics.m123810e(this.helperScreenUrl, immersiveView.helperScreenUrl) && this.navigationType == immersiveView.navigationType && Intrinsics.m123810e(this.width, immersiveView.width);
        }

        /* renamed from: f, reason: from getter */
        public final fn1 getNavigationType() {
            return this.navigationType;
        }

        /* renamed from: g, reason: from getter */
        public final Integer getWidth() {
            return this.width;
        }

        public int hashCode() {
            Boolean bool = this.autoPlayEnabled;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            BrandLogo brandLogo = this.brandLogo;
            int iHashCode2 = (iHashCode + (brandLogo == null ? 0 : brandLogo.hashCode())) * 31;
            Integer num = this.height;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.helperScreenText;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.helperScreenUrl;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            fn1 fn1Var = this.navigationType;
            int iHashCode6 = (iHashCode5 + (fn1Var == null ? 0 : fn1Var.hashCode())) * 31;
            Integer num2 = this.width;
            return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImmersiveView(autoPlayEnabled=" + this.autoPlayEnabled + ", brandLogo=" + this.brandLogo + ", height=" + this.height + ", helperScreenText=" + this.helperScreenText + ", helperScreenUrl=" + this.helperScreenUrl + ", navigationType=" + this.navigationType + ", width=" + this.width + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lod0/a$t0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "moreOptionsAccessibility", "soundOffAccessibility", "soundOnAccessibility", "videoPausedAccessibility", "videoPlayingAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$t0, reason: from toString */
    public static final /* data */ class VideoControls {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String moreOptionsAccessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String soundOffAccessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String soundOnAccessibility;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String videoPausedAccessibility;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String videoPlayingAccessibility;

        public VideoControls(String str, String str2, String str3, String str4, String str5, String str6) {
            this.accessibility = str;
            this.moreOptionsAccessibility = str2;
            this.soundOffAccessibility = str3;
            this.soundOnAccessibility = str4;
            this.videoPausedAccessibility = str5;
            this.videoPlayingAccessibility = str6;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getMoreOptionsAccessibility() {
            return this.moreOptionsAccessibility;
        }

        /* renamed from: c, reason: from getter */
        public final String getSoundOffAccessibility() {
            return this.soundOffAccessibility;
        }

        /* renamed from: d, reason: from getter */
        public final String getSoundOnAccessibility() {
            return this.soundOnAccessibility;
        }

        /* renamed from: e, reason: from getter */
        public final String getVideoPausedAccessibility() {
            return this.videoPausedAccessibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoControls)) {
                return false;
            }
            VideoControls videoControls = (VideoControls) other;
            return Intrinsics.m123810e(this.accessibility, videoControls.accessibility) && Intrinsics.m123810e(this.moreOptionsAccessibility, videoControls.moreOptionsAccessibility) && Intrinsics.m123810e(this.soundOffAccessibility, videoControls.soundOffAccessibility) && Intrinsics.m123810e(this.soundOnAccessibility, videoControls.soundOnAccessibility) && Intrinsics.m123810e(this.videoPausedAccessibility, videoControls.videoPausedAccessibility) && Intrinsics.m123810e(this.videoPlayingAccessibility, videoControls.videoPlayingAccessibility);
        }

        /* renamed from: f, reason: from getter */
        public final String getVideoPlayingAccessibility() {
            return this.videoPlayingAccessibility;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.moreOptionsAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.soundOffAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.soundOnAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.videoPausedAccessibility;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.videoPlayingAccessibility;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VideoControls(accessibility=" + this.accessibility + ", moreOptionsAccessibility=" + this.moreOptionsAccessibility + ", soundOffAccessibility=" + this.soundOffAccessibility + ", soundOnAccessibility=" + this.soundOnAccessibility + ", videoPausedAccessibility=" + this.videoPausedAccessibility + ", videoPlayingAccessibility=" + this.videoPlayingAccessibility + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lod0/a$u;", "", "", "closeAccessibility", "Lod0/a$p;", "helperScreenControls", "Lod0/a$j0;", "moreOptionControls", "Lod0/a$l0;", "pagingControls", "Lod0/a$t0;", "videoControls", "<init>", "(Ljava/lang/String;Lod0/a$p;Lod0/a$j0;Lod0/a$l0;Lod0/a$t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lod0/a$p;", "()Lod0/a$p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lod0/a$j0;", "()Lod0/a$j0;", "d", "Lod0/a$l0;", "()Lod0/a$l0;", "e", "Lod0/a$t0;", "()Lod0/a$t0;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$u, reason: from toString */
    public static final /* data */ class ImmersiveViewControls {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String closeAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HelperScreenControls helperScreenControls;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final MoreOptionControls moreOptionControls;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PagingControls pagingControls;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoControls videoControls;

        public ImmersiveViewControls(String str, @NotNull HelperScreenControls helperScreenControls, @NotNull MoreOptionControls moreOptionControls, @NotNull PagingControls pagingControls, @NotNull VideoControls videoControls) {
            Intrinsics.checkNotNullParameter(helperScreenControls, "helperScreenControls");
            Intrinsics.checkNotNullParameter(moreOptionControls, "moreOptionControls");
            Intrinsics.checkNotNullParameter(pagingControls, "pagingControls");
            Intrinsics.checkNotNullParameter(videoControls, "videoControls");
            this.closeAccessibility = str;
            this.helperScreenControls = helperScreenControls;
            this.moreOptionControls = moreOptionControls;
            this.pagingControls = pagingControls;
            this.videoControls = videoControls;
        }

        /* renamed from: a, reason: from getter */
        public final String getCloseAccessibility() {
            return this.closeAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final HelperScreenControls getHelperScreenControls() {
            return this.helperScreenControls;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final MoreOptionControls getMoreOptionControls() {
            return this.moreOptionControls;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PagingControls getPagingControls() {
            return this.pagingControls;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final VideoControls getVideoControls() {
            return this.videoControls;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImmersiveViewControls)) {
                return false;
            }
            ImmersiveViewControls immersiveViewControls = (ImmersiveViewControls) other;
            return Intrinsics.m123810e(this.closeAccessibility, immersiveViewControls.closeAccessibility) && Intrinsics.m123810e(this.helperScreenControls, immersiveViewControls.helperScreenControls) && Intrinsics.m123810e(this.moreOptionControls, immersiveViewControls.moreOptionControls) && Intrinsics.m123810e(this.pagingControls, immersiveViewControls.pagingControls) && Intrinsics.m123810e(this.videoControls, immersiveViewControls.videoControls);
        }

        public int hashCode() {
            String str = this.closeAccessibility;
            return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.helperScreenControls.hashCode()) * 31) + this.moreOptionControls.hashCode()) * 31) + this.pagingControls.hashCode()) * 31) + this.videoControls.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImmersiveViewControls(closeAccessibility=" + this.closeAccessibility + ", helperScreenControls=" + this.helperScreenControls + ", moreOptionControls=" + this.moreOptionControls + ", pagingControls=" + this.pagingControls + ", videoControls=" + this.videoControls + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0010\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b,\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b<\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b=\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b>\u0010\"R&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010?\u0012\u0004\bA\u0010B\u001a\u0004\b+\u0010@R&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010?\u0012\u0004\bC\u0010B\u001a\u0004\b1\u0010@R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b9\u0010D\u001a\u0004\b/\u0010ER(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010?\u0012\u0004\bF\u0010B\u001a\u0004\b7\u0010@R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010?\u001a\u0004\b3\u0010@R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\b;\u0010HR\"\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010I\u0012\u0004\bK\u0010B\u001a\u0004\b5\u0010J¨\u0006L"}, m122960d2 = {"Lod0/a$u0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "fullVideoUrl", "", "numberOfViews", AppsFlyerConstants.PRICE, "propertyName", "propertyId", "videoId", "Lod0/a$r0;", "rating", "regionName", "shortVideoUrl", "videoTitle", "", "Lod0/a$j;", "clickAnalytics", "Lod0/a$w;", "impressionAnalytics", "Lod0/a$v;", "immersiveViewElement", "Lod0/a$e0;", "interactionAnalyticsList", "Lod0/a$y;", "impressionAnalyticsList", "Lod0/a$g0;", "interactionAnalyticsV2", "Lod0/a$a0;", "impressionAnalyticsV2", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lod0/a$r0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lod0/a$v;Ljava/util/List;Ljava/util/List;Lod0/a$g0;Lod0/a$a0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "j", "d", "k", "e", "m", PhoneLaunchActivity.TAG, "l", "g", "q", "h", "Lod0/a$r0;", "n", "()Lod0/a$r0;", "i", "o", "p", "r", "Ljava/util/List;", "()Ljava/util/List;", "getClickAnalytics$annotations", "()V", "getImpressionAnalytics$annotations", "Lod0/a$v;", "()Lod0/a$v;", "getInteractionAnalyticsList$annotations", "Lod0/a$g0;", "()Lod0/a$g0;", "Lod0/a$a0;", "()Lod0/a$a0;", "getImpressionAnalyticsV2$annotations", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$u0, reason: from toString */
    public static final /* data */ class VideoElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fullVideoUrl;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int numberOfViews;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String price;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String propertyName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String propertyId;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String videoId;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Rating rating;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String regionName;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final String shortVideoUrl;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final String videoTitle;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ClickAnalytic> clickAnalytics;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ImpressionAnalytic> impressionAnalytics;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImmersiveViewElement immersiveViewElement;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final List<InteractionAnalyticsList1> interactionAnalyticsList;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final List<ImpressionAnalyticsList1> impressionAnalyticsList;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final InteractionAnalyticsV21 interactionAnalyticsV2;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final ImpressionAnalyticsV21 impressionAnalyticsV2;

        public VideoElement(String str, @NotNull String fullVideoUrl, int i14, String str2, String str3, String str4, String str5, Rating rating, String str6, @NotNull String shortVideoUrl, @NotNull String videoTitle, @NotNull List<ClickAnalytic> clickAnalytics, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull ImmersiveViewElement immersiveViewElement, List<InteractionAnalyticsList1> list, List<ImpressionAnalyticsList1> list2, InteractionAnalyticsV21 interactionAnalyticsV21, ImpressionAnalyticsV21 impressionAnalyticsV21) {
            Intrinsics.checkNotNullParameter(fullVideoUrl, "fullVideoUrl");
            Intrinsics.checkNotNullParameter(shortVideoUrl, "shortVideoUrl");
            Intrinsics.checkNotNullParameter(videoTitle, "videoTitle");
            Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
            Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
            Intrinsics.checkNotNullParameter(immersiveViewElement, "immersiveViewElement");
            this.accessibility = str;
            this.fullVideoUrl = fullVideoUrl;
            this.numberOfViews = i14;
            this.price = str2;
            this.propertyName = str3;
            this.propertyId = str4;
            this.videoId = str5;
            this.rating = rating;
            this.regionName = str6;
            this.shortVideoUrl = shortVideoUrl;
            this.videoTitle = videoTitle;
            this.clickAnalytics = clickAnalytics;
            this.impressionAnalytics = impressionAnalytics;
            this.immersiveViewElement = immersiveViewElement;
            this.interactionAnalyticsList = list;
            this.impressionAnalyticsList = list2;
            this.interactionAnalyticsV2 = interactionAnalyticsV21;
            this.impressionAnalyticsV2 = impressionAnalyticsV21;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b */
        public final List<ClickAnalytic> m179091b() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getFullVideoUrl() {
            return this.fullVideoUrl;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ImmersiveViewElement getImmersiveViewElement() {
            return this.immersiveViewElement;
        }

        @NotNull
        /* renamed from: e */
        public final List<ImpressionAnalytic> m179094e() {
            return this.impressionAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoElement)) {
                return false;
            }
            VideoElement videoElement = (VideoElement) other;
            return Intrinsics.m123810e(this.accessibility, videoElement.accessibility) && Intrinsics.m123810e(this.fullVideoUrl, videoElement.fullVideoUrl) && this.numberOfViews == videoElement.numberOfViews && Intrinsics.m123810e(this.price, videoElement.price) && Intrinsics.m123810e(this.propertyName, videoElement.propertyName) && Intrinsics.m123810e(this.propertyId, videoElement.propertyId) && Intrinsics.m123810e(this.videoId, videoElement.videoId) && Intrinsics.m123810e(this.rating, videoElement.rating) && Intrinsics.m123810e(this.regionName, videoElement.regionName) && Intrinsics.m123810e(this.shortVideoUrl, videoElement.shortVideoUrl) && Intrinsics.m123810e(this.videoTitle, videoElement.videoTitle) && Intrinsics.m123810e(this.clickAnalytics, videoElement.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, videoElement.impressionAnalytics) && Intrinsics.m123810e(this.immersiveViewElement, videoElement.immersiveViewElement) && Intrinsics.m123810e(this.interactionAnalyticsList, videoElement.interactionAnalyticsList) && Intrinsics.m123810e(this.impressionAnalyticsList, videoElement.impressionAnalyticsList) && Intrinsics.m123810e(this.interactionAnalyticsV2, videoElement.interactionAnalyticsV2) && Intrinsics.m123810e(this.impressionAnalyticsV2, videoElement.impressionAnalyticsV2);
        }

        /* renamed from: f */
        public final List<ImpressionAnalyticsList1> m179095f() {
            return this.impressionAnalyticsList;
        }

        /* renamed from: g, reason: from getter */
        public final ImpressionAnalyticsV21 getImpressionAnalyticsV2() {
            return this.impressionAnalyticsV2;
        }

        /* renamed from: h */
        public final List<InteractionAnalyticsList1> m179097h() {
            return this.interactionAnalyticsList;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.fullVideoUrl.hashCode()) * 31) + Integer.hashCode(this.numberOfViews)) * 31;
            String str2 = this.price;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.propertyName;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.propertyId;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.videoId;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Rating rating = this.rating;
            int iHashCode6 = (iHashCode5 + (rating == null ? 0 : rating.hashCode())) * 31;
            String str6 = this.regionName;
            int iHashCode7 = (((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.shortVideoUrl.hashCode()) * 31) + this.videoTitle.hashCode()) * 31) + this.clickAnalytics.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.immersiveViewElement.hashCode()) * 31;
            List<InteractionAnalyticsList1> list = this.interactionAnalyticsList;
            int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
            List<ImpressionAnalyticsList1> list2 = this.impressionAnalyticsList;
            int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
            InteractionAnalyticsV21 interactionAnalyticsV21 = this.interactionAnalyticsV2;
            int iHashCode10 = (iHashCode9 + (interactionAnalyticsV21 == null ? 0 : interactionAnalyticsV21.hashCode())) * 31;
            ImpressionAnalyticsV21 impressionAnalyticsV21 = this.impressionAnalyticsV2;
            return iHashCode10 + (impressionAnalyticsV21 != null ? impressionAnalyticsV21.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final InteractionAnalyticsV21 getInteractionAnalyticsV2() {
            return this.interactionAnalyticsV2;
        }

        /* renamed from: j, reason: from getter */
        public final int getNumberOfViews() {
            return this.numberOfViews;
        }

        /* renamed from: k, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        /* renamed from: l, reason: from getter */
        public final String getPropertyId() {
            return this.propertyId;
        }

        /* renamed from: m, reason: from getter */
        public final String getPropertyName() {
            return this.propertyName;
        }

        /* renamed from: n, reason: from getter */
        public final Rating getRating() {
            return this.rating;
        }

        /* renamed from: o, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final String getShortVideoUrl() {
            return this.shortVideoUrl;
        }

        /* renamed from: q, reason: from getter */
        public final String getVideoId() {
            return this.videoId;
        }

        @NotNull
        /* renamed from: r, reason: from getter */
        public final String getVideoTitle() {
            return this.videoTitle;
        }

        @NotNull
        public String toString() {
            return "VideoElement(accessibility=" + this.accessibility + ", fullVideoUrl=" + this.fullVideoUrl + ", numberOfViews=" + this.numberOfViews + ", price=" + this.price + ", propertyName=" + this.propertyName + ", propertyId=" + this.propertyId + ", videoId=" + this.videoId + ", rating=" + this.rating + ", regionName=" + this.regionName + ", shortVideoUrl=" + this.shortVideoUrl + ", videoTitle=" + this.videoTitle + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ", immersiveViewElement=" + this.immersiveViewElement + ", interactionAnalyticsList=" + this.interactionAnalyticsList + ", impressionAnalyticsList=" + this.impressionAnalyticsList + ", interactionAnalyticsV2=" + this.interactionAnalyticsV2 + ", impressionAnalyticsV2=" + this.impressionAnalyticsV2 + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(¨\u0006)"}, m122960d2 = {"Lod0/a$v;", "", "", "contentOverlayAccessibility", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionAccessibility", "Lod0/a$a;", "affiliateProfile", "Lod0/a$u;", "immersiveViewControls", "Lod0/a$m0;", "postSummary", "Lod0/a$p0;", "progressionBar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lod0/a$a;Lod0/a$u;Lod0/a$m0;Lod0/a$p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lod0/a$a;", "()Lod0/a$a;", "e", "Lod0/a$u;", "()Lod0/a$u;", PhoneLaunchActivity.TAG, "Lod0/a$m0;", "()Lod0/a$m0;", "g", "Lod0/a$p0;", "()Lod0/a$p0;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$v, reason: from toString */
    public static final /* data */ class ImmersiveViewElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String contentOverlayAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String actionAccessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final AffiliateProfile affiliateProfile;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ImmersiveViewControls immersiveViewControls;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PostSummary postSummary;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ProgressionBar progressionBar;

        public ImmersiveViewElement(String str, String str2, String str3, AffiliateProfile affiliateProfile, ImmersiveViewControls immersiveViewControls, PostSummary postSummary, ProgressionBar progressionBar) {
            this.contentOverlayAccessibility = str;
            this.accessibility = str2;
            this.actionAccessibility = str3;
            this.affiliateProfile = affiliateProfile;
            this.immersiveViewControls = immersiveViewControls;
            this.postSummary = postSummary;
            this.progressionBar = progressionBar;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getActionAccessibility() {
            return this.actionAccessibility;
        }

        /* renamed from: c, reason: from getter */
        public final AffiliateProfile getAffiliateProfile() {
            return this.affiliateProfile;
        }

        /* renamed from: d, reason: from getter */
        public final String getContentOverlayAccessibility() {
            return this.contentOverlayAccessibility;
        }

        /* renamed from: e, reason: from getter */
        public final ImmersiveViewControls getImmersiveViewControls() {
            return this.immersiveViewControls;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImmersiveViewElement)) {
                return false;
            }
            ImmersiveViewElement immersiveViewElement = (ImmersiveViewElement) other;
            return Intrinsics.m123810e(this.contentOverlayAccessibility, immersiveViewElement.contentOverlayAccessibility) && Intrinsics.m123810e(this.accessibility, immersiveViewElement.accessibility) && Intrinsics.m123810e(this.actionAccessibility, immersiveViewElement.actionAccessibility) && Intrinsics.m123810e(this.affiliateProfile, immersiveViewElement.affiliateProfile) && Intrinsics.m123810e(this.immersiveViewControls, immersiveViewElement.immersiveViewControls) && Intrinsics.m123810e(this.postSummary, immersiveViewElement.postSummary) && Intrinsics.m123810e(this.progressionBar, immersiveViewElement.progressionBar);
        }

        /* renamed from: f, reason: from getter */
        public final PostSummary getPostSummary() {
            return this.postSummary;
        }

        /* renamed from: g, reason: from getter */
        public final ProgressionBar getProgressionBar() {
            return this.progressionBar;
        }

        public int hashCode() {
            String str = this.contentOverlayAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.actionAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            AffiliateProfile affiliateProfile = this.affiliateProfile;
            int iHashCode4 = (iHashCode3 + (affiliateProfile == null ? 0 : affiliateProfile.hashCode())) * 31;
            ImmersiveViewControls immersiveViewControls = this.immersiveViewControls;
            int iHashCode5 = (iHashCode4 + (immersiveViewControls == null ? 0 : immersiveViewControls.hashCode())) * 31;
            PostSummary postSummary = this.postSummary;
            int iHashCode6 = (iHashCode5 + (postSummary == null ? 0 : postSummary.hashCode())) * 31;
            ProgressionBar progressionBar = this.progressionBar;
            return iHashCode6 + (progressionBar != null ? progressionBar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImmersiveViewElement(contentOverlayAccessibility=" + this.contentOverlayAccessibility + ", accessibility=" + this.accessibility + ", actionAccessibility=" + this.actionAccessibility + ", affiliateProfile=" + this.affiliateProfile + ", immersiveViewControls=" + this.immersiveViewControls + ", postSummary=" + this.postSummary + ", progressionBar=" + this.progressionBar + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B«\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\r¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b1\u0010#R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010/\u0012\u0004\b6\u00107\u001a\u0004\b4\u0010#R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010/\u0012\u0004\b9\u00107\u001a\u0004\b*\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b5\u0010<R(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u00107\u001a\u0004\b?\u0010@R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b?\u0010>\u001a\u0004\b:\u0010@R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010F\u0012\u0004\bH\u00107\u001a\u0004\b=\u0010GR \u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u0010J\u0012\u0004\bL\u00107\u001a\u0004\b8\u0010KR \u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010N\u0012\u0004\bP\u00107\u001a\u0004\bE\u0010OR \u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010Q\u0012\u0004\bS\u00107\u001a\u0004\bI\u0010RR \u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010U\u0012\u0004\bW\u00107\u001a\u0004\bT\u0010VR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\r8\u0006¢\u0006\f\n\u0004\b0\u0010>\u001a\u0004\bM\u0010@¨\u0006X"}, m122960d2 = {"Lod0/a$v0;", "", "", "videoIndex", "", "watchAllText", "Lod0/a$m;", "cta", "description", "heading", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lod0/a$t;", "immersiveView", "", "Lod0/a$f0;", "interactionAnalyticsList", "Lod0/a$z;", "impressionAnalyticsList", "Lod0/a$h0;", "interactionAnalyticsV2", "Lod0/a$b0;", "impressionAnalyticsV2", "Lod0/a$x;", "impressionAnalytics", "Lod0/a$i0;", "leftSwipeAnalytics", "Lod0/a$s0;", "rightSwipeAnalytics", "Lod0/a$w0;", "watchAllAnalytics", "Lod0/a$u0;", "videoElements", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lod0/a$m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lod0/a$t;Ljava/util/List;Ljava/util/List;Lod0/a$h0;Lod0/a$b0;Lod0/a$x;Lod0/a$i0;Lod0/a$s0;Lod0/a$w0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "n", "()Ljava/lang/Integer;", "b", "Ljava/lang/String;", "p", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lod0/a$m;", "()Lod0/a$m;", "d", "e", "getHeading$annotations", "()V", PhoneLaunchActivity.TAG, "getAccessibility$annotations", "g", "Lod0/a$t;", "()Lod0/a$t;", "h", "Ljava/util/List;", "i", "()Ljava/util/List;", "getInteractionAnalyticsList$annotations", "j", "Lod0/a$h0;", "()Lod0/a$h0;", "k", "Lod0/a$b0;", "()Lod0/a$b0;", "getImpressionAnalyticsV2$annotations", "l", "Lod0/a$x;", "()Lod0/a$x;", "getImpressionAnalytics$annotations", "m", "Lod0/a$i0;", "()Lod0/a$i0;", "getLeftSwipeAnalytics$annotations", "Lod0/a$s0;", "()Lod0/a$s0;", "getRightSwipeAnalytics$annotations", "o", "Lod0/a$w0;", "()Lod0/a$w0;", "getWatchAllAnalytics$annotations", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$v0, reason: from toString */
    public static final /* data */ class VideoExperienceCarousal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Integer videoIndex;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String watchAllText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Cta cta;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImmersiveView immersiveView;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final List<InteractionAnalyticsList> interactionAnalyticsList;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final List<ImpressionAnalyticsList> impressionAnalyticsList;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final InteractionAnalyticsV2 interactionAnalyticsV2;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final ImpressionAnalyticsV2 impressionAnalyticsV2;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final LeftSwipeAnalytics leftSwipeAnalytics;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final RightSwipeAnalytics rightSwipeAnalytics;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final WatchAllAnalytics watchAllAnalytics;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<VideoElement> videoElements;

        public VideoExperienceCarousal(Integer num, String str, Cta cta, String str2, @NotNull String heading, String str3, @NotNull ImmersiveView immersiveView, List<InteractionAnalyticsList> list, List<ImpressionAnalyticsList> list2, InteractionAnalyticsV2 interactionAnalyticsV2, ImpressionAnalyticsV2 impressionAnalyticsV2, @NotNull ImpressionAnalytics impressionAnalytics, @NotNull LeftSwipeAnalytics leftSwipeAnalytics, @NotNull RightSwipeAnalytics rightSwipeAnalytics, @NotNull WatchAllAnalytics watchAllAnalytics, @NotNull List<VideoElement> videoElements) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(immersiveView, "immersiveView");
            Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
            Intrinsics.checkNotNullParameter(leftSwipeAnalytics, "leftSwipeAnalytics");
            Intrinsics.checkNotNullParameter(rightSwipeAnalytics, "rightSwipeAnalytics");
            Intrinsics.checkNotNullParameter(watchAllAnalytics, "watchAllAnalytics");
            Intrinsics.checkNotNullParameter(videoElements, "videoElements");
            this.videoIndex = num;
            this.watchAllText = str;
            this.cta = cta;
            this.description = str2;
            this.heading = heading;
            this.accessibility = str3;
            this.immersiveView = immersiveView;
            this.interactionAnalyticsList = list;
            this.impressionAnalyticsList = list2;
            this.interactionAnalyticsV2 = interactionAnalyticsV2;
            this.impressionAnalyticsV2 = impressionAnalyticsV2;
            this.impressionAnalytics = impressionAnalytics;
            this.leftSwipeAnalytics = leftSwipeAnalytics;
            this.rightSwipeAnalytics = rightSwipeAnalytics;
            this.watchAllAnalytics = watchAllAnalytics;
            this.videoElements = videoElements;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final Cta getCta() {
            return this.cta;
        }

        /* renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final ImmersiveView getImmersiveView() {
            return this.immersiveView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoExperienceCarousal)) {
                return false;
            }
            VideoExperienceCarousal videoExperienceCarousal = (VideoExperienceCarousal) other;
            return Intrinsics.m123810e(this.videoIndex, videoExperienceCarousal.videoIndex) && Intrinsics.m123810e(this.watchAllText, videoExperienceCarousal.watchAllText) && Intrinsics.m123810e(this.cta, videoExperienceCarousal.cta) && Intrinsics.m123810e(this.description, videoExperienceCarousal.description) && Intrinsics.m123810e(this.heading, videoExperienceCarousal.heading) && Intrinsics.m123810e(this.accessibility, videoExperienceCarousal.accessibility) && Intrinsics.m123810e(this.immersiveView, videoExperienceCarousal.immersiveView) && Intrinsics.m123810e(this.interactionAnalyticsList, videoExperienceCarousal.interactionAnalyticsList) && Intrinsics.m123810e(this.impressionAnalyticsList, videoExperienceCarousal.impressionAnalyticsList) && Intrinsics.m123810e(this.interactionAnalyticsV2, videoExperienceCarousal.interactionAnalyticsV2) && Intrinsics.m123810e(this.impressionAnalyticsV2, videoExperienceCarousal.impressionAnalyticsV2) && Intrinsics.m123810e(this.impressionAnalytics, videoExperienceCarousal.impressionAnalytics) && Intrinsics.m123810e(this.leftSwipeAnalytics, videoExperienceCarousal.leftSwipeAnalytics) && Intrinsics.m123810e(this.rightSwipeAnalytics, videoExperienceCarousal.rightSwipeAnalytics) && Intrinsics.m123810e(this.watchAllAnalytics, videoExperienceCarousal.watchAllAnalytics) && Intrinsics.m123810e(this.videoElements, videoExperienceCarousal.videoElements);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: g */
        public final List<ImpressionAnalyticsList> m179121g() {
            return this.impressionAnalyticsList;
        }

        /* renamed from: h, reason: from getter */
        public final ImpressionAnalyticsV2 getImpressionAnalyticsV2() {
            return this.impressionAnalyticsV2;
        }

        public int hashCode() {
            Integer num = this.videoIndex;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.watchAllText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Cta cta = this.cta;
            int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.heading.hashCode()) * 31;
            String str3 = this.accessibility;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.immersiveView.hashCode()) * 31;
            List<InteractionAnalyticsList> list = this.interactionAnalyticsList;
            int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
            List<ImpressionAnalyticsList> list2 = this.impressionAnalyticsList;
            int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
            InteractionAnalyticsV2 interactionAnalyticsV2 = this.interactionAnalyticsV2;
            int iHashCode8 = (iHashCode7 + (interactionAnalyticsV2 == null ? 0 : interactionAnalyticsV2.hashCode())) * 31;
            ImpressionAnalyticsV2 impressionAnalyticsV2 = this.impressionAnalyticsV2;
            return ((((((((((iHashCode8 + (impressionAnalyticsV2 != null ? impressionAnalyticsV2.hashCode() : 0)) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.leftSwipeAnalytics.hashCode()) * 31) + this.rightSwipeAnalytics.hashCode()) * 31) + this.watchAllAnalytics.hashCode()) * 31) + this.videoElements.hashCode();
        }

        /* renamed from: i */
        public final List<InteractionAnalyticsList> m179123i() {
            return this.interactionAnalyticsList;
        }

        /* renamed from: j, reason: from getter */
        public final InteractionAnalyticsV2 getInteractionAnalyticsV2() {
            return this.interactionAnalyticsV2;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final LeftSwipeAnalytics getLeftSwipeAnalytics() {
            return this.leftSwipeAnalytics;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final RightSwipeAnalytics getRightSwipeAnalytics() {
            return this.rightSwipeAnalytics;
        }

        @NotNull
        /* renamed from: m */
        public final List<VideoElement> m179127m() {
            return this.videoElements;
        }

        /* renamed from: n, reason: from getter */
        public final Integer getVideoIndex() {
            return this.videoIndex;
        }

        @NotNull
        /* renamed from: o, reason: from getter */
        public final WatchAllAnalytics getWatchAllAnalytics() {
            return this.watchAllAnalytics;
        }

        /* renamed from: p, reason: from getter */
        public final String getWatchAllText() {
            return this.watchAllText;
        }

        @NotNull
        public String toString() {
            return "VideoExperienceCarousal(videoIndex=" + this.videoIndex + ", watchAllText=" + this.watchAllText + ", cta=" + this.cta + ", description=" + this.description + ", heading=" + this.heading + ", accessibility=" + this.accessibility + ", immersiveView=" + this.immersiveView + ", interactionAnalyticsList=" + this.interactionAnalyticsList + ", impressionAnalyticsList=" + this.impressionAnalyticsList + ", interactionAnalyticsV2=" + this.interactionAnalyticsV2 + ", impressionAnalyticsV2=" + this.impressionAnalyticsV2 + ", impressionAnalytics=" + this.impressionAnalytics + ", leftSwipeAnalytics=" + this.leftSwipeAnalytics + ", rightSwipeAnalytics=" + this.rightSwipeAnalytics + ", watchAllAnalytics=" + this.watchAllAnalytics + ", videoElements=" + this.videoElements + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lod0/a$w;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$w, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public ImpressionAnalytic(@NotNull String event, String str, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.linkName = str;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.event, impressionAnalytic.event) && Intrinsics.m123810e(this.linkName, impressionAnalytic.linkName) && Intrinsics.m123810e(this.referrerId, impressionAnalytic.referrerId);
        }

        public int hashCode() {
            int iHashCode = this.event.hashCode() * 31;
            String str = this.linkName;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(event=" + this.event + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lod0/a$w0;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$w0, reason: from toString */
    public static final /* data */ class WatchAllAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public WatchAllAnalytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.eventType = vr0Var;
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WatchAllAnalytics)) {
                return false;
            }
            WatchAllAnalytics watchAllAnalytics = (WatchAllAnalytics) other;
            return this.eventType == watchAllAnalytics.eventType && Intrinsics.m123810e(this.linkName, watchAllAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, watchAllAnalytics.referrerId);
        }

        public int hashCode() {
            vr0 vr0Var = this.eventType;
            return ((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "WatchAllAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lod0/a$x;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$x, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public ImpressionAnalytics(@NotNull String event, String str, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.linkName = str;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.event, impressionAnalytics.event) && Intrinsics.m123810e(this.linkName, impressionAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, impressionAnalytics.referrerId);
        }

        public int hashCode() {
            int iHashCode = this.event.hashCode() * 31;
            String str = this.linkName;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(event=" + this.event + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$y;", "", "", "__typename", "Lqd0/a;", "videoExperienceAnalyticEvent", "<init>", "(Ljava/lang/String;Lqd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/a;", "()Lqd0/a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$y, reason: from toString */
    public static final /* data */ class ImpressionAnalyticsList1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceAnalyticEvent videoExperienceAnalyticEvent;

        public ImpressionAnalyticsList1(@NotNull String __typename, @NotNull VideoExperienceAnalyticEvent videoExperienceAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceAnalyticEvent, "videoExperienceAnalyticEvent");
            this.__typename = __typename;
            this.videoExperienceAnalyticEvent = videoExperienceAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceAnalyticEvent getVideoExperienceAnalyticEvent() {
            return this.videoExperienceAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalyticsList1)) {
                return false;
            }
            ImpressionAnalyticsList1 impressionAnalyticsList1 = (ImpressionAnalyticsList1) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalyticsList1.__typename) && Intrinsics.m123810e(this.videoExperienceAnalyticEvent, impressionAnalyticsList1.videoExperienceAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalyticsList1(__typename=" + this.__typename + ", videoExperienceAnalyticEvent=" + this.videoExperienceAnalyticEvent + ")";
        }
    }

    /* compiled from: VideoExperienceCarousalQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lod0/a$z;", "", "", "__typename", "Lqd0/a;", "videoExperienceAnalyticEvent", "<init>", "(Ljava/lang/String;Lqd0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqd0/a;", "()Lqd0/a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od0.a$z, reason: from toString */
    public static final /* data */ class ImpressionAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoExperienceAnalyticEvent videoExperienceAnalyticEvent;

        public ImpressionAnalyticsList(@NotNull String __typename, @NotNull VideoExperienceAnalyticEvent videoExperienceAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoExperienceAnalyticEvent, "videoExperienceAnalyticEvent");
            this.__typename = __typename;
            this.videoExperienceAnalyticEvent = videoExperienceAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoExperienceAnalyticEvent getVideoExperienceAnalyticEvent() {
            return this.videoExperienceAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalyticsList)) {
                return false;
            }
            ImpressionAnalyticsList impressionAnalyticsList = (ImpressionAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalyticsList.__typename) && Intrinsics.m123810e(this.videoExperienceAnalyticEvent, impressionAnalyticsList.videoExperienceAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoExperienceAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalyticsList(__typename=" + this.__typename + ", videoExperienceAnalyticEvent=" + this.videoExperienceAnalyticEvent + ")";
        }
    }

    public VideoExperienceCarousalQuery(@NotNull ContextInput context, @NotNull VideoExperienceCarousalRequestInput videoExperienceCarousalRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoExperienceCarousalRequest, "videoExperienceCarousalRequest");
        this.context = context;
        this.videoExperienceCarousalRequest = videoExperienceCarousalRequest;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C59908m.f238170a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final VideoExperienceCarousalRequestInput getVideoExperienceCarousalRequest() {
        return this.videoExperienceCarousalRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m179022a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoExperienceCarousalQuery)) {
            return false;
        }
        VideoExperienceCarousalQuery videoExperienceCarousalQuery = (VideoExperienceCarousalQuery) other;
        return Intrinsics.m123810e(this.context, videoExperienceCarousalQuery.context) && Intrinsics.m123810e(this.videoExperienceCarousalRequest, videoExperienceCarousalQuery.videoExperienceCarousalRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.videoExperienceCarousalRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f864361a60105e7b31ec215900d90898410bb5c93408570d1dee5f49eadb1f65";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "VideoExperienceCarousal";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C68262a.f273180a.m214162a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C59929w0.f238233a.m187285a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "VideoExperienceCarousalQuery(context=" + this.context + ", videoExperienceCarousalRequest=" + this.videoExperienceCarousalRequest + ")";
    }
}
