package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EdgeEffectCompat.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\t*\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0018\u001a\u00020\t*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/x;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/widget/EdgeEffect;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroid/widget/EdgeEffect;", "", "deltaDistance", "displacement", "d", "(Landroid/widget/EdgeEffect;FF)F", "", "velocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/widget/EdgeEffect;I)V", "delta", "e", "(Landroid/widget/EdgeEffect;F)V", "b", "(Landroid/widget/EdgeEffect;)F", "distanceCompat", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.x */
/* loaded from: classes.dex */
public final class C2660x {

    /* renamed from: a */
    @NotNull
    public static final C2660x f13787a = new C2660x();

    @NotNull
    /* renamed from: a */
    public final EdgeEffect m10496a(@NotNull Context context) {
        return Build.VERSION.SDK_INT >= 31 ? C1874d.f9141a.m6740a(context, null) : new C1957i0(context);
    }

    /* renamed from: b */
    public final float m10497b(@NotNull EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1874d.f9141a.m6741b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: c */
    public final void m10498c(@NotNull EdgeEffect edgeEffect, int i14) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i14);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i14);
        }
    }

    /* renamed from: d */
    public final float m10499d(@NotNull EdgeEffect edgeEffect, float f14, float f15) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1874d.f9141a.m6742c(edgeEffect, f14, f15);
        }
        edgeEffect.onPull(f14, f15);
        return f14;
    }

    /* renamed from: e */
    public final void m10500e(@NotNull EdgeEffect edgeEffect, float f14) {
        if (edgeEffect instanceof C1957i0) {
            ((C1957i0) edgeEffect).m7175a(f14);
        } else {
            edgeEffect.onRelease();
        }
    }
}
