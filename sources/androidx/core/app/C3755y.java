package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import p005a3.C0149a;

/* compiled from: TaskStackBuilder.java */
/* renamed from: androidx.core.app.y */
/* loaded from: classes.dex */
public final class C3755y implements Iterable<Intent> {

    /* renamed from: d */
    public final ArrayList<Intent> f21197d = new ArrayList<>();

    /* renamed from: e */
    public final Context f21198e;

    /* compiled from: TaskStackBuilder.java */
    /* renamed from: androidx.core.app.y$a */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    public C3755y(Context context) {
        this.f21198e = context;
    }

    @NonNull
    /* renamed from: l */
    public static C3755y m16484l(@NonNull Context context) {
        return new C3755y(context);
    }

    @NonNull
    /* renamed from: b */
    public C3755y m16485b(@NonNull Intent intent) {
        this.f21197d.add(intent);
        return this;
    }

    @NonNull
    /* renamed from: i */
    public C3755y m16486i(@NonNull Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f21198e.getPackageManager());
        }
        if (component != null) {
            m16488k(component);
        }
        m16485b(intent);
        return this;
    }

    @Override // java.lang.Iterable
    @NonNull
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f21197d.iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: j */
    public C3755y m16487j(@NonNull Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = C3741k.m16275a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f21198e.getPackageManager());
            }
            m16488k(component);
            m16485b(supportParentActivityIntent);
        }
        return this;
    }

    @NonNull
    /* renamed from: k */
    public C3755y m16488k(@NonNull ComponentName componentName) {
        int size = this.f21197d.size();
        try {
            Intent intentM16276b = C3741k.m16276b(this.f21198e, componentName);
            while (intentM16276b != null) {
                this.f21197d.add(size, intentM16276b);
                intentM16276b = C3741k.m16276b(this.f21198e, intentM16276b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e14) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: m */
    public Intent m16489m(int i14) {
        return this.f21197d.get(i14);
    }

    /* renamed from: n */
    public int m16490n() {
        return this.f21197d.size();
    }

    /* renamed from: o */
    public PendingIntent m16491o(int i14, int i15) {
        return m16492p(i14, i15, null);
    }

    /* renamed from: p */
    public PendingIntent m16492p(int i14, int i15, Bundle bundle) {
        if (this.f21197d.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
        }
        Intent[] intentArr = (Intent[]) this.f21197d.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        return PendingIntent.getActivities(this.f21198e, i14, intentArr, i15, bundle);
    }

    /* renamed from: q */
    public void m16493q() {
        m16494s(null);
    }

    /* renamed from: s */
    public void m16494s(Bundle bundle) {
        if (this.f21197d.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f21197d.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (C0149a.startActivities(this.f21198e, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f21198e.startActivity(intent);
    }
}
