package fj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import com.fasterxml.jackson.core.JsonParseException;
import java.util.HashSet;

/* compiled from: DupDetector.java */
/* renamed from: fj3.b */
/* loaded from: classes9.dex */
public class C27359b {

    /* renamed from: a */
    public final Object f100611a;

    /* renamed from: b */
    public String f100612b;

    /* renamed from: c */
    public String f100613c;

    /* renamed from: d */
    public HashSet<String> f100614d;

    public C27359b(Object obj) {
        this.f100611a = obj;
    }

    /* renamed from: e */
    public static C27359b m81324e(AbstractC6655f abstractC6655f) {
        return new C27359b(abstractC6655f);
    }

    /* renamed from: f */
    public static C27359b m81325f(AbstractC6657h abstractC6657h) {
        return new C27359b(abstractC6657h);
    }

    /* renamed from: a */
    public C27359b m81326a() {
        return new C27359b(this.f100611a);
    }

    /* renamed from: b */
    public Object m81327b() {
        return this.f100611a;
    }

    /* renamed from: c */
    public boolean m81328c(String str) throws JsonParseException {
        String str2 = this.f100612b;
        if (str2 == null) {
            this.f100612b = str;
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String str3 = this.f100613c;
        if (str3 == null) {
            this.f100613c = str;
            return false;
        }
        if (str.equals(str3)) {
            return true;
        }
        if (this.f100614d == null) {
            HashSet<String> hashSet = new HashSet<>(16);
            this.f100614d = hashSet;
            hashSet.add(this.f100612b);
            this.f100614d.add(this.f100613c);
        }
        return !this.f100614d.add(str);
    }

    /* renamed from: d */
    public void m81329d() {
        this.f100612b = null;
        this.f100613c = null;
        this.f100614d = null;
    }
}
