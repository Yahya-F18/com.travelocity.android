package com.expedia.legacy.results.flexSearch.p121vm;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.flights.C14424R;
import com.expedia.legacy.data.FlexibleSearchResponse;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.l41;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightFlexCellOWViewHolderManager.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/legacy/results/flexSearch/vm/FlightFlexCellOWViewHolderManager;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "flexSearchResult", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;)V", "getFlexSearchResult", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "", "getContentDesc", "()Ljava/lang/String;", "", "getLabelColor", "()I", "getValueColor", "getLabelFont", "getValueFont", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "Lmd0/l41;", "theme", "Lmd0/l41;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightFlexCellOWViewHolderManager {
    public static final int $stable = 8;

    @NotNull
    private final FlexibleSearchResponse.FlexCellResult flexSearchResult;

    @NotNull
    private final StringSource stringSource;
    private final l41 theme;

    /* compiled from: FlightFlexCellOWViewHolderManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[l41.values().length];
            try {
                iArr[l41.f194800i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l41.f194803l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l41.f194802k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l41.f194804m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l41.f194805n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l41.f194801j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightFlexCellOWViewHolderManager(@NotNull StringSource stringSource, @NotNull FlexibleSearchResponse.FlexCellResult flexSearchResult) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(flexSearchResult, "flexSearchResult");
        this.stringSource = stringSource;
        this.flexSearchResult = flexSearchResult;
        this.theme = flexSearchResult.getTheme();
    }

    @NotNull
    public final String getContentDesc() {
        FlexibleSearchResponse.FlexCellResult.Accessibility accessibility = this.flexSearchResult.getAccessibility();
        String departureDate = accessibility != null ? accessibility.getDepartureDate() : null;
        FlexibleSearchResponse.FlexCellResult.Accessibility accessibility2 = this.flexSearchResult.getAccessibility();
        String str = departureDate + ". " + (accessibility2 != null ? accessibility2.getPrice() : null);
        if (this.flexSearchResult.isCheapestResult()) {
            str = str + ". Cheapest";
        }
        if (this.flexSearchResult.isSearchedDateResult()) {
            str = str + ". " + this.stringSource.fetch(C14424R.string.flex_selected_cell_content_desc);
        }
        if (this.flexSearchResult.getTheme() == l41.f194806o || this.flexSearchResult.isSearchedDateResult()) {
            return str;
        }
        return str + ". " + this.stringSource.fetch(C10001R.string.accessibility_cont_desc_role_button);
    }

    @NotNull
    public final FlexibleSearchResponse.FlexCellResult getFlexSearchResult() {
        return this.flexSearchResult;
    }

    public final int getLabelColor() {
        l41 l41Var = this.theme;
        int i14 = l41Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[l41Var.ordinal()];
        return (i14 == 1 || i14 == 2) ? C18515R.color.accent__4 : (i14 == 3 || i14 == 4 || i14 == 5) ? C18515R.color.accent__2 : C18515R.color.text__secondary__text_color;
    }

    public final int getLabelFont() {
        l41 l41Var = this.theme;
        int i14 = l41Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[l41Var.ordinal()];
        return i14 != 1 ? (i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5) ? C18515R.style.TextProgressBarValue : C18515R.style.TextFontSize200 : C18515R.style.TextBadgeLarge;
    }

    public final int getValueColor() {
        l41 l41Var = this.theme;
        int i14 = l41Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[l41Var.ordinal()];
        return (i14 == 1 || i14 == 2) ? C18515R.color.accent__4 : (i14 == 3 || i14 == 4 || i14 == 6) ? C18515R.color.accent__2 : C18515R.color.text__primary__text_color;
    }

    public final int getValueFont() {
        l41 l41Var = this.theme;
        int i14 = l41Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[l41Var.ordinal()];
        return i14 != 1 ? (i14 == 2 || i14 == 3) ? C18515R.style.TextTypographyHeading400 : C18515R.style.TextFontSize400 : C18515R.style.TextButtonText;
    }
}
