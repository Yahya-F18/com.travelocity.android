package kx3;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: HandshakedataImpl1.java */
/* renamed from: kx3.g */
/* loaded from: classes11.dex */
public class C42360g implements InterfaceC42356c {

    /* renamed from: a */
    public byte[] f168070a;

    /* renamed from: b */
    public TreeMap<String, String> f168071b = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // kx3.InterfaceC42359f
    /* renamed from: d */
    public String mo133460d(String str) {
        String str2 = this.f168071b.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // kx3.InterfaceC42359f
    /* renamed from: e */
    public boolean mo133461e(String str) {
        return this.f168071b.containsKey(str);
    }

    @Override // kx3.InterfaceC42359f
    /* renamed from: g */
    public Iterator<String> mo133462g() {
        return Collections.unmodifiableSet(this.f168071b.keySet()).iterator();
    }

    @Override // kx3.InterfaceC42359f
    public byte[] getContent() {
        return this.f168070a;
    }

    @Override // kx3.InterfaceC42356c
    public void put(String str, String str2) {
        this.f168071b.put(str, str2);
    }
}
