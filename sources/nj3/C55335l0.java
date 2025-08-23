package nj3;

import ak3.C1280y;
import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import java.io.IOException;
import jj3.InterfaceC37005a;
import zj3.EnumC87919f;

/* compiled from: TokenBufferDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.l0 */
/* loaded from: classes10.dex */
public class C55335l0 extends AbstractC55323f0<C1280y> {
    private static final long serialVersionUID = 1;

    public C55335l0() {
        super((Class<?>) C1280y.class);
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Untyped;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public C1280y deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC34818g.m104011y(abstractC6657h).m4062O1(abstractC6657h, abstractC34818g);
    }
}
