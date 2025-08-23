package wu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStatesImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* renamed from: wu3.h */
/* loaded from: classes11.dex */
public class C80957h implements Function1 {

    /* renamed from: d */
    public final NullabilityAnnotationStatesImpl f334418d;

    public C80957h(NullabilityAnnotationStatesImpl nullabilityAnnotationStatesImpl) {
        this.f334418d = nullabilityAnnotationStatesImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return NullabilityAnnotationStatesImpl.m125618c(this.f334418d, (FqName) obj);
    }
}
