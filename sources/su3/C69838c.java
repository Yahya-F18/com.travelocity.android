package su3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* renamed from: su3.c */
/* loaded from: classes11.dex */
public class C69838c implements Function1 {

    /* renamed from: d */
    public final FqName f279708d;

    public C69838c(FqName fqName) {
        this.f279708d = fqName;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return CompositeAnnotations.m125021k(this.f279708d, (Annotations) obj);
    }
}
