package p306i1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.C3203n1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageVector.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b7\u00104R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\b8\u00104R\u001d\u0010\u0011\u001a\u00020\u00108\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b:\u0010!R\u001d\u0010\u0013\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b;\u0010+\u001a\u0004\b<\u0010!R\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b=\u00104R\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b>\u00104R\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b?\u00104R\u0017\u0010\u0017\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b@\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, m122960d2 = {"Li1/m;", "Li1/k;", "", "name", "", "Li1/e;", "pathData", "Landroidx/compose/ui/graphics/n1;", "pathFillType", "Landroidx/compose/ui/graphics/b0;", "fill", "", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "Landroidx/compose/ui/graphics/h2;", "strokeLineCap", "Landroidx/compose/ui/graphics/i2;", "strokeLineJoin", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "<init>", "(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/b0;FFIIFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "e", "Ljava/util/List;", "n", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "I", "o", "g", "Landroidx/compose/ui/graphics/b0;", "b", "()Landroidx/compose/ui/graphics/b0;", "h", "F", "j", "()F", "i", "p", "q", Defaults.ABLY_VERSION_PARAM, "l", "s", "m", "t", "u", "A", "w", "y", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i1.m */
/* loaded from: classes.dex */
public final class C33482m extends AbstractC33480k {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC33474e> pathData;

    /* renamed from: f, reason: from kotlin metadata */
    public final int pathFillType;

    /* renamed from: g, reason: from kotlin metadata */
    public final AbstractC3154b0 fill;

    /* renamed from: h, reason: from kotlin metadata */
    public final float fillAlpha;

    /* renamed from: i, reason: from kotlin metadata */
    public final AbstractC3154b0 stroke;

    /* renamed from: j, reason: from kotlin metadata */
    public final float strokeAlpha;

    /* renamed from: k, reason: from kotlin metadata */
    public final float strokeLineWidth;

    /* renamed from: l, reason: from kotlin metadata */
    public final int strokeLineCap;

    /* renamed from: m, reason: from kotlin metadata */
    public final int strokeLineJoin;

    /* renamed from: n, reason: from kotlin metadata */
    public final float strokeLineMiter;

    /* renamed from: o, reason: from kotlin metadata */
    public final float trimPathStart;

    /* renamed from: p, reason: from kotlin metadata */
    public final float trimPathEnd;

    /* renamed from: q, reason: from kotlin metadata */
    public final float trimPathOffset;

    public /* synthetic */ C33482m(String str, List list, int i14, AbstractC3154b0 abstractC3154b0, float f14, AbstractC3154b0 abstractC3154b02, float f15, float f16, int i15, int i16, float f17, float f18, float f19, float f24, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i14, abstractC3154b0, f14, abstractC3154b02, f15, f16, i15, i16, f17, f18, f19, f24);
    }

    /* renamed from: A, reason: from getter */
    public final float getTrimPathStart() {
        return this.trimPathStart;
    }

    /* renamed from: b, reason: from getter */
    public final AbstractC3154b0 getFill() {
        return this.fill;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && C33482m.class == other.getClass()) {
            C33482m c33482m = (C33482m) other;
            return Intrinsics.m123810e(this.name, c33482m.name) && Intrinsics.m123810e(this.fill, c33482m.fill) && this.fillAlpha == c33482m.fillAlpha && Intrinsics.m123810e(this.stroke, c33482m.stroke) && this.strokeAlpha == c33482m.strokeAlpha && this.strokeLineWidth == c33482m.strokeLineWidth && C3180h2.m13356e(this.strokeLineCap, c33482m.strokeLineCap) && C3184i2.m13384e(this.strokeLineJoin, c33482m.strokeLineJoin) && this.strokeLineMiter == c33482m.strokeLineMiter && this.trimPathStart == c33482m.trimPathStart && this.trimPathEnd == c33482m.trimPathEnd && this.trimPathOffset == c33482m.trimPathOffset && C3203n1.m13501d(this.pathFillType, c33482m.pathFillType) && Intrinsics.m123810e(this.pathData, c33482m.pathData);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.pathData.hashCode()) * 31;
        AbstractC3154b0 abstractC3154b0 = this.fill;
        int iHashCode2 = (((iHashCode + (abstractC3154b0 != null ? abstractC3154b0.hashCode() : 0)) * 31) + Float.hashCode(this.fillAlpha)) * 31;
        AbstractC3154b0 abstractC3154b02 = this.stroke;
        return ((((((((((((((((((iHashCode2 + (abstractC3154b02 != null ? abstractC3154b02.hashCode() : 0)) * 31) + Float.hashCode(this.strokeAlpha)) * 31) + Float.hashCode(this.strokeLineWidth)) * 31) + C3180h2.m13357f(this.strokeLineCap)) * 31) + C3184i2.m13385f(this.strokeLineJoin)) * 31) + Float.hashCode(this.strokeLineMiter)) * 31) + Float.hashCode(this.trimPathStart)) * 31) + Float.hashCode(this.trimPathEnd)) * 31) + Float.hashCode(this.trimPathOffset)) * 31) + C3203n1.m13502e(this.pathFillType);
    }

    /* renamed from: j, reason: from getter */
    public final float getFillAlpha() {
        return this.fillAlpha;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: n */
    public final List<AbstractC33474e> m99357n() {
        return this.pathData;
    }

    /* renamed from: o, reason: from getter */
    public final int getPathFillType() {
        return this.pathFillType;
    }

    /* renamed from: p, reason: from getter */
    public final AbstractC3154b0 getStroke() {
        return this.stroke;
    }

    /* renamed from: q, reason: from getter */
    public final float getStrokeAlpha() {
        return this.strokeAlpha;
    }

    /* renamed from: s, reason: from getter */
    public final int getStrokeLineCap() {
        return this.strokeLineCap;
    }

    /* renamed from: t, reason: from getter */
    public final int getStrokeLineJoin() {
        return this.strokeLineJoin;
    }

    /* renamed from: u, reason: from getter */
    public final float getStrokeLineMiter() {
        return this.strokeLineMiter;
    }

    /* renamed from: v, reason: from getter */
    public final float getStrokeLineWidth() {
        return this.strokeLineWidth;
    }

    /* renamed from: w, reason: from getter */
    public final float getTrimPathEnd() {
        return this.trimPathEnd;
    }

    /* renamed from: y, reason: from getter */
    public final float getTrimPathOffset() {
        return this.trimPathOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C33482m(String str, List<? extends AbstractC33474e> list, int i14, AbstractC3154b0 abstractC3154b0, float f14, AbstractC3154b0 abstractC3154b02, float f15, float f16, int i15, int i16, float f17, float f18, float f19, float f24) {
        super(null);
        this.name = str;
        this.pathData = list;
        this.pathFillType = i14;
        this.fill = abstractC3154b0;
        this.fillAlpha = f14;
        this.stroke = abstractC3154b02;
        this.strokeAlpha = f15;
        this.strokeLineWidth = f16;
        this.strokeLineCap = i15;
        this.strokeLineJoin = i16;
        this.strokeLineMiter = f17;
        this.trimPathStart = f18;
        this.trimPathEnd = f19;
        this.trimPathOffset = f24;
    }
}
