package tw3;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommentLexers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltw3/p0;", "Ltw3/n0;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "j", "()B", "", "e", "()Z", "", "expected", "", "l", "(C)V", "F", "", "J", "()I", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.p0 */
/* loaded from: classes11.dex */
public final class C74350p0 extends C74346n0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74350p0(@NotNull String source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // tw3.JsonReader
    /* renamed from: F */
    public byte mo234120F() {
        String strMo234117C = mo234117C();
        int iMo234124J = mo234124J();
        if (iMo234124J >= strMo234117C.length() || iMo234124J == -1) {
            return (byte) 10;
        }
        this.currentPosition = iMo234124J;
        return C74321b.m234161a(strMo234117C.charAt(iMo234124J));
    }

    @Override // tw3.C74346n0, tw3.JsonReader
    /* renamed from: J */
    public int mo234124J() {
        int i14;
        int iK0 = this.currentPosition;
        if (iK0 == -1) {
            return iK0;
        }
        String strMo234117C = mo234117C();
        while (iK0 < strMo234117C.length()) {
            char cCharAt = strMo234117C.charAt(iK0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i14 = iK0 + 1) >= strMo234117C.length()) {
                    break;
                }
                char cCharAt2 = strMo234117C.charAt(i14);
                if (cCharAt2 == '*') {
                    int iL0 = StringsKt.m130335l0(strMo234117C, "*/", iK0 + 2, false, 4, null);
                    if (iL0 == -1) {
                        this.currentPosition = strMo234117C.length();
                        JsonReader.m234113x(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iK0 = iL0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iK0 = StringsKt.m130333k0(strMo234117C, '\n', iK0 + 2, false, 4, null);
                    if (iK0 == -1) {
                        iK0 = strMo234117C.length();
                    }
                }
            }
            iK0++;
        }
        this.currentPosition = iK0;
        return iK0;
    }

    @Override // tw3.C74346n0, tw3.JsonReader
    /* renamed from: e */
    public boolean mo234135e() {
        int iMo234124J = mo234124J();
        if (iMo234124J >= mo234117C().length() || iMo234124J == -1) {
            return false;
        }
        return m234118D(mo234117C().charAt(iMo234124J));
    }

    @Override // tw3.C74346n0, tw3.JsonReader
    /* renamed from: j */
    public byte mo234140j() {
        String strMo234117C = mo234117C();
        int iMo234124J = mo234124J();
        if (iMo234124J >= strMo234117C.length() || iMo234124J == -1) {
            return (byte) 10;
        }
        this.currentPosition = iMo234124J + 1;
        return C74321b.m234161a(strMo234117C.charAt(iMo234124J));
    }

    @Override // tw3.C74346n0, tw3.JsonReader
    /* renamed from: l */
    public void mo234142l(char expected) {
        String strMo234117C = mo234117C();
        int iMo234124J = mo234124J();
        if (iMo234124J >= strMo234117C.length() || iMo234124J == -1) {
            this.currentPosition = -1;
            m234129P(expected);
        }
        char cCharAt = strMo234117C.charAt(iMo234124J);
        this.currentPosition = iMo234124J + 1;
        if (cCharAt == expected) {
            return;
        }
        m234129P(expected);
    }
}
