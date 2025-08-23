package androidx.compose.material3;

import androidx.compose.p019ui.window.EnumC3641o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModalBottomSheet.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/material3/b0;", "", "Landroidx/compose/ui/window/o;", "securePolicy", "", "shouldDismissOnBackPress", "<init>", "(Landroidx/compose/ui/window/o;Z)V", "(Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/window/o;", "()Landroidx/compose/ui/window/o;", "b", "Z", "()Z", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.b0 */
/* loaded from: classes.dex */
public final class C2926b0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC3641o securePolicy;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean shouldDismissOnBackPress;

    /* JADX WARN: Multi-variable type inference failed */
    public C2926b0() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC3641o getSecurePolicy() {
        return this.securePolicy;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getShouldDismissOnBackPress() {
        return this.shouldDismissOnBackPress;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C2926b0) && this.securePolicy == ((C2926b0) other).securePolicy;
    }

    public int hashCode() {
        return (this.securePolicy.hashCode() * 31) + Boolean.hashCode(this.shouldDismissOnBackPress);
    }

    public C2926b0(@NotNull EnumC3641o enumC3641o, boolean z14) {
        this.securePolicy = enumC3641o;
        this.shouldDismissOnBackPress = z14;
    }

    public /* synthetic */ C2926b0(EnumC3641o enumC3641o, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC3641o.Inherit : enumC3641o, (i14 & 2) != 0 ? true : z14);
    }

    public /* synthetic */ C2926b0(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14);
    }

    public C2926b0(boolean z14) {
        this(EnumC3641o.Inherit, z14);
    }
}
