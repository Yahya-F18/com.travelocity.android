package p723x0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81230h;

/* compiled from: SaveableStateRegistry.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R(\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR.\u0010\u001d\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00120\u001c0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lx0/i;", "Lx0/h;", "", "", "", "", "restored", "Lkotlin/Function1;", "", "canBeSaved", "<init>", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", Element.JSON_PROPERTY_KEY, PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Lx0/h$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lx0/h$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "Lkotlin/jvm/functions/Function1;", "", "Ljava/util/Map;", "", "valueProviders", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x0.i */
/* loaded from: classes.dex */
public final class C81231i implements InterfaceC81230h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Object, Boolean> canBeSaved;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<Object>> restored;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<Function0<Object>>> valueProviders;

    /* compiled from: SaveableStateRegistry.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"x0/i$a", "Lx0/h$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.i$a */
    public static final class a implements InterfaceC81230h.a {

        /* renamed from: b */
        public final /* synthetic */ String f335419b;

        /* renamed from: c */
        public final /* synthetic */ Function0<Object> f335420c;

        public a(String str, Function0<? extends Object> function0) {
            this.f335419b = str;
            this.f335420c = function0;
        }

        @Override // p723x0.InterfaceC81230h.a
        /* renamed from: a */
        public void mo256822a() {
            List list = (List) C81231i.this.valueProviders.remove(this.f335419b);
            if (list != null) {
                list.remove(this.f335420c);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            C81231i.this.valueProviders.put(this.f335419b, list);
        }
    }

    public C81231i(Map<String, ? extends List<? extends Object>> map, @NotNull Function1<Object, Boolean> function1) {
        Map<String, List<Object>> mapM123589B;
        this.canBeSaved = function1;
        this.restored = (map == null || (mapM123589B = C41077t.m123589B(map)) == null) ? new LinkedHashMap<>() : mapM123589B;
        this.valueProviders = new LinkedHashMap();
    }

    @Override // p723x0.InterfaceC81230h
    /* renamed from: a */
    public boolean mo8094a(@NotNull Object value) {
        return this.canBeSaved.invoke(value).booleanValue();
    }

    @Override // p723x0.InterfaceC81230h
    @NotNull
    /* renamed from: b */
    public InterfaceC81230h.a mo8095b(@NotNull String key, @NotNull Function0<? extends Object> valueProvider) {
        if (C81232j.m256826c(key)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        Map<String, List<Function0<Object>>> map = this.valueProviders;
        List<Function0<Object>> arrayList = map.get(key);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(key, arrayList);
        }
        arrayList.add(valueProvider);
        return new a(key, valueProvider);
    }

    @Override // p723x0.InterfaceC81230h
    @NotNull
    /* renamed from: c */
    public Map<String, List<Object>> mo8096c() {
        Map<String, List<Object>> mapM123589B = C41077t.m123589B(this.restored);
        for (Map.Entry<String, List<Function0<Object>>> entry : this.valueProviders.entrySet()) {
            String key = entry.getKey();
            List<Function0<Object>> value = entry.getValue();
            if (value.size() == 1) {
                Object objInvoke = value.get(0).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!mo8094a(objInvoke)) {
                        throw new IllegalStateException(C81225c.m256793b(objInvoke).toString());
                    }
                    mapM123589B.put(key, C41063f.m123521h(objInvoke));
                }
            } else {
                int size = value.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i14 = 0; i14 < size; i14++) {
                    Object objInvoke2 = value.get(i14).invoke();
                    if (objInvoke2 != null && !mo8094a(objInvoke2)) {
                        throw new IllegalStateException(C81225c.m256793b(objInvoke2).toString());
                    }
                    arrayList.add(objInvoke2);
                }
                mapM123589B.put(key, arrayList);
            }
        }
        return mapM123589B;
    }

    @Override // p723x0.InterfaceC81230h
    /* renamed from: f */
    public Object mo8099f(@NotNull String key) {
        List<Object> listRemove = this.restored.remove(key);
        if (listRemove == null || listRemove.isEmpty()) {
            return null;
        }
        if (listRemove.size() > 1) {
            this.restored.put(key, listRemove.subList(1, listRemove.size()));
        }
        return listRemove.get(0);
    }
}
