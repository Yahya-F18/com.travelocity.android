package zo3;

import android.app.ActivityManager;
import android.content.Context;
import bp3.C6851n;
import bp3.EnumC6848k;
import uo3.C76121a;

/* compiled from: GaugeMetadataManager.java */
/* renamed from: zo3.i */
/* loaded from: classes10.dex */
public class C88107i {

    /* renamed from: e */
    public static final C76121a f364533e = C76121a.m238306e();

    /* renamed from: a */
    public final Runtime f364534a;

    /* renamed from: b */
    public final ActivityManager f364535b;

    /* renamed from: c */
    public final ActivityManager.MemoryInfo f364536c;

    /* renamed from: d */
    public final Context f364537d;

    public C88107i(Context context) {
        this(Runtime.getRuntime(), context);
    }

    /* renamed from: a */
    public int m277258a() {
        return C6851n.m29496c(EnumC6848k.f35767i.m29491b(this.f364536c.totalMem));
    }

    /* renamed from: b */
    public int m277259b() {
        return C6851n.m29496c(EnumC6848k.f35767i.m29491b(this.f364534a.maxMemory()));
    }

    /* renamed from: c */
    public int m277260c() {
        return C6851n.m29496c(EnumC6848k.f35765g.m29491b(this.f364535b.getMemoryClass()));
    }

    public C88107i(Runtime runtime, Context context) {
        this.f364534a = runtime;
        this.f364537d = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f364535b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f364536c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }
}
