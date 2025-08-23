package p443n8;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import p339j8.C36229d;
import p397l3.InterfaceC42819b;
import p402l8.C43237k;
import p428m8.InterfaceC46403a;

/* compiled from: ExtensionWindowBackendApi1.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR&\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\b0\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020!0\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001d¨\u0006$"}, m122960d2 = {"Ln8/d;", "Lm8/a;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lj8/d;", "consumerAdapter", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;Lj8/d;)V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Ll3/b;", "Ll8/k;", "callback", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ll3/b;)V", "b", "(Ll3/b;)V", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "Lj8/d;", "Ljava/util/concurrent/locks/ReentrantLock;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "", "Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "d", "Ljava/util/Map;", "contextToListeners", "e", "listenerToContext", "Lj8/d$b;", PhoneLaunchActivity.TAG, "consumerToToken", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n8.d */
/* loaded from: classes12.dex */
public final class C53844d implements InterfaceC46403a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WindowLayoutComponent component;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C36229d consumerAdapter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ReentrantLock globalLock;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<Context, MulticastConsumer> contextToListeners;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC42819b<C43237k>, Context> listenerToContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<MulticastConsumer, C36229d.b> consumerToToken;

    /* compiled from: ExtensionWindowBackendApi1.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n8.d$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<WindowLayoutInfo, Unit> {
        public a(Object obj) {
            super(1, obj, MulticastConsumer.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(WindowLayoutInfo windowLayoutInfo) {
            m168744r(windowLayoutInfo);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m168744r(@NotNull WindowLayoutInfo p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((MulticastConsumer) this.receiver).accept(p04);
        }
    }

    public C53844d(@NotNull WindowLayoutComponent component, @NotNull C36229d consumerAdapter) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(consumerAdapter, "consumerAdapter");
        this.component = component;
        this.consumerAdapter = consumerAdapter;
        this.globalLock = new ReentrantLock();
        this.contextToListeners = new LinkedHashMap();
        this.listenerToContext = new LinkedHashMap();
        this.consumerToToken = new LinkedHashMap();
    }

    @Override // p428m8.InterfaceC46403a
    /* renamed from: a */
    public void mo23294a(@NotNull Context context, @NotNull Executor executor, @NotNull InterfaceC42819b<C43237k> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            MulticastConsumer multicastConsumer = this.contextToListeners.get(context);
            if (multicastConsumer != null) {
                multicastConsumer.m23269a(callback);
                this.listenerToContext.put(callback, context);
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit == null) {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer(context);
                this.contextToListeners.put(context, multicastConsumer2);
                this.listenerToContext.put(callback, context);
                multicastConsumer2.m23269a(callback);
                if (!(context instanceof Activity)) {
                    multicastConsumer2.accept(new WindowLayoutInfo(C41063f.m123527n()));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.consumerToToken.put(multicastConsumer2, this.consumerAdapter.m108356c(this.component, Reflection.m123839c(WindowLayoutInfo.class), "addWindowLayoutInfoListener", "removeWindowLayoutInfoListener", (Activity) context, new a(multicastConsumer2)));
                }
            }
            Unit unit2 = Unit.f159932a;
            reentrantLock.unlock();
        } catch (Throwable th4) {
            reentrantLock.unlock();
            throw th4;
        }
    }

    @Override // p428m8.InterfaceC46403a
    /* renamed from: b */
    public void mo23295b(@NotNull InterfaceC42819b<C43237k> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            Context context = this.listenerToContext.get(callback);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            MulticastConsumer multicastConsumer = this.contextToListeners.get(context);
            if (multicastConsumer == null) {
                reentrantLock.unlock();
                return;
            }
            multicastConsumer.m23271c(callback);
            this.listenerToContext.remove(callback);
            if (multicastConsumer.m23270b()) {
                this.contextToListeners.remove(context);
                C36229d.b bVarRemove = this.consumerToToken.remove(multicastConsumer);
                if (bVarRemove != null) {
                    bVarRemove.dispose();
                }
            }
            Unit unit = Unit.f159932a;
            reentrantLock.unlock();
        } catch (Throwable th4) {
            reentrantLock.unlock();
            throw th4;
        }
    }
}
