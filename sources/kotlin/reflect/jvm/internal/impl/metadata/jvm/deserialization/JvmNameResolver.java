package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.List;
import java.util.Set;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmNameResolver.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmNameResolver extends JvmNameResolverBase {

    /* renamed from: h */
    @NotNull
    public final JvmProtoBuf.StringTableTypes f162833h;

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmNameResolver(@NotNull JvmProtoBuf.StringTableTypes types, @NotNull String[] strings) {
        Set setV1;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(strings, "strings");
        List<Integer> listM127738t = types.m127738t();
        if (listM127738t.isEmpty()) {
            setV1 = C41081x.m123629e();
        } else {
            Intrinsics.m123812g(listM127738t);
            setV1 = CollectionsKt.m123362v1(listM127738t);
        }
        List<JvmProtoBuf.StringTableTypes.Record> listM127739u = types.m127739u();
        Intrinsics.checkNotNullExpressionValue(listM127739u, "getRecordList(...)");
        super(strings, setV1, JvmNameResolverKt.m127822a(listM127739u));
        this.f162833h = types;
    }
}
