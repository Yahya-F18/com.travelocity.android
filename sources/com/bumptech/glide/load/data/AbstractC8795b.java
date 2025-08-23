package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import java.io.IOException;

/* compiled from: AssetPathFetcher.java */
/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: classes17.dex */
public abstract class AbstractC8795b<T> implements InterfaceC8797d<T> {

    /* renamed from: d */
    public final String f44075d;

    /* renamed from: e */
    public final AssetManager f44076e;

    /* renamed from: f */
    public T f44077f;

    public AbstractC8795b(AssetManager assetManager, String str) {
        this.f44076e = assetManager;
        this.f44075d = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: b */
    public EnumC8009a mo35264b() {
        return EnumC8009a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    /* renamed from: c */
    public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super T> aVar) {
        try {
            T tMo35267e = mo35267e(this.f44076e, this.f44075d);
            this.f44077f = tMo35267e;
            aVar.mo35270d(tMo35267e);
        } catch (IOException e14) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e14);
            }
            aVar.mo35271e(e14);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cleanup() {
        T t14 = this.f44077f;
        if (t14 == null) {
            return;
        }
        try {
            mo35266d(t14);
        } catch (IOException unused) {
        }
    }

    /* renamed from: d */
    public abstract void mo35266d(T t14) throws IOException;

    /* renamed from: e */
    public abstract T mo35267e(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cancel() {
    }
}
