package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ma.C46493q;
import ma.C46500t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Customer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Customer;", "", "<init>", "()V", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Customer {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final C46493q __searchHistory_filterCriteria = new C46493q.a("filterCriteria").m146467a();

    @NotNull
    private static final C46493q __searchHistory_includeBookedSearches = new C46493q.a("includeBookedSearches").m146467a();

    @NotNull
    private static final C46493q __searchHistory_numberOfResults = new C46493q.a("numberOfResults").m146467a();

    @NotNull
    private static final C46493q __searchHistory_types = new C46493q.a("types").m146467a();

    @NotNull
    private static final C46500t0 type = new C46500t0.a("Customer").m146488a();

    /* compiled from: Customer.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Customer$Companion;", "", "<init>", "()V", "Lma/q;", "__searchHistory_filterCriteria", "Lma/q;", "get__searchHistory_filterCriteria", "()Lma/q;", "__searchHistory_includeBookedSearches", "get__searchHistory_includeBookedSearches", "__searchHistory_numberOfResults", "get__searchHistory_numberOfResults", "__searchHistory_types", "get__searchHistory_types", "Lma/t0;", "type", "Lma/t0;", "getType", "()Lma/t0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C46500t0 getType() {
            return Customer.type;
        }

        @NotNull
        public final C46493q get__searchHistory_filterCriteria() {
            return Customer.__searchHistory_filterCriteria;
        }

        @NotNull
        public final C46493q get__searchHistory_includeBookedSearches() {
            return Customer.__searchHistory_includeBookedSearches;
        }

        @NotNull
        public final C46493q get__searchHistory_numberOfResults() {
            return Customer.__searchHistory_numberOfResults;
        }

        @NotNull
        public final C46493q get__searchHistory_types() {
            return Customer.__searchHistory_types;
        }

        private Companion() {
        }
    }
}
