package hk3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: DrawablePainter.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\n\u001a\u00020\u0007*\u00020\u00068BX\u0082\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m122960d2 = {"Landroid/os/Handler;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "d", "()Landroid/os/Handler;", "MAIN_HANDLER", "Landroid/graphics/drawable/Drawable;", "Ld1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/drawable/Drawable;)J", "intrinsicSize", "drawablepainter_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hk3.b */
/* loaded from: classes10.dex */
public final class C32337b {

    /* renamed from: a */
    @NotNull
    public static final Lazy f121628a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, a.f121629d);

    /* compiled from: DrawablePainter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/os/Handler;", "g", "()Landroid/os/Handler;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: hk3.b$a */
    public static final class a extends Lambda implements Function0<Handler> {

        /* renamed from: d */
        public static final a f121629d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* renamed from: c */
    public static final long m95742c(Drawable drawable) {
        return (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? C21067m.INSTANCE.m61974a() : C21068n.m61976a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* renamed from: d */
    public static final Handler m95743d() {
        return (Handler) f121628a.getValue();
    }
}
