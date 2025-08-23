package kj3;

import java.io.Serializable;

/* compiled from: CoercionConfig.java */
/* renamed from: kj3.c */
/* loaded from: classes10.dex */
public class C40597c implements Serializable {

    /* renamed from: f */
    public static final int f158024f = EnumC40599e.values().length;
    private static final long serialVersionUID = 1;

    /* renamed from: e */
    public final EnumC40596b[] f158026e = new EnumC40596b[f158024f];

    /* renamed from: d */
    public Boolean f158025d = null;

    /* renamed from: a */
    public EnumC40596b m121938a(EnumC40599e enumC40599e) {
        return this.f158026e[enumC40599e.ordinal()];
    }

    /* renamed from: b */
    public Boolean m121939b() {
        return this.f158025d;
    }
}
