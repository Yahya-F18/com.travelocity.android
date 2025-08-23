package p308i3;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: LocaleListPlatformWrapper.java */
/* renamed from: i3.j */
/* loaded from: classes.dex */
public final class C33552j implements InterfaceC33551i {

    /* renamed from: a */
    public final LocaleList f126728a;

    public C33552j(Object obj) {
        this.f126728a = (LocaleList) obj;
    }

    @Override // p308i3.InterfaceC33551i
    /* renamed from: a */
    public String mo99673a() {
        return this.f126728a.toLanguageTags();
    }

    @Override // p308i3.InterfaceC33551i
    /* renamed from: b */
    public Object mo99674b() {
        return this.f126728a;
    }

    public boolean equals(Object obj) {
        return this.f126728a.equals(((InterfaceC33551i) obj).mo99674b());
    }

    @Override // p308i3.InterfaceC33551i
    public Locale get(int i14) {
        return this.f126728a.get(i14);
    }

    public int hashCode() {
        return this.f126728a.hashCode();
    }

    @Override // p308i3.InterfaceC33551i
    public boolean isEmpty() {
        return this.f126728a.isEmpty();
    }

    @Override // p308i3.InterfaceC33551i
    public int size() {
        return this.f126728a.size();
    }

    public String toString() {
        return this.f126728a.toString();
    }
}
