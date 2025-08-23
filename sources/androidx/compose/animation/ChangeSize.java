package androidx.compose.animation;

import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001BL\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR2\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Landroidx/compose/animation/l;", "", "Landroidx/compose/ui/c;", "alignment", "Lkotlin/Function1;", "Ll2/r;", "Lkotlin/ParameterName;", "name", "fullSize", "size", "Lv/n0;", "animationSpec", "", "clip", "<init>", "(Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function1;Lv/n0;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/c;", "()Landroidx/compose/ui/c;", "b", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/n0;", "()Lv/n0;", "Z", "()Z", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.l, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class ChangeSize {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3070c alignment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<C42769r, C42769r> size;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC76931n0<C42769r> animationSpec;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean clip;

    /* JADX WARN: Multi-variable type inference failed */
    public ChangeSize(@NotNull InterfaceC3070c interfaceC3070c, @NotNull Function1<? super C42769r, C42769r> function1, @NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, boolean z14) {
        this.alignment = interfaceC3070c;
        this.size = function1;
        this.animationSpec = interfaceC76931n0;
        this.clip = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC76931n0<C42769r> m6455b() {
        return this.animationSpec;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<C42769r, C42769r> m6457d() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangeSize)) {
            return false;
        }
        ChangeSize changeSize = (ChangeSize) other;
        return Intrinsics.m123810e(this.alignment, changeSize.alignment) && Intrinsics.m123810e(this.size, changeSize.size) && Intrinsics.m123810e(this.animationSpec, changeSize.animationSpec) && this.clip == changeSize.clip;
    }

    public int hashCode() {
        return (((((this.alignment.hashCode() * 31) + this.size.hashCode()) * 31) + this.animationSpec.hashCode()) * 31) + Boolean.hashCode(this.clip);
    }

    @NotNull
    public String toString() {
        return "ChangeSize(alignment=" + this.alignment + ", size=" + this.size + ", animationSpec=" + this.animationSpec + ", clip=" + this.clip + ')';
    }
}
