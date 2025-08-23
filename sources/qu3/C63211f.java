package qu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* renamed from: qu3.f */
/* loaded from: classes11.dex */
public class C63211f implements Function0 {

    /* renamed from: d */
    public final JvmBuiltInsCustomizer f252063d;

    /* renamed from: e */
    public final StorageManager f252064e;

    public C63211f(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, StorageManager storageManager) {
        this.f252063d = jvmBuiltInsCustomizer;
        this.f252064e = storageManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInsCustomizer.m124765o(this.f252063d, this.f252064e);
    }
}
