package androidx.media3.extractor.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class EventMessage implements Metadata.Entry {

    /* renamed from: d */
    public final String f25051d;

    /* renamed from: e */
    public final String f25052e;

    /* renamed from: f */
    public final long f25053f;

    /* renamed from: g */
    public final long f25054g;

    /* renamed from: h */
    public final byte[] f25055h;

    /* renamed from: i */
    public int f25056i;

    /* renamed from: j */
    public static final C4165a f25049j = new C4165a.b().m18931i0("application/id3").m18904H();

    /* renamed from: k */
    public static final C4165a f25050k = new C4165a.b().m18931i0("application/x-scte35").m18904H();
    public static final Parcelable.Creator<EventMessage> CREATOR = new C4497a();

    /* renamed from: androidx.media3.extractor.metadata.emsg.EventMessage$a */
    public class C4497a implements Parcelable.Creator<EventMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i14) {
            return new EventMessage[i14];
        }
    }

    public EventMessage(String str, String str2, long j14, long j15, byte[] bArr) {
        this.f25051d = str;
        this.f25052e = str2;
        this.f25053f = j14;
        this.f25054g = j15;
        this.f25055h = bArr;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: J */
    public byte[] mo18847J() {
        if (mo18848Z() != null) {
            return this.f25055h;
        }
        return null;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: Z */
    public C4165a mo18848Z() {
        String str = this.f25051d;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f25050k;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f25049j;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EventMessage.class == obj.getClass()) {
            EventMessage eventMessage = (EventMessage) obj;
            if (this.f25053f == eventMessage.f25053f && this.f25054g == eventMessage.f25054g && C4197k0.m19242c(this.f25051d, eventMessage.f25051d) && C4197k0.m19242c(this.f25052e, eventMessage.f25052e) && Arrays.equals(this.f25055h, eventMessage.f25055h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f25056i == 0) {
            String str = this.f25051d;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f25052e;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j14 = this.f25053f;
            int i14 = (((iHashCode + iHashCode2) * 31) + ((int) (j14 ^ (j14 >>> 32)))) * 31;
            long j15 = this.f25054g;
            this.f25056i = ((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + Arrays.hashCode(this.f25055h);
        }
        return this.f25056i;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f25051d + ", id=" + this.f25054g + ", durationMs=" + this.f25053f + ", value=" + this.f25052e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25051d);
        parcel.writeString(this.f25052e);
        parcel.writeLong(this.f25053f);
        parcel.writeLong(this.f25054g);
        parcel.writeByteArray(this.f25055h);
    }

    public EventMessage(Parcel parcel) {
        this.f25051d = (String) C4197k0.m19260i(parcel.readString());
        this.f25052e = (String) C4197k0.m19260i(parcel.readString());
        this.f25053f = parcel.readLong();
        this.f25054g = parcel.readLong();
        this.f25055h = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
