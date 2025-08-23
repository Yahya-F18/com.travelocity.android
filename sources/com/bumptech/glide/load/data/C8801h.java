package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;

/* compiled from: FileDescriptorAssetPathFetcher.java */
/* renamed from: com.bumptech.glide.load.data.h */
/* loaded from: classes17.dex */
public class C8801h extends AbstractC8795b<AssetFileDescriptor> {
    public C8801h(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: a */
    public Class<AssetFileDescriptor> mo35259a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8795b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo35266d(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8795b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo35267e(AssetManager assetManager, String str) throws IOException {
        return assetManager.openFd(str);
    }
}
