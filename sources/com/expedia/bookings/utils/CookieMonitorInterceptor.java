package com.expedia.bookings.utils;

import com.expedia.bookings.Apollo4MigrationInterceptorHelperKt;
import com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.utils.SessionCookieController;
import com.expedia.cars.utils.Extensions;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import vt3.AbstractC78335e;

/* compiled from: CookieMonitorInterceptor.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0005DEFGHB-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0016H\u0002¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0016H\u0002¢\u0006\u0004\b%\u0010$J#\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0016H\u0002¢\u0006\u0004\b&\u0010$J#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0016H\u0002¢\u0006\u0004\b'\u0010$J#\u0010(\u001a\b\u0012\u0004\u0012\u00020!0\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0016H\u0002¢\u0006\u0004\b(\u0010$J?\u00100\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020\u0019*\u00020!H\u0002¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u00020\u0019*\u00020!H\u0002¢\u0006\u0004\b4\u00103J\u0013\u00105\u001a\u00020\u0019*\u00020!H\u0002¢\u0006\u0004\b5\u00103J\u0019\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieMonitorInterceptor;", "Lokhttp3/Interceptor;", "Lvt3/e;", "Lcom/expedia/bookings/utils/AppEvent;", "loggerSubject", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/utils/CookieParser;", "cookieParser", "Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;", "sessionCookieController", "<init>", "(Lvt3/e;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/utils/CookieParser;Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;)V", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "", "logTokenEncodingEvent", "(Lokhttp3/Request;Lokhttp3/Response;)V", "logMultipleTokens", "(Lokhttp3/Request;)V", "", "", "sessionTokenKeyValueList", "", "areMultipleTokensPresent", "(Ljava/util/List;)Z", "extractSessionTokenFromResponse", "(Lokhttp3/Response;)Ljava/lang/String;", "extractSessionCookieFromResponse", "extractSessionTokenFromRequest", "(Lokhttp3/Request;)Ljava/lang/String;", "Lokhttp3/Cookie;", "cookies", "getEmptyCookies", "(Ljava/util/List;)Ljava/util/List;", "getExpiredCookies", "getDuplicateCookies", "getValidCookies", "getDedupedCookiesKeepingMostRecent", "Lokhttp3/HttpUrl;", "url", "Lcom/expedia/bookings/utils/CookieMonitorInterceptor$Reason;", "reason", "", "status", ReqResponseLog.KEY_TRACE_ID, "log", "(Ljava/util/List;Lokhttp3/HttpUrl;Lcom/expedia/bookings/utils/CookieMonitorInterceptor$Reason;ILjava/lang/String;)V", "isExpired", "(Lokhttp3/Cookie;)Z", "isExpiredPersistentEGSessionToken", "isEmpty", "token", "Lcom/expedia/bookings/utils/CookieMonitorInterceptor$EgSessionCookieAttributes;", "getEncodingAttribute", "(Ljava/lang/String;)Lcom/expedia/bookings/utils/CookieMonitorInterceptor$EgSessionCookieAttributes;", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lvt3/e;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/utils/CookieParser;", "Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;", "authCookieNames", "Ljava/util/List;", PerformanceTrackerApolloInterceptor.REASON, "EgSessionCookieAttributes", "EGSessionTokenChangedEvent", "EGSessionTokenEncodingEvent", "MultipleEGSessionTokenEvent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CookieMonitorInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final List<String> authCookieNames;

    @NotNull
    private final CookieParser cookieParser;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final AbstractC78335e<AppEvent> loggerSubject;

    @NotNull
    private final SessionCookieController sessionCookieController;

    /* compiled from: CookieMonitorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieMonitorInterceptor$EGSessionTokenChangedEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "name", "", "getName", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EGSessionTokenChangedEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return "EG_SESSIONTOKEN_CHANGED";
        }
    }

    /* compiled from: CookieMonitorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieMonitorInterceptor$EGSessionTokenEncodingEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "name", "", "getName", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EGSessionTokenEncodingEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return "EG_SESSIONTOKEN_ENCODING";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CookieMonitorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieMonitorInterceptor$EgSessionCookieAttributes;", "", "<init>", "(Ljava/lang/String;I)V", "ENCODED", "DECODED", "UNKNOWN", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EgSessionCookieAttributes {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EgSessionCookieAttributes[] $VALUES;
        public static final EgSessionCookieAttributes ENCODED = new EgSessionCookieAttributes("ENCODED", 0);
        public static final EgSessionCookieAttributes DECODED = new EgSessionCookieAttributes("DECODED", 1);
        public static final EgSessionCookieAttributes UNKNOWN = new EgSessionCookieAttributes("UNKNOWN", 2);

        private static final /* synthetic */ EgSessionCookieAttributes[] $values() {
            return new EgSessionCookieAttributes[]{ENCODED, DECODED, UNKNOWN};
        }

        static {
            EgSessionCookieAttributes[] egSessionCookieAttributesArr$values = $values();
            $VALUES = egSessionCookieAttributesArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(egSessionCookieAttributesArr$values);
        }

        private EgSessionCookieAttributes(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<EgSessionCookieAttributes> getEntries() {
            return $ENTRIES;
        }

        public static EgSessionCookieAttributes valueOf(String str) {
            return (EgSessionCookieAttributes) Enum.valueOf(EgSessionCookieAttributes.class, str);
        }

        public static EgSessionCookieAttributes[] values() {
            return (EgSessionCookieAttributes[]) $VALUES.clone();
        }
    }

    /* compiled from: CookieMonitorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieMonitorInterceptor$MultipleEGSessionTokenEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "name", "", "getName", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MultipleEGSessionTokenEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return "MULTIPLE_EG_SESSIONTOKEN";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CookieMonitorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieMonitorInterceptor$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "EXPIRED", "DUPLICATE", "EMPTY", "VALID", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Reason {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Reason[] $VALUES;
        public static final Reason EXPIRED = new Reason("EXPIRED", 0);
        public static final Reason DUPLICATE = new Reason("DUPLICATE", 1);
        public static final Reason EMPTY = new Reason("EMPTY", 2);
        public static final Reason VALID = new Reason("VALID", 3);

        private static final /* synthetic */ Reason[] $values() {
            return new Reason[]{EXPIRED, DUPLICATE, EMPTY, VALID};
        }

        static {
            Reason[] reasonArr$values = $values();
            $VALUES = reasonArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(reasonArr$values);
        }

        private Reason(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }
    }

    public CookieMonitorInterceptor(@NotNull AbstractC78335e<AppEvent> loggerSubject, @NotNull DateTimeSource dateTimeSource, @NotNull CookieParser cookieParser, @NotNull SessionCookieController sessionCookieController) {
        Intrinsics.checkNotNullParameter(loggerSubject, "loggerSubject");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(cookieParser, "cookieParser");
        Intrinsics.checkNotNullParameter(sessionCookieController, "sessionCookieController");
        this.loggerSubject = loggerSubject;
        this.dateTimeSource = dateTimeSource;
        this.cookieParser = cookieParser;
        this.sessionCookieController = sessionCookieController;
        this.authCookieNames = C41063f.m123530q(RewardsTrackingProviderFactoryKt.USER, "minfo", "accttype", "EG_SESSIONTOKEN");
    }

    private final boolean areMultipleTokensPresent(List<String> sessionTokenKeyValueList) {
        return (sessionTokenKeyValueList != null ? sessionTokenKeyValueList.size() : 0) > 1;
    }

    private final String extractSessionCookieFromResponse(Response response) {
        Object next;
        Headers headers = response.headers();
        ArrayList arrayList = new ArrayList();
        for (Pair<? extends String, ? extends String> pair : headers) {
            if (C41405k.m130398A(pair.m122970e(), "set-cookie", true)) {
                arrayList.add(pair);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.m130301U((CharSequence) ((Pair) next).m122971f(), "EG_SESSIONTOKEN", false, 2, null)) {
                break;
            }
        }
        Pair pair2 = (Pair) next;
        if (pair2 != null) {
            return (String) pair2.m122971f();
        }
        return null;
    }

    private final String extractSessionTokenFromRequest(Request request) {
        Pair<? extends String, ? extends String> next;
        String strM122971f;
        List listSplit$default;
        Object next2;
        List listSplit$default2;
        Iterator<Pair<? extends String, ? extends String>> it = request.headers().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A(next.m122970e(), "cookie", true)) {
                break;
            }
        }
        Pair<? extends String, ? extends String> pair = next;
        if (pair != null && (strM122971f = pair.m122971f()) != null && (listSplit$default = StringsKt.split$default(strM122971f, new String[]{";"}, false, 0, 6, null)) != null) {
            Iterator it4 = listSplit$default.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (StringsKt.m130301U((String) next2, "EG_SESSIONTOKEN", false, 2, null)) {
                    break;
                }
            }
            String str = (String) next2;
            if (str != null && (listSplit$default2 = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, null)) != null) {
                return (String) CollectionsKt.m123365x0(listSplit$default2, 1);
            }
        }
        return null;
    }

    private final String extractSessionTokenFromResponse(Response response) {
        Object next;
        String str;
        List listSplit$default;
        String str2;
        List listSplit$default2;
        Headers headers = response.headers();
        ArrayList arrayList = new ArrayList();
        for (Pair<? extends String, ? extends String> pair : headers) {
            if (C41405k.m130398A(pair.m122970e(), "set-cookie", true)) {
                arrayList.add(pair);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.m130301U((CharSequence) ((Pair) next).m122971f(), "EG_SESSIONTOKEN", false, 2, null)) {
                break;
            }
        }
        Pair pair2 = (Pair) next;
        if (pair2 == null || (str = (String) pair2.m122971f()) == null || (listSplit$default = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, null)) == null || (str2 = (String) CollectionsKt.m123365x0(listSplit$default, 1)) == null || (listSplit$default2 = StringsKt.split$default(str2, new String[]{";"}, false, 0, 6, null)) == null) {
            return null;
        }
        return (String) CollectionsKt.firstOrNull(listSplit$default2);
    }

    private final List<Cookie> getDedupedCookiesKeepingMostRecent(List<Cookie> cookies) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Cookie cookie : cookies) {
            linkedHashMap.put(cookie.name(), cookie);
        }
        return CollectionsKt.m123352q1(linkedHashMap.values());
    }

    private final List<String> getDuplicateCookies(List<Cookie> cookies) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : cookies) {
            String strName = ((Cookie) obj).name();
            Object arrayList = linkedHashMap.get(strName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strName, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        List listM123538A = C41064g.m123538A(linkedHashMap2.values());
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM123538A) {
            if (hashSet.add(((Cookie) obj2).name())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Cookie) it.next()).name());
        }
        return arrayList3;
    }

    private final List<String> getEmptyCookies(List<Cookie> cookies) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : cookies) {
            if (isEmpty((Cookie) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Cookie) it.next()).name());
        }
        return arrayList2;
    }

    private final EgSessionCookieAttributes getEncodingAttribute(String token) {
        if (token == null || token.length() == 0) {
            return EgSessionCookieAttributes.UNKNOWN;
        }
        try {
            return !Intrinsics.m123810e(URLDecoder.decode(token, "UTF-8"), token) ? EgSessionCookieAttributes.ENCODED : EgSessionCookieAttributes.DECODED;
        } catch (Exception unused) {
            return EgSessionCookieAttributes.UNKNOWN;
        }
    }

    private final List<String> getExpiredCookies(List<Cookie> cookies) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : cookies) {
            if (isExpired((Cookie) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Cookie) it.next()).name());
        }
        return arrayList2;
    }

    private final List<String> getValidCookies(List<Cookie> cookies) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : cookies) {
            Cookie cookie = (Cookie) obj;
            if (!isExpired(cookie) && !isEmpty(cookie)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Cookie) it.next()).name());
        }
        return arrayList2;
    }

    private final boolean isEmpty(Cookie cookie) {
        return cookie.value().length() == 0;
    }

    private final boolean isExpired(Cookie cookie) {
        return this.dateTimeSource.isInThePast(new DateTime(cookie.expiresAt())) || isExpiredPersistentEGSessionToken(cookie);
    }

    private final boolean isExpiredPersistentEGSessionToken(Cookie cookie) {
        return Intrinsics.m123810e(cookie.name(), "EG_SESSIONTOKEN") && cookie.expiresAt() == DatesKt.MAX_DATE;
    }

    private final void log(List<String> cookies, HttpUrl url, Reason reason, int status, String traceId) {
        if (cookies.isEmpty()) {
            return;
        }
        Pair pairM122991a = TuplesKt.m122991a("names", CollectionsKt.m123302E0(CollectionsKt.m123328e1(cookies), ", ", null, null, 0, null, null, 62, null));
        String strName = reason.name();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = strName.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Map mapM123595o = C41077t.m123595o(pairM122991a, TuplesKt.m122991a("reason", lowerCase), TuplesKt.m122991a("url", url.getUrl()), TuplesKt.m122991a("httpStatus", String.valueOf(status)));
        if (traceId != null) {
            mapM123595o.put("trace-id", traceId);
        }
        this.loggerSubject.onNext(new AppEvent(new AuthCookieInspectionSystemEvent(), mapM123595o));
    }

    private final void logMultipleTokens(Request request) {
        Pair<? extends String, ? extends String> next;
        String strM122971f;
        List listSplit$default;
        if (this.sessionCookieController.shouldLogDuplicateSessionTokenInRequest()) {
            Iterator<Pair<? extends String, ? extends String>> it = request.headers().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C41405k.m130398A(next.m122970e(), "Cookie", true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair<? extends String, ? extends String> pair = next;
            if (pair == null || (strM122971f = pair.m122971f()) == null || (listSplit$default = StringsKt.split$default(strM122971f, new String[]{";"}, false, 0, 6, null)) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (StringsKt.m130301U((String) obj, "EG_SESSIONTOKEN", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            if (!areMultipleTokensPresent(arrayList)) {
                arrayList = null;
            }
            if (arrayList != null) {
                Pair pairM122991a = TuplesKt.m122991a("url", request.url().getUrl());
                Pair pairM122991a2 = TuplesKt.m122991a("size", String.valueOf(arrayList.size()));
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    String str = (String) CollectionsKt.m123365x0(StringsKt.split$default((String) it4.next(), new String[]{"="}, false, 0, 6, null), 1);
                    arrayList2.add(str != null ? C41407m.m130429H1(str, 10) : null);
                }
                this.loggerSubject.onNext(new AppEvent(new MultipleEGSessionTokenEvent(), C41077t.m123595o(pairM122991a, pairM122991a2, TuplesKt.m122991a("sessionToken", CollectionsKt.m123302E0(arrayList2, null, null, null, 0, null, null, 63, null)))));
            }
        }
    }

    private final void logTokenEncodingEvent(Request request, Response response) {
        if (this.sessionCookieController.shouldLogSessionTokenEncoding()) {
            String strExtractSessionTokenFromRequest = extractSessionTokenFromRequest(request);
            String strExtractSessionTokenFromResponse = extractSessionTokenFromResponse(response);
            EgSessionCookieAttributes encodingAttribute = getEncodingAttribute(strExtractSessionTokenFromRequest);
            EgSessionCookieAttributes encodingAttribute2 = getEncodingAttribute(strExtractSessionTokenFromResponse);
            EgSessionCookieAttributes egSessionCookieAttributes = EgSessionCookieAttributes.ENCODED;
            if (encodingAttribute == egSessionCookieAttributes || encodingAttribute2 == egSessionCookieAttributes) {
                String operationNameOrThrow = Apollo4MigrationInterceptorHelperKt.getOperationNameOrThrow(request);
                Pair pairM122991a = TuplesKt.m122991a("url", request.url().getUrl());
                Pair pairM122991a2 = TuplesKt.m122991a(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, operationNameOrThrow);
                String str = response.headers().get(Extensions.KEY_TRACE_ID);
                if (str == null) {
                    str = "";
                }
                this.loggerSubject.onNext(new AppEvent(new EGSessionTokenEncodingEvent(), C41077t.m123595o(pairM122991a, pairM122991a2, TuplesKt.m122991a("trace-id", str), TuplesKt.m122991a("requestToken", encodingAttribute.name()), TuplesKt.m122991a("responseToken", encodingAttribute2.name()))));
            }
        }
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        CookieMonitorInterceptor cookieMonitorInterceptor = this;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strExtractSessionTokenFromRequest = cookieMonitorInterceptor.sessionCookieController.shouldLog() ? cookieMonitorInterceptor.extractSessionTokenFromRequest(request) : null;
        if (cookieMonitorInterceptor.sessionCookieController.shouldLogDuplicateSessionTokenInRequest()) {
            cookieMonitorInterceptor.logMultipleTokens(request);
        }
        Response responseProceed = chain.proceed(request);
        if (cookieMonitorInterceptor.sessionCookieController.shouldLog()) {
            String strExtractSessionTokenFromResponse = cookieMonitorInterceptor.extractSessionTokenFromResponse(responseProceed);
            if (!Intrinsics.m123810e(strExtractSessionTokenFromRequest, strExtractSessionTokenFromResponse) && strExtractSessionTokenFromResponse != null) {
                String operationNameOrThrow = Apollo4MigrationInterceptorHelperKt.getOperationNameOrThrow(request);
                String str = C41407m.m130429H1(strExtractSessionTokenFromResponse, 20) + "****" + C41407m.m130430I1(strExtractSessionTokenFromResponse, 20);
                Pair pairM122991a = TuplesKt.m122991a("url", httpUrlUrl.getUrl());
                Pair pairM122991a2 = TuplesKt.m122991a("requestToken", (strExtractSessionTokenFromRequest != null ? C41407m.m130429H1(strExtractSessionTokenFromRequest, 20) : null) + "****" + (strExtractSessionTokenFromRequest != null ? C41407m.m130430I1(strExtractSessionTokenFromRequest, 20) : null));
                Pair pairM122991a3 = TuplesKt.m122991a("responseToken", str);
                Pair pairM122991a4 = TuplesKt.m122991a(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, operationNameOrThrow);
                Pair pairM122991a5 = TuplesKt.m122991a("requestTime", String.valueOf(jCurrentTimeMillis));
                Pair pairM122991a6 = TuplesKt.m122991a("responseTime", String.valueOf(System.currentTimeMillis()));
                String strExtractSessionCookieFromResponse = cookieMonitorInterceptor.extractSessionCookieFromResponse(responseProceed);
                String strM130407J = strExtractSessionCookieFromResponse != null ? C41405k.m130407J(strExtractSessionCookieFromResponse, strExtractSessionTokenFromResponse, str, false, 4, null) : null;
                if (strM130407J == null) {
                    strM130407J = "";
                }
                cookieMonitorInterceptor.loggerSubject.onNext(new AppEvent(new EGSessionTokenChangedEvent(), C41077t.m123595o(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, TuplesKt.m122991a("cookie", strM130407J))));
            }
        }
        if (StringsKt.m130301U(httpUrlUrl.encodedPath(), RewardsTrackingProviderFactoryKt.USER, false, 2, null) && !responseProceed.headers("Set-Cookie").isEmpty()) {
            List<Cookie> all = cookieMonitorInterceptor.cookieParser.parseAll(httpUrlUrl, responseProceed.headers());
            String str2 = responseProceed.headers().get(Extensions.KEY_TRACE_ID);
            ArrayList arrayList = new ArrayList();
            for (Object obj : all) {
                if (cookieMonitorInterceptor.authCookieNames.contains(((Cookie) obj).name())) {
                    arrayList.add(obj);
                }
            }
            List<String> duplicateCookies = cookieMonitorInterceptor.getDuplicateCookies(arrayList);
            List<Cookie> dedupedCookiesKeepingMostRecent = cookieMonitorInterceptor.getDedupedCookiesKeepingMostRecent(arrayList);
            List<String> expiredCookies = cookieMonitorInterceptor.getExpiredCookies(dedupedCookiesKeepingMostRecent);
            List<String> emptyCookies = cookieMonitorInterceptor.getEmptyCookies(dedupedCookiesKeepingMostRecent);
            List<String> validCookies = cookieMonitorInterceptor.getValidCookies(dedupedCookiesKeepingMostRecent);
            int iCode = responseProceed.code();
            cookieMonitorInterceptor.log(duplicateCookies, httpUrlUrl, Reason.DUPLICATE, iCode, str2);
            cookieMonitorInterceptor = this;
            cookieMonitorInterceptor.log(expiredCookies, httpUrlUrl, Reason.EXPIRED, iCode, str2);
            cookieMonitorInterceptor.log(emptyCookies, httpUrlUrl, Reason.EMPTY, iCode, str2);
            cookieMonitorInterceptor.log(validCookies, httpUrlUrl, Reason.VALID, iCode, str2);
        }
        cookieMonitorInterceptor.logTokenEncodingEvent(request, responseProceed);
        return responseProceed;
    }
}
