package ei3;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ei3.C24866h;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: InAppPurchaseAutoLogger.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, m122960d2 = {"Lei3/f;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ei3.f */
/* loaded from: classes7.dex */
public final class C24864f {

    /* renamed from: a */
    @NotNull
    public static final C24864f f89139a = new C24864f();

    @JvmStatic
    /* renamed from: d */
    public static final void m73746d(@NotNull Context context) {
        C24866h.Companion companion;
        C24866h c24866hM73772c;
        if (C72602a.m228783d(C24864f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C24871m.m73812a("com.android.billingclient.api.Purchase") == null || (c24866hM73772c = (companion = C24866h.INSTANCE).m73772c(context)) == null || !companion.m73775f().get()) {
                return;
            }
            if (C24868j.m73795d()) {
                c24866hM73772c.m73766p("inapp", new Runnable() { // from class: ei3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        C24864f.m73747e();
                    }
                });
            } else {
                c24866hM73772c.m73765o("inapp", new Runnable() { // from class: ei3.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C24864f.m73748f();
                    }
                });
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24864f.class);
        }
    }

    /* renamed from: e */
    public static final void m73747e() {
        if (C72602a.m228783d(C24864f.class)) {
            return;
        }
        try {
            f89139a.m73749c();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24864f.class);
        }
    }

    /* renamed from: f */
    public static final void m73748f() {
        if (C72602a.m228783d(C24864f.class)) {
            return;
        }
        try {
            f89139a.m73749c();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24864f.class);
        }
    }

    /* renamed from: c */
    public final void m73749c() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C24868j c24868j = C24868j.f89176a;
            C24866h.Companion companion = C24866h.INSTANCE;
            C24868j.m73796e(companion.m73773d(), companion.m73774e());
            companion.m73773d().clear();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
