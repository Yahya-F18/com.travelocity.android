package cj0;

import cj0.C8277a;
import cj0.C8278b;
import cj0.C8286j;
import fs3.InterfaceC27988c;
import hs3.InterfaceC32969b;
import hs3.InterfaceC32971d;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ti0.C72590a;
import zi0.C87435e;
import zi0.C87436f;
import zi0.C87452v;

/* compiled from: HttpCodec.java */
/* renamed from: cj0.h */
/* loaded from: classes17.dex */
public class C8284h {

    /* compiled from: HttpCodec.java */
    /* renamed from: cj0.h$a */
    public static class a implements c {

        /* renamed from: a */
        public final List<c> f42506a;

        public a(List<c> list) {
            this.f42506a = list;
        }

        @Override // cj0.C8284h.c
        /* renamed from: a */
        public InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b) {
            Iterator<c> it = this.f42506a.iterator();
            InterfaceC27988c interfaceC27988cMo33952a = null;
            while (it.hasNext() && ((interfaceC27988cMo33952a = it.next().mo33952a(interfaceC32969b)) == null || !(interfaceC27988cMo33952a instanceof C8281e))) {
            }
            return interfaceC27988cMo33952a;
        }
    }

    /* compiled from: HttpCodec.java */
    /* renamed from: cj0.h$b */
    public static class b implements d {

        /* renamed from: a */
        public final List<d> f42507a;

        public b(List<d> list) {
            this.f42507a = list;
        }

        @Override // cj0.C8284h.d
        /* renamed from: a */
        public void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d) {
            Iterator<d> it = this.f42507a.iterator();
            while (it.hasNext()) {
                it.next().mo33954a(c87435e, interfaceC32971d);
            }
        }
    }

    /* compiled from: HttpCodec.java */
    /* renamed from: cj0.h$c */
    public interface c {
        /* renamed from: a */
        InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b);
    }

    /* compiled from: HttpCodec.java */
    /* renamed from: cj0.h$d */
    public interface d {
        /* renamed from: a */
        void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d);
    }

    /* renamed from: a */
    public static c m33966a(C72590a c72590a, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (C72590a.a aVar : c72590a.m228750s()) {
            if (aVar == C72590a.a.DATADOG) {
                arrayList.add(new C8279c(map));
            } else if (aVar == C72590a.a.B3) {
                arrayList.add(new C8277a.a(map));
            } else if (aVar == C72590a.a.B3MULTI) {
                arrayList.add(new C8278b.a(map));
            } else if (aVar == C72590a.a.TRACECONTEXT) {
                arrayList.add(new C8286j.a(map));
            } else if (aVar == C72590a.a.HAYSTACK) {
                arrayList.add(new C8282f(map));
            }
        }
        return new a(arrayList);
    }

    /* renamed from: b */
    public static d m33967b(C72590a c72590a) {
        ArrayList arrayList = new ArrayList();
        for (C72590a.a aVar : c72590a.m228751t()) {
            if (aVar == C72590a.a.DATADOG) {
                arrayList.add(new C8280d());
            } else if (aVar == C72590a.a.B3) {
                arrayList.add(new C8277a.b());
            } else if (aVar == C72590a.a.B3MULTI) {
                arrayList.add(new C8278b.b());
            } else if (aVar == C72590a.a.TRACECONTEXT) {
                arrayList.add(new C8286j.b());
            } else if (aVar == C72590a.a.HAYSTACK) {
                arrayList.add(new C8283g());
            }
        }
        return new b(arrayList);
    }

    /* renamed from: c */
    public static String m33968c(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: d */
    public static String m33969d(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: e */
    public static BigInteger m33970e(String str, int i14) throws IllegalArgumentException {
        C87452v c87452v = new C87452v(str, i14);
        if (c87452v.compareTo(C87436f.f362040u) >= 0 && c87452v.compareTo(C87436f.f362038s) <= 0) {
            return c87452v;
        }
        throw new IllegalArgumentException("ID out of range, must be between 0 and 2^128-1, got: " + str);
    }

    /* renamed from: f */
    public static BigInteger m33971f(String str, int i14) throws IllegalArgumentException {
        C87452v c87452v = new C87452v(str, i14);
        if (c87452v.compareTo(C87436f.f362040u) >= 0 && c87452v.compareTo(C87436f.f362039t) <= 0) {
            return c87452v;
        }
        throw new IllegalArgumentException("ID out of range, must be between 0 and 2^64-1, got: " + str);
    }
}
