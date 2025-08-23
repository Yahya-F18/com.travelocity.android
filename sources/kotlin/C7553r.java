package kotlin;

import android.content.Context;
import android.util.DisplayMetrics;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p265g9.C29136b;
import p265g9.InterfaceC29139e;
import p283h9.C31572w;

/* compiled from: AppTheme.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lc53/r;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "Lg9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lg9/e;", "b", "Lg9/e;", "instance", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c53.r */
/* loaded from: classes3.dex */
public final class C7553r {

    /* renamed from: b, reason: from kotlin metadata */
    public static InterfaceC29139e instance;

    /* renamed from: a */
    @NotNull
    public static final C7553r f38873a = new C7553r();

    /* renamed from: c */
    public static final int f38875c = 8;

    /* renamed from: a */
    public final InterfaceC29139e m31536a(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (instance == null) {
            DisplayMetrics displayMetrics = appContext.getResources().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
            synchronized (C7553r.class) {
                try {
                    if (instance == null) {
                        InterfaceC29139e.a aVar = new InterfaceC29139e.a(appContext);
                        C29136b.a aVar2 = new C29136b.a();
                        aVar2.m86725a(new C31572w.b(false, 1, null));
                        aVar2.m86727c(new C7541f0(displayMetrics));
                        instance = aVar.m86762d(aVar2.m86730f()).m86760b();
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return instance;
    }
}
