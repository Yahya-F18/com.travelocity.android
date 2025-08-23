package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: EGDSSearchFormSelectActionFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0003$ \u0019B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000e¨\u0006%"}, m122960d2 = {"Ll10/q0;", "Lma/m0;", "Ll10/q0$a;", "analytics", "", "Ll10/q0$c;", UrlParamsAndKeys.optionsParam, "Ll10/q0$b;", "apply", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ll10/q0$a;Ljava/util/List;Ll10/q0$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ll10/q0$a;", "b", "()Ll10/q0$a;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ll10/q0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/q0$b;", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.q0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSSearchFormSelectActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Apply apply;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* compiled from: EGDSSearchFormSelectActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/q0$a;", "", "", "__typename", "Lq10/u1;", "searchFormClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lq10/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/u1;", "()Lq10/u1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.q0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;

        public Analytics(@NotNull String __typename, @NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchFormClientSideAnalyticsFragment, "searchFormClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.searchFormClientSideAnalyticsFragment = searchFormClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchFormClientSideAnalyticsFragment getSearchFormClientSideAnalyticsFragment() {
            return this.searchFormClientSideAnalyticsFragment;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.searchFormClientSideAnalyticsFragment, analytics.searchFormClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", searchFormClientSideAnalyticsFragment=" + this.searchFormClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: EGDSSearchFormSelectActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/q0$b;", "", "", "__typename", "Ll10/u;", "eGDSPrimaryButtonFragment", "<init>", "(Ljava/lang/String;Ll10/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/u;", "()Ll10/u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.q0$b, reason: from toString */
    public static final /* data */ class Apply {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSPrimaryButtonFragment eGDSPrimaryButtonFragment;

        public Apply(@NotNull String __typename, EGDSPrimaryButtonFragment eGDSPrimaryButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSPrimaryButtonFragment = eGDSPrimaryButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSPrimaryButtonFragment getEGDSPrimaryButtonFragment() {
            return this.eGDSPrimaryButtonFragment;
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
            if (!(other instanceof Apply)) {
                return false;
            }
            Apply apply = (Apply) other;
            return Intrinsics.m123810e(this.__typename, apply.__typename) && Intrinsics.m123810e(this.eGDSPrimaryButtonFragment, apply.eGDSPrimaryButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSPrimaryButtonFragment eGDSPrimaryButtonFragment = this.eGDSPrimaryButtonFragment;
            return iHashCode + (eGDSPrimaryButtonFragment == null ? 0 : eGDSPrimaryButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Apply(__typename=" + this.__typename + ", eGDSPrimaryButtonFragment=" + this.eGDSPrimaryButtonFragment + ")";
        }
    }

    /* compiled from: EGDSSearchFormSelectActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/q0$c;", "", "", "__typename", "Lq10/f;", "eGDSBasicOptionFragment", "<init>", "(Ljava/lang/String;Lq10/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/f;", "()Lq10/f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.q0$c, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSBasicOptionFragment eGDSBasicOptionFragment;

        public Option(@NotNull String __typename, EGDSBasicOptionFragment eGDSBasicOptionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSBasicOptionFragment = eGDSBasicOptionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSBasicOptionFragment getEGDSBasicOptionFragment() {
            return this.eGDSBasicOptionFragment;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.eGDSBasicOptionFragment, option.eGDSBasicOptionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSBasicOptionFragment eGDSBasicOptionFragment = this.eGDSBasicOptionFragment;
            return iHashCode + (eGDSBasicOptionFragment == null ? 0 : eGDSBasicOptionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", eGDSBasicOptionFragment=" + this.eGDSBasicOptionFragment + ")";
        }
    }

    public EGDSSearchFormSelectActionFragment(@NotNull Analytics analytics, @NotNull List<Option> options, Apply apply, String str) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(options, "options");
        this.analytics = analytics;
        this.options = options;
        this.apply = apply;
        this.accessibility = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final Apply getApply() {
        return this.apply;
    }

    @NotNull
    /* renamed from: d */
    public final List<Option> m134534d() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSearchFormSelectActionFragment)) {
            return false;
        }
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment = (EGDSSearchFormSelectActionFragment) other;
        return Intrinsics.m123810e(this.analytics, eGDSSearchFormSelectActionFragment.analytics) && Intrinsics.m123810e(this.options, eGDSSearchFormSelectActionFragment.options) && Intrinsics.m123810e(this.apply, eGDSSearchFormSelectActionFragment.apply) && Intrinsics.m123810e(this.accessibility, eGDSSearchFormSelectActionFragment.accessibility);
    }

    public int hashCode() {
        int iHashCode = ((this.analytics.hashCode() * 31) + this.options.hashCode()) * 31;
        Apply apply = this.apply;
        int iHashCode2 = (iHashCode + (apply == null ? 0 : apply.hashCode())) * 31;
        String str = this.accessibility;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSSearchFormSelectActionFragment(analytics=" + this.analytics + ", options=" + this.options + ", apply=" + this.apply + ", accessibility=" + this.accessibility + ")";
    }
}
