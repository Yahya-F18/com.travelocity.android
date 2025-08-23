package qa;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonWriters.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lqa/g;", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ljava/lang/Object;)V", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: qa.b */
/* loaded from: classes12.dex */
public final class C62140b {
    /* renamed from: a */
    public static final void m193573a(@NotNull InterfaceC62145g interfaceC62145g, Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC62145g, "<this>");
        if (obj == null) {
            interfaceC62145g.mo193581Y0();
            return;
        }
        if (obj instanceof Map) {
            interfaceC62145g.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                interfaceC62145g.mo193593r0(String.valueOf(key));
                m193573a(interfaceC62145g, value);
            }
            interfaceC62145g.endObject();
            Unit unit = Unit.f159932a;
            return;
        }
        if (obj instanceof List) {
            interfaceC62145g.beginArray();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                m193573a(interfaceC62145g, it.next());
            }
            interfaceC62145g.endArray();
            Unit unit2 = Unit.f159932a;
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
        if (obj instanceof String) {
            interfaceC62145g.mo193576D((String) obj);
            return;
        }
        throw new IllegalStateException(("Cannot write " + obj + " of class '" + Reflection.m123839c(obj.getClass()) + "' to Json").toString());
    }
}
