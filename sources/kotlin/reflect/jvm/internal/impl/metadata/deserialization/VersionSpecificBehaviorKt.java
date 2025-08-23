package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: versionSpecificBehavior.kt */
/* loaded from: classes11.dex */
public final class VersionSpecificBehaviorKt {
    /* renamed from: a */
    public static final boolean m127637a(@NotNull BinaryVersion version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return (version.m127588a() == 1 && version.m127589b() >= 4) || version.m127588a() > 1;
    }

    /* renamed from: b */
    public static final boolean m127638b(@NotNull BinaryVersion version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return m127637a(version);
    }
}
