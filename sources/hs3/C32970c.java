package hs3;

import java.util.Iterator;
import java.util.Map;

/* compiled from: TextMapExtractAdapter.java */
/* renamed from: hs3.c */
/* loaded from: classes11.dex */
public class C32970c implements InterfaceC32969b {

    /* renamed from: d */
    public final Map<String, String> f124298d;

    public C32970c(Map<String, String> map) {
        this.f124298d = map;
    }

    @Override // hs3.InterfaceC32969b, java.lang.Iterable
    public Iterator<Map.Entry<String, String>> iterator() {
        return this.f124298d.entrySet().iterator();
    }
}
