package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.EnumC33518i;
import p724x1.TextLayoutResult;

/* compiled from: AccessibilityIterators.android.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/platform/c;", "Landroidx/compose/ui/platform/a;", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/o0;", "layoutResult", "", "j", "(Ljava/lang/String;Lx1/o0;)V", "", "current", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[I", "b", "lineNumber", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "i", "(ILi2/i;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx1/o0;", "d", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.c */
/* loaded from: classes.dex */
public final class C3446c extends AbstractC3436a {

    /* renamed from: f */
    public static C3446c f19465f;

    /* renamed from: c, reason: from kotlin metadata */
    public TextLayoutResult layoutResult;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f19464e = 8;

    /* renamed from: g */
    @NotNull
    public static final EnumC33518i f19466g = EnumC33518i.Rtl;

    /* renamed from: h */
    @NotNull
    public static final EnumC33518i f19467h = EnumC33518i.Ltr;

    /* compiled from: AccessibilityIterators.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/c$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/platform/c;", "Li2/i;", "DirectionEnd", "Li2/i;", "DirectionStart", "lineInstance", "Landroidx/compose/ui/platform/c;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C3446c m14918a() {
            if (C3446c.f19465f == null) {
                C3446c.f19465f = new C3446c(null);
            }
            C3446c c3446c = C3446c.f19465f;
            Intrinsics.m123813h(c3446c, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
            return c3446c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3446c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: a */
    public int[] mo14904a(int current) {
        int iM257705q;
        if (m14883d().length() <= 0 || current >= m14883d().length()) {
            return null;
        }
        if (current < 0) {
            TextLayoutResult textLayoutResult = this.layoutResult;
            if (textLayoutResult == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult = null;
            }
            iM257705q = textLayoutResult.m257705q(0);
        } else {
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult2 = null;
            }
            int iM257705q2 = textLayoutResult2.m257705q(current);
            iM257705q = m14916i(iM257705q2, f19466g) == current ? iM257705q2 : iM257705q2 + 1;
        }
        TextLayoutResult textLayoutResult3 = this.layoutResult;
        if (textLayoutResult3 == null) {
            Intrinsics.m123828w("layoutResult");
            textLayoutResult3 = null;
        }
        if (iM257705q >= textLayoutResult3.m257703n()) {
            return null;
        }
        return m14882c(m14916i(iM257705q, f19466g), m14916i(iM257705q, f19467h) + 1);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: b */
    public int[] mo14905b(int current) {
        int iM257705q;
        if (m14883d().length() <= 0 || current <= 0) {
            return null;
        }
        if (current > m14883d().length()) {
            TextLayoutResult textLayoutResult = this.layoutResult;
            if (textLayoutResult == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult = null;
            }
            iM257705q = textLayoutResult.m257705q(m14883d().length());
        } else {
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                Intrinsics.m123828w("layoutResult");
                textLayoutResult2 = null;
            }
            int iM257705q2 = textLayoutResult2.m257705q(current);
            iM257705q = m14916i(iM257705q2, f19467h) + 1 == current ? iM257705q2 : iM257705q2 - 1;
        }
        if (iM257705q < 0) {
            return null;
        }
        return m14882c(m14916i(iM257705q, f19466g), m14916i(iM257705q, f19467h) + 1);
    }

    /* renamed from: i */
    public final int m14916i(int lineNumber, EnumC33518i direction) {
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

    /* renamed from: j */
    public final void m14917j(@NotNull String text, @NotNull TextLayoutResult layoutResult) {
        m14885f(text);
        this.layoutResult = layoutResult;
    }

    public C3446c() {
    }
}
