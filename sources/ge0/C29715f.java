package ge0;

import android.content.Context;
import ge0.C29713d;
import java.io.File;

/* compiled from: InternalCacheDiskCacheFactory.java */
/* renamed from: ge0.f */
/* loaded from: classes17.dex */
public final class C29715f extends C29713d {

    /* compiled from: InternalCacheDiskCacheFactory.java */
    /* renamed from: ge0.f$a */
    public class a implements C29713d.a {

        /* renamed from: a */
        public final /* synthetic */ Context f110861a;

        /* renamed from: b */
        public final /* synthetic */ String f110862b;

        public a(Context context, String str) {
            this.f110861a = context;
            this.f110862b = str;
        }

        @Override // ge0.C29713d.a
        /* renamed from: a */
        public File mo88597a() {
            File cacheDir = this.f110861a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f110862b != null ? new File(cacheDir, this.f110862b) : cacheDir;
        }
    }

    public C29715f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C29715f(Context context, String str, long j14) {
        super(new a(context, str), j14);
    }
}
