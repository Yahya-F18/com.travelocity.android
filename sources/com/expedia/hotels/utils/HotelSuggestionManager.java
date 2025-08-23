package com.expedia.hotels.utils;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.bookings.services.ISuggestionV4Services;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.InterfaceC80856x;

/* compiled from: HotelSuggestionManager.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\f0\f0\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelSuggestionManager;", "", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "service", "<init>", "(Lcom/expedia/bookings/services/ISuggestionV4Services;)V", "Lws3/x;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getSuggestionServiceCallback", "()Lws3/x;", "", "regionName", "", "fetchHotelSuggestions", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lvt3/b;", "Lcom/expedia/bookings/data/SuggestionV4;", "kotlin.jvm.PlatformType", "suggestionReturnSubject", "Lvt3/b;", "getSuggestionReturnSubject", "()Lvt3/b;", "errorSubject", "getErrorSubject", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class HotelSuggestionManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> errorSubject;

    @NotNull
    private final ISuggestionV4Services service;

    @NotNull
    private final C78332b<SuggestionV4> suggestionReturnSubject;

    public HotelSuggestionManager(@NotNull ISuggestionV4Services service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        C78332b<SuggestionV4> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.suggestionReturnSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.errorSubject = c78332bM246056c2;
    }

    private final InterfaceC80856x<SuggestionV4Response> getSuggestionServiceCallback() {
        return new AbstractC35179c<SuggestionV4Response>() { // from class: com.expedia.hotels.utils.HotelSuggestionManager.getSuggestionServiceCallback.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                HotelSuggestionManager.this.getErrorSubject().onNext(Unit.f159932a);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(SuggestionV4Response essSuggestions) {
                Intrinsics.checkNotNullParameter(essSuggestions, "essSuggestions");
                List<SuggestionV4> suggestions = essSuggestions.suggestions;
                Intrinsics.checkNotNullExpressionValue(suggestions, "suggestions");
                if (suggestions.isEmpty()) {
                    HotelSuggestionManager.this.getErrorSubject().onNext(Unit.f159932a);
                    return;
                }
                InterfaceC80856x suggestionReturnSubject = HotelSuggestionManager.this.getSuggestionReturnSubject();
                List<SuggestionV4> suggestions2 = essSuggestions.suggestions;
                Intrinsics.checkNotNullExpressionValue(suggestions2, "suggestions");
                suggestionReturnSubject.onNext(CollectionsKt.m123361v0(suggestions2));
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    public void fetchHotelSuggestions(@NotNull String regionName) {
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        this.service.getHotelSuggestionsV4(regionName).subscribe(getSuggestionServiceCallback());
    }

    @NotNull
    public final C78332b<Unit> getErrorSubject() {
        return this.errorSubject;
    }

    @NotNull
    public final C78332b<SuggestionV4> getSuggestionReturnSubject() {
        return this.suggestionReturnSubject;
    }
}
