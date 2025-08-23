package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementInfo;

/* renamed from: bv3.b */
/* loaded from: classes11.dex */
public class C7060b implements Function1 {

    /* renamed from: d */
    public final TypeEnhancementInfo f36917d;

    /* renamed from: e */
    public final JavaTypeQualifiers[] f36918e;

    public C7060b(TypeEnhancementInfo typeEnhancementInfo, JavaTypeQualifiers[] javaTypeQualifiersArr) {
        this.f36917d = typeEnhancementInfo;
        this.f36918e = javaTypeQualifiersArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractSignatureParts.m126083e(this.f36917d, this.f36918e, ((Number) obj).intValue());
    }
}
