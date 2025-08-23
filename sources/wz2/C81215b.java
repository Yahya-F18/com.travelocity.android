package wz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p616ta.AbstractC71950o;
import p616ta.C71937b;
import p616ta.C71954s;
import p698wa.C79036b;

/* compiled from: SkippableSqlNormalizedCache.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00180\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lwz2/b;", "Lta/o;", "Lwa/b;", "sqlNormalizedCache", "<init>", "(Lwa/b;)V", "", Element.JSON_PROPERTY_KEY, "Lta/b;", "cacheHeaders", "Lta/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lta/b;)Lta/s;", "", C20312i.a.f69511n, "b", "(Ljava/util/Collection;Lta/b;)Ljava/util/Collection;", "", "e", "()V", "records", "", "g", "(Ljava/util/Collection;Lta/b;)Ljava/util/Set;", "", "Lkotlin/reflect/KClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "d", "Lwa/b;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wz2.b */
/* loaded from: classes2.dex */
public final class C81215b extends AbstractC71950o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C79036b sqlNormalizedCache;

    public C81215b(@NotNull C79036b sqlNormalizedCache) {
        Intrinsics.checkNotNullParameter(sqlNormalizedCache, "sqlNormalizedCache");
        this.sqlNormalizedCache = sqlNormalizedCache;
    }

    @Override // p616ta.InterfaceC71953r
    @NotNull
    /* renamed from: a */
    public Map<KClass<?>, Map<String, C71954s>> mo224548a() {
        return this.sqlNormalizedCache.mo224548a();
    }

    @Override // p616ta.InterfaceC71953r
    @NotNull
    /* renamed from: b */
    public Collection<C71954s> mo224549b(@NotNull Collection<String> keys, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        AbstractC71950o nextCache = this.sqlNormalizedCache.getNextCache();
        return (!cacheHeaders.m224522a("skip_sql_cache") || nextCache == null) ? this.sqlNormalizedCache.mo224549b(keys, cacheHeaders) : nextCache.mo224549b(keys, cacheHeaders);
    }

    @Override // p616ta.InterfaceC71953r
    /* renamed from: c */
    public C71954s mo224550c(@NotNull String key, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        if (!cacheHeaders.m224522a("skip_sql_cache")) {
            return this.sqlNormalizedCache.mo224550c(key, cacheHeaders);
        }
        AbstractC71950o nextCache = this.sqlNormalizedCache.getNextCache();
        if (nextCache != null) {
            return nextCache.mo224550c(key, cacheHeaders);
        }
        return null;
    }

    @Override // p616ta.AbstractC71950o
    /* renamed from: e */
    public void mo224551e() {
        this.sqlNormalizedCache.mo224551e();
    }

    @Override // p616ta.AbstractC71950o
    @NotNull
    /* renamed from: g */
    public Set<String> mo224552g(@NotNull Collection<C71954s> records, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        return cacheHeaders.m224522a("skip_sql_cache") ? C41081x.m123629e() : this.sqlNormalizedCache.mo224552g(records, cacheHeaders);
    }
}
