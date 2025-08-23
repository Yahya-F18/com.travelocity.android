package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p222ey.UniversalProfileErrorSummaryFragment;

/* compiled from: GenerateUploadUrlErrorResponseFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001a\u001d\u0018\"B?\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b¨\u0006#"}, m122960d2 = {"Ltm/f;", "Lma/m0;", "", "Ltm/f$a;", "accountTakeOverWidgets", "Ltm/f$c;", "errorFields", "Ltm/f$d;", "errorSummary", "Ltm/f$b;", "clickstreamAnalytics", "<init>", "(Ljava/util/List;Ljava/util/List;Ltm/f$d;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Ltm/f$d;", "()Ltm/f$d;", "g", "b", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.f, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class GenerateUploadUrlErrorResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<AccountTakeOverWidget> accountTakeOverWidgets;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ErrorField> errorFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ErrorSummary errorSummary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClickstreamAnalytic> clickstreamAnalytics;

    /* compiled from: GenerateUploadUrlErrorResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/f$a;", "", "", "__typename", "Ltm/p0;", "universalProfileAccountTakeOverWidgetFragment", "<init>", "(Ljava/lang/String;Ltm/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/p0;", "()Ltm/p0;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.f$a, reason: from toString */
    public static final /* data */ class AccountTakeOverWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileAccountTakeOverWidgetFragment universalProfileAccountTakeOverWidgetFragment;

        public AccountTakeOverWidget(@NotNull String __typename, @NotNull UniversalProfileAccountTakeOverWidgetFragment universalProfileAccountTakeOverWidgetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileAccountTakeOverWidgetFragment, "universalProfileAccountTakeOverWidgetFragment");
            this.__typename = __typename;
            this.universalProfileAccountTakeOverWidgetFragment = universalProfileAccountTakeOverWidgetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileAccountTakeOverWidgetFragment getUniversalProfileAccountTakeOverWidgetFragment() {
            return this.universalProfileAccountTakeOverWidgetFragment;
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
            if (!(other instanceof AccountTakeOverWidget)) {
                return false;
            }
            AccountTakeOverWidget accountTakeOverWidget = (AccountTakeOverWidget) other;
            return Intrinsics.m123810e(this.__typename, accountTakeOverWidget.__typename) && Intrinsics.m123810e(this.universalProfileAccountTakeOverWidgetFragment, accountTakeOverWidget.universalProfileAccountTakeOverWidgetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileAccountTakeOverWidgetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccountTakeOverWidget(__typename=" + this.__typename + ", universalProfileAccountTakeOverWidgetFragment=" + this.universalProfileAccountTakeOverWidgetFragment + ")";
        }
    }

    /* compiled from: GenerateUploadUrlErrorResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ltm/f$b;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.f$b, reason: from toString */
    public static final /* data */ class ClickstreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public ClickstreamAnalytic(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.eventVersion = eventVersion;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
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
            if (!(other instanceof ClickstreamAnalytic)) {
                return false;
            }
            ClickstreamAnalytic clickstreamAnalytic = (ClickstreamAnalytic) other;
            return Intrinsics.m123810e(this.eventName, clickstreamAnalytic.eventName) && Intrinsics.m123810e(this.eventVersion, clickstreamAnalytic.eventVersion) && Intrinsics.m123810e(this.payload, clickstreamAnalytic.payload);
        }

        public int hashCode() {
            return (((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytic(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: GenerateUploadUrlErrorResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/f$c;", "", "", "__typename", "Ltm/o7;", "universalProfileErrorFieldFragment", "<init>", "(Ljava/lang/String;Ltm/o7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/o7;", "()Ltm/o7;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.f$c, reason: from toString */
    public static final /* data */ class ErrorField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileErrorFieldFragment universalProfileErrorFieldFragment;

        public ErrorField(@NotNull String __typename, @NotNull UniversalProfileErrorFieldFragment universalProfileErrorFieldFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileErrorFieldFragment, "universalProfileErrorFieldFragment");
            this.__typename = __typename;
            this.universalProfileErrorFieldFragment = universalProfileErrorFieldFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileErrorFieldFragment getUniversalProfileErrorFieldFragment() {
            return this.universalProfileErrorFieldFragment;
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
            if (!(other instanceof ErrorField)) {
                return false;
            }
            ErrorField errorField = (ErrorField) other;
            return Intrinsics.m123810e(this.__typename, errorField.__typename) && Intrinsics.m123810e(this.universalProfileErrorFieldFragment, errorField.universalProfileErrorFieldFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileErrorFieldFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorField(__typename=" + this.__typename + ", universalProfileErrorFieldFragment=" + this.universalProfileErrorFieldFragment + ")";
        }
    }

    /* compiled from: GenerateUploadUrlErrorResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/f$d;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.f$d, reason: from toString */
    public static final /* data */ class ErrorSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;

        public ErrorSummary(@NotNull String __typename, @NotNull UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileErrorSummaryFragment, "universalProfileErrorSummaryFragment");
            this.__typename = __typename;
            this.universalProfileErrorSummaryFragment = universalProfileErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileErrorSummaryFragment getUniversalProfileErrorSummaryFragment() {
            return this.universalProfileErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary)) {
                return false;
            }
            ErrorSummary errorSummary = (ErrorSummary) other;
            return Intrinsics.m123810e(this.__typename, errorSummary.__typename) && Intrinsics.m123810e(this.universalProfileErrorSummaryFragment, errorSummary.universalProfileErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(__typename=" + this.__typename + ", universalProfileErrorSummaryFragment=" + this.universalProfileErrorSummaryFragment + ")";
        }
    }

    public GenerateUploadUrlErrorResponseFragment(List<AccountTakeOverWidget> list, List<ErrorField> list2, ErrorSummary errorSummary, @NotNull List<ClickstreamAnalytic> clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
        this.accountTakeOverWidgets = list;
        this.errorFields = list2;
        this.errorSummary = errorSummary;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    /* renamed from: a */
    public final List<AccountTakeOverWidget> m231144a() {
        return this.accountTakeOverWidgets;
    }

    @NotNull
    /* renamed from: b */
    public final List<ClickstreamAnalytic> m231145b() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: c */
    public final List<ErrorField> m231146c() {
        return this.errorFields;
    }

    /* renamed from: d, reason: from getter */
    public final ErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateUploadUrlErrorResponseFragment)) {
            return false;
        }
        GenerateUploadUrlErrorResponseFragment generateUploadUrlErrorResponseFragment = (GenerateUploadUrlErrorResponseFragment) other;
        return Intrinsics.m123810e(this.accountTakeOverWidgets, generateUploadUrlErrorResponseFragment.accountTakeOverWidgets) && Intrinsics.m123810e(this.errorFields, generateUploadUrlErrorResponseFragment.errorFields) && Intrinsics.m123810e(this.errorSummary, generateUploadUrlErrorResponseFragment.errorSummary) && Intrinsics.m123810e(this.clickstreamAnalytics, generateUploadUrlErrorResponseFragment.clickstreamAnalytics);
    }

    public int hashCode() {
        List<AccountTakeOverWidget> list = this.accountTakeOverWidgets;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ErrorField> list2 = this.errorFields;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        ErrorSummary errorSummary = this.errorSummary;
        return ((iHashCode2 + (errorSummary != null ? errorSummary.hashCode() : 0)) * 31) + this.clickstreamAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "GenerateUploadUrlErrorResponseFragment(accountTakeOverWidgets=" + this.accountTakeOverWidgets + ", errorFields=" + this.errorFields + ", errorSummary=" + this.errorSummary + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
