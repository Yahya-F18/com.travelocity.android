package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p396l2.InterfaceC42755d;

/* compiled from: PlatformMagnifier.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/g1;", "Landroidx/compose/foundation/e1;", "<init>", "()V", "Landroid/view/View;", "view", "", "useTextDefault", "Ll2/k;", "size", "Ll2/h;", "cornerRadius", "elevation", "clippingEnabled", "Ll2/d;", "density", "", "initialZoom", "Landroidx/compose/foundation/g1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;ZJFFZLl2/d;F)Landroidx/compose/foundation/g1$a;", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "canUpdateZoom", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.g1 */
/* loaded from: classes.dex */
public final class C1890g1 implements InterfaceC1884e1 {

    /* renamed from: b */
    @NotNull
    public static final C1890g1 f9202b = new C1890g1();

    /* renamed from: c, reason: from kotlin metadata */
    public static final boolean canUpdateZoom = true;

    /* compiled from: PlatformMagnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/foundation/g1$a;", "Landroidx/compose/foundation/f1;", "Landroid/widget/Magnifier;", "magnifier", "<init>", "(Landroid/widget/Magnifier;)V", "Ld1/g;", "sourceCenter", "magnifierCenter", "", "zoom", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JJF)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.g1$a */
    public static final class a extends C1887f1 {
        public a(@NotNull Magnifier magnifier) {
            super(magnifier);
        }

        @Override // androidx.compose.foundation.InterfaceC1876d1
        /* renamed from: c */
        public void mo6745c(long sourceCenter, long magnifierCenter, float zoom) {
            if (!Float.isNaN(zoom)) {
                getMagnifier().setZoom(zoom);
            }
            if (C21062h.m61911c(magnifierCenter)) {
                getMagnifier().show(C21061g.m61896m(sourceCenter), C21061g.m61897n(sourceCenter), C21061g.m61896m(magnifierCenter), C21061g.m61897n(magnifierCenter));
            } else {
                getMagnifier().show(C21061g.m61896m(sourceCenter), C21061g.m61897n(sourceCenter));
            }
        }
    }

    @Override // androidx.compose.foundation.InterfaceC1884e1
    /* renamed from: a */
    public boolean mo6782a() {
        return canUpdateZoom;
    }

    @Override // androidx.compose.foundation.InterfaceC1884e1
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public a mo6783b(@NotNull View view, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, @NotNull InterfaceC42755d density, float initialZoom) {
        if (useTextDefault) {
            return new a(new Magnifier(view));
        }
        long jMo6753A = density.mo6753A(size);
        float fMo6765w1 = density.mo6765w1(cornerRadius);
        float fMo6765w12 = density.mo6765w1(elevation);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jMo6753A != 9205357640488583168L) {
            builder.setSize(C38171b.m114355d(C21067m.m61968i(jMo6753A)), C38171b.m114355d(C21067m.m61966g(jMo6753A)));
        }
        if (!Float.isNaN(fMo6765w1)) {
            builder.setCornerRadius(fMo6765w1);
        }
        if (!Float.isNaN(fMo6765w12)) {
            builder.setElevation(fMo6765w12);
        }
        if (!Float.isNaN(initialZoom)) {
            builder.setInitialZoom(initialZoom);
        }
        builder.setClippingEnabled(clippingEnabled);
        return new a(builder.build());
    }
}
