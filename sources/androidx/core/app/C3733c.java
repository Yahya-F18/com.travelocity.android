package androidx.core.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ActivityOptionsCompat.java */
/* renamed from: androidx.core.app.c */
/* loaded from: classes.dex */
public class C3733c {

    /* compiled from: ActivityOptionsCompat.java */
    /* renamed from: androidx.core.app.c$a */
    public static class a extends C3733c {

        /* renamed from: a */
        public final ActivityOptions f21026a;

        public a(ActivityOptions activityOptions) {
            this.f21026a = activityOptions;
        }

        @Override // androidx.core.app.C3733c
        /* renamed from: c */
        public Bundle mo16232c() {
            return this.f21026a.toBundle();
        }
    }

    @NonNull
    /* renamed from: a */
    public static C3733c m16230a(@NonNull Context context, int i14, int i15) {
        return new a(ActivityOptions.makeCustomAnimation(context, i14, i15));
    }

    @NonNull
    /* renamed from: b */
    public static C3733c m16231b(@NonNull View view, int i14, int i15, int i16, int i17) {
        return new a(ActivityOptions.makeScaleUpAnimation(view, i14, i15, i16, i17));
    }

    /* renamed from: c */
    public Bundle mo16232c() {
        throw null;
    }
}
