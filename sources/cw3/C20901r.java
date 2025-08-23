package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84089k2;

/* compiled from: MainDispatchers.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcw3/r;", "", "<init>", "()V", "Lxv3/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxv3/k2;", "b", "Lxv3/k2;", "dispatcher", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.r */
/* loaded from: classes11.dex */
public final class C20901r {

    /* renamed from: a */
    @NotNull
    public static final C20901r f71988a;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final AbstractC84089k2 dispatcher;

    static {
        C20901r c20901r = new C20901r();
        f71988a = c20901r;
        C20877d0.m61051f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = c20901r.m61161a();
    }

    /* renamed from: a */
    public final AbstractC84089k2 m61161a() {
        Object next;
        AbstractC84089k2 abstractC84089k2M61166e;
        try {
            List listM130130J = SequencesKt___SequencesKt.m130130J(SequencesKt__SequencesKt.m130109c(ServiceLoader.load(InterfaceC20900q.class, InterfaceC20900q.class.getClassLoader()).iterator()));
            Iterator it = listM130130J.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((InterfaceC20900q) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((InterfaceC20900q) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC20900q interfaceC20900q = (InterfaceC20900q) next;
            if (interfaceC20900q != null && (abstractC84089k2M61166e = C20902s.m61166e(interfaceC20900q, listM130130J)) != null) {
                return abstractC84089k2M61166e;
            }
            return C20902s.m61163b(null, null, 3, null);
        } catch (Throwable th4) {
            return C20902s.m61163b(th4, null, 2, null);
        }
    }
}
