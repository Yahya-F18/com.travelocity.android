package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeTable.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeTable {

    /* renamed from: a */
    @NotNull
    public final List<ProtoBuf.Type> f162721a;

    public TypeTable(@NotNull ProtoBuf.TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf.Type> listM127461w = typeTable.m127461w();
        if (typeTable.m127462x()) {
            int iM127458t = typeTable.m127458t();
            List<ProtoBuf.Type> listM127461w2 = typeTable.m127461w();
            Intrinsics.checkNotNullExpressionValue(listM127461w2, "getTypeList(...)");
            List<ProtoBuf.Type> list = listM127461w2;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                ProtoBuf.Type typeBuild = (ProtoBuf.Type) obj;
                if (i14 >= iM127458t) {
                    typeBuild = typeBuild.toBuilder().m127329G(true).build();
                }
                arrayList.add(typeBuild);
                i14 = i15;
            }
            listM127461w = arrayList;
        }
        Intrinsics.checkNotNullExpressionValue(listM127461w, "run(...)");
        this.f162721a = listM127461w;
    }

    @NotNull
    /* renamed from: a */
    public final ProtoBuf.Type m127633a(int i14) {
        return this.f162721a.get(i14);
    }
}
