package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.collection.C1737a;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* renamed from: f */
    public static final C1737a<String, Integer> f7178f;

    /* renamed from: g */
    public static final String[] f7179g;

    /* renamed from: h */
    public static final String[] f7180h;

    /* renamed from: i */
    public static final String[] f7181i;

    /* renamed from: d */
    public final Bundle f7182d;

    /* renamed from: e */
    public MediaMetadata f7183e;

    /* renamed from: android.support.v4.media.MediaMetadataCompat$a */
    public class C1467a implements Parcelable.Creator<MediaMetadataCompat> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat[] newArray(int i14) {
            return new MediaMetadataCompat[i14];
        }
    }

    static {
        C1737a<String, Integer> c1737a = new C1737a<>();
        f7178f = c1737a;
        c1737a.put("android.media.metadata.TITLE", 1);
        c1737a.put("android.media.metadata.ARTIST", 1);
        c1737a.put("android.media.metadata.DURATION", 0);
        c1737a.put("android.media.metadata.ALBUM", 1);
        c1737a.put("android.media.metadata.AUTHOR", 1);
        c1737a.put("android.media.metadata.WRITER", 1);
        c1737a.put("android.media.metadata.COMPOSER", 1);
        c1737a.put("android.media.metadata.COMPILATION", 1);
        c1737a.put("android.media.metadata.DATE", 1);
        c1737a.put("android.media.metadata.YEAR", 0);
        c1737a.put("android.media.metadata.GENRE", 1);
        c1737a.put("android.media.metadata.TRACK_NUMBER", 0);
        c1737a.put("android.media.metadata.NUM_TRACKS", 0);
        c1737a.put("android.media.metadata.DISC_NUMBER", 0);
        c1737a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c1737a.put("android.media.metadata.ART", 2);
        c1737a.put("android.media.metadata.ART_URI", 1);
        c1737a.put("android.media.metadata.ALBUM_ART", 2);
        c1737a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c1737a.put("android.media.metadata.USER_RATING", 3);
        c1737a.put("android.media.metadata.RATING", 3);
        c1737a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c1737a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c1737a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c1737a.put("android.media.metadata.DISPLAY_ICON", 2);
        c1737a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c1737a.put("android.media.metadata.MEDIA_ID", 1);
        c1737a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c1737a.put("android.media.metadata.MEDIA_URI", 1);
        c1737a.put("android.media.metadata.ADVERTISEMENT", 0);
        c1737a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f7179g = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f7180h = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f7181i = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new C1467a();
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.f7182d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    /* renamed from: a */
    public static MediaMetadataCompat m4661a(Object obj) {
        if (obj == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        mediaMetadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.f7183e = mediaMetadata;
        return mediaMetadataCompatCreateFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeBundle(this.f7182d);
    }
}
