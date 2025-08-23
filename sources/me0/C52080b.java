package me0;

import androidx.annotation.NonNull;
import ee0.InterfaceC24630u;
import xe0.C82587k;

/* compiled from: BytesResource.java */
/* renamed from: me0.b */
/* loaded from: classes17.dex */
public class C52080b implements InterfaceC24630u<byte[]> {

    /* renamed from: d */
    public final byte[] f208394d;

    public C52080b(byte[] bArr) {
        this.f208394d = (byte[]) C82587k.m260876d(bArr);
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<byte[]> mo72831b() {
        return byte[].class;
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f208394d;
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return this.f208394d.length;
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public void mo72830a() {
    }
}
