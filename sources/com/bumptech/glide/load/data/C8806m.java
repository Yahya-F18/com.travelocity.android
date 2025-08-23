package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamAssetPathFetcher.java */
/* renamed from: com.bumptech.glide.load.data.m */
/* loaded from: classes17.dex */
public class C8806m extends AbstractC8795b<InputStream> {
    public C8806m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo35259a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8795b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo35266d(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8795b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputStream mo35267e(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
