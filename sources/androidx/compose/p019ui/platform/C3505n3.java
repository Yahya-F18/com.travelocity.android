package androidx.compose.p019ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84128u1;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yv3.C86218g;

/* compiled from: WindowRecomposer.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/platform/n3;", "", "<init>", "()V", "Landroid/view/View;", "rootView", "Landroidx/compose/runtime/Recomposer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/m3;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "factory", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.n3 */
/* loaded from: classes.dex */
public final class C3505n3 {

    /* renamed from: a */
    @NotNull
    public static final C3505n3 f19675a = new C3505n3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<InterfaceC3500m3> factory = new AtomicReference<>(InterfaceC3500m3.INSTANCE.m15162c());

    /* renamed from: c */
    public static final int f19677c = 8;

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", m123675f = "WindowRecomposer.android.kt", m123676l = {235}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.platform.n3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f19679d;

        /* renamed from: e */
        public final /* synthetic */ Recomposer f19680e;

        /* renamed from: f */
        public final /* synthetic */ View f19681f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Recomposer recomposer, View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19680e = recomposer;
            this.f19681f = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f19680e, this.f19681f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            View view;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f19679d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Recomposer recomposer = this.f19680e;
                    this.f19679d = 1;
                    if (recomposer.m12425m0(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                if (C3510o3.m15196f(view) == this.f19680e) {
                    C3510o3.m15199i(this.f19681f, null);
                }
                return Unit.f159932a;
            } finally {
                if (C3510o3.m15196f(this.f19681f) == this.f19680e) {
                    C3510o3.m15199i(this.f19681f, null);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public final Recomposer m15175a(@NotNull View rootView) {
        Recomposer recomposerMo15136a = factory.get().mo15136a(rootView);
        C3510o3.m15199i(rootView, recomposerMo15136a);
        rootView.addOnAttachStateChangeListener(new a(C84086k.m264625d(C84128u1.f346822d, C86218g.m270690g(rootView.getHandler(), "windowRecomposer cleanup").mo270681K0(), null, new b(recomposerMo15136a, rootView, null), 2, null)));
        return recomposerMo15136a;
    }

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/platform/n3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.n3$a */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84046b2 f19678d;

        public a(InterfaceC84046b2 interfaceC84046b2) {
            this.f19678d = interfaceC84046b2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v14) {
            v14.removeOnAttachStateChangeListener(this);
            InterfaceC84046b2.a.m264439a(this.f19678d, null, 1, null);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v14) {
        }
    }
}
