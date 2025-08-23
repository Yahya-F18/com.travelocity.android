package com.affirm.android.model;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import com.ryanharter.auto.value.gson.GsonTypeAdapterFactory;
import tp3.C73923a;

@GsonTypeAdapterFactory
/* loaded from: classes12.dex */
public abstract class AffirmAdapterFactory implements InterfaceC19445w {
    public static InterfaceC19445w create() {
        return new AutoValueGson_AffirmAdapterFactory();
    }

    @Override // com.google.gson.InterfaceC19445w
    public abstract /* synthetic */ AbstractC19444v create(C19427e c19427e, C73923a c73923a);
}
