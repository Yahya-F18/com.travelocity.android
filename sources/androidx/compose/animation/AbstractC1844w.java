package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/animation/w;", "", "<init>", "()V", "exit", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/animation/w;)Landroidx/compose/animation/w;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "Landroidx/compose/animation/a1;", "b", "()Landroidx/compose/animation/a1;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/animation/x;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.w */
/* loaded from: classes.dex */
public abstract class AbstractC1844w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC1844w f9001b = new C1846x(new TransitionData(null, null, null, null, false, null, 63, null));

    /* renamed from: c */
    @NotNull
    public static final AbstractC1844w f9002c = new C1846x(new TransitionData(null, null, null, null, true, null, 47, null));

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/animation/w$a;", "", "<init>", "()V", "Landroidx/compose/animation/w;", "None", "Landroidx/compose/animation/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/animation/w;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.w$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC1844w m6616a() {
            return AbstractC1844w.f9001b;
        }

        public Companion() {
        }
    }

    public /* synthetic */ AbstractC1844w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: b */
    public abstract TransitionData mo6614b();

    @NotNull
    /* renamed from: c */
    public final AbstractC1844w m6615c(@NotNull AbstractC1844w exit) {
        Fade fade = exit.mo6614b().getFade();
        if (fade == null) {
            fade = mo6614b().getFade();
        }
        Slide slide = exit.mo6614b().getSlide();
        if (slide == null) {
            slide = mo6614b().getSlide();
        }
        ChangeSize changeSize = exit.mo6614b().getChangeSize();
        if (changeSize == null) {
            changeSize = mo6614b().getChangeSize();
        }
        Scale scale = exit.mo6614b().getScale();
        if (scale == null) {
            scale = mo6614b().getScale();
        }
        return new C1846x(new TransitionData(fade, slide, changeSize, scale, exit.mo6614b().getHold() || mo6614b().getHold(), C41077t.m123597q(mo6614b().m6336b(), exit.mo6614b().m6336b())));
    }

    public boolean equals(Object other) {
        return (other instanceof AbstractC1844w) && Intrinsics.m123810e(((AbstractC1844w) other).mo6614b(), mo6614b());
    }

    public int hashCode() {
        return mo6614b().hashCode();
    }

    @NotNull
    public String toString() {
        if (Intrinsics.m123810e(this, f9001b)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.m123810e(this, f9002c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        TransitionData transitionDataMo6614b = mo6614b();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("ExitTransition: \nFade - ");
        Fade fade = transitionDataMo6614b.getFade();
        sb4.append(fade != null ? fade.toString() : null);
        sb4.append(",\nSlide - ");
        Slide slide = transitionDataMo6614b.getSlide();
        sb4.append(slide != null ? slide.toString() : null);
        sb4.append(",\nShrink - ");
        ChangeSize changeSize = transitionDataMo6614b.getChangeSize();
        sb4.append(changeSize != null ? changeSize.toString() : null);
        sb4.append(",\nScale - ");
        Scale scale = transitionDataMo6614b.getScale();
        sb4.append(scale != null ? scale.toString() : null);
        sb4.append(",\nKeepUntilTransitionsFinished - ");
        sb4.append(transitionDataMo6614b.getHold());
        return sb4.toString();
    }

    public AbstractC1844w() {
    }
}
