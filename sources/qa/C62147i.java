package qa;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import ma.InterfaceC46462a1;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapJsonWriter.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0000H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010\u0003J!\u0010*\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u0000\"\u0004\b\u0000\u0010,2\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00105R\u0014\u00109\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Lqa/i;", "Lqa/g;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "beginArray", "()Lqa/g;", "endArray", "beginObject", "endObject", "", "name", "r0", "(Ljava/lang/String;)Lqa/g;", "value", "g", "(Ljava/lang/String;)Lqa/i;", "", "m", "(Z)Lqa/i;", "", "d", "(D)Lqa/i;", "", "e", "(I)Lqa/i;", "", PhoneLaunchActivity.TAG, "(J)Lqa/i;", "Lqa/e;", "l", "(Lqa/e;)Lqa/i;", "Lma/a1;", "h", "(Lma/a1;)Lqa/i;", "b", "()Lqa/i;", "", "close", "other", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "T", "r", "(Ljava/lang/Object;)Lqa/i;", "Ljava/lang/Object;", "root", "Z", "rootSet", "", "Lqa/i$a;", "Ljava/util/List;", "stack", "getPath", "()Ljava/lang/String;", "path", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qa.i */
/* loaded from: classes12.dex */
public final class C62147i implements InterfaceC62145g {

    /* renamed from: d, reason: from kotlin metadata */
    public Object root;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean rootSet;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<a> stack = new ArrayList();

    /* compiled from: MapJsonWriter.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lqa/i$a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lqa/i$a$a;", "Lqa/i$a$b;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa.i$a */
    public static abstract class a {

        /* compiled from: MapJsonWriter.kt */
        @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lqa/i$a$a;", "Lqa/i$a;", "", "", "list", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qa.i$a$a, reason: collision with other inner class name */
        public static final class C90059a extends a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final List<Object> list;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90059a(@NotNull List<Object> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "list");
                this.list = list;
            }

            @NotNull
            /* renamed from: a */
            public final List<Object> m193635a() {
                return this.list;
            }

            @NotNull
            public String toString() {
                return "List (" + this.list.size() + ')';
            }
        }

        /* compiled from: MapJsonWriter.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lqa/i$a$b;", "Lqa/i$a;", "", "", "", "map", "name", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qa.i$a$b */
        public static final class b extends a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final Map<String, Object> map;

            /* renamed from: b, reason: from kotlin metadata */
            public String name;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Map<String, Object> map, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(map, "map");
                this.map = map;
                this.name = str;
            }

            @NotNull
            /* renamed from: a */
            public final Map<String, Object> m193636a() {
                return this.map;
            }

            /* renamed from: b, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* renamed from: c */
            public final void m193638c(String str) {
                this.name = str;
            }

            @NotNull
            public String toString() {
                return "Map (" + this.name + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final Object m193624a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj2 != null) {
            if (obj instanceof List) {
                if (!(obj2 instanceof List)) {
                    throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
                }
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() != list2.size()) {
                    throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
                }
                IntRange intRangeM123528o = C41063f.m123528o((Collection) obj);
                ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123528o, 10));
                Iterator<Integer> it = intRangeM123528o.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    arrayList.add(m193624a(list.get(iNextInt), list2.get(iNextInt)));
                }
                return arrayList;
            }
            if (obj instanceof Map) {
                if (!(obj2 instanceof Map)) {
                    throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
                }
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                Set<String> setM123637m = C41082y.m123637m(map.keySet(), map2.keySet());
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(setM123637m, 10));
                for (String str : setM123637m) {
                    arrayList2.add(TuplesKt.m122991a(str, m193624a(map.get(str), map2.get(str))));
                }
                return C41077t.m123602v(arrayList2);
            }
            if (!Intrinsics.m123810e(obj, obj2)) {
                throw new IllegalStateException(("Cannot merge " + obj + " with " + obj2).toString());
            }
        }
        return obj;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C62147i mo193581Y0() {
        return m193634r(null);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g beginArray() {
        this.stack.add(new a.C90059a(new ArrayList()));
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g beginObject() {
        this.stack.add(new a.b(new LinkedHashMap(), null));
        return this;
    }

    /* renamed from: c */
    public final Object m193626c() {
        if (this.rootSet) {
            return this.root;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C62147i mo193580W(double value) {
        return m193634r(Double.valueOf(value));
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C62147i mo193578T(int value) {
        return m193634r(Integer.valueOf(value));
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g endArray() {
        a aVarRemove = this.stack.remove(r0.size() - 1);
        if (!(aVarRemove instanceof a.C90059a)) {
            throw new IllegalStateException("Check failed.");
        }
        m193634r(((a.C90059a) aVarRemove).m193635a());
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g endObject() {
        a aVarRemove = this.stack.remove(r0.size() - 1);
        if (!(aVarRemove instanceof a.b)) {
            throw new IllegalStateException("Check failed.");
        }
        m193634r(((a.b) aVarRemove).m193636a());
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C62147i mo193577S(long value) {
        return m193634r(Long.valueOf(value));
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C62147i mo193576D(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m193634r(value);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public String getPath() {
        String name;
        List<a> list = this.stack;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (a aVar : list) {
            if (aVar instanceof a.C90059a) {
                name = String.valueOf(((a.C90059a) aVar).m193635a().size());
            } else {
                if (!(aVar instanceof a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                name = ((a.b) aVar).getName();
                if (name == null) {
                    name = "?";
                }
            }
            arrayList.add(name);
        }
        return CollectionsKt.m123302E0(arrayList, TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C62147i mo193575B(@NotNull InterfaceC46462a1 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m193634r(null);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C62147i mo193579U(@NotNull C62143e value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m193634r(value);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C62147i mo193587f0(boolean value) {
        return m193634r(Boolean.valueOf(value));
    }

    /* renamed from: r */
    public final <T> C62147i m193634r(T value) {
        a aVar = (a) CollectionsKt.m123306I0(this.stack);
        if (!(aVar instanceof a.b)) {
            if (aVar instanceof a.C90059a) {
                ((a.C90059a) aVar).m193635a().add(value);
                return this;
            }
            this.root = value;
            this.rootSet = true;
            return this;
        }
        a.b bVar = (a.b) aVar;
        String name = bVar.getName();
        if (name == null) {
            throw new IllegalStateException("Check failed.");
        }
        if (bVar.m193636a().containsKey(name)) {
            bVar.m193636a().put(name, m193624a(bVar.m193636a().get(name), value));
        } else {
            bVar.m193636a().put(name, value);
        }
        bVar.m193638c(null);
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: r0 */
    public InterfaceC62145g mo193593r0(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a aVar = (a) CollectionsKt.m123304G0(this.stack);
        if (!(aVar instanceof a.b)) {
            throw new IllegalStateException("Check failed.");
        }
        a.b bVar = (a.b) aVar;
        if (bVar.getName() != null) {
            throw new IllegalStateException("Check failed.");
        }
        bVar.m193638c(name);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
