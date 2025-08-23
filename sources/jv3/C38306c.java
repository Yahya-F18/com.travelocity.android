package jv3;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* renamed from: jv3.c */
/* loaded from: classes11.dex */
public class C38306c implements DFS.Neighbors {

    /* renamed from: a */
    public final boolean f147999a;

    public C38306c(boolean z14) {
        this.f147999a = z14;
    }

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    /* renamed from: a */
    public Iterable mo114662a(Object obj) {
        return DescriptorUtilsKt.m128880j(this.f147999a, (CallableMemberDescriptor) obj);
    }
}
