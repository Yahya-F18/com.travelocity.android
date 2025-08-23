package ua;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p616ta.AbstractC71950o;
import p616ta.C71937b;
import p616ta.C71954s;

/* compiled from: OptimisticCache.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\r\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\"\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0 0 H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lua/f;", "Lta/o;", "<init>", "()V", "", Element.JSON_PROPERTY_KEY, "Lta/b;", "cacheHeaders", "Lta/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lta/b;)Lta/s;", "", C20312i.a.f69511n, "b", "(Ljava/util/Collection;Lta/b;)Ljava/util/Collection;", "records", "", "g", "(Ljava/util/Collection;Lta/b;)Ljava/util/Set;", "", "e", "recordSet", "i", "(Ljava/util/Collection;)Ljava/util/Set;", "record", "h", "(Lta/s;)Ljava/util/Set;", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "mutationId", "k", "(Ljava/util/UUID;)Ljava/util/Set;", "", "Lkotlin/reflect/KClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "j", "(Lta/s;Ljava/lang/String;)Lta/s;", "", "Lua/f$a;", "d", "Ljava/util/Map;", "recordJournals", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.f */
/* loaded from: classes12.dex */
public final class C75308f extends AbstractC71950o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, a> recordJournals = new LinkedHashMap();

    /* compiled from: OptimisticCache.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0005R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lua/f$a;", "", "Lta/s;", "record", "<init>", "(Lta/s;)V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lta/s;)Ljava/util/Set;", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "mutationId", "Lua/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/UUID;)Lua/f$b;", "Lta/s;", "b", "()Lta/s;", "setCurrent", "current", "", "Ljava/util/List;", "patches", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ua.f$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public C71954s current;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<C71954s> patches;

        public a(@NotNull C71954s record) {
            Intrinsics.checkNotNullParameter(record, "record");
            this.current = record;
            this.patches = C41063f.m123533t(record);
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m236154a(@NotNull C71954s record) {
            Intrinsics.checkNotNullParameter(record, "record");
            Pair<C71954s, Set<String>> pairM224581p = this.current.m224581p(record);
            C71954s c71954sM122967a = pairM224581p.m122967a();
            Set<String> setM122968b = pairM224581p.m122968b();
            this.current = c71954sM122967a;
            this.patches.add(record);
            return setM122968b;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C71954s getCurrent() {
            return this.current;
        }

        @NotNull
        /* renamed from: c */
        public final b m236156c(@NotNull UUID mutationId) {
            Intrinsics.checkNotNullParameter(mutationId, "mutationId");
            Iterator<C71954s> it = this.patches.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                }
                if (Intrinsics.m123810e(mutationId, it.next().getMutationId())) {
                    break;
                }
                i14++;
            }
            if (i14 == -1) {
                return new b(C41081x.m123629e(), false);
            }
            if (this.patches.size() == 1) {
                return new b(this.current.m224571b(), true);
            }
            C71954s c71954s = this.current;
            this.patches.remove(i14).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String();
            int size = this.patches.size();
            C71954s c71954sM122967a = null;
            for (int iMax = Math.max(0, i14 - 1); iMax < size; iMax++) {
                C71954s c71954s2 = this.patches.get(iMax);
                c71954sM122967a = c71954sM122967a == null ? c71954s2 : c71954sM122967a.m224581p(c71954s2).m122967a();
            }
            Intrinsics.m123812g(c71954sM122967a);
            this.current = c71954sM122967a;
            return new b(C71954s.INSTANCE.m224583a(c71954s, c71954sM122967a), false);
        }
    }

    /* compiled from: OptimisticCache.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lua/f$b;", "", "", "", "changedKeys", "", "isEmpty", "<init>", "(Ljava/util/Set;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Z", "()Z", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ua.f$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Set<String> changedKeys;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isEmpty;

        public b(@NotNull Set<String> changedKeys, boolean z14) {
            Intrinsics.checkNotNullParameter(changedKeys, "changedKeys");
            this.changedKeys = changedKeys;
            this.isEmpty = z14;
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m236157a() {
            return this.changedKeys;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsEmpty() {
            return this.isEmpty;
        }
    }

    @Override // p616ta.InterfaceC71953r
    @NotNull
    /* renamed from: a */
    public Map<KClass<?>, Map<String, C71954s>> mo224548a() {
        KClass kClassM123839c = Reflection.m123839c(C75308f.class);
        Map<String, a> map = this.recordJournals;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((a) entry.getValue()).getCurrent());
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
    public Collection<C71954s> mo224549b(@NotNull Collection<String> keys, @NotNull C71937b cacheHeaders) {
        Map mapM123590j;
        Collection<C71954s> collectionMo224549b;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        AbstractC71950o nextCache = getNextCache();
        if (nextCache == null || (collectionMo224549b = nextCache.mo224549b(keys, cacheHeaders)) == null) {
            mapM123590j = C41077t.m123590j();
        } else {
            Collection<C71954s> collection = collectionMo224549b;
            mapM123590j = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(collection, 10)), 16));
            for (Object obj : collection) {
                mapM123590j.put(((C71954s) obj).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), obj);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str : keys) {
            C71954s c71954sM236152j = m236152j((C71954s) mapM123590j.get(str), str);
            if (c71954sM236152j != null) {
                arrayList.add(c71954sM236152j);
            }
        }
        return arrayList;
    }

    @Override // p616ta.InterfaceC71953r
    /* renamed from: c */
    public C71954s mo224550c(@NotNull String key, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        try {
            AbstractC71950o nextCache = getNextCache();
            return m236152j(nextCache != null ? nextCache.mo224550c(key, cacheHeaders) : null, key);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p616ta.AbstractC71950o
    /* renamed from: e */
    public void mo224551e() {
        this.recordJournals.clear();
        AbstractC71950o nextCache = getNextCache();
        if (nextCache != null) {
            nextCache.mo224551e();
        }
    }

    @Override // p616ta.AbstractC71950o
    @NotNull
    /* renamed from: g */
    public Set<String> mo224552g(@NotNull Collection<C71954s> records, @NotNull C71937b cacheHeaders) {
        Set<String> setMo224552g;
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        AbstractC71950o nextCache = getNextCache();
        return (nextCache == null || (setMo224552g = nextCache.mo224552g(records, cacheHeaders)) == null) ? C41081x.m123629e() : setMo224552g;
    }

    @NotNull
    /* renamed from: h */
    public final Set<String> m236150h(@NotNull C71954s record) {
        Intrinsics.checkNotNullParameter(record, "record");
        a aVar = this.recordJournals.get(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
        if (aVar != null) {
            return aVar.m236154a(record);
        }
        this.recordJournals.put(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), new a(record));
        return record.m224571b();
    }

    @NotNull
    /* renamed from: i */
    public final Set<String> m236151i(@NotNull Collection<C71954s> recordSet) {
        Intrinsics.checkNotNullParameter(recordSet, "recordSet");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = recordSet.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, m236150h((C71954s) it.next()));
        }
        return CollectionsKt.m123362v1(arrayList);
    }

    /* renamed from: j */
    public final C71954s m236152j(C71954s c71954s, String str) {
        Pair<C71954s, Set<String>> pairM224581p;
        C71954s c71954sM122970e;
        a aVar = this.recordJournals.get(str);
        return aVar != null ? (c71954s == null || (pairM224581p = c71954s.m224581p(aVar.getCurrent())) == null || (c71954sM122970e = pairM224581p.m122970e()) == null) ? aVar.getCurrent() : c71954sM122970e : c71954s;
    }

    @NotNull
    /* renamed from: k */
    public final Set<String> m236153k(@NotNull UUID mutationId) {
        Intrinsics.checkNotNullParameter(mutationId, "mutationId");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Map.Entry<String, a>> it = this.recordJournals.entrySet().iterator();
        while (it.hasNext()) {
            b bVarM236156c = it.next().getValue().m236156c(mutationId);
            linkedHashSet.addAll(bVarM236156c.m236157a());
            if (bVarM236156c.getIsEmpty()) {
                it.remove();
            }
        }
        return linkedHashSet;
    }
}
