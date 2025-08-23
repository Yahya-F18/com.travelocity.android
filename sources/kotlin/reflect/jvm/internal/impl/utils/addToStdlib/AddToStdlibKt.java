package kotlin.reflect.jvm.internal.impl.utils.addToStdlib;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: addToStdlib.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AddToStdlibKt {

    /* renamed from: a */
    @NotNull
    public static final ConcurrentHashMap<Function0<?>, Object> f164198a = new ConcurrentHashMap<>();

    @NotNull
    /* renamed from: a */
    public static final Void m130078a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        throw new IllegalStateException(message.toString());
    }

    /* renamed from: b */
    public static /* synthetic */ Void m130079b(String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "should not be called";
        }
        return m130078a(str);
    }
}
