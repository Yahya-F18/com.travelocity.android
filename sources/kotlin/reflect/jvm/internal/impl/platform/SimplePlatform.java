package kotlin.reflect.jvm.internal.impl.platform;

import org.jetbrains.annotations.NotNull;

/* compiled from: TargetPlatform.kt */
/* loaded from: classes11.dex */
public abstract class SimplePlatform {

    /* renamed from: a */
    @NotNull
    public final String f162980a;

    /* renamed from: b */
    @NotNull
    public final TargetPlatformVersion f162981b;

    @NotNull
    /* renamed from: a */
    public String m127931a() {
        return m127932b().getDescription();
    }

    @NotNull
    /* renamed from: b */
    public TargetPlatformVersion m127932b() {
        return this.f162981b;
    }

    @NotNull
    public String toString() {
        String strM127931a = m127931a();
        if (strM127931a.length() <= 0) {
            return this.f162980a;
        }
        return this.f162980a + " (" + strM127931a + ')';
    }
}
