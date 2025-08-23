package androidx.compose.foundation.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p052c3.C7442c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p423m3.C46032e2;

/* compiled from: WindowInsets.android.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R+\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020$8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010,\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010&\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Landroidx/compose/foundation/layout/f;", "Landroidx/compose/foundation/layout/y1;", "", "type", "", "name", "<init>", "(ILjava/lang/String;)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;Ll2/t;)I", "d", "(Ll2/d;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lm3/e2;", "windowInsetsCompat", "typeMask", "", "h", "(Lm3/e2;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "getType$foundation_layout_release", "Ljava/lang/String;", "Lc3/c;", "<set-?>", "Ln0/i1;", "e", "()Lc3/c;", PhoneLaunchActivity.TAG, "(Lc3/c;)V", "insets", "isVisible", "()Z", "g", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.f */
/* loaded from: classes.dex */
public final class C2004f implements InterfaceC2064y1 {

    /* renamed from: b, reason: from kotlin metadata */
    public final int type;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 insets = C53513x2.m167685f(C7442c.f38451e, null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isVisible = C53513x2.m167685f(Boolean.TRUE, null, 2, null);

    public C2004f(int i14, @NotNull String str) {
        this.type = i14;
        this.name = str;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: a */
    public int mo7241a(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return m7390e().f38452a;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: b */
    public int mo7242b(@NotNull InterfaceC42755d density) {
        return m7390e().f38455d;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: c */
    public int mo7243c(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return m7390e().f38454c;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: d */
    public int mo7244d(@NotNull InterfaceC42755d density) {
        return m7390e().f38453b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public final C7442c m7390e() {
        return (C7442c) this.insets.getValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C2004f) && this.type == ((C2004f) other).type;
    }

    /* renamed from: f */
    public final void m7391f(@NotNull C7442c c7442c) {
        this.insets.setValue(c7442c);
    }

    /* renamed from: g */
    public final void m7392g(boolean z14) {
        this.isVisible.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public final void m7393h(@NotNull C46032e2 windowInsetsCompat, int typeMask) {
        if (typeMask == 0 || (typeMask & this.type) != 0) {
            m7391f(windowInsetsCompat.m145178f(this.type));
            m7392g(windowInsetsCompat.m145189r(this.type));
        }
    }

    /* renamed from: hashCode, reason: from getter */
    public int getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return this.name + '(' + m7390e().f38452a + ", " + m7390e().f38453b + ", " + m7390e().f38454c + ", " + m7390e().f38455d + ')';
    }
}
