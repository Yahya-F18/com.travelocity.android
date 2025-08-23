package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonException;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import sw3.C70114i0;
import sw3.InterfaceC70130y;
import sw3.InterfaceC70131z;
import tw3.C74349p;

/* compiled from: JsonNamesMap.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0012\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0013\u001a-\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\",\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"&\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lpw3/f;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "", "", "", "b", "(Lpw3/f;Lsw3/b;)Ljava/util/Map;", "descriptor", "e", "(Lsw3/b;Lpw3/f;)Ljava/util/Map;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "h", "(Lpw3/f;Lsw3/b;I)Ljava/lang/String;", "Lsw3/z;", "m", "(Lpw3/f;Lsw3/b;)Lsw3/z;", "name", "l", "(Lpw3/f;Lsw3/b;Ljava/lang/String;)I", "", "d", "(Lsw3/b;Lpw3/f;)Z", "i", "suffix", "j", "(Lpw3/f;Lsw3/b;Ljava/lang/String;Ljava/lang/String;)I", "Ltw3/p$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltw3/p$a;", "g", "()Ltw3/p$a;", "JsonDeserializationNamesKey", "", "getJsonSerializationNamesKey", "JsonSerializationNamesKey", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.v */
/* loaded from: classes11.dex */
public final class C74361v {

    /* renamed from: a */
    @NotNull
    public static final C74349p.a<Map<String, Integer>> f300365a = new C74349p.a<>();

    /* renamed from: b */
    @NotNull
    public static final C74349p.a<String[]> f300366b = new C74349p.a<>();

    /* renamed from: b */
    public static final Map<String, Integer> m234310b(InterfaceC61517f interfaceC61517f, AbstractC70099b abstractC70099b) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM234312d = m234312d(abstractC70099b, interfaceC61517f);
        m234321m(interfaceC61517f, abstractC70099b);
        int elementsCount = interfaceC61517f.getElementsCount();
        for (int i14 = 0; i14 < elementsCount; i14++) {
            List<Annotation> listMo192112g = interfaceC61517f.mo192112g(i14);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo192112g) {
                if (obj instanceof InterfaceC70130y) {
                    arrayList.add(obj);
                }
            }
            InterfaceC70130y interfaceC70130y = (InterfaceC70130y) CollectionsKt.m123326c1(arrayList);
            if (interfaceC70130y != null && (strArrNames = interfaceC70130y.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zM234312d) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    }
                    m234311c(linkedHashMap, interfaceC61517f, lowerCase2, i14);
                }
            }
            if (zM234312d) {
                lowerCase = interfaceC61517f.mo192111f(i14).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                m234311c(linkedHashMap, interfaceC61517f, lowerCase, i14);
            }
        }
        return linkedHashMap.isEmpty() ? C41077t.m123590j() : linkedHashMap;
    }

    /* renamed from: c */
    public static final void m234311c(Map<String, Integer> map, InterfaceC61517f interfaceC61517f, String str, int i14) {
        String str2 = Intrinsics.m123810e(interfaceC61517f.getKind(), AbstractC61524m.b.f244614a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i14));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + interfaceC61517f.mo192111f(i14) + " is already one of the names for " + str2 + ' ' + interfaceC61517f.mo192111f(((Number) C41077t.m123591k(map, str)).intValue()) + " in " + interfaceC61517f);
    }

    /* renamed from: d */
    public static final boolean m234312d(AbstractC70099b abstractC70099b, InterfaceC61517f interfaceC61517f) {
        return abstractC70099b.getConfiguration().getDecodeEnumsCaseInsensitive() && Intrinsics.m123810e(interfaceC61517f.getKind(), AbstractC61524m.b.f244614a);
    }

    @NotNull
    /* renamed from: e */
    public static final Map<String, Integer> m234313e(@NotNull final AbstractC70099b abstractC70099b, @NotNull final InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(abstractC70099b, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (Map) C70114i0.m218794a(abstractC70099b).m234275b(descriptor, f300365a, new Function0() { // from class: tw3.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C74361v.m234314f(descriptor, abstractC70099b);
            }
        });
    }

    /* renamed from: f */
    public static final Map m234314f(InterfaceC61517f interfaceC61517f, AbstractC70099b abstractC70099b) {
        return m234310b(interfaceC61517f, abstractC70099b);
    }

    @NotNull
    /* renamed from: g */
    public static final C74349p.a<Map<String, Integer>> m234315g() {
        return f300365a;
    }

    @NotNull
    /* renamed from: h */
    public static final String m234316h(@NotNull InterfaceC61517f interfaceC61517f, @NotNull AbstractC70099b json, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        m234321m(interfaceC61517f, json);
        return interfaceC61517f.mo192111f(i14);
    }

    /* renamed from: i */
    public static final int m234317i(@NotNull InterfaceC61517f interfaceC61517f, @NotNull AbstractC70099b json, @NotNull String name) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        if (m234312d(json, interfaceC61517f)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return m234320l(interfaceC61517f, json, lowerCase);
        }
        m234321m(interfaceC61517f, json);
        int iMo192108c = interfaceC61517f.mo192108c(name);
        return (iMo192108c == -3 && json.getConfiguration().getUseAlternativeNames()) ? m234320l(interfaceC61517f, json, name) : iMo192108c;
    }

    /* renamed from: j */
    public static final int m234318j(@NotNull InterfaceC61517f interfaceC61517f, @NotNull AbstractC70099b json, @NotNull String name, @NotNull String suffix) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int iM234317i = m234317i(interfaceC61517f, json, name);
        if (iM234317i != -3) {
            return iM234317i;
        }
        throw new SerializationException(interfaceC61517f.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
    }

    /* renamed from: k */
    public static /* synthetic */ int m234319k(InterfaceC61517f interfaceC61517f, AbstractC70099b abstractC70099b, String str, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = "";
        }
        return m234318j(interfaceC61517f, abstractC70099b, str, str2);
    }

    /* renamed from: l */
    public static final int m234320l(InterfaceC61517f interfaceC61517f, AbstractC70099b abstractC70099b, String str) {
        Integer num = m234313e(abstractC70099b, interfaceC61517f).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* renamed from: m */
    public static final InterfaceC70131z m234321m(@NotNull InterfaceC61517f interfaceC61517f, @NotNull AbstractC70099b json) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        if (Intrinsics.m123810e(interfaceC61517f.getKind(), AbstractC61525n.a.f244615a)) {
            json.getConfiguration().m218784l();
        }
        return null;
    }
}
