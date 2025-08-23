package kotlin.reflect.jvm.internal.impl.platform;

import io.ably.lib.util.AgentHeaderCreator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: platformUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class PlatformUtilKt {
    @NotNull
    /* renamed from: a */
    public static final String m127930a(@NotNull TargetPlatform targetPlatform) {
        Intrinsics.checkNotNullParameter(targetPlatform, "<this>");
        return CollectionsKt.m123302E0(targetPlatform.m127934j(), AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, null, 62, null);
    }
}
