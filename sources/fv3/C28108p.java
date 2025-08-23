package fv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* renamed from: fv3.p */
/* loaded from: classes11.dex */
public class C28108p implements Function1 {

    /* renamed from: d */
    public final DescriptorRendererImpl f104197d;

    public C28108p(DescriptorRendererImpl descriptorRendererImpl) {
        this.f104197d = descriptorRendererImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorRendererImpl.m128323q2(this.f104197d, (KotlinType) obj);
    }
}
