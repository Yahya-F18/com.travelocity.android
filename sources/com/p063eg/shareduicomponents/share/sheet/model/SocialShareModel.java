package com.p063eg.shareduicomponents.share.sheet.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qq2.C62946a;
import qq2.C62948c;
import s72.UISPrimePageIdentity;

/* compiled from: SocialShareModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b\u001f\u0010(¨\u0006."}, m122960d2 = {"Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;", "Landroid/os/Parcelable;", "", "title", "subTitle", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "Lke/l;", "onClickAnalytics", "onImpressionAnalytics", "onCloseAnalytics", "onSuccessAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ls72/s;Lke/l;Lke/l;Lke/l;Lke/l;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, "Ls72/s;", "()Ls72/s;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "b", "j", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SocialShareModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SocialShareModel> CREATOR = new C9471a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subTitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final UISPrimePageIdentity pageIdentity;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics onClickAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics onImpressionAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics onCloseAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics onSuccessAnalytics;

    /* compiled from: SocialShareModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.share.sheet.model.SocialShareModel$a */
    public static final class C9471a implements Parcelable.Creator<SocialShareModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SocialShareModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            UISPrimePageIdentity uISPrimePageIdentityM195936a = C62948c.f251076a.m195936a(parcel);
            C62946a c62946a = C62946a.f251075a;
            return new SocialShareModel(string, string2, uISPrimePageIdentityM195936a, c62946a.m195930a(parcel), c62946a.m195930a(parcel), c62946a.m195930a(parcel), c62946a.m195930a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SocialShareModel[] newArray(int i14) {
            return new SocialShareModel[i14];
        }
    }

    public SocialShareModel(@NotNull String title, @NotNull String subTitle, UISPrimePageIdentity uISPrimePageIdentity, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, ClientSideAnalytics clientSideAnalytics3, ClientSideAnalytics clientSideAnalytics4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.title = title;
        this.subTitle = subTitle;
        this.pageIdentity = uISPrimePageIdentity;
        this.onClickAnalytics = clientSideAnalytics;
        this.onImpressionAnalytics = clientSideAnalytics2;
        this.onCloseAnalytics = clientSideAnalytics3;
        this.onSuccessAnalytics = clientSideAnalytics4;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getOnClickAnalytics() {
        return this.onClickAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getOnCloseAnalytics() {
        return this.onCloseAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getOnImpressionAnalytics() {
        return this.onImpressionAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getOnSuccessAnalytics() {
        return this.onSuccessAnalytics;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final UISPrimePageIdentity getPageIdentity() {
        return this.pageIdentity;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareModel)) {
            return false;
        }
        SocialShareModel socialShareModel = (SocialShareModel) other;
        return Intrinsics.m123810e(this.title, socialShareModel.title) && Intrinsics.m123810e(this.subTitle, socialShareModel.subTitle) && Intrinsics.m123810e(this.pageIdentity, socialShareModel.pageIdentity) && Intrinsics.m123810e(this.onClickAnalytics, socialShareModel.onClickAnalytics) && Intrinsics.m123810e(this.onImpressionAnalytics, socialShareModel.onImpressionAnalytics) && Intrinsics.m123810e(this.onCloseAnalytics, socialShareModel.onCloseAnalytics) && Intrinsics.m123810e(this.onSuccessAnalytics, socialShareModel.onSuccessAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31;
        UISPrimePageIdentity uISPrimePageIdentity = this.pageIdentity;
        int iHashCode2 = (iHashCode + (uISPrimePageIdentity == null ? 0 : uISPrimePageIdentity.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.onClickAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.onImpressionAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics3 = this.onCloseAnalytics;
        int iHashCode5 = (iHashCode4 + (clientSideAnalytics3 == null ? 0 : clientSideAnalytics3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics4 = this.onSuccessAnalytics;
        return iHashCode5 + (clientSideAnalytics4 != null ? clientSideAnalytics4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SocialShareModel(title=" + this.title + ", subTitle=" + this.subTitle + ", pageIdentity=" + this.pageIdentity + ", onClickAnalytics=" + this.onClickAnalytics + ", onImpressionAnalytics=" + this.onImpressionAnalytics + ", onCloseAnalytics=" + this.onCloseAnalytics + ", onSuccessAnalytics=" + this.onSuccessAnalytics + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.subTitle);
        C62948c.f251076a.m195937b(this.pageIdentity, dest, flags);
        C62946a c62946a = C62946a.f251075a;
        c62946a.m195931b(this.onClickAnalytics, dest, flags);
        c62946a.m195931b(this.onImpressionAnalytics, dest, flags);
        c62946a.m195931b(this.onCloseAnalytics, dest, flags);
        c62946a.m195931b(this.onSuccessAnalytics, dest, flags);
    }
}
