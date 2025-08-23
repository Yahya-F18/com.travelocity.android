package gu3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.ByteStreamsKt;
import kotlin.p385io.CloseableKt;
import kotlin.p385io.TextStreamsKt;
import kotlin.text.Charsets;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileReadWrite.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\n*\u00020\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a>\u0010\u001f\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u001a¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ljava/io/File;", "", PhoneLaunchActivity.TAG, "(Ljava/io/File;)[B", "Ljava/nio/charset/Charset;", "charset", "", "h", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "", "j", "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/io/OutputStream;", "l", "(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/nio/charset/CharsetEncoder;", "kotlin.jvm.PlatformType", "e", "(Ljava/nio/charset/Charset;)Ljava/nio/charset/CharsetEncoder;", "", "chunkSize", "encoder", "Ljava/nio/ByteBuffer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/nio/charset/CharsetEncoder;)Ljava/nio/ByteBuffer;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "action", "d", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "", "g", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/io/FilesKt")
@SourceDebugExtension
/* renamed from: gu3.c */
/* loaded from: classes11.dex */
public class C30750c extends C30749b {

    /* compiled from: FileReadWrite.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gu3.c$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ArrayList<String> f114937d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<String> arrayList) {
            super(1);
            this.f114937d = arrayList;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f114937d.add(it);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final ByteBuffer m91791c(int i14, @NotNull CharsetEncoder encoder) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i14 * ((int) Math.ceil(encoder.maxBytesPerChar())));
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    /* renamed from: d */
    public static final void m91792d(@NotNull File file, @NotNull Charset charset, @NotNull Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(action, "action");
        TextStreamsKt.m123722c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), action);
    }

    /* renamed from: e */
    public static final CharsetEncoder m91793e(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @NotNull
    /* renamed from: f */
    public static byte[] m91794f(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i14 = (int) length;
            byte[] bArrM123149g = new byte[i14];
            int i15 = i14;
            int i16 = 0;
            while (i15 > 0) {
                int i17 = fileInputStream.read(bArrM123149g, i16, i15);
                if (i17 < 0) {
                    break;
                }
                i15 -= i17;
                i16 += i17;
            }
            if (i15 > 0) {
                bArrM123149g = Arrays.copyOf(bArrM123149g, i16);
                Intrinsics.checkNotNullExpressionValue(bArrM123149g, "copyOf(...)");
            } else {
                int i18 = fileInputStream.read();
                if (i18 != -1) {
                    C30748a c30748a = new C30748a(8193);
                    c30748a.write(i18);
                    ByteStreamsKt.m123701b(fileInputStream, c30748a, 0, 2, null);
                    int size = c30748a.size() + i14;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM91788a = c30748a.m91788a();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrM123149g, size);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    bArrM123149g = ArraysKt___ArraysJvmKt.m123149g(bArrM91788a, bArrCopyOf, i14, 0, c30748a.size());
                }
            }
            CloseableKt.m123703a(fileInputStream, null);
            return bArrM123149g;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.m123703a(fileInputStream, th4);
                throw th5;
            }
        }
    }

    @NotNull
    /* renamed from: g */
    public static List<String> m91795g(@NotNull File file, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        ArrayList arrayList = new ArrayList();
        m91792d(file, charset, new a(arrayList));
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public static String m91796h(@NotNull File file, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM123725f = TextStreamsKt.m123725f(inputStreamReader);
            CloseableKt.m123703a(inputStreamReader, null);
            return strM123725f;
        } finally {
        }
    }

    /* renamed from: i */
    public static /* synthetic */ String m91797i(File file, Charset charset, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m91796h(file, charset);
    }

    /* renamed from: j */
    public static void m91798j(@NotNull File file, @NotNull String text, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m91800l(fileOutputStream, text, charset);
            Unit unit = Unit.f159932a;
            CloseableKt.m123703a(fileOutputStream, null);
        } finally {
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m91799k(File file, String str, Charset charset, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        m91798j(file, str, charset);
    }

    /* renamed from: l */
    public static final void m91800l(@NotNull OutputStream outputStream, @NotNull String text, @NotNull Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderM91793e = m91793e(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(Segment.SIZE);
        Intrinsics.m123812g(charsetEncoderM91793e);
        ByteBuffer byteBufferM91791c = m91791c(Segment.SIZE, charsetEncoderM91793e);
        int i14 = 0;
        int i15 = 0;
        while (i14 < text.length()) {
            int iMin = Math.min(8192 - i15, text.length() - i14);
            int i16 = i14 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(cArrArray, "array(...)");
            text.getChars(i14, i16, cArrArray, i15);
            charBufferAllocate.limit(iMin + i15);
            i15 = 1;
            if (!charsetEncoderM91793e.encode(charBufferAllocate, byteBufferM91791c, i16 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferM91791c.array(), 0, byteBufferM91791c.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i15 = 0;
            }
            charBufferAllocate.clear();
            byteBufferM91791c.clear();
            i14 = i16;
        }
    }
}
