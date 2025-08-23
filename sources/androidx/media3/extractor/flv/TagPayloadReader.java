package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4212y;
import p037b6.InterfaceC6086n0;

/* loaded from: classes12.dex */
public abstract class TagPayloadReader {

    /* renamed from: a */
    public final InterfaceC6086n0 f25036a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    public TagPayloadReader(InterfaceC6086n0 interfaceC6086n0) {
        this.f25036a = interfaceC6086n0;
    }

    /* renamed from: a */
    public final boolean m21590a(C4212y c4212y, long j14) throws ParserException {
        return mo21591b(c4212y) && mo21592c(c4212y, j14);
    }

    /* renamed from: b */
    public abstract boolean mo21591b(C4212y c4212y) throws ParserException;

    /* renamed from: c */
    public abstract boolean mo21592c(C4212y c4212y, long j14) throws ParserException;
}
