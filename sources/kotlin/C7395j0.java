package kotlin;

import android.graphics.Typeface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC7421w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p227f2.InterfaceC26273k;

/* compiled from: PlatformFontFamilyTypefaceAdapter.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lc2/j0;", "", "<init>", "()V", "Lc2/u0;", "typefaceRequest", "Lc2/k0;", "platformFontLoader", "Lkotlin/Function1;", "Lc2/w0$b;", "", "onAsyncCompletion", "createDefaultTypeface", "Lc2/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/u0;Lc2/k0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lc2/w0;", "Lc2/m0;", "Lc2/m0;", "platformTypefaceResolver", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.j0 */
/* loaded from: classes.dex */
public final class C7395j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7401m0 platformTypefaceResolver = C7405o0.m31132a();

    /* renamed from: a */
    public InterfaceC7421w0 m31113a(@NotNull TypefaceRequest typefaceRequest, @NotNull InterfaceC7397k0 platformFontLoader, @NotNull Function1<? super InterfaceC7421w0.b, Unit> onAsyncCompletion, @NotNull Function1<? super TypefaceRequest, ? extends Object> createDefaultTypeface) {
        Typeface typefaceM78014a;
        AbstractC7402n fontFamily = typefaceRequest.getFontFamily();
        if (fontFamily == null ? true : fontFamily instanceof C7396k) {
            typefaceM78014a = this.platformTypefaceResolver.mo31118a(typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle());
        } else if (fontFamily instanceof C7391h0) {
            typefaceM78014a = this.platformTypefaceResolver.mo31119b((C7391h0) typefaceRequest.getFontFamily(), typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle());
        } else {
            if (!(fontFamily instanceof LoadedFontFamily)) {
                return null;
            }
            InterfaceC7411r0 typeface = ((LoadedFontFamily) typefaceRequest.getFontFamily()).getTypeface();
            Intrinsics.m123813h(typeface, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidTypeface");
            typefaceM78014a = ((InterfaceC26273k) typeface).m78014a(typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle(), typefaceRequest.getFontSynthesis());
        }
        return new InterfaceC7421w0.b(typefaceM78014a, false, 2, null);
    }
}
