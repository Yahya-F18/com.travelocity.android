package ou3;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt;

/* renamed from: ou3.c */
/* loaded from: classes11.dex */
public class C58405c implements InvocationHandler {

    /* renamed from: a */
    public final Class f232378a;

    /* renamed from: b */
    public final Map f232379b;

    /* renamed from: c */
    public final Lazy f232380c;

    /* renamed from: d */
    public final Lazy f232381d;

    /* renamed from: e */
    public final List f232382e;

    public C58405c(Class cls, Map map, Lazy lazy, Lazy lazy2, List list) {
        this.f232378a = cls;
        this.f232379b = map;
        this.f232380c = lazy;
        this.f232381d = lazy2;
        this.f232382e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AnnotationConstructorCallerKt.m124426o(this.f232378a, this.f232379b, this.f232380c, this.f232381d, this.f232382e, obj, method, objArr);
    }
}
