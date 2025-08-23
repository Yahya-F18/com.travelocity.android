package ua;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import p616ta.C71954s;
import p616ta.CacheKey;
import qa.C62139a;
import qa.C62141c;
import qa.C62142d;
import qa.C62143e;
import qa.InterfaceC62145g;

/* compiled from: JsonRecordSerializer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u00062\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\f\u0010\u0015\u001a\b\u0018\u00010\u0001j\u0002`\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lua/c;", "", "<init>", "()V", "Lta/s;", "record", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lta/s;)Ljava/lang/String;", Element.JSON_PROPERTY_KEY, "jsonFieldSource", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lta/s;", "", "fields", "d", "(Ljava/util/Map;)Ljava/lang/String;", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lqa/g;", "Lcom/apollographql/apollo/cache/normalized/api/RecordValue;", "value", "", "e", "(Lqa/g;Ljava/lang/Object;)V", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.c */
/* loaded from: classes12.dex */
public final class C75305c {

    /* renamed from: a */
    @NotNull
    public static final C75305c f304192a = new C75305c();

    @NotNull
    /* renamed from: a */
    public final C71954s m236120a(@NotNull String key, @NotNull String jsonFieldSource) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonFieldSource, "jsonFieldSource");
        Object objM236121b = m236121b(C62139a.m193572d(new C62142d(new Buffer().write(ByteString.INSTANCE.encodeUtf8(jsonFieldSource)))));
        Map map = objM236121b instanceof Map ? (Map) objM236121b : null;
        if (map != null) {
            return new C71954s(key, map, null, 4, null);
        }
        throw new IllegalStateException(("error deserializing: " + jsonFieldSource).toString());
    }

    /* renamed from: b */
    public final Object m236121b(Object obj) {
        if (obj instanceof String) {
            CacheKey.Companion companion = CacheKey.INSTANCE;
            String str = (String) obj;
            if (companion.m224534a(str)) {
                return companion.m224535b(str);
            }
        } else {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), f304192a.m236121b(entry.getValue()));
                }
                return linkedHashMap;
            }
            if (obj instanceof List) {
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(f304192a.m236121b(it.next()));
                }
                return arrayList;
            }
        }
        return obj;
    }

    @NotNull
    /* renamed from: c */
    public final String m236122c(@NotNull C71954s record) {
        Intrinsics.checkNotNullParameter(record, "record");
        return m236123d(record.m224574f());
    }

    /* renamed from: d */
    public final String m236123d(Map<String, ? extends Object> fields) throws Throwable {
        Buffer buffer = new Buffer();
        Throwable th4 = null;
        C62141c c62141c = new C62141c(buffer, null, 2, null);
        try {
            c62141c.beginObject();
            for (Map.Entry<String, ? extends Object> entry : fields.entrySet()) {
                String key = entry.getKey();
                f304192a.m236124e(c62141c.mo193593r0(key), entry.getValue());
            }
            c62141c.endObject();
            try {
                c62141c.close();
            } catch (Throwable th5) {
                th4 = th5;
            }
        } catch (Throwable th6) {
            try {
                c62141c.close();
            } catch (Throwable th7) {
                C5427b.m25156a(th6, th7);
            }
            th4 = th6;
        }
        if (th4 == null) {
            return buffer.readUtf8();
        }
        throw th4;
    }

    /* renamed from: e */
    public final void m236124e(InterfaceC62145g interfaceC62145g, Object obj) throws IOException {
        if (obj == null) {
            interfaceC62145g.mo193581Y0();
            return;
        }
        if (obj instanceof String) {
            interfaceC62145g.mo193576D((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            interfaceC62145g.mo193587f0(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            interfaceC62145g.mo193578T(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            interfaceC62145g.mo193577S(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            interfaceC62145g.mo193580W(((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof C62143e) {
            interfaceC62145g.mo193579U((C62143e) obj);
            return;
        }
        if (obj instanceof CacheKey) {
            interfaceC62145g.mo193576D(((CacheKey) obj).m224533d());
            return;
        }
        if (obj instanceof List) {
            interfaceC62145g.beginArray();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                f304192a.m236124e(interfaceC62145g, it.next());
            }
            interfaceC62145g.endArray();
            return;
        }
        if (!(obj instanceof Map)) {
            throw new IllegalStateException(("Unsupported record value type: '" + obj + '\'').toString());
        }
        interfaceC62145g.beginObject();
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            m236124e(interfaceC62145g.mo193593r0((String) entry.getKey()), entry.getValue());
        }
        interfaceC62145g.endObject();
    }
}
