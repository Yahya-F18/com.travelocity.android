package iw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: Mutex.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Liw3/a;", "", "owner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "", "d", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "b", "()Z", "isLocked", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw3.a */
/* loaded from: classes11.dex */
public interface InterfaceC35699a {

    /* compiled from: Mutex.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iw3.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m106787a(InterfaceC35699a interfaceC35699a, Object obj, Continuation continuation, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i14 & 1) != 0) {
                obj = null;
            }
            return interfaceC35699a.mo106785d(obj, continuation);
        }

        /* renamed from: b */
        public static /* synthetic */ boolean m106788b(InterfaceC35699a interfaceC35699a, Object obj, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i14 & 1) != 0) {
                obj = null;
            }
            return interfaceC35699a.mo106783a(obj);
        }

        /* renamed from: c */
        public static /* synthetic */ void m106789c(InterfaceC35699a interfaceC35699a, Object obj, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i14 & 1) != 0) {
                obj = null;
            }
            interfaceC35699a.mo106786e(obj);
        }
    }

    /* renamed from: a */
    boolean mo106783a(Object owner);

    /* renamed from: b */
    boolean mo106784b();

    /* renamed from: d */
    Object mo106785d(Object obj, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: e */
    void mo106786e(Object owner);
}
