package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: mappingUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class MappingUtilKt {
    @NotNull
    /* renamed from: a */
    public static final TypeConstructorSubstitution m124807a(@NotNull ClassDescriptor from, @NotNull ClassDescriptor to4) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to4, "to");
        from.mo124670u().size();
        to4.mo124670u().size();
        TypeConstructorSubstitution.Companion companion = TypeConstructorSubstitution.f163825c;
        List<TypeParameterDescriptor> listMo124670u = from.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
        List<TypeParameterDescriptor> list = listMo124670u;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeParameterDescriptor) it.next()).mo124665o());
        }
        List<TypeParameterDescriptor> listMo124670u2 = to4.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u2, "getDeclaredTypeParameters(...)");
        List<TypeParameterDescriptor> list2 = listMo124670u2;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            SimpleType simpleTypeMo124825t = ((TypeParameterDescriptor) it4.next()).mo124825t();
            Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
            arrayList2.add(TypeUtilsKt.m129931d(simpleTypeMo124825t));
        }
        return TypeConstructorSubstitution.Companion.m129646e(companion, C41077t.m123602v(CollectionsKt.m123299B1(arrayList, arrayList2)), false, 2, null);
    }
}
