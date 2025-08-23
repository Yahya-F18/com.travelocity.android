package nu3;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;

/* renamed from: nu3.o0 */
/* loaded from: classes11.dex */
public class C56231o0 implements Comparator {

    /* renamed from: d */
    public final Function2 f223104d;

    public C56231o0(Function2 function2) {
        this.f223104d = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.m124199D(this.f223104d, obj, obj2);
    }
}
