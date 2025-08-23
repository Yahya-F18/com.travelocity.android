package p307i2;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3156b2;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextForegroundStyle.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b`\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0003J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0006\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\b8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, m122960d2 = {"Li2/n;", "", "other", "b", "(Li2/n;)Li2/n;", "Lkotlin/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function0;)Li2/n;", "Landroidx/compose/ui/graphics/Color;", "d", "()J", "color", "Landroidx/compose/ui/graphics/b0;", "e", "()Landroidx/compose/ui/graphics/b0;", "brush", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "alpha", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i2.n */
/* loaded from: classes.dex */
public interface InterfaceC33523n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f126636a;

    /* compiled from: TextForegroundStyle.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"Li2/n$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Li2/n;", "b", "(J)Li2/n;", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/b0;F)Li2/n;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i2.n$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f126636a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC33523n m99567a(AbstractC3154b0 brush, float alpha) {
            if (brush == null) {
                return b.f126637b;
            }
            if (brush instanceof SolidColor) {
                return m99568b(C33522m.m99563c(((SolidColor) brush).getValue(), alpha));
            }
            if (brush instanceof AbstractC3156b2) {
                return new BrushStyle((AbstractC3156b2) brush, alpha);
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC33523n m99568b(long color) {
            return color != 16 ? new ColorStyle(color, null) : b.f126637b;
        }
    }

    /* compiled from: TextForegroundStyle.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, m122960d2 = {"Li2/n$b;", "Li2/n;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "d", "()J", "color", "Landroidx/compose/ui/graphics/b0;", "e", "()Landroidx/compose/ui/graphics/b0;", "brush", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "alpha", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i2.n$b */
    public static final class b implements InterfaceC33523n {

        /* renamed from: b */
        @NotNull
        public static final b f126637b = new b();

        @Override // p307i2.InterfaceC33523n
        /* renamed from: a */
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // p307i2.InterfaceC33523n
        /* renamed from: d */
        public long getValue() {
            return Color.INSTANCE.m13138h();
        }

        @Override // p307i2.InterfaceC33523n
        /* renamed from: e */
        public AbstractC3154b0 mo99424e() {
            return null;
        }
    }

    /* compiled from: TextForegroundStyle.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i2.n$c */
    public static final class c extends Lambda implements Function0<Float> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(InterfaceC33523n.this.getAlpha());
        }
    }

    /* compiled from: TextForegroundStyle.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Li2/n;", "g", "()Li2/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: i2.n$d */
    public static final class d extends Lambda implements Function0<InterfaceC33523n> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC33523n invoke() {
            return InterfaceC33523n.this;
        }
    }

    /* renamed from: a */
    float getAlpha();

    @NotNull
    /* renamed from: b */
    default InterfaceC33523n m99565b(@NotNull InterfaceC33523n other) {
        boolean z14 = other instanceof BrushStyle;
        return (z14 && (this instanceof BrushStyle)) ? new BrushStyle(((BrushStyle) other).getValue(), C33522m.m99564d(other.getAlpha(), new c())) : (!z14 || (this instanceof BrushStyle)) ? (z14 || !(this instanceof BrushStyle)) ? other.m99566c(new d()) : this : other;
    }

    @NotNull
    /* renamed from: c */
    default InterfaceC33523n m99566c(@NotNull Function0<? extends InterfaceC33523n> other) {
        return !Intrinsics.m123810e(this, b.f126637b) ? this : other.invoke();
    }

    /* renamed from: d */
    long getValue();

    /* renamed from: e */
    AbstractC3154b0 mo99424e();
}
