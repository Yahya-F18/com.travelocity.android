package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractJsonLexer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\b\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Ltw3/i;", "", "<init>", "()V", "", PhoneLaunchActivity.TAG, "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "esc", "b", "(IC)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(CC)V", "", "cl", "d", "(IB)V", "(CB)V", "", "[C", "ESCAPE_2_CHAR", "", "[B", "CHAR_TO_TOKEN", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.i */
/* loaded from: classes11.dex */
public final class C74335i {

    /* renamed from: a */
    @NotNull
    public static final C74335i f300313a;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final char[] ESCAPE_2_CHAR;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final byte[] CHAR_TO_TOKEN;

    static {
        C74335i c74335i = new C74335i();
        f300313a = c74335i;
        ESCAPE_2_CHAR = new char[117];
        CHAR_TO_TOKEN = new byte[WebSocketProtocol.PAYLOAD_SHORT];
        c74335i.m234229f();
        c74335i.m234228e();
    }

    /* renamed from: a */
    public final void m234224a(char c14, char esc) {
        m234225b(c14, esc);
    }

    /* renamed from: b */
    public final void m234225b(int c14, char esc) {
        if (esc != 'u') {
            ESCAPE_2_CHAR[esc] = (char) c14;
        }
    }

    /* renamed from: c */
    public final void m234226c(char c14, byte cl4) {
        m234227d(c14, cl4);
    }

    /* renamed from: d */
    public final void m234227d(int c14, byte cl4) {
        CHAR_TO_TOKEN[c14] = cl4;
    }

    /* renamed from: e */
    public final void m234228e() {
        for (int i14 = 0; i14 < 33; i14++) {
            m234227d(i14, Byte.MAX_VALUE);
        }
        m234227d(9, (byte) 3);
        m234227d(10, (byte) 3);
        m234227d(13, (byte) 3);
        m234227d(32, (byte) 3);
        m234226c(',', (byte) 4);
        m234226c(':', (byte) 5);
        m234226c('{', (byte) 6);
        m234226c('}', (byte) 7);
        m234226c('[', (byte) 8);
        m234226c(']', (byte) 9);
        m234226c('\"', (byte) 1);
        m234226c('\\', (byte) 2);
    }

    /* renamed from: f */
    public final void m234229f() {
        for (int i14 = 0; i14 < 32; i14++) {
            m234225b(i14, 'u');
        }
        m234225b(8, 'b');
        m234225b(9, 't');
        m234225b(10, 'n');
        m234225b(12, 'f');
        m234225b(13, 'r');
        m234224a('/', '/');
        m234224a('\"', '\"');
        m234224a('\\', '\\');
    }
}
