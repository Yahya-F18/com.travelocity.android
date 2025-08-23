package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityIterators.android.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fR\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/platform/g;", "Landroidx/compose/ui/platform/a;", "Ljava/util/Locale;", C20314k.a.f69542n, "<init>", "(Ljava/util/Locale;)V", "", "l", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "k", "(I)Z", "i", "", TextNodeElement.JSON_PROPERTY_TEXT, "e", "(Ljava/lang/String;)V", "current", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[I", "b", "j", "Ljava/text/BreakIterator;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/text/BreakIterator;", "impl", "d", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.g */
/* loaded from: classes.dex */
public final class C3466g extends AbstractC3436a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f19535e = 8;

    /* renamed from: f */
    public static C3466g f19536f;

    /* renamed from: c, reason: from kotlin metadata */
    public BreakIterator impl;

    /* compiled from: AccessibilityIterators.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/g$a;", "", "<init>", "()V", "Ljava/util/Locale;", C20314k.a.f69542n, "Landroidx/compose/ui/platform/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Locale;)Landroidx/compose/ui/platform/g;", "instance", "Landroidx/compose/ui/platform/g;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C3466g m15047a(@NotNull Locale locale) {
            if (C3466g.f19536f == null) {
                C3466g.f19536f = new C3466g(locale, null);
            }
            C3466g c3466g = C3466g.f19536f;
            Intrinsics.m123813h(c3466g, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
            return c3466g;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3466g(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale);
    }

    /* renamed from: i */
    private final boolean m15043i(int index) {
        if (index <= 0 || !m15046j(index - 1)) {
            return false;
        }
        return index == m14883d().length() || !m15046j(index);
    }

    /* renamed from: k */
    private final boolean m15044k(int index) {
        if (m15046j(index)) {
            return index == 0 || !m15046j(index - 1);
        }
        return false;
    }

    /* renamed from: l */
    private final void m15045l(Locale locale) {
        this.impl = BreakIterator.getWordInstance(locale);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: a */
    public int[] mo14904a(int current) {
        if (m14883d().length() <= 0 || current >= m14883d().length()) {
            return null;
        }
        if (current < 0) {
            current = 0;
        }
        while (!m15046j(current) && !m15044k(current)) {
            BreakIterator breakIterator = this.impl;
            if (breakIterator == null) {
                Intrinsics.m123828w("impl");
                breakIterator = null;
            }
            current = breakIterator.following(current);
            if (current == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.impl;
        if (breakIterator2 == null) {
            Intrinsics.m123828w("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(current);
        if (iFollowing == -1 || !m15043i(iFollowing)) {
            return null;
        }
        return m14882c(current, iFollowing);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: b */
    public int[] mo14905b(int current) {
        int length = m14883d().length();
        if (length <= 0 || current <= 0) {
            return null;
        }
        if (current > length) {
            current = length;
        }
        while (current > 0 && !m15046j(current - 1) && !m15043i(current)) {
            BreakIterator breakIterator = this.impl;
            if (breakIterator == null) {
                Intrinsics.m123828w("impl");
                breakIterator = null;
            }
            current = breakIterator.preceding(current);
            if (current == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.impl;
        if (breakIterator2 == null) {
            Intrinsics.m123828w("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(current);
        if (iPreceding == -1 || !m15044k(iPreceding)) {
            return null;
        }
        return m14882c(iPreceding, current);
    }

    @Override // androidx.compose.p019ui.platform.AbstractC3436a
    /* renamed from: e */
    public void mo14884e(@NotNull String text) {
        super.mo14884e(text);
        BreakIterator breakIterator = this.impl;
        if (breakIterator == null) {
            Intrinsics.m123828w("impl");
            breakIterator = null;
        }
        breakIterator.setText(text);
    }

    /* renamed from: j */
    public final boolean m15046j(int index) {
        if (index < 0 || index >= m14883d().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m14883d().codePointAt(index));
    }

    public C3466g(Locale locale) {
        m15045l(locale);
    }
}
