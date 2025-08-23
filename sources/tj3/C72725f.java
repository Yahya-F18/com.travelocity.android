package tj3;

import aj3.InterfaceC1135e0;
import ij3.InterfaceC34815d;
import sj3.InterfaceC68910f;

/* compiled from: AsExternalTypeSerializer.java */
/* renamed from: tj3.f */
/* loaded from: classes10.dex */
public class C72725f extends AbstractC72739t {

    /* renamed from: c */
    public final String f293625c;

    public C72725f(InterfaceC68910f interfaceC68910f, InterfaceC34815d interfaceC34815d, String str) {
        super(interfaceC68910f, interfaceC34815d);
        this.f293625c = str;
    }

    @Override // tj3.AbstractC72739t, sj3.AbstractC68912h
    /* renamed from: b */
    public String mo215320b() {
        return this.f293625c;
    }

    @Override // sj3.AbstractC68912h
    /* renamed from: c */
    public InterfaceC1135e0.a mo215321c() {
        return InterfaceC1135e0.a.EXTERNAL_PROPERTY;
    }

    @Override // sj3.AbstractC68912h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C72725f mo215319a(InterfaceC34815d interfaceC34815d) {
        return this.f293660b == interfaceC34815d ? this : new C72725f(this.f293659a, interfaceC34815d, this.f293625c);
    }
}
