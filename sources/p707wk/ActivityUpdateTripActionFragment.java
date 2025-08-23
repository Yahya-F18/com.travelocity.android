package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityUpdateTripActionFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0004'\u001d\u0018\u001aB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001b\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lwk/ha;", "Lma/m0;", "", "accessibilityText", "Lwk/ha$b;", "clientSideAnalytics", "Lwk/ha$c;", "newOfferNaturalKey", "Lwk/ha$d;", "oldOfferNaturalKey", "Lwk/ha$a;", "callbackMessages", "<init>", "(Ljava/lang/String;Lwk/ha$b;Lwk/ha$c;Lwk/ha$d;Lwk/ha$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lwk/ha$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/ha$b;", PhoneLaunchActivity.TAG, "Lwk/ha$c;", "()Lwk/ha$c;", "g", "Lwk/ha$d;", "()Lwk/ha$d;", "h", "Lwk/ha$a;", "b", "()Lwk/ha$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.ha, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityUpdateTripActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final NewOfferNaturalKey newOfferNaturalKey;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final OldOfferNaturalKey oldOfferNaturalKey;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CallbackMessages callbackMessages;

    /* compiled from: ActivityUpdateTripActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwk/ha$a;", "", "", "failure", "success", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ha$a, reason: from toString */
    public static final /* data */ class CallbackMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String failure;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String success;

        public CallbackMessages(@NotNull String failure, @NotNull String success) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            Intrinsics.checkNotNullParameter(success, "success");
            this.failure = failure;
            this.success = success;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFailure() {
            return this.failure;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSuccess() {
            return this.success;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallbackMessages)) {
                return false;
            }
            CallbackMessages callbackMessages = (CallbackMessages) other;
            return Intrinsics.m123810e(this.failure, callbackMessages.failure) && Intrinsics.m123810e(this.success, callbackMessages.success);
        }

        public int hashCode() {
            return (this.failure.hashCode() * 31) + this.success.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallbackMessages(failure=" + this.failure + ", success=" + this.success + ")";
        }
    }

    /* compiled from: ActivityUpdateTripActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ha$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ha$b, reason: from toString */
    public static final /* data */ class ClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ActivityUpdateTripActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwk/ha$c;", "", "", "offerProductNaturalKey", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ha$c, reason: from toString */
    public static final /* data */ class NewOfferNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerProductNaturalKey;

        public NewOfferNaturalKey(@NotNull String offerProductNaturalKey) {
            Intrinsics.checkNotNullParameter(offerProductNaturalKey, "offerProductNaturalKey");
            this.offerProductNaturalKey = offerProductNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferProductNaturalKey() {
            return this.offerProductNaturalKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewOfferNaturalKey) && Intrinsics.m123810e(this.offerProductNaturalKey, ((NewOfferNaturalKey) other).offerProductNaturalKey);
        }

        public int hashCode() {
            return this.offerProductNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "NewOfferNaturalKey(offerProductNaturalKey=" + this.offerProductNaturalKey + ")";
        }
    }

    /* compiled from: ActivityUpdateTripActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwk/ha$d;", "", "", "offerProductNaturalKey", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ha$d, reason: from toString */
    public static final /* data */ class OldOfferNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerProductNaturalKey;

        public OldOfferNaturalKey(@NotNull String offerProductNaturalKey) {
            Intrinsics.checkNotNullParameter(offerProductNaturalKey, "offerProductNaturalKey");
            this.offerProductNaturalKey = offerProductNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferProductNaturalKey() {
            return this.offerProductNaturalKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OldOfferNaturalKey) && Intrinsics.m123810e(this.offerProductNaturalKey, ((OldOfferNaturalKey) other).offerProductNaturalKey);
        }

        public int hashCode() {
            return this.offerProductNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "OldOfferNaturalKey(offerProductNaturalKey=" + this.offerProductNaturalKey + ")";
        }
    }

    public ActivityUpdateTripActionFragment(@NotNull String accessibilityText, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull NewOfferNaturalKey newOfferNaturalKey, @NotNull OldOfferNaturalKey oldOfferNaturalKey, CallbackMessages callbackMessages) {
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        Intrinsics.checkNotNullParameter(newOfferNaturalKey, "newOfferNaturalKey");
        Intrinsics.checkNotNullParameter(oldOfferNaturalKey, "oldOfferNaturalKey");
        this.accessibilityText = accessibilityText;
        this.clientSideAnalytics = clientSideAnalytics;
        this.newOfferNaturalKey = newOfferNaturalKey;
        this.oldOfferNaturalKey = oldOfferNaturalKey;
        this.callbackMessages = callbackMessages;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    /* renamed from: b, reason: from getter */
    public final CallbackMessages getCallbackMessages() {
        return this.callbackMessages;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final NewOfferNaturalKey getNewOfferNaturalKey() {
        return this.newOfferNaturalKey;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final OldOfferNaturalKey getOldOfferNaturalKey() {
        return this.oldOfferNaturalKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityUpdateTripActionFragment)) {
            return false;
        }
        ActivityUpdateTripActionFragment activityUpdateTripActionFragment = (ActivityUpdateTripActionFragment) other;
        return Intrinsics.m123810e(this.accessibilityText, activityUpdateTripActionFragment.accessibilityText) && Intrinsics.m123810e(this.clientSideAnalytics, activityUpdateTripActionFragment.clientSideAnalytics) && Intrinsics.m123810e(this.newOfferNaturalKey, activityUpdateTripActionFragment.newOfferNaturalKey) && Intrinsics.m123810e(this.oldOfferNaturalKey, activityUpdateTripActionFragment.oldOfferNaturalKey) && Intrinsics.m123810e(this.callbackMessages, activityUpdateTripActionFragment.callbackMessages);
    }

    public int hashCode() {
        int iHashCode = ((((((this.accessibilityText.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.newOfferNaturalKey.hashCode()) * 31) + this.oldOfferNaturalKey.hashCode()) * 31;
        CallbackMessages callbackMessages = this.callbackMessages;
        return iHashCode + (callbackMessages == null ? 0 : callbackMessages.hashCode());
    }

    @NotNull
    public String toString() {
        return "ActivityUpdateTripActionFragment(accessibilityText=" + this.accessibilityText + ", clientSideAnalytics=" + this.clientSideAnalytics + ", newOfferNaturalKey=" + this.newOfferNaturalKey + ", oldOfferNaturalKey=" + this.oldOfferNaturalKey + ", callbackMessages=" + this.callbackMessages + ")";
    }
}
