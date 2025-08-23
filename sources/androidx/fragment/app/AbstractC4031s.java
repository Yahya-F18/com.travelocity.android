package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: FragmentContainer.java */
/* renamed from: androidx.fragment.app.s */
/* loaded from: classes.dex */
public abstract class AbstractC4031s {
    @NonNull
    @Deprecated
    /* renamed from: b */
    public Fragment m18442b(@NonNull Context context, @NonNull String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }

    /* renamed from: c */
    public abstract View mo18045c(int i14);

    /* renamed from: d */
    public abstract boolean mo18046d();
}
