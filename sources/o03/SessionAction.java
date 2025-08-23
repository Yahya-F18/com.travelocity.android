package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001eB'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lo03/x8;", "Lma/m0;", "", "Lo03/x8$b;", "session", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lo03/x8$a;", "analytics", "<init>", "(Ljava/util/List;Ljava/lang/String;Lo03/x8$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lo03/x8$a;", "b", "()Lo03/x8$a;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.x8, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class SessionAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Session> session;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* compiled from: SessionAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/x8$a;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.x8$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: SessionAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJb\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b!\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010 ¨\u0006$"}, m122960d2 = {"Lo03/x8$b;", "", "", "name", "value", "domain", "expires", "", "httpOnly", "maxAge", "path", "secure", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)Lo03/x8$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Z", "()Z", PhoneLaunchActivity.TAG, "h", "i", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.x8$b, reason: from toString */
    public static final /* data */ class Session {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String domain;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String expires;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean httpOnly;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String maxAge;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String path;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean secure;

        public Session(@NotNull String name, @NotNull String value, @NotNull String domain, String str, boolean z14, @NotNull String maxAge, @NotNull String path, boolean z15) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(maxAge, "maxAge");
            Intrinsics.checkNotNullParameter(path, "path");
            this.name = name;
            this.value = value;
            this.domain = domain;
            this.expires = str;
            this.httpOnly = z14;
            this.maxAge = maxAge;
            this.path = path;
            this.secure = z15;
        }

        /* renamed from: b */
        public static /* synthetic */ Session m177090b(Session session, String str, String str2, String str3, String str4, boolean z14, String str5, String str6, boolean z15, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = session.name;
            }
            if ((i14 & 2) != 0) {
                str2 = session.value;
            }
            if ((i14 & 4) != 0) {
                str3 = session.domain;
            }
            if ((i14 & 8) != 0) {
                str4 = session.expires;
            }
            if ((i14 & 16) != 0) {
                z14 = session.httpOnly;
            }
            if ((i14 & 32) != 0) {
                str5 = session.maxAge;
            }
            if ((i14 & 64) != 0) {
                str6 = session.path;
            }
            if ((i14 & 128) != 0) {
                z15 = session.secure;
            }
            String str7 = str6;
            boolean z16 = z15;
            boolean z17 = z14;
            String str8 = str5;
            return session.m177091a(str, str2, str3, str4, z17, str8, str7, z16);
        }

        @NotNull
        /* renamed from: a */
        public final Session m177091a(@NotNull String name, @NotNull String value, @NotNull String domain, String expires, boolean httpOnly, @NotNull String maxAge, @NotNull String path, boolean secure) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(maxAge, "maxAge");
            Intrinsics.checkNotNullParameter(path, "path");
            return new Session(name, value, domain, expires, httpOnly, maxAge, path, secure);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* renamed from: d, reason: from getter */
        public final String getExpires() {
            return this.expires;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getHttpOnly() {
            return this.httpOnly;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Session)) {
                return false;
            }
            Session session = (Session) other;
            return Intrinsics.m123810e(this.name, session.name) && Intrinsics.m123810e(this.value, session.value) && Intrinsics.m123810e(this.domain, session.domain) && Intrinsics.m123810e(this.expires, session.expires) && this.httpOnly == session.httpOnly && Intrinsics.m123810e(this.maxAge, session.maxAge) && Intrinsics.m123810e(this.path, session.path) && this.secure == session.secure;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getMaxAge() {
            return this.maxAge;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public int hashCode() {
            int iHashCode = ((((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + this.domain.hashCode()) * 31;
            String str = this.expires;
            return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.httpOnly)) * 31) + this.maxAge.hashCode()) * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.secure);
        }

        /* renamed from: i, reason: from getter */
        public final boolean getSecure() {
            return this.secure;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return "Session(name=" + this.name + ", value=" + this.value + ", domain=" + this.domain + ", expires=" + this.expires + ", httpOnly=" + this.httpOnly + ", maxAge=" + this.maxAge + ", path=" + this.path + ", secure=" + this.secure + ")";
        }
    }

    public SessionAction(@NotNull List<Session> session, String str, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.session = session;
        this.accessibility = str;
        this.analytics = analytics;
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

    @NotNull
    /* renamed from: c */
    public final List<Session> m177087c() {
        return this.session;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionAction)) {
            return false;
        }
        SessionAction sessionAction = (SessionAction) other;
        return Intrinsics.m123810e(this.session, sessionAction.session) && Intrinsics.m123810e(this.accessibility, sessionAction.accessibility) && Intrinsics.m123810e(this.analytics, sessionAction.analytics);
    }

    public int hashCode() {
        int iHashCode = this.session.hashCode() * 31;
        String str = this.accessibility;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionAction(session=" + this.session + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
    }
}
