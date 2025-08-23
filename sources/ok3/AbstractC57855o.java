package ok3;

import androidx.annotation.NonNull;
import ok3.C57845e;

/* compiled from: ClientInfo.java */
/* renamed from: ok3.o */
/* loaded from: classes10.dex */
public abstract class AbstractC57855o {

    /* compiled from: ClientInfo.java */
    /* renamed from: ok3.o$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC57855o mo180994a();

        @NonNull
        /* renamed from: b */
        public abstract a mo180995b(AbstractC57841a abstractC57841a);

        @NonNull
        /* renamed from: c */
        public abstract a mo180996c(b bVar);
    }

    /* compiled from: ClientInfo.java */
    /* renamed from: ok3.o$b */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* renamed from: d */
        public final int f230133d;

        b(int i14) {
            this.f230133d = i14;
        }
    }

    @NonNull
    /* renamed from: a */
    public static a m181055a() {
        return new C57845e.b();
    }

    /* renamed from: b */
    public abstract AbstractC57841a mo180992b();

    /* renamed from: c */
    public abstract b mo180993c();
}
