package se0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ImageHeaderParserRegistry.java */
/* renamed from: se0.b */
/* loaded from: classes17.dex */
public final class C68602b {

    /* renamed from: a */
    public final List<ImageHeaderParser> f274962a = new ArrayList();

    /* renamed from: a */
    public synchronized void m214512a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f274962a.add(imageHeaderParser);
    }

    @NonNull
    /* renamed from: b */
    public synchronized List<ImageHeaderParser> m214513b() {
        return this.f274962a;
    }
}
