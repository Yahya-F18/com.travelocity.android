package com.salesforce.marketingcloud.alarms;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import com.salesforce.marketingcloud.storage.C20335h;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.alarms.a */
/* loaded from: classes11.dex */
public abstract class AbstractC20062a {

    /* renamed from: a */
    @NonNull
    private final String f68187a;

    /* renamed from: b */
    private final long f68188b;

    /* renamed from: c */
    private final double f68189c;

    /* renamed from: d */
    private final long f68190d;

    /* renamed from: e */
    @NonNull
    private final String f68191e;

    /* renamed from: f */
    private final int f68192f;

    /* renamed from: g */
    private final boolean f68193g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.salesforce.marketingcloud.alarms.a$a */
    public static abstract class a {

        /* renamed from: b */
        public static final a f68194b;

        /* renamed from: c */
        public static final a f68195c;

        /* renamed from: d */
        public static final a f68196d;

        /* renamed from: e */
        public static final a f68197e;

        /* renamed from: f */
        public static final a f68198f;

        /* renamed from: g */
        public static final a f68199g;

        /* renamed from: h */
        public static final a f68200h;

        /* renamed from: i */
        public static final a f68201i;

        /* renamed from: j */
        public static final a f68202j;

        /* renamed from: k */
        private static final /* synthetic */ a[] f68203k = m57569a();

        /* renamed from: a */
        private final int f68204a;

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$a, reason: collision with other inner class name */
        public enum C89607a extends a {
            private C89607a(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new i(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$b */
        public enum b extends a {
            private b(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new b(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$c */
        public enum c extends a {
            private c(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new f(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$d */
        public enum d extends a {
            private d(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new h(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$e */
        public enum e extends a {
            private e(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new j(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$f */
        public enum f extends a {
            private f(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new g(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$g */
        public enum g extends a {
            private g(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new e(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$h */
        public enum h extends a {
            private h(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new c(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$i */
        public enum i extends a {
            private i(String str, int i14, int i15) {
                super(str, i14, i15);
            }

            @Override // com.salesforce.marketingcloud.alarms.AbstractC20062a.a
            /* renamed from: b */
            public AbstractC20062a mo57571b() {
                return new d(m57572c());
            }
        }

        /* renamed from: com.salesforce.marketingcloud.alarms.a$a$j */
        public static class j {

            /* renamed from: a */
            static final int f68205a = 909115;

            /* renamed from: b */
            static final int f68206b = 909114;

            /* renamed from: c */
            static final int f68207c = 909113;

            /* renamed from: d */
            static final int f68208d = 909112;

            /* renamed from: e */
            static final int f68209e = 909110;

            /* renamed from: f */
            static final int f68210f = 909109;

            /* renamed from: g */
            static final int f68211g = 909108;

            /* renamed from: h */
            static final int f68212h = 909111;

            /* renamed from: i */
            static final int f68213i = 909102;

            /* renamed from: j */
            static final int f68214j = 909101;

            /* renamed from: k */
            static final int f68215k = 909100;
        }

        static {
            f68194b = new C89607a("REGISTRATION", 0, 909100);
            f68195c = new b("ET_ANALYTICS", 1, 909102);
            f68196d = new c("FETCH_REGION_MESSAGES_DAILY", 2, 909111);
            f68197e = new d("FETCH_PUSH_TOKEN", 3, 909108);
            f68198f = new e("UPDATE_INBOX_MESSAGE_STATUS", 4, 909110);
            f68199g = new f("SYNC", 5, 909112);
            f68200h = new g("IAM_IMAGE_BATCH", 6, 909113);
            f68201i = new h("DEVICE_STATS", 7, 909114);
            f68202j = new i("EVENTS", 8, 909115);
        }

        private a(String str, int i14, int i15) {
            this.f68204a = i15;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f68203k.clone();
        }

        @Deprecated
        /* renamed from: a */
        public boolean m57570a(@NonNull C20335h c20335h) {
            return true;
        }

        /* renamed from: b */
        public abstract AbstractC20062a mo57571b();

        /* renamed from: c */
        public int m57572c() {
            return this.f68204a;
        }

        /* renamed from: a */
        private static /* synthetic */ a[] m57569a() {
            return new a[]{f68194b, f68195c, f68196d, f68197e, f68198f, f68199g, f68200h, f68201i, f68202j};
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$b */
    public static final class b extends AbstractC20062a {
        public b(int i14) {
            this(i14, "et_etanalytic_alarm_created_date", "et_etanalytic_next_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, true);
        }

        private b(int i14, String str, String str2, long j14, double d14, long j15, boolean z14) {
            super(i14, str, str2, j14, d14, j15, z14);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$c */
    public static final class c extends AbstractC20062a {
        public c(int i14) {
            super(i14, "et_device_stats_alarm_created_date", "et_device_stats_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$d */
    public static final class d extends AbstractC20062a {
        public d(int i14) {
            super(i14, "et_events_alarm_created_date", "et_events_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$e */
    public static final class e extends AbstractC20062a {
        public e(int i14) {
            super(i14, "et_iam_image_cache_route_alarm_created_date", "et_iam_image_cache_route_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$f */
    public static final class f extends AbstractC20062a {
        public f(int i14) {
            this(i14, "et_fetch_background_beacon_messages_alarm_created_date", "et_fetch_background_beacon_messages_next_alarm_interval", NetworkManager.MAX_SERVER_RETRY, 1.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }

        private f(int i14, String str, String str2, long j14, double d14, long j15, boolean z14) {
            super(i14, str, str2, j14, d14, j15, z14);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$g */
    public static final class g extends AbstractC20062a {
        public g(int i14) {
            super(i14, "et_sync_route_alarm_created_date", "et_sync_route_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$h */
    public static final class h extends AbstractC20062a {
        public h(int i14) {
            this(i14, "et_register_for_remote_notifications_alarm_created_date", "et_register_for_remote_notifications_next_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }

        private h(int i14, String str, String str2, long j14, double d14, long j15, boolean z14) {
            super(i14, str, str2, j14, d14, j15, z14);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$i */
    public static final class i extends AbstractC20062a {
        public i(int i14) {
            this(i14, "et_registration_alarm_created_date", "et_registration_next_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, false);
        }

        private i(int i14, String str, String str2, long j14, double d14, long j15, boolean z14) {
            super(i14, str, str2, j14, d14, j15, z14);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.a$j */
    public static final class j extends AbstractC20062a {
        public j(int i14) {
            this(i14, "et_update_inbox_message_status_alarm_created_date", "et_update_inbox_message_status_next_alarm_interval", 60000L, 2.0d, NetworkManager.MAX_SERVER_RETRY, true);
        }

        private j(int i14, String str, String str2, long j14, double d14, long j15, boolean z14) {
            super(i14, str, str2, j14, d14, j15, z14);
        }
    }

    public AbstractC20062a(int i14, @NonNull String str, @NonNull String str2, long j14, double d14, long j15, boolean z14) {
        this.f68192f = i14;
        this.f68191e = str;
        this.f68187a = str2;
        this.f68188b = j14;
        this.f68189c = d14;
        this.f68190d = j15;
        this.f68193g = z14;
    }

    @NonNull
    /* renamed from: a */
    public final String m57562a() {
        return this.f68191e;
    }

    /* renamed from: b */
    public final int m57563b() {
        return this.f68192f;
    }

    @NonNull
    /* renamed from: c */
    public final String m57564c() {
        return this.f68187a;
    }

    /* renamed from: d */
    public final long m57565d() {
        return this.f68188b;
    }

    /* renamed from: e */
    public final double m57566e() {
        return this.f68189c;
    }

    /* renamed from: f */
    public final long m57567f() {
        return this.f68190d;
    }

    /* renamed from: g */
    public final boolean m57568g() {
        return this.f68193g;
    }
}
