package p698wa;

import androidx.room.AbstractC4758x;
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
import java.util.UUID;
import kotlin.Function1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p616ta.AbstractC71950o;
import p616ta.C71937b;
import p616ta.C71954s;
import p733xa.InterfaceC81900f;

/* compiled from: SqlNormalizedCache.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00180\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\n*\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0$2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lwa/b;", "Lta/o;", "Lxa/f;", "recordDatabase", "<init>", "(Lxa/f;)V", "", Element.JSON_PROPERTY_KEY, "Lta/b;", "cacheHeaders", "Lta/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lta/b;)Lta/s;", "", C20312i.a.f69511n, "b", "(Ljava/util/Collection;Lta/b;)Ljava/util/Collection;", "", "e", "()V", "records", "", "g", "(Ljava/util/Collection;Lta/b;)Ljava/util/Set;", "", "Lkotlin/reflect/KClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "", "i", "(Lta/b;)Ljava/lang/Long;", "date", "k", "(Ljava/util/Collection;Ljava/lang/Long;)Ljava/util/Set;", "m", "(Lta/s;Ljava/lang/Long;)Lta/s;", "", "j", "(Ljava/util/Collection;)Ljava/util/List;", "d", "Lxa/f;", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wa.b */
/* loaded from: classes12.dex */
public final class C79036b extends AbstractC71950o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC81900f recordDatabase;

    public C79036b(@NotNull InterfaceC81900f recordDatabase) {
        Intrinsics.checkNotNullParameter(recordDatabase, "recordDatabase");
        this.recordDatabase = recordDatabase;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.Set] */
    /* renamed from: l */
    public static final Unit m248108l(C79036b c79036b, Collection collection, Ref.ObjectRef objectRef, Long l14) {
        Set<String> setM122968b;
        Collection<C71954s> collection2 = collection;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C71954s) it.next()).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
        }
        List<C71954s> listM248110j = c79036b.m248110j(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM248110j, 10)), 16));
        for (Object obj : listM248110j) {
            linkedHashMap.put(((C71954s) obj).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (C71954s c71954s : collection2) {
            C71954s c71954s2 = (C71954s) linkedHashMap.get(c71954s.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
            if (c71954s2 == null) {
                c79036b.recordDatabase.mo259370g(c79036b.m248112m(c71954s, l14));
                setM122968b = c71954s.m224571b();
            } else {
                Pair<C71954s, Set<String>> pairM224582q = c71954s2.m224582q(c71954s, l14);
                C71954s c71954sM122967a = pairM224582q.m122967a();
                setM122968b = pairM224582q.m122968b();
                if (!c71954sM122967a.isEmpty()) {
                    c79036b.recordDatabase.mo259367d(c71954sM122967a);
                }
            }
            C41068k.m123544E(arrayList2, setM122968b);
        }
        objectRef.f160328d = CollectionsKt.m123362v1(arrayList2);
        return Unit.f159932a;
    }

    @Override // p616ta.InterfaceC71953r
    @NotNull
    /* renamed from: a */
    public Map<KClass<?>, Map<String, C71954s>> mo224548a() {
        KClass kClassM123839c = Reflection.m123839c(C79036b.class);
        List<C71954s> listMo259368e = this.recordDatabase.mo259368e();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listMo259368e, 10)), 16));
        for (Object obj : listMo259368e) {
            linkedHashMap.put(((C71954s) obj).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), obj);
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
        List<C71954s> listM123527n;
        AbstractC71950o nextCache;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        if (cacheHeaders.m224522a("memory-cache-only")) {
            return C41063f.m123527n();
        }
        try {
            listM123527n = m248110j(keys);
        } catch (Exception e14) {
            Function1.m1231c().invoke(new Exception("Unable to read records from the database", e14));
            listM123527n = C41063f.m123527n();
        }
        if (cacheHeaders.m224522a("evict-after-read")) {
            Iterator<T> it = listM123527n.iterator();
            while (it.hasNext()) {
                this.recordDatabase.delete(((C71954s) it.next()).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
            }
        }
        Collection<String> collection = keys;
        List<C71954s> list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList.add(((C71954s) it4.next()).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
        }
        List listR0 = CollectionsKt.m123315R0(collection, CollectionsKt.m123362v1(arrayList));
        List listM123527n2 = null;
        if (listR0.isEmpty()) {
            listR0 = null;
        }
        List list2 = listR0;
        if (list2 != null && (nextCache = getNextCache()) != null) {
            listM123527n2 = nextCache.mo224549b(list2, cacheHeaders);
        }
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        return CollectionsKt.m123319V0(listM123527n, listM123527n2);
    }

    @Override // p616ta.InterfaceC71953r
    /* renamed from: c */
    public C71954s mo224550c(@NotNull String key, @NotNull C71937b cacheHeaders) {
        C71954s c71954sMo259366b;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        if (cacheHeaders.m224522a("memory-cache-only")) {
            return null;
        }
        try {
            c71954sMo259366b = this.recordDatabase.mo259366b(key);
        } catch (Exception e14) {
            Function1.m1231c().invoke(new Exception("Unable to read a record from the database", e14));
            c71954sMo259366b = null;
        }
        if (c71954sMo259366b != null) {
            if (cacheHeaders.m224522a("evict-after-read")) {
                this.recordDatabase.delete(key);
            }
            return c71954sMo259366b;
        }
        AbstractC71950o nextCache = getNextCache();
        if (nextCache != null) {
            return nextCache.mo224550c(key, cacheHeaders);
        }
        return null;
    }

    @Override // p616ta.AbstractC71950o
    /* renamed from: e */
    public void mo224551e() {
        AbstractC71950o nextCache = getNextCache();
        if (nextCache != null) {
            nextCache.mo224551e();
        }
        this.recordDatabase.mo259365a();
    }

    @Override // p616ta.AbstractC71950o
    @NotNull
    /* renamed from: g */
    public Set<String> mo224552g(@NotNull Collection<C71954s> records, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        if (cacheHeaders.m224522a("do-not-store") || cacheHeaders.m224522a("memory-cache-only")) {
            return C41081x.m123629e();
        }
        try {
            Set<String> setM248111k = m248111k(records, m248109i(cacheHeaders));
            AbstractC71950o nextCache = getNextCache();
            Set<String> setMo224552g = nextCache != null ? nextCache.mo224552g(records, cacheHeaders) : null;
            if (setMo224552g == null) {
                setMo224552g = C41081x.m123629e();
            }
            return C41082y.m123637m(setM248111k, setMo224552g);
        } catch (Exception e14) {
            Function1.m1231c().invoke(new Exception("Unable to merge records from the database", e14));
            return C41081x.m123629e();
        }
    }

    /* renamed from: i */
    public final Long m248109i(C71937b c71937b) {
        String strM224523b = c71937b.m224523b("apollo-date");
        if (strM224523b != null) {
            return Long.valueOf(Long.parseLong(strM224523b));
        }
        return null;
    }

    /* renamed from: j */
    public final List<C71954s> m248110j(Collection<String> keys) {
        List listI0 = CollectionsKt.m123335i0(keys, AbstractC4758x.MAX_BIND_PARAMETER_CNT);
        ArrayList arrayList = new ArrayList();
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, this.recordDatabase.mo259369f((List) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.Set] */
    /* renamed from: k */
    public final Set<String> m248111k(final Collection<C71954s> records, final Long date) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = C41081x.m123629e();
        InterfaceC81900f.m259372c(this.recordDatabase, false, new Function0() { // from class: wa.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C79036b.m248108l(this.f324414d, records, objectRef, date);
            }
        }, 1, null);
        return (Set) objectRef.f160328d;
    }

    /* renamed from: m */
    public final C71954s m248112m(C71954s c71954s, Long l14) {
        if (l14 == null) {
            return c71954s;
        }
        String str = c71954s.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String();
        Map<String, Object> mapM224574f = c71954s.m224574f();
        UUID mutationId = c71954s.getMutationId();
        Map<String, Object> mapM224574f2 = c71954s.m224574f();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM224574f2.size()));
        Iterator<T> it = mapM224574f2.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.put(((Map.Entry) it.next()).getKey(), l14);
        }
        return new C71954s(str, mapM224574f, mutationId, linkedHashMap);
    }
}
