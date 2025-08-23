package px3;

import java.math.BigInteger;
import java.util.Arrays;
import qx3.C63371c;
import qx3.C63372d;
import qx3.C63373e;
import qx3.C63374f;
import qx3.C63375g;
import qx3.C63376h;
import qx3.C63377i;
import qx3.C63378j;
import qx3.C63379k;
import qx3.C63380l;

/* compiled from: ValueFactory.java */
/* renamed from: px3.v */
/* loaded from: classes11.dex */
public final class C61562v {
    /* renamed from: a */
    public static InterfaceC61546f m192257a(InterfaceC61561u[] interfaceC61561uArr, boolean z14) {
        return interfaceC61561uArr.length == 0 ? C63371c.m197077Y() : z14 ? new C63371c(interfaceC61561uArr) : new C63371c((InterfaceC61561u[]) Arrays.copyOf(interfaceC61561uArr, interfaceC61561uArr.length));
    }

    /* renamed from: b */
    public static InterfaceC61547g m192258b(byte[] bArr, boolean z14) {
        return z14 ? new C63373e(bArr) : new C63373e(Arrays.copyOf(bArr, bArr.length));
    }

    /* renamed from: c */
    public static InterfaceC61548h m192259c(boolean z14) {
        return z14 ? C63374f.f252597e : C63374f.f252598f;
    }

    /* renamed from: d */
    public static InterfaceC61549i m192260d(byte b14, byte[] bArr) {
        return new C63376h(b14, bArr);
    }

    /* renamed from: e */
    public static InterfaceC61550j m192261e(double d14) {
        return new C63375g(d14);
    }

    /* renamed from: f */
    public static InterfaceC61551k m192262f(long j14) {
        return new C63377i(j14);
    }

    /* renamed from: g */
    public static InterfaceC61551k m192263g(BigInteger bigInteger) {
        return new C63372d(bigInteger);
    }

    /* renamed from: h */
    public static InterfaceC61552l m192264h(InterfaceC61561u[] interfaceC61561uArr, boolean z14) {
        return interfaceC61561uArr.length == 0 ? C63378j.m197081Z() : z14 ? new C63378j(interfaceC61561uArr) : new C63378j((InterfaceC61561u[]) Arrays.copyOf(interfaceC61561uArr, interfaceC61561uArr.length));
    }

    /* renamed from: i */
    public static InterfaceC61553m m192265i() {
        return C63379k.m197083X();
    }

    /* renamed from: j */
    public static InterfaceC61554n m192266j(String str) {
        return new C63380l(str);
    }

    /* renamed from: k */
    public static InterfaceC61554n m192267k(byte[] bArr, boolean z14) {
        return z14 ? new C63380l(bArr) : new C63380l(Arrays.copyOf(bArr, bArr.length));
    }
}
