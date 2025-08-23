package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4212y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C4521a();

    /* renamed from: d */
    public final List<C4523c> f25146d;

    /* renamed from: androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand$a */
    public class C4521a implements Parcelable.Creator<SpliceScheduleCommand> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i14) {
            return new SpliceScheduleCommand[i14];
        }
    }

    /* renamed from: androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand$b */
    public static final class C4522b {

        /* renamed from: a */
        public final int f25147a;

        /* renamed from: b */
        public final long f25148b;

        public /* synthetic */ C4522b(int i14, long j14, C4521a c4521a) {
            this(i14, j14);
        }

        /* renamed from: c */
        public static C4522b m21655c(Parcel parcel) {
            return new C4522b(parcel.readInt(), parcel.readLong());
        }

        /* renamed from: d */
        public final void m21656d(Parcel parcel) {
            parcel.writeInt(this.f25147a);
            parcel.writeLong(this.f25148b);
        }

        public C4522b(int i14, long j14) {
            this.f25147a = i14;
            this.f25148b = j14;
        }
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C4521a c4521a) {
        this(parcel);
    }

    /* renamed from: a */
    public static SpliceScheduleCommand m21650a(C4212y c4212y) {
        int iM19388H = c4212y.m19388H();
        ArrayList arrayList = new ArrayList(iM19388H);
        for (int i14 = 0; i14 < iM19388H; i14++) {
            arrayList.add(C4523c.m21661e(c4212y));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        int size = this.f25146d.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            this.f25146d.get(i15).m21662f(parcel);
        }
    }

    public SpliceScheduleCommand(List<C4523c> list) {
        this.f25146d = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int i14 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(C4523c.m21660d(parcel));
        }
        this.f25146d = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand$c */
    public static final class C4523c {

        /* renamed from: a */
        public final long f25149a;

        /* renamed from: b */
        public final boolean f25150b;

        /* renamed from: c */
        public final boolean f25151c;

        /* renamed from: d */
        public final boolean f25152d;

        /* renamed from: e */
        public final long f25153e;

        /* renamed from: f */
        public final List<C4522b> f25154f;

        /* renamed from: g */
        public final boolean f25155g;

        /* renamed from: h */
        public final long f25156h;

        /* renamed from: i */
        public final int f25157i;

        /* renamed from: j */
        public final int f25158j;

        /* renamed from: k */
        public final int f25159k;

        public C4523c(long j14, boolean z14, boolean z15, boolean z16, List<C4522b> list, long j15, boolean z17, long j16, int i14, int i15, int i16) {
            this.f25149a = j14;
            this.f25150b = z14;
            this.f25151c = z15;
            this.f25152d = z16;
            this.f25154f = Collections.unmodifiableList(list);
            this.f25153e = j15;
            this.f25155g = z17;
            this.f25156h = j16;
            this.f25157i = i14;
            this.f25158j = i15;
            this.f25159k = i16;
        }

        /* renamed from: d */
        public static C4523c m21660d(Parcel parcel) {
            return new C4523c(parcel);
        }

        /* renamed from: e */
        public static C4523c m21661e(C4212y c4212y) {
            boolean z14;
            ArrayList arrayList;
            boolean z15;
            boolean z16;
            long j14;
            boolean z17;
            long j15;
            int i14;
            int i15;
            int iM19388H;
            boolean z18;
            long jM19390J;
            long jM19390J2 = c4212y.m19390J();
            boolean z19 = true;
            if ((c4212y.m19388H() & 128) != 0) {
                z14 = true;
            } else {
                z14 = true;
                z19 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z19) {
                arrayList = arrayList2;
                z15 = false;
                z16 = false;
                j14 = -9223372036854775807L;
                z17 = false;
                j15 = -9223372036854775807L;
                i14 = 0;
                i15 = 0;
                iM19388H = 0;
            } else {
                int iM19388H2 = c4212y.m19388H();
                boolean z24 = (iM19388H2 & 128) != 0 ? z14 : false;
                boolean z25 = (iM19388H2 & 64) != 0 ? z14 : false;
                boolean z26 = (iM19388H2 & 32) != 0 ? z14 : false;
                long jM19390J3 = z25 ? c4212y.m19390J() : -9223372036854775807L;
                if (!z25) {
                    int iM19388H3 = c4212y.m19388H();
                    ArrayList arrayList3 = new ArrayList(iM19388H3);
                    int i16 = 0;
                    while (i16 < iM19388H3) {
                        arrayList3.add(new C4522b(c4212y.m19388H(), c4212y.m19390J(), null));
                        i16++;
                        iM19388H3 = iM19388H3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z26) {
                    long jM19388H = c4212y.m19388H();
                    boolean z27 = (128 & jM19388H) != 0;
                    jM19390J = ((((jM19388H & 1) << 32) | c4212y.m19390J()) * 1000) / 90;
                    z18 = z27;
                } else {
                    z18 = false;
                    jM19390J = -9223372036854775807L;
                }
                int iM19394N = c4212y.m19394N();
                int iM19388H4 = c4212y.m19388H();
                boolean z28 = z24;
                z17 = z18;
                z15 = z28;
                iM19388H = c4212y.m19388H();
                long j16 = jM19390J3;
                i14 = iM19394N;
                i15 = iM19388H4;
                long j17 = jM19390J;
                arrayList = arrayList2;
                z16 = z25;
                j14 = j16;
                j15 = j17;
            }
            return new C4523c(jM19390J2, z19, z15, z16, arrayList, j14, z17, j15, i14, i15, iM19388H);
        }

        /* renamed from: f */
        public final void m21662f(Parcel parcel) {
            parcel.writeLong(this.f25149a);
            parcel.writeByte(this.f25150b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f25151c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f25152d ? (byte) 1 : (byte) 0);
            int size = this.f25154f.size();
            parcel.writeInt(size);
            for (int i14 = 0; i14 < size; i14++) {
                this.f25154f.get(i14).m21656d(parcel);
            }
            parcel.writeLong(this.f25153e);
            parcel.writeByte(this.f25155g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f25156h);
            parcel.writeInt(this.f25157i);
            parcel.writeInt(this.f25158j);
            parcel.writeInt(this.f25159k);
        }

        public C4523c(Parcel parcel) {
            this.f25149a = parcel.readLong();
            this.f25150b = parcel.readByte() == 1;
            this.f25151c = parcel.readByte() == 1;
            this.f25152d = parcel.readByte() == 1;
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList.add(C4522b.m21655c(parcel));
            }
            this.f25154f = Collections.unmodifiableList(arrayList);
            this.f25153e = parcel.readLong();
            this.f25155g = parcel.readByte() == 1;
            this.f25156h = parcel.readLong();
            this.f25157i = parcel.readInt();
            this.f25158j = parcel.readInt();
            this.f25159k = parcel.readInt();
        }
    }
}
