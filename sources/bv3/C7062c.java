package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* renamed from: bv3.c */
/* loaded from: classes11.dex */
public class C7062c implements Function1 {

    /* renamed from: d */
    public final AbstractSignatureParts f36920d;

    /* renamed from: e */
    public final TypeSystemContext f36921e;

    public C7062c(AbstractSignatureParts abstractSignatureParts, TypeSystemContext typeSystemContext) {
        this.f36920d = abstractSignatureParts;
        this.f36921e = typeSystemContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractSignatureParts.m126079I(this.f36920d, this.f36921e, (AbstractSignatureParts.C41192a) obj);
    }
}
