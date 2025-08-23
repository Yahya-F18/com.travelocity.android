package p616ta;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheKeyGenerator.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lta/t;", "Lta/d;", "<init>", "()V", "", "", "", "obj", "Lta/e;", "context", "Lta/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lta/e;)Lta/c;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta.t */
/* loaded from: classes12.dex */
public final class C71955t implements InterfaceC71939d {

    /* renamed from: a */
    @NotNull
    public static final C71955t f288471a = new C71955t();

    @Override // p616ta.InterfaceC71939d
    /* renamed from: a */
    public CacheKey mo224537a(@NotNull Map<String, ? extends Object> obj, @NotNull C71940e context) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listM146501e = C46503v.m146501e(context.getField().getType().mo146334a());
        if (listM146501e.isEmpty()) {
            return null;
        }
        String strValueOf = String.valueOf(obj.get("__typename"));
        List<String> list = listM146501e;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(obj.get((String) it.next())));
        }
        return new CacheKey(strValueOf, arrayList);
    }
}
