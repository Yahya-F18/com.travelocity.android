package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.http.HttpConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumTrackable.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u000fJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0018\u00010\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0001\u0012¨\u0006\u0013"}, m122960d2 = {"Ltj0/x;", "", "Ltj0/k;", "validate", "()Ltj0/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "viewId", "", "Ltj0/x$a;", "getAttributes", "()Ljava/util/Map;", C20314k.a.f69536h, "", "b", "()J", "timestamp", "Ltj0/o;", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.x */
/* loaded from: classes17.dex */
public interface InterfaceC72669x {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RumTrackable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Ltj0/x$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj0.x$a */
    public static final class a {

        /* renamed from: d */
        public static final a f293464d = new a("GENERIC_ATTRIBUTES", 0);

        /* renamed from: e */
        public static final a f293465e = new a("FIREBASE_ATTRIBUTES", 1);

        /* renamed from: f */
        public static final a f293466f = new a("UIS_PRIME_ATTRIBUTES", 2);

        /* renamed from: g */
        public static final a f293467g = new a("DATADOG_ATTRIBUTES", 3);

        /* renamed from: h */
        public static final /* synthetic */ a[] f293468h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f293469i;

        static {
            a[] aVarArrM228916a = m228916a();
            f293468h = aVarArrM228916a;
            f293469i = EnumEntriesKt.m123683a(aVarArrM228916a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m228916a() {
            return new a[]{f293464d, f293465e, f293466f, f293467g};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f293468h.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RumTrackable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ltj0/x$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj0.x$b */
    public static final class b {

        /* renamed from: d */
        public static final b f293470d = new b("POST", 0);

        /* renamed from: e */
        public static final b f293471e = new b("GET", 1);

        /* renamed from: f */
        public static final b f293472f = new b("HEAD", 2);

        /* renamed from: g */
        public static final b f293473g = new b("PUT", 3);

        /* renamed from: h */
        public static final b f293474h = new b(HttpConstants.Methods.DELETE, 4);

        /* renamed from: i */
        public static final b f293475i = new b("PATCH", 5);

        /* renamed from: j */
        public static final b f293476j = new b("TRACE", 6);

        /* renamed from: k */
        public static final b f293477k = new b("OPTIONS", 7);

        /* renamed from: l */
        public static final b f293478l = new b("CONNECT", 8);

        /* renamed from: m */
        public static final /* synthetic */ b[] f293479m;

        /* renamed from: n */
        public static final /* synthetic */ EnumEntries f293480n;

        static {
            b[] bVarArrM228917a = m228917a();
            f293479m = bVarArrM228917a;
            f293480n = EnumEntriesKt.m123683a(bVarArrM228917a);
        }

        public b(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ b[] m228917a() {
            return new b[]{f293470d, f293471e, f293472f, f293473g, f293474h, f293475i, f293476j, f293477k, f293478l};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f293479m.clone();
        }
    }

    @NotNull
    /* renamed from: a */
    String mo228876a();

    /* renamed from: b */
    long mo228900b();

    Map<a, Map<String, Object>> getAttributes();

    @NotNull
    C72655k validate();
}
