package qu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* renamed from: qu3.j */
/* loaded from: classes11.dex */
public class C63215j implements Function1 {

    /* renamed from: d */
    public final Name f252068d;

    public C63215j(Name name) {
        this.f252068d = name;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmBuiltInsCustomizer.m124770x(this.f252068d, (MemberScope) obj);
    }
}
