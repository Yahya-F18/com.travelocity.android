package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstUtil.kt */
/* loaded from: classes11.dex */
public final class ConstUtil {

    /* renamed from: a */
    @NotNull
    public static final ConstUtil f160979a = new ConstUtil();

    private ConstUtil() {
    }

    @JvmStatic
    /* renamed from: a */
    public static final boolean m124829a(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ConstUtilKt.m124830a(type);
    }
}
