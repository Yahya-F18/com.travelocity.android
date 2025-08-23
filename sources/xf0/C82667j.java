package xf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import gg0.C29924b;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75584i;

/* compiled from: ScheduledWriter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lxf0/j;", "", "T", "Luf0/i;", "delegateWriter", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lbf0/a;", "internalLogger", "<init>", "(Luf0/i;Ljava/util/concurrent/ExecutorService;Lbf0/a;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "Luf0/i;", "getDelegateWriter$dd_sdk_android_core_release", "()Luf0/i;", "b", "Ljava/util/concurrent/ExecutorService;", "getExecutorService$dd_sdk_android_core_release", "()Ljava/util/concurrent/ExecutorService;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xf0.j */
/* loaded from: classes17.dex */
public final class C82667j<T> implements InterfaceC75584i<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75584i<T> delegateWriter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService executorService;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C82667j(@NotNull InterfaceC75584i<T> delegateWriter, @NotNull ExecutorService executorService, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(delegateWriter, "delegateWriter");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.delegateWriter = delegateWriter;
        this.executorService = executorService;
        this.internalLogger = internalLogger;
    }

    /* renamed from: c */
    public static final void m261140c(C82667j this$0, Object element) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(element, "$element");
        this$0.delegateWriter.mo236870a(element);
    }

    @Override // uf0.InterfaceC75584i
    /* renamed from: a */
    public void mo236870a(@NotNull final T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        C29924b.m89288a(this.executorService, "Data writing", this.internalLogger, new Runnable() { // from class: xf0.i
            @Override // java.lang.Runnable
            public final void run() {
                C82667j.m261140c(this.f341302d, element);
            }
        });
    }
}
