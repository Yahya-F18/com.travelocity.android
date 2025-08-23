package ee0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8012d;
import ge0.InterfaceC29710a;
import java.io.File;

/* compiled from: DataCacheWriter.java */
/* renamed from: ee0.e */
/* loaded from: classes17.dex */
public class C24614e<DataType> implements InterfaceC29710a.b {

    /* renamed from: a */
    public final InterfaceC8012d<DataType> f87756a;

    /* renamed from: b */
    public final DataType f87757b;

    /* renamed from: c */
    public final C8015g f87758c;

    public C24614e(InterfaceC8012d<DataType> interfaceC8012d, DataType datatype, C8015g c8015g) {
        this.f87756a = interfaceC8012d;
        this.f87757b = datatype;
        this.f87758c = c8015g;
    }

    @Override // ge0.InterfaceC29710a.b
    /* renamed from: a */
    public boolean mo72714a(@NonNull File file) {
        return this.f87756a.mo33009b(this.f87757b, file, this.f87758c);
    }
}
