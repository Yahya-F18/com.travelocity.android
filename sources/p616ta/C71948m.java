package p616ta;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KClass;
import okio.internal._Utf8Kt;
import org.jetbrains.annotations.NotNull;
import p175db.C21455a;
import p616ta.C71948m;
import ua.C75304b;
import ua.C75306d;

/* compiled from: MemoryCache.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001cB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001a0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010+¨\u0006-"}, m122960d2 = {"Lta/m;", "Lta/o;", "", "maxSizeBytes", "", "expireAfterMillis", "<init>", "(IJ)V", "", Element.JSON_PROPERTY_KEY, "Lta/b;", "cacheHeaders", "Lta/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lta/b;)Lta/s;", "", C20312i.a.f69511n, "b", "(Ljava/util/Collection;Lta/b;)Ljava/util/Collection;", "", "e", "()V", "records", "", "g", "(Ljava/util/Collection;Lta/b;)Ljava/util/Set;", "", "Lkotlin/reflect/KClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "k", "record", "l", "(Lta/s;Lta/b;)Ljava/util/Set;", "d", "I", "J", "Lua/b;", PhoneLaunchActivity.TAG, "Lua/b;", "lock", "Lua/d;", "Lta/m$a;", "Lua/d;", "lruCache", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta.m */
/* loaded from: classes12.dex */
public final class C71948m extends AbstractC71950o {

    /* renamed from: d, reason: from kotlin metadata */
    public final int maxSizeBytes;

    /* renamed from: e, reason: from kotlin metadata */
    public final long expireAfterMillis;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C75304b lock = new C75304b();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C75306d<String, a> lruCache;

    /* compiled from: MemoryCache.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lta/m$a;", "", "Lta/s;", "record", "", "expireAfterMillis", "<init>", "(Lta/s;J)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lta/s;", "()Lta/s;", "b", "J", "getExpireAfterMillis", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCachedAtMillis", "cachedAtMillis", "", "d", "I", "()I", "sizeInBytes", "", "()Z", "isExpired", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ta.m$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C71954s record;

        /* renamed from: b, reason: from kotlin metadata */
        public final long expireAfterMillis;

        /* renamed from: c, reason: from kotlin metadata */
        public final long cachedAtMillis;

        /* renamed from: d, reason: from kotlin metadata */
        public final int sizeInBytes;

        public a(@NotNull C71954s record, long j14) {
            Intrinsics.checkNotNullParameter(record, "record");
            this.record = record;
            this.expireAfterMillis = j14;
            this.cachedAtMillis = C21455a.m63002a();
            this.sizeInBytes = record.m224579n() + 8;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C71954s getRecord() {
            return this.record;
        }

        /* renamed from: b, reason: from getter */
        public final int getSizeInBytes() {
            return this.sizeInBytes;
        }

        /* renamed from: c */
        public final boolean m224557c() {
            return this.expireAfterMillis >= 0 && C21455a.m63002a() - this.cachedAtMillis >= this.expireAfterMillis;
        }
    }

    public C71948m(int i14, long j14) {
        this.maxSizeBytes = i14;
        this.expireAfterMillis = j14;
        this.lruCache = new C75306d<>(i14, new Function2() { // from class: ta.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C71948m.m224547o((String) obj, (C71948m.a) obj2));
            }
        });
    }

    /* renamed from: m */
    public static final C71954s m224545m(C71948m c71948m, String str, C71937b c71937b) {
        C71954s c71954sMo224550c;
        C71954s c71954sM224553k = c71948m.m224553k(str, c71937b);
        if (c71954sM224553k != null) {
            return c71954sM224553k;
        }
        AbstractC71950o nextCache = c71948m.getNextCache();
        if (nextCache == null || (c71954sMo224550c = nextCache.mo224550c(str, c71937b)) == null) {
            return null;
        }
        c71948m.lruCache.m236132h(str, new a(c71954sMo224550c, c71948m.expireAfterMillis));
        return c71954sMo224550c;
    }

    /* renamed from: n */
    public static final List m224546n(Collection collection, C71948m c71948m, C71937b c71937b) {
        Collection collection2 = collection;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(collection2, 10)), 16));
        for (Object obj : collection2) {
            linkedHashMap.put(obj, c71948m.m224553k((String) obj, c71937b));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((C71954s) entry.getValue()) == null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        AbstractC71950o nextCache = c71948m.getNextCache();
        List listMo224549b = nextCache != null ? nextCache.mo224549b(setKeySet, c71937b) : null;
        if (listMo224549b == null) {
            listMo224549b = C41063f.m123527n();
        }
        for (C71954s c71954s : listMo224549b) {
            c71948m.lruCache.m236132h(c71954s.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), new a(c71954s, c71948m.expireAfterMillis));
        }
        return CollectionsKt.m123319V0(CollectionsKt.m123355s0(linkedHashMap.values()), listMo224549b);
    }

    /* renamed from: o */
    public static final int m224547o(String key, a aVar) {
        Intrinsics.checkNotNullParameter(key, "key");
        return _Utf8Kt.commonAsUtf8ToByteArray(key).length + (aVar != null ? aVar.getSizeInBytes() : 0);
    }

    @Override // p616ta.InterfaceC71953r
    @NotNull
    /* renamed from: a */
    public Map<KClass<?>, Map<String, C71954s>> mo224548a() {
        KClass kClassM123839c = Reflection.m123839c(C71948m.class);
        Map<String, a> mapM236127c = this.lruCache.m236127c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM236127c.size()));
        Iterator<T> it = mapM236127c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((a) entry.getValue()).getRecord());
        }
        Map mapM123584f = C41076s.m123584f(TuplesKt.m122991a(kClassM123839c, linkedHashMap));
        AbstractC71950o nextCache = getNextCache();
        Map<KClass<?>, Map<String, C71954s>> mapMo224548a = nextCache != null ? nextCache.mo224548a() : null;
        if (mapMo224548a == null) {
            mapMo224548a = C41077t.m123590j();
        }
        return C41077t.m123597q(mapM123584f, mapMo224548a);
    }

    @Override // p616ta.InterfaceC71953r
    @NotNull
    /* renamed from: b */
    public Collection<C71954s> mo224549b(@NotNull final Collection<String> keys, @NotNull final C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        return (Collection) this.lock.m236119a(new Function0() { // from class: ta.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C71948m.m224546n(keys, this, cacheHeaders);
            }
        });
    }

    @Override // p616ta.InterfaceC71953r
    /* renamed from: c */
    public C71954s mo224550c(@NotNull final String key, @NotNull final C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        return (C71954s) this.lock.m236119a(new Function0() { // from class: ta.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C71948m.m224545m(this.f288446d, key, cacheHeaders);
            }
        });
    }

    @Override // p616ta.AbstractC71950o
    /* renamed from: e */
    public void mo224551e() {
        this.lruCache.m236126b();
        AbstractC71950o nextCache = getNextCache();
        if (nextCache != null) {
            nextCache.mo224551e();
        }
    }

    @Override // p616ta.AbstractC71950o
    @NotNull
    /* renamed from: g */
    public Set<String> mo224552g(@NotNull Collection<C71954s> records, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        if (cacheHeaders.m224522a("do-not-store")) {
            return C41081x.m123629e();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = records.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, m224554l((C71954s) it.next(), cacheHeaders));
        }
        Set setV1 = CollectionsKt.m123362v1(arrayList);
        AbstractC71950o nextCache = getNextCache();
        Set<String> setMo224552g = nextCache != null ? nextCache.mo224552g(records, cacheHeaders) : null;
        if (setMo224552g == null) {
            setMo224552g = C41081x.m123629e();
        }
        return C41082y.m123637m(setV1, setMo224552g);
    }

    /* renamed from: k */
    public final C71954s m224553k(String key, C71937b cacheHeaders) {
        a aVarM236128d = this.lruCache.m236128d(key);
        if (aVarM236128d != null) {
            if (aVarM236128d.m224557c() || cacheHeaders.m224522a("evict-after-read")) {
                this.lruCache.m236130f(key);
            }
            if (aVarM236128d.m224557c()) {
                aVarM236128d = null;
            }
            if (aVarM236128d != null) {
                return aVarM236128d.getRecord();
            }
        }
        return null;
    }

    /* renamed from: l */
    public final Set<String> m224554l(C71954s record, C71937b cacheHeaders) {
        C71954s c71954sMo224550c = mo224550c(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), cacheHeaders);
        if (c71954sMo224550c == null) {
            this.lruCache.m236132h(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), new a(record, this.expireAfterMillis));
            return record.m224571b();
        }
        Pair<C71954s, Set<String>> pairM224581p = c71954sMo224550c.m224581p(record);
        C71954s c71954sM122967a = pairM224581p.m122967a();
        Set<String> setM122968b = pairM224581p.m122968b();
        this.lruCache.m236132h(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), new a(c71954sM122967a, this.expireAfterMillis));
        return setM122968b;
    }
}
