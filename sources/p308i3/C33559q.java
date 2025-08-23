package p308i3;

import android.content.Context;
import android.os.UserManager;
import androidx.annotation.NonNull;

/* compiled from: UserManagerCompat.java */
/* renamed from: i3.q */
/* loaded from: classes.dex */
public class C33559q {

    /* compiled from: UserManagerCompat.java */
    /* renamed from: i3.q$a */
    public static class a {
        /* renamed from: a */
        public static boolean m99685a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    /* renamed from: a */
    public static boolean m99684a(@NonNull Context context) {
        return a.m99685a(context);
    }
}
