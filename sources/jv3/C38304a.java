package jv3;

import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* renamed from: jv3.a */
/* loaded from: classes11.dex */
public class C38304a implements DFS.Neighbors {

    /* renamed from: a */
    public static final C38304a f147997a = new C38304a();

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    /* renamed from: a */
    public Iterable mo114662a(Object obj) {
        return DescriptorUtilsKt.m128877g((ValueParameterDescriptor) obj);
    }
}
