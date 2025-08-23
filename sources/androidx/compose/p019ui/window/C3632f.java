package androidx.compose.p019ui.window;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidDialog.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nB'\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u000bB'\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/window/f;", "", "", "dismissOnBackPress", "dismissOnClickOutside", "Landroidx/compose/ui/window/o;", "securePolicy", "usePlatformDefaultWidth", "decorFitsSystemWindows", "<init>", "(ZZLandroidx/compose/ui/window/o;ZZ)V", "(ZZZ)V", "(ZZLandroidx/compose/ui/window/o;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/window/o;", "d", "()Landroidx/compose/ui/window/o;", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.window.f */
/* loaded from: classes.dex */
public final class C3632f {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean dismissOnBackPress;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean dismissOnClickOutside;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC3641o securePolicy;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean usePlatformDefaultWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean decorFitsSystemWindows;

    public C3632f() {
        this(false, false, null, false, false, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getDecorFitsSystemWindows() {
        return this.decorFitsSystemWindows;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getDismissOnBackPress() {
        return this.dismissOnBackPress;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getDismissOnClickOutside() {
        return this.dismissOnClickOutside;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC3641o getSecurePolicy() {
        return this.securePolicy;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getUsePlatformDefaultWidth() {
        return this.usePlatformDefaultWidth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C3632f)) {
            return false;
        }
        C3632f c3632f = (C3632f) other;
        return this.dismissOnBackPress == c3632f.dismissOnBackPress && this.dismissOnClickOutside == c3632f.dismissOnClickOutside && this.securePolicy == c3632f.securePolicy && this.usePlatformDefaultWidth == c3632f.usePlatformDefaultWidth && this.decorFitsSystemWindows == c3632f.decorFitsSystemWindows;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.dismissOnBackPress) * 31) + Boolean.hashCode(this.dismissOnClickOutside)) * 31) + this.securePolicy.hashCode()) * 31) + Boolean.hashCode(this.usePlatformDefaultWidth)) * 31) + Boolean.hashCode(this.decorFitsSystemWindows);
    }

    public C3632f(boolean z14, boolean z15, @NotNull EnumC3641o enumC3641o, boolean z16, boolean z17) {
        this.dismissOnBackPress = z14;
        this.dismissOnClickOutside = z15;
        this.securePolicy = enumC3641o;
        this.usePlatformDefaultWidth = z16;
        this.decorFitsSystemWindows = z17;
    }

    public /* synthetic */ C3632f(boolean z14, boolean z15, EnumC3641o enumC3641o, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? true : z15, (i14 & 4) != 0 ? EnumC3641o.Inherit : enumC3641o, (i14 & 8) != 0 ? true : z16, (i14 & 16) != 0 ? true : z17);
    }

    public /* synthetic */ C3632f(boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? true : z15, (i14 & 4) != 0 ? true : z16);
    }

    public C3632f(boolean z14, boolean z15, boolean z16) {
        this(z14, z15, EnumC3641o.Inherit, z16, true);
    }

    public /* synthetic */ C3632f(boolean z14, boolean z15, EnumC3641o enumC3641o, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? true : z15, (i14 & 4) != 0 ? EnumC3641o.Inherit : enumC3641o);
    }

    @Deprecated
    public /* synthetic */ C3632f(boolean z14, boolean z15, EnumC3641o enumC3641o) {
        this(z14, z15, enumC3641o, true, true);
    }
}
