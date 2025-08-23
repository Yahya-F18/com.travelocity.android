package ul3;

import android.content.ContentResolver;
import android.provider.Settings;
import androidx.annotation.NonNull;

/* compiled from: AnimatorDurationScaleProvider.java */
/* renamed from: ul3.a */
/* loaded from: classes10.dex */
public class C75961a {
    /* renamed from: a */
    public float m238000a(@NonNull ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
