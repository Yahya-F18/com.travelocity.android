package androidx.compose.foundation.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.TextStyle;

/* compiled from: TextFieldSize.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00101\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000f8\u0006@BX\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\u0017\u0010\u0011\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00062"}, m122960d2 = {"Landroidx/compose/foundation/text/u0;", "", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "Lx1/v0;", "resolvedStyle", "typeface", "<init>", "(Ll2/t;Ll2/d;Lc2/n$b;Lx1/v0;Ljava/lang/Object;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "setLayoutDirection", "(Ll2/t;)V", "b", "Ll2/d;", "getDensity", "()Ll2/d;", "setDensity", "(Ll2/d;)V", "Lc2/n$b;", "getFontFamilyResolver", "()Lc2/n$b;", "setFontFamilyResolver", "(Lc2/n$b;)V", "d", "Lx1/v0;", "getResolvedStyle", "()Lx1/v0;", "setResolvedStyle", "(Lx1/v0;)V", "e", "Ljava/lang/Object;", "getTypeface", "()Ljava/lang/Object;", "setTypeface", "(Ljava/lang/Object;)V", "<set-?>", PhoneLaunchActivity.TAG, "J", "minSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.u0 */
/* loaded from: classes.dex */
public final class C2643u0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public AbstractC7402n.b fontFamilyResolver;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public TextStyle resolvedStyle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Object typeface;

    /* renamed from: f, reason: from kotlin metadata */
    public long minSize = m10417a();

    public C2643u0(@NotNull EnumC42771t enumC42771t, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar, @NotNull TextStyle textStyle, @NotNull Object obj) {
        this.layoutDirection = enumC42771t;
        this.density = interfaceC42755d;
        this.fontFamilyResolver = bVar;
        this.resolvedStyle = textStyle;
        this.typeface = obj;
    }

    /* renamed from: a */
    public final long m10417a() {
        return C2573l0.m9826b(this.resolvedStyle, this.density, this.fontFamilyResolver, null, 0, 24, null);
    }

    /* renamed from: b, reason: from getter */
    public final long getMinSize() {
        return this.minSize;
    }

    /* renamed from: c */
    public final void m10419c(@NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density, @NotNull AbstractC7402n.b fontFamilyResolver, @NotNull TextStyle resolvedStyle, @NotNull Object typeface) {
        if (layoutDirection == this.layoutDirection && Intrinsics.m123810e(density, this.density) && Intrinsics.m123810e(fontFamilyResolver, this.fontFamilyResolver) && Intrinsics.m123810e(resolvedStyle, this.resolvedStyle) && Intrinsics.m123810e(typeface, this.typeface)) {
            return;
        }
        this.layoutDirection = layoutDirection;
        this.density = density;
        this.fontFamilyResolver = fontFamilyResolver;
        this.resolvedStyle = resolvedStyle;
        this.typeface = typeface;
        this.minSize = m10417a();
    }
}
