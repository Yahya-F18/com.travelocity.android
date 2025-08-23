package ti3;

import android.os.Handler;
import android.os.Looper;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qi3.C62453b;
import qi3.C62454c;

/* compiled from: CrashShieldHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\u0010R8\u0010\u0015\u001a&\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00010\u0001 \u0012*\u0012\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00130\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lti3/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "e", "o", "b", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "", "d", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "(Ljava/lang/Throwable;)V", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "crashingObjects", "Z", "enabled", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ti3.a */
/* loaded from: classes8.dex */
public final class C72602a {

    /* renamed from: a */
    @NotNull
    public static final C72602a f293237a = new C72602a();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Set<Object> crashingObjects = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean enabled;

    /* compiled from: CrashShieldHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ti3/a$a", "Ljava/lang/Runnable;", "", "run", "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ti3.a$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Throwable f293240d;

        public a(Throwable th4) {
            this.f293240d = th4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                throw new RuntimeException(this.f293240d);
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m228780a() {
        enabled = true;
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m228781b(Throwable e14, @NotNull Object o14) {
        Intrinsics.checkNotNullParameter(o14, "o");
        if (enabled) {
            crashingObjects.add(o14);
            if (C18749v.m49446p()) {
                C62453b.m194541c(e14);
                C62454c.a aVar = C62454c.a.f248844a;
                C62454c.a.m194553b(e14, C62454c.c.CrashShield).m194551g();
            }
            m228784e(e14);
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final boolean m228782c() {
        return false;
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m228783d(@NotNull Object o14) {
        Intrinsics.checkNotNullParameter(o14, "o");
        return crashingObjects.contains(o14);
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m228784e(Throwable e14) {
        if (m228782c()) {
            new Handler(Looper.getMainLooper()).post(new a(e14));
        }
    }
}
