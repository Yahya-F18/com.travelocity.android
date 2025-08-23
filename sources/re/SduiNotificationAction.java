package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SduiNotificationAction.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001c $\u0018B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Lre/gd0;", "Lma/m0;", "", "__typename", "Lre/gd0$a;", "onNotificationAnalytics", "Lre/gd0$b;", "onNotificationCookie", "Lre/gd0$c;", "onNotificationMarketing", "Lre/gd0$d;", "onNotificationSpecifications", "<init>", "(Ljava/lang/String;Lre/gd0$a;Lre/gd0$b;Lre/gd0$c;Lre/gd0$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lre/gd0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/gd0$a;", PhoneLaunchActivity.TAG, "Lre/gd0$b;", "b", "()Lre/gd0$b;", "g", "Lre/gd0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/gd0$c;", "h", "Lre/gd0$d;", "()Lre/gd0$d;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.gd0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SduiNotificationAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnNotificationAnalytics onNotificationAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnNotificationCookie onNotificationCookie;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnNotificationMarketing onNotificationMarketing;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnNotificationSpecifications onNotificationSpecifications;

    /* compiled from: SduiNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/gd0$a;", "", "", "description", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gd0$a, reason: from toString */
    public static final /* data */ class OnNotificationAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public OnNotificationAnalytics(String str, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.description = str;
            this.referrerId = referrerId;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnNotificationAnalytics)) {
                return false;
            }
            OnNotificationAnalytics onNotificationAnalytics = (OnNotificationAnalytics) other;
            return Intrinsics.m123810e(this.description, onNotificationAnalytics.description) && Intrinsics.m123810e(this.referrerId, onNotificationAnalytics.referrerId);
        }

        public int hashCode() {
            String str = this.description;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnNotificationAnalytics(description=" + this.description + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: SduiNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lre/gd0$b;", "", "", "name", "value", "expires", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gd0$b, reason: from toString */
    public static final /* data */ class OnNotificationCookie {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String expires;

        public OnNotificationCookie(@NotNull String name, @NotNull String value, @NotNull String expires) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(expires, "expires");
            this.name = name;
            this.value = value;
            this.expires = expires;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getExpires() {
            return this.expires;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnNotificationCookie)) {
                return false;
            }
            OnNotificationCookie onNotificationCookie = (OnNotificationCookie) other;
            return Intrinsics.m123810e(this.name, onNotificationCookie.name) && Intrinsics.m123810e(this.value, onNotificationCookie.value) && Intrinsics.m123810e(this.expires, onNotificationCookie.expires);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + this.expires.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnNotificationCookie(name=" + this.name + ", value=" + this.value + ", expires=" + this.expires + ")";
        }
    }

    /* compiled from: SduiNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/gd0$c;", "", "", "marketingCode", Constants.INBOX_MARKETING_CODE_DETAIL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gd0$c, reason: from toString */
    public static final /* data */ class OnNotificationMarketing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String marketingCode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String marketingCodeDetail;

        public OnNotificationMarketing(@NotNull String marketingCode, @NotNull String marketingCodeDetail) {
            Intrinsics.checkNotNullParameter(marketingCode, "marketingCode");
            Intrinsics.checkNotNullParameter(marketingCodeDetail, "marketingCodeDetail");
            this.marketingCode = marketingCode;
            this.marketingCodeDetail = marketingCodeDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMarketingCode() {
            return this.marketingCode;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMarketingCodeDetail() {
            return this.marketingCodeDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnNotificationMarketing)) {
                return false;
            }
            OnNotificationMarketing onNotificationMarketing = (OnNotificationMarketing) other;
            return Intrinsics.m123810e(this.marketingCode, onNotificationMarketing.marketingCode) && Intrinsics.m123810e(this.marketingCodeDetail, onNotificationMarketing.marketingCodeDetail);
        }

        public int hashCode() {
            return (this.marketingCode.hashCode() * 31) + this.marketingCodeDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnNotificationMarketing(marketingCode=" + this.marketingCode + ", marketingCodeDetail=" + this.marketingCodeDetail + ")";
        }
    }

    /* compiled from: SduiNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lre/gd0$d;", "", "", "dismiss", "read", "seen", "", "id", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gd0$d, reason: from toString */
    public static final /* data */ class OnNotificationSpecifications {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean dismiss;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean read;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean seen;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String id;

        public OnNotificationSpecifications(Boolean bool, Boolean bool2, Boolean bool3, String str) {
            this.dismiss = bool;
            this.read = bool2;
            this.seen = bool3;
            this.id = str;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getDismiss() {
            return this.dismiss;
        }

        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getRead() {
            return this.read;
        }

        /* renamed from: d, reason: from getter */
        public final Boolean getSeen() {
            return this.seen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnNotificationSpecifications)) {
                return false;
            }
            OnNotificationSpecifications onNotificationSpecifications = (OnNotificationSpecifications) other;
            return Intrinsics.m123810e(this.dismiss, onNotificationSpecifications.dismiss) && Intrinsics.m123810e(this.read, onNotificationSpecifications.read) && Intrinsics.m123810e(this.seen, onNotificationSpecifications.seen) && Intrinsics.m123810e(this.id, onNotificationSpecifications.id);
        }

        public int hashCode() {
            Boolean bool = this.dismiss;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.read;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.seen;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str = this.id;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnNotificationSpecifications(dismiss=" + this.dismiss + ", read=" + this.read + ", seen=" + this.seen + ", id=" + this.id + ")";
        }
    }

    public SduiNotificationAction(@NotNull String __typename, OnNotificationAnalytics onNotificationAnalytics, OnNotificationCookie onNotificationCookie, OnNotificationMarketing onNotificationMarketing, OnNotificationSpecifications onNotificationSpecifications) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onNotificationAnalytics = onNotificationAnalytics;
        this.onNotificationCookie = onNotificationCookie;
        this.onNotificationMarketing = onNotificationMarketing;
        this.onNotificationSpecifications = onNotificationSpecifications;
    }

    /* renamed from: a, reason: from getter */
    public final OnNotificationAnalytics getOnNotificationAnalytics() {
        return this.onNotificationAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final OnNotificationCookie getOnNotificationCookie() {
        return this.onNotificationCookie;
    }

    /* renamed from: c, reason: from getter */
    public final OnNotificationMarketing getOnNotificationMarketing() {
        return this.onNotificationMarketing;
    }

    /* renamed from: d, reason: from getter */
    public final OnNotificationSpecifications getOnNotificationSpecifications() {
        return this.onNotificationSpecifications;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SduiNotificationAction)) {
            return false;
        }
        SduiNotificationAction sduiNotificationAction = (SduiNotificationAction) other;
        return Intrinsics.m123810e(this.__typename, sduiNotificationAction.__typename) && Intrinsics.m123810e(this.onNotificationAnalytics, sduiNotificationAction.onNotificationAnalytics) && Intrinsics.m123810e(this.onNotificationCookie, sduiNotificationAction.onNotificationCookie) && Intrinsics.m123810e(this.onNotificationMarketing, sduiNotificationAction.onNotificationMarketing) && Intrinsics.m123810e(this.onNotificationSpecifications, sduiNotificationAction.onNotificationSpecifications);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnNotificationAnalytics onNotificationAnalytics = this.onNotificationAnalytics;
        int iHashCode2 = (iHashCode + (onNotificationAnalytics == null ? 0 : onNotificationAnalytics.hashCode())) * 31;
        OnNotificationCookie onNotificationCookie = this.onNotificationCookie;
        int iHashCode3 = (iHashCode2 + (onNotificationCookie == null ? 0 : onNotificationCookie.hashCode())) * 31;
        OnNotificationMarketing onNotificationMarketing = this.onNotificationMarketing;
        int iHashCode4 = (iHashCode3 + (onNotificationMarketing == null ? 0 : onNotificationMarketing.hashCode())) * 31;
        OnNotificationSpecifications onNotificationSpecifications = this.onNotificationSpecifications;
        return iHashCode4 + (onNotificationSpecifications != null ? onNotificationSpecifications.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SduiNotificationAction(__typename=" + this.__typename + ", onNotificationAnalytics=" + this.onNotificationAnalytics + ", onNotificationCookie=" + this.onNotificationCookie + ", onNotificationMarketing=" + this.onNotificationMarketing + ", onNotificationSpecifications=" + this.onNotificationSpecifications + ")";
    }
}
