package com.expedia.bookings.data;

import com.expedia.destination.navigation.ScreenKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleSuggestionResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/GooglePrediction;", "", "description", "", "distanceMeters", "", "id", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "types", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDescription", "()Ljava/lang/String;", "getDistanceMeters", "()I", "getId", "getPlaceId", "getTypes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GooglePrediction {

    @InterfaceC55851c("description")
    @NotNull
    private final String description;

    @InterfaceC55851c("distance_meters")
    private final int distanceMeters;

    @InterfaceC55851c("id")
    @NotNull
    private final String id;

    @InterfaceC55851c("place_id")
    @NotNull
    private final String placeId;

    @InterfaceC55851c("types")
    @NotNull
    private final List<String> types;

    public GooglePrediction(@NotNull String description, int i14, @NotNull String id4, @NotNull String placeId, @NotNull List<String> types) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(types, "types");
        this.description = description;
        this.distanceMeters = i14;
        this.id = id4;
        this.placeId = placeId;
        this.types = types;
    }

    public static /* synthetic */ GooglePrediction copy$default(GooglePrediction googlePrediction, String str, int i14, String str2, String str3, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = googlePrediction.description;
        }
        if ((i15 & 2) != 0) {
            i14 = googlePrediction.distanceMeters;
        }
        if ((i15 & 4) != 0) {
            str2 = googlePrediction.id;
        }
        if ((i15 & 8) != 0) {
            str3 = googlePrediction.placeId;
        }
        if ((i15 & 16) != 0) {
            list = googlePrediction.types;
        }
        List list2 = list;
        String str4 = str2;
        return googlePrediction.copy(str, i14, str4, str3, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    @NotNull
    public final List<String> component5() {
        return this.types;
    }

    @NotNull
    public final GooglePrediction copy(@NotNull String description, int distanceMeters, @NotNull String id4, @NotNull String placeId, @NotNull List<String> types) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(types, "types");
        return new GooglePrediction(description, distanceMeters, id4, placeId, types);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePrediction)) {
            return false;
        }
        GooglePrediction googlePrediction = (GooglePrediction) other;
        return Intrinsics.m123810e(this.description, googlePrediction.description) && this.distanceMeters == googlePrediction.distanceMeters && Intrinsics.m123810e(this.id, googlePrediction.id) && Intrinsics.m123810e(this.placeId, googlePrediction.placeId) && Intrinsics.m123810e(this.types, googlePrediction.types);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPlaceId() {
        return this.placeId;
    }

    @NotNull
    public final List<String> getTypes() {
        return this.types;
    }

    public int hashCode() {
        return (((((((this.description.hashCode() * 31) + Integer.hashCode(this.distanceMeters)) * 31) + this.id.hashCode()) * 31) + this.placeId.hashCode()) * 31) + this.types.hashCode();
    }

    @NotNull
    public String toString() {
        return "GooglePrediction(description=" + this.description + ", distanceMeters=" + this.distanceMeters + ", id=" + this.id + ", placeId=" + this.placeId + ", types=" + this.types + ")";
    }
}
