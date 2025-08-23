package p226f1;

import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: DrawContext.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\u00020\u00028&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, m122960d2 = {"Lf1/d;", "", "Ld1/m;", "d", "()J", "e", "(J)V", "size", "Landroidx/compose/ui/graphics/d0;", "<anonymous parameter 0>", "b", "()Landroidx/compose/ui/graphics/d0;", "i", "(Landroidx/compose/ui/graphics/d0;)V", "canvas", "Lf1/h;", "g", "()Lf1/h;", "transform", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/t;)V", "layoutDirection", "Ll2/d;", "getDensity", "()Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;)V", "density", "Lg1/c;", PhoneLaunchActivity.TAG, "()Lg1/c;", "h", "(Lg1/c;)V", "graphicsLayer", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f1.d */
/* loaded from: classes.dex */
public interface InterfaceC26242d {
    @NotNull
    /* renamed from: b */
    default InterfaceC3162d0 mo77857b() {
        return new C26247i();
    }

    /* renamed from: d */
    long mo77859d();

    /* renamed from: e */
    void mo77860e(long j14);

    /* renamed from: f */
    default C28691c getGraphicsLayer() {
        return null;
    }

    @NotNull
    /* renamed from: g */
    InterfaceC26246h getTransform();

    @NotNull
    default InterfaceC42755d getDensity() {
        return C26243e.m77876a();
    }

    @NotNull
    default EnumC42771t getLayoutDirection() {
        return EnumC42771t.Ltr;
    }

    /* renamed from: a */
    default void mo77856a(@NotNull EnumC42771t enumC42771t) {
    }

    /* renamed from: c */
    default void mo77858c(@NotNull InterfaceC42755d interfaceC42755d) {
    }

    /* renamed from: h */
    default void mo77863h(C28691c c28691c) {
    }

    /* renamed from: i */
    default void mo77864i(@NotNull InterfaceC3162d0 interfaceC3162d0) {
    }
}
