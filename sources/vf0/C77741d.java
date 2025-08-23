package vf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import gf0.InterfaceC29783a;
import gf0.InterfaceC29784b;
import gf0.InterfaceC29785c;
import gg0.C29924b;
import ig0.InterfaceC34215c;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;

/* compiled from: DataStoreFileHandler.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJI\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJM\u0010\u001f\u001a\u00020\u0017\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lvf0/d;", "Lgf0/a;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lbf0/a;", "internalLogger", "Lvf0/f;", "dataStoreFileReader", "Lvf0/g;", "datastoreFileWriter", "<init>", "(Ljava/util/concurrent/ExecutorService;Lbf0/a;Lvf0/f;Lvf0/g;)V", "", "T", "", Element.JSON_PROPERTY_KEY, "data", "", "version", "Lgf0/c;", "callback", "Lig0/c;", "serializer", "", "b", "(Ljava/lang/String;Ljava/lang/Object;ILgf0/c;Lig0/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lgf0/c;)V", "Lgf0/b;", "Luf0/j;", "deserializer", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Integer;Lgf0/b;Luf0/j;)V", "Ljava/util/concurrent/ExecutorService;", "Lbf0/a;", "Lvf0/f;", "d", "Lvf0/g;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vf0.d */
/* loaded from: classes17.dex */
public final class C77741d implements InterfaceC29783a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService executorService;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C77743f dataStoreFileReader;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C77744g datastoreFileWriter;

    public C77741d(@NotNull ExecutorService executorService, @NotNull InterfaceC6448a internalLogger, @NotNull C77743f dataStoreFileReader, @NotNull C77744g datastoreFileWriter) {
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(dataStoreFileReader, "dataStoreFileReader");
        Intrinsics.checkNotNullParameter(datastoreFileWriter, "datastoreFileWriter");
        this.executorService = executorService;
        this.internalLogger = internalLogger;
        this.dataStoreFileReader = dataStoreFileReader;
        this.datastoreFileWriter = datastoreFileWriter;
    }

    /* renamed from: g */
    public static final void m243851g(C77741d this$0, String key, InterfaceC29785c interfaceC29785c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        this$0.datastoreFileWriter.m243861a(key, interfaceC29785c);
    }

    /* renamed from: h */
    public static final void m243852h(C77741d this$0, String key, Object data, InterfaceC34215c serializer, InterfaceC29785c interfaceC29785c, int i14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(serializer, "$serializer");
        this$0.datastoreFileWriter.m243865e(key, data, serializer, interfaceC29785c, i14);
    }

    /* renamed from: i */
    public static final void m243853i(C77741d this$0, String key, InterfaceC75585j deserializer, Integer num, InterfaceC29784b callback) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(deserializer, "$deserializer");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        this$0.dataStoreFileReader.m243859d(key, deserializer, num, callback);
    }

    @Override // gf0.InterfaceC29783a
    /* renamed from: a */
    public <T> void mo88834a(@NotNull final String key, final Integer version, @NotNull final InterfaceC29784b<T> callback, @NotNull final InterfaceC75585j<String, T> deserializer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        C29924b.m89288a(this.executorService, "dataStoreRead", this.internalLogger, new Runnable() { // from class: vf0.b
            @Override // java.lang.Runnable
            public final void run() {
                C77741d.m243853i(this.f317190d, key, deserializer, version, callback);
            }
        });
    }

    @Override // gf0.InterfaceC29783a
    /* renamed from: b */
    public <T> void mo88835b(@NotNull final String key, @NotNull final T data, final int version, final InterfaceC29785c callback, @NotNull final InterfaceC34215c<T> serializer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        C29924b.m89288a(this.executorService, "dataStoreWrite", this.internalLogger, new Runnable(key, data, serializer, callback, version) { // from class: vf0.a

            /* renamed from: e */
            public final /* synthetic */ String f317186e;

            /* renamed from: f */
            public final /* synthetic */ Object f317187f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC34215c f317188g;

            /* renamed from: h */
            public final /* synthetic */ int f317189h;

            {
                this.f317189h = version;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C77741d.m243852h(this.f317185d, this.f317186e, this.f317187f, this.f317188g, null, this.f317189h);
            }
        });
    }

    @Override // gf0.InterfaceC29783a
    /* renamed from: c */
    public void mo88836c(@NotNull final String key, final InterfaceC29785c callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        C29924b.m89288a(this.executorService, "dataStoreRemove", this.internalLogger, new Runnable(key, callback) { // from class: vf0.c

            /* renamed from: e */
            public final /* synthetic */ String f317196e;

            @Override // java.lang.Runnable
            public final void run() {
                C77741d.m243851g(this.f317195d, this.f317196e, null);
            }
        });
    }
}
