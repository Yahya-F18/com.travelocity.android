package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: predefinedEnhancementInfo.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeEnhancementInfo {

    /* renamed from: a */
    @NotNull
    public final Map<Integer, JavaTypeQualifiers> f161930a;

    public TypeEnhancementInfo(@NotNull Map<Integer, JavaTypeQualifiers> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f161930a = map;
    }

    @NotNull
    /* renamed from: a */
    public final TypeEnhancementInfo m126242a() {
        Map<Integer, JavaTypeQualifiers> map = this.f161930a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), JavaTypeQualifiers.m126110c((JavaTypeQualifiers) entry.getValue(), null, null, false, true, 7, null));
        }
        return new TypeEnhancementInfo(linkedHashMap);
    }

    @NotNull
    /* renamed from: b */
    public final Map<Integer, JavaTypeQualifiers> m126243b() {
        return this.f161930a;
    }
}
