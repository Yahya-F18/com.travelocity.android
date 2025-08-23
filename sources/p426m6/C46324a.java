package p426m6;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52594c;
import mm3.C52597e;
import p337j6.AbstractC36164c;
import p337j6.C36163b;

/* compiled from: IcyDecoder.java */
/* renamed from: m6.a */
/* loaded from: classes12.dex */
public final class C46324a extends AbstractC36164c {

    /* renamed from: c */
    public static final Pattern f185716c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: a */
    public final CharsetDecoder f185717a = C52597e.f210590c.newDecoder();

    /* renamed from: b */
    public final CharsetDecoder f185718b = C52597e.f210589b.newDecoder();

    @Override // p337j6.AbstractC36164c
    /* renamed from: b */
    public Metadata mo108225b(C36163b c36163b, ByteBuffer byteBuffer) {
        String strM145963c = m145963c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM145963c == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f185716c.matcher(strM145963c);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM165221e = C52594c.m165221e(strGroup);
                strM165221e.getClass();
                if (strM165221e.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM165221e.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }

    /* renamed from: c */
    public final String m145963c(ByteBuffer byteBuffer) {
        try {
            return this.f185717a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f185718b.decode(byteBuffer).toString();
                this.f185718b.reset();
                byteBuffer.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f185718b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th4) {
                this.f185718b.reset();
                byteBuffer.rewind();
                throw th4;
            }
        } finally {
            this.f185717a.reset();
            byteBuffer.rewind();
        }
    }
}
