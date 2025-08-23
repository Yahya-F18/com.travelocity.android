package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSSpannableTextFragment;

/* compiled from: TierProgressionContentFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0017\u0019\u001d\u0016\u0014B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Loj/i6;", "Lma/m0;", "", "__typename", "Loj/i6$e;", "onLoyaltyTierBenefitsDetails", "Loj/u;", "loyaltyClarityDetailsFragment", "<init>", "(Ljava/lang/String;Loj/i6$e;Loj/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Loj/i6$e;", "b", "()Loj/i6$e;", PhoneLaunchActivity.TAG, "Loj/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loj/u;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.i6, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class TierProgressionContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LoyaltyClarityDetailsFragment loyaltyClarityDetailsFragment;

    /* compiled from: TierProgressionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Loj/i6$a;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.i6$a, reason: from toString */
    public static final /* data */ class CollapseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public CollapseAnalytics(String str, String str2, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = str;
            this.eventVersion = str2;
            this.payload = payload;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollapseAnalytics)) {
                return false;
            }
            CollapseAnalytics collapseAnalytics = (CollapseAnalytics) other;
            return Intrinsics.m123810e(this.eventName, collapseAnalytics.eventName) && Intrinsics.m123810e(this.eventVersion, collapseAnalytics.eventVersion) && Intrinsics.m123810e(this.payload, collapseAnalytics.payload);
        }

        public int hashCode() {
            String str = this.eventName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eventVersion;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollapseAnalytics(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: TierProgressionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Loj/i6$b;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.i6$b, reason: from toString */
    public static final /* data */ class ExpandAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public ExpandAnalytics(String str, String str2, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = str;
            this.eventVersion = str2;
            this.payload = payload;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpandAnalytics)) {
                return false;
            }
            ExpandAnalytics expandAnalytics = (ExpandAnalytics) other;
            return Intrinsics.m123810e(this.eventName, expandAnalytics.eventName) && Intrinsics.m123810e(this.eventVersion, expandAnalytics.eventVersion) && Intrinsics.m123810e(this.payload, expandAnalytics.payload);
        }

        public int hashCode() {
            String str = this.eventName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eventVersion;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandAnalytics(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: TierProgressionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/i6$c;", "", "", "__typename", "Loj/c;", "eGDSExpandoCardFragment", "<init>", "(Ljava/lang/String;Loj/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/c;", "()Loj/c;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.i6$c, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSExpandoCardFragment eGDSExpandoCardFragment;

        public Expando(@NotNull String __typename, @NotNull EGDSExpandoCardFragment eGDSExpandoCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSExpandoCardFragment, "eGDSExpandoCardFragment");
            this.__typename = __typename;
            this.eGDSExpandoCardFragment = eGDSExpandoCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSExpandoCardFragment getEGDSExpandoCardFragment() {
            return this.eGDSExpandoCardFragment;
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
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.__typename, expando.__typename) && Intrinsics.m123810e(this.eGDSExpandoCardFragment, expando.eGDSExpandoCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSExpandoCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Expando(__typename=" + this.__typename + ", eGDSExpandoCardFragment=" + this.eGDSExpandoCardFragment + ")";
        }
    }

    /* compiled from: TierProgressionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Loj/i6$d;", "", "", "__typename", "Lwr/k0;", "eGDSSpannableTextFragment", "Loj/p3;", "loyaltyStandardLinkFragment", "<init>", "(Ljava/lang/String;Lwr/k0;Loj/p3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwr/k0;", "()Lwr/k0;", "Loj/p3;", "()Loj/p3;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.i6$d, reason: from toString */
    public static final /* data */ class ExperienceManagerContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSpannableTextFragment eGDSSpannableTextFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LoyaltyStandardLinkFragment loyaltyStandardLinkFragment;

        public ExperienceManagerContent(@NotNull String __typename, EGDSSpannableTextFragment eGDSSpannableTextFragment, LoyaltyStandardLinkFragment loyaltyStandardLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSpannableTextFragment = eGDSSpannableTextFragment;
            this.loyaltyStandardLinkFragment = loyaltyStandardLinkFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSpannableTextFragment getEGDSSpannableTextFragment() {
            return this.eGDSSpannableTextFragment;
        }

        /* renamed from: b, reason: from getter */
        public final LoyaltyStandardLinkFragment getLoyaltyStandardLinkFragment() {
            return this.loyaltyStandardLinkFragment;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceManagerContent)) {
                return false;
            }
            ExperienceManagerContent experienceManagerContent = (ExperienceManagerContent) other;
            return Intrinsics.m123810e(this.__typename, experienceManagerContent.__typename) && Intrinsics.m123810e(this.eGDSSpannableTextFragment, experienceManagerContent.eGDSSpannableTextFragment) && Intrinsics.m123810e(this.loyaltyStandardLinkFragment, experienceManagerContent.loyaltyStandardLinkFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSpannableTextFragment eGDSSpannableTextFragment = this.eGDSSpannableTextFragment;
            int iHashCode2 = (iHashCode + (eGDSSpannableTextFragment == null ? 0 : eGDSSpannableTextFragment.hashCode())) * 31;
            LoyaltyStandardLinkFragment loyaltyStandardLinkFragment = this.loyaltyStandardLinkFragment;
            return iHashCode2 + (loyaltyStandardLinkFragment != null ? loyaltyStandardLinkFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExperienceManagerContent(__typename=" + this.__typename + ", eGDSSpannableTextFragment=" + this.eGDSSpannableTextFragment + ", loyaltyStandardLinkFragment=" + this.loyaltyStandardLinkFragment + ")";
        }
    }

    /* compiled from: TierProgressionContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Loj/i6$e;", "", "Loj/i6$b;", "expandAnalytics", "Loj/i6$a;", "collapseAnalytics", "Loj/i6$c;", "expando", "", "Loj/i6$d;", "experienceManagerContent", "<init>", "(Loj/i6$b;Loj/i6$a;Loj/i6$c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loj/i6$b;", "b", "()Loj/i6$b;", "Loj/i6$a;", "()Loj/i6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loj/i6$c;", "()Loj/i6$c;", "d", "Ljava/util/List;", "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.i6$e, reason: from toString */
    public static final /* data */ class OnLoyaltyTierBenefitsDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ExpandAnalytics expandAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CollapseAnalytics collapseAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Expando expando;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<ExperienceManagerContent> experienceManagerContent;

        public OnLoyaltyTierBenefitsDetails(ExpandAnalytics expandAnalytics, CollapseAnalytics collapseAnalytics, Expando expando, List<ExperienceManagerContent> list) {
            this.expandAnalytics = expandAnalytics;
            this.collapseAnalytics = collapseAnalytics;
            this.expando = expando;
            this.experienceManagerContent = list;
        }

        /* renamed from: a, reason: from getter */
        public final CollapseAnalytics getCollapseAnalytics() {
            return this.collapseAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final ExpandAnalytics getExpandAnalytics() {
            return this.expandAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final Expando getExpando() {
            return this.expando;
        }

        /* renamed from: d */
        public final List<ExperienceManagerContent> m180331d() {
            return this.experienceManagerContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLoyaltyTierBenefitsDetails)) {
                return false;
            }
            OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails = (OnLoyaltyTierBenefitsDetails) other;
            return Intrinsics.m123810e(this.expandAnalytics, onLoyaltyTierBenefitsDetails.expandAnalytics) && Intrinsics.m123810e(this.collapseAnalytics, onLoyaltyTierBenefitsDetails.collapseAnalytics) && Intrinsics.m123810e(this.expando, onLoyaltyTierBenefitsDetails.expando) && Intrinsics.m123810e(this.experienceManagerContent, onLoyaltyTierBenefitsDetails.experienceManagerContent);
        }

        public int hashCode() {
            ExpandAnalytics expandAnalytics = this.expandAnalytics;
            int iHashCode = (expandAnalytics == null ? 0 : expandAnalytics.hashCode()) * 31;
            CollapseAnalytics collapseAnalytics = this.collapseAnalytics;
            int iHashCode2 = (iHashCode + (collapseAnalytics == null ? 0 : collapseAnalytics.hashCode())) * 31;
            Expando expando = this.expando;
            int iHashCode3 = (iHashCode2 + (expando == null ? 0 : expando.hashCode())) * 31;
            List<ExperienceManagerContent> list = this.experienceManagerContent;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnLoyaltyTierBenefitsDetails(expandAnalytics=" + this.expandAnalytics + ", collapseAnalytics=" + this.collapseAnalytics + ", expando=" + this.expando + ", experienceManagerContent=" + this.experienceManagerContent + ")";
        }
    }

    public TierProgressionContentFragment(@NotNull String __typename, OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails, LoyaltyClarityDetailsFragment loyaltyClarityDetailsFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onLoyaltyTierBenefitsDetails = onLoyaltyTierBenefitsDetails;
        this.loyaltyClarityDetailsFragment = loyaltyClarityDetailsFragment;
    }

    /* renamed from: a, reason: from getter */
    public final LoyaltyClarityDetailsFragment getLoyaltyClarityDetailsFragment() {
        return this.loyaltyClarityDetailsFragment;
    }

    /* renamed from: b, reason: from getter */
    public final OnLoyaltyTierBenefitsDetails getOnLoyaltyTierBenefitsDetails() {
        return this.onLoyaltyTierBenefitsDetails;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierProgressionContentFragment)) {
            return false;
        }
        TierProgressionContentFragment tierProgressionContentFragment = (TierProgressionContentFragment) other;
        return Intrinsics.m123810e(this.__typename, tierProgressionContentFragment.__typename) && Intrinsics.m123810e(this.onLoyaltyTierBenefitsDetails, tierProgressionContentFragment.onLoyaltyTierBenefitsDetails) && Intrinsics.m123810e(this.loyaltyClarityDetailsFragment, tierProgressionContentFragment.loyaltyClarityDetailsFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails = this.onLoyaltyTierBenefitsDetails;
        int iHashCode2 = (iHashCode + (onLoyaltyTierBenefitsDetails == null ? 0 : onLoyaltyTierBenefitsDetails.hashCode())) * 31;
        LoyaltyClarityDetailsFragment loyaltyClarityDetailsFragment = this.loyaltyClarityDetailsFragment;
        return iHashCode2 + (loyaltyClarityDetailsFragment != null ? loyaltyClarityDetailsFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TierProgressionContentFragment(__typename=" + this.__typename + ", onLoyaltyTierBenefitsDetails=" + this.onLoyaltyTierBenefitsDetails + ", loyaltyClarityDetailsFragment=" + this.loyaltyClarityDetailsFragment + ")";
    }
}
