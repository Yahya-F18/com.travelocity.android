package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53480p1;
import kotlin.InterfaceC53429e1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimatedContent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0010\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/animation/n;", "", "Landroidx/compose/animation/u;", "targetContentEnter", "Landroidx/compose/animation/w;", "initialContentExit", "", "targetContentZIndex", "Landroidx/compose/animation/t0;", "sizeTransform", "<init>", "(Landroidx/compose/animation/u;Landroidx/compose/animation/w;FLandroidx/compose/animation/t0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/animation/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/animation/u;", "b", "Landroidx/compose/animation/w;", "()Landroidx/compose/animation/w;", "<set-?>", "Ln0/e1;", "d", "()F", "setTargetContentZIndex", "(F)V", "Landroidx/compose/animation/t0;", "()Landroidx/compose/animation/t0;", "e", "(Landroidx/compose/animation/t0;)V", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.n */
/* loaded from: classes.dex */
public final class C1827n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1840u targetContentEnter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1844w initialContentExit;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 targetContentZIndex;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC1839t0 sizeTransform;

    public C1827n(@NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w, float f14, InterfaceC1839t0 interfaceC1839t0) {
        this.targetContentEnter = abstractC1840u;
        this.initialContentExit = abstractC1844w;
        this.targetContentZIndex = C53480p1.m167583a(f14);
        this.sizeTransform = interfaceC1839t0;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC1844w getInitialContentExit() {
        return this.initialContentExit;
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC1839t0 getSizeTransform() {
        return this.sizeTransform;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC1840u getTargetContentEnter() {
        return this.targetContentEnter;
    }

    /* renamed from: d */
    public final float m6467d() {
        return this.targetContentZIndex.mo12771a();
    }

    /* renamed from: e */
    public final void m6468e(InterfaceC1839t0 interfaceC1839t0) {
        this.sizeTransform = interfaceC1839t0;
    }

    public /* synthetic */ C1827n(AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, float f14, InterfaceC1839t0 interfaceC1839t0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC1840u, abstractC1844w, (i14 & 4) != 0 ? 0.0f : f14, (i14 & 8) != 0 ? C1802b.m6344d(false, null, 3, null) : interfaceC1839t0);
    }
}
