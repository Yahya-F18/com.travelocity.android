package com.expedia.hotels.utils;

import com.expedia.hotels.C15181R;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.o12;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelUiUtil.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelUiUtil;", "", "<init>", "()V", "Lcom/eg/android/ui/components/TextView;", "textView", "Lmd0/o12;", "theme", "", "applyThemeToTextView", "(Lcom/eg/android/ui/components/TextView;Lmd0/o12;)V", "", "isDarkModeOn", "", "lodgingToolbarHeight", "(Z)I", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelUiUtil {
    public static final int $stable = 0;

    @NotNull
    public static final HotelUiUtil INSTANCE = new HotelUiUtil();

    private HotelUiUtil() {
    }

    public final void applyThemeToTextView(@NotNull TextView textView, o12 theme) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (theme == o12.f196748j) {
            textView.setTypeface(textView.getTypeface(), 1);
        }
    }

    public final int lodgingToolbarHeight(boolean isDarkModeOn) {
        return isDarkModeOn ? C18515R.dimen.toolbar__height : C15181R.dimen.lodging_toolbar_with_shadow_height;
    }
}
