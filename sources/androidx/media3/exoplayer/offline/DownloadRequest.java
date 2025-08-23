package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.C4197k0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new C4405a();

    /* renamed from: d */
    public final String f24348d;

    /* renamed from: e */
    public final Uri f24349e;

    /* renamed from: f */
    public final String f24350f;

    /* renamed from: g */
    public final List<StreamKey> f24351g;

    /* renamed from: h */
    public final byte[] f24352h;

    /* renamed from: i */
    public final String f24353i;

    /* renamed from: j */
    public final byte[] f24354j;

    public static class UnsupportedRequestException extends IOException {
    }

    /* renamed from: androidx.media3.exoplayer.offline.DownloadRequest$a */
    public class C4405a implements Parcelable.Creator<DownloadRequest> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int i14) {
            return new DownloadRequest[i14];
        }
    }

    public DownloadRequest(Parcel parcel) {
        this.f24348d = (String) C4197k0.m19260i(parcel.readString());
        this.f24349e = Uri.parse((String) C4197k0.m19260i(parcel.readString()));
        this.f24350f = parcel.readString();
        int i14 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f24351g = Collections.unmodifiableList(arrayList);
        this.f24352h = parcel.createByteArray();
        this.f24353i = parcel.readString();
        this.f24354j = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f24348d.equals(downloadRequest.f24348d) && this.f24349e.equals(downloadRequest.f24349e) && C4197k0.m19242c(this.f24350f, downloadRequest.f24350f) && this.f24351g.equals(downloadRequest.f24351g) && Arrays.equals(this.f24352h, downloadRequest.f24352h) && C4197k0.m19242c(this.f24353i, downloadRequest.f24353i) && Arrays.equals(this.f24354j, downloadRequest.f24354j);
    }

    public final int hashCode() {
        int iHashCode = ((this.f24348d.hashCode() * 961) + this.f24349e.hashCode()) * 31;
        String str = this.f24350f;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f24351g.hashCode()) * 31) + Arrays.hashCode(this.f24352h)) * 31;
        String str2 = this.f24353i;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f24354j);
    }

    public String toString() {
        return this.f24350f + ":" + this.f24348d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f24348d);
        parcel.writeString(this.f24349e.toString());
        parcel.writeString(this.f24350f);
        parcel.writeInt(this.f24351g.size());
        for (int i15 = 0; i15 < this.f24351g.size(); i15++) {
            parcel.writeParcelable(this.f24351g.get(i15), 0);
        }
        parcel.writeByteArray(this.f24352h);
        parcel.writeString(this.f24353i);
        parcel.writeByteArray(this.f24354j);
    }
}
