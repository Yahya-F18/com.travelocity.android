package p166d2;

import android.view.inputmethod.CursorAnchorInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p724x1.TextLayoutResult;

/* compiled from: CursorAnchorInfoBuilder.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ld2/c;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Lx1/o0;", "textLayoutResult", "Ld1/i;", "innerTextFieldBounds", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lx1/o0;Ld1/i;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.c */
/* loaded from: classes.dex */
public final class C21143c {

    /* renamed from: a */
    @NotNull
    public static final C21143c f72898a = new C21143c();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final CursorAnchorInfo.Builder m62061a(@NotNull CursorAnchorInfo.Builder builder, @NotNull TextLayoutResult textLayoutResult, @NotNull C21063i innerTextFieldBounds) {
        int iM257706r;
        int iM257706r2;
        if (!innerTextFieldBounds.m61940y() && (iM257706r = textLayoutResult.m257706r(innerTextFieldBounds.m61933r())) <= (iM257706r2 = textLayoutResult.m257706r(innerTextFieldBounds.m61924i()))) {
            while (true) {
                builder.addVisibleLineBounds(textLayoutResult.m257707s(iM257706r), textLayoutResult.m257710v(iM257706r), textLayoutResult.m257708t(iM257706r), textLayoutResult.m257702m(iM257706r));
                if (iM257706r == iM257706r2) {
                    break;
                }
                iM257706r++;
            }
        }
        return builder;
    }
}
