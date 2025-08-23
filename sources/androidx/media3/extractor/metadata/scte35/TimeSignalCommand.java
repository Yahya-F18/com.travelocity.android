package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4212y;

/* loaded from: classes12.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C4524a();

    /* renamed from: d */
    public final long f25160d;

    /* renamed from: e */
    public final long f25161e;

    /* renamed from: androidx.media3.extractor.metadata.scte35.TimeSignalCommand$a */
    public class C4524a implements Parcelable.Creator<TimeSignalCommand> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i14) {
            return new TimeSignalCommand[i14];
        }
    }

    public /* synthetic */ TimeSignalCommand(long j14, long j15, C4524a c4524a) {
        this(j14, j15);
    }

    /* renamed from: a */
    public static TimeSignalCommand m21663a(C4212y c4212y, long j14, C4185e0 c4185e0) {
        long jM21664b = m21664b(c4212y, j14);
        return new TimeSignalCommand(jM21664b, c4185e0.m19133b(jM21664b));
    }

    /* renamed from: b */
    public static long m21664b(C4212y c4212y, long j14) {
        long jM19388H = c4212y.m19388H();
        if ((128 & jM19388H) != 0) {
            return 8589934591L & ((((jM19388H & 1) << 32) | c4212y.m19390J()) + j14);
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f25160d + ", playbackPositionUs= " + this.f25161e + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f25160d);
        parcel.writeLong(this.f25161e);
    }

    public TimeSignalCommand(long j14, long j15) {
        this.f25160d = j14;
        this.f25161e = j15;
    }
}
