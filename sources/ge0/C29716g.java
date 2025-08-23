package ge0;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import ee0.InterfaceC24630u;
import ge0.InterfaceC29717h;
import xe0.C82584h;

/* compiled from: LruResourceCache.java */
/* renamed from: ge0.g */
/* loaded from: classes17.dex */
public class C29716g extends C82584h<InterfaceC8013e, InterfaceC24630u<?>> implements InterfaceC29717h {

    /* renamed from: e */
    public InterfaceC29717h.a f110863e;

    public C29716g(long j14) {
        super(j14);
    }

    @Override // ge0.InterfaceC29717h
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo88600a(int i14) {
        if (i14 >= 40) {
            m260863b();
        } else if (i14 >= 20 || i14 == 15) {
            m260869m(m260866h() / 2);
        }
    }

    @Override // ge0.InterfaceC29717h
    /* renamed from: c */
    public void mo88601c(@NonNull InterfaceC29717h.a aVar) {
        this.f110863e = aVar;
    }

    @Override // ge0.InterfaceC29717h
    /* renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC24630u mo88602d(@NonNull InterfaceC8013e interfaceC8013e, InterfaceC24630u interfaceC24630u) {
        return (InterfaceC24630u) super.m260867k(interfaceC8013e, interfaceC24630u);
    }

    @Override // ge0.InterfaceC29717h
    /* renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC24630u mo88603e(@NonNull InterfaceC8013e interfaceC8013e) {
        return (InterfaceC24630u) super.m260868l(interfaceC8013e);
    }

    @Override // xe0.C82584h
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int mo88604i(InterfaceC24630u<?> interfaceC24630u) {
        return interfaceC24630u == null ? super.mo88604i(null) : interfaceC24630u.getSize();
    }

    @Override // xe0.C82584h
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo88605j(@NonNull InterfaceC8013e interfaceC8013e, InterfaceC24630u<?> interfaceC24630u) {
        InterfaceC29717h.a aVar = this.f110863e;
        if (aVar == null || interfaceC24630u == null) {
            return;
        }
        aVar.mo72794c(interfaceC24630u);
    }
}
