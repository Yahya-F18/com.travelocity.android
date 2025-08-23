package f22;

import androidx.view.AbstractC4086d1;
import b22.AbstractC5880b;
import b22.InterfaceC5881c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import f22.C26299c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import y12.C84650t;
import y12.ClientSideAnalytics;
import y12.ModalConfig;
import y12.RandomAccessAPIData;
import y12.SignalEvent;
import y12.TemplateComponent;

/* compiled from: RandomAccessOneViewModelImp.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R2\u00107\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f03j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f`48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R2\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001903j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019`48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106¨\u0006>"}, m122960d2 = {"Lf22/c;", "Landroidx/lifecycle/d1;", "Lf22/a;", "Ltz2/v;", "tracking", "Ly12/m0;", "templateData", "Lvj0/d;", "signalProvider", "Lb22/c;", "fastTrackActionHandler", "<init>", "(Ltz2/v;Ly12/m0;Lvj0/d;Lb22/c;)V", "", "componentId", "Ly12/u0;", "resolve", "(Ljava/lang/String;)Ly12/u0;", "u", "()Ly12/u0;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "Ly12/g;", "event", "q0", "(Ly12/g;)V", "onClear", "()V", "s3", "(Ly12/m0;)V", "subscribeToSignals", "Ly12/t;", "signal", "r3", "(Ly12/t;)V", "templateComponent", "t3", "(Ly12/u0;)V", "d", "Ltz2/v;", "e", "Lvj0/d;", PhoneLaunchActivity.TAG, "Lb22/c;", "Lxv3/b2;", "g", "Lxv3/b2;", "job", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "viewsSet", "", "i", "Ljava/util/List;", "viewsSetFlat", "j", "signalAnalytics", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f22.c */
/* loaded from: classes19.dex */
public final class C26299c extends AbstractC4086d1 implements InterfaceC26297a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC5881c fastTrackActionHandler;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public HashMap<String, TemplateComponent> viewsSet;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<TemplateComponent> viewsSetFlat;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public HashMap<String, ClientSideAnalytics> signalAnalytics;

    /* compiled from: RandomAccessOneViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.fastTrack.ui.viewModel.RandomAccessOneViewModelImp$subscribeToSignals$1$1", m123675f = "RandomAccessOneViewModelImp.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f22.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95380d;

        /* renamed from: e */
        public /* synthetic */ Object f95381e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* renamed from: n */
        public static final Unit m78044n(C26299c c26299c, C84650t c84650t) {
            c26299c.m78040r3(c84650t);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C26299c.this.new a(continuation);
            aVar.f95381e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f95380d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f95381e;
            C26299c c26299c = C26299c.this;
            InterfaceC77835d interfaceC77835d = c26299c.signalProvider;
            KClass kClassM123839c = Reflection.m123839c(C84650t.class);
            final C26299c c26299c2 = C26299c.this;
            c26299c.job = InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: f22.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26299c.a.m78044n(c26299c2, (C84650t) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C26299c(@NotNull InterfaceC74590v tracking, @NotNull RandomAccessAPIData templateData, @NotNull InterfaceC77835d signalProvider, InterfaceC5881c interfaceC5881c) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.tracking = tracking;
        this.signalProvider = signalProvider;
        this.fastTrackActionHandler = interfaceC5881c;
        this.viewsSet = new HashMap<>();
        this.viewsSetFlat = new ArrayList();
        this.signalAnalytics = new HashMap<>();
        m78041s3(templateData);
    }

    @Override // f22.InterfaceC26297a
    public void onAction(@NotNull AbstractC5880b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC5881c interfaceC5881c = this.fastTrackActionHandler;
        if (interfaceC5881c != null) {
            interfaceC5881c.onAction(action);
        }
    }

    @Override // f22.InterfaceC26297a
    public void onClear() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
    }

    @Override // f22.InterfaceC26297a
    /* renamed from: q0 */
    public void mo78035q0(@NotNull ClientSideAnalytics event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC74590v interfaceC74590v = this.tracking;
        String referrerId = event.getReferrerId();
        String linkName = event.getLinkName();
        vr0 eventType = event.getEventType();
        interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.name() : null, event.m266317e());
    }

    /* renamed from: r3 */
    public final void m78040r3(C84650t signal) {
        ClientSideAnalytics clientSideAnalytics = this.signalAnalytics.get(signal.getTopic());
        if (clientSideAnalytics != null) {
            mo78035q0(clientSideAnalytics);
        }
    }

    @Override // f22.InterfaceC26297a
    public TemplateComponent resolve(@NotNull String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return this.viewsSet.get(componentId);
    }

    /* renamed from: s3 */
    public final void m78041s3(RandomAccessAPIData templateData) {
        String id4;
        y12.Metadata metadata = templateData.getRandomAccessOne().getMetadata();
        if (metadata != null && (id4 = metadata.getId()) != null) {
            onAction(new AbstractC5880b.OnTemplateFetched(id4));
        }
        for (TemplateComponent templateComponent : templateData.getRandomAccessOne().m266371a()) {
            m78042t3(templateComponent);
            ModalConfig modal = templateComponent.getElement().getConfig().getModal();
            if (modal != null) {
                m78042t3(TemplateComponent.m266411b(templateComponent, modal.getModalId().getId(), null, null, 6, null));
            }
        }
        y12.Metadata metadata2 = templateData.getRandomAccessOne().getMetadata();
        if (metadata2 != null) {
            List<SignalEvent> listM266345c = metadata2.m266345c();
            if (listM266345c != null) {
                for (SignalEvent signalEvent : listM266345c) {
                    this.signalAnalytics.put(signalEvent.getId(), signalEvent.getSuccessEvent());
                }
            }
            if (this.signalAnalytics.isEmpty()) {
                return;
            }
            subscribeToSignals();
        }
    }

    public final void subscribeToSignals() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new a(null), 3, null);
    }

    /* renamed from: t3 */
    public final void m78042t3(TemplateComponent templateComponent) {
        this.viewsSet.put(templateComponent.getId(), templateComponent);
        this.viewsSetFlat.add(templateComponent);
    }

    @Override // f22.InterfaceC26297a
    /* renamed from: u */
    public TemplateComponent mo78036u() {
        return (TemplateComponent) CollectionsKt.firstOrNull(this.viewsSetFlat);
    }
}
