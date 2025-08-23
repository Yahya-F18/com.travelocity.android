package com.android.volley.toolbox;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.volley.toolbox.C8656d;
import java.io.File;
import p376ka.C38989j;
import p376ka.InterfaceC38985f;

/* compiled from: Volley.java */
/* renamed from: com.android.volley.toolbox.n */
/* loaded from: classes12.dex */
public class C8666n {

    /* compiled from: Volley.java */
    /* renamed from: com.android.volley.toolbox.n$a */
    public class a implements C8656d.c {

        /* renamed from: a */
        public File f43798a = null;

        /* renamed from: b */
        public final /* synthetic */ Context f43799b;

        public a(Context context) {
            this.f43799b = context;
        }

        @Override // com.android.volley.toolbox.C8656d.c
        public File get() {
            if (this.f43798a == null) {
                this.f43798a = new File(this.f43799b.getCacheDir(), "volley");
            }
            return this.f43798a;
        }
    }

    @NonNull
    /* renamed from: a */
    public static C38989j m34996a(Context context) {
        return m34997b(context, null);
    }

    @NonNull
    /* renamed from: b */
    public static C38989j m34997b(Context context, AbstractC8653a abstractC8653a) {
        return m34998c(context, abstractC8653a == null ? new C8654b(new C8660h()) : new C8654b(abstractC8653a));
    }

    @NonNull
    /* renamed from: c */
    public static C38989j m34998c(Context context, InterfaceC38985f interfaceC38985f) {
        C38989j c38989j = new C38989j(new C8656d(new a(context.getApplicationContext())), interfaceC38985f);
        c38989j.m116483g();
        return c38989j;
    }
}
