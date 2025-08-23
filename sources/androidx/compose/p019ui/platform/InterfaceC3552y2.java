package androidx.compose.p019ui.platform;

import android.view.View;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.view.C90393j1;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p053c4.C7481a;
import p053c4.InterfaceC7482b;
import p461o1.C56809a;

/* compiled from: ViewCompositionStrategy.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00062\u00020\u0001:\u0004\u0006\b\t\nJ\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/y2;", "", "Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/AbstractComposeView;)Lkotlin/jvm/functions/Function0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.y2 */
/* loaded from: classes.dex */
public interface InterfaceC3552y2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f19883a;

    /* compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/platform/y2$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/y2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/platform/y2;", "Default", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.y2$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f19883a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC3552y2 m15386a() {
            return c.f19888b;
        }
    }

    @NotNull
    /* renamed from: a */
    Function0<Unit> mo15385a(@NotNull AbstractComposeView view);

    /* compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/platform/y2$b;", "Landroidx/compose/ui/platform/y2;", "<init>", "()V", "Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/AbstractComposeView;)Lkotlin/jvm/functions/Function0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.y2$b */
    public static final class b implements InterfaceC3552y2 {

        /* renamed from: b */
        @NotNull
        public static final b f19884b = new b();

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.y2$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractComposeView f19885d;

            /* renamed from: e */
            public final /* synthetic */ ViewOnAttachStateChangeListenerC89238b f19886e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractComposeView abstractComposeView, ViewOnAttachStateChangeListenerC89238b viewOnAttachStateChangeListenerC89238b) {
                super(0);
                this.f19885d = abstractComposeView;
                this.f19886e = viewOnAttachStateChangeListenerC89238b;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19885d.removeOnAttachStateChangeListener(this.f19886e);
            }
        }

        @Override // androidx.compose.p019ui.platform.InterfaceC3552y2
        @NotNull
        /* renamed from: a */
        public Function0<Unit> mo15385a(@NotNull AbstractComposeView view) {
            ViewOnAttachStateChangeListenerC89238b viewOnAttachStateChangeListenerC89238b = new ViewOnAttachStateChangeListenerC89238b(view);
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC89238b);
            return new a(view, viewOnAttachStateChangeListenerC89238b);
        }

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/platform/y2$b$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.y2$b$b, reason: collision with other inner class name */
        public static final class ViewOnAttachStateChangeListenerC89238b implements View.OnAttachStateChangeListener {

            /* renamed from: d */
            public final /* synthetic */ AbstractComposeView f19887d;

            public ViewOnAttachStateChangeListenerC89238b(AbstractComposeView abstractComposeView) {
                this.f19887d = abstractComposeView;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View v14) {
                this.f19887d.disposeComposition();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View v14) {
            }
        }
    }

    /* compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/platform/y2$c;", "Landroidx/compose/ui/platform/y2;", "<init>", "()V", "Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/AbstractComposeView;)Lkotlin/jvm/functions/Function0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.y2$c */
    public static final class c implements InterfaceC3552y2 {

        /* renamed from: b */
        @NotNull
        public static final c f19888b = new c();

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.y2$c$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractComposeView f19889d;

            /* renamed from: e */
            public final /* synthetic */ b f19890e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC7482b f19891f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractComposeView abstractComposeView, b bVar, InterfaceC7482b interfaceC7482b) {
                super(0);
                this.f19889d = abstractComposeView;
                this.f19890e = bVar;
                this.f19891f = interfaceC7482b;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19889d.removeOnAttachStateChangeListener(this.f19890e);
                C7481a.m31367g(this.f19889d, this.f19891f);
            }
        }

        /* renamed from: c */
        public static final void m15388c(AbstractComposeView abstractComposeView) {
            abstractComposeView.disposeComposition();
        }

        @Override // androidx.compose.p019ui.platform.InterfaceC3552y2
        @NotNull
        /* renamed from: a */
        public Function0<Unit> mo15385a(@NotNull final AbstractComposeView view) {
            b bVar = new b(view);
            view.addOnAttachStateChangeListener(bVar);
            InterfaceC7482b interfaceC7482b = new InterfaceC7482b() { // from class: androidx.compose.ui.platform.z2
                @Override // p053c4.InterfaceC7482b
                /* renamed from: b */
                public final void mo15393b() {
                    InterfaceC3552y2.c.m15388c(view);
                }
            };
            C7481a.m31361a(view, interfaceC7482b);
            return new a(view, bVar, interfaceC7482b);
        }

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/platform/y2$c$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.y2$c$b */
        public static final class b implements View.OnAttachStateChangeListener {

            /* renamed from: d */
            public final /* synthetic */ AbstractComposeView f19892d;

            public b(AbstractComposeView abstractComposeView) {
                this.f19892d = abstractComposeView;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View v14) {
                if (C7481a.m31366f(this.f19892d)) {
                    return;
                }
                this.f19892d.disposeComposition();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View v14) {
            }
        }
    }

    /* compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/platform/y2$d;", "Landroidx/compose/ui/platform/y2;", "<init>", "()V", "Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/AbstractComposeView;)Lkotlin/jvm/functions/Function0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.y2$d */
    public static final class d implements InterfaceC3552y2 {

        /* renamed from: b */
        @NotNull
        public static final d f19893b = new d();

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.y2$d$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractComposeView f19894d;

            /* renamed from: e */
            public final /* synthetic */ c f19895e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractComposeView abstractComposeView, c cVar) {
                super(0);
                this.f19894d = abstractComposeView;
                this.f19895e = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19894d.removeOnAttachStateChangeListener(this.f19895e);
            }
        }

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.y2$d$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f19896d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.ObjectRef<Function0<Unit>> objectRef) {
                super(0);
                this.f19896d = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19896d.f160328d.invoke();
            }
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.compose.ui.platform.y2$d$a] */
        @Override // androidx.compose.p019ui.platform.InterfaceC3552y2
        @NotNull
        /* renamed from: a */
        public Function0<Unit> mo15385a(@NotNull AbstractComposeView view) {
            if (!view.isAttachedToWindow()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                c cVar = new c(view, objectRef);
                view.addOnAttachStateChangeListener(cVar);
                objectRef.f160328d = new a(view, cVar);
                return new b(objectRef);
            }
            InterfaceC4149x interfaceC4149xM18707a = C90393j1.m18707a(view);
            if (interfaceC4149xM18707a != null) {
                return C3445b3.m14912c(view, interfaceC4149xM18707a.getLifecycle());
            }
            C56809a.m177184c("View tree for " + view + " has no ViewTreeLifecycleOwner");
            throw new KotlinNothingValueException();
        }

        /* compiled from: ViewCompositionStrategy.android.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/platform/y2$d$c", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.platform.y2$d$c */
        public static final class c implements View.OnAttachStateChangeListener {

            /* renamed from: d */
            public final /* synthetic */ AbstractComposeView f19897d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f19898e;

            public c(AbstractComposeView abstractComposeView, Ref.ObjectRef<Function0<Unit>> objectRef) {
                this.f19897d = abstractComposeView;
                this.f19898e = objectRef;
            }

            /* JADX WARN: Type inference failed for: r3v6, types: [T, kotlin.jvm.functions.Function0] */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View v14) {
                InterfaceC4149x interfaceC4149xM18707a = C90393j1.m18707a(this.f19897d);
                AbstractComposeView abstractComposeView = this.f19897d;
                if (interfaceC4149xM18707a != null) {
                    this.f19898e.f160328d = C3445b3.m14912c(abstractComposeView, interfaceC4149xM18707a.getLifecycle());
                    this.f19897d.removeOnAttachStateChangeListener(this);
                } else {
                    C56809a.m177184c("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner");
                    throw new KotlinNothingValueException();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View v14) {
            }
        }
    }
}
