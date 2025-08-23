package com.expedia.bookings.server;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BexInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b&\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/server/BexInterceptors;", "", "<init>", "(Ljava/lang/String;I)V", "UIS_PRIME", "UIS_PRIME_MERGE", "NO_OP", "GAIA", "ESS", "GQL_INFO", "TRAVEL_GRAPH", "SATELLITE", "HMAC", "FIREBASE_PERF", "USER_AGENT_ID", "COOKIE_MONITOR", "DUA_ID", "OFFLINE_REQUEST_HEADER", "OFFLINE_REQUEST_HEADER_GRAPHQL", "X_PAGE_ID", "CLIENT_INFO", "NETWORK_CALL_LOGGING", "MERCH", "AUTO_SIGN_OUT", "PACKAGE_UIS_PRIME_MERGE", "PACKAGES_X_PAGE_ID", "PACKAGE_NETWORK_CALL_LOGGER", "EG_SESSIONTOKEN_DECODER", "PERF_TRACKER", "QUANTUM", "DATADOG", "CACHE_HEADER", "OKHTTP_EXCEPTION_HANDLER", "APOLLO_EXCEPTION_HANDLER", "SHADOW_SPINNER", "CACHE_CONTROL_STALE_IF_ERROR", "SHOPPING_LOB_HEADER", "APOLLO4_OPERATIONS", "MODERN_CHECKOUT_HEADER", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BexInterceptors {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BexInterceptors[] $VALUES;
    public static final BexInterceptors UIS_PRIME = new BexInterceptors("UIS_PRIME", 0);
    public static final BexInterceptors UIS_PRIME_MERGE = new BexInterceptors("UIS_PRIME_MERGE", 1);
    public static final BexInterceptors NO_OP = new BexInterceptors("NO_OP", 2);
    public static final BexInterceptors GAIA = new BexInterceptors("GAIA", 3);
    public static final BexInterceptors ESS = new BexInterceptors("ESS", 4);
    public static final BexInterceptors GQL_INFO = new BexInterceptors("GQL_INFO", 5);
    public static final BexInterceptors TRAVEL_GRAPH = new BexInterceptors("TRAVEL_GRAPH", 6);
    public static final BexInterceptors SATELLITE = new BexInterceptors("SATELLITE", 7);
    public static final BexInterceptors HMAC = new BexInterceptors("HMAC", 8);
    public static final BexInterceptors FIREBASE_PERF = new BexInterceptors("FIREBASE_PERF", 9);
    public static final BexInterceptors USER_AGENT_ID = new BexInterceptors("USER_AGENT_ID", 10);
    public static final BexInterceptors COOKIE_MONITOR = new BexInterceptors("COOKIE_MONITOR", 11);
    public static final BexInterceptors DUA_ID = new BexInterceptors("DUA_ID", 12);
    public static final BexInterceptors OFFLINE_REQUEST_HEADER = new BexInterceptors("OFFLINE_REQUEST_HEADER", 13);
    public static final BexInterceptors OFFLINE_REQUEST_HEADER_GRAPHQL = new BexInterceptors("OFFLINE_REQUEST_HEADER_GRAPHQL", 14);
    public static final BexInterceptors X_PAGE_ID = new BexInterceptors("X_PAGE_ID", 15);
    public static final BexInterceptors CLIENT_INFO = new BexInterceptors("CLIENT_INFO", 16);
    public static final BexInterceptors NETWORK_CALL_LOGGING = new BexInterceptors("NETWORK_CALL_LOGGING", 17);
    public static final BexInterceptors MERCH = new BexInterceptors("MERCH", 18);
    public static final BexInterceptors AUTO_SIGN_OUT = new BexInterceptors("AUTO_SIGN_OUT", 19);
    public static final BexInterceptors PACKAGE_UIS_PRIME_MERGE = new BexInterceptors("PACKAGE_UIS_PRIME_MERGE", 20);
    public static final BexInterceptors PACKAGES_X_PAGE_ID = new BexInterceptors("PACKAGES_X_PAGE_ID", 21);
    public static final BexInterceptors PACKAGE_NETWORK_CALL_LOGGER = new BexInterceptors("PACKAGE_NETWORK_CALL_LOGGER", 22);
    public static final BexInterceptors EG_SESSIONTOKEN_DECODER = new BexInterceptors("EG_SESSIONTOKEN_DECODER", 23);
    public static final BexInterceptors PERF_TRACKER = new BexInterceptors("PERF_TRACKER", 24);
    public static final BexInterceptors QUANTUM = new BexInterceptors("QUANTUM", 25);
    public static final BexInterceptors DATADOG = new BexInterceptors("DATADOG", 26);
    public static final BexInterceptors CACHE_HEADER = new BexInterceptors("CACHE_HEADER", 27);
    public static final BexInterceptors OKHTTP_EXCEPTION_HANDLER = new BexInterceptors("OKHTTP_EXCEPTION_HANDLER", 28);
    public static final BexInterceptors APOLLO_EXCEPTION_HANDLER = new BexInterceptors("APOLLO_EXCEPTION_HANDLER", 29);
    public static final BexInterceptors SHADOW_SPINNER = new BexInterceptors("SHADOW_SPINNER", 30);
    public static final BexInterceptors CACHE_CONTROL_STALE_IF_ERROR = new BexInterceptors("CACHE_CONTROL_STALE_IF_ERROR", 31);
    public static final BexInterceptors SHOPPING_LOB_HEADER = new BexInterceptors("SHOPPING_LOB_HEADER", 32);
    public static final BexInterceptors APOLLO4_OPERATIONS = new BexInterceptors("APOLLO4_OPERATIONS", 33);
    public static final BexInterceptors MODERN_CHECKOUT_HEADER = new BexInterceptors("MODERN_CHECKOUT_HEADER", 34);

    private static final /* synthetic */ BexInterceptors[] $values() {
        return new BexInterceptors[]{UIS_PRIME, UIS_PRIME_MERGE, NO_OP, GAIA, ESS, GQL_INFO, TRAVEL_GRAPH, SATELLITE, HMAC, FIREBASE_PERF, USER_AGENT_ID, COOKIE_MONITOR, DUA_ID, OFFLINE_REQUEST_HEADER, OFFLINE_REQUEST_HEADER_GRAPHQL, X_PAGE_ID, CLIENT_INFO, NETWORK_CALL_LOGGING, MERCH, AUTO_SIGN_OUT, PACKAGE_UIS_PRIME_MERGE, PACKAGES_X_PAGE_ID, PACKAGE_NETWORK_CALL_LOGGER, EG_SESSIONTOKEN_DECODER, PERF_TRACKER, QUANTUM, DATADOG, CACHE_HEADER, OKHTTP_EXCEPTION_HANDLER, APOLLO_EXCEPTION_HANDLER, SHADOW_SPINNER, CACHE_CONTROL_STALE_IF_ERROR, SHOPPING_LOB_HEADER, APOLLO4_OPERATIONS, MODERN_CHECKOUT_HEADER};
    }

    static {
        BexInterceptors[] bexInterceptorsArr$values = $values();
        $VALUES = bexInterceptorsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bexInterceptorsArr$values);
    }

    private BexInterceptors(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BexInterceptors> getEntries() {
        return $ENTRIES;
    }

    public static BexInterceptors valueOf(String str) {
        return (BexInterceptors) Enum.valueOf(BexInterceptors.class, str);
    }

    public static BexInterceptors[] values() {
        return (BexInterceptors[]) $VALUES.clone();
    }
}
