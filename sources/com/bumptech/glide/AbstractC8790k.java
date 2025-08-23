package com.bumptech.glide;

import com.bumptech.glide.AbstractC8790k;
import ve0.C77715a;
import ve0.InterfaceC77717c;
import xe0.C82588l;

/* compiled from: TransitionOptions.java */
/* renamed from: com.bumptech.glide.k */
/* loaded from: classes17.dex */
public abstract class AbstractC8790k<CHILD extends AbstractC8790k<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: d */
    public InterfaceC77717c<? super TranscodeType> f44059d = C77715a.m243799b();

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: c */
    public final InterfaceC77717c<? super TranscodeType> m35238c() {
        return this.f44059d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8790k) {
            return C82588l.m260880c(this.f44059d, ((AbstractC8790k) obj).f44059d);
        }
        return false;
    }

    public int hashCode() {
        InterfaceC77717c<? super TranscodeType> interfaceC77717c = this.f44059d;
        if (interfaceC77717c != null) {
            return interfaceC77717c.hashCode();
        }
        return 0;
    }
}
