package ua;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal._Utf8Kt;
import org.jetbrains.annotations.NotNull;
import p616ta.C71954s;
import p616ta.CacheKey;
import qa.C62143e;

/* compiled from: RecordWeigher.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0018\u00010\u0001j\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lua/g;", "", "<init>", "()V", "Lta/s;", "record", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lta/s;)I", "Lcom/apollographql/apollo/cache/normalized/api/RecordValue;", "field", "b", "(Ljava/lang/Object;)I", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.g */
/* loaded from: classes12.dex */
public final class C75309g {

    /* renamed from: a */
    @NotNull
    public static final C75309g f304213a = new C75309g();

    @JvmStatic
    /* renamed from: a */
    public static final int m236159a(@NotNull C71954s record) {
        Intrinsics.checkNotNullParameter(record, "record");
        int length = _Utf8Kt.commonAsUtf8ToByteArray(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String()).length + 16;
        for (Map.Entry<String, Object> entry : record.m224574f().entrySet()) {
            length += _Utf8Kt.commonAsUtf8ToByteArray(entry.getKey()).length + f304213a.m236160b(entry.getValue());
        }
        return length;
    }

    /* renamed from: b */
    public final int m236160b(Object field) {
        if (field == null) {
            return 4;
        }
        if (field instanceof String) {
            return _Utf8Kt.commonAsUtf8ToByteArray((String) field).length;
        }
        if (field instanceof Boolean) {
            return 16;
        }
        if (field instanceof Integer) {
            return 4;
        }
        if ((field instanceof Long) || (field instanceof Double)) {
            return 8;
        }
        if (field instanceof C62143e) {
            return _Utf8Kt.commonAsUtf8ToByteArray(((C62143e) field).getValue()).length + 8;
        }
        int iM236160b = 0;
        if (field instanceof Map) {
            Map map = (Map) field;
            Iterator it = map.keySet().iterator();
            int iM236160b2 = 0;
            while (it.hasNext()) {
                iM236160b2 += f304213a.m236160b(it.next());
            }
            int i14 = 16 + iM236160b2;
            Iterator it4 = map.values().iterator();
            while (it4.hasNext()) {
                iM236160b += f304213a.m236160b(it4.next());
            }
            return i14 + iM236160b;
        }
        if (field instanceof List) {
            Iterator it5 = ((Iterable) field).iterator();
            while (it5.hasNext()) {
                iM236160b += f304213a.m236160b(it5.next());
            }
            return 16 + iM236160b;
        }
        if (field instanceof CacheKey) {
            return _Utf8Kt.commonAsUtf8ToByteArray(((CacheKey) field).getKey()).length + 16;
        }
        throw new IllegalStateException(("Unknown field type in Record: '" + field + '\'').toString());
    }
}
