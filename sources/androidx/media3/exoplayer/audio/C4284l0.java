package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.decoder.DecoderInputBuffer;
import com.expedia.bookings.data.SuggestionResultType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import org.msgpack.core.MessagePack;
import p037b6.C6074h0;
import qm3.C62658h;

/* compiled from: OggOpusAudioPacketizer.java */
/* renamed from: androidx.media3.exoplayer.audio.l0 */
/* loaded from: classes.dex */
public final class C4284l0 {

    /* renamed from: d */
    public static final byte[] f23467d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, MessagePack.Code.FIXEXT2, MessagePack.Code.BIN16, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};

    /* renamed from: e */
    public static final byte[] f23468e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a */
    public ByteBuffer f23469a = AudioProcessor.f22824a;

    /* renamed from: c */
    public int f23471c = 0;

    /* renamed from: b */
    public int f23470b = 2;

    /* renamed from: a */
    public void m19818a(DecoderInputBuffer decoderInputBuffer, List<byte[]> list) {
        C4176a.m19074e(decoderInputBuffer.f23225g);
        if (decoderInputBuffer.f23225g.limit() - decoderInputBuffer.f23225g.position() == 0) {
            return;
        }
        this.f23469a = m19819b(decoderInputBuffer.f23225g, (this.f23470b == 2 && (list.size() == 1 || list.size() == 3)) ? list.get(0) : null);
        decoderInputBuffer.mo19539m();
        decoderInputBuffer.m19541z(this.f23469a.remaining());
        decoderInputBuffer.f23225g.put(this.f23469a);
        decoderInputBuffer.m19536A();
    }

    /* renamed from: b */
    public final ByteBuffer m19819b(ByteBuffer byteBuffer, byte[] bArr) {
        int i14;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i15 = iLimit - iPosition;
        int i16 = (i15 + SuggestionResultType.REGION) / SuggestionResultType.REGION;
        int length = i16 + 27 + i15;
        if (this.f23470b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f23467d.length;
            length += f23468e.length + length2;
            i14 = length2;
        } else {
            i14 = 0;
        }
        ByteBuffer byteBufferM19820c = m19820c(length);
        if (this.f23470b == 2) {
            if (bArr != null) {
                m19822e(byteBufferM19820c, bArr);
            } else {
                byteBufferM19820c.put(f23467d);
            }
            byteBufferM19820c.put(f23468e);
        }
        int iM26985j = this.f23471c + C6074h0.m26985j(byteBuffer);
        this.f23471c = iM26985j;
        m19823f(byteBufferM19820c, iM26985j, this.f23470b, i16, false);
        for (int i17 = 0; i17 < i16; i17++) {
            if (i15 >= 255) {
                byteBufferM19820c.put((byte) -1);
                i15 -= 255;
            } else {
                byteBufferM19820c.put((byte) i15);
                i15 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferM19820c.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM19820c.flip();
        if (this.f23470b == 2) {
            byte[] bArrArray = byteBufferM19820c.array();
            int iArrayOffset = byteBufferM19820c.arrayOffset() + i14;
            byte[] bArr2 = f23468e;
            byteBufferM19820c.putInt(i14 + bArr2.length + 22, C4197k0.m19305x(bArrArray, iArrayOffset + bArr2.length, byteBufferM19820c.limit() - byteBufferM19820c.position(), 0));
        } else {
            byteBufferM19820c.putInt(22, C4197k0.m19305x(byteBufferM19820c.array(), byteBufferM19820c.arrayOffset(), byteBufferM19820c.limit() - byteBufferM19820c.position(), 0));
        }
        this.f23470b++;
        return byteBufferM19820c;
    }

    /* renamed from: c */
    public final ByteBuffer m19820c(int i14) {
        if (this.f23469a.capacity() < i14) {
            this.f23469a = ByteBuffer.allocate(i14).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f23469a.clear();
        }
        return this.f23469a;
    }

    /* renamed from: d */
    public void m19821d() {
        this.f23469a = AudioProcessor.f22824a;
        this.f23471c = 0;
        this.f23470b = 2;
    }

    /* renamed from: e */
    public final void m19822e(ByteBuffer byteBuffer, byte[] bArr) {
        m19823f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(C62658h.m194993a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, C4197k0.m19305x(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    /* renamed from: f */
    public final void m19823f(ByteBuffer byteBuffer, long j14, int i14, int i15, boolean z14) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z14 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j14);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i14);
        byteBuffer.putInt(0);
        byteBuffer.put(C62658h.m194993a(i15));
    }
}
