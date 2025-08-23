package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.C41405k;

/* compiled from: ReflectKotlinClassFinder.kt */
/* loaded from: classes11.dex */
public final class ReflectKotlinClassFinderKt {
    /* renamed from: b */
    public static final String m125331b(ClassId classId) {
        String strM127853b = classId.m127844g().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        String strM130406I = C41405k.m130406I(strM127853b, '.', '$', false, 4, null);
        if (classId.m127843f().m127855d()) {
            return strM130406I;
        }
        return classId.m127843f() + '.' + strM130406I;
    }
}
