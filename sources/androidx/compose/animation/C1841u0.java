package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;

/* compiled from: AnimatedContent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012<\u0010\u000b\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u0004¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012RM\u0010\u000b\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/animation/u0;", "Landroidx/compose/animation/t0;", "", "clip", "Lkotlin/Function2;", "Ll2/r;", "Lkotlin/ParameterName;", "name", "initialSize", "targetSize", "Lv/n0;", "sizeAnimationSpec", "<init>", "(ZLkotlin/jvm/functions/Function2;)V", "b", "(JJ)Lv/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "Lkotlin/jvm/functions/Function2;", "getSizeAnimationSpec", "()Lkotlin/jvm/functions/Function2;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.u0 */
/* loaded from: classes.dex */
public final class C1841u0 implements InterfaceC1839t0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean clip;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<C42769r, C42769r, InterfaceC76931n0<C42769r>> sizeAnimationSpec;

    /* JADX WARN: Multi-variable type inference failed */
    public C1841u0(boolean z14, @NotNull Function2<? super C42769r, ? super C42769r, ? extends InterfaceC76931n0<C42769r>> function2) {
        this.clip = z14;
        this.sizeAnimationSpec = function2;
    }

    @Override // androidx.compose.animation.InterfaceC1839t0
    /* renamed from: a, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    @Override // androidx.compose.animation.InterfaceC1839t0
    @NotNull
    /* renamed from: b */
    public InterfaceC76931n0<C42769r> mo6602b(long initialSize, long targetSize) {
        return this.sizeAnimationSpec.invoke(C42769r.m134841b(initialSize), C42769r.m134841b(targetSize));
    }
}
