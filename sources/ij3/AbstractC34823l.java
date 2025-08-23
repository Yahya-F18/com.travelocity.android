package ij3;

import ak3.C1263h;
import bj3.InterfaceC6667r;
import com.expedia.p125lx.common.MapConstants;
import ij3.InterfaceC34824m;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import vj3.EnumC77875m;

/* compiled from: JsonNode.java */
/* renamed from: ij3.l */
/* loaded from: classes10.dex */
public abstract class AbstractC34823l extends InterfaceC34824m.a implements InterfaceC6667r, Iterable<AbstractC34823l> {
    /* renamed from: A */
    public final boolean m104063A() {
        return mo104074v() == EnumC77875m.NUMBER;
    }

    /* renamed from: B */
    public final boolean m104064B() {
        return mo104074v() == EnumC77875m.POJO;
    }

    /* renamed from: C */
    public Number mo104065C() {
        return null;
    }

    /* renamed from: D */
    public String mo104066D() {
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator<AbstractC34823l> iterator() {
        return mo104072t();
    }

    /* renamed from: n */
    public abstract String mo104067n();

    /* renamed from: o */
    public BigInteger mo104068o() {
        return BigInteger.ZERO;
    }

    /* renamed from: p */
    public byte[] mo104069p() throws IOException {
        return null;
    }

    /* renamed from: q */
    public BigDecimal mo104070q() {
        return BigDecimal.ZERO;
    }

    /* renamed from: s */
    public double mo104071s() {
        return MapConstants.DEFAULT_COORDINATE;
    }

    /* renamed from: t */
    public Iterator<AbstractC34823l> mo104072t() {
        return C1263h.m3906n();
    }

    /* renamed from: u */
    public AbstractC34823l mo104073u(String str) {
        return null;
    }

    /* renamed from: v */
    public abstract EnumC77875m mo104074v();

    /* renamed from: w */
    public boolean mo104075w() {
        return false;
    }

    /* renamed from: y */
    public final boolean m104076y() {
        return mo104074v() == EnumC77875m.BINARY;
    }
}
