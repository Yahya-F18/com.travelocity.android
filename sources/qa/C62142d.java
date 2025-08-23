package qa;

import com.apollographql.apollo.exception.JsonDataException;
import com.apollographql.apollo.exception.JsonEncodingException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.transport.Defaults;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.msgpack.core.MessagePack;
import p569ra.C63907b;
import qa.InterfaceC62144f;

/* compiled from: BufferedSourceJsonReader.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\t\u0018\u0000 e2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0001H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0001H\u0016¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0001H\u0016¢\u0006\u0004\b+\u0010)J\u000f\u0010,\u001a\u00020\u0001H\u0016¢\u0006\u0004\b,\u0010)J\u000f\u0010-\u001a\u00020\rH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010\u0015J\u0011\u00103\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b3\u0010\u0015J\u000f\u00104\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u0010.J\u0011\u00105\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\bJ\u000f\u0010A\u001a\u00020\u0016H\u0016¢\u0006\u0004\bA\u0010\u001aJ\u000f\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010\u001aJ\u001d\u0010E\u001a\u00020\u00062\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110CH\u0016¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020G0CH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0016H\u0016¢\u0006\u0004\bJ\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010KR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010MR\u0016\u0010P\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010OR\u0016\u0010R\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010QR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010OR\u0018\u0010V\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010OR\u001e\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010^R\u0016\u0010`\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010YR\u0016\u0010b\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010YR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010O¨\u0006f"}, m122960d2 = {"Lqa/d;", "Lqa/f;", "Lokio/BufferedSource;", "source", "<init>", "(Lokio/BufferedSource;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "g", "h", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "(C)Z", "Lokio/ByteString;", "runTerminator", "", "e", "(Lokio/ByteString;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "", "r", "(Lokio/ByteString;)V", "s", "()V", "newTop", "l", "(I)V", "throwOnEof", "d", "(Z)I", "b", "m", "()C", GrowthMobileProviderImpl.MESSAGE, "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;)Ljava/lang/Void;", "beginArray", "()Lqa/f;", "endArray", "beginObject", "endObject", "hasNext", "()Z", "Lqa/f$a;", CarouselElement.JSON_PROPERTY_PEEK, "()Lqa/f$a;", "nextName", "nextString", "nextBoolean", "nextNull", "()Ljava/lang/Void;", "", "nextDouble", "()D", "", "nextLong", "()J", "Lqa/e;", "nextNumber", "()Lqa/e;", "nextInt", "close", "skipValue", "", "names", "selectName", "(Ljava/util/List;)I", "", "getPath", "()Ljava/util/List;", "rewind", "Lokio/BufferedSource;", "Lokio/Buffer;", "Lokio/Buffer;", "buffer", "I", "peeked", "J", "peekedLong", "peekedNumberLength", "i", "Ljava/lang/String;", "peekedString", "", "j", "[I", "stack", "k", "stackSize", "", "[Ljava/lang/String;", "pathNames", "pathIndices", "n", "indexStack", "o", "indexStackSize", "p", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qa.d */
/* loaded from: classes12.dex */
public final class C62142d implements InterfaceC62144f {

    /* renamed from: q */
    @NotNull
    public static final ByteString f247115q;

    /* renamed from: r */
    @NotNull
    public static final ByteString f247116r;

    /* renamed from: s */
    @NotNull
    public static final ByteString f247117s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BufferedSource source;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Buffer buffer;

    /* renamed from: f, reason: from kotlin metadata */
    public int peeked;

    /* renamed from: g, reason: from kotlin metadata */
    public long peekedLong;

    /* renamed from: h, reason: from kotlin metadata */
    public int peekedNumberLength;

    /* renamed from: i, reason: from kotlin metadata */
    public String peekedString;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public int[] stack;

    /* renamed from: k, reason: from kotlin metadata */
    public int stackSize;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String[] pathNames;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public int[] pathIndices;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public int[] indexStack;

    /* renamed from: o, reason: from kotlin metadata */
    public int indexStackSize;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f247115q = companion.encodeUtf8("'\\");
        f247116r = companion.encodeUtf8("\"\\");
        f247117s = companion.encodeUtf8("{}[]:, \n\t\r/\\;#=");
    }

    public C62142d(@NotNull BufferedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.buffer = source.getBuffer();
        int[] iArr = new int[64];
        iArr[0] = 6;
        this.stack = iArr;
        this.stackSize = 1;
        this.pathNames = new String[64];
        this.pathIndices = new int[64];
        int[] iArr2 = new int[64];
        iArr2[0] = 0;
        this.indexStack = iArr2;
        this.indexStackSize = 1;
    }

    /* renamed from: a */
    public final int m193599a() throws EOFException {
        int[] iArr = this.stack;
        int i14 = this.stackSize;
        int i15 = iArr[i14 - 1];
        switch (i15) {
            case 1:
                iArr[i14 - 1] = 2;
                break;
            case 2:
                int iM193602d = m193602d(true);
                this.buffer.readByte();
                char c14 = (char) iM193602d;
                if (c14 != ',') {
                    if (c14 == ']') {
                        this.peeked = 4;
                        return 4;
                    }
                    m193611v("Unterminated array");
                    throw new KotlinNothingValueException();
                }
                break;
            case 3:
            case 5:
                iArr[i14 - 1] = 4;
                if (i15 == 5) {
                    int iM193602d2 = m193602d(true);
                    this.buffer.readByte();
                    char c15 = (char) iM193602d2;
                    if (c15 != ',') {
                        if (c15 == '}') {
                            this.peeked = 2;
                            return 2;
                        }
                        m193611v("Unterminated object");
                        throw new KotlinNothingValueException();
                    }
                }
                char cM193602d = (char) m193602d(true);
                if (cM193602d == '\"') {
                    this.buffer.readByte();
                    this.peeked = 13;
                    return 13;
                }
                if (cM193602d != '}') {
                    m193611v("Unexpected character: " + cM193602d);
                    throw new KotlinNothingValueException();
                }
                if (i15 == 5) {
                    m193611v("Expected name");
                    throw new KotlinNothingValueException();
                }
                this.buffer.readByte();
                this.peeked = 2;
                return 2;
            case 4:
                iArr[i14 - 1] = 5;
                int iM193602d3 = m193602d(true);
                this.buffer.readByte();
                if (((char) iM193602d3) != ':') {
                    m193611v("Expected ':'");
                    throw new KotlinNothingValueException();
                }
                break;
            case 6:
                iArr[i14 - 1] = 7;
                break;
            case 7:
                if (m193602d(false) == -1) {
                    this.peeked = 17;
                    return 17;
                }
                m193611v("Malformed JSON");
                throw new KotlinNothingValueException();
            default:
                if (i15 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                break;
        }
        char cM193602d2 = (char) m193602d(true);
        if (cM193602d2 == '\"') {
            this.buffer.readByte();
            this.peeked = 9;
            return 9;
        }
        if (cM193602d2 == '\'' || cM193602d2 == ',' || cM193602d2 == ';') {
            m193611v("Unexpected value");
            throw new KotlinNothingValueException();
        }
        if (cM193602d2 == '[') {
            this.buffer.readByte();
            this.peeked = 3;
            return 3;
        }
        if (cM193602d2 == ']') {
            if (i15 != 1) {
                m193611v("Unexpected value");
                throw new KotlinNothingValueException();
            }
            this.buffer.readByte();
            this.peeked = 4;
            return 4;
        }
        if (cM193602d2 == '{') {
            this.buffer.readByte();
            this.peeked = 1;
            return 1;
        }
        int iM193605g = m193605g();
        if (iM193605g != 0) {
            return iM193605g;
        }
        int iM193606h = m193606h();
        if (iM193606h != 0) {
            return iM193606h;
        }
        if (m193601c((char) this.buffer.getByte(0L))) {
            m193611v("Malformed JSON");
            throw new KotlinNothingValueException();
        }
        m193611v("Expected value");
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public final String m193600b() {
        return CollectionsKt.m123302E0(getPath(), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f beginArray() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if ((numValueOf != null ? numValueOf.intValue() : m193599a()) == 3) {
            m193607l(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
            return this;
        }
        throw new JsonDataException("Expected BEGIN_ARRAY but was " + getPeekedToken() + " at path " + m193600b());
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f beginObject() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if ((numValueOf != null ? numValueOf.intValue() : m193599a()) == 1) {
            m193607l(3);
            this.peeked = 0;
            int i14 = this.indexStackSize;
            this.indexStackSize = i14 + 1;
            this.indexStack[i14] = 0;
            return this;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + getPeekedToken() + " at path " + m193600b());
    }

    /* renamed from: c */
    public final boolean m193601c(char c14) {
        if (c14 == '\t' || c14 == '\n' || c14 == '\r' || c14 == ' ') {
            return false;
        }
        if (c14 != '#') {
            if (c14 == ',') {
                return false;
            }
            if (c14 != '/' && c14 != '=') {
                if (c14 == '{' || c14 == '}' || c14 == ':') {
                    return false;
                }
                if (c14 != ';') {
                    switch (c14) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m193611v("Unexpected character: " + c14);
        throw new KotlinNothingValueException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.buffer.clear();
        this.source.close();
    }

    /* renamed from: d */
    public final int m193602d(boolean throwOnEof) throws EOFException {
        int i14 = 0;
        while (true) {
            long j14 = i14;
            if (!this.source.request(j14 + 1)) {
                if (throwOnEof) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            i14++;
            byte b14 = this.buffer.getByte(j14);
            if (b14 != 9 && b14 != 10 && b14 != 13 && b14 != 32) {
                this.buffer.skip(i14 - 1);
                if (b14 == 35) {
                    m193611v("Malformed JSON");
                    throw new KotlinNothingValueException();
                }
                if (b14 != 47 || !this.source.request(2L)) {
                    return b14;
                }
                m193611v("Malformed JSON");
                throw new KotlinNothingValueException();
            }
        }
    }

    /* renamed from: e */
    public final String m193603e(ByteString runTerminator) throws IOException {
        StringBuilder sb4 = null;
        while (true) {
            long jIndexOfElement = this.source.indexOfElement(runTerminator);
            if (jIndexOfElement == -1) {
                m193611v("Unterminated string");
                throw new KotlinNothingValueException();
            }
            if (this.buffer.getByte(jIndexOfElement) != 92) {
                if (sb4 == null) {
                    String utf8 = this.buffer.readUtf8(jIndexOfElement);
                    this.buffer.readByte();
                    return utf8;
                }
                sb4.append(this.buffer.readUtf8(jIndexOfElement));
                this.buffer.readByte();
                String string = sb4.toString();
                Intrinsics.m123812g(string);
                return string;
            }
            if (sb4 == null) {
                sb4 = new StringBuilder();
            }
            sb4.append(this.buffer.readUtf8(jIndexOfElement));
            this.buffer.readByte();
            sb4.append(m193608m());
        }
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f endArray() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if ((numValueOf != null ? numValueOf.intValue() : m193599a()) != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + getPeekedToken() + " at path " + m193600b());
        }
        int i14 = this.stackSize;
        this.stackSize = i14 - 1;
        int[] iArr = this.pathIndices;
        int i15 = i14 - 2;
        iArr[i15] = iArr[i15] + 1;
        this.peeked = 0;
        return this;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f endObject() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if ((numValueOf != null ? numValueOf.intValue() : m193599a()) != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + getPeekedToken() + " at path " + m193600b());
        }
        int i14 = this.stackSize;
        int i15 = i14 - 1;
        this.stackSize = i15;
        this.pathNames[i15] = null;
        int[] iArr = this.pathIndices;
        int i16 = i14 - 2;
        iArr[i16] = iArr[i16] + 1;
        this.peeked = 0;
        this.indexStackSize--;
        return this;
    }

    /* renamed from: f */
    public final String m193604f() throws IOException {
        long jIndexOfElement = this.source.indexOfElement(f247117s);
        Buffer buffer = this.buffer;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    /* renamed from: g */
    public final int m193605g() throws EOFException {
        String str;
        String str2;
        int i14;
        byte b14 = this.buffer.getByte(0L);
        if (b14 == 116 || b14 == 84) {
            str = InterfaceC20301b.a.f69438p;
            str2 = "TRUE";
            i14 = 5;
        } else if (b14 == 102 || b14 == 70) {
            str = "false";
            str2 = "FALSE";
            i14 = 6;
        } else {
            if (b14 != 110 && b14 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i14 = 7;
        }
        int length = str.length();
        for (int i15 = 1; i15 < length; i15++) {
            long j14 = i15;
            if (!this.source.request(1 + j14)) {
                return 0;
            }
            byte b15 = this.buffer.getByte(j14);
            if (b15 != ((byte) str.charAt(i15)) && b15 != ((byte) str2.charAt(i15))) {
                return 0;
            }
        }
        long j15 = length;
        if (this.source.request(1 + j15) && m193601c((char) this.buffer.getByte(j15))) {
            return 0;
        }
        this.buffer.skip(j15);
        this.peeked = i14;
        return i14;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public List<Object> getPath() {
        return C63907b.f254824a.m198775a(this.stackSize, this.stack, this.pathNames, this.pathIndices);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0089, code lost:
    
        if (m193601c(r11) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ae, code lost:
    
        if (r6 != 2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00b0, code lost:
    
        if (r10 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b6, code lost:
    
        if (r7 != Long.MIN_VALUE) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00b8, code lost:
    
        if (r9 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ba, code lost:
    
        if (r9 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00bd, code lost:
    
        r7 = -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00be, code lost:
    
        r19.peekedLong = r7;
        r19.buffer.skip(r12);
        r19.peeked = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00c9, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00ca, code lost:
    
        if (r6 == 2) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00cd, code lost:
    
        if (r6 == 4) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00d0, code lost:
    
        if (r6 != 7) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00d3, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00d4, code lost:
    
        r19.peekedNumberLength = r5;
        r19.peeked = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00da, code lost:
    
        return 16;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m193606h() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.C62142d.m193606h():int");
    }

    @Override // qa.InterfaceC62144f
    public boolean hasNext() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m193599a();
        return (iIntValue == 2 || iIntValue == 4) ? false : true;
    }

    /* renamed from: l */
    public final void m193607l(int newTop) {
        int i14 = this.stackSize;
        int[] iArr = this.stack;
        if (i14 == iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.stack = iArrCopyOf;
            String[] strArr = this.pathNames;
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.pathNames = (String[]) objArrCopyOf;
            int[] iArr2 = this.pathIndices;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
            this.pathIndices = iArrCopyOf2;
            int[] iArr3 = this.indexStack;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr3, iArr3.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(...)");
            this.indexStack = iArrCopyOf3;
        }
        int[] iArr4 = this.stack;
        int i15 = this.stackSize;
        this.stackSize = i15 + 1;
        iArr4[i15] = newTop;
    }

    /* renamed from: m */
    public final char m193608m() throws EOFException {
        int i14;
        if (!this.source.request(1L)) {
            m193611v("Unterminated escape sequence");
            throw new KotlinNothingValueException();
        }
        char c14 = (char) this.buffer.readByte();
        if (c14 == '\n' || c14 == '\"' || c14 == '\'' || c14 == '/' || c14 == '\\') {
            return c14;
        }
        if (c14 == 'b') {
            return '\b';
        }
        if (c14 == 'f') {
            return '\f';
        }
        if (c14 == 'n') {
            return '\n';
        }
        if (c14 == 'r') {
            return '\r';
        }
        if (c14 == 't') {
            return '\t';
        }
        if (c14 != 'u') {
            m193611v("Invalid escape sequence: \\" + c14);
            throw new KotlinNothingValueException();
        }
        if (!this.source.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c15 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            byte b14 = this.buffer.getByte(i15);
            char c16 = (char) (c15 << 4);
            if (b14 >= 48 && b14 <= 57) {
                i14 = b14 + MessagePack.Code.INT8;
            } else if (b14 >= 97 && b14 <= 102) {
                i14 = b14 - 87;
            } else {
                if (b14 < 65 || b14 > 70) {
                    m193611v("\\u" + this.buffer.readUtf8(4L));
                    throw new KotlinNothingValueException();
                }
                i14 = b14 + MessagePack.Code.EXT32;
            }
            c15 = (char) (c16 + i14);
        }
        this.buffer.skip(4L);
        return c15;
    }

    @Override // qa.InterfaceC62144f
    public boolean nextBoolean() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m193599a();
        if (iIntValue == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i14 = this.stackSize - 1;
            iArr[i14] = iArr[i14] + 1;
            return true;
        }
        if (iIntValue == 6) {
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i15 = this.stackSize - 1;
            iArr2[i15] = iArr2[i15] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + getPeekedToken() + " at path " + m193600b());
    }

    @Override // qa.InterfaceC62144f
    public double nextDouble() throws NumberFormatException {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m193599a();
        if (iIntValue == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i14 = this.stackSize - 1;
            iArr[i14] = iArr[i14] + 1;
            return this.peekedLong;
        }
        if (iIntValue == 16) {
            this.peekedString = this.buffer.readUtf8(this.peekedNumberLength);
        } else if (iIntValue == 9) {
            this.peekedString = m193603e(f247116r);
        } else if (iIntValue == 8) {
            this.peekedString = m193603e(f247115q);
        } else if (iIntValue == 10) {
            this.peekedString = m193604f();
        } else if (iIntValue != 11) {
            throw new JsonDataException("Expected a double but was " + getPeekedToken() + " at path " + m193600b());
        }
        this.peeked = 11;
        try {
            String str = this.peekedString;
            Intrinsics.m123812g(str);
            double d14 = Double.parseDouble(str);
            if (Double.isNaN(d14) || Double.isInfinite(d14)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d14 + " at path " + m193600b());
            }
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i15 = this.stackSize - 1;
            iArr2[i15] = iArr2[i15] + 1;
            return d14;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.peekedString + " at path " + m193600b());
        }
    }

    @Override // qa.InterfaceC62144f
    public int nextInt() throws NumberFormatException, IOException {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m193599a();
        if (iIntValue == 15) {
            long j14 = this.peekedLong;
            int i14 = (int) j14;
            if (j14 == i14) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i15 = this.stackSize - 1;
                iArr[i15] = iArr[i15] + 1;
                return i14;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedLong + " at path " + getPath());
        }
        if (iIntValue == 16) {
            this.peekedString = this.buffer.readUtf8(this.peekedNumberLength);
        } else if (iIntValue == 9 || iIntValue == 8) {
            String strM193603e = m193603e(iIntValue == 9 ? f247116r : f247115q);
            this.peekedString = strM193603e;
            try {
                Intrinsics.m123812g(strM193603e);
                int i16 = Integer.parseInt(strM193603e);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i17 = this.stackSize - 1;
                iArr2[i17] = iArr2[i17] + 1;
                return i16;
            } catch (NumberFormatException unused) {
            }
        } else if (iIntValue != 11) {
            throw new JsonDataException("Expected an int but was " + getPeekedToken() + " at path " + m193600b());
        }
        this.peeked = 11;
        try {
            String str = this.peekedString;
            Intrinsics.m123812g(str);
            double d14 = Double.parseDouble(str);
            int i18 = (int) d14;
            if (i18 == d14) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr3 = this.pathIndices;
                int i19 = this.stackSize - 1;
                iArr3[i19] = iArr3[i19] + 1;
                return i18;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedString + " at path " + m193600b());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.peekedString + " at path " + m193600b());
        }
    }

    @Override // qa.InterfaceC62144f
    public long nextLong() throws NumberFormatException, IOException {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m193599a();
        if (iIntValue == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i14 = this.stackSize - 1;
            iArr[i14] = iArr[i14] + 1;
            return this.peekedLong;
        }
        if (iIntValue == 16) {
            this.peekedString = this.buffer.readUtf8(this.peekedNumberLength);
        } else if (iIntValue == 9 || iIntValue == 8) {
            String strM193603e = m193603e(iIntValue == 9 ? f247116r : f247115q);
            this.peekedString = strM193603e;
            try {
                Intrinsics.m123812g(strM193603e);
                long j14 = Long.parseLong(strM193603e);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i15 = this.stackSize - 1;
                iArr2[i15] = iArr2[i15] + 1;
                return j14;
            } catch (NumberFormatException unused) {
            }
        } else if (iIntValue != 11) {
            throw new JsonDataException("Expected a long but was " + getPeekedToken() + " at path " + m193600b());
        }
        this.peeked = 11;
        try {
            String str = this.peekedString;
            Intrinsics.m123812g(str);
            double d14 = Double.parseDouble(str);
            long j15 = (long) d14;
            if (j15 == d14) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr3 = this.pathIndices;
                int i16 = this.stackSize - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return j15;
            }
            throw new JsonDataException("Expected a long but was " + this.peekedString + " at path " + m193600b());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected a long but was " + this.peekedString + " at path " + m193600b());
        }
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public String nextName() throws IOException {
        String strM193603e;
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        switch (numValueOf != null ? numValueOf.intValue() : m193599a()) {
            case 12:
                strM193603e = m193603e(f247115q);
                break;
            case 13:
                strM193603e = m193603e(f247116r);
                break;
            case 14:
                strM193603e = m193604f();
                break;
            default:
                throw new JsonDataException("Expected a name but was " + getPeekedToken() + " at path " + m193600b());
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strM193603e;
        return strM193603e;
    }

    @Override // qa.InterfaceC62144f
    public Void nextNull() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if ((numValueOf != null ? numValueOf.intValue() : m193599a()) == 7) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i14 = this.stackSize - 1;
            iArr[i14] = iArr[i14] + 1;
            return null;
        }
        throw new JsonDataException("Expected null but was " + getPeekedToken() + " at path " + m193600b());
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public C62143e nextNumber() throws IOException {
        String strNextString = nextString();
        Intrinsics.m123812g(strNextString);
        return new C62143e(strNextString);
    }

    @Override // qa.InterfaceC62144f
    public String nextString() throws IOException {
        Integer numValueOf = Integer.valueOf(this.peeked);
        String strValueOf = null;
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m193599a();
        if (iIntValue == 15) {
            strValueOf = String.valueOf(this.peekedLong);
        } else if (iIntValue != 16) {
            switch (iIntValue) {
                case 8:
                    strValueOf = m193603e(f247115q);
                    break;
                case 9:
                    strValueOf = m193603e(f247116r);
                    break;
                case 10:
                    strValueOf = m193604f();
                    break;
                case 11:
                    String str = this.peekedString;
                    if (str != null) {
                        this.peekedString = null;
                        strValueOf = str;
                        break;
                    }
                    break;
                default:
                    throw new JsonDataException("Expected a string but was " + getPeekedToken() + " at path " + m193600b());
            }
        } else {
            strValueOf = this.buffer.readUtf8(this.peekedNumberLength);
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i14 = this.stackSize - 1;
        iArr[i14] = iArr[i14] + 1;
        return strValueOf;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    /* renamed from: peek */
    public InterfaceC62144f.a getPeekedToken() {
        Integer numValueOf = Integer.valueOf(this.peeked);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        switch (numValueOf != null ? numValueOf.intValue() : m193599a()) {
            case 1:
                return InterfaceC62144f.a.f247133f;
            case 2:
                return InterfaceC62144f.a.f247134g;
            case 3:
                return InterfaceC62144f.a.f247131d;
            case 4:
                return InterfaceC62144f.a.f247132e;
            case 5:
            case 6:
                return InterfaceC62144f.a.f247139l;
            case 7:
                return InterfaceC62144f.a.f247140m;
            case 8:
            case 9:
            case 10:
            case 11:
                return InterfaceC62144f.a.f247136i;
            case 12:
            case 13:
            case 14:
                return InterfaceC62144f.a.f247135h;
            case 15:
                return InterfaceC62144f.a.f247138k;
            case 16:
                return InterfaceC62144f.a.f247137j;
            case 17:
                return InterfaceC62144f.a.f247141n;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: r */
    public final void m193609r(ByteString runTerminator) throws IOException {
        while (true) {
            long jIndexOfElement = this.source.indexOfElement(runTerminator);
            if (jIndexOfElement == -1) {
                m193611v("Unterminated string");
                throw new KotlinNothingValueException();
            }
            if (this.buffer.getByte(jIndexOfElement) != 92) {
                this.buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                this.buffer.skip(jIndexOfElement + 1);
                m193608m();
            }
        }
    }

    @Override // qa.InterfaceC62144f
    public void rewind() {
        throw new IllegalStateException("BufferedSourceJsonReader cannot rewind.");
    }

    /* renamed from: s */
    public final void m193610s() throws IOException {
        long jIndexOfElement = this.source.indexOfElement(f247117s);
        Buffer buffer = this.buffer;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        skipValue();
     */
    @Override // qa.InterfaceC62144f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int selectName(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r7) throws java.io.IOException {
        /*
            r6 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.isEmpty()
            r1 = -1
            if (r0 == 0) goto Ld
            return r1
        Ld:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L7e
            java.lang.String r0 = r6.nextName()
            int[] r2 = r6.indexStack
            int r3 = r6.indexStackSize
            int r3 = r3 + (-1)
            r2 = r2[r3]
            java.lang.Object r3 = r7.get(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r0)
            r4 = 0
            if (r3 == 0) goto L47
            int[] r0 = r6.indexStack
            int r1 = r6.indexStackSize
            int r3 = r1 + (-1)
            int r5 = r2 + 1
            r0[r3] = r5
            int r1 = r1 + (-1)
            r0 = r0[r1]
            int r7 = r7.size()
            if (r0 != r7) goto L46
            int[] r7 = r6.indexStack
            int r6 = r6.indexStackSize
            int r6 = r6 + (-1)
            r7[r6] = r4
        L46:
            return r2
        L47:
            r3 = r2
        L48:
            int r3 = r3 + 1
            int r5 = r7.size()
            if (r3 != r5) goto L51
            r3 = r4
        L51:
            if (r3 != r2) goto L57
            r6.skipValue()
            goto Ld
        L57:
            java.lang.Object r5 = r7.get(r3)
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r5, r0)
            if (r5 == 0) goto L48
            int[] r0 = r6.indexStack
            int r1 = r6.indexStackSize
            int r2 = r1 + (-1)
            int r5 = r3 + 1
            r0[r2] = r5
            int r1 = r1 + (-1)
            r0 = r0[r1]
            int r7 = r7.size()
            if (r0 != r7) goto L7d
            int[] r7 = r6.indexStack
            int r6 = r6.indexStackSize
            int r6 = r6 + (-1)
            r7[r6] = r4
        L7d:
            return r3
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.C62142d.selectName(java.util.List):int");
    }

    @Override // qa.InterfaceC62144f
    public void skipValue() throws IOException {
        int i14 = 0;
        do {
            Integer numValueOf = Integer.valueOf(this.peeked);
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            switch (numValueOf != null ? numValueOf.intValue() : m193599a()) {
                case 1:
                    m193607l(3);
                    i14++;
                    break;
                case 2:
                    this.stackSize--;
                    i14--;
                    break;
                case 3:
                    m193607l(1);
                    i14++;
                    break;
                case 4:
                    this.stackSize--;
                    i14--;
                    break;
                case 8:
                case 12:
                    m193609r(f247115q);
                    break;
                case 9:
                case 13:
                    m193609r(f247116r);
                    break;
                case 10:
                case 14:
                    m193610s();
                    break;
                case 16:
                    this.buffer.skip(this.peekedNumberLength);
                    break;
            }
            this.peeked = 0;
        } while (i14 != 0);
        int[] iArr = this.pathIndices;
        int i15 = this.stackSize;
        int i16 = i15 - 1;
        iArr[i16] = iArr[i16] + 1;
        this.pathNames[i15 - 1] = "null";
    }

    /* renamed from: v */
    public final Void m193611v(String message) {
        throw new JsonEncodingException(message + " at path " + getPath());
    }
}
