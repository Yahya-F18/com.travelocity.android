package p196e1;

import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorSpace.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b&\u0018\u0000 62\u00020\u0001:\u0001#B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u0012H'¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0000H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'J'\u0010#\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000bH\u0007¢\u0006\u0004\b#\u0010\u0014J\u0019\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u0012H'¢\u0006\u0004\b\u0011\u0010\u0017J\u000f\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u00100\u001a\u0004\b1\u0010)R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b\u0010\u00103R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010/R\u0011\u00107\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b4\u0010/R\u0014\u0010:\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006;"}, m122960d2 = {"Le1/c;", "", "", "name", "Le1/b;", "model", "", "id", "<init>", "(Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V", CarsTestingTags.CHECKBOX_COMPONENT, "", PhoneLaunchActivity.TAG, "(I)F", "e", "r", "g", "b", "", "k", "(FFF)[F", Defaults.ABLY_VERSION_PARAM, "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "colorSpace", "Landroidx/compose/ui/graphics/Color;", "n", "(FFFFLe1/c;)J", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "h", "J", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "componentCount", "i", "()Z", "isSrgb", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e1.c */
/* loaded from: classes.dex */
public abstract class AbstractC23811c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata */
    public final long model;

    /* renamed from: c, reason: from kotlin metadata */
    public final int id;

    public /* synthetic */ AbstractC23811c(String str, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j14, i14);
    }

    @NotNull
    /* renamed from: a */
    public final float[] m69964a(float x14, float y14, float z14) {
        float[] fArr = new float[C23810b.m69958f(this.model)];
        fArr[0] = x14;
        fArr[1] = y14;
        fArr[2] = z14;
        return mo69946b(fArr);
    }

    @NotNull
    /* renamed from: b */
    public abstract float[] mo69946b(@NotNull float[] v14);

    /* renamed from: c */
    public final int m69965c() {
        return C23810b.m69958f(this.model);
    }

    /* renamed from: d, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: e */
    public abstract float mo69947e(int component);

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        AbstractC23811c abstractC23811c = (AbstractC23811c) other;
        if (this.id == abstractC23811c.id && Intrinsics.m123810e(this.name, abstractC23811c.name)) {
            return C23810b.m69957e(this.model, abstractC23811c.model);
        }
        return false;
    }

    /* renamed from: f */
    public abstract float mo69948f(int component);

    /* renamed from: g, reason: from getter */
    public final long getModel() {
        return this.model;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + C23810b.m69959g(this.model)) * 31) + this.id;
    }

    /* renamed from: i */
    public boolean getIsSrgb() {
        return false;
    }

    /* renamed from: j */
    public long mo69949j(float v04, float v14, float v24) {
        float[] fArrM69970k = m69970k(v04, v14, v24);
        float f14 = fArrM69970k[0];
        float f15 = fArrM69970k[1];
        return (Float.floatToRawIntBits(f14) << 32) | (4294967295L & Float.floatToRawIntBits(f15));
    }

    @NotNull
    /* renamed from: k */
    public final float[] m69970k(float r14, float g14, float b14) {
        return mo69950l(new float[]{r14, g14, b14});
    }

    @NotNull
    /* renamed from: l */
    public abstract float[] mo69950l(@NotNull float[] v14);

    /* renamed from: m */
    public float mo69951m(float v04, float v14, float v24) {
        return m69970k(v04, v14, v24)[2];
    }

    /* renamed from: n */
    public long mo69952n(float x14, float y14, float z14, float a14, @NotNull AbstractC23811c colorSpace) {
        float[] fArrM69964a = m69964a(x14, y14, z14);
        return ColorKt.Color(fArrM69964a[0], fArrM69964a[1], fArrM69964a[2], a14, colorSpace);
    }

    @NotNull
    public String toString() {
        return this.name + " (id=" + this.id + ", model=" + ((Object) C23810b.m69960h(this.model)) + ')';
    }

    public AbstractC23811c(String str, long j14, int i14) {
        this.name = str;
        this.model = j14;
        this.id = i14;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i14 < -1 || i14 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }
}
