package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompletableDeferred.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "Lxv3/x;", "Lkotlin/Result;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/x;Ljava/lang/Object;)Z", "Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/b2;)Lxv3/x;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.z */
/* loaded from: classes11.dex */
public final class C84146z {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC84138x<T> m264772a(InterfaceC84046b2 interfaceC84046b2) {
        return new C84142y(interfaceC84046b2);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC84138x m264773b(InterfaceC84046b2 interfaceC84046b2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC84046b2 = null;
        }
        return m264772a(interfaceC84046b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T> boolean m264774c(@NotNull InterfaceC84138x<T> interfaceC84138x, @NotNull Object obj) {
        Throwable thM122977e = Result.m122977e(obj);
        return thM122977e == null ? interfaceC84138x.mo264754A(obj) : interfaceC84138x.mo264755b(thM122977e);
    }
}
