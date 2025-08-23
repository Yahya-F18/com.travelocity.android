package tj3;

import aj3.InterfaceC1135e0;
import ij3.InterfaceC34815d;
import sj3.InterfaceC68910f;

/* compiled from: AsPropertyTypeSerializer.java */
/* renamed from: tj3.h */
/* loaded from: classes10.dex */
public class C72727h extends C72721b {

    /* renamed from: c */
    public final String f293628c;

    public C72727h(InterfaceC68910f interfaceC68910f, InterfaceC34815d interfaceC34815d, String str) {
        super(interfaceC68910f, interfaceC34815d);
        this.f293628c = str;
    }

    @Override // tj3.AbstractC72739t, sj3.AbstractC68912h
    /* renamed from: b */
    public String mo215320b() {
        return this.f293628c;
    }

    @Override // tj3.C72721b, sj3.AbstractC68912h
    /* renamed from: c */
    public InterfaceC1135e0.a mo215321c() {
        return InterfaceC1135e0.a.PROPERTY;
    }

    @Override // tj3.C72721b
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C72727h mo215319a(InterfaceC34815d interfaceC34815d) {
        return this.f293660b == interfaceC34815d ? this : new C72727h(this.f293659a, interfaceC34815d, this.f293628c);
    }
}
