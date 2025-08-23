package androidx.compose.animation;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u0019\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b#\u0010(R'\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006+"}, m122960d2 = {"Landroidx/compose/animation/a1;", "", "Landroidx/compose/animation/y;", "fade", "Landroidx/compose/animation/w0;", "slide", "Landroidx/compose/animation/l;", "changeSize", "Landroidx/compose/animation/f0;", "scale", "", "hold", "", "effectsMap", "<init>", "(Landroidx/compose/animation/y;Landroidx/compose/animation/w0;Landroidx/compose/animation/l;Landroidx/compose/animation/f0;ZLjava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/animation/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/animation/y;", "b", "Landroidx/compose/animation/w0;", PhoneLaunchActivity.TAG, "()Landroidx/compose/animation/w0;", "Landroidx/compose/animation/l;", "()Landroidx/compose/animation/l;", "d", "Landroidx/compose/animation/f0;", "e", "()Landroidx/compose/animation/f0;", "Z", "()Z", "Ljava/util/Map;", "()Ljava/util/Map;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.a1, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class TransitionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Fade fade;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Slide slide;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ChangeSize changeSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Scale scale;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean hold;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Object, Object> effectsMap;

    public TransitionData() {
        this(null, null, null, null, false, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final ChangeSize getChangeSize() {
        return this.changeSize;
    }

    @NotNull
    /* renamed from: b */
    public final Map<Object, Object> m6336b() {
        return this.effectsMap;
    }

    /* renamed from: c, reason: from getter */
    public final Fade getFade() {
        return this.fade;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHold() {
        return this.hold;
    }

    /* renamed from: e, reason: from getter */
    public final Scale getScale() {
        return this.scale;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransitionData)) {
            return false;
        }
        TransitionData transitionData = (TransitionData) other;
        return Intrinsics.m123810e(this.fade, transitionData.fade) && Intrinsics.m123810e(this.slide, transitionData.slide) && Intrinsics.m123810e(this.changeSize, transitionData.changeSize) && Intrinsics.m123810e(this.scale, transitionData.scale) && this.hold == transitionData.hold && Intrinsics.m123810e(this.effectsMap, transitionData.effectsMap);
    }

    /* renamed from: f, reason: from getter */
    public final Slide getSlide() {
        return this.slide;
    }

    public int hashCode() {
        Fade fade = this.fade;
        int iHashCode = (fade == null ? 0 : fade.hashCode()) * 31;
        Slide slide = this.slide;
        int iHashCode2 = (iHashCode + (slide == null ? 0 : slide.hashCode())) * 31;
        ChangeSize changeSize = this.changeSize;
        int iHashCode3 = (iHashCode2 + (changeSize == null ? 0 : changeSize.hashCode())) * 31;
        Scale scale = this.scale;
        return ((((iHashCode3 + (scale != null ? scale.hashCode() : 0)) * 31) + Boolean.hashCode(this.hold)) * 31) + this.effectsMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "TransitionData(fade=" + this.fade + ", slide=" + this.slide + ", changeSize=" + this.changeSize + ", scale=" + this.scale + ", hold=" + this.hold + ", effectsMap=" + this.effectsMap + ')';
    }

    public TransitionData(Fade fade, Slide slide, ChangeSize changeSize, Scale scale, boolean z14, @NotNull Map<Object, Object> map) {
        this.fade = fade;
        this.slide = slide;
        this.changeSize = changeSize;
        this.scale = scale;
        this.hold = z14;
        this.effectsMap = map;
    }

    public /* synthetic */ TransitionData(Fade fade, Slide slide, ChangeSize changeSize, Scale scale, boolean z14, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : fade, (i14 & 2) != 0 ? null : slide, (i14 & 4) != 0 ? null : changeSize, (i14 & 8) != 0 ? null : scale, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? C41077t.m123590j() : map);
    }
}
