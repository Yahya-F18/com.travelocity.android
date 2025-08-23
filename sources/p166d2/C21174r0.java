package p166d2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.C81433t0;

/* compiled from: TextFieldValue.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ld2/q0;", "", "maxChars", "Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld2/q0;I)Lx1/d;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/q0;)Lx1/d;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.r0 */
/* loaded from: classes.dex */
public final class C21174r0 {
    @NotNull
    /* renamed from: a */
    public static final C81400d m62161a(@NotNull TextFieldValue textFieldValue) {
        return textFieldValue.getText().m257441s(textFieldValue.getSelection());
    }

    @NotNull
    /* renamed from: b */
    public static final C81400d m62162b(@NotNull TextFieldValue textFieldValue, int i14) {
        return textFieldValue.getText().subSequence(C81433t0.m257764k(textFieldValue.getSelection()), Math.min(C81433t0.m257764k(textFieldValue.getSelection()) + i14, textFieldValue.m62133h().length()));
    }

    @NotNull
    /* renamed from: c */
    public static final C81400d m62163c(@NotNull TextFieldValue textFieldValue, int i14) {
        return textFieldValue.getText().subSequence(Math.max(0, C81433t0.m257765l(textFieldValue.getSelection()) - i14), C81433t0.m257765l(textFieldValue.getSelection()));
    }
}
