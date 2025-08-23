package androidx.compose.p019ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.platform.AndroidComposeView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.EnumC42771t;

/* compiled from: FocusInteropUtils.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u0012*\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"", "androidDirection", "Landroidx/compose/ui/focus/e;", "d", "(I)Landroidx/compose/ui/focus/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/Integer;", "androidLayoutDirection", "Ll2/t;", "e", "(I)Ll2/t;", "Landroid/view/View;", "Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Ld1/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Landroid/graphics/Rect;", "rect", "", "b", "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.k */
/* loaded from: classes.dex */
public final class C3123k {
    @NotNull
    /* renamed from: a */
    public static final C21063i m12986a(@NotNull View view) {
        int[] iArrM12981a = C3121j.INSTANCE.m12981a();
        view.getLocationInWindow(iArrM12981a);
        int i14 = iArrM12981a[0];
        return new C21063i(i14, iArrM12981a[1], i14 + view.getWidth(), iArrM12981a[1] + view.getHeight());
    }

    /* renamed from: b */
    public static final boolean m12987b(@NotNull View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !view.hasFocus()) {
            return view.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return view.requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* renamed from: c */
    public static final Integer m12988c(int i14) {
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(i14, companion.m12964h())) {
            return 33;
        }
        if (C3111e.m12953l(i14, companion.m12957a())) {
            return 130;
        }
        if (C3111e.m12953l(i14, companion.m12960d())) {
            return 17;
        }
        if (C3111e.m12953l(i14, companion.m12963g())) {
            return 66;
        }
        if (C3111e.m12953l(i14, companion.m12961e())) {
            return 2;
        }
        return C3111e.m12953l(i14, companion.m12962f()) ? 1 : null;
    }

    /* renamed from: d */
    public static final C3111e m12989d(int i14) {
        if (i14 == 1) {
            return C3111e.m12950i(C3111e.INSTANCE.m12962f());
        }
        if (i14 == 2) {
            return C3111e.m12950i(C3111e.INSTANCE.m12961e());
        }
        if (i14 == 17) {
            return C3111e.m12950i(C3111e.INSTANCE.m12960d());
        }
        if (i14 == 33) {
            return C3111e.m12950i(C3111e.INSTANCE.m12964h());
        }
        if (i14 == 66) {
            return C3111e.m12950i(C3111e.INSTANCE.m12963g());
        }
        if (i14 != 130) {
            return null;
        }
        return C3111e.m12950i(C3111e.INSTANCE.m12957a());
    }

    /* renamed from: e */
    public static final EnumC42771t m12990e(int i14) {
        if (i14 == 0) {
            return EnumC42771t.Ltr;
        }
        if (i14 != 1) {
            return null;
        }
        return EnumC42771t.Rtl;
    }
}
