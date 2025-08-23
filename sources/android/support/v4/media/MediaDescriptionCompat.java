package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C1463a();

    /* renamed from: d */
    public final String f7161d;

    /* renamed from: e */
    public final CharSequence f7162e;

    /* renamed from: f */
    public final CharSequence f7163f;

    /* renamed from: g */
    public final CharSequence f7164g;

    /* renamed from: h */
    public final Bitmap f7165h;

    /* renamed from: i */
    public final Uri f7166i;

    /* renamed from: j */
    public final Bundle f7167j;

    /* renamed from: k */
    public final Uri f7168k;

    /* renamed from: l */
    public MediaDescription f7169l;

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    public class C1463a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m4629a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i14) {
            return new MediaDescriptionCompat[i14];
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    public static class C1464b {
        /* renamed from: a */
        public static MediaDescription m4634a(MediaDescription.Builder builder) {
            return builder.build();
        }

        /* renamed from: b */
        public static MediaDescription.Builder m4635b() {
            return new MediaDescription.Builder();
        }

        /* renamed from: c */
        public static CharSequence m4636c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        /* renamed from: d */
        public static Bundle m4637d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        /* renamed from: e */
        public static Bitmap m4638e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        /* renamed from: f */
        public static Uri m4639f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        /* renamed from: g */
        public static String m4640g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        /* renamed from: h */
        public static CharSequence m4641h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        /* renamed from: i */
        public static CharSequence m4642i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        /* renamed from: j */
        public static void m4643j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        /* renamed from: k */
        public static void m4644k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* renamed from: l */
        public static void m4645l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        /* renamed from: m */
        public static void m4646m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        /* renamed from: n */
        public static void m4647n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        /* renamed from: o */
        public static void m4648o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        /* renamed from: p */
        public static void m4649p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$c */
    public static class C1465c {
        /* renamed from: a */
        public static Uri m4650a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        /* renamed from: b */
        public static void m4651b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$d */
    public static final class C1466d {

        /* renamed from: a */
        public String f7170a;

        /* renamed from: b */
        public CharSequence f7171b;

        /* renamed from: c */
        public CharSequence f7172c;

        /* renamed from: d */
        public CharSequence f7173d;

        /* renamed from: e */
        public Bitmap f7174e;

        /* renamed from: f */
        public Uri f7175f;

        /* renamed from: g */
        public Bundle f7176g;

        /* renamed from: h */
        public Uri f7177h;

        /* renamed from: a */
        public MediaDescriptionCompat m4652a() {
            return new MediaDescriptionCompat(this.f7170a, this.f7171b, this.f7172c, this.f7173d, this.f7174e, this.f7175f, this.f7176g, this.f7177h);
        }

        /* renamed from: b */
        public C1466d m4653b(CharSequence charSequence) {
            this.f7173d = charSequence;
            return this;
        }

        /* renamed from: c */
        public C1466d m4654c(Bundle bundle) {
            this.f7176g = bundle;
            return this;
        }

        /* renamed from: d */
        public C1466d m4655d(Bitmap bitmap) {
            this.f7174e = bitmap;
            return this;
        }

        /* renamed from: e */
        public C1466d m4656e(Uri uri) {
            this.f7175f = uri;
            return this;
        }

        /* renamed from: f */
        public C1466d m4657f(String str) {
            this.f7170a = str;
            return this;
        }

        /* renamed from: g */
        public C1466d m4658g(Uri uri) {
            this.f7177h = uri;
            return this;
        }

        /* renamed from: h */
        public C1466d m4659h(CharSequence charSequence) {
            this.f7172c = charSequence;
            return this;
        }

        /* renamed from: i */
        public C1466d m4660i(CharSequence charSequence) {
            this.f7171b = charSequence;
            return this;
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f7161d = str;
        this.f7162e = charSequence;
        this.f7163f = charSequence2;
        this.f7164g = charSequence3;
        this.f7165h = bitmap;
        this.f7166i = uri;
        this.f7167j = bundle;
        this.f7168k = uri2;
    }

    /* renamed from: a */
    public static MediaDescriptionCompat m4629a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        C1466d c1466d = new C1466d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c1466d.m4657f(C1464b.m4640g(mediaDescription));
        c1466d.m4660i(C1464b.m4642i(mediaDescription));
        c1466d.m4659h(C1464b.m4641h(mediaDescription));
        c1466d.m4653b(C1464b.m4636c(mediaDescription));
        c1466d.m4655d(C1464b.m4638e(mediaDescription));
        c1466d.m4656e(C1464b.m4639f(mediaDescription));
        Bundle bundleM4637d = C1464b.m4637d(mediaDescription);
        if (bundleM4637d != null) {
            bundleM4637d = MediaSessionCompat.m4693c(bundleM4637d);
        }
        Uri uri = bundleM4637d != null ? (Uri) bundleM4637d.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleM4637d;
        } else if (!bundleM4637d.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleM4637d.size() != 2) {
            bundleM4637d.remove("android.support.v4.media.description.MEDIA_URI");
            bundleM4637d.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleM4637d;
        }
        c1466d.m4654c(bundle);
        if (uri != null) {
            c1466d.m4658g(uri);
        } else {
            c1466d.m4658g(C1465c.m4650a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatM4652a = c1466d.m4652a();
        mediaDescriptionCompatM4652a.f7169l = mediaDescription;
        return mediaDescriptionCompatM4652a;
    }

    /* renamed from: b */
    public Object m4630b() {
        MediaDescription mediaDescription = this.f7169l;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderM4635b = C1464b.m4635b();
        C1464b.m4647n(builderM4635b, this.f7161d);
        C1464b.m4649p(builderM4635b, this.f7162e);
        C1464b.m4648o(builderM4635b, this.f7163f);
        C1464b.m4643j(builderM4635b, this.f7164g);
        C1464b.m4645l(builderM4635b, this.f7165h);
        C1464b.m4646m(builderM4635b, this.f7166i);
        C1464b.m4644k(builderM4635b, this.f7167j);
        C1465c.m4651b(builderM4635b, this.f7168k);
        MediaDescription mediaDescriptionM4634a = C1464b.m4634a(builderM4635b);
        this.f7169l = mediaDescriptionM4634a;
        return mediaDescriptionM4634a;
    }

    /* renamed from: c */
    public String m4631c() {
        return this.f7161d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f7162e) + ", " + ((Object) this.f7163f) + ", " + ((Object) this.f7164g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        ((MediaDescription) m4630b()).writeToParcel(parcel, i14);
    }
}
