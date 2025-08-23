package androidx.compose.foundation.lazy.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.AnimationState;
import kotlin.C76926m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyAnimateScroll.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/e;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "itemOffset", "Lv/k;", "", "Lv/m;", "previousAnimation", "<init>", "(ILv/k;)V", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "e", "Lv/k;", "b", "()Lv/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.e */
/* loaded from: classes.dex */
public final class C2157e extends CancellationException {

    /* renamed from: d, reason: from kotlin metadata */
    public final int itemOffset;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AnimationState<Float, C76926m> previousAnimation;

    public C2157e(int i14, @NotNull AnimationState<Float, C76926m> animationState) {
        this.itemOffset = i14;
        this.previousAnimation = animationState;
    }

    /* renamed from: a, reason: from getter */
    public final int getItemOffset() {
        return this.itemOffset;
    }

    @NotNull
    /* renamed from: b */
    public final AnimationState<Float, C76926m> m8037b() {
        return this.previousAnimation;
    }
}
