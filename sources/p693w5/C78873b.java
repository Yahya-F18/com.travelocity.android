package p693w5;

import p664v6.AbstractC77301j;
import p664v6.InterfaceC77302k;
import p664v6.InterfaceC77309r;

/* compiled from: DelegatingSubtitleDecoder.java */
/* renamed from: w5.b */
/* loaded from: classes.dex */
public final class C78873b extends AbstractC77301j {

    /* renamed from: p */
    public final InterfaceC77309r f323634p;

    public C78873b(String str, InterfaceC77309r interfaceC77309r) {
        super(str);
        this.f323634p = interfaceC77309r;
    }

    @Override // p664v6.AbstractC77301j
    /* renamed from: B */
    public InterfaceC77302k mo242592B(byte[] bArr, int i14, boolean z14) {
        if (z14) {
            this.f323634p.reset();
        }
        return this.f323634p.mo27144c(bArr, 0, i14);
    }
}
