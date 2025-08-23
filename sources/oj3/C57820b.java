package oj3;

import ij3.AbstractC34822k;
import ij3.AbstractC34825n;
import java.nio.file.Path;

/* compiled from: Java7HandlersImpl.java */
/* renamed from: oj3.b */
/* loaded from: classes10.dex */
public class C57820b extends AbstractC57819a {

    /* renamed from: b */
    public final Class<?> f229955b = Path.class;

    @Override // oj3.AbstractC57819a
    /* renamed from: a */
    public AbstractC34822k<?> mo180898a(Class<?> cls) {
        if (cls == this.f229955b) {
            return new C57823e();
        }
        return null;
    }

    @Override // oj3.AbstractC57819a
    /* renamed from: b */
    public AbstractC34825n<?> mo180899b(Class<?> cls) {
        if (this.f229955b.isAssignableFrom(cls)) {
            return new C57824f();
        }
        return null;
    }
}
