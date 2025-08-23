package qu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* renamed from: qu3.a */
/* loaded from: classes11.dex */
public class C63206a implements Function0 {

    /* renamed from: d */
    public final JvmBuiltInClassDescriptorFactory f252055d;

    /* renamed from: e */
    public final StorageManager f252056e;

    public C63206a(JvmBuiltInClassDescriptorFactory jvmBuiltInClassDescriptorFactory, StorageManager storageManager) {
        this.f252055d = jvmBuiltInClassDescriptorFactory;
        this.f252056e = storageManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInClassDescriptorFactory.m124736h(this.f252055d, this.f252056e);
    }
}
