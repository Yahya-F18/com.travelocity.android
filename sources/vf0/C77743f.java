package vf0;

import ag0.C0813a;
import ag0.C0814b;
import ag0.EnumC0815c;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import gf0.InterfaceC29784b;
import gg0.C29923a;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jg0.DataStoreContent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;
import wf0.C79365b;

/* compiled from: DatastoreFileReader.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001'B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJO\u0010\u0017\u001a\u00020\u0016\"\b\b\u0000\u0010\u000e*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018JU\u0010\u001b\u001a\u00020\u0016\"\b\b\u0000\u0010\u000e*\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 \"\b\b\u0000\u0010\u000e*\u00020\u00012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010-¨\u0006/"}, m122960d2 = {"Lvf0/f;", "", "Lvf0/e;", "dataStoreFileHelper", "", "featureName", "Ljava/io/File;", "storageDir", "Lbf0/a;", "internalLogger", "Lag0/b;", "tlvBlockFileReader", "<init>", "(Lvf0/e;Ljava/lang/String;Ljava/io/File;Lbf0/a;Lag0/b;)V", "T", Element.JSON_PROPERTY_KEY, "Luf0/j;", "deserializer", "", "version", "Lgf0/b;", "callback", "", "d", "(Ljava/lang/String;Luf0/j;Ljava/lang/Integer;Lgf0/b;)V", "datastoreFile", "requestedVersion", "e", "(Ljava/io/File;Luf0/j;Lag0/b;Ljava/lang/Integer;Lgf0/b;)V", "", "Lag0/a;", "tlvBlocks", "Ljg0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luf0/j;Ljava/util/List;)Ljg0/a;", "numberBlocksFound", "numberBlocksExpected", "b", "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lvf0/e;", "Ljava/lang/String;", "Ljava/io/File;", "Lbf0/a;", "Lag0/b;", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vf0.f */
/* loaded from: classes17.dex */
public final class C77743f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C77742e dataStoreFileHelper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final File storageDir;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0814b tlvBlockFileReader;

    /* compiled from: DatastoreFileReader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vf0.f$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f317209d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Read error - blocks are in an unexpected order";
        }
    }

    /* compiled from: DatastoreFileReader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vf0.f$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ int f317210d;

        /* renamed from: e */
        public final /* synthetic */ int f317211e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, int i15) {
            super(0);
            this.f317210d = i14;
            this.f317211e = i15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Read error - datastore entry has invalid number of blocks. Was: %d, expected: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f317210d), Integer.valueOf(this.f317211e)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C77743f(@NotNull C77742e dataStoreFileHelper, @NotNull String featureName, @NotNull File storageDir, @NotNull InterfaceC6448a internalLogger, @NotNull C0814b tlvBlockFileReader) {
        Intrinsics.checkNotNullParameter(dataStoreFileHelper, "dataStoreFileHelper");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(storageDir, "storageDir");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(tlvBlockFileReader, "tlvBlockFileReader");
        this.dataStoreFileHelper = dataStoreFileHelper;
        this.featureName = featureName;
        this.storageDir = storageDir;
        this.internalLogger = internalLogger;
        this.tlvBlockFileReader = tlvBlockFileReader;
    }

    /* renamed from: a */
    public final void m243856a() {
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, b.f317209d, null, false, null, 56, null);
    }

    /* renamed from: b */
    public final void m243857b(int numberBlocksFound, int numberBlocksExpected) {
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new c(numberBlocksFound, numberBlocksExpected), null, false, null, 56, null);
    }

    /* renamed from: c */
    public final <T> DataStoreContent<T> m243858c(InterfaceC75585j<String, T> deserializer, List<C0813a> tlvBlocks) {
        if (tlvBlocks.get(0).getType() != EnumC0815c.VERSION_CODE && tlvBlocks.get(1).getType() != EnumC0815c.DATA) {
            m243856a();
            return null;
        }
        return new DataStoreContent<>(C29923a.m89286e(tlvBlocks.get(0).getData()), deserializer.mo28426a(new String(tlvBlocks.get(1).getData(), Charsets.UTF_8)));
    }

    /* renamed from: d */
    public final <T> void m243859d(@NotNull String key, @NotNull InterfaceC75585j<String, T> deserializer, Integer version, @NotNull InterfaceC29784b<T> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(callback, "callback");
        File fileM243855b = this.dataStoreFileHelper.m243855b(this.storageDir, this.featureName, key);
        if (C79365b.m250177d(fileM243855b, this.internalLogger)) {
            m243860e(fileM243855b, deserializer, this.tlvBlockFileReader, version, callback);
        } else {
            callback.mo28429b(null);
        }
    }

    /* renamed from: e */
    public final <T> void m243860e(File datastoreFile, InterfaceC75585j<String, T> deserializer, C0814b tlvBlockFileReader, Integer requestedVersion, InterfaceC29784b<T> callback) {
        List<C0813a> listM2649c = tlvBlockFileReader.m2649c(datastoreFile);
        int size = listM2649c.size();
        int length = EnumC0815c.values().length;
        if (size != length) {
            m243857b(size, length);
            callback.mo28428a();
            return;
        }
        DataStoreContent<T> dataStoreContentM243858c = m243858c(deserializer, listM2649c);
        if (dataStoreContentM243858c == null) {
            callback.mo28428a();
            return;
        }
        if (requestedVersion != null) {
            if (requestedVersion.intValue() != dataStoreContentM243858c.getVersionCode()) {
                callback.mo28429b(null);
                return;
            }
        }
        callback.mo28429b(dataStoreContentM243858c);
    }
}
