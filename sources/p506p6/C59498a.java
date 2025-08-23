package p506p6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.scte35.PrivateCommand;
import androidx.media3.extractor.metadata.scte35.SpliceInsertCommand;
import androidx.media3.extractor.metadata.scte35.SpliceNullCommand;
import androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand;
import androidx.media3.extractor.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;
import p337j6.AbstractC36164c;
import p337j6.C36163b;

/* compiled from: SpliceInfoDecoder.java */
/* renamed from: p6.a */
/* loaded from: classes12.dex */
public final class C59498a extends AbstractC36164c {

    /* renamed from: a */
    public final C4212y f236346a = new C4212y();

    /* renamed from: b */
    public final C4211x f236347b = new C4211x();

    /* renamed from: c */
    public C4185e0 f236348c;

    @Override // p337j6.AbstractC36164c
    /* renamed from: b */
    public Metadata mo108225b(C36163b c36163b, ByteBuffer byteBuffer) {
        C4185e0 c4185e0 = this.f236348c;
        if (c4185e0 == null || c36163b.f138768m != c4185e0.m19137f()) {
            C4185e0 c4185e02 = new C4185e0(c36163b.f23227i);
            this.f236348c = c4185e02;
            c4185e02.m19132a(c36163b.f23227i - c36163b.f138768m);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f236346a.m19399S(bArrArray, iLimit);
        this.f236347b.m19376o(bArrArray, iLimit);
        this.f236347b.m19379r(39);
        long jM19369h = (this.f236347b.m19369h(1) << 32) | this.f236347b.m19369h(32);
        this.f236347b.m19379r(20);
        int iM19369h = this.f236347b.m19369h(12);
        int iM19369h2 = this.f236347b.m19369h(8);
        this.f236346a.m19402V(14);
        Metadata.Entry entryM21663a = iM19369h2 != 0 ? iM19369h2 != 255 ? iM19369h2 != 4 ? iM19369h2 != 5 ? iM19369h2 != 6 ? null : TimeSignalCommand.m21663a(this.f236346a, jM19369h, this.f236348c) : SpliceInsertCommand.m21643a(this.f236346a, jM19369h, this.f236348c) : SpliceScheduleCommand.m21650a(this.f236346a) : PrivateCommand.m21640a(this.f236346a, iM19369h, jM19369h) : new SpliceNullCommand();
        return entryM21663a == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entryM21663a);
    }
}
