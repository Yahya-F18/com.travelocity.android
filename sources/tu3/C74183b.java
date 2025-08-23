package tu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* renamed from: tu3.b */
/* loaded from: classes11.dex */
public class C74183b implements Function1 {

    /* renamed from: d */
    public final AbstractTypeAliasDescriptor f299778d;

    public C74183b(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor) {
        this.f299778d = abstractTypeAliasDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeAliasDescriptor.m125043T0(this.f299778d, (UnwrappedType) obj);
    }
}
