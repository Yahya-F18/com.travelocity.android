package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: javaTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaTypesKt {
    /* renamed from: a */
    public static final boolean m126077a(JavaType javaType) {
        JavaWildcardType javaWildcardType = javaType instanceof JavaWildcardType ? (JavaWildcardType) javaType : null;
        return (javaWildcardType == null || javaWildcardType.mo125460q() == null || javaWildcardType.mo125457M()) ? false : true;
    }
}
