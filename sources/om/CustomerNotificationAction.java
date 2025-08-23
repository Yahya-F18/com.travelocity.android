package om;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationAction.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u001c $\u0018B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Lom/b;", "Lma/m0;", "", "__typename", "Lom/b$a;", "onCustomerNotificationAnalytics", "Lom/b$b;", "onCustomerNotificationCookie", "Lom/b$c;", "onCustomerNotificationMarketing", "Lom/b$d;", "onCustomerNotificationModifiableAttributes", "<init>", "(Ljava/lang/String;Lom/b$a;Lom/b$b;Lom/b$c;Lom/b$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lom/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lom/b$a;", PhoneLaunchActivity.TAG, "Lom/b$b;", "b", "()Lom/b$b;", "g", "Lom/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lom/b$c;", "h", "Lom/b$d;", "()Lom/b$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: om.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CustomerNotificationAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnCustomerNotificationAnalytics onCustomerNotificationAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnCustomerNotificationCookie onCustomerNotificationCookie;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnCustomerNotificationMarketing onCustomerNotificationMarketing;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnCustomerNotificationModifiableAttributes onCustomerNotificationModifiableAttributes;

    /* compiled from: CustomerNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lom/b$a;", "", "", "description", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.b$a, reason: from toString */
    public static final /* data */ class OnCustomerNotificationAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public OnCustomerNotificationAnalytics(String str, @NotNull String referrerId) {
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
            if (!(other instanceof OnCustomerNotificationAnalytics)) {
                return false;
            }
            OnCustomerNotificationAnalytics onCustomerNotificationAnalytics = (OnCustomerNotificationAnalytics) other;
            return Intrinsics.m123810e(this.description, onCustomerNotificationAnalytics.description) && Intrinsics.m123810e(this.referrerId, onCustomerNotificationAnalytics.referrerId);
        }

        public int hashCode() {
            String str = this.description;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCustomerNotificationAnalytics(description=" + this.description + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: CustomerNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lom/b$b;", "", "", "name", "value", "expires", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.b$b, reason: from toString */
    public static final /* data */ class OnCustomerNotificationCookie {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String expires;

        public OnCustomerNotificationCookie(@NotNull String name, @NotNull String value, @NotNull String expires) {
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
            if (!(other instanceof OnCustomerNotificationCookie)) {
                return false;
            }
            OnCustomerNotificationCookie onCustomerNotificationCookie = (OnCustomerNotificationCookie) other;
            return Intrinsics.m123810e(this.name, onCustomerNotificationCookie.name) && Intrinsics.m123810e(this.value, onCustomerNotificationCookie.value) && Intrinsics.m123810e(this.expires, onCustomerNotificationCookie.expires);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + this.expires.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCustomerNotificationCookie(name=" + this.name + ", value=" + this.value + ", expires=" + this.expires + ")";
        }
    }

    /* compiled from: CustomerNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lom/b$c;", "", "", "marketingCode", Constants.INBOX_MARKETING_CODE_DETAIL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.b$c, reason: from toString */
    public static final /* data */ class OnCustomerNotificationMarketing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String marketingCode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String marketingCodeDetail;

        public OnCustomerNotificationMarketing(@NotNull String marketingCode, @NotNull String marketingCodeDetail) {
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
            if (!(other instanceof OnCustomerNotificationMarketing)) {
                return false;
            }
            OnCustomerNotificationMarketing onCustomerNotificationMarketing = (OnCustomerNotificationMarketing) other;
            return Intrinsics.m123810e(this.marketingCode, onCustomerNotificationMarketing.marketingCode) && Intrinsics.m123810e(this.marketingCodeDetail, onCustomerNotificationMarketing.marketingCodeDetail);
        }

        public int hashCode() {
            return (this.marketingCode.hashCode() * 31) + this.marketingCodeDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCustomerNotificationMarketing(marketingCode=" + this.marketingCode + ", marketingCodeDetail=" + this.marketingCodeDetail + ")";
        }
    }

    /* compiled from: CustomerNotificationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lom/b$d;", "", "", "dismiss", "read", "seen", "", "id", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.b$d, reason: from toString */
    public static final /* data */ class OnCustomerNotificationModifiableAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean dismiss;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean read;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean seen;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String id;

        public OnCustomerNotificationModifiableAttributes(Boolean bool, Boolean bool2, Boolean bool3, String str) {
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
            if (!(other instanceof OnCustomerNotificationModifiableAttributes)) {
                return false;
            }
            OnCustomerNotificationModifiableAttributes onCustomerNotificationModifiableAttributes = (OnCustomerNotificationModifiableAttributes) other;
            return Intrinsics.m123810e(this.dismiss, onCustomerNotificationModifiableAttributes.dismiss) && Intrinsics.m123810e(this.read, onCustomerNotificationModifiableAttributes.read) && Intrinsics.m123810e(this.seen, onCustomerNotificationModifiableAttributes.seen) && Intrinsics.m123810e(this.id, onCustomerNotificationModifiableAttributes.id);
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
            return "OnCustomerNotificationModifiableAttributes(dismiss=" + this.dismiss + ", read=" + this.read + ", seen=" + this.seen + ", id=" + this.id + ")";
        }
    }

    public CustomerNotificationAction(@NotNull String __typename, OnCustomerNotificationAnalytics onCustomerNotificationAnalytics, OnCustomerNotificationCookie onCustomerNotificationCookie, OnCustomerNotificationMarketing onCustomerNotificationMarketing, OnCustomerNotificationModifiableAttributes onCustomerNotificationModifiableAttributes) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onCustomerNotificationAnalytics = onCustomerNotificationAnalytics;
        this.onCustomerNotificationCookie = onCustomerNotificationCookie;
        this.onCustomerNotificationMarketing = onCustomerNotificationMarketing;
        this.onCustomerNotificationModifiableAttributes = onCustomerNotificationModifiableAttributes;
    }

    /* renamed from: a, reason: from getter */
    public final OnCustomerNotificationAnalytics getOnCustomerNotificationAnalytics() {
        return this.onCustomerNotificationAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final OnCustomerNotificationCookie getOnCustomerNotificationCookie() {
        return this.onCustomerNotificationCookie;
    }

    /* renamed from: c, reason: from getter */
    public final OnCustomerNotificationMarketing getOnCustomerNotificationMarketing() {
        return this.onCustomerNotificationMarketing;
    }

    /* renamed from: d, reason: from getter */
    public final OnCustomerNotificationModifiableAttributes getOnCustomerNotificationModifiableAttributes() {
        return this.onCustomerNotificationModifiableAttributes;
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
        if (!(other instanceof CustomerNotificationAction)) {
            return false;
        }
        CustomerNotificationAction customerNotificationAction = (CustomerNotificationAction) other;
        return Intrinsics.m123810e(this.__typename, customerNotificationAction.__typename) && Intrinsics.m123810e(this.onCustomerNotificationAnalytics, customerNotificationAction.onCustomerNotificationAnalytics) && Intrinsics.m123810e(this.onCustomerNotificationCookie, customerNotificationAction.onCustomerNotificationCookie) && Intrinsics.m123810e(this.onCustomerNotificationMarketing, customerNotificationAction.onCustomerNotificationMarketing) && Intrinsics.m123810e(this.onCustomerNotificationModifiableAttributes, customerNotificationAction.onCustomerNotificationModifiableAttributes);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnCustomerNotificationAnalytics onCustomerNotificationAnalytics = this.onCustomerNotificationAnalytics;
        int iHashCode2 = (iHashCode + (onCustomerNotificationAnalytics == null ? 0 : onCustomerNotificationAnalytics.hashCode())) * 31;
        OnCustomerNotificationCookie onCustomerNotificationCookie = this.onCustomerNotificationCookie;
        int iHashCode3 = (iHashCode2 + (onCustomerNotificationCookie == null ? 0 : onCustomerNotificationCookie.hashCode())) * 31;
        OnCustomerNotificationMarketing onCustomerNotificationMarketing = this.onCustomerNotificationMarketing;
        int iHashCode4 = (iHashCode3 + (onCustomerNotificationMarketing == null ? 0 : onCustomerNotificationMarketing.hashCode())) * 31;
        OnCustomerNotificationModifiableAttributes onCustomerNotificationModifiableAttributes = this.onCustomerNotificationModifiableAttributes;
        return iHashCode4 + (onCustomerNotificationModifiableAttributes != null ? onCustomerNotificationModifiableAttributes.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationAction(__typename=" + this.__typename + ", onCustomerNotificationAnalytics=" + this.onCustomerNotificationAnalytics + ", onCustomerNotificationCookie=" + this.onCustomerNotificationCookie + ", onCustomerNotificationMarketing=" + this.onCustomerNotificationMarketing + ", onCustomerNotificationModifiableAttributes=" + this.onCustomerNotificationModifiableAttributes + ")";
    }
}
