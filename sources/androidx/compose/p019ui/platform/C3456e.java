package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityIterators.android.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/platform/e;", "Landroidx/compose/ui/platform/a;", "<init>", "()V", "", "current", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[I", "b", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "j", "(I)Z", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.e */
/* loaded from: classes.dex */
public final class C3456e extends AbstractC3436a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static C3456e f19524d;

    /* compiled from: AccessibilityIterators.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/platform/e$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/platform/e;", "instance", "Landroidx/compose/ui/platform/e;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C3456e m14992a() {
            if (C3456e.f19524d == null) {
                C3456e.f19524d = new C3456e(null);
            }
            C3456e c3456e = C3456e.f19524d;
            Intrinsics.m123813h(c3456e, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
            return c3456e;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3456e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3461f
    /* renamed from: a */
    public int[] mo14904a(int current) {
        int length = m14883d().length();
        if (length <= 0 || current >= length) {
            return null;
        }
        if (current < 0) {
            current = 0;
        }
        while (current < length && m14883d().charAt(current) == '\n' && !m14991j(current)) {
            current++;
        }
        if (current >= length) {
            return null;
        }
        int i14 = current + 1;
        while (i14 < length && !m14990i(i14)) {
            i14++;
        }
        return m14882c(current, i14);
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
        while (current > 0 && m14883d().charAt(current - 1) == '\n' && !m14990i(current)) {
            current--;
        }
        if (current <= 0) {
            return null;
        }
        int i14 = current - 1;
        while (i14 > 0 && !m14991j(i14)) {
            i14--;
        }
        return m14882c(i14, current);
    }

    /* renamed from: i */
    public final boolean m14990i(int index) {
        if (index <= 0 || m14883d().charAt(index - 1) == '\n') {
            return false;
        }
        return index == m14883d().length() || m14883d().charAt(index) == '\n';
    }

    /* renamed from: j */
    public final boolean m14991j(int index) {
        if (m14883d().charAt(index) != '\n') {
            return index == 0 || m14883d().charAt(index - 1) == '\n';
        }
        return false;
    }

    public C3456e() {
    }
}
