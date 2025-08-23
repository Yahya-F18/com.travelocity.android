package rg0;

import bf0.InterfaceC6448a;
import bg0.InterfaceC6504a;
import cf0.NetworkInfo;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rg0.C65400c;
import tf0.C72511d;
import wf0.C79366c;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79371h;
import xf0.C82658a;
import xf0.C82660c;
import zf0.C87180a;
import zf0.C87181b;

/* compiled from: NdkNetworkInfoDataWriter.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrg0/g;", "Lzf0/b;", "Lcf0/d;", "Ljava/io/File;", "storageDir", "Lbg0/a;", "consentProvider", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lwf0/h;", "", "fileWriter", "Lwf0/c;", "fileMover", "Lbf0/a;", "internalLogger", "Lwf0/e;", "filePersistenceConfig", "<init>", "(Ljava/io/File;Lbg0/a;Ljava/util/concurrent/ExecutorService;Lwf0/h;Lwf0/c;Lbf0/a;Lwf0/e;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rg0.g */
/* loaded from: classes17.dex */
public final class C65404g extends C87181b<NetworkInfo> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C65404g(@NotNull File storageDir, @NotNull InterfaceC6504a consentProvider, @NotNull ExecutorService executorService, @NotNull InterfaceC79371h<byte[]> fileWriter, @NotNull C79366c fileMover, @NotNull InterfaceC6448a internalLogger, @NotNull FilePersistenceConfig filePersistenceConfig) {
        Intrinsics.checkNotNullParameter(storageDir, "storageDir");
        Intrinsics.checkNotNullParameter(consentProvider, "consentProvider");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(fileWriter, "fileWriter");
        Intrinsics.checkNotNullParameter(fileMover, "fileMover");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(filePersistenceConfig, "filePersistenceConfig");
        C65400c.Companion companion = C65400c.INSTANCE;
        super(new C82660c(consentProvider, new C87180a(companion.m204620g(storageDir), internalLogger), new C87180a(companion.m204615b(storageDir), internalLogger), new C82658a(fileMover, internalLogger), executorService, internalLogger), new C72511d(), fileWriter, internalLogger, filePersistenceConfig);
    }
}
