package com.expedia.hotels.main;

import android.os.Parcel;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46996bm;
import md0.vr0;
import mw3.InterfaceC53324a;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelImageParcelable.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/main/ImageParceler;", "Lmw3/a;", "Lke/c2;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "", "flags", "", "write", "(Lke/c2;Landroid/os/Parcel;I)V", "create", "(Landroid/os/Parcel;)Lke/c2;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ImageParceler implements InterfaceC53324a<Image> {
    public static final int $stable = 0;

    @NotNull
    public static final ImageParceler INSTANCE = new ImageParceler();

    private ImageParceler() {
    }

    @NotNull
    public Image create(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        EnumC46996bm.Companion companion = EnumC46996bm.INSTANCE;
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        EnumC46996bm enumC46996bmM147867b = companion.m147867b(string);
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "";
        }
        String string5 = parcel.readString();
        if (string5 == null) {
            string5 = "";
        }
        String string6 = parcel.readString();
        if (string6 == null) {
            string6 = "";
        }
        vr0.Companion companion2 = vr0.INSTANCE;
        String string7 = parcel.readString();
        return new Image(enumC46996bmM147867b, string2, string3, new Image.ThumbnailClickAnalytics(string4, new ClientSideAnalytics(string6, string5, companion2.m161354b(string7 != null ? string7 : ""))));
    }

    @NotNull
    public Image[] newArray(int i14) {
        return (Image[]) InterfaceC53324a.a.m167154a(this, i14);
    }

    public void write(@NotNull Image image, @NotNull Parcel parcel, int i14) {
        vr0 eventType;
        Intrinsics.checkNotNullParameter(image, "<this>");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        EnumC46996bm enumC46996bmM120540d = image.m120540d();
        String strName = null;
        parcel.writeString(enumC46996bmM120540d != null ? enumC46996bmM120540d.name() : null);
        parcel.writeString(image.m120541e());
        parcel.writeString(image.m120543g());
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics = image.getThumbnailClickAnalytics();
        ClientSideAnalytics clientSideAnalytics = thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getClientSideAnalytics() : null;
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics2 = image.getThumbnailClickAnalytics();
        parcel.writeString(thumbnailClickAnalytics2 != null ? thumbnailClickAnalytics2.get__typename() : null);
        parcel.writeString(clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null);
        parcel.writeString(clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null);
        if (clientSideAnalytics != null && (eventType = clientSideAnalytics.getEventType()) != null) {
            strName = eventType.name();
        }
        parcel.writeString(strName);
    }
}
