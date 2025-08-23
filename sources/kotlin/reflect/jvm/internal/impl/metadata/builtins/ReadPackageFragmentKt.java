package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import org.jetbrains.annotations.NotNull;

/* compiled from: readPackageFragment.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReadPackageFragmentKt {
    @NotNull
    /* renamed from: a */
    public static final Pair<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> m127587a(@NotNull InputStream inputStream) {
        ProtoBuf.PackageFragment packageFragmentM127054S;
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        try {
            BuiltInsBinaryVersion builtInsBinaryVersionM127585a = BuiltInsBinaryVersion.f162652g.m127585a(inputStream);
            if (builtInsBinaryVersionM127585a.m127584h()) {
                ExtensionRegistryLite extensionRegistryLiteM128103d = ExtensionRegistryLite.m128103d();
                BuiltInsProtoBuf.m127586a(extensionRegistryLiteM128103d);
                packageFragmentM127054S = ProtoBuf.PackageFragment.m127054S(inputStream, extensionRegistryLiteM128103d);
            } else {
                packageFragmentM127054S = null;
            }
            Pair<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> pairM122991a = TuplesKt.m122991a(packageFragmentM127054S, builtInsBinaryVersionM127585a);
            CloseableKt.m123703a(inputStream, null);
            return pairM122991a;
        } finally {
        }
    }
}
