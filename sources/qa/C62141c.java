package qa;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46462a1;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import p569ra.C63907b;

/* compiled from: BufferedSinkJsonWriter.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\r\u0018\u0000 O2\u00020\u0001:\u0001PB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0001H\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0001H\u0016¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010$\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0001H\u0016¢\u0006\u0004\b(\u0010\u001fJ\u0017\u0010*\u001a\u00020\u00012\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00012\u0006\u0010&\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00012\u0006\u0010&\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00012\u0006\u0010&\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00002\u0006\u0010&\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b:\u0010%J\u000f\u0010;\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010?R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010BR\u001e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010ER\u0016\u0010H\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010J\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010>R\u0014\u0010L\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010KR\u0014\u0010N\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010K¨\u0006Q"}, m122960d2 = {"Lqa/c;", "Lqa/g;", "Lokio/BufferedSink;", "sink", "", ListElement.JSON_PROPERTY_INDENT, "<init>", "(Lokio/BufferedSink;Ljava/lang/String;)V", "", "empty", "openBracket", "h", "(ILjava/lang/String;)Lqa/g;", "nonempty", "closeBracket", "d", "(IILjava/lang/String;)Lqa/g;", "", Defaults.ABLY_VERSION_PARAM, "()V", "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "()I", "newTop", "m", "(I)V", "topOfStack", "r", "beginArray", "()Lqa/g;", "endArray", "beginObject", "endObject", "name", "r0", "(Ljava/lang/String;)Lqa/g;", "value", "D", "Y0", "", "f0", "(Z)Lqa/g;", "", "W", "(D)Lqa/g;", "T", "(I)Lqa/g;", "", "S", "(J)Lqa/g;", "Lqa/e;", "U", "(Lqa/e;)Lqa/g;", "Lma/a1;", "s", "(Lma/a1;)Lqa/c;", PhoneLaunchActivity.TAG, "close", "Lokio/BufferedSink;", "e", "Ljava/lang/String;", "I", "stackSize", "", "[I", "scopes", "", "[Ljava/lang/String;", "pathNames", "i", "pathIndices", "j", "deferredName", "()Ljava/lang/String;", "separator", "getPath", "path", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qa.c */
/* loaded from: classes12.dex */
public final class C62141c implements InterfaceC62145g {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    @NotNull
    public static final String[] f247106l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BufferedSink sink;

    /* renamed from: e, reason: from kotlin metadata */
    public final String indent;

    /* renamed from: f, reason: from kotlin metadata */
    public int stackSize;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public int[] scopes;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String[] pathNames;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public int[] pathIndices;

    /* renamed from: j, reason: from kotlin metadata */
    public String deferredName;

    /* compiled from: BufferedSinkJsonWriter.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u0006*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lqa/c$a;", "", "<init>", "()V", "Lokio/BufferedSink;", "sink", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokio/BufferedSink;Ljava/lang/String;)V", "", "b", "(B)Ljava/lang/String;", "HEX_ARRAY", "Ljava/lang/String;", "", "REPLACEMENT_CHARS", "[Ljava/lang/String;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final String m193597b(byte b14) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("0123456789abcdef".charAt(b14 >>> 4));
            sb4.append("0123456789abcdef".charAt(b14 & 15));
            return sb4.toString();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m193598c(@org.jetbrains.annotations.NotNull okio.BufferedSink r7, @org.jetbrains.annotations.NotNull java.lang.String r8) throws java.io.IOException {
            /*
                r6 = this;
                java.lang.String r6 = "sink"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
                java.lang.String r6 = "value"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
                java.lang.String[] r6 = qa.C62141c.m193574a()
                r0 = 34
                r7.writeByte(r0)
                int r1 = r8.length()
                r2 = 0
                r3 = r2
            L19:
                if (r2 >= r1) goto L42
                char r4 = r8.charAt(r2)
                r5 = 128(0x80, float:1.794E-43)
                if (r4 >= r5) goto L28
                r4 = r6[r4]
                if (r4 != 0) goto L35
                goto L3f
            L28:
                r5 = 8232(0x2028, float:1.1535E-41)
                if (r4 != r5) goto L2f
                java.lang.String r4 = "\\u2028"
                goto L35
            L2f:
                r5 = 8233(0x2029, float:1.1537E-41)
                if (r4 != r5) goto L3f
                java.lang.String r4 = "\\u2029"
            L35:
                if (r3 >= r2) goto L3a
                r7.writeUtf8(r8, r3, r2)
            L3a:
                r7.writeUtf8(r4)
                int r3 = r2 + 1
            L3f:
                int r2 = r2 + 1
                goto L19
            L42:
                if (r3 >= r1) goto L47
                r7.writeUtf8(r8, r3, r1)
            L47:
                r7.writeByte(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: qa.C62141c.Companion.m193598c(okio.BufferedSink, java.lang.String):void");
        }

        public Companion() {
        }
    }

    static {
        String[] strArr = new String[128];
        for (int i14 = 0; i14 < 32; i14++) {
            strArr[i14] = "\\u00" + INSTANCE.m193597b((byte) i14);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        f247106l = strArr;
    }

    @JvmOverloads
    public C62141c(@NotNull BufferedSink sink, String str) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        this.indent = str;
        this.scopes = new int[64];
        this.pathNames = new String[64];
        this.pathIndices = new int[64];
        m193591m(6);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: D */
    public InterfaceC62145g mo193576D(@NotNull String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        m193595v();
        m193583c();
        INSTANCE.m193598c(this.sink, value);
        int[] iArr = this.pathIndices;
        int i14 = this.stackSize - 1;
        iArr[i14] = iArr[i14] + 1;
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: S */
    public InterfaceC62145g mo193577S(long value) {
        return m193586f(String.valueOf(value));
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: T */
    public InterfaceC62145g mo193578T(int value) {
        return m193586f(String.valueOf(value));
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: U */
    public InterfaceC62145g mo193579U(@NotNull C62143e value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m193586f(value.getValue());
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: W */
    public InterfaceC62145g mo193580W(double value) {
        if (!Double.isNaN(value) && !Double.isInfinite(value)) {
            return m193586f(String.valueOf(value));
        }
        throw new IllegalArgumentException(("Numeric values must be finite, but was " + value).toString());
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: Y0 */
    public InterfaceC62145g mo193581Y0() {
        return m193586f("null");
    }

    /* renamed from: b */
    public final void m193582b() throws IOException {
        int iM193590l = m193590l();
        if (iM193590l == 5) {
            this.sink.writeByte(44);
        } else if (iM193590l != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m193588g();
        m193592r(4);
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g beginArray() throws IOException {
        m193595v();
        return m193589h(1, "[");
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g beginObject() throws IOException {
        m193595v();
        return m193589h(3, "{");
    }

    /* renamed from: c */
    public final void m193583c() throws IOException {
        int iM193590l = m193590l();
        if (iM193590l == 1) {
            m193592r(2);
            m193588g();
            return;
        }
        if (iM193590l == 2) {
            this.sink.writeByte(44);
            m193588g();
        } else if (iM193590l == 4) {
            this.sink.writeUtf8(m193585e());
            m193592r(5);
        } else if (iM193590l == 6) {
            m193592r(7);
        } else {
            if (iM193590l == 7) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
            throw new IllegalStateException("Nesting problem.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.sink.close();
        int i14 = this.stackSize;
        if (i14 > 1 || (i14 == 1 && this.scopes[i14 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.stackSize = 0;
    }

    /* renamed from: d */
    public final InterfaceC62145g m193584d(int empty, int nonempty, String closeBracket) throws IOException {
        int iM193590l = m193590l();
        if (iM193590l != nonempty && iM193590l != empty) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException(("Dangling name: " + this.deferredName).toString());
        }
        int i14 = this.stackSize;
        int i15 = i14 - 1;
        this.stackSize = i15;
        this.pathNames[i15] = null;
        int[] iArr = this.pathIndices;
        int i16 = i14 - 2;
        iArr[i16] = iArr[i16] + 1;
        if (iM193590l == nonempty) {
            m193588g();
        }
        this.sink.writeUtf8(closeBracket);
        return this;
    }

    /* renamed from: e */
    public final String m193585e() {
        String str = this.indent;
        return (str == null || str.length() == 0) ? ":" : ": ";
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g endArray() {
        return m193584d(1, 2, "]");
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public InterfaceC62145g endObject() {
        return m193584d(3, 5, "}");
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC62145g m193586f(@NotNull String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        m193595v();
        m193583c();
        this.sink.writeUtf8(value);
        int[] iArr = this.pathIndices;
        int i14 = this.stackSize - 1;
        iArr[i14] = iArr[i14] + 1;
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: f0 */
    public InterfaceC62145g mo193587f0(boolean value) {
        return m193586f(value ? InterfaceC20301b.a.f69438p : "false");
    }

    /* renamed from: g */
    public final void m193588g() throws IOException {
        if (this.indent == null) {
            return;
        }
        this.sink.writeByte(10);
        int i14 = this.stackSize;
        for (int i15 = 1; i15 < i14; i15++) {
            this.sink.writeUtf8(this.indent);
        }
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    public String getPath() {
        return CollectionsKt.m123302E0(C63907b.f254824a.m198775a(this.stackSize, this.scopes, this.pathNames, this.pathIndices), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }

    /* renamed from: h */
    public final InterfaceC62145g m193589h(int empty, String openBracket) throws IOException {
        m193583c();
        m193591m(empty);
        this.pathIndices[this.stackSize - 1] = 0;
        this.sink.writeUtf8(openBracket);
        return this;
    }

    /* renamed from: l */
    public final int m193590l() {
        int i14 = this.stackSize;
        if (i14 != 0) {
            return this.scopes[i14 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: m */
    public final void m193591m(int newTop) {
        int i14 = this.stackSize;
        int[] iArr = this.scopes;
        if (i14 == iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.scopes = iArrCopyOf;
            String[] strArr = this.pathNames;
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.pathNames = (String[]) objArrCopyOf;
            int[] iArr2 = this.pathIndices;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
            this.pathIndices = iArrCopyOf2;
        }
        int[] iArr3 = this.scopes;
        int i15 = this.stackSize;
        this.stackSize = i15 + 1;
        iArr3[i15] = newTop;
    }

    /* renamed from: r */
    public final void m193592r(int topOfStack) {
        this.scopes[this.stackSize - 1] = topOfStack;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: r0 */
    public InterfaceC62145g mo193593r0(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i14 = this.stackSize;
        if (i14 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.deferredName = name;
        this.pathNames[i14 - 1] = name;
        return this;
    }

    @Override // qa.InterfaceC62145g
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C62141c mo193575B(@NotNull InterfaceC46462a1 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mo193581Y0();
        return this;
    }

    /* renamed from: v */
    public final void m193595v() throws IOException {
        if (this.deferredName != null) {
            m193582b();
            Companion companion = INSTANCE;
            BufferedSink bufferedSink = this.sink;
            String str = this.deferredName;
            Intrinsics.m123812g(str);
            companion.m193598c(bufferedSink, str);
            this.deferredName = null;
        }
    }

    public /* synthetic */ C62141c(BufferedSink bufferedSink, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(bufferedSink, (i14 & 2) != 0 ? null : str);
    }
}
