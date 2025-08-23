package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC8798e;
import java.io.IOException;

/* loaded from: classes17.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC8798e<ParcelFileDescriptor> {

    /* renamed from: a */
    public final InternalRewinder f44073a;

    public static final class InternalRewinder {

        /* renamed from: a */
        public final ParcelFileDescriptor f44074a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f44074a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException, ErrnoException {
            try {
                Os.lseek(this.f44074a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f44074a;
            } catch (ErrnoException e14) {
                throw new IOException(e14);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    public static final class C8793a implements InterfaceC8798e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo35256a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8798e<ParcelFileDescriptor> mo35257b(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f44073a = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: b */
    public static boolean m35253b() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8798e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo35254a() throws IOException {
        return this.f44073a.rewind();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8798e
    public void cleanup() {
    }
}
