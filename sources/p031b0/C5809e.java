package p031b0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p724x1.C81433t0;

/* compiled from: TextFieldCharSequence.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lb0/d;", "", "maxChars", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb0/d;I)Ljava/lang/CharSequence;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb0/d;)Ljava/lang/CharSequence;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: b0.e */
/* loaded from: classes.dex */
public final class C5809e {
    @NotNull
    /* renamed from: a */
    public static final CharSequence m26278a(@NotNull C5808d c5808d) {
        return c5808d.subSequence(C81433t0.m257765l(c5808d.getSelection()), C81433t0.m257764k(c5808d.getSelection()));
    }

    @NotNull
    /* renamed from: b */
    public static final CharSequence m26279b(@NotNull C5808d c5808d, int i14) {
        return c5808d.subSequence(C81433t0.m257764k(c5808d.getSelection()), Math.min(C81433t0.m257764k(c5808d.getSelection()) + i14, c5808d.length()));
    }

    @NotNull
    /* renamed from: c */
    public static final CharSequence m26280c(@NotNull C5808d c5808d, int i14) {
        return c5808d.subSequence(Math.max(0, C81433t0.m257765l(c5808d.getSelection()) - i14), C81433t0.m257765l(c5808d.getSelection()));
    }
}
