package p307i2;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p437n2.C53612b;
import p724x1.C81405f0;

/* compiled from: TextForegroundStyle.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u0003*\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"Li2/n;", "start", "stop", "", "fraction", "b", "(Li2/n;Li2/n;F)Li2/n;", "Landroidx/compose/ui/graphics/Color;", "alpha", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JF)J", "Lkotlin/Function0;", "block", "d", "(FLkotlin/jvm/functions/Function0;)F", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: i2.m */
/* loaded from: classes.dex */
public final class C33522m {
    @NotNull
    /* renamed from: b */
    public static final InterfaceC33523n m99562b(@NotNull InterfaceC33523n interfaceC33523n, @NotNull InterfaceC33523n interfaceC33523n2, float f14) {
        boolean z14 = interfaceC33523n instanceof BrushStyle;
        return (z14 || (interfaceC33523n2 instanceof BrushStyle)) ? (z14 && (interfaceC33523n2 instanceof BrushStyle)) ? InterfaceC33523n.INSTANCE.m99567a((AbstractC3154b0) C81405f0.m257584d(((BrushStyle) interfaceC33523n).mo99424e(), ((BrushStyle) interfaceC33523n2).mo99424e(), f14), C53612b.m168073b(interfaceC33523n.getAlpha(), interfaceC33523n2.getAlpha(), f14)) : (InterfaceC33523n) C81405f0.m257584d(interfaceC33523n, interfaceC33523n2, f14) : InterfaceC33523n.INSTANCE.m99568b(ColorKt.m279786lerpjxsXWHM(interfaceC33523n.getValue(), interfaceC33523n2.getValue(), f14));
    }

    /* renamed from: c */
    public static final long m99563c(long j14, float f14) {
        return (Float.isNaN(f14) || f14 >= 1.0f) ? j14 : Color.m13120n(j14, Color.m13123q(j14) * f14, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* renamed from: d */
    public static final float m99564d(float f14, Function0<Float> function0) {
        return Float.isNaN(f14) ? function0.invoke().floatValue() : f14;
    }
}
