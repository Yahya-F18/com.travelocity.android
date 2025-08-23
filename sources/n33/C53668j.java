package n33;

import android.graphics.drawable.PictureDrawable;
import ce0.C8015g;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ee0.InterfaceC24630u;
import ke0.C40275b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qe0.InterfaceC62279e;
import ze0.C87149g;

/* compiled from: SvgDrawableTranscoder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ln33/j;", "Lqe0/e;", "Lze0/g;", "Landroid/graphics/drawable/PictureDrawable;", "<init>", "()V", "Lee0/u;", "toTranscode", "Lce0/g;", UrlParamsAndKeys.optionsParam, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lee0/u;Lce0/g;)Lee0/u;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.j */
/* loaded from: classes3.dex */
public final class C53668j implements InterfaceC62279e<C87149g, PictureDrawable> {
    @Override // qe0.InterfaceC62279e
    /* renamed from: a */
    public InterfaceC24630u<PictureDrawable> mo168283a(@NotNull InterfaceC24630u<C87149g> toTranscode, @NotNull C8015g options) {
        Intrinsics.checkNotNullParameter(toTranscode, "toTranscode");
        Intrinsics.checkNotNullParameter(options, "options");
        C87149g c87149g = toTranscode.get();
        Intrinsics.checkNotNullExpressionValue(c87149g, "get(...)");
        return new C40275b(new PictureDrawable(c87149g.m273540p()));
    }
}
