package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutInfo.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/layout/p0;", "", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/layout/w;", "coordinates", "extra", "<init>", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/w;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/Modifier;", "b", "()Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/w;", "()Landroidx/compose/ui/layout/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "getExtra", "()Ljava/lang/Object;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.p0, reason: from toString */
/* loaded from: classes.dex */
public final class ModifierInfo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Modifier modifier;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3348w coordinates;

    /* renamed from: c, reason: from kotlin metadata */
    public final Object extra;

    public ModifierInfo(@NotNull Modifier modifier, @NotNull InterfaceC3348w interfaceC3348w, Object obj) {
        this.modifier = modifier;
        this.coordinates = interfaceC3348w;
        this.extra = obj;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC3348w getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @NotNull
    public String toString() {
        return "ModifierInfo(" + this.modifier + ", " + this.coordinates + ", " + this.extra + ')';
    }
}
