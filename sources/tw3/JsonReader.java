package tw3;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractJsonLexer.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u000b\n\u0002\u0010\u0001\n\u0002\b&\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u000fH&¢\u0006\u0004\b%\u0010\u0011J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u0011J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020*H\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001f¢\u0006\u0004\b-\u0010\u0003J\u0015\u0010/\u001a\u00020&2\u0006\u0010.\u001a\u00020&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020*H&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020*H\u0004¢\u0006\u0004\b3\u00102J!\u00107\u001a\u0002062\u0006\u00104\u001a\u00020&2\b\b\u0002\u00105\u001a\u00020\u000fH\u0000¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020&H\u0016¢\u0006\u0004\b9\u0010(J\u0017\u0010;\u001a\u00020\u000f2\b\b\u0002\u0010:\u001a\u00020\u000f¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0004H&¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u0004\u0018\u00010\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u000fH&¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u0004\u0018\u00010\n2\u0006\u0010@\u001a\u00020\u000f¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u001f¢\u0006\u0004\bE\u0010\u0003J\u001f\u0010G\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\fJ\u000f\u0010H\u001a\u00020\nH&¢\u0006\u0004\bH\u0010\u000eJ\r\u0010I\u001a\u00020\n¢\u0006\u0004\bI\u0010\u000eJ'\u0010J\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0005¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\n¢\u0006\u0004\bL\u0010\u000eJ\r\u0010M\u001a\u00020\n¢\u0006\u0004\bM\u0010\u000eJ\u001f\u0010P\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u0004H\u0014¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\u001f2\u0006\u0010R\u001a\u00020\u000f¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010\u000eJ\u0015\u0010W\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020\n¢\u0006\u0004\bW\u0010XJ)\u0010[\u001a\u0002062\u0006\u0010Y\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010Z\u001a\u00020\n¢\u0006\u0004\b[\u0010\\J\r\u0010^\u001a\u00020]¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\u000f¢\u0006\u0004\b`\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0014\u0010c\u001a\u00020a8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010dR&\u0010m\u001a\u00060fj\u0002`g8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010\u0016\u001a\u00020\u00158$X¤\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006p"}, m122960d2 = {"Ltw3/a;", "", "<init>", "()V", "", "lastPosition", "current", "b", "(II)I", "currentPosition", "", "s", "(II)Ljava/lang/String;", "L", "()Ljava/lang/String;", "", "Q", "()Z", "startPosition", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", "", "source", "startPos", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/CharSequence;I)I", "B", "start", PhoneLaunchActivity.TAG, "(I)Z", "literalSuffix", "", "h", "(Ljava/lang/String;I)V", "u", "position", "H", "e", "", "j", "()B", "M", "", "D", "(C)Z", Defaults.ABLY_VERSION_PARAM, "expected", "k", "(B)B", "l", "(C)V", "P", "expectedToken", "wasConsumed", "", "y", "(BZ)Ljava/lang/Void;", "F", "doConsume", "N", "(Z)Z", "J", "()I", "keyToMatch", "isLenient", "E", "(Ljava/lang/String;Z)Ljava/lang/String;", "G", "(Z)Ljava/lang/String;", "t", "endPos", "K", "i", "o", "p", "(Ljava/lang/CharSequence;II)Ljava/lang/String;", "r", "q", "fromIndex", "toIndex", "d", "(II)V", "allowLenientStrings", "I", "(Z)V", "toString", Element.JSON_PROPERTY_KEY, "A", "(Ljava/lang/String;)V", GrowthMobileProviderImpl.MESSAGE, "hint", "w", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/Void;", "", "m", "()J", "g", "Ltw3/w;", "Ltw3/w;", "path", "Ljava/lang/String;", "peekedString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "getEscapedString", "()Ljava/lang/StringBuilder;", "setEscapedString", "(Ljava/lang/StringBuilder;)V", "escapedString", "C", "()Ljava/lang/CharSequence;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.a, reason: from toString */
/* loaded from: classes11.dex */
public abstract class JsonReader {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @JvmField
    public int currentPosition;

    /* renamed from: c, reason: from kotlin metadata */
    public String peekedString;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C74363w path = new C74363w();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public StringBuilder escapedString = new StringBuilder();

    /* renamed from: O */
    public static /* synthetic */ boolean m234111O(JsonReader jsonReader, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return jsonReader.m234128N(z14);
    }

    /* renamed from: n */
    public static final double m234112n(long j14, boolean z14) {
        if (!z14) {
            return Math.pow(10.0d, -j14);
        }
        if (z14) {
            return Math.pow(10.0d, j14);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: x */
    public static /* synthetic */ Void m234113x(JsonReader jsonReader, String str, int i14, String str2, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i15 & 2) != 0) {
            i14 = jsonReader.currentPosition;
        }
        if ((i15 & 4) != 0) {
            str2 = "";
        }
        return jsonReader.m234152w(str, i14, str2);
    }

    /* renamed from: z */
    public static /* synthetic */ Void m234114z(JsonReader jsonReader, byte b14, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return jsonReader.m234153y(b14, z14);
    }

    /* renamed from: A */
    public final void m234115A(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m234152w("Encountered an unknown key '" + key + '\'', StringsKt.m130349s0(m234125K(0, this.currentPosition), key, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    /* renamed from: B */
    public final int m234116B(CharSequence source, int currentPosition) {
        char cCharAt = source.charAt(currentPosition);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m234113x(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: C */
    public abstract CharSequence mo234117C();

    /* renamed from: D */
    public final boolean m234118D(char c14) {
        return (c14 == ',' || c14 == ':' || c14 == ']' || c14 == '}') ? false : true;
    }

    /* renamed from: E */
    public abstract String mo234119E(@NotNull String keyToMatch, boolean isLenient);

    /* renamed from: F */
    public byte mo234120F() {
        CharSequence charSequenceMo234117C = mo234117C();
        int i14 = this.currentPosition;
        while (true) {
            int iMo234122H = mo234122H(i14);
            if (iMo234122H == -1) {
                this.currentPosition = iMo234122H;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo234117C.charAt(iMo234122H);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.currentPosition = iMo234122H;
                return C74321b.m234161a(cCharAt);
            }
            i14 = iMo234122H + 1;
        }
    }

    /* renamed from: G */
    public final String m234121G(boolean isLenient) {
        String strM234144o;
        byte bMo234120F = mo234120F();
        if (isLenient) {
            if (bMo234120F != 1 && bMo234120F != 0) {
                return null;
            }
            strM234144o = m234146q();
        } else {
            if (bMo234120F != 1) {
                return null;
            }
            strM234144o = m234144o();
        }
        this.peekedString = strM234144o;
        return strM234144o;
    }

    /* renamed from: H */
    public abstract int mo234122H(int position);

    /* renamed from: I */
    public final void m234123I(boolean allowLenientStrings) {
        JsonReader jsonReader;
        ArrayList arrayList = new ArrayList();
        byte bMo234120F = mo234120F();
        if (bMo234120F != 8 && bMo234120F != 6) {
            m234146q();
            return;
        }
        while (true) {
            byte bMo234120F2 = this.mo234120F();
            if (bMo234120F2 != 1) {
                if (bMo234120F2 == 8 || bMo234120F2 == 6) {
                    jsonReader = this;
                    arrayList.add(Byte.valueOf(bMo234120F2));
                } else {
                    if (bMo234120F2 == 9) {
                        if (((Number) CollectionsKt.m123304G0(arrayList)).byteValue() != 8) {
                            throw C74357t.m234294f(this.currentPosition, "found ] instead of } at path: " + this.path, this.mo234117C());
                        }
                        C41068k.m123554O(arrayList);
                    } else if (bMo234120F2 == 7) {
                        if (((Number) CollectionsKt.m123304G0(arrayList)).byteValue() != 6) {
                            throw C74357t.m234294f(this.currentPosition, "found } instead of ] at path: " + this.path, this.mo234117C());
                        }
                        C41068k.m123554O(arrayList);
                    } else if (bMo234120F2 == 10) {
                        m234113x(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    jsonReader = this;
                }
                jsonReader.mo234140j();
                if (arrayList.size() == 0) {
                    return;
                } else {
                    this = jsonReader;
                }
            } else if (allowLenientStrings) {
                this.m234146q();
            } else {
                this.mo234139i();
            }
        }
    }

    /* renamed from: J */
    public abstract int mo234124J();

    @NotNull
    /* renamed from: K */
    public String m234125K(int startPos, int endPos) {
        return mo234117C().subSequence(startPos, endPos).toString();
    }

    /* renamed from: L */
    public final String m234126L() {
        String str = this.peekedString;
        Intrinsics.m123812g(str);
        this.peekedString = null;
        return str;
    }

    /* renamed from: M */
    public final boolean m234127M() {
        int iMo234124J = mo234124J();
        CharSequence charSequenceMo234117C = mo234117C();
        if (iMo234124J >= charSequenceMo234117C.length() || iMo234124J == -1 || charSequenceMo234117C.charAt(iMo234124J) != ',') {
            return false;
        }
        this.currentPosition++;
        return true;
    }

    /* renamed from: N */
    public final boolean m234128N(boolean doConsume) {
        int iMo234122H = mo234122H(mo234124J());
        int length = mo234117C().length() - iMo234122H;
        if (length < 4 || iMo234122H == -1) {
            return false;
        }
        for (int i14 = 0; i14 < 4; i14++) {
            if ("null".charAt(i14) != mo234117C().charAt(iMo234122H + i14)) {
                return false;
            }
        }
        if (length > 4 && C74321b.m234161a(mo234117C().charAt(iMo234122H + 4)) == 0) {
            return false;
        }
        if (!doConsume) {
            return true;
        }
        this.currentPosition = iMo234122H + 4;
        return true;
    }

    /* renamed from: P */
    public final void m234129P(char expected) {
        int i14 = this.currentPosition;
        if (i14 > 0 && expected == '\"') {
            try {
                this.currentPosition = i14 - 1;
                String strM234146q = m234146q();
                this.currentPosition = i14;
                if (Intrinsics.m123810e(strM234146q, "null")) {
                    m234152w("Expected string literal but 'null' literal was found", this.currentPosition - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th4) {
                this.currentPosition = i14;
                throw th4;
            }
        }
        m234114z(this, C74321b.m234161a(expected), false, 2, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: Q */
    public final boolean m234130Q() {
        return mo234117C().charAt(this.currentPosition - 1) != '\"';
    }

    /* renamed from: a */
    public final int m234131a(int startPosition) {
        int iMo234122H = mo234122H(startPosition);
        if (iMo234122H == -1) {
            m234113x(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i14 = iMo234122H + 1;
        char cCharAt = mo234117C().charAt(iMo234122H);
        if (cCharAt == 'u') {
            return m234133c(mo234117C(), i14);
        }
        char cM234162b = C74321b.m234162b(cCharAt);
        if (cM234162b != 0) {
            this.escapedString.append(cM234162b);
            return i14;
        }
        m234113x(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public final int m234132b(int lastPosition, int current) {
        m234134d(lastPosition, current);
        return m234131a(current + 1);
    }

    /* renamed from: c */
    public final int m234133c(CharSequence source, int startPos) {
        int i14 = startPos + 4;
        if (i14 < source.length()) {
            this.escapedString.append((char) ((m234116B(source, startPos) << 12) + (m234116B(source, startPos + 1) << 8) + (m234116B(source, startPos + 2) << 4) + m234116B(source, startPos + 3)));
            return i14;
        }
        this.currentPosition = startPos;
        m234150u();
        if (this.currentPosition + 4 < source.length()) {
            return m234133c(source, this.currentPosition);
        }
        m234113x(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: d */
    public void m234134d(int fromIndex, int toIndex) {
        this.escapedString.append(mo234117C(), fromIndex, toIndex);
    }

    /* renamed from: e */
    public abstract boolean mo234135e();

    /* renamed from: f */
    public final boolean m234136f(int start) {
        int iMo234122H = mo234122H(start);
        if (iMo234122H >= mo234117C().length() || iMo234122H == -1) {
            m234113x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i14 = iMo234122H + 1;
        int iCharAt = mo234117C().charAt(iMo234122H) | ' ';
        if (iCharAt == 102) {
            m234138h("alse", i14);
            return false;
        }
        if (iCharAt == 116) {
            m234138h("rue", i14);
            return true;
        }
        m234113x(this, "Expected valid boolean literal prefix, but had '" + m234146q() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: g */
    public final boolean m234137g() {
        boolean z14;
        int iMo234124J = mo234124J();
        if (iMo234124J == mo234117C().length()) {
            m234113x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (mo234117C().charAt(iMo234124J) == '\"') {
            iMo234124J++;
            z14 = true;
        } else {
            z14 = false;
        }
        boolean zM234136f = m234136f(iMo234124J);
        if (!z14) {
            return zM234136f;
        }
        if (this.currentPosition == mo234117C().length()) {
            m234113x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (mo234117C().charAt(this.currentPosition) == '\"') {
            this.currentPosition++;
            return zM234136f;
        }
        m234113x(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: h */
    public final void m234138h(String literalSuffix, int current) {
        if (mo234117C().length() - current < literalSuffix.length()) {
            m234113x(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int length = literalSuffix.length();
        for (int i14 = 0; i14 < length; i14++) {
            if (literalSuffix.charAt(i14) != (mo234117C().charAt(current + i14) | ' ')) {
                m234113x(this, "Expected valid boolean literal prefix, but had '" + m234146q() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.currentPosition = current + literalSuffix.length();
    }

    @NotNull
    /* renamed from: i */
    public abstract String mo234139i();

    /* renamed from: j */
    public abstract byte mo234140j();

    /* renamed from: k */
    public final byte m234141k(byte expected) {
        byte bMo234140j = mo234140j();
        if (bMo234140j == expected) {
            return bMo234140j;
        }
        m234114z(this, expected, false, 2, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: l */
    public abstract void mo234142l(char expected);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f1, code lost:
    
        m234113x(r18, "Expected numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0201, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011a, code lost:
    
        m234113x(r18, "Unexpected symbol '" + r15 + "' in numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013e, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013f, code lost:
    
        if (r2 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0141, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0143, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0144, code lost:
    
        if (r1 == r2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0146, code lost:
    
        if (r9 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014a, code lost:
    
        if (r1 == (r2 - 1)) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
    
        if (r0 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014e, code lost:
    
        if (r4 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0158, code lost:
    
        if (mo234117C().charAt(r2) != '\"') goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015a, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015f, code lost:
    
        m234113x(r18, "Expected closing quotation mark", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016f, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0170, code lost:
    
        m234113x(r18, "EOF", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0180, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0181, code lost:
    
        r18.currentPosition = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0183, code lost:
    
        if (r8 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0185, code lost:
    
        r1 = r10 * m234112n(r12, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018f, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0195, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x019d, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019f, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a1, code lost:
    
        m234113x(r18, "Can't convert " + r1 + " to Long", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c3, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c4, code lost:
    
        m234113x(r18, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d4, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d5, code lost:
    
        if (r9 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d7, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01dc, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01df, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e0, code lost:
    
        m234113x(r18, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f0, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m234143m() {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.JsonReader.m234143m():long");
    }

    @NotNull
    /* renamed from: o */
    public final String m234144o() {
        return this.peekedString != null ? m234126L() : mo234139i();
    }

    @NotNull
    /* renamed from: p */
    public final String m234145p(@NotNull CharSequence source, int startPosition, int current) {
        JsonReader jsonReader;
        Intrinsics.checkNotNullParameter(source, "source");
        char cCharAt = source.charAt(current);
        boolean z14 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iMo234122H = this.mo234122H(this.m234132b(startPosition, current));
                if (iMo234122H == -1) {
                    m234113x(this, "Unexpected EOF", iMo234122H, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                jsonReader = this;
                z14 = true;
                startPosition = iMo234122H;
                current = startPosition;
            } else {
                jsonReader = this;
                current++;
                if (current >= source.length()) {
                    jsonReader.m234134d(startPosition, current);
                    int iMo234122H2 = jsonReader.mo234122H(current);
                    if (iMo234122H2 == -1) {
                        m234113x(jsonReader, "Unexpected EOF", iMo234122H2, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    startPosition = iMo234122H2;
                    current = startPosition;
                    z14 = true;
                } else {
                    continue;
                }
            }
            JsonReader jsonReader2 = jsonReader;
            cCharAt = source.charAt(current);
            this = jsonReader2;
        }
        JsonReader jsonReader3 = this;
        String strM234125K = !z14 ? jsonReader3.m234125K(startPosition, current) : jsonReader3.m234148s(startPosition, current);
        jsonReader3.currentPosition = current + 1;
        return strM234125K;
    }

    @NotNull
    /* renamed from: q */
    public final String m234146q() {
        if (this.peekedString != null) {
            return m234126L();
        }
        int iMo234124J = mo234124J();
        if (iMo234124J >= mo234117C().length() || iMo234124J == -1) {
            m234113x(this, "EOF", iMo234124J, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bM234161a = C74321b.m234161a(mo234117C().charAt(iMo234124J));
        if (bM234161a == 1) {
            return m234144o();
        }
        if (bM234161a != 0) {
            m234113x(this, "Expected beginning of the string, but got " + mo234117C().charAt(iMo234124J), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z14 = false;
        while (C74321b.m234161a(mo234117C().charAt(iMo234124J)) == 0) {
            iMo234124J++;
            if (iMo234124J >= mo234117C().length()) {
                m234134d(this.currentPosition, iMo234124J);
                int iMo234122H = mo234122H(iMo234124J);
                if (iMo234122H == -1) {
                    this.currentPosition = iMo234124J;
                    return m234148s(0, 0);
                }
                iMo234124J = iMo234122H;
                z14 = true;
            }
        }
        String strM234125K = !z14 ? m234125K(this.currentPosition, iMo234124J) : m234148s(this.currentPosition, iMo234124J);
        this.currentPosition = iMo234124J;
        return strM234125K;
    }

    @NotNull
    /* renamed from: r */
    public final String m234147r() {
        String strM234146q = m234146q();
        if (!Intrinsics.m123810e(strM234146q, "null") || !m234130Q()) {
            return strM234146q;
        }
        m234113x(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: s */
    public final String m234148s(int lastPosition, int currentPosition) {
        m234134d(lastPosition, currentPosition);
        String string = this.escapedString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.escapedString.setLength(0);
        return string;
    }

    /* renamed from: t */
    public final void m234149t() {
        this.peekedString = null;
    }

    @NotNull
    public String toString() {
        return "JsonReader(source='" + ((Object) mo234117C()) + "', currentPosition=" + this.currentPosition + ')';
    }

    /* renamed from: v */
    public final void m234151v() {
        if (mo234140j() == 10) {
            return;
        }
        m234113x(this, "Expected EOF after parsing, but had " + mo234117C().charAt(this.currentPosition - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: w */
    public final Void m234152w(@NotNull String message, int position, @NotNull String hint) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (hint.length() == 0) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw C74357t.m234294f(position, message + " at path: " + this.path.m234324a() + str, mo234117C());
    }

    @NotNull
    /* renamed from: y */
    public final Void m234153y(byte expectedToken, boolean wasConsumed) {
        String strM234163c = C74321b.m234163c(expectedToken);
        int i14 = wasConsumed ? this.currentPosition - 1 : this.currentPosition;
        m234113x(this, "Expected " + strM234163c + ", but had '" + ((this.currentPosition == mo234117C().length() || i14 < 0) ? "EOF" : String.valueOf(mo234117C().charAt(i14))) + "' instead", i14, null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: u */
    public void m234150u() {
    }
}
