package p616ta;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheKey.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\u0004\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, m122960d2 = {"Lta/c;", "", "", Element.JSON_PROPERTY_KEY, "<init>", "(Ljava/lang/String;)V", "typename", "", "values", "(Ljava/lang/String;Ljava/util/List;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta.c, reason: from toString */
/* loaded from: classes12.dex */
public final class CacheKey {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final Regex f288439c = new Regex("ApolloCacheReference\\{(.*)\\}");

    /* renamed from: d */
    @NotNull
    public static final CacheKey f288440d = new CacheKey("QUERY_ROOT");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* compiled from: CacheKey.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lta/c$a;", "", "<init>", "()V", "", "serializedCacheKey", "Lta/c;", "b", "(Ljava/lang/String;)Lta/c;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lta/c;", "SERIALIZATION_TEMPLATE", "Ljava/lang/String;", "ROOT_CACHE_KEY", "Lta/c;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final boolean m224534a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return CacheKey.f288439c.m130253h(value);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final CacheKey m224535b(@NotNull String serializedCacheKey) {
            Intrinsics.checkNotNullParameter(serializedCacheKey, "serializedCacheKey");
            MatchResult matchResultM130252g = CacheKey.f288439c.m130252g(serializedCacheKey);
            List<String> listMo130233c = matchResultM130252g != null ? matchResultM130252g.mo130233c() : null;
            if (listMo130233c != null && listMo130233c.size() > 1) {
                return new CacheKey(listMo130233c.get(1));
            }
            throw new IllegalArgumentException(("Not a cache reference: " + serializedCacheKey + " Must be of the form: ApolloCacheReference{%s}").toString());
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final CacheKey m224536c() {
            return CacheKey.f288440d;
        }

        public Companion() {
        }
    }

    public CacheKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: d */
    public final String m224533d() {
        return "ApolloCacheReference{" + this.key + '}';
    }

    public boolean equals(Object other) {
        String str = this.key;
        CacheKey cacheKey = other instanceof CacheKey ? (CacheKey) other : null;
        return Intrinsics.m123810e(str, cacheKey != null ? cacheKey.key : null);
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    @NotNull
    public String toString() {
        return "CacheKey(" + this.key + ')';
    }

    public CacheKey(@NotNull String typename, @NotNull List<String> values) {
        Intrinsics.checkNotNullParameter(typename, "typename");
        Intrinsics.checkNotNullParameter(values, "values");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(typename);
        sb4.append(":");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            sb4.append((String) it.next());
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this(string);
    }
}
