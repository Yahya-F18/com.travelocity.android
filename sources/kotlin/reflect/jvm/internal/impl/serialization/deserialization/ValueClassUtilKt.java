package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValueClassUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ValueClassUtilKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final <T extends SimpleTypeMarker> ValueClassRepresentation<T> m129186a(@NotNull ProtoBuf.Class r44, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, @NotNull Function1<? super ProtoBuf.Type, ? extends T> typeDeserializer, @NotNull Function1<? super Name, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        List<ProtoBuf.Type> listM126677N0;
        Intrinsics.checkNotNullParameter(r44, "<this>");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
        Intrinsics.checkNotNullParameter(typeOfPublicProperty, "typeOfPublicProperty");
        if (r44.m126671H0() <= 0) {
            if (!r44.m126699j1()) {
                return null;
            }
            Name nameM129141b = NameResolverUtilKt.m129141b(nameResolver, r44.m126668E0());
            ProtoBuf.Type typeM127621i = ProtoTypeTableUtilKt.m127621i(r44, typeTable);
            if ((typeM127621i != null && (tInvoke = typeDeserializer.invoke(typeM127621i)) != null) || (tInvoke = typeOfPublicProperty.invoke(nameM129141b)) != null) {
                return new InlineClassRepresentation(nameM129141b, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtilKt.m129141b(nameResolver, r44.m126664A0()) + " with property " + nameM129141b).toString());
        }
        List<Integer> listM126672I0 = r44.m126672I0();
        Intrinsics.checkNotNullExpressionValue(listM126672I0, "getMultiFieldValueClassUnderlyingNameList(...)");
        List<Integer> list = listM126672I0;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (Integer num : list) {
            Intrinsics.m123812g(num);
            arrayList.add(NameResolverUtilKt.m129141b(nameResolver, num.intValue()));
        }
        Pair pairM122991a = TuplesKt.m122991a(Integer.valueOf(r44.m126675L0()), Integer.valueOf(r44.m126674K0()));
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> listM126676M0 = r44.m126676M0();
            Intrinsics.checkNotNullExpressionValue(listM126676M0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            List<Integer> list2 = listM126676M0;
            listM126677N0 = new ArrayList<>(C41064g.m123540y(list2, 10));
            for (Integer num2 : list2) {
                Intrinsics.m123812g(num2);
                listM126677N0.add(typeTable.m127633a(num2.intValue()));
            }
        } else {
            if (!Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtilKt.m129141b(nameResolver, r44.m126664A0()) + " has illegal multi-field value class representation").toString());
            }
            listM126677N0 = r44.m126677N0();
        }
        Intrinsics.m123812g(listM126677N0);
        List<ProtoBuf.Type> list3 = listM126677N0;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it.next()));
        }
        return new MultiFieldValueClassRepresentation(CollectionsKt.m123299B1(arrayList, arrayList2));
    }
}
