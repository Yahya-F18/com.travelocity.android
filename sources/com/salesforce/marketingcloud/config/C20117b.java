package com.salesforce.marketingcloud.config;

import android.net.Uri;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.config.b */
/* loaded from: classes11.dex */
public final class C20117b {

    /* renamed from: d */
    @NotNull
    public static final a f68569d = new a(null);

    /* renamed from: a */
    @NotNull
    private final String f68570a;

    /* renamed from: b */
    private final String f68571b;

    /* renamed from: c */
    private final Integer f68572c;

    /* renamed from: com.salesforce.marketingcloud.config.b$a */
    public static final class a {
        private a() {
        }

        @JvmOverloads
        @NotNull
        /* renamed from: a */
        public final C20117b m57823a(@NotNull String endpointIn) {
            Intrinsics.checkNotNullParameter(endpointIn, "endpointIn");
            return m57822a(this, endpointIn, null, null, 6, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmOverloads
        @NotNull
        /* renamed from: a */
        public final C20117b m57824a(@NotNull String endpointIn, String str) {
            Intrinsics.checkNotNullParameter(endpointIn, "endpointIn");
            return m57822a(this, endpointIn, str, null, 4, null);
        }

        @JvmOverloads
        @NotNull
        /* renamed from: a */
        public final C20117b m57825a(@NotNull String endpointIn, String str, Integer num) {
            String string;
            Intrinsics.checkNotNullParameter(endpointIn, "endpointIn");
            String string2 = StringsKt.m130352t1(endpointIn).toString();
            if (string2.length() == 0 || !ArraysKt___ArraysKt.m123221O(b.values(), b.valueOf(string2))) {
                throw new IllegalArgumentException("Invalid 'endpoint' for endpoint config.");
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (str == null || (string = StringsKt.m130352t1(str).toString()) == null) {
                string = null;
            } else if (string.length() == 0 || !C41405k.m130413P(string, AgentHeaderCreator.AGENT_DIVIDER, false, 2, null) || !Intrinsics.m123810e(string, Uri.parse(string).getPath())) {
                throw new IllegalArgumentException("Invalid 'path' for " + string2 + " endpoint config.");
            }
            if (num != null && !new IntRange(10, Integer.MAX_VALUE).m123936u(num.intValue())) {
                throw new IllegalArgumentException("Invalid 'maxBatchSize' for " + string2 + " endpoint config.");
            }
            if (string != null || num != null) {
                return new C20117b(string2, string, num, defaultConstructorMarker);
            }
            throw new IllegalArgumentException("Empty endpoint config for " + string2 + " is pointless.");
        }

        /* renamed from: a */
        public static /* synthetic */ C20117b m57822a(a aVar, String str, String str2, Integer num, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 4) != 0) {
                num = null;
            }
            return aVar.m57825a(str, str2, num);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.salesforce.marketingcloud.config.b$b */
    public static final class b {

        /* renamed from: a */
        public static final b f68573a = new b("EVENTS", 0);

        /* renamed from: b */
        private static final /* synthetic */ b[] f68574b;

        /* renamed from: c */
        private static final /* synthetic */ EnumEntries f68575c;

        static {
            b[] bVarArrM57826a = m57826a();
            f68574b = bVarArrM57826a;
            f68575c = EnumEntriesKt.m123683a(bVarArrM57826a);
        }

        private b(String str, int i14) {
        }

        /* renamed from: a */
        private static final /* synthetic */ b[] m57826a() {
            return new b[]{f68573a};
        }

        @NotNull
        /* renamed from: b */
        public static EnumEntries<b> m57827b() {
            return f68575c;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f68574b.clone();
        }
    }

    private C20117b(String str, String str2, Integer num) {
        this.f68570a = str;
        this.f68571b = str2;
        this.f68572c = num;
    }

    @NotNull
    /* renamed from: a */
    public final String m57816a() {
        return this.f68570a;
    }

    /* renamed from: b */
    public final String m57817b() {
        return this.f68571b;
    }

    /* renamed from: c */
    public final Integer m57818c() {
        return this.f68572c;
    }

    @NotNull
    /* renamed from: d */
    public final String m57819d() {
        return this.f68570a;
    }

    /* renamed from: e */
    public final Integer m57820e() {
        return this.f68572c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20117b)) {
            return false;
        }
        C20117b c20117b = (C20117b) obj;
        return Intrinsics.m123810e(this.f68570a, c20117b.f68570a) && Intrinsics.m123810e(this.f68571b, c20117b.f68571b) && Intrinsics.m123810e(this.f68572c, c20117b.f68572c);
    }

    /* renamed from: f */
    public final String m57821f() {
        return this.f68571b;
    }

    public int hashCode() {
        int iHashCode = this.f68570a.hashCode() * 31;
        String str = this.f68571b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f68572c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EndpointConfig(endpoint=" + this.f68570a + ", path=" + this.f68571b + ", maxBatchSize=" + this.f68572c + ")";
    }

    public /* synthetic */ C20117b(String str, String str2, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : num);
    }

    @NotNull
    /* renamed from: a */
    public final C20117b m57815a(@NotNull String endpoint, String str, Integer num) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return new C20117b(endpoint, str, num);
    }

    public /* synthetic */ C20117b(String str, String str2, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num);
    }

    /* renamed from: a */
    public static /* synthetic */ C20117b m57814a(C20117b c20117b, String str, String str2, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = c20117b.f68570a;
        }
        if ((i14 & 2) != 0) {
            str2 = c20117b.f68571b;
        }
        if ((i14 & 4) != 0) {
            num = c20117b.f68572c;
        }
        return c20117b.m57815a(str, str2, num);
    }
}
