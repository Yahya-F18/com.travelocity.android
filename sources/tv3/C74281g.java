package tv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;

/* renamed from: tv3.g */
/* loaded from: classes11.dex */
public class C74281g implements Function1 {

    /* renamed from: d */
    public final TypeRegistry f300140d;

    public C74281g(TypeRegistry typeRegistry) {
        this.f300140d = typeRegistry;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(TypeRegistry.m130010f(this.f300140d, (String) obj));
    }
}
