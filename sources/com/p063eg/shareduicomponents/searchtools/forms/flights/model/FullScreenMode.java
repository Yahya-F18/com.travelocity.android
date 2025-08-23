package com.p063eg.shareduicomponents.searchtools.forms.flights.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenMode.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode;", "Landroid/os/Parcelable;", "Off", TripsShareDialogViewModelImpl.REFID_TOOLBAR, "Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode$Off;", "Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode$Toolbar;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface FullScreenMode extends Parcelable {

    /* compiled from: FullScreenMode.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode$Off;", "Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Off implements FullScreenMode {

        /* renamed from: e */
        public static final int f46122e = 0;

        /* renamed from: d */
        @NotNull
        public static final Off f46121d = new Off();

        @NotNull
        public static final Parcelable.Creator<Off> CREATOR = new C9456a();

        /* compiled from: FullScreenMode.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode$Off$a */
        public static final class C9456a implements Parcelable.Creator<Off> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Off createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Off.f46121d;
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Off[] newArray(int i14) {
                return new Off[i14];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Off);
        }

        public int hashCode() {
            return 486836041;
        }

        @NotNull
        public String toString() {
            return "Off";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* compiled from: FullScreenMode.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode$Toolbar;", "Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode;", "", "title", "Lnd3/t;", IconElement.JSON_PROPERTY_ICON, "iconContentDescription", "<init>", "(Ljava/lang/String;Lnd3/t;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "e", "Lnd3/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnd3/t;", PhoneLaunchActivity.TAG, "b", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Toolbar implements FullScreenMode {

        @NotNull
        public static final Parcelable.Creator<Toolbar> CREATOR = new C9457a();

        /* renamed from: g */
        public static final int f46123g = 0;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String title;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final EnumC54971t icon;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final String iconContentDescription;

        /* compiled from: FullScreenMode.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode$Toolbar$a */
        public static final class C9457a implements Parcelable.Creator<Toolbar> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Toolbar createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Toolbar(parcel.readString(), EnumC54971t.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Toolbar[] newArray(int i14) {
                return new Toolbar[i14];
            }
        }

        public Toolbar(@NotNull String title, @NotNull EnumC54971t icon, @NotNull String iconContentDescription) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(iconContentDescription, "iconContentDescription");
            this.title = title;
            this.icon = icon;
            this.iconContentDescription = iconContentDescription;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC54971t getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getIconContentDescription() {
            return this.iconContentDescription;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.icon.name());
            dest.writeString(this.iconContentDescription);
        }
    }
}
