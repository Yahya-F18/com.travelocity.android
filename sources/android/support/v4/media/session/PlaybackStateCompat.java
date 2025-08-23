package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.p482ws.WebSocketProtocol;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C1480a();

    /* renamed from: d */
    public final int f7218d;

    /* renamed from: e */
    public final long f7219e;

    /* renamed from: f */
    public final long f7220f;

    /* renamed from: g */
    public final float f7221g;

    /* renamed from: h */
    public final long f7222h;

    /* renamed from: i */
    public final int f7223i;

    /* renamed from: j */
    public final CharSequence f7224j;

    /* renamed from: k */
    public final long f7225k;

    /* renamed from: l */
    public List<CustomAction> f7226l;

    /* renamed from: m */
    public final long f7227m;

    /* renamed from: n */
    public final Bundle f7228n;

    /* renamed from: o */
    public PlaybackState f7229o;

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    public class C1480a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i14) {
            return new PlaybackStateCompat[i14];
        }
    }

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$b */
    public static class C1481b {
        /* renamed from: a */
        public static void m4721a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        /* renamed from: b */
        public static PlaybackState.CustomAction m4722b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        /* renamed from: c */
        public static PlaybackState m4723c(PlaybackState.Builder builder) {
            return builder.build();
        }

        /* renamed from: d */
        public static PlaybackState.Builder m4724d() {
            return new PlaybackState.Builder();
        }

        /* renamed from: e */
        public static PlaybackState.CustomAction.Builder m4725e(String str, CharSequence charSequence, int i14) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i14);
        }

        /* renamed from: f */
        public static String m4726f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        /* renamed from: g */
        public static long m4727g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        /* renamed from: h */
        public static long m4728h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        /* renamed from: i */
        public static long m4729i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        /* renamed from: j */
        public static List<PlaybackState.CustomAction> m4730j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        /* renamed from: k */
        public static CharSequence m4731k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        /* renamed from: l */
        public static Bundle m4732l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        /* renamed from: m */
        public static int m4733m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        /* renamed from: n */
        public static long m4734n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        /* renamed from: o */
        public static CharSequence m4735o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        /* renamed from: p */
        public static float m4736p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        /* renamed from: q */
        public static long m4737q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        /* renamed from: r */
        public static int m4738r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        /* renamed from: s */
        public static void m4739s(PlaybackState.Builder builder, long j14) {
            builder.setActions(j14);
        }

        /* renamed from: t */
        public static void m4740t(PlaybackState.Builder builder, long j14) {
            builder.setActiveQueueItemId(j14);
        }

        /* renamed from: u */
        public static void m4741u(PlaybackState.Builder builder, long j14) {
            builder.setBufferedPosition(j14);
        }

        /* renamed from: v */
        public static void m4742v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        /* renamed from: w */
        public static void m4743w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* renamed from: x */
        public static void m4744x(PlaybackState.Builder builder, int i14, long j14, float f14, long j15) {
            builder.setState(i14, j14, f14, j15);
        }
    }

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$c */
    public static class C1482c {
        /* renamed from: a */
        public static Bundle m4745a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        /* renamed from: b */
        public static void m4746b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    public PlaybackStateCompat(int i14, long j14, long j15, float f14, long j16, int i15, CharSequence charSequence, long j17, List<CustomAction> list, long j18, Bundle bundle) {
        this.f7218d = i14;
        this.f7219e = j14;
        this.f7220f = j15;
        this.f7221g = f14;
        this.f7222h = j16;
        this.f7223i = i15;
        this.f7224j = charSequence;
        this.f7225k = j17;
        this.f7226l = new ArrayList(list);
        this.f7227m = j18;
        this.f7228n = bundle;
    }

    /* renamed from: a */
    public static PlaybackStateCompat m4714a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listM4730j = C1481b.m4730j(playbackState);
        if (listM4730j != null) {
            arrayList = new ArrayList(listM4730j.size());
            Iterator<PlaybackState.CustomAction> it = listM4730j.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.m4716a(it.next()));
            }
        }
        Bundle bundleM4745a = C1482c.m4745a(playbackState);
        MediaSessionCompat.m4692a(bundleM4745a);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(C1481b.m4738r(playbackState), C1481b.m4737q(playbackState), C1481b.m4729i(playbackState), C1481b.m4736p(playbackState), C1481b.m4727g(playbackState), 0, C1481b.m4731k(playbackState), C1481b.m4734n(playbackState), arrayList, C1481b.m4728h(playbackState), bundleM4745a);
        playbackStateCompat.f7229o = playbackState;
        return playbackStateCompat;
    }

    /* renamed from: b */
    public static int m4715b(long j14) {
        if (j14 == 4) {
            return WebSocketProtocol.PAYLOAD_SHORT;
        }
        if (j14 == 2) {
            return 127;
        }
        if (j14 == 32) {
            return 87;
        }
        if (j14 == 16) {
            return 88;
        }
        if (j14 == 1) {
            return 86;
        }
        if (j14 == 64) {
            return 90;
        }
        if (j14 == 8) {
            return 89;
        }
        return j14 == 512 ? 85 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f7218d + ", position=" + this.f7219e + ", buffered position=" + this.f7220f + ", speed=" + this.f7221g + ", updated=" + this.f7225k + ", actions=" + this.f7222h + ", error code=" + this.f7223i + ", error message=" + this.f7224j + ", custom actions=" + this.f7226l + ", active item id=" + this.f7227m + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f7218d);
        parcel.writeLong(this.f7219e);
        parcel.writeFloat(this.f7221g);
        parcel.writeLong(this.f7225k);
        parcel.writeLong(this.f7220f);
        parcel.writeLong(this.f7222h);
        TextUtils.writeToParcel(this.f7224j, parcel, i14);
        parcel.writeTypedList(this.f7226l);
        parcel.writeLong(this.f7227m);
        parcel.writeBundle(this.f7228n);
        parcel.writeInt(this.f7223i);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C1479a();

        /* renamed from: d */
        public final String f7230d;

        /* renamed from: e */
        public final CharSequence f7231e;

        /* renamed from: f */
        public final int f7232f;

        /* renamed from: g */
        public final Bundle f7233g;

        /* renamed from: h */
        public PlaybackState.CustomAction f7234h;

        /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        public class C1479a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i14) {
                return new CustomAction[i14];
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i14, Bundle bundle) {
            this.f7230d = str;
            this.f7231e = charSequence;
            this.f7232f = i14;
            this.f7233g = bundle;
        }

        /* renamed from: a */
        public static CustomAction m4716a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleM4732l = C1481b.m4732l(customAction);
            MediaSessionCompat.m4692a(bundleM4732l);
            CustomAction customAction2 = new CustomAction(C1481b.m4726f(customAction), C1481b.m4735o(customAction), C1481b.m4733m(customAction), bundleM4732l);
            customAction2.f7234h = customAction;
            return customAction2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f7231e) + ", mIcon=" + this.f7232f + ", mExtras=" + this.f7233g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeString(this.f7230d);
            TextUtils.writeToParcel(this.f7231e, parcel, i14);
            parcel.writeInt(this.f7232f);
            parcel.writeBundle(this.f7233g);
        }

        public CustomAction(Parcel parcel) {
            this.f7230d = parcel.readString();
            this.f7231e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f7232f = parcel.readInt();
            this.f7233g = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f7218d = parcel.readInt();
        this.f7219e = parcel.readLong();
        this.f7221g = parcel.readFloat();
        this.f7225k = parcel.readLong();
        this.f7220f = parcel.readLong();
        this.f7222h = parcel.readLong();
        this.f7224j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f7226l = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f7227m = parcel.readLong();
        this.f7228n = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f7223i = parcel.readInt();
    }
}
