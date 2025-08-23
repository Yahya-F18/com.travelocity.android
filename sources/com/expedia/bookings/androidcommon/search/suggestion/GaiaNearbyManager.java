package com.expedia.bookings.androidcommon.search.suggestion;

import android.location.Location;
import com.expedia.bookings.data.GaiaSuggestion;
import com.expedia.bookings.data.GaiaSuggestionRequest;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.utils.SuggestionV4Utils;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: GaiaNearbyManager.kt */
@Metadata(m122959d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004*\u0001\u001e\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R1\u0010\u0018\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0016 \u0017*\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000f0\u000f0\u00148\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/GaiaNearbyManager;", "", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionsService", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "<init>", "(Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "Landroid/location/Location;", "location", "", "nearbySortType", "lobString", "", "misForRealWorldEnabled", "", "nearBySuggestions", "(Landroid/location/Location;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lvt3/b;", "", "Lcom/expedia/bookings/data/SuggestionV4;", "kotlin.jvm.PlatformType", "suggestionsSubject", "Lvt3/b;", "getSuggestionsSubject", "()Lvt3/b;", "errorSubject", "getErrorSubject", "com/expedia/bookings/androidcommon/search/suggestion/GaiaNearbyManager$nearByObserver$1", "nearByObserver", "Lcom/expedia/bookings/androidcommon/search/suggestion/GaiaNearbyManager$nearByObserver$1;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class GaiaNearbyManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> errorSubject;

    @NotNull
    private final GaiaNearbyManager$nearByObserver$1 nearByObserver;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final ISuggestionV4Services suggestionsService;

    @NotNull
    private final C78332b<List<SuggestionV4>> suggestionsSubject;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.expedia.bookings.androidcommon.search.suggestion.GaiaNearbyManager$nearByObserver$1] */
    public GaiaNearbyManager(@NotNull ISuggestionV4Services suggestionsService, @NotNull IPOSInfoProvider posInfoProvider) {
        Intrinsics.checkNotNullParameter(suggestionsService, "suggestionsService");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        this.suggestionsService = suggestionsService;
        this.posInfoProvider = posInfoProvider;
        C78332b<List<SuggestionV4>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.suggestionsSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.errorSubject = c78332bM246056c2;
        this.nearByObserver = new AbstractC35179c<List<? extends GaiaSuggestion>>() { // from class: com.expedia.bookings.androidcommon.search.suggestion.GaiaNearbyManager$nearByObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                this.this$0.getErrorSubject().onNext(Unit.f159932a);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(List<GaiaSuggestion> gaiaSuggestions) {
                Intrinsics.checkNotNullParameter(gaiaSuggestions, "gaiaSuggestions");
                if (gaiaSuggestions.isEmpty()) {
                    this.this$0.getErrorSubject().onNext(Unit.f159932a);
                } else {
                    this.this$0.getSuggestionsSubject().onNext(SuggestionV4Utils.INSTANCE.convertToSuggestionV4(gaiaSuggestions));
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    @NotNull
    public final C78332b<Unit> getErrorSubject() {
        return this.errorSubject;
    }

    @NotNull
    public final C78332b<List<SuggestionV4>> getSuggestionsSubject() {
        return this.suggestionsSubject;
    }

    public void nearBySuggestions(@NotNull Location location, @NotNull String nearbySortType, @NotNull String lobString, boolean misForRealWorldEnabled) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(nearbySortType, "nearbySortType");
        Intrinsics.checkNotNullParameter(lobString, "lobString");
        this.suggestionsService.suggestNearbyGaia(new GaiaSuggestionRequest(location.getLatitude(), location.getLongitude(), nearbySortType, lobString, this.posInfoProvider.getSuggestLocaleIdentifier(), this.posInfoProvider.getSiteId(), misForRealWorldEnabled)).subscribe(this.nearByObserver);
    }
}
