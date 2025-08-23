package gg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MiscUtils.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b*\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lgg0/c;", "", "<init>", "()V", "item", "Lcom/google/gson/k;", "b", "(Ljava/lang/Object;)Lcom/google/gson/k;", "", "", "Lbf0/a;", "internalLogger", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lbf0/a;)Ljava/util/Map;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gg0.c */
/* loaded from: classes17.dex */
public final class C29925c {

    /* renamed from: a */
    @NotNull
    public static final C29925c f111649a = new C29925c();

    /* compiled from: MiscUtils.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gg0.c$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map.Entry<String, Object> f111650d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map.Entry<String, ? extends Object> entry) {
            super(0);
            this.f111650d = entry;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Error serializing value for key %s, value was dropped.", Arrays.copyOf(new Object[]{this.f111650d.getKey()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, AbstractC19433k> m89290a(@NotNull Map<String, ? extends Object> map, @NotNull InterfaceC6448a internalLogger) {
        InterfaceC6448a interfaceC6448a;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            try {
                Pair pairM122991a = TuplesKt.m122991a(entry.getKey(), f111649a.m89291b(entry.getValue()));
                linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
                interfaceC6448a = internalLogger;
            } catch (Exception e14) {
                interfaceC6448a = internalLogger;
                InterfaceC6448a.b.m28026b(interfaceC6448a, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new a(entry), e14, false, null, 48, null);
            }
            internalLogger = interfaceC6448a;
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC19433k m89291b(Object item) {
        if (Intrinsics.m123810e(item, C29926d.m89292a())) {
            C19434l INSTANCE = C19434l.f64291d;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            return INSTANCE;
        }
        if (item == null) {
            C19434l INSTANCE2 = C19434l.f64291d;
            Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
            return INSTANCE2;
        }
        C19434l INSTANCE3 = C19434l.f64291d;
        if (!Intrinsics.m123810e(item, INSTANCE3)) {
            return item instanceof Boolean ? new C19437o((Boolean) item) : item instanceof Integer ? new C19437o((Number) item) : item instanceof Long ? new C19437o((Number) item) : item instanceof Float ? new C19437o((Number) item) : item instanceof Double ? new C19437o((Number) item) : item instanceof String ? new C19437o((String) item) : item instanceof Date ? new C19437o(Long.valueOf(((Date) item).getTime())) : item instanceof C19430h ? (AbstractC19433k) item : item instanceof Iterable ? C29928f.m89295b((Iterable) item) : item instanceof Map ? C29928f.m89297d((Map) item) : item instanceof C19435m ? (AbstractC19433k) item : item instanceof C19437o ? (AbstractC19433k) item : item instanceof JSONObject ? C29928f.m89298e((JSONObject) item) : item instanceof JSONArray ? C29928f.m89296c((JSONArray) item) : new C19437o(item.toString());
        }
        Intrinsics.checkNotNullExpressionValue(INSTANCE3, "INSTANCE");
        return INSTANCE3;
    }
}
