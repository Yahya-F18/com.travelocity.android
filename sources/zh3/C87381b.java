package zh3;

import android.app.Activity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57548a;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: MetadataIndexer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u001c\u0010\u000e\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lzh3/b;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "d", "(Landroid/app/Activity;)V", "b", "e", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "enabled", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: zh3.b */
/* loaded from: classes7.dex */
public final class C87381b {

    /* renamed from: a */
    @NotNull
    public static final C87381b f361792a = new C87381b();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C87381b.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean enabled;

    @JvmStatic
    /* renamed from: b */
    public static final void m274448b() {
        try {
            if (C72602a.m228783d(C87381b.class)) {
                return;
            }
            try {
                C18749v.m49450t().execute(new Runnable() { // from class: zh3.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        C87381b.m274449c();
                    }
                });
            } catch (Exception e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87381b.class);
        }
    }

    /* renamed from: c */
    public static final void m274449c() {
        if (C72602a.m228783d(C87381b.class)) {
            return;
        }
        try {
            if (C57548a.INSTANCE.m179778h(C18749v.m49442l())) {
                return;
            }
            f361792a.m274451e();
            enabled = true;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87381b.class);
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m274450d(@NotNull Activity activity) {
        if (C72602a.m228783d(C87381b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (enabled && !C87383d.INSTANCE.m274464c().isEmpty()) {
                    ViewTreeObserverOnGlobalFocusChangeListenerC87385f.INSTANCE.m274478e(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87381b.class);
        }
    }

    /* renamed from: e */
    public final void m274451e() {
        String rawAamRules;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C57583t c57583t = C57583t.f228915a;
            C57578p c57578pM180042n = C57583t.m180042n(C18749v.m49443m(), false);
            if (c57578pM180042n == null || (rawAamRules = c57578pM180042n.getRawAamRules()) == null) {
                return;
            }
            C87383d.INSTANCE.m274465d(rawAamRules);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
