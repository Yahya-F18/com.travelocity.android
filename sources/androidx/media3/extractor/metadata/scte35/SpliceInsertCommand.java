package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4212y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C4518a();

    /* renamed from: d */
    public final long f25130d;

    /* renamed from: e */
    public final boolean f25131e;

    /* renamed from: f */
    public final boolean f25132f;

    /* renamed from: g */
    public final boolean f25133g;

    /* renamed from: h */
    public final boolean f25134h;

    /* renamed from: i */
    public final long f25135i;

    /* renamed from: j */
    public final long f25136j;

    /* renamed from: k */
    public final List<C4519b> f25137k;

    /* renamed from: l */
    public final boolean f25138l;

    /* renamed from: m */
    public final long f25139m;

    /* renamed from: n */
    public final int f25140n;

    /* renamed from: o */
    public final int f25141o;

    /* renamed from: p */
    public final int f25142p;

    /* renamed from: androidx.media3.extractor.metadata.scte35.SpliceInsertCommand$a */
    public class C4518a implements Parcelable.Creator<SpliceInsertCommand> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i14) {
            return new SpliceInsertCommand[i14];
        }
    }

    /* renamed from: androidx.media3.extractor.metadata.scte35.SpliceInsertCommand$b */
    public static final class C4519b {

        /* renamed from: a */
        public final int f25143a;

        /* renamed from: b */
        public final long f25144b;

        /* renamed from: c */
        public final long f25145c;

        public /* synthetic */ C4519b(int i14, long j14, long j15, C4518a c4518a) {
            this(i14, j14, j15);
        }

        /* renamed from: a */
        public static C4519b m21646a(Parcel parcel) {
            return new C4519b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: b */
        public void m21647b(Parcel parcel) {
            parcel.writeInt(this.f25143a);
            parcel.writeLong(this.f25144b);
            parcel.writeLong(this.f25145c);
        }

        public C4519b(int i14, long j14, long j15) {
            this.f25143a = i14;
            this.f25144b = j14;
            this.f25145c = j15;
        }
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, C4518a c4518a) {
        this(parcel);
    }

    /* renamed from: a */
    public static SpliceInsertCommand m21643a(C4212y c4212y, long j14, C4185e0 c4185e0) {
        List list;
        long j15;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i14;
        int iM19388H;
        int iM19388H2;
        boolean z18;
        int i15;
        long jM21664b;
        long jM19390J = c4212y.m19390J();
        boolean z19 = (c4212y.m19388H() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM19390J2 = -9223372036854775807L;
        if (z19) {
            list = list2;
            j15 = -9223372036854775807L;
            z14 = false;
            z15 = false;
            z16 = false;
            z17 = false;
            i14 = 0;
            iM19388H = 0;
            iM19388H2 = 0;
        } else {
            int iM19388H3 = c4212y.m19388H();
            boolean z24 = (iM19388H3 & 128) != 0;
            boolean z25 = (iM19388H3 & 64) != 0;
            boolean z26 = (iM19388H3 & 32) != 0;
            boolean z27 = (iM19388H3 & 16) != 0;
            long jM21664b2 = (!z25 || z27) ? -9223372036854775807L : TimeSignalCommand.m21664b(c4212y, j14);
            if (!z25) {
                int iM19388H4 = c4212y.m19388H();
                ArrayList arrayList = new ArrayList(iM19388H4);
                int i16 = 0;
                while (i16 < iM19388H4) {
                    int iM19388H5 = c4212y.m19388H();
                    if (z27) {
                        i15 = iM19388H4;
                        jM21664b = -9223372036854775807L;
                    } else {
                        i15 = iM19388H4;
                        jM21664b = TimeSignalCommand.m21664b(c4212y, j14);
                    }
                    arrayList.add(new C4519b(iM19388H5, jM21664b, c4185e0.m19133b(jM21664b), null));
                    i16++;
                    iM19388H4 = i15;
                }
                list2 = arrayList;
            }
            if (z26) {
                long jM19388H = c4212y.m19388H();
                boolean z28 = (128 & jM19388H) != 0;
                jM19390J2 = ((((jM19388H & 1) << 32) | c4212y.m19390J()) * 1000) / 90;
                z18 = z28;
            } else {
                z18 = false;
            }
            int iM19394N = c4212y.m19394N();
            long j16 = jM21664b2;
            j15 = jM19390J2;
            jM19390J2 = j16;
            iM19388H = c4212y.m19388H();
            iM19388H2 = c4212y.m19388H();
            i14 = iM19394N;
            z17 = z18;
            z14 = z24;
            z15 = z25;
            list = list2;
            z16 = z27;
        }
        return new SpliceInsertCommand(jM19390J, z19, z14, z15, z16, jM19390J2, c4185e0.m19133b(jM19390J2), list, z17, j15, i14, iM19388H, iM19388H2);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f25135i + ", programSplicePlaybackPositionUs= " + this.f25136j + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f25130d);
        parcel.writeByte(this.f25131e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25132f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25133g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25134h ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25135i);
        parcel.writeLong(this.f25136j);
        int size = this.f25137k.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            this.f25137k.get(i15).m21647b(parcel);
        }
        parcel.writeByte(this.f25138l ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25139m);
        parcel.writeInt(this.f25140n);
        parcel.writeInt(this.f25141o);
        parcel.writeInt(this.f25142p);
    }

    public SpliceInsertCommand(long j14, boolean z14, boolean z15, boolean z16, boolean z17, long j15, long j16, List<C4519b> list, boolean z18, long j17, int i14, int i15, int i16) {
        this.f25130d = j14;
        this.f25131e = z14;
        this.f25132f = z15;
        this.f25133g = z16;
        this.f25134h = z17;
        this.f25135i = j15;
        this.f25136j = j16;
        this.f25137k = Collections.unmodifiableList(list);
        this.f25138l = z18;
        this.f25139m = j17;
        this.f25140n = i14;
        this.f25141o = i15;
        this.f25142p = i16;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.f25130d = parcel.readLong();
        this.f25131e = parcel.readByte() == 1;
        this.f25132f = parcel.readByte() == 1;
        this.f25133g = parcel.readByte() == 1;
        this.f25134h = parcel.readByte() == 1;
        this.f25135i = parcel.readLong();
        this.f25136j = parcel.readLong();
        int i14 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(C4519b.m21646a(parcel));
        }
        this.f25137k = Collections.unmodifiableList(arrayList);
        this.f25138l = parcel.readByte() == 1;
        this.f25139m = parcel.readLong();
        this.f25140n = parcel.readInt();
        this.f25141o = parcel.readInt();
        this.f25142p = parcel.readInt();
    }
}
