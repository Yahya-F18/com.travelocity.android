package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.ClassDeclaredMemberIndex;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;

/* renamed from: zu3.a */
/* loaded from: classes11.dex */
public class C88587a implements Function1 {

    /* renamed from: d */
    public final ClassDeclaredMemberIndex f366591d;

    public C88587a(ClassDeclaredMemberIndex classDeclaredMemberIndex) {
        this.f366591d = classDeclaredMemberIndex;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(ClassDeclaredMemberIndex.m125801h(this.f366591d, (JavaMethod) obj));
    }
}
