package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts;

/* renamed from: bv3.a */
/* loaded from: classes11.dex */
public class C7058a implements Function1 {

    /* renamed from: d */
    public final AbstractSignatureParts f36914d;

    /* renamed from: e */
    public final AbstractSignatureParts.C41192a f36915e;

    public C7058a(AbstractSignatureParts abstractSignatureParts, AbstractSignatureParts.C41192a c41192a) {
        this.f36914d = abstractSignatureParts;
        this.f36915e = c41192a;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(AbstractSignatureParts.m126084i(this.f36914d, this.f36915e, obj));
    }
}
