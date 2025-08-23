package y13;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ResourceHelper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ly13/e;", "", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/View;", "localView", "Lxv3/o0;", "scope", "<init>", "(Landroid/view/accessibility/AccessibilityManager;Landroid/view/View;Lxv3/o0;)V", "", "d", "()Z", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "b", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/accessibility/AccessibilityManager;", "Landroid/view/View;", "Lxv3/o0;", "", "Lxv3/b2;", "Ljava/util/List;", "announceJobList", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y13.e */
/* loaded from: classes3.dex */
public final class C84666e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AccessibilityManager accessibilityManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final View localView;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC84046b2> announceJobList;

    /* compiled from: ResourceHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.helper.ResourceHelper$announceForAccessibility$1", m123675f = "ResourceHelper.kt", m123676l = {25}, m123677m = "invokeSuspend")
    /* renamed from: y13.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f348639d;

        /* renamed from: f */
        public final /* synthetic */ String f348641f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f348641f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C84666e.this.new a(this.f348641f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f348639d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f348639d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C84666e.this.localView.announceForAccessibility(this.f348641f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C84666e(@NotNull AccessibilityManager accessibilityManager, @NotNull View localView, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(localView, "localView");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.accessibilityManager = accessibilityManager;
        this.localView = localView;
        this.scope = scope;
        this.announceJobList = new ArrayList();
    }

    /* renamed from: b */
    public final void m266459b(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.announceJobList.add(C84086k.m264625d(this.scope, null, null, new a(text, null), 3, null));
    }

    /* renamed from: c */
    public final void m266460c() {
        Iterator<T> it = this.announceJobList.iterator();
        while (it.hasNext()) {
            InterfaceC84046b2.a.m264439a((InterfaceC84046b2) it.next(), null, 1, null);
        }
    }

    /* renamed from: d */
    public final boolean m266461d() {
        return this.accessibilityManager.isEnabled();
    }
}
