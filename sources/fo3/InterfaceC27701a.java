package fo3;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
@KeepForSdk
/* renamed from: fo3.a */
/* loaded from: classes10.dex */
public interface InterfaceC27701a {

    /* compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
    @KeepForSdk
    /* renamed from: fo3.a$a */
    public interface a {
    }

    @KeepForSdk
    /* renamed from: a */
    void m82548a(@NonNull String str, @NonNull String str2) throws IOException;

    @KeepForSdk
    /* renamed from: b */
    void m82549b(a aVar);

    @NonNull
    @KeepForSdk
    /* renamed from: c */
    Task<String> m82550c();

    @KeepForSdk
    String getToken();
}
