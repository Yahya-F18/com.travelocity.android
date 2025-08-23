package mj3;

import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import java.io.IOException;

/* compiled from: ErrorThrowingDeserializer.java */
/* renamed from: mj3.f */
/* loaded from: classes10.dex */
public class C52354f extends AbstractC34822k<Object> {

    /* renamed from: d */
    public final Error f209675d;

    public C52354f(NoClassDefFoundError noClassDefFoundError) {
        this.f209675d = noClassDefFoundError;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        throw this.f209675d;
    }
}
