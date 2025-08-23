package qx3;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessageStringCodingException;
import px3.InterfaceC61546f;
import px3.InterfaceC61547g;
import px3.InterfaceC61548h;
import px3.InterfaceC61549i;
import px3.InterfaceC61550j;
import px3.InterfaceC61551k;
import px3.InterfaceC61552l;
import px3.InterfaceC61554n;
import px3.InterfaceC61555o;
import px3.InterfaceC61559s;

/* compiled from: AbstractImmutableRawValue.java */
/* renamed from: qx3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC63369a extends AbstractC63370b implements InterfaceC61559s, InterfaceC61555o {

    /* renamed from: g */
    public static final char[] f252580g = "0123456789ABCDEF".toCharArray();

    /* renamed from: d */
    public final byte[] f252581d;

    /* renamed from: e */
    public volatile String f252582e;

    /* renamed from: f */
    public volatile CharacterCodingException f252583f;

    public AbstractC63369a(byte[] bArr) {
        this.f252581d = bArr;
    }

    /* renamed from: X */
    public static void m197064X(StringBuilder sb4, String str) {
        sb4.append("\"");
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        sb4.append("\\b");
                        break;
                    case '\t':
                        sb4.append("\\t");
                        break;
                    case '\n':
                        sb4.append("\\n");
                        break;
                    case 11:
                    default:
                        m197065a0(sb4, cCharAt);
                        break;
                    case '\f':
                        sb4.append("\\f");
                        break;
                    case '\r':
                        sb4.append("\\r");
                        break;
                }
            } else if (cCharAt <= 127) {
                if (cCharAt == '\"') {
                    sb4.append("\\\"");
                } else if (cCharAt != '\\') {
                    sb4.append(cCharAt);
                } else {
                    sb4.append("\\\\");
                }
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                sb4.append(cCharAt);
            } else {
                m197065a0(sb4, cCharAt);
            }
        }
        sb4.append("\"");
    }

    /* renamed from: a0 */
    public static void m197065a0(StringBuilder sb4, int i14) {
        sb4.append("\\u");
        char[] cArr = f252580g;
        sb4.append(cArr[(i14 >> 12) & 15]);
        sb4.append(cArr[(i14 >> 8) & 15]);
        sb4.append(cArr[(i14 >> 4) & 15]);
        sb4.append(cArr[i14 & 15]);
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: A */
    public /* bridge */ /* synthetic */ boolean mo192237A() {
        return super.mo192237A();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: E */
    public /* bridge */ /* synthetic */ boolean mo192241E() {
        return super.mo192241E();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: F */
    public /* bridge */ /* synthetic */ boolean mo192242F() {
        return super.mo192242F();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: K */
    public /* bridge */ /* synthetic */ boolean mo192243K() {
        return super.mo192243K();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: L */
    public /* bridge */ /* synthetic */ boolean mo192244L() {
        return super.mo192244L();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: M */
    public /* bridge */ /* synthetic */ boolean mo192245M() {
        return super.mo192245M();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: P */
    public /* bridge */ /* synthetic */ InterfaceC61546f mo192240D() {
        return super.mo192240D();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: Q */
    public /* bridge */ /* synthetic */ InterfaceC61547g mo192255w() {
        return super.mo192255w();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: R */
    public /* bridge */ /* synthetic */ InterfaceC61548h mo192239C() {
        return super.mo192239C();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: S */
    public /* bridge */ /* synthetic */ InterfaceC61549i mo192254v() {
        return super.mo192254v();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: T */
    public /* bridge */ /* synthetic */ InterfaceC61550j mo192246N() {
        return super.mo192246N();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: U */
    public /* bridge */ /* synthetic */ InterfaceC61551k mo192249n() {
        return super.mo192249n();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: V */
    public /* bridge */ /* synthetic */ InterfaceC61552l mo192248i() {
        return super.mo192248i();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: W */
    public /* bridge */ /* synthetic */ InterfaceC61554n mo192238B() {
        return super.mo192238B();
    }

    /* renamed from: Y */
    public ByteBuffer m197074Y() {
        return ByteBuffer.wrap(this.f252581d).asReadOnlyBuffer();
    }

    /* renamed from: Z */
    public final void m197075Z() {
        synchronized (this.f252581d) {
            if (this.f252582e != null) {
                return;
            }
            try {
                CharsetDecoder charsetDecoderNewDecoder = MessagePack.UTF8.newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                this.f252582e = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(m197074Y()).toString();
            } catch (CharacterCodingException e14) {
                try {
                    CharsetDecoder charsetDecoderNewDecoder2 = MessagePack.UTF8.newDecoder();
                    CodingErrorAction codingErrorAction2 = CodingErrorAction.REPLACE;
                    this.f252582e = charsetDecoderNewDecoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2).decode(m197074Y()).toString();
                    this.f252583f = e14;
                } catch (CharacterCodingException e15) {
                    throw new MessageStringCodingException(e15);
                }
            }
        }
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo192247b() {
        return super.mo192247b();
    }

    @Override // px3.InterfaceC61559s
    /* renamed from: k */
    public String mo192235k() {
        if (this.f252582e == null) {
            m197075Z();
        }
        if (this.f252583f == null) {
            return this.f252582e;
        }
        throw new MessageStringCodingException(this.f252583f);
    }

    @Override // px3.InterfaceC61559s
    /* renamed from: l */
    public byte[] mo192236l() {
        byte[] bArr = this.f252581d;
        return Arrays.copyOf(bArr, bArr.length);
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: o */
    public /* bridge */ /* synthetic */ boolean mo192250o() {
        return super.mo192250o();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo192251q() {
        return super.mo192251q();
    }

    @Override // px3.InterfaceC61561u
    public String toJson() {
        StringBuilder sb4 = new StringBuilder();
        m197064X(sb4, toString());
        return sb4.toString();
    }

    public String toString() {
        if (this.f252582e == null) {
            m197075Z();
        }
        return this.f252582e;
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo192256y() {
        return super.mo192256y();
    }

    public AbstractC63369a(String str) {
        this.f252582e = str;
        this.f252581d = str.getBytes(MessagePack.UTF8);
    }
}
