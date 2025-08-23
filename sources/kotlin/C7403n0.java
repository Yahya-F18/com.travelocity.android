package kotlin;

import android.graphics.Typeface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C7423y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformTypefaces.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ*\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Lc2/n0;", "Lc2/m0;", "<init>", "()V", "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Landroid/graphics/Typeface;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/d0;I)Landroid/graphics/Typeface;", "Lc2/h0;", "name", "b", "(Lc2/h0;Lc2/d0;I)Landroid/graphics/Typeface;", "", "genericFontFamily", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lc2/d0;I)Landroid/graphics/Typeface;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.n0 */
/* loaded from: classes.dex */
public final class C7403n0 implements InterfaceC7401m0 {
    @Override // kotlin.InterfaceC7401m0
    @NotNull
    /* renamed from: a */
    public Typeface mo31118a(@NotNull FontWeight fontWeight, int fontStyle) {
        return m31130c(null, fontWeight, fontStyle);
    }

    @Override // kotlin.InterfaceC7401m0
    @NotNull
    /* renamed from: b */
    public Typeface mo31119b(@NotNull C7391h0 name, @NotNull FontWeight fontWeight, int fontStyle) {
        return m31130c(name.getName(), fontWeight, fontStyle);
    }

    /* renamed from: c */
    public final Typeface m31130c(String genericFontFamily, FontWeight fontWeight, int fontStyle) {
        C7423y.Companion companion = C7423y.INSTANCE;
        if (C7423y.m31189f(fontStyle, companion.m31194b()) && Intrinsics.m123810e(fontWeight, FontWeight.INSTANCE.m31078d()) && (genericFontFamily == null || genericFontFamily.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(genericFontFamily == null ? Typeface.DEFAULT : Typeface.create(genericFontFamily, 0), fontWeight.m31074s(), C7423y.m31189f(fontStyle, companion.m31193a()));
    }
}
