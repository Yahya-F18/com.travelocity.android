package androidx.compose.p019ui.platform;

import android.graphics.Rect;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p307i2.EnumC33518i;
import p659v1.C77029n;
import p724x1.TextLayoutResult;

/* compiled from: AccessibilityIterators.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/platform/d;", "Landroidx/compose/ui/platform/a;", "<init>", "()V", "", "lineNumber", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "i", "(ILi2/i;)I", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/o0;", "layoutResult", "Lv1/n;", "node", "", "j", "(Ljava/lang/String;Lx1/o0;Lv1/n;)V", "current", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx1/o0;", "d", "Lv1/n;", "Landroid/graphics/Rect;", "e", "Landroid/graphics/Rect;", "tempRect", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.d */
/* loaded from: classes.dex */
public final class C3451d extends AbstractC3436a {

    /* renamed from: h */
    public static C3451d f19515h;

    /* renamed from: c, reason: from kotlin metadata */
    public TextLayoutResult layoutResult;

    /* renamed from: d, reason: from kotlin metadata */
    public C77029n node;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Rect tempRect;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f19514g = 8;

    /* renamed from: i */
    @NotNull
    public static final EnumC33518i f19516i = EnumC33518i.Rtl;

    /* renamed from: j */
    @NotNull
    public static final EnumC33518i f19517j = EnumC33518i.Ltr;

    /* compiled from: AccessibilityIterators.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/d$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/platform/d;", "Li2/i;", "DirectionEnd", "Li2/i;", "DirectionStart", "pageInstance", "Landroidx/compose/ui/platform/d;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C3451d m14968a() {
            if (C3451d.f19515h == null) {
                C3451d.f19515h = new C3451d(null);
            }
            C3451d c3451d = C3451d.f19515h;
            Intrinsics.m123813h(c3451d, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
            return c3451d;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3451d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: i */
    private final int m14966i(int lineNumber, EnumC33518i direction) {
        TextLayoutResult textLayoutResult = this.layoutResult;
        TextLayoutResult textLayoutResult2 = null;
        if (textLayoutResult == null) {
            Intrinsics.m123828w("layoutResult");
            textLayoutResult = null;
        }
        int iM257709u = textLayoutResult.m257709u(lineNumber);
        TextLayoutResult textLayoutResult3 = this.layoutResult;
        if (textLayoutResult3 == null) {
            Intrinsics.m123828w("layoutResult");
            textLayoutResult3 = null;
        }
        if (direction != textLayoutResult3.m257713y(iM257709u)) {
            TextLayoutResult textLayoutResult4 = this.layoutResult;
            if (textLayoutResult4 == null) {
                Intrinsics.m123828w("layoutResult");
            } else {
                textLayoutResult2 = textLayoutResult4;
            }
            return textLayoutResult2.m257709u(lineNumber);
        }
        TextLayoutResult textLayoutResult5 = this.layoutResult;
        if (textLayoutResult5 == null) {
            Intrinsics.m123828w("layoutResult");
            textLayoutResult5 = null;
        }
        return TextLayoutResult.m257686p(textLayoutResult5, lineNumber, false, 2, null) - 1;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: a */
    public int[] mo14904a(int current) {
        int iM257703n;
        TextLayoutResult textLayoutResult = null;
        if (m14883d().length() <= 0 || current >= m14883d().length()) {
            return null;
        }
        try {
            C77029n c77029n = this.node;
            if (c77029n == null) {
                Intrinsics.m123828w("node");
                c77029n = null;
            }
            int iRound = Math.round(c77029n.m241512i().m61929n());
            int iM123969g = C41123b.m123969g(0, current);
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult2 = null;
            }
            int iM257705q = textLayoutResult2.m257705q(iM123969g);
            TextLayoutResult textLayoutResult3 = this.layoutResult;
            if (textLayoutResult3 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult3 = null;
            }
            float fM257710v = textLayoutResult3.m257710v(iM257705q) + iRound;
            TextLayoutResult textLayoutResult4 = this.layoutResult;
            if (textLayoutResult4 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult4 = null;
            }
            TextLayoutResult textLayoutResult5 = this.layoutResult;
            if (textLayoutResult5 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult5 = null;
            }
            if (fM257710v < textLayoutResult4.m257710v(textLayoutResult5.m257703n() - 1)) {
                TextLayoutResult textLayoutResult6 = this.layoutResult;
                if (textLayoutResult6 == null) {
                    Intrinsics.m123828w("layoutResult");
                } else {
                    textLayoutResult = textLayoutResult6;
                }
                iM257703n = textLayoutResult.m257706r(fM257710v);
            } else {
                TextLayoutResult textLayoutResult7 = this.layoutResult;
                if (textLayoutResult7 == null) {
                    Intrinsics.m123828w("layoutResult");
                } else {
                    textLayoutResult = textLayoutResult7;
                }
                iM257703n = textLayoutResult.m257703n();
            }
            return m14882c(iM123969g, m14966i(iM257703n - 1, f19517j) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: b */
    public int[] mo14905b(int current) {
        int iM257706r;
        TextLayoutResult textLayoutResult = null;
        if (m14883d().length() <= 0 || current <= 0) {
            return null;
        }
        try {
            C77029n c77029n = this.node;
            if (c77029n == null) {
                Intrinsics.m123828w("node");
                c77029n = null;
            }
            int iRound = Math.round(c77029n.m241512i().m61929n());
            int iM123974l = C41123b.m123974l(m14883d().length(), current);
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult2 = null;
            }
            int iM257705q = textLayoutResult2.m257705q(iM123974l);
            TextLayoutResult textLayoutResult3 = this.layoutResult;
            if (textLayoutResult3 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult3 = null;
            }
            float fM257710v = textLayoutResult3.m257710v(iM257705q) - iRound;
            if (fM257710v > 0.0f) {
                TextLayoutResult textLayoutResult4 = this.layoutResult;
                if (textLayoutResult4 == null) {
                    Intrinsics.m123828w("layoutResult");
                } else {
                    textLayoutResult = textLayoutResult4;
                }
                iM257706r = textLayoutResult.m257706r(fM257710v);
            } else {
                iM257706r = 0;
            }
            if (iM123974l == m14883d().length() && iM257706r < iM257705q) {
                iM257706r++;
            }
            return m14882c(m14966i(iM257706r, f19516i), iM123974l);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public final void m14967j(@NotNull String text, @NotNull TextLayoutResult layoutResult, @NotNull C77029n node) {
        m14885f(text);
        this.layoutResult = layoutResult;
        this.node = node;
    }

    public C3451d() {
        this.tempRect = new Rect();
    }
}
