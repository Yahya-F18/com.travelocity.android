package vf0;

import ag0.C0813a;
import ag0.EnumC0815c;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import gf0.InterfaceC29785c;
import gg0.C29923a;
import gg0.C29929g;
import ig0.InterfaceC34215c;
import java.io.File;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import wf0.C79365b;
import wf0.InterfaceC79370g;

/* compiled from: DatastoreFileWriter.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\r\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001\u001aB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJI\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u000e*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001d\u001a\u0004\u0018\u00010\u001c\"\b\b\u0000\u0010\u000e*\u00020\u00012\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'¨\u0006)"}, m122960d2 = {"Lvf0/g;", "", "Lvf0/e;", "dataStoreFileHelper", "", "featureName", "Ljava/io/File;", "storageDir", "Lbf0/a;", "internalLogger", "Lwf0/g;", "fileReaderWriter", "<init>", "(Lvf0/e;Ljava/lang/String;Ljava/io/File;Lbf0/a;Lwf0/g;)V", "T", Element.JSON_PROPERTY_KEY, "data", "Lig0/c;", "serializer", "Lgf0/c;", "callback", "", "version", "", "e", "(Ljava/lang/String;Ljava/lang/Object;Lig0/c;Lgf0/c;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lgf0/c;)V", "", "b", "(Ljava/lang/Object;Lig0/c;)[B", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)[B", "d", "()V", "Lvf0/e;", "Ljava/lang/String;", "Ljava/io/File;", "Lbf0/a;", "Lwf0/g;", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vf0.g */
/* loaded from: classes17.dex */
public final class C77744g {

    /* renamed from: g */
    @NotNull
    public static final byte[] f317213g = new byte[0];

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
    public final InterfaceC79370g fileReaderWriter;

    /* compiled from: DatastoreFileWriter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vf0.g$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f317219d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Write error - Failed to serialize data for the datastore";
        }
    }

    public C77744g(@NotNull C77742e dataStoreFileHelper, @NotNull String featureName, @NotNull File storageDir, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC79370g fileReaderWriter) {
        Intrinsics.checkNotNullParameter(dataStoreFileHelper, "dataStoreFileHelper");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(storageDir, "storageDir");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(fileReaderWriter, "fileReaderWriter");
        this.dataStoreFileHelper = dataStoreFileHelper;
        this.featureName = featureName;
        this.storageDir = storageDir;
        this.internalLogger = internalLogger;
        this.fileReaderWriter = fileReaderWriter;
    }

    /* renamed from: a */
    public final void m243861a(@NotNull String key, InterfaceC29785c callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        File fileM243855b = this.dataStoreFileHelper.m243855b(this.storageDir, this.featureName, key);
        if (C79365b.m250177d(fileM243855b, this.internalLogger)) {
            if (C79365b.m250176c(fileM243855b, this.internalLogger)) {
                if (callback != null) {
                    callback.onSuccess();
                }
            } else if (callback != null) {
                callback.m88838a();
            }
        }
    }

    /* renamed from: b */
    public final <T> byte[] m243862b(T data, InterfaceC34215c<T> serializer) {
        byte[] bytes;
        String strSerialize = serializer.serialize(data);
        if (strSerialize != null) {
            bytes = strSerialize.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        if (bytes != null) {
            return C0813a.m2642e(new C0813a(EnumC0815c.DATA, bytes, this.internalLogger), 0, 1, null);
        }
        m243864d();
        return null;
    }

    /* renamed from: c */
    public final byte[] m243863c(int version) {
        return C0813a.m2642e(new C0813a(EnumC0815c.VERSION_CODE, C29929g.m89299a(version), this.internalLogger), 0, 1, null);
    }

    /* renamed from: d */
    public final void m243864d() {
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, b.f317219d, null, false, null, 56, null);
    }

    /* renamed from: e */
    public final <T> void m243865e(@NotNull String key, @NotNull T data, @NotNull InterfaceC34215c<T> serializer, InterfaceC29785c callback, int version) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        File fileM243855b = this.dataStoreFileHelper.m243855b(this.storageDir, this.featureName, key);
        byte[] bArrM243863c = m243863c(version);
        byte[] bArrM243862b = m243862b(data, serializer);
        if (bArrM243863c == null || bArrM243862b == null) {
            if (callback != null) {
                callback.m88838a();
                return;
            }
            return;
        }
        if (this.fileReaderWriter.mo250171b(fileM243855b, C29923a.m89285d(C41063f.m123530q(bArrM243863c, bArrM243862b), f317213g, null, null, this.internalLogger, 6, null), false)) {
            if (callback != null) {
                callback.onSuccess();
            }
        } else if (callback != null) {
            callback.m88838a();
        }
    }
}
