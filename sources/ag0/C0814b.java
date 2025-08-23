package ag0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29923a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import wf0.InterfaceC79370g;

/* compiled from: TLVBlockFileReader.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0002\u001d\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lag0/b;", "", "Lbf0/a;", "internalLogger", "Lwf0/g;", "fileReaderWriter", "<init>", "(Lbf0/a;Lwf0/g;)V", "Ljava/io/File;", "file", "", "Lag0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/File;)Ljava/util/List;", "", "inputArray", "", "currentIndex", "Lag0/b$b;", "d", "([BI)Lag0/b$b;", "Lag0/c;", PhoneLaunchActivity.TAG, "e", "", "shortValue", "", "b", "(S)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lbf0/a;", "getInternalLogger", "()Lbf0/a;", "Lwf0/g;", "getFileReaderWriter", "()Lwf0/g;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ag0.b */
/* loaded from: classes17.dex */
public final class C0814b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79370g fileReaderWriter;

    /* compiled from: TLVBlockFileReader.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lag0/b$b;", "", "T", "data", "", "newIndex", "<init>", "(Ljava/lang/Object;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "I", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ag0.b$b, reason: from toString */
    public static final /* data */ class TLVResult<T> {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final T data;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int newIndex;

        public TLVResult(@NotNull T data, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.newIndex = i14;
        }

        @NotNull
        /* renamed from: a */
        public final T m2653a() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final int getNewIndex() {
            return this.newIndex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TLVResult)) {
                return false;
            }
            TLVResult tLVResult = (TLVResult) other;
            return Intrinsics.m123810e(this.data, tLVResult.data) && this.newIndex == tLVResult.newIndex;
        }

        public int hashCode() {
            return (this.data.hashCode() * 31) + Integer.hashCode(this.newIndex);
        }

        @NotNull
        public String toString() {
            return "TLVResult(data=" + this.data + ", newIndex=" + this.newIndex + ")";
        }
    }

    /* compiled from: TLVBlockFileReader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ag0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f4025d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to deserialize TLV data length";
        }
    }

    /* compiled from: TLVBlockFileReader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ag0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ short f4026d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(short s14) {
            super(0);
            this.f4026d = s14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "TLV header corrupt. Invalid type %s", Arrays.copyOf(new Object[]{Short.valueOf(this.f4026d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C0814b(@NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC79370g fileReaderWriter) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(fileReaderWriter, "fileReaderWriter");
        this.internalLogger = internalLogger;
        this.fileReaderWriter = fileReaderWriter;
    }

    /* renamed from: a */
    public final void m2647a() {
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, c.f4025d, null, false, null, 56, null);
    }

    /* renamed from: b */
    public final void m2648b(short shortValue) {
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, new d(shortValue), null, false, null, 56, null);
    }

    @NotNull
    /* renamed from: c */
    public final List<C0813a> m2649c(@NotNull File file) {
        TLVResult<C0813a> tLVResultM2650d;
        Intrinsics.checkNotNullParameter(file, "file");
        byte[] bArrMo250170a = this.fileReaderWriter.mo250170a(file);
        ArrayList arrayList = new ArrayList();
        int newIndex = 0;
        while (newIndex < bArrMo250170a.length && (tLVResultM2650d = m2650d(bArrMo250170a, newIndex)) != null) {
            arrayList.add(tLVResultM2650d.m2653a());
            newIndex = tLVResultM2650d.getNewIndex();
        }
        return arrayList;
    }

    /* renamed from: d */
    public final TLVResult<C0813a> m2650d(byte[] inputArray, int currentIndex) {
        TLVResult<byte[]> tLVResultM2651e;
        TLVResult<EnumC0815c> tLVResultM2652f = m2652f(inputArray, currentIndex);
        if (tLVResultM2652f == null || (tLVResultM2651e = m2651e(inputArray, tLVResultM2652f.getNewIndex())) == null) {
            return null;
        }
        return new TLVResult<>(new C0813a(tLVResultM2652f.m2653a(), tLVResultM2651e.m2653a(), this.internalLogger), tLVResultM2651e.getNewIndex());
    }

    /* renamed from: e */
    public final TLVResult<byte[]> m2651e(byte[] inputArray, int currentIndex) {
        int i14 = currentIndex + 4;
        if (i14 > inputArray.length) {
            m2647a();
            return null;
        }
        int iM89286e = C29923a.m89286e(C29923a.m89282a(inputArray, currentIndex, i14)) + i14;
        return new TLVResult<>(C29923a.m89282a(inputArray, i14, iM89286e), iM89286e);
    }

    /* renamed from: f */
    public final TLVResult<EnumC0815c> m2652f(byte[] inputArray, int currentIndex) {
        int i14 = currentIndex + 2;
        if (i14 > inputArray.length) {
            m2647a();
            return null;
        }
        short sM89287f = C29923a.m89287f(C29923a.m89282a(inputArray, currentIndex, i14));
        EnumC0815c enumC0815cM2658a = EnumC0815c.INSTANCE.m2658a(UShort.m123063b(sM89287f));
        if (enumC0815cM2658a != null) {
            return new TLVResult<>(enumC0815cM2658a, i14);
        }
        m2648b(sM89287f);
        return null;
    }
}
