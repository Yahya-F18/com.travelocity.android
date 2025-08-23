package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;

/* compiled from: DataFetcher.java */
/* renamed from: com.bumptech.glide.load.data.d */
/* loaded from: classes17.dex */
public interface InterfaceC8797d<T> {

    /* compiled from: DataFetcher.java */
    /* renamed from: com.bumptech.glide.load.data.d$a */
    public interface a<T> {
        /* renamed from: d */
        void mo35270d(T t14);

        /* renamed from: e */
        void mo35271e(@NonNull Exception exc);
    }

    @NonNull
    /* renamed from: a */
    Class<T> mo35259a();

    @NonNull
    /* renamed from: b */
    EnumC8009a mo35264b();

    /* renamed from: c */
    void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull a<? super T> aVar);

    void cancel();

    void cleanup();
}
