package hm1;

import android.net.UrlQuerySanitizer;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import md0.BookingServicingChangeCriteriaInput;
import md0.BookingServicingChangeSelectionInput;
import md0.FlightSearchCriteriaInput;
import ml1.C52494l;
import org.jetbrains.annotations.NotNull;
import re.BookingChangeFlightInputType;

/* compiled from: BookingServicingInputsHandler.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u001aB\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH&¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001a\u0010!\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 R.\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0019¨\u0006'"}, m122960d2 = {"Lhm1/b;", "", "", "url", "Lre/y;", "bookingChangeFlightInputType", "<init>", "(Ljava/lang/String;Lre/y;)V", "", "Lml1/l;", "selectedCheckboxes", "Lmd0/uy0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Lmd0/uy0;", "flightSearchCriteriaInput", "Lmd0/np;", "bookingServicingChangeSelectionInputs", "Lmd0/dp;", "d", "(Lmd0/uy0;Ljava/util/List;)Lmd0/dp;", "b", "(Ljava/util/List;)Ljava/util/List;", "newUrl", "", "g", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/y;", "()Lre/y;", "Landroid/net/UrlQuerySanitizer;", "Landroid/net/UrlQuerySanitizer;", "e", "()Landroid/net/UrlQuerySanitizer;", "queryParams", "value", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "setUrl", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hm1.b */
/* loaded from: classes18.dex */
public abstract class AbstractC32390b {

    /* renamed from: e */
    public static final int f121845e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final BookingChangeFlightInputType bookingChangeFlightInputType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final UrlQuerySanitizer queryParams = new UrlQuerySanitizer();

    /* renamed from: c, reason: from kotlin metadata */
    public String url;

    public AbstractC32390b(String str, BookingChangeFlightInputType bookingChangeFlightInputType) {
        this.bookingChangeFlightInputType = bookingChangeFlightInputType;
        if (str != null) {
            m95923g(str);
        }
        this.url = str;
    }

    /* renamed from: a, reason: from getter */
    public final BookingChangeFlightInputType getBookingChangeFlightInputType() {
        return this.bookingChangeFlightInputType;
    }

    @NotNull
    /* renamed from: b */
    public abstract List<BookingServicingChangeSelectionInput> mo95918b(@NotNull List<C52494l> selectedCheckboxes);

    /* renamed from: c */
    public abstract FlightSearchCriteriaInput mo95919c(@NotNull List<C52494l> selectedCheckboxes);

    @NotNull
    /* renamed from: d */
    public abstract BookingServicingChangeCriteriaInput mo95920d(FlightSearchCriteriaInput flightSearchCriteriaInput, @NotNull List<BookingServicingChangeSelectionInput> bookingServicingChangeSelectionInputs);

    @NotNull
    /* renamed from: e, reason: from getter */
    public final UrlQuerySanitizer getQueryParams() {
        return this.queryParams;
    }

    /* renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: g */
    public final void m95923g(String newUrl) {
        UrlQuerySanitizer urlQuerySanitizer = this.queryParams;
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseUrl(newUrl);
    }
}
