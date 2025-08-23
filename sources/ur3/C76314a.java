package ur3;

import android.app.Activity;
import android.app.Application;
import androidx.view.ComponentActivity;
import nr3.C55922a;
import pr3.InterfaceC60907b;
import sr3.InterfaceC69639a;
import xr3.InterfaceC83893b;

/* compiled from: ActivityComponentManager.java */
/* renamed from: ur3.a */
/* loaded from: classes11.dex */
public class C76314a implements InterfaceC83893b<Object> {

    /* renamed from: d */
    public volatile Object f309534d;

    /* renamed from: e */
    public final Object f309535e = new Object();

    /* renamed from: f */
    public final Activity f309536f;

    /* renamed from: g */
    public final InterfaceC83893b<InterfaceC60907b> f309537g;

    /* compiled from: ActivityComponentManager.java */
    /* renamed from: ur3.a$a */
    public interface a {
        InterfaceC69639a activityComponentBuilder();
    }

    public C76314a(Activity activity) {
        this.f309536f = activity;
        this.f309537g = new C76315b((ComponentActivity) activity);
    }

    /* renamed from: a */
    public Object m239055a() {
        String str;
        if (this.f309536f.getApplication() instanceof InterfaceC83893b) {
            return ((a) C55922a.m174487a(this.f309537g, a.class)).activityComponentBuilder().activity(this.f309536f).build();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(this.f309536f.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + this.f309536f.getApplication().getClass();
        }
        sb4.append(str);
        throw new IllegalStateException(sb4.toString());
    }

    /* renamed from: b */
    public final C76321h m239056b() {
        return ((C76315b) this.f309537g).m239059c();
    }

    @Override // xr3.InterfaceC83893b
    public Object generatedComponent() {
        if (this.f309534d == null) {
            synchronized (this.f309535e) {
                try {
                    if (this.f309534d == null) {
                        this.f309534d = m239055a();
                    }
                } finally {
                }
            }
        }
        return this.f309534d;
    }
}
