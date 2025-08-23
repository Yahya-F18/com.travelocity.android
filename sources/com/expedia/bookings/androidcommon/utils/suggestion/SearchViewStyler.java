package com.expedia.bookings.androidcommon.utils.suggestion;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.SearchView;
import com.expedia.bookings.androidcommon.utils.AccessibilityDelegateProvider;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.android.p064ui.components.C8877R;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchViewStyler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchViewStyler;", "", "fontProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "resourceProvider", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "accessibilityDelegateProvider", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityDelegateProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/AccessibilityDelegateProvider;)V", "styleSearchView", "", "searchView", "Landroidx/appcompat/widget/SearchView;", "editorActionListener", "Landroid/widget/TextView$OnEditorActionListener;", "colors", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchViewStyler$SearchViewStylerColors;", "SearchViewStylerColors", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SearchViewStyler {
    public static final int $stable = 0;

    @NotNull
    private final AccessibilityDelegateProvider accessibilityDelegateProvider;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final IFetchResources resourceProvider;

    /* compiled from: SearchViewStyler.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchViewStyler$SearchViewStylerColors;", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "", "hintColor", "closeColor", "<init>", "(III)V", "getTextColor", "()I", "getHintColor", "getCloseColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SearchViewStylerColors {
        public static final int $stable = 0;
        private final int closeColor;
        private final int hintColor;
        private final int textColor;

        public SearchViewStylerColors(int i14, int i15, int i16) {
            this.textColor = i14;
            this.hintColor = i15;
            this.closeColor = i16;
        }

        public static /* synthetic */ SearchViewStylerColors copy$default(SearchViewStylerColors searchViewStylerColors, int i14, int i15, int i16, int i17, Object obj) {
            if ((i17 & 1) != 0) {
                i14 = searchViewStylerColors.textColor;
            }
            if ((i17 & 2) != 0) {
                i15 = searchViewStylerColors.hintColor;
            }
            if ((i17 & 4) != 0) {
                i16 = searchViewStylerColors.closeColor;
            }
            return searchViewStylerColors.copy(i14, i15, i16);
        }

        /* renamed from: component1, reason: from getter */
        public final int getTextColor() {
            return this.textColor;
        }

        /* renamed from: component2, reason: from getter */
        public final int getHintColor() {
            return this.hintColor;
        }

        /* renamed from: component3, reason: from getter */
        public final int getCloseColor() {
            return this.closeColor;
        }

        @NotNull
        public final SearchViewStylerColors copy(int textColor, int hintColor, int closeColor) {
            return new SearchViewStylerColors(textColor, hintColor, closeColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchViewStylerColors)) {
                return false;
            }
            SearchViewStylerColors searchViewStylerColors = (SearchViewStylerColors) other;
            return this.textColor == searchViewStylerColors.textColor && this.hintColor == searchViewStylerColors.hintColor && this.closeColor == searchViewStylerColors.closeColor;
        }

        public final int getCloseColor() {
            return this.closeColor;
        }

        public final int getHintColor() {
            return this.hintColor;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.textColor) * 31) + Integer.hashCode(this.hintColor)) * 31) + Integer.hashCode(this.closeColor);
        }

        @NotNull
        public String toString() {
            return "SearchViewStylerColors(textColor=" + this.textColor + ", hintColor=" + this.hintColor + ", closeColor=" + this.closeColor + ")";
        }
    }

    public SearchViewStyler(@NotNull FontProvider fontProvider, @NotNull IFetchResources resourceProvider, @NotNull AccessibilityDelegateProvider accessibilityDelegateProvider) {
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(accessibilityDelegateProvider, "accessibilityDelegateProvider");
        this.fontProvider = fontProvider;
        this.resourceProvider = resourceProvider;
        this.accessibilityDelegateProvider = accessibilityDelegateProvider;
    }

    public final void styleSearchView(@NotNull SearchView searchView, @NotNull TextView.OnEditorActionListener editorActionListener, @NotNull SearchViewStylerColors colors) {
        Intrinsics.checkNotNullParameter(searchView, "searchView");
        Intrinsics.checkNotNullParameter(editorActionListener, "editorActionListener");
        Intrinsics.checkNotNullParameter(colors, "colors");
        EditText editText = (EditText) searchView.findViewById(C8877R.id.search_src_text);
        editText.setTextColor(this.resourceProvider.colorCompat(colors.getTextColor()));
        editText.setHintTextColor(this.resourceProvider.colorCompat(colors.getHintColor()));
        editText.setTypeface(this.fontProvider.getFont(EnumC72525i.f292902e).getTypeface());
        AccessibilityDelegateProvider accessibilityDelegateProvider = this.accessibilityDelegateProvider;
        Intrinsics.m123812g(editText);
        editText.setAccessibilityDelegate(accessibilityDelegateProvider.editTextDelegate(editText));
        editText.setOnEditorActionListener(editorActionListener);
        searchView.findViewById(C8877R.id.search_plate).setBackgroundColor(this.resourceProvider.colorCompat(R.color.transparent));
        ImageView imageView = (ImageView) searchView.findViewById(C1533R.id.search_close_btn);
        Drawable drawable = this.resourceProvider.drawable(C18515R.drawable.icon__close);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.resourceProvider.colorCompat(colors.getCloseColor()), PorterDuff.Mode.SRC_IN));
            imageView.setImageDrawable(drawable);
        }
    }
}
