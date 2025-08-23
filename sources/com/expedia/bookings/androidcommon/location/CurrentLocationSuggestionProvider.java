package com.expedia.bookings.androidcommon.location;

import android.location.Location;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.GaiaSuggestion;
import com.expedia.bookings.data.GaiaSuggestionRequest;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.utils.SuggestionV4Utils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: CurrentLocationSuggestionProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00062\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/location/CurrentLocationSuggestionProvider;", "", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lws3/q;", "Landroid/location/Location;", "locationObservable", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/ISuggestionV4Services;Lws3/q;)V", "location", "", "lob", "", "Lcom/expedia/bookings/data/SuggestionV4;", "getNearBysuggestions", "(Landroid/location/Location;Ljava/lang/String;)Lws3/q;", "currentLocationSuggestion", "(Ljava/lang/String;)Lws3/q;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "getSuggestionServices", "()Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lws3/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CurrentLocationSuggestionProvider {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC80849q<Location> locationObservable;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final ISuggestionV4Services suggestionServices;

    public CurrentLocationSuggestionProvider(@NotNull IPOSInfoProvider posInfoProvider, @NotNull ISuggestionV4Services suggestionServices, @NotNull AbstractC80849q<Location> locationObservable) {
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(locationObservable, "locationObservable");
        this.posInfoProvider = posInfoProvider;
        this.suggestionServices = suggestionServices;
        this.locationObservable = locationObservable;
    }

    public static /* synthetic */ AbstractC80849q currentLocationSuggestion$default(CurrentLocationSuggestionProvider currentLocationSuggestionProvider, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "lx";
        }
        return currentLocationSuggestionProvider.currentLocationSuggestion(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC80849q<List<SuggestionV4>> getNearBysuggestions(Location location, String lob) {
        AbstractC80849q map = this.suggestionServices.suggestNearbyGaia(new GaiaSuggestionRequest(location.getLatitude(), location.getLongitude(), "distance", lob, this.posInfoProvider.getSuggestLocaleIdentifier(), this.posInfoProvider.getSiteId(), false)).map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.location.CurrentLocationSuggestionProvider.getNearBysuggestions.1
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(List<GaiaSuggestion> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return SuggestionV4Utils.INSTANCE.convertToSuggestionV4(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @JvmOverloads
    @NotNull
    public final AbstractC80849q<SuggestionV4> currentLocationSuggestion() {
        return currentLocationSuggestion$default(this, null, 1, null);
    }

    @NotNull
    public final ISuggestionV4Services getSuggestionServices() {
        return this.suggestionServices;
    }

    @JvmOverloads
    @NotNull
    public final AbstractC80849q<SuggestionV4> currentLocationSuggestion(@NotNull final String lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        AbstractC80849q abstractC80849qFlatMap = this.locationObservable.flatMap(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.location.CurrentLocationSuggestionProvider.currentLocationSuggestion.1
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends SuggestionV4> apply(Location location) {
                Intrinsics.checkNotNullParameter(location, "location");
                return CurrentLocationSuggestionProvider.this.getNearBysuggestions(location, lob).doOnNext(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.location.CurrentLocationSuggestionProvider.currentLocationSuggestion.1.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<SuggestionV4> suggestions) {
                        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
                        if (suggestions.size() < 1) {
                            throw new ApiError(ApiError.Code.SUGGESTIONS_NO_RESULTS);
                        }
                    }
                }).map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.location.CurrentLocationSuggestionProvider.currentLocationSuggestion.1.2
                    @Override // zs3.InterfaceC88525o
                    public final SuggestionV4 apply(List<SuggestionV4> suggestions) {
                        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
                        return suggestions.get(0);
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFlatMap, "flatMap(...)");
        return abstractC80849qFlatMap;
    }
}
