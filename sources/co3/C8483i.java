package co3;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import zn3.C88077c;
import zn3.InterfaceC88081g;

/* compiled from: ProtobufValueEncoderContext.java */
/* renamed from: co3.i */
/* loaded from: classes10.dex */
public class C8483i implements InterfaceC88081g {

    /* renamed from: a */
    public boolean f43203a = false;

    /* renamed from: b */
    public boolean f43204b = false;

    /* renamed from: c */
    public C88077c f43205c;

    /* renamed from: d */
    public final C8480f f43206d;

    public C8483i(C8480f c8480f) {
        this.f43206d = c8480f;
    }

    /* renamed from: a */
    public final void m34497a() {
        if (this.f43203a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f43203a = true;
    }

    /* renamed from: b */
    public void m34498b(C88077c c88077c, boolean z14) {
        this.f43203a = false;
        this.f43205c = c88077c;
        this.f43204b = z14;
    }

    @Override // zn3.InterfaceC88081g
    @NonNull
    /* renamed from: f */
    public InterfaceC88081g mo29349f(String str) throws IOException {
        m34497a();
        this.f43206d.m34483o(this.f43205c, str, this.f43204b);
        return this;
    }

    @Override // zn3.InterfaceC88081g
    @NonNull
    /* renamed from: g */
    public InterfaceC88081g mo29350g(boolean z14) throws IOException {
        m34497a();
        this.f43206d.m34480l(this.f43205c, z14, this.f43204b);
        return this;
    }
}
