package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/animation/u;", "", "<init>", "()V", "enter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/animation/u;)Landroidx/compose/animation/u;", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/animation/a1;", "b", "()Landroidx/compose/animation/a1;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/animation/v;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.u */
/* loaded from: classes.dex */
public abstract class AbstractC1840u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC1840u f8987b = new C1842v(new TransitionData(null, null, null, null, false, null, 63, null));

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/animation/u$a;", "", "<init>", "()V", "Landroidx/compose/animation/u;", "None", "Landroidx/compose/animation/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/animation/u;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.u$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC1840u m6606a() {
            return AbstractC1840u.f8987b;
        }

        public Companion() {
        }
    }

    public /* synthetic */ AbstractC1840u(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: b */
    public abstract TransitionData mo6604b();

    @NotNull
    /* renamed from: c */
    public final AbstractC1840u m6605c(@NotNull AbstractC1840u enter) {
        Fade fade = enter.mo6604b().getFade();
        if (fade == null) {
            fade = mo6604b().getFade();
        }
        Slide slide = enter.mo6604b().getSlide();
        if (slide == null) {
            slide = mo6604b().getSlide();
        }
        ChangeSize changeSize = enter.mo6604b().getChangeSize();
        if (changeSize == null) {
            changeSize = mo6604b().getChangeSize();
        }
        Scale scale = enter.mo6604b().getScale();
        if (scale == null) {
            scale = mo6604b().getScale();
        }
        return new C1842v(new TransitionData(fade, slide, changeSize, scale, false, C41077t.m123597q(mo6604b().m6336b(), enter.mo6604b().m6336b()), 16, null));
    }

    public boolean equals(Object other) {
        return (other instanceof AbstractC1840u) && Intrinsics.m123810e(((AbstractC1840u) other).mo6604b(), mo6604b());
    }

    public int hashCode() {
        return mo6604b().hashCode();
    }

    @NotNull
    public String toString() {
        if (Intrinsics.m123810e(this, f8987b)) {
            return "EnterTransition.None";
        }
        TransitionData transitionDataMo6604b = mo6604b();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("EnterTransition: \nFade - ");
        Fade fade = transitionDataMo6604b.getFade();
        sb4.append(fade != null ? fade.toString() : null);
        sb4.append(",\nSlide - ");
        Slide slide = transitionDataMo6604b.getSlide();
        sb4.append(slide != null ? slide.toString() : null);
        sb4.append(",\nShrink - ");
        ChangeSize changeSize = transitionDataMo6604b.getChangeSize();
        sb4.append(changeSize != null ? changeSize.toString() : null);
        sb4.append(",\nScale - ");
        Scale scale = transitionDataMo6604b.getScale();
        sb4.append(scale != null ? scale.toString() : null);
        return sb4.toString();
    }

    public AbstractC1840u() {
    }
}
