package er1;

import android.net.Uri;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaceOfInterest.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b'\u0010&R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b$\u0010)R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b\u001d\u0010)¨\u0006*"}, m122960d2 = {"Ler1/d;", "", "", "id", "name", "type", "", "rating", "", "numberOfRatings", "priceLevel", "", "Ler1/c;", "openingHours", "Landroid/net/Uri;", "imageUrls", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "i", "()Ljava/lang/String;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "Ljava/lang/Float;", "g", "()Ljava/lang/Float;", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PlaceOfInterest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Float rating;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer numberOfRatings;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer priceLevel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<HoursOfOperation> openingHours;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Uri> imageUrls;

    public PlaceOfInterest() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: b */
    public final List<Uri> m75732b() {
        return this.imageUrls;
    }

    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getNumberOfRatings() {
        return this.numberOfRatings;
    }

    /* renamed from: e */
    public final List<HoursOfOperation> m75735e() {
        return this.openingHours;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceOfInterest)) {
            return false;
        }
        PlaceOfInterest placeOfInterest = (PlaceOfInterest) other;
        return Intrinsics.m123810e(this.id, placeOfInterest.id) && Intrinsics.m123810e(this.name, placeOfInterest.name) && Intrinsics.m123810e(this.type, placeOfInterest.type) && Intrinsics.m123810e(this.rating, placeOfInterest.rating) && Intrinsics.m123810e(this.numberOfRatings, placeOfInterest.numberOfRatings) && Intrinsics.m123810e(this.priceLevel, placeOfInterest.priceLevel) && Intrinsics.m123810e(this.openingHours, placeOfInterest.openingHours) && Intrinsics.m123810e(this.imageUrls, placeOfInterest.imageUrls);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getPriceLevel() {
        return this.priceLevel;
    }

    /* renamed from: g, reason: from getter */
    public final Float getRating() {
        return this.rating;
    }

    /* renamed from: h, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f14 = this.rating;
        int iHashCode4 = (iHashCode3 + (f14 == null ? 0 : f14.hashCode())) * 31;
        Integer num = this.numberOfRatings;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.priceLevel;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<HoursOfOperation> list = this.openingHours;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<Uri> list2 = this.imageUrls;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final String m75739i() {
        List listM123516c = C41062e.m123516c();
        String str = this.name;
        if (str == null || str.length() == 0) {
            listM123516c.add("name");
        }
        String str2 = this.type;
        if (str2 == null || str2.length() == 0) {
            listM123516c.add("type");
        }
        if (this.rating == null) {
            listM123516c.add(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
        }
        if (this.numberOfRatings == null) {
            listM123516c.add("number of reviews");
        }
        if (this.priceLevel == null) {
            listM123516c.add(AppsFlyerConstants.PRICE);
        }
        List<HoursOfOperation> list = this.openingHours;
        if (list == null || list.isEmpty()) {
            listM123516c.add("hours");
        }
        List<Uri> list2 = this.imageUrls;
        if (list2 == null || list2.isEmpty()) {
            listM123516c.add("photo");
        }
        List listM123514a = C41062e.m123514a(listM123516c);
        if (listM123514a.isEmpty()) {
            return "";
        }
        return "missing " + CollectionsKt.m123302E0(listM123514a, ", ", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public String toString() {
        return "PlaceOfInterest(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", rating=" + this.rating + ", numberOfRatings=" + this.numberOfRatings + ", priceLevel=" + this.priceLevel + ", openingHours=" + this.openingHours + ", imageUrls=" + this.imageUrls + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlaceOfInterest(@NotNull String id4, String str, String str2, Float f14, Integer num, Integer num2, List<HoursOfOperation> list, List<? extends Uri> list2) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.name = str;
        this.type = str2;
        this.rating = f14;
        this.numberOfRatings = num;
        this.priceLevel = num2;
        this.openingHours = list;
        this.imageUrls = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PlaceOfInterest(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Float r5, java.lang.Integer r6, java.lang.Integer r7, java.util.List r8, java.util.List r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r11 = r10 & 2
            r0 = 0
            if (r11 == 0) goto Lc
            r3 = r0
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L11
            r4 = r0
        L11:
            r11 = r10 & 8
            if (r11 == 0) goto L16
            r5 = r0
        L16:
            r11 = r10 & 16
            if (r11 == 0) goto L1b
            r6 = r0
        L1b:
            r11 = r10 & 32
            if (r11 == 0) goto L20
            r7 = r0
        L20:
            r11 = r10 & 64
            if (r11 == 0) goto L25
            r8 = r0
        L25:
            r10 = r10 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L33
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3c
        L33:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3c:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: er1.PlaceOfInterest.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Float, java.lang.Integer, java.lang.Integer, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
