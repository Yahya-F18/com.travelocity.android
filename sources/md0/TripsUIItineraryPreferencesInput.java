package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItineraryPreferencesInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmd0/se4;", "", "Lma/w0;", "", "additionalPreferencesText", "", "Lmd0/re4;", "selectedPreferences", "<init>", "(Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.se4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsUIItineraryPreferencesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> additionalPreferencesText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<TripsUIItineraryPreferenceInput>> selectedPreferences;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsUIItineraryPreferencesInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m157956a() {
        return this.additionalPreferencesText;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<TripsUIItineraryPreferenceInput>> m157957b() {
        return this.selectedPreferences;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItineraryPreferencesInput)) {
            return false;
        }
        TripsUIItineraryPreferencesInput tripsUIItineraryPreferencesInput = (TripsUIItineraryPreferencesInput) other;
        return Intrinsics.m123810e(this.additionalPreferencesText, tripsUIItineraryPreferencesInput.additionalPreferencesText) && Intrinsics.m123810e(this.selectedPreferences, tripsUIItineraryPreferencesInput.selectedPreferences);
    }

    public int hashCode() {
        return (this.additionalPreferencesText.hashCode() * 31) + this.selectedPreferences.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryPreferencesInput(additionalPreferencesText=" + this.additionalPreferencesText + ", selectedPreferences=" + this.selectedPreferences + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsUIItineraryPreferencesInput(@NotNull AbstractC46506w0<String> additionalPreferencesText, @NotNull AbstractC46506w0<? extends List<TripsUIItineraryPreferenceInput>> selectedPreferences) {
        Intrinsics.checkNotNullParameter(additionalPreferencesText, "additionalPreferencesText");
        Intrinsics.checkNotNullParameter(selectedPreferences, "selectedPreferences");
        this.additionalPreferencesText = additionalPreferencesText;
        this.selectedPreferences = selectedPreferences;
    }

    public /* synthetic */ TripsUIItineraryPreferencesInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
