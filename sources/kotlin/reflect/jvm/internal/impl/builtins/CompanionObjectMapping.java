package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompanionObjectMapping.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CompanionObjectMapping {

    /* renamed from: a */
    @NotNull
    public static final CompanionObjectMapping f160653a = new CompanionObjectMapping();

    /* renamed from: b */
    @NotNull
    public static final Set<ClassId> f160654b;

    static {
        Set<PrimitiveType> set = PrimitiveType.f160673i;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(StandardNames.m124616c((PrimitiveType) it.next()));
        }
        List listW0 = CollectionsKt.m123320W0(CollectionsKt.m123320W0(CollectionsKt.m123320W0(arrayList, StandardNames.FqNames.f160790h.m127874l()), StandardNames.FqNames.f160794j.m127874l()), StandardNames.FqNames.f160812s.m127874l());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ClassId.Companion companion = ClassId.f162852d;
        Iterator it4 = listW0.iterator();
        while (it4.hasNext()) {
            linkedHashSet.add(companion.m127850c((FqName) it4.next()));
        }
        f160654b = linkedHashSet;
    }

    private CompanionObjectMapping() {
    }

    @NotNull
    /* renamed from: a */
    public final Set<ClassId> m124481a() {
        return f160654b;
    }

    @NotNull
    /* renamed from: b */
    public final Set<ClassId> m124482b() {
        return f160654b;
    }
}
