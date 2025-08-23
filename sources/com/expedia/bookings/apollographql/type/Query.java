package com.expedia.bookings.apollographql.type;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ma.C46493q;
import ma.C46500t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Query.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Query;", "", "<init>", "()V", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Query {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final C46493q __campaignRecommendations_campaignIds = new C46493q.a("campaignIds").m146467a();

    @NotNull
    private static final C46493q __campaignRecommendations_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __campaignRecommendations_includeDeals = new C46493q.a("includeDeals").m146467a();

    @NotNull
    private static final C46493q __checkout_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __clickToClaimToast_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __clickToClaimToast_offerCode = new C46493q.a("offerCode").m146467a();

    @NotNull
    private static final C46493q __customer_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __deleteAccountForm_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __destinationInsights_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __destinationInsights_regionId = new C46493q.a("regionId").m146467a();

    @NotNull
    private static final C46493q __flightPreferencesForm_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __passportsForm_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __passportsForm_formContext = new C46493q.a("formContext").m146467a();

    @NotNull
    private static final C46493q __personalInfoForm_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __propertySearch_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __propertySearch_dateRange = new C46493q.a("dateRange").m146467a();

    @NotNull
    private static final C46493q __propertySearch_destination = new C46493q.a("destination").m146467a();

    @NotNull
    private static final C46493q __propertySearch_searchPagination = new C46493q.a("searchPagination").m146467a();

    @NotNull
    private static final C46493q __propertySearch_sort = new C46493q.a(Constants.HOTEL_FILTER_SORT_KEY).m146467a();

    @NotNull
    private static final C46493q __rewardProgramsForm_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __rewardProgramsForm_formContext = new C46493q.a("formContext").m146467a();

    @NotNull
    private static final C46493q __siteConfigurations_request = new C46493q.a(ReqResponseLog.KEY_REQUEST).m146467a();

    @NotNull
    private static final C46493q __tsaForm_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46500t0 type = new C46500t0.a("Query").m146488a();

    /* compiled from: Query.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Query$Companion;", "", "<init>", "()V", "Lma/q;", "__campaignRecommendations_campaignIds", "Lma/q;", "get__campaignRecommendations_campaignIds", "()Lma/q;", "__campaignRecommendations_context", "get__campaignRecommendations_context", "__campaignRecommendations_includeDeals", "get__campaignRecommendations_includeDeals", "__checkout_context", "get__checkout_context", "__clickToClaimToast_context", "get__clickToClaimToast_context", "__clickToClaimToast_offerCode", "get__clickToClaimToast_offerCode", "__customer_context", "get__customer_context", "__deleteAccountForm_context", "get__deleteAccountForm_context", "__destinationInsights_context", "get__destinationInsights_context", "__destinationInsights_regionId", "get__destinationInsights_regionId", "__flightPreferencesForm_context", "get__flightPreferencesForm_context", "__passportsForm_context", "get__passportsForm_context", "__passportsForm_formContext", "get__passportsForm_formContext", "__personalInfoForm_context", "get__personalInfoForm_context", "__propertySearch_context", "get__propertySearch_context", "__propertySearch_dateRange", "get__propertySearch_dateRange", "__propertySearch_destination", "get__propertySearch_destination", "__propertySearch_searchPagination", "get__propertySearch_searchPagination", "__propertySearch_sort", "get__propertySearch_sort", "__rewardProgramsForm_context", "get__rewardProgramsForm_context", "__rewardProgramsForm_formContext", "get__rewardProgramsForm_formContext", "__siteConfigurations_request", "get__siteConfigurations_request", "__tsaForm_context", "get__tsaForm_context", "Lma/t0;", "type", "Lma/t0;", "getType", "()Lma/t0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C46500t0 getType() {
            return Query.type;
        }

        @NotNull
        public final C46493q get__campaignRecommendations_campaignIds() {
            return Query.__campaignRecommendations_campaignIds;
        }

        @NotNull
        public final C46493q get__campaignRecommendations_context() {
            return Query.__campaignRecommendations_context;
        }

        @NotNull
        public final C46493q get__campaignRecommendations_includeDeals() {
            return Query.__campaignRecommendations_includeDeals;
        }

        @NotNull
        public final C46493q get__checkout_context() {
            return Query.__checkout_context;
        }

        @NotNull
        public final C46493q get__clickToClaimToast_context() {
            return Query.__clickToClaimToast_context;
        }

        @NotNull
        public final C46493q get__clickToClaimToast_offerCode() {
            return Query.__clickToClaimToast_offerCode;
        }

        @NotNull
        public final C46493q get__customer_context() {
            return Query.__customer_context;
        }

        @NotNull
        public final C46493q get__deleteAccountForm_context() {
            return Query.__deleteAccountForm_context;
        }

        @NotNull
        public final C46493q get__destinationInsights_context() {
            return Query.__destinationInsights_context;
        }

        @NotNull
        public final C46493q get__destinationInsights_regionId() {
            return Query.__destinationInsights_regionId;
        }

        @NotNull
        public final C46493q get__flightPreferencesForm_context() {
            return Query.__flightPreferencesForm_context;
        }

        @NotNull
        public final C46493q get__passportsForm_context() {
            return Query.__passportsForm_context;
        }

        @NotNull
        public final C46493q get__passportsForm_formContext() {
            return Query.__passportsForm_formContext;
        }

        @NotNull
        public final C46493q get__personalInfoForm_context() {
            return Query.__personalInfoForm_context;
        }

        @NotNull
        public final C46493q get__propertySearch_context() {
            return Query.__propertySearch_context;
        }

        @NotNull
        public final C46493q get__propertySearch_dateRange() {
            return Query.__propertySearch_dateRange;
        }

        @NotNull
        public final C46493q get__propertySearch_destination() {
            return Query.__propertySearch_destination;
        }

        @NotNull
        public final C46493q get__propertySearch_searchPagination() {
            return Query.__propertySearch_searchPagination;
        }

        @NotNull
        public final C46493q get__propertySearch_sort() {
            return Query.__propertySearch_sort;
        }

        @NotNull
        public final C46493q get__rewardProgramsForm_context() {
            return Query.__rewardProgramsForm_context;
        }

        @NotNull
        public final C46493q get__rewardProgramsForm_formContext() {
            return Query.__rewardProgramsForm_formContext;
        }

        @NotNull
        public final C46493q get__siteConfigurations_request() {
            return Query.__siteConfigurations_request;
        }

        @NotNull
        public final C46493q get__tsaForm_context() {
            return Query.__tsaForm_context;
        }

        private Companion() {
        }
    }
}
