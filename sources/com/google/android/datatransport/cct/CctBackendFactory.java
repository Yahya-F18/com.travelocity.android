package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import nk3.C55383d;
import qk3.AbstractC62596h;
import qk3.InterfaceC62592d;
import qk3.InterfaceC62601m;

@Keep
/* loaded from: classes10.dex */
public class CctBackendFactory implements InterfaceC62592d {
    @Override // qk3.InterfaceC62592d
    public InterfaceC62601m create(AbstractC62596h abstractC62596h) {
        return new C55383d(abstractC62596h.mo194849b(), abstractC62596h.mo194852e(), abstractC62596h.mo194851d());
    }
}
