package gj0;

import ej0.EnumC24936g;
import gj0.C30190b;
import java.util.Properties;
import lj0.C44054b;

/* compiled from: PropertiesConfigSource.java */
/* renamed from: gj0.c */
/* loaded from: classes17.dex */
public final class C30191c extends C30190b.b {

    /* renamed from: a */
    public final Properties f112830a;

    /* renamed from: b */
    public final boolean f112831b;

    @Override // gj0.C30190b.b
    /* renamed from: a */
    public String mo90115a(String str) {
        Properties properties = this.f112830a;
        if (this.f112831b) {
            str = C44054b.m138480b(str);
        }
        return properties.getProperty(str);
    }

    @Override // gj0.C30190b.b
    /* renamed from: c */
    public EnumC24936g mo90117c() {
        return EnumC24936g.JVM_PROP;
    }

    /* renamed from: d */
    public String m90118d() {
        return this.f112830a.getProperty("_dd.config.file.status");
    }
}
