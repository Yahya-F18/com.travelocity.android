package tw3;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringJsonLexer.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Ltw3/n0;", "Ltw3/a;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "position", "H", "(I)I", "", "j", "()B", "", "e", "()Z", "J", "()I", "", "expected", "", "l", "(C)V", "i", "()Ljava/lang/String;", "keyToMatch", "isLenient", "E", "(Ljava/lang/String;Z)Ljava/lang/String;", "Ljava/lang/String;", "R", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.n0 */
/* loaded from: classes11.dex */
public class C74346n0 extends JsonReader {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String source;

    public C74346n0(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    @Override // tw3.JsonReader
    /* renamed from: E */
    public String mo234119E(@NotNull String keyToMatch, boolean isLenient) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        int i14 = this.currentPosition;
        try {
            if (mo234140j() == 6 && Intrinsics.m123810e(m234121G(isLenient), keyToMatch)) {
                m234149t();
                if (mo234140j() == 5) {
                    return m234121G(isLenient);
                }
            }
            return null;
        } finally {
            this.currentPosition = i14;
            m234149t();
        }
    }

    @Override // tw3.JsonReader
    /* renamed from: H */
    public int mo234122H(int position) {
        if (position < mo234117C().length()) {
            return position;
        }
        return -1;
    }

    @Override // tw3.JsonReader
    /* renamed from: J */
    public int mo234124J() {
        char cCharAt;
        int i14 = this.currentPosition;
        if (i14 == -1) {
            return i14;
        }
        String strMo234117C = mo234117C();
        while (i14 < strMo234117C.length() && ((cCharAt = strMo234117C.charAt(i14)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i14++;
        }
        this.currentPosition = i14;
        return i14;
    }

    @Override // tw3.JsonReader
    @NotNull
    /* renamed from: R, reason: from getter and merged with bridge method [inline-methods] */
    public String mo234117C() {
        return this.source;
    }

    @Override // tw3.JsonReader
    /* renamed from: e */
    public boolean mo234135e() {
        int i14 = this.currentPosition;
        if (i14 == -1) {
            return false;
        }
        String strMo234117C = mo234117C();
        while (i14 < strMo234117C.length()) {
            char cCharAt = strMo234117C.charAt(i14);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i14;
                return m234118D(cCharAt);
            }
            i14++;
        }
        this.currentPosition = i14;
        return false;
    }

    @Override // tw3.JsonReader
    @NotNull
    /* renamed from: i */
    public String mo234139i() {
        mo234142l('\"');
        int i14 = this.currentPosition;
        int iK0 = StringsKt.m130333k0(mo234117C(), '\"', i14, false, 4, null);
        if (iK0 == -1) {
            m234146q();
            m234153y((byte) 1, false);
            throw new KotlinNothingValueException();
        }
        for (int i15 = i14; i15 < iK0; i15++) {
            if (mo234117C().charAt(i15) == '\\') {
                return m234145p(mo234117C(), this.currentPosition, i15);
            }
        }
        this.currentPosition = iK0 + 1;
        String strSubstring = mo234117C().substring(i14, iK0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // tw3.JsonReader
    /* renamed from: j */
    public byte mo234140j() {
        String strMo234117C = mo234117C();
        int i14 = this.currentPosition;
        while (i14 != -1 && i14 < strMo234117C.length()) {
            int i15 = i14 + 1;
            char cCharAt = strMo234117C.charAt(i14);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i15;
                return C74321b.m234161a(cCharAt);
            }
            i14 = i15;
        }
        this.currentPosition = strMo234117C.length();
        return (byte) 10;
    }

    @Override // tw3.JsonReader
    /* renamed from: l */
    public void mo234142l(char expected) {
        if (this.currentPosition == -1) {
            m234129P(expected);
        }
        String strMo234117C = mo234117C();
        int i14 = this.currentPosition;
        while (i14 < strMo234117C.length()) {
            int i15 = i14 + 1;
            char cCharAt = strMo234117C.charAt(i14);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i15;
                if (cCharAt == expected) {
                    return;
                } else {
                    m234129P(expected);
                }
            }
            i14 = i15;
        }
        this.currentPosition = -1;
        m234129P(expected);
    }
}
