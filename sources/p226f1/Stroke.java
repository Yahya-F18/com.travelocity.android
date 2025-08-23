package p226f1;

import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DrawScope.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0018B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010\u0006\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u0014R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m122960d2 = {"Lf1/k;", "Lf1/g;", "", OTUXParamsKeys.OT_UX_WIDTH, "miter", "Landroidx/compose/ui/graphics/h2;", "cap", "Landroidx/compose/ui/graphics/i2;", "join", "Landroidx/compose/ui/graphics/m1;", "pathEffect", "<init>", "(FFIILandroidx/compose/ui/graphics/m1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PhoneLaunchActivity.TAG, "()F", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "e", "Landroidx/compose/ui/graphics/m1;", "()Landroidx/compose/ui/graphics/m1;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f1.k, reason: from toString */
/* loaded from: classes.dex */
public final class Stroke extends AbstractC26245g {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f95201g = C3180h2.INSTANCE.m13359a();

    /* renamed from: h */
    public static final int f95202h = C3184i2.INSTANCE.m13388b();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float miter;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int cap;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int join;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InterfaceC3199m1 pathEffect;

    /* compiled from: DrawScope.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lf1/k$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "DefaultCap", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "", "DefaultMiter", "F", "HairlineWidth", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f1.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m77907a() {
            return Stroke.f95201g;
        }

        public Companion() {
        }
    }

    public /* synthetic */ Stroke(float f14, float f15, int i14, int i15, InterfaceC3199m1 interfaceC3199m1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, i14, i15, interfaceC3199m1);
    }

    /* renamed from: b, reason: from getter */
    public final int getCap() {
        return this.cap;
    }

    /* renamed from: c, reason: from getter */
    public final int getJoin() {
        return this.join;
    }

    /* renamed from: d, reason: from getter */
    public final float getMiter() {
        return this.miter;
    }

    /* renamed from: e, reason: from getter */
    public final InterfaceC3199m1 getPathEffect() {
        return this.pathEffect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stroke)) {
            return false;
        }
        Stroke stroke = (Stroke) other;
        return this.width == stroke.width && this.miter == stroke.miter && C3180h2.m13356e(this.cap, stroke.cap) && C3184i2.m13384e(this.join, stroke.join) && Intrinsics.m123810e(this.pathEffect, stroke.pathEffect);
    }

    /* renamed from: f, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.width) * 31) + Float.hashCode(this.miter)) * 31) + C3180h2.m13357f(this.cap)) * 31) + C3184i2.m13385f(this.join)) * 31;
        InterfaceC3199m1 interfaceC3199m1 = this.pathEffect;
        return iHashCode + (interfaceC3199m1 != null ? interfaceC3199m1.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Stroke(width=" + this.width + ", miter=" + this.miter + ", cap=" + ((Object) C3180h2.m13358g(this.cap)) + ", join=" + ((Object) C3184i2.m13386g(this.join)) + ", pathEffect=" + this.pathEffect + ')';
    }

    public /* synthetic */ Stroke(float f14, float f15, int i14, int i15, InterfaceC3199m1 interfaceC3199m1, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0.0f : f14, (i16 & 2) != 0 ? 4.0f : f15, (i16 & 4) != 0 ? f95201g : i14, (i16 & 8) != 0 ? f95202h : i15, (i16 & 16) != 0 ? null : interfaceC3199m1, null);
    }

    public Stroke(float f14, float f15, int i14, int i15, InterfaceC3199m1 interfaceC3199m1) {
        super(null);
        this.width = f14;
        this.miter = f15;
        this.cap = i14;
        this.join = i15;
        this.pathEffect = interfaceC3199m1;
    }
}
