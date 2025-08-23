package com.facebook.gamingservices;

import android.media.Image;
import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.facebook.share.model.ShareModel;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ni3.C55221a;
import ni3.EnumC55222b;
import ni3.EnumC55223c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TournamentConfig.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 /2\u00020\u0001:\u00010B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010%\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010+\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010.\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b-\u0010\u0012¨\u00061"}, m122960d2 = {"Lcom/facebook/gamingservices/TournamentConfig;", "Lcom/facebook/share/model/ShareModel;", "Landroid/os/Parcel;", "parcel", "<init>", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "out", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "d", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "title", "Lni3/c;", "e", "Lni3/c;", "getSortOrder", "()Lni3/c;", "sortOrder", "Lni3/b;", PhoneLaunchActivity.TAG, "Lni3/b;", "getScoreType", "()Lni3/b;", "scoreType", "Ljava/time/Instant;", "g", "Ljava/time/Instant;", "getEndTime", "()Ljava/time/Instant;", "endTime", "Landroid/media/Image;", "h", "Landroid/media/Image;", "getImage", "()Landroid/media/Image;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "i", "getPayload", "payload", "CREATOR", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-gamingservices_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes8.dex */
public final class TournamentConfig implements ShareModel {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    public final String title;

    /* renamed from: e, reason: from kotlin metadata */
    public final EnumC55223c sortOrder;

    /* renamed from: f, reason: from kotlin metadata */
    public final EnumC55222b scoreType;

    /* renamed from: g, reason: from kotlin metadata */
    public final Instant endTime;

    /* renamed from: h, reason: from kotlin metadata */
    public final Image image;

    /* renamed from: i, reason: from kotlin metadata */
    public final String payload;

    /* compiled from: TournamentConfig.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/facebook/gamingservices/TournamentConfig$a;", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/gamingservices/TournamentConfig;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/gamingservices/TournamentConfig;", "", "size", "", "b", "(I)[Lcom/facebook/gamingservices/TournamentConfig;", "facebook-gamingservices_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.gamingservices.TournamentConfig$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<TournamentConfig> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TournamentConfig createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TournamentConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TournamentConfig[] newArray(int size) {
            return new TournamentConfig[size];
        }

        public Companion() {
        }
    }

    public TournamentConfig(@NotNull Parcel parcel) {
        EnumC55223c enumC55223c;
        EnumC55222b enumC55222b;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.title = parcel.readString();
        EnumC55223c[] enumC55223cArrValuesCustom = EnumC55223c.valuesCustom();
        int length = enumC55223cArrValuesCustom.length;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                enumC55223c = null;
                break;
            }
            enumC55223c = enumC55223cArrValuesCustom[i15];
            if (Intrinsics.m123810e(enumC55223c.name(), parcel.readString())) {
                break;
            } else {
                i15++;
            }
        }
        this.sortOrder = enumC55223c;
        EnumC55222b[] enumC55222bArrValuesCustom = EnumC55222b.valuesCustom();
        int length2 = enumC55222bArrValuesCustom.length;
        while (true) {
            if (i14 >= length2) {
                enumC55222b = null;
                break;
            }
            enumC55222b = enumC55222bArrValuesCustom[i14];
            if (Intrinsics.m123810e(enumC55222b.name(), parcel.readString())) {
                break;
            } else {
                i14++;
            }
        }
        this.scoreType = enumC55222b;
        String string = parcel.readString();
        this.endTime = string == null ? null : Instant.from(C55221a.f218552a.m171833a(string));
        this.payload = parcel.readString();
        this.image = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(String.valueOf(this.sortOrder));
        out.writeString(String.valueOf(this.scoreType));
        out.writeString(String.valueOf(this.endTime));
        out.writeString(this.title);
        out.writeString(this.payload);
    }
}
