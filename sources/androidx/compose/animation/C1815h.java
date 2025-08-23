package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.C76960v1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;

/* compiled from: AnimatedVisibility.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u0006R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/animation/h;", "Landroidx/compose/animation/g;", "Lv/v1;", "Landroidx/compose/animation/p;", "transition", "<init>", "(Lv/v1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/v1;", "()Lv/v1;", "setTransition", "Ln0/i1;", "Ll2/r;", "b", "Ln0/i1;", "()Ln0/i1;", "targetSize", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.h */
/* loaded from: classes.dex */
public final class C1815h implements InterfaceC1813g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C76960v1<EnumC1831p> transition;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<C42769r> targetSize = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);

    public C1815h(@NotNull C76960v1<EnumC1831p> c76960v1) {
        this.transition = c76960v1;
    }

    @Override // androidx.compose.animation.InterfaceC1813g
    @NotNull
    /* renamed from: a */
    public C76960v1<EnumC1831p> mo6354a() {
        return this.transition;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<C42769r> m6388b() {
        return this.targetSize;
    }
}
