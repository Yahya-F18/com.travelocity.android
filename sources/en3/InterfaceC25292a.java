package en3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
/* renamed from: en3.a */
/* loaded from: classes10.dex */
public interface InterfaceC25292a {

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    @KeepForSdk
    /* renamed from: en3.a$a */
    public interface a {
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    @KeepForSdk
    /* renamed from: en3.a$b */
    public interface b {
        @KeepForSdk
        /* renamed from: a */
        void mo75066a(int i14, Bundle bundle);
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    @KeepForSdk
    /* renamed from: en3.a$c */
    public static class c {

        /* renamed from: a */
        @NonNull
        @KeepForSdk
        public String f91180a;

        /* renamed from: b */
        @NonNull
        @KeepForSdk
        public String f91181b;

        /* renamed from: c */
        @KeepForSdk
        public Object f91182c;

        /* renamed from: d */
        @KeepForSdk
        public String f91183d;

        /* renamed from: e */
        @KeepForSdk
        public long f91184e;

        /* renamed from: f */
        @KeepForSdk
        public String f91185f;

        /* renamed from: g */
        @KeepForSdk
        public Bundle f91186g;

        /* renamed from: h */
        @KeepForSdk
        public String f91187h;

        /* renamed from: i */
        @KeepForSdk
        public Bundle f91188i;

        /* renamed from: j */
        @KeepForSdk
        public long f91189j;

        /* renamed from: k */
        @KeepForSdk
        public String f91190k;

        /* renamed from: l */
        @KeepForSdk
        public Bundle f91191l;

        /* renamed from: m */
        @KeepForSdk
        public long f91192m;

        /* renamed from: n */
        @KeepForSdk
        public boolean f91193n;

        /* renamed from: o */
        @KeepForSdk
        public long f91194o;
    }

    @KeepForSdk
    /* renamed from: a */
    void mo75059a(@NonNull String str, @NonNull String str2, Bundle bundle);

    @KeepForSdk
    /* renamed from: b */
    void mo75060b(@NonNull String str, @NonNull String str2, @NonNull Object obj);

    @KeepForSdk
    /* renamed from: c */
    int mo75061c(@NonNull String str);

    @KeepForSdk
    void clearConditionalUserProperty(@NonNull String str, String str2, Bundle bundle);

    @NonNull
    @KeepForSdk
    /* renamed from: d */
    List<c> mo75062d(@NonNull String str, String str2);

    @KeepForSdk
    /* renamed from: e */
    void mo75063e(@NonNull c cVar);

    @KeepForSdk
    /* renamed from: f */
    a mo75064f(@NonNull String str, @NonNull b bVar);

    @NonNull
    @KeepForSdk
    /* renamed from: g */
    Map<String, Object> mo75065g(boolean z14);
}
