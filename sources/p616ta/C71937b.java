package p616ta;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheHeaders.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000f\u000bB\u001d\b\u0000\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lta/b;", "", "", "", "headerMap", "<init>", "(Ljava/util/Map;)V", "Lta/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lta/b$a;", "header", "b", "(Ljava/lang/String;)Ljava/lang/String;", "headerName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "cacheHeaders", "d", "(Lta/b;)Lta/b;", "Ljava/util/Map;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta.b */
/* loaded from: classes12.dex */
public final class C71937b {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final C71937b f288435c = new C71937b(C41077t.m123590j());

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> headerMap;

    /* compiled from: CacheHeaders.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lta/b$a;", "", "<init>", "()V", "", "headerName", "headerValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lta/b$a;", "", "headerMap", "b", "(Ljava/util/Map;)Lta/b$a;", "Lta/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lta/b;", "", "Ljava/util/Map;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta.b$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, String> headerMap = new LinkedHashMap();

        @NotNull
        /* renamed from: a */
        public final a m224526a(@NotNull String headerName, @NotNull String headerValue) {
            Intrinsics.checkNotNullParameter(headerName, "headerName");
            Intrinsics.checkNotNullParameter(headerValue, "headerValue");
            this.headerMap.put(headerName, headerValue);
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m224527b(@NotNull Map<String, String> headerMap) {
            Intrinsics.checkNotNullParameter(headerMap, "headerMap");
            this.headerMap.putAll(headerMap);
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final C71937b m224528c() {
            return new C71937b(this.headerMap);
        }
    }

    /* compiled from: CacheHeaders.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lta/b$b;", "", "<init>", "()V", "Lta/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lta/b$a;", "Lta/b;", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "Lta/b;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m224529a() {
            return new a();
        }

        public Companion() {
        }
    }

    public C71937b(@NotNull Map<String, String> headerMap) {
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        this.headerMap = headerMap;
    }

    /* renamed from: a */
    public final boolean m224522a(@NotNull String headerName) {
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        return this.headerMap.containsKey(headerName);
    }

    /* renamed from: b */
    public final String m224523b(@NotNull String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return this.headerMap.get(header);
    }

    @NotNull
    /* renamed from: c */
    public final a m224524c() {
        return INSTANCE.m224529a().m224527b(this.headerMap);
    }

    @NotNull
    /* renamed from: d */
    public final C71937b m224525d(@NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        return m224524c().m224527b(cacheHeaders.headerMap).m224528c();
    }
}
