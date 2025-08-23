package androidx.compose.p019ui.graphics;

import android.graphics.Canvas;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidCanvas.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t\"\u0019\u0010\u000e\u001a\u00060\u0005j\u0002`\u000b*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\r*\n\u0010\u000f\"\u00020\u00052\u00020\u0005¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroidx/compose/ui/graphics/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/b1;)Landroidx/compose/ui/graphics/d0;", "Landroid/graphics/Canvas;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "(Landroid/graphics/Canvas;)Landroidx/compose/ui/graphics/d0;", "Landroid/graphics/Canvas;", "EmptyCanvas", "Landroidx/compose/ui/graphics/NativeCanvas;", "d", "(Landroidx/compose/ui/graphics/d0;)Landroid/graphics/Canvas;", "nativeCanvas", "NativeCanvas", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.c */
/* loaded from: classes.dex */
public final class C3157c {

    /* renamed from: a */
    @NotNull
    public static final Canvas f18095a = new Canvas();

    @NotNull
    /* renamed from: a */
    public static final InterfaceC3162d0 m13230a(@NotNull InterfaceC3155b1 interfaceC3155b1) {
        C3153b c3153b = new C3153b();
        c3153b.m13193C(new Canvas(C3177h.m13342b(interfaceC3155b1)));
        return c3153b;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3162d0 m13231b(@NotNull Canvas canvas) {
        C3153b c3153b = new C3153b();
        c3153b.m13193C(canvas);
        return c3153b;
    }

    @NotNull
    /* renamed from: d */
    public static final Canvas m13233d(@NotNull InterfaceC3162d0 interfaceC3162d0) {
        Intrinsics.m123813h(interfaceC3162d0, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((C3153b) interfaceC3162d0).m13192B();
    }
}
