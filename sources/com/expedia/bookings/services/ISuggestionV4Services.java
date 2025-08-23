package com.expedia.bookings.services;

import com.expedia.bookings.data.GaiaSuggestion;
import com.expedia.bookings.data.GaiaSuggestionRequest;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ISuggestionV4Services.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH&¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\b\b\u0002\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH&¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010\u0007¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/services/ISuggestionV4Services;", "", "", "query", "Lws3/q;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getLxSuggestionsV4", "(Ljava/lang/String;)Lws3/q;", "getHotelSuggestionsV4", "regionId", "Lws3/x;", "", "Lcom/expedia/bookings/data/SuggestionV4;", "observer", "Lxs3/c;", "getHotelNameSuggestionsV4", "(Ljava/lang/String;Ljava/lang/String;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/GaiaSuggestionRequest;", ReqResponseLog.KEY_REQUEST, "", "Lcom/expedia/bookings/data/GaiaSuggestion;", "suggestNearbyGaia", "(Lcom/expedia/bookings/data/GaiaSuggestionRequest;)Lws3/q;", "", Navigation.NAV_IS_DEST_KEY, "packageType", "suggestPackagesV4", "(Ljava/lang/String;ZLws3/x;Ljava/lang/String;)Lxs3/c;", "", "suggestType", "getAirports", "(Ljava/lang/String;ZILws3/x;)Lxs3/c;", "getCarSuggestions", "(Ljava/lang/String;Z)Lws3/q;", "getCitySuggestionsV4", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ISuggestionV4Services {

    /* compiled from: ISuggestionV4Services.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ InterfaceC83962c suggestPackagesV4$default(ISuggestionV4Services iSuggestionV4Services, String str, boolean z14, InterfaceC80856x interfaceC80856x, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: suggestPackagesV4");
            }
            if ((i14 & 8) != 0) {
                str2 = "FH";
            }
            return iSuggestionV4Services.suggestPackagesV4(str, z14, interfaceC80856x, str2);
        }
    }

    @NotNull
    InterfaceC83962c getAirports(@NotNull String query, boolean isDest, int suggestType, @NotNull InterfaceC80856x<List<SuggestionV4>> observer);

    @NotNull
    AbstractC80849q<SuggestionV4Response> getCarSuggestions(@NotNull String query, boolean isDest);

    @NotNull
    AbstractC80849q<SuggestionV4Response> getCitySuggestionsV4(@NotNull String query);

    @NotNull
    InterfaceC83962c getHotelNameSuggestionsV4(@NotNull String query, String regionId, @NotNull InterfaceC80856x<List<SuggestionV4>> observer);

    @NotNull
    AbstractC80849q<SuggestionV4Response> getHotelSuggestionsV4(@NotNull String query);

    @NotNull
    AbstractC80849q<SuggestionV4Response> getLxSuggestionsV4(@NotNull String query);

    @NotNull
    AbstractC80849q<List<GaiaSuggestion>> suggestNearbyGaia(@NotNull GaiaSuggestionRequest request);

    @NotNull
    InterfaceC83962c suggestPackagesV4(@NotNull String query, boolean isDest, @NotNull InterfaceC80856x<List<SuggestionV4>> observer, @NotNull String packageType);
}
