package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;

/* compiled from: DataRewinder.java */
/* renamed from: com.bumptech.glide.load.data.e */
/* loaded from: classes17.dex */
public interface InterfaceC8798e<T> {

    /* compiled from: DataRewinder.java */
    /* renamed from: com.bumptech.glide.load.data.e$a */
    public interface a<T> {
        @NonNull
        /* renamed from: a */
        Class<T> mo35256a();

        @NonNull
        /* renamed from: b */
        InterfaceC8798e<T> mo35257b(@NonNull T t14);
    }

    @NonNull
    /* renamed from: a */
    T mo35254a() throws IOException;

    void cleanup();
}
