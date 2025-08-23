package nj3;

import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;
import lj3.AbstractC44150w;
import lj3.InterfaceC44145r;
import sj3.AbstractC68909e;

/* compiled from: ArrayBlockingQueueDeserializer.java */
/* renamed from: nj3.a */
/* loaded from: classes10.dex */
public class C55312a extends C55326h {
    private static final long serialVersionUID = 1;

    public C55312a(AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e, AbstractC44150w abstractC44150w) {
        super(abstractC34821j, abstractC34822k, abstractC68909e, abstractC44150w);
    }

    @Override // nj3.C55326h
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public C55312a mo172110D0(AbstractC34822k<?> abstractC34822k, AbstractC34822k<?> abstractC34822k2, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r, Boolean bool) {
        return new C55312a(this.f219068h, abstractC34822k2, abstractC68909e, this.f219055n, abstractC34822k, interfaceC44145r, bool);
    }

    @Override // nj3.C55326h, nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    @Override // nj3.C55326h
    /* renamed from: v0 */
    public Collection<Object> mo172112v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<Object> collection) throws IOException {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        Collection<Object> collectionMo172112v0 = super.mo172112v0(abstractC6657h, abstractC34818g, collection);
        return collectionMo172112v0.isEmpty() ? new ArrayBlockingQueue(1, false) : new ArrayBlockingQueue(collectionMo172112v0.size(), false, collectionMo172112v0);
    }

    @Override // nj3.C55326h
    /* renamed from: z0 */
    public Collection<Object> mo172113z0(AbstractC34818g abstractC34818g) throws IOException {
        return null;
    }

    public C55312a(AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e, AbstractC44150w abstractC44150w, AbstractC34822k<Object> abstractC34822k2, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(abstractC34821j, abstractC34822k, abstractC68909e, abstractC44150w, abstractC34822k2, interfaceC44145r, bool);
    }
}
