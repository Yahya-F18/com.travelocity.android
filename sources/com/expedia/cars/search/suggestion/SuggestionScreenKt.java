package com.expedia.cars.search.suggestion;

import android.content.Context;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expedia.cars.C13193R;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuggestionScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter;", "suggestionAdapter", "", "isOrigin", "", "SuggestionsScreen", "(Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter;ZLandroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SuggestionScreenKt {
    public static final void SuggestionsScreen(@NotNull final CarsSuggestionAdapter suggestionAdapter, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(suggestionAdapter, "suggestionAdapter");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(939035987);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(suggestionAdapter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(939035987, i15, -1, "com.expedia.cars.search.suggestion.SuggestionsScreen (SuggestionScreen.kt:15)");
            }
            interfaceC3048aMo12172C.mo12271u(766560774);
            boolean z15 = ((i15 & 14) == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.search.suggestion.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SuggestionScreenKt.SuggestionsScreen$lambda$2$lambda$1(suggestionAdapter, z14, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a((Function1) objMo12199O, C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), CarsTestingTags.SUGGESTION_SCREEN), null, interfaceC3048aMo12172C, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.search.suggestion.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SuggestionScreenKt.SuggestionsScreen$lambda$3(suggestionAdapter, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchSuggestionPresenter SuggestionsScreen$lambda$2$lambda$1(CarsSuggestionAdapter carsSuggestionAdapter, boolean z14, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SearchSuggestionPresenter searchSuggestionPresenter = new SearchSuggestionPresenter(context, null);
        searchSuggestionPresenter.setSuggestionAdapter(carsSuggestionAdapter);
        searchSuggestionPresenter.getSearchLocationEditText().setQueryHint(carsSuggestionAdapter.getViewModel().getStringSource().fetch(z14 ? C13193R.string.car_search_pick_up_from_hint : C13193R.string.car_search_drop_off_hint));
        searchSuggestionPresenter.setShowKeyboard(true);
        return searchSuggestionPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuggestionsScreen$lambda$3(CarsSuggestionAdapter carsSuggestionAdapter, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SuggestionsScreen(carsSuggestionAdapter, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
