package yf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ff0.RawBatchEvent;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import wf0.C79365b;

/* compiled from: PlainBatchFileReaderWriter.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0003\u000f)!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010!\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010&\u001a\u00020#*\u00020#2\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010(¨\u0006*"}, m122960d2 = {"Lyf0/e;", "Lyf0/c;", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "Ljava/io/File;", "file", "Lff0/f;", "data", "", "append", "h", "(Ljava/io/File;Lff0/f;Z)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/util/List;", "", "d", "(Ljava/io/File;ZLff0/f;)V", "g", "Ljava/io/InputStream;", "stream", "Lyf0/e$b;", "expectedBlockType", "Lyf0/e$a;", PhoneLaunchActivity.TAG, "(Ljava/io/InputStream;Lyf0/e$b;)Lyf0/e$a;", "", "expected", "actual", "", "operation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IILjava/lang/String;)Z", "Ljava/nio/ByteBuffer;", "blockType", "", "e", "(Ljava/nio/ByteBuffer;Lyf0/e$b;[B)Ljava/nio/ByteBuffer;", "Lbf0/a;", "b", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yf0.e */
/* loaded from: classes17.dex */
public final class C85331e implements InterfaceC85329c {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lyf0/e$a;", "", "", "data", "", "bytesRead", "<init>", "([BI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[B", "b", "()[B", "I", "()I", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final byte[] data;

        /* renamed from: b, reason: from kotlin metadata */
        public final int bytesRead;

        public a(byte[] bArr, int i14) {
            this.data = bArr;
            this.bytesRead = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getBytesRead() {
            return this.bytesRead;
        }

        /* renamed from: b, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\n\n\u0002\b\n\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lyf0/e$b;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Ljava/lang/String;IS)V", "d", "S", "b", "()S", "e", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$b */
    public enum b {
        EVENT(0),
        META(1);


        /* renamed from: d, reason: from kotlin metadata */
        public final short identifier;

        b(short s14) {
            this.identifier = s14;
        }

        /* renamed from: b, reason: from getter */
        public final short getIdentifier() {
            return this.identifier;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f352158d;

        /* renamed from: e */
        public final /* synthetic */ int f352159e;

        /* renamed from: f */
        public final /* synthetic */ int f352160f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i14, int i15) {
            super(0);
            this.f352158d = str;
            this.f352159e = i14;
            this.f352160f = i15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Number of bytes read for operation='" + this.f352158d + "' doesn't match with expected: expected=" + this.f352159e + ", actual=" + this.f352160f;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f352161d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f352161d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unexpected EOF at the operation=" + this.f352161d;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ short f352162d;

        /* renamed from: e */
        public final /* synthetic */ b f352163e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(short s14, b bVar) {
            super(0);
            this.f352162d = s14;
            this.f352163e = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            short s14 = this.f352162d;
            b bVar = this.f352163e;
            return "Unexpected block type identifier=" + ((int) s14) + " met, was expecting " + bVar + "(" + ((int) bVar.getIdentifier()) + ")";
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352164d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(File file) {
            super(0);
            this.f352164d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to read data from file: %s", Arrays.copyOf(new Object[]{this.f352164d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352165d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(File file) {
            super(0);
            this.f352165d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to read data from file: %s", Arrays.copyOf(new Object[]{this.f352165d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352166d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(File file) {
            super(0);
            this.f352166d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "File %s is probably corrupted, not all content was read.", Arrays.copyOf(new Object[]{this.f352166d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352167d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(File file) {
            super(0);
            this.f352167d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to write data to file: %s", Arrays.copyOf(new Object[]{this.f352167d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: PlainBatchFileReaderWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.e$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352168d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(File file) {
            super(0);
            this.f352168d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to write data to file: %s", Arrays.copyOf(new Object[]{this.f352168d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C85331e(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
    }

    @Override // yf0.InterfaceC85328b
    @NotNull
    /* renamed from: a */
    public List<RawBatchEvent> mo268142a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            return m268149g(file);
        } catch (IOException e14) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new g(file), e14, false, null, 48, null);
            return C41063f.m123527n();
        } catch (SecurityException e15) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new h(file), e15, false, null, 48, null);
            return C41063f.m123527n();
        }
    }

    /* renamed from: c */
    public final boolean m268145c(int expected, int actual, String operation) {
        if (expected == actual) {
            return true;
        }
        if (actual != -1) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new d(operation, expected, actual), null, false, null, 56, null);
            return false;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new e(operation), null, false, null, 56, null);
        return false;
    }

    /* renamed from: d */
    public final void m268146d(File file, boolean append, RawBatchEvent data) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file, append);
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            Intrinsics.checkNotNullExpressionValue(fileLockLock, "outputStream.channel.lock()");
            try {
                byte[] metadata = data.getMetadata();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(metadata.length + 6 + data.getData().length + 6);
                Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(metaBlockSize + dataBlockSize)");
                fileOutputStream.write(m268147e(m268147e(byteBufferAllocate, b.META, metadata), b.EVENT, data.getData()).array());
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(fileOutputStream, null);
            } finally {
                fileLockLock.release();
            }
        } finally {
        }
    }

    /* renamed from: e */
    public final ByteBuffer m268147e(ByteBuffer byteBuffer, b bVar, byte[] bArr) {
        ByteBuffer byteBufferPut = byteBuffer.putShort(bVar.getIdentifier()).putInt(bArr.length).put(bArr);
        Intrinsics.checkNotNullExpressionValue(byteBufferPut, "this\n            .putSho…e)\n            .put(data)");
        return byteBufferPut;
    }

    /* renamed from: f */
    public final a m268148f(InputStream stream, b expectedBlockType) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        int i14 = stream.read(byteBufferAllocate.array());
        if (!m268145c(6, i14, "Block(" + expectedBlockType.name() + "): Header read")) {
            return new a(null, Math.max(0, i14));
        }
        short s14 = byteBufferAllocate.getShort();
        if (s14 != expectedBlockType.getIdentifier()) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new f(s14, expectedBlockType), null, false, null, 56, null);
            return new a(null, i14);
        }
        int i15 = byteBufferAllocate.getInt();
        byte[] bArr = new byte[i15];
        int i16 = stream.read(bArr);
        String strName = expectedBlockType.name();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Block(");
        sb4.append(strName);
        sb4.append("):Data read");
        return m268145c(i15, i16, sb4.toString()) ? new a(bArr, i14 + i16) : new a(null, i14 + Math.max(0, i16));
    }

    /* renamed from: g */
    public final List<RawBatchEvent> m268149g(File file) throws IOException {
        int iM250179f = (int) C79365b.m250179f(file, this.internalLogger);
        ArrayList arrayList = new ArrayList();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), Segment.SIZE);
        int bytesRead = iM250179f;
        while (true) {
            if (bytesRead <= 0) {
                break;
            }
            try {
                a aVarM268148f = m268148f(bufferedInputStream, b.META);
                if (aVarM268148f.getData() != null) {
                    a aVarM268148f2 = m268148f(bufferedInputStream, b.EVENT);
                    bytesRead -= aVarM268148f.getBytesRead() + aVarM268148f2.getBytesRead();
                    if (aVarM268148f2.getData() == null) {
                        break;
                    }
                    arrayList.add(new RawBatchEvent(aVarM268148f2.getData(), aVarM268148f.getData()));
                } else {
                    bytesRead -= aVarM268148f.getBytesRead();
                    break;
                }
            } finally {
            }
        }
        Unit unit = Unit.f159932a;
        CloseableKt.m123703a(bufferedInputStream, null);
        if (bytesRead == 0 && (iM250179f <= 0 || !arrayList.isEmpty())) {
            return arrayList;
        }
        InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new i(file), null, false, null, 56, null);
        return arrayList;
    }

    @Override // wf0.InterfaceC79371h
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo250171b(@NotNull File file, @NotNull RawBatchEvent data, boolean append) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            m268146d(file, append, data);
            return true;
        } catch (IOException e14) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41062e.m123518e(InterfaceC6448a.d.MAINTAINER), new j(file), e14, false, null, 48, null);
            return false;
        } catch (SecurityException e15) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new k(file), e15, false, null, 48, null);
            return false;
        }
    }
}
