package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntersectionType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class IntersectionTypeKt {
    @NotNull
    /* renamed from: a */
    public static final UnwrappedType m129806a(@NotNull Collection<? extends UnwrappedType> types) {
        SimpleType simpleTypeM129505U0;
        Intrinsics.checkNotNullParameter(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (UnwrappedType) CollectionsKt.m123323Z0(types);
        }
        Collection<? extends UnwrappedType> collection = types;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        boolean z14 = false;
        boolean z15 = false;
        for (UnwrappedType unwrappedType : collection) {
            z14 = z14 || KotlinTypeKt.m129553a(unwrappedType);
            if (unwrappedType instanceof SimpleType) {
                simpleTypeM129505U0 = (SimpleType) unwrappedType;
            } else {
                if (!(unwrappedType instanceof FlexibleType)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (DynamicTypesKt.m129501a(unwrappedType)) {
                    return unwrappedType;
                }
                simpleTypeM129505U0 = ((FlexibleType) unwrappedType).m129505U0();
                z15 = true;
            }
            arrayList.add(simpleTypeM129505U0);
        }
        if (z14) {
            return ErrorUtils.m129899d(ErrorTypeKind.f163989S0, types.toString());
        }
        if (!z15) {
            return TypeIntersector.f163900a.m129862d(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(FlexibleTypesKt.m129515d((UnwrappedType) it.next()));
        }
        TypeIntersector typeIntersector = TypeIntersector.f163900a;
        return KotlinTypeFactory.m129536e(typeIntersector.m129862d(arrayList), typeIntersector.m129862d(arrayList2));
    }
}
