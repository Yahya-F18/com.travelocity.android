package fv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

/* renamed from: fv3.n */
/* loaded from: classes11.dex */
public class C28106n implements Function1 {

    /* renamed from: d */
    public final DescriptorRendererImpl f104195d;

    public C28106n(DescriptorRendererImpl descriptorRendererImpl) {
        this.f104195d = descriptorRendererImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorRendererImpl.m128324s0(this.f104195d, (TypeProjection) obj);
    }
}
