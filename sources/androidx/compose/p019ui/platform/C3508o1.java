package androidx.compose.p019ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21152g0;
import p166d2.InterfaceInputConnectionC21189z;
import p500p0.C59138b;

/* compiled from: AndroidPlatformTextInputSession.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R,\u0010\u001b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00190\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/platform/o1;", "", "Landroidx/compose/ui/platform/c2;", ReqResponseLog.KEY_REQUEST, "Lkotlin/Function0;", "", "onAllConnectionsClosed", "<init>", "(Landroidx/compose/ui/platform/c2;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "d", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/platform/c2;", "b", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Object;", "lock", "Lp0/b;", "Ljava/lang/ref/WeakReference;", "Ld2/z;", "Landroidx/compose/ui/node/WeakReference;", "Lp0/b;", "connections", "", "e", "Z", "disposed", "()Z", "isActive", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.o1 */
/* loaded from: classes.dex */
public final class C3508o1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3449c2 request;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onAllConnectionsClosed;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C59138b<WeakReference<InterfaceInputConnectionC21189z>> connections = new C59138b<>(new WeakReference[16], 0);

    /* renamed from: e, reason: from kotlin metadata */
    public boolean disposed;

    /* compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/z;", "closedConnection", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/z;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.o1$a */
    public static final class a extends Lambda implements Function1<InterfaceInputConnectionC21189z, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m15183a(@NotNull InterfaceInputConnectionC21189z interfaceInputConnectionC21189z) {
            int i14;
            interfaceInputConnectionC21189z.mo62054a();
            C59138b c59138b = C3508o1.this.connections;
            int size = c59138b.getSize();
            if (size <= 0) {
                i14 = -1;
                break;
            }
            Object[] objArrM185078p = c59138b.m185078p();
            i14 = 0;
            while (!Intrinsics.m123810e((WeakReference) objArrM185078p[i14], interfaceInputConnectionC21189z)) {
                i14++;
                if (i14 >= size) {
                    i14 = -1;
                    break;
                }
            }
            if (i14 >= 0) {
                C3508o1.this.connections.m185087y(i14);
            }
            if (C3508o1.this.connections.m185081s()) {
                C3508o1.this.onAllConnectionsClosed.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceInputConnectionC21189z interfaceInputConnectionC21189z) {
            m15183a(interfaceInputConnectionC21189z);
            return Unit.f159932a;
        }
    }

    public C3508o1(@NotNull InterfaceC3449c2 interfaceC3449c2, @NotNull Function0<Unit> function0) {
        this.request = interfaceC3449c2;
        this.onAllConnectionsClosed = function0;
    }

    /* renamed from: c */
    public final InputConnection m15180c(@NotNull EditorInfo outAttrs) {
        synchronized (this.lock) {
            if (this.disposed) {
                return null;
            }
            InterfaceInputConnectionC21189z interfaceInputConnectionC21189zM62074a = C21152g0.m62074a(this.request.mo9238a(outAttrs), new a());
            this.connections.m185067c(new WeakReference<>(interfaceInputConnectionC21189zM62074a));
            return interfaceInputConnectionC21189zM62074a;
        }
    }

    /* renamed from: d */
    public final void m15181d() {
        synchronized (this.lock) {
            try {
                this.disposed = true;
                C59138b<WeakReference<InterfaceInputConnectionC21189z>> c59138b = this.connections;
                int size = c59138b.getSize();
                if (size > 0) {
                    WeakReference<InterfaceInputConnectionC21189z>[] weakReferenceArrM185078p = c59138b.m185078p();
                    int i14 = 0;
                    do {
                        InterfaceInputConnectionC21189z interfaceInputConnectionC21189z = weakReferenceArrM185078p[i14].get();
                        if (interfaceInputConnectionC21189z != null) {
                            interfaceInputConnectionC21189z.mo62054a();
                        }
                        i14++;
                    } while (i14 < size);
                }
                this.connections.m185073k();
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public final boolean m15182e() {
        return !this.disposed;
    }
}
