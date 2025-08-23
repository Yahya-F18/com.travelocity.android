package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: LocalUriFetcher.java */
/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: classes17.dex */
public abstract class AbstractC8805l<T> implements InterfaceC8797d<T> {

    /* renamed from: d */
    public final Uri f44099d;

    /* renamed from: e */
    public final ContentResolver f44100e;

    /* renamed from: f */
    public T f44101f;

    public AbstractC8805l(ContentResolver contentResolver, Uri uri) {
        this.f44100e = contentResolver;
        this.f44099d = uri;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: b */
    public EnumC8009a mo35264b() {
        return EnumC8009a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    /* renamed from: c */
    public final void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super T> aVar) {
        try {
            T tMo35261e = mo35261e(this.f44099d, this.f44100e);
            this.f44101f = tMo35261e;
            aVar.mo35270d(tMo35261e);
        } catch (FileNotFoundException e14) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e14);
            }
            aVar.mo35271e(e14);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cleanup() {
        T t14 = this.f44101f;
        if (t14 != null) {
            try {
                mo35260d(t14);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: d */
    public abstract void mo35260d(T t14) throws IOException;

    /* renamed from: e */
    public abstract T mo35261e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cancel() {
    }
}
