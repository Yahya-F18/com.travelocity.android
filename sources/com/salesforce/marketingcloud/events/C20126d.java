package com.salesforce.marketingcloud.events;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import com.salesforce.marketingcloud.sfmcsdk.components.events.EventManager;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.events.d */
/* loaded from: classes11.dex */
public final class C20126d {

    /* renamed from: a */
    @NotNull
    private static final String f68612a = C20144g.m57918a("EventUtilsKt");

    /* renamed from: com.salesforce.marketingcloud.events.d$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ com.salesforce.marketingcloud.sfmcsdk.components.events.Event f68613a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.salesforce.marketingcloud.sfmcsdk.components.events.Event event) {
            super(0);
            this.f68613a = event;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "(" + this.f68613a + ") returned null during conversion to Push SDK Event.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.events.d$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ Object f68614a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj) {
            super(0);
            this.f68614a = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to convert event '" + this.f68614a + "' to Push SDK Event.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.events.d$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ Event f68615a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Event event) {
            super(0);
            this.f68615a = event;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "(" + this.f68615a + ") returned null during conversion to SFMC SDK Event.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.events.d$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ Object f68616a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj) {
            super(0);
            this.f68616a = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to convert event '" + this.f68616a + "' to SFMCSdk Event.";
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Map<String, List<Object>> m57847a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return m57849a(new LinkedHashMap(), event.attributes(), (String) null, 4, (Object) null);
    }

    /* renamed from: b */
    public static final com.salesforce.marketingcloud.sfmcsdk.components.events.Event m57858b(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return EventManager.Companion.customEvent$default(com.salesforce.marketingcloud.sfmcsdk.components.events.EventManager.INSTANCE, event.name(), event.attributes(), Event.Producer.PUSH, null, 8, null);
    }

    /* renamed from: a */
    private static final Map<String, List<Object>> m57848a(Map<String, List<Object>> map, Object obj, String str) {
        try {
            if (obj instanceof List) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
                return m57850a(map, (List<Object>) TypeIntrinsics.m123874c(obj), str);
            }
            if (!(obj instanceof Map)) {
                return map;
            }
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any, kotlin.Any>");
            return m57851a(map, (Map<Object, Object>) TypeIntrinsics.m123875d(obj), str);
        } catch (Exception unused) {
            return map;
        }
    }

    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public static final com.salesforce.marketingcloud.sfmcsdk.components.events.Event[] m57859b(@NotNull Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        return m57857a(objArr, null, 1, null);
    }

    /* renamed from: a */
    public static /* synthetic */ Map m57849a(Map map, Object obj, String str, int i14, Object obj2) {
        if ((i14 & 4) != 0) {
            str = "";
        }
        return m57848a((Map<String, List<Object>>) map, obj, str);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public static final com.salesforce.marketingcloud.sfmcsdk.components.events.Event[] m57860b(@NotNull Object[] objArr, @NotNull EnumSet<Event.Producer> producers) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(producers, "producers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                try {
                    Event event = (Event) obj;
                    if (producers.contains(event.getProducer())) {
                        com.salesforce.marketingcloud.sfmcsdk.components.events.Event eventM57858b = m57858b(event);
                        if ((eventM57858b != null ? Boolean.valueOf(arrayList.add(eventM57858b)) : null) == null) {
                            C20144g.m57930c(C20144g.f68663a, f68612a, null, new c(event), 2, null);
                            Unit unit = Unit.f159932a;
                        }
                    }
                } catch (Exception unused) {
                    C20144g.m57936e(C20144g.f68663a, f68612a, null, new d(obj), 2, null);
                }
            }
        }
        return (com.salesforce.marketingcloud.sfmcsdk.components.events.Event[]) arrayList.toArray(new com.salesforce.marketingcloud.sfmcsdk.components.events.Event[0]);
    }

    /* renamed from: a */
    private static final boolean m57852a(Object obj) {
        if (obj instanceof Map) {
            return true;
        }
        if (obj instanceof List) {
            int i14 = 0;
            for (Object obj2 : (Iterable) obj) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                if (obj2 != null && m57852a(obj2)) {
                    return true;
                }
                i14 = i15;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static final Map<String, List<Object>> m57850a(Map<String, List<Object>> map, List<Object> list, String str) {
        for (Object obj : list) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (obj != null) {
                if (m57852a(obj)) {
                    map.putAll(m57848a(map, obj, str));
                } else {
                    List<Object> list2 = map.get(lowerCase);
                    if (list2 == null || list2.isEmpty()) {
                        map.put(lowerCase, C41063f.m123533t(obj));
                    } else {
                        List<Object> list3 = map.get(lowerCase);
                        if (list3 != null) {
                            list3.add(obj);
                        }
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: a */
    private static final Map<String, List<Object>> m57851a(Map<String, List<Object>> map, Map<Object, Object> map2, String str) {
        String str2;
        for (Map.Entry<Object, Object> entry : map2.entrySet()) {
            if (StringsKt.m130339n0(str)) {
                Object key = entry.getKey();
                Intrinsics.m123813h(key, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) key;
            } else {
                str2 = str + TypeaheadConstants.DOT_VALUE + entry.getKey();
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (m57852a(entry.getValue())) {
                map.putAll(m57848a(map, entry.getValue(), lowerCase));
            } else {
                List<Object> list = map.get(lowerCase);
                if (list == null || list.isEmpty()) {
                    map.put(lowerCase, C41063f.m123533t(entry.getValue()));
                } else {
                    List<Object> list2 = map.get(lowerCase);
                    if (list2 != null) {
                        list2.add(entry.getValue());
                    }
                }
            }
        }
        return map;
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final Event[] m57853a(@NotNull Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        return m57856a(objArr, (EnumSet) null, (EnumSet) null, 3, (Object) null);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final Event[] m57854a(@NotNull Object[] objArr, @NotNull EnumSet<Event.Producer> producers) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(producers, "producers");
        return m57856a(objArr, producers, (EnumSet) null, 2, (Object) null);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final Event[] m57855a(@NotNull Object[] objArr, @NotNull EnumSet<Event.Producer> producers, @NotNull EnumSet<Event.Category> categories) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(producers, "producers");
        Intrinsics.checkNotNullParameter(categories, "categories");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                try {
                    com.salesforce.marketingcloud.sfmcsdk.components.events.Event event = (com.salesforce.marketingcloud.sfmcsdk.components.events.Event) obj;
                    if (producers.contains(event.getProducer()) && categories.contains(event.getCategory())) {
                        Event eventM57846a = m57846a(event);
                        if ((eventM57846a != null ? Boolean.valueOf(arrayList.add(eventM57846a)) : null) == null) {
                            C20144g.m57930c(C20144g.f68663a, f68612a, null, new a(event), 2, null);
                            Unit unit = Unit.f159932a;
                        }
                    }
                } catch (Exception unused) {
                    C20144g.m57926b(C20144g.f68663a, f68612a, null, new b(obj), 2, null);
                }
            }
        }
        return (Event[]) arrayList.toArray(new Event[0]);
    }

    /* renamed from: a */
    public static /* synthetic */ Event[] m57856a(Object[] objArr, EnumSet enumSet, EnumSet enumSet2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumSet = EnumSet.allOf(Event.Producer.class);
            Intrinsics.checkNotNullExpressionValue(enumSet, "allOf(...)");
        }
        if ((i14 & 2) != 0) {
            enumSet2 = EnumSet.allOf(Event.Category.class);
            Intrinsics.checkNotNullExpressionValue(enumSet2, "allOf(...)");
        }
        return m57855a(objArr, (EnumSet<Event.Producer>) enumSet, (EnumSet<Event.Category>) enumSet2);
    }

    /* renamed from: a */
    public static final Event m57846a(@NotNull com.salesforce.marketingcloud.sfmcsdk.components.events.Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return EventManager.INSTANCE.customEvent(event.getName(), event.attributes(), event.getProducer());
    }

    /* renamed from: a */
    public static /* synthetic */ com.salesforce.marketingcloud.sfmcsdk.components.events.Event[] m57857a(Object[] objArr, EnumSet enumSet, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumSet = EnumSet.allOf(Event.Producer.class);
            Intrinsics.checkNotNullExpressionValue(enumSet, "allOf(...)");
        }
        return m57860b(objArr, enumSet);
    }
}
