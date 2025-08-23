package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.internal.zzoh;
import com.google.android.libraries.places.internal.zzoi;
import com.google.android.libraries.places.internal.zzok;
import com.google.android.libraries.places.internal.zzol;
import mm3.C52609q;
import mm3.C52615w;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class Review implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public Review build() {
            Double rating = zzd().getRating();
            boolean z14 = false;
            if (rating.doubleValue() >= 1.0d && rating.doubleValue() <= 5.0d) {
                z14 = true;
            }
            C52609q.m165291l(z14, "Rating must between 1.0 and 5.0 (inclusive), but was: %s.", rating);
            return zzd();
        }

        @RecentlyNullable
        public abstract String getOriginalText();

        @RecentlyNullable
        public abstract String getOriginalTextLanguageCode();

        @RecentlyNullable
        public abstract String getPublishTime();

        @RecentlyNullable
        public abstract String getRelativePublishTimeDescription();

        @RecentlyNullable
        public abstract String getText();

        @RecentlyNullable
        public abstract String getTextLanguageCode();

        @RecentlyNonNull
        public abstract Builder setOriginalText(String str);

        @RecentlyNonNull
        public abstract Builder setOriginalTextLanguageCode(String str);

        @RecentlyNonNull
        public abstract Builder setPublishTime(String str);

        @RecentlyNonNull
        public abstract Builder setRelativePublishTimeDescription(String str);

        @RecentlyNonNull
        public abstract Builder setText(String str);

        @RecentlyNonNull
        public abstract Builder setTextLanguageCode(String str);

        public abstract Builder zzb(AuthorAttribution authorAttribution);

        public abstract Builder zzc(String str);

        public abstract Review zzd();
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull Double d14, @RecentlyNonNull AuthorAttribution authorAttribution) {
        String strM165337e = C52615w.m165337e(authorAttribution.getUri());
        if (strM165337e.startsWith("//")) {
            strM165337e = "https:".concat(strM165337e);
        }
        zzoi zzoiVar = new zzoi(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);
        int i14 = zzol.zza;
        zzoiVar.zza(zzol.zza(strM165337e, zzok.zza));
        zzoiVar.zzb(authorAttribution.getName());
        zzoh zzohVarZzc = zzoiVar.zzc();
        zzax zzaxVar = new zzax();
        zzaxVar.zza(d14);
        zzaxVar.zzb(authorAttribution);
        zzaxVar.zzc(zzohVarZzc.zza());
        return zzaxVar;
    }

    @RecentlyNonNull
    public abstract String getAttribution();

    @RecentlyNonNull
    public abstract AuthorAttribution getAuthorAttribution();

    @RecentlyNullable
    public abstract String getOriginalText();

    @RecentlyNullable
    public abstract String getOriginalTextLanguageCode();

    @RecentlyNullable
    public abstract String getPublishTime();

    @RecentlyNonNull
    public abstract Double getRating();

    @RecentlyNullable
    public abstract String getRelativePublishTimeDescription();

    @RecentlyNullable
    public abstract String getText();

    @RecentlyNullable
    public abstract String getTextLanguageCode();
}
