package tu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: tu3.c */
/* loaded from: classes11.dex */
public class C74184c implements Function1 {

    /* renamed from: d */
    public final AbstractTypeAliasDescriptor f299779d;

    public C74184c(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor) {
        this.f299779d = abstractTypeAliasDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeAliasDescriptor.m125041N0(this.f299779d, (KotlinTypeRefiner) obj);
    }
}
