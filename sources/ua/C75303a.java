package ua;

import com.apollographql.apollo.exception.CacheMissException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.InterfaceC46478i0;
import org.jetbrains.annotations.NotNull;
import p616ta.C71937b;
import p616ta.C71954s;
import p616ta.CacheKey;
import p616ta.InterfaceC71936a;
import p616ta.InterfaceC71941f;
import p616ta.InterfaceC71953r;

/* compiled from: CacheBatchReader.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0013\u001e\u001bBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010!\u001a\u00020\u001a*\u0004\u0018\u00010\u00012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010$R4\u00100\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010*¨\u00065"}, m122960d2 = {"Lua/a;", "", "Lta/r;", "cache", "", "rootKey", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, "Lta/f;", "cacheResolver", "Lta/b;", "cacheHeaders", "", "Lma/z;", "rootSelections", "rootTypename", "<init>", "(Lta/r;Ljava/lang/String;Lma/i0$b;Lta/f;Lta/b;Ljava/util/List;Ljava/lang/String;)V", "Lta/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lta/a;", "selections", "parentType", "typename", "Lua/a$b;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lua/a$b;)V", "Lma/t;", "b", "(Ljava/util/List;Ljava/lang/String;Lma/i0$b;Ljava/lang/String;)Ljava/util/List;", "path", "d", "(Ljava/lang/Object;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "Lta/r;", "Ljava/lang/String;", "Lma/i0$b;", "Lta/f;", "e", "Lta/b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "g", "", "", "h", "Ljava/util/Map;", "data", "", "Lua/a$c;", "i", "pendingReferences", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.a */
/* loaded from: classes12.dex */
public final class C75303a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71953r cache;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rootKey;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46478i0.b variables;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71941f cacheResolver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C71937b cacheHeaders;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC46511z> rootSelections;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String rootTypename;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<List<Object>, Map<String, Object>> data;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<c> pendingReferences;

    /* compiled from: CacheBatchReader.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012&\u0010\u0006\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R4\u0010\u0006\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lua/a$a;", "Lta/a;", "", "", "", "", "data", "<init>", "(Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "path", "b", "(Ljava/lang/Object;Ljava/util/List;)Ljava/lang/Object;", "Ljava/util/Map;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ua.a$a, reason: from toString */
    public static final /* data */ class CacheBatchReaderData implements InterfaceC71936a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<List<Object>, Map<String, Object>> data;

        /* JADX WARN: Multi-variable type inference failed */
        public CacheBatchReaderData(@NotNull Map<List<Object>, ? extends Map<String, ? extends Object>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @Override // p616ta.InterfaceC71936a
        @NotNull
        /* renamed from: a */
        public Map<String, Object> mo224521a() {
            Object objM236112b = m236112b(this.data.get(C41063f.m123527n()), C41063f.m123527n());
            Intrinsics.m123813h(objM236112b, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            return (Map) objM236112b;
        }

        /* renamed from: b */
        public final Object m236112b(Object obj, List<? extends Object> list) {
            if (obj instanceof CacheKey) {
                return m236112b(this.data.get(list), list);
            }
            if (obj instanceof List) {
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
                int i14 = 0;
                for (Object obj2 : iterable) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    arrayList.add(m236112b(obj2, CollectionsKt.m123320W0(list, Integer.valueOf(i14))));
                    i14 = i15;
                }
                return arrayList;
            }
            if (!(obj instanceof Map)) {
                return obj;
            }
            Map map = (Map) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object key2 = entry.getKey();
                Intrinsics.m123813h(key2, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put(key, m236112b(value, CollectionsKt.m123320W0(list, (String) key2)));
            }
            return linkedHashMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CacheBatchReaderData) && Intrinsics.m123810e(this.data, ((CacheBatchReaderData) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "CacheBatchReaderData(data=" + this.data + ')';
        }
    }

    /* compiled from: CacheBatchReader.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0006\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lua/a$b;", "", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, "<init>", "(Lma/i0$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/i0$b;", "b", "()Lma/i0$b;", "", "Lma/t;", "Ljava/util/List;", "()Ljava/util/List;", "fields", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ua.a$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC46478i0.b variables;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<C46499t> fields;

        public b(@NotNull InterfaceC46478i0.b variables) {
            Intrinsics.checkNotNullParameter(variables, "variables");
            this.variables = variables;
            this.fields = new ArrayList();
        }

        @NotNull
        /* renamed from: a */
        public final List<C46499t> m236113a() {
            return this.fields;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final InterfaceC46478i0.b getVariables() {
            return this.variables;
        }
    }

    /* compiled from: CacheBatchReader.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u000e\u0010\r¨\u0006\u0013"}, m122960d2 = {"Lua/a$c;", "", "", Element.JSON_PROPERTY_KEY, "", "path", "Lma/z;", "selections", "parentType", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "d", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ua.a$c */
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<Object> path;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<AbstractC46511z> selections;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String parentType;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull String key, @NotNull List<? extends Object> path, @NotNull List<? extends AbstractC46511z> selections, @NotNull String parentType) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(selections, "selections");
            Intrinsics.checkNotNullParameter(parentType, "parentType");
            this.key = key;
            this.path = path;
            this.selections = selections;
            this.parentType = parentType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getParentType() {
            return this.parentType;
        }

        @NotNull
        /* renamed from: c */
        public final List<Object> m236117c() {
            return this.path;
        }

        @NotNull
        /* renamed from: d */
        public final List<AbstractC46511z> m236118d() {
            return this.selections;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C75303a(@NotNull InterfaceC71953r cache, @NotNull String rootKey, @NotNull InterfaceC46478i0.b variables, @NotNull InterfaceC71941f cacheResolver, @NotNull C71937b cacheHeaders, @NotNull List<? extends AbstractC46511z> rootSelections, @NotNull String rootTypename) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(rootKey, "rootKey");
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(cacheResolver, "cacheResolver");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        Intrinsics.checkNotNullParameter(rootSelections, "rootSelections");
        Intrinsics.checkNotNullParameter(rootTypename, "rootTypename");
        this.cache = cache;
        this.rootKey = rootKey;
        this.variables = variables;
        this.cacheResolver = cacheResolver;
        this.cacheHeaders = cacheHeaders;
        this.rootSelections = rootSelections;
        this.rootTypename = rootTypename;
        this.data = new LinkedHashMap();
        this.pendingReferences = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m236108a(List<? extends AbstractC46511z> selections, String parentType, String typename, b state) {
        for (AbstractC46511z abstractC46511z : selections) {
            if (abstractC46511z instanceof C46499t) {
                state.m236113a().add(abstractC46511z);
            } else {
                if (!(abstractC46511z instanceof C46501u)) {
                    throw new NoWhenBranchMatchedException();
                }
                C46501u c46501u = (C46501u) abstractC46511z;
                if (CollectionsKt.m123339k0(c46501u.m146491b(), typename) || Intrinsics.m123810e(c46501u.getTypeCondition(), parentType)) {
                    if (!C75310h.m236163c(c46501u, state.getVariables().m146431a())) {
                        m236108a(c46501u.m146492c(), parentType, typename, state);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final List<C46499t> m236109b(List<? extends AbstractC46511z> selections, String parentType, InterfaceC46478i0.b variables, String typename) {
        b bVar = new b(variables);
        m236108a(selections, parentType, typename, bVar);
        List<C46499t> listM236113a = bVar.m236113a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listM236113a) {
            C46499t c46499t = (C46499t) obj;
            Pair pairM122991a = TuplesKt.m122991a(c46499t.m146477g(), c46499t.m146475e());
            Object arrayList = linkedHashMap.get(pairM122991a);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(pairM122991a, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(collectionValues, 10));
        for (List list : collectionValues) {
            C46499t.a aVarM146481l = ((C46499t) CollectionsKt.m123361v0(list)).m146481l();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList3, ((C46499t) it.next()).m146478h());
            }
            arrayList2.add(aVarM146481l.m146486e(arrayList3).m146484c());
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC71936a m236110c() {
        Pair pairM122991a;
        this.pendingReferences.add(new c(this.rootKey, C41063f.m123527n(), this.rootSelections, this.rootTypename));
        while (!this.pendingReferences.isEmpty()) {
            InterfaceC71953r interfaceC71953r = this.cache;
            List<c> list = this.pendingReferences;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((c) it.next()).getKey());
            }
            Collection<C71954s> collectionMo224549b = interfaceC71953r.mo224549b(arrayList, this.cacheHeaders);
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(collectionMo224549b, 10)), 16));
            for (Object obj : collectionMo224549b) {
                linkedHashMap.put(((C71954s) obj).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), obj);
            }
            List<c> listQ1 = CollectionsKt.m123352q1(this.pendingReferences);
            this.pendingReferences.clear();
            for (c cVar : listQ1) {
                Object c71954s = linkedHashMap.get(cVar.getKey());
                if (c71954s == null) {
                    if (!Intrinsics.m123810e(cVar.getKey(), CacheKey.INSTANCE.m224536c().getKey())) {
                        throw new CacheMissException(cVar.getKey(), null, false, 6, null);
                    }
                    c71954s = new C71954s(cVar.getKey(), C41077t.m123590j(), null, 4, null);
                }
                List<AbstractC46511z> listM236118d = cVar.m236118d();
                String parentType = cVar.getParentType();
                InterfaceC46478i0.b bVar = this.variables;
                C71954s c71954s2 = (C71954s) c71954s;
                Object obj2 = c71954s2.get("__typename");
                List<C46499t> listM236109b = m236109b(listM236118d, parentType, bVar, obj2 instanceof String ? (String) obj2 : null);
                ArrayList arrayList2 = new ArrayList();
                for (C46499t c46499t : listM236109b) {
                    if (C75310h.m236162b(c46499t, this.variables.m146431a())) {
                        pairM122991a = null;
                    } else {
                        Object objMo224539a = this.cacheResolver.mo224539a(c46499t, this.variables, (Map) c71954s, c71954s2.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
                        m236111d(objMo224539a, CollectionsKt.m123320W0(cVar.m236117c(), c46499t.m146477g()), c46499t.m146478h(), c46499t.getType().mo146334a().getName());
                        pairM122991a = TuplesKt.m122991a(c46499t.m146477g(), objMo224539a);
                    }
                    if (pairM122991a != null) {
                        arrayList2.add(pairM122991a);
                    }
                }
                this.data.put(cVar.m236117c(), C41077t.m123602v(arrayList2));
            }
        }
        return new CacheBatchReaderData(this.data);
    }

    /* renamed from: d */
    public final void m236111d(Object obj, List<? extends Object> list, List<? extends AbstractC46511z> list2, String str) {
        Pair pairM122991a;
        if (obj instanceof CacheKey) {
            this.pendingReferences.add(new c(((CacheKey) obj).getKey(), list, list2, str));
            return;
        }
        if (obj instanceof List) {
            int i14 = 0;
            for (Object obj2 : (Iterable) obj) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                m236111d(obj2, CollectionsKt.m123320W0(list, Integer.valueOf(i14)), list2, str);
                i14 = i15;
            }
            return;
        }
        if (obj instanceof Map) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, @[JvmSuppressWildcards(suppress = <null>)] kotlin.Any?>");
            Map<String, Object> map = (Map) obj;
            InterfaceC46478i0.b bVar = this.variables;
            Object obj3 = map.get("__typename");
            List<C46499t> listM236109b = m236109b(list2, str, bVar, obj3 instanceof String ? (String) obj3 : null);
            ArrayList arrayList = new ArrayList();
            for (C46499t c46499t : listM236109b) {
                if (C75310h.m236162b(c46499t, this.variables.m146431a())) {
                    pairM122991a = null;
                } else {
                    Object objMo224539a = this.cacheResolver.mo224539a(c46499t, this.variables, map, "");
                    m236111d(objMo224539a, CollectionsKt.m123320W0(list, c46499t.m146477g()), c46499t.m146478h(), c46499t.getType().mo146334a().getName());
                    pairM122991a = TuplesKt.m122991a(c46499t.m146477g(), objMo224539a);
                }
                if (pairM122991a != null) {
                    arrayList.add(pairM122991a);
                }
            }
            C41077t.m123602v(arrayList);
        }
    }
}
