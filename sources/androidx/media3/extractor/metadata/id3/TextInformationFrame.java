package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.List;
import nm3.AbstractC55507l0;

/* loaded from: classes12.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new C4511a();

    /* renamed from: e */
    public final String f25110e;

    /* renamed from: f */
    @Deprecated
    public final String f25111f;

    /* renamed from: g */
    public final AbstractC55507l0<String> f25112g;

    /* renamed from: androidx.media3.extractor.metadata.id3.TextInformationFrame$a */
    public class C4511a implements Parcelable.Creator<TextInformationFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i14) {
            return new TextInformationFrame[i14];
        }
    }

    public /* synthetic */ TextInformationFrame(Parcel parcel, C4511a c4511a) {
        this(parcel);
    }

    /* renamed from: a */
    public static List<Integer> m21625a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: E0 */
    public void mo18846E0(C4171b.b bVar) throws NumberFormatException {
        String str = this.f25099d;
        str.getClass();
        char c14 = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c14 = 0;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c14 = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c14 = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c14 = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c14 = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c14 = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c14 = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c14 = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c14 = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c14 = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c14 = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c14 = 11;
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c14 = '\f';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c14 = '\r';
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c14 = 14;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c14 = 15;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c14 = 16;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c14 = 17;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c14 = 18;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c14 = 19;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c14 = 20;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c14 = 21;
                    break;
                }
                break;
        }
        try {
            switch (c14) {
                case 0:
                case '\n':
                    bVar.m19006N(this.f25112g.get(0));
                    break;
                case 1:
                case 11:
                    bVar.m19011S(this.f25112g.get(0));
                    break;
                case 2:
                case '\f':
                    String str2 = this.f25112g.get(0);
                    bVar.m19023e0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m19022d0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    bVar.m19007O(this.f25112g.get(0));
                    break;
                case 4:
                case 18:
                    bVar.m19005M(this.f25112g.get(0));
                    break;
                case 5:
                case 19:
                    bVar.m19012T(this.f25112g.get(0));
                    break;
                case 6:
                case 20:
                    String[] strArrM19271l1 = C4197k0.m19271l1(this.f25112g.get(0), AgentHeaderCreator.AGENT_DIVIDER);
                    bVar.m19033o0(Integer.valueOf(Integer.parseInt(strArrM19271l1[0]))).m19032n0(strArrM19271l1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM19271l1[1])) : null);
                    break;
                case 7:
                case 16:
                    bVar.m19030l0(this.f25112g.get(0));
                    break;
                case '\b':
                case 15:
                    bVar.m19034p0(this.f25112g.get(0));
                    break;
                case '\t':
                case 21:
                    bVar.m19024f0(Integer.valueOf(Integer.parseInt(this.f25112g.get(0))));
                    break;
                case '\r':
                    List<Integer> listM21625a = m21625a(this.f25112g.get(0));
                    int size = listM21625a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.m19022d0(listM21625a.get(2));
                            }
                        }
                        bVar.m19023e0(listM21625a.get(1));
                    }
                    bVar.m19024f0(listM21625a.get(0));
                    break;
                case 14:
                    List<Integer> listM21625a2 = m21625a(this.f25112g.get(0));
                    int size2 = listM21625a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.m19025g0(listM21625a2.get(2));
                            }
                        }
                        bVar.m19026h0(listM21625a2.get(1));
                    }
                    bVar.m19027i0(listM21625a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TextInformationFrame.class == obj.getClass()) {
            TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
            if (C4197k0.m19242c(this.f25099d, textInformationFrame.f25099d) && C4197k0.m19242c(this.f25110e, textInformationFrame.f25110e) && this.f25112g.equals(textInformationFrame.f25112g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f25099d.hashCode()) * 31;
        String str = this.f25110e;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f25112g.hashCode();
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": description=" + this.f25110e + ": values=" + this.f25112g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25099d);
        parcel.writeString(this.f25110e);
        parcel.writeStringArray((String[]) this.f25112g.toArray(new String[0]));
    }

    public TextInformationFrame(String str, String str2, List<String> list) {
        super(str);
        C4176a.m19070a(!list.isEmpty());
        this.f25110e = str2;
        AbstractC55507l0<String> abstractC55507l0M172900u = AbstractC55507l0.m172900u(list);
        this.f25112g = abstractC55507l0M172900u;
        this.f25111f = abstractC55507l0M172900u.get(0);
    }

    public TextInformationFrame(Parcel parcel) {
        this((String) C4176a.m19074e(parcel.readString()), parcel.readString(), AbstractC55507l0.m172901v((String[]) C4176a.m19074e(parcel.createStringArray())));
    }
}
