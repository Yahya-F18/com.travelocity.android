package com.expedia.trips.template;

import android.content.Context;
import android.os.Bundle;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.trips.legacy.TripsTemplateViewState;
import du3.C23268a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.zy4;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: TripsTemplateFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\fJ\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u000fR \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010%R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010#R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0,8F¢\u0006\u0006\u001a\u0004\b1\u00100R\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,8F¢\u0006\u0006\u001a\u0004\b4\u00100¨\u00066"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateFragmentViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deeplinkHandler", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "", "handleDeepLinkStack", "()V", "", "shouldHandleDeepLink", "()Z", "handleDeepLink", "needToSkipTripHomeOnBackNavigation", "", "launchUrl", "Landroid/content/Context;", "context", "launchDeepLinkWebViewActivity", "(Ljava/lang/String;Landroid/content/Context;)V", "updateSaveStateHandle", "Li7/p;", "navController", "updateArgsIfRequired", "(Li7/p;)V", "Landroidx/lifecycle/s0;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "action", "Law3/e0;", "isInModalActivity", "Z", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "deeplinkStack", "deepLinkStackHandled", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "_launchDeeplink", "Law3/s0;", "launchDeeplink", "Law3/s0;", "getLaunchDeeplink", "()Law3/s0;", "getInputs", "inputs", "Lcom/expedia/trips/legacy/TripsTemplateViewState;", "getLegacyTripState", "legacyTripState", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<TripsAction> _launchDeeplink;

    @NotNull
    private final InterfaceC5597e0<TripsAction.TripsViewAction> action;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;
    private boolean deepLinkStackHandled;

    @NotNull
    private final DeepLinkActionHandler deeplinkHandler;

    @NotNull
    private final InterfaceC5597e0<List<TripsViewArgs>> deeplinkStack;
    private final boolean isInModalActivity;

    @NotNull
    private final InterfaceC5625s0<TripsAction> launchDeeplink;

    @NotNull
    private final C4135s0 savedStateHandle;

    public TripsTemplateFragmentViewModel(@NotNull C4135s0 savedStateHandle, @NotNull BuildConfigProvider buildConfigProvider, @NotNull DeepLinkActionHandler deeplinkHandler) {
        TripsAction.TripsViewAction value;
        AbstractC70099b.Companion aVar;
        String str;
        List<TripsViewArgs> value2;
        List<TripsViewArgs> deepLinkStackBuilderArgs;
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        this.savedStateHandle = savedStateHandle;
        this.buildConfigProvider = buildConfigProvider;
        this.deeplinkHandler = deeplinkHandler;
        InterfaceC5597e0<TripsAction.TripsViewAction> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.action = interfaceC5597e0M25784a;
        Boolean bool = (Boolean) savedStateHandle.m18773g("isInModalActivity");
        this.isInModalActivity = bool != null ? bool.booleanValue() : false;
        this.deeplinkStack = C5629u0.m25784a(C41063f.m123527n());
        InterfaceC5597e0<TripsAction> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._launchDeeplink = interfaceC5597e0M25784a2;
        this.launchDeeplink = C5608k.m25678b(interfaceC5597e0M25784a2);
        String str2 = (String) savedStateHandle.m18773g("actionJson");
        do {
            value = interfaceC5597e0M25784a.getValue();
            aVar = AbstractC70099b.INSTANCE;
            str = str2 == null ? "" : str2;
            aVar.getSerializersModule();
        } while (!interfaceC5597e0M25784a.compareAndSet(value, (TripsAction.TripsViewAction) aVar.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), str)));
        InterfaceC5597e0<List<TripsViewArgs>> interfaceC5597e0 = this.deeplinkStack;
        do {
            value2 = interfaceC5597e0.getValue();
            TripsAction.TripsViewAction value3 = this.action.getValue();
            deepLinkStackBuilderArgs = value3 != null ? value3.getDeepLinkStackBuilderArgs() : null;
        } while (!interfaceC5597e0.compareAndSet(value2, deepLinkStackBuilderArgs == null ? C41063f.m123527n() : deepLinkStackBuilderArgs));
        handleDeepLinkStack();
    }

    private final void handleDeepLinkStack() {
        List listT1 = CollectionsKt.m123358t1(this.deeplinkStack.getValue());
        if (this.deepLinkStackHandled || listT1.isEmpty()) {
            return;
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) C41068k.m123552M(listT1);
        InterfaceC5597e0<TripsAction> interfaceC5597e0 = this._launchDeeplink;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new TripsAction.TripsViewAction(tripsViewArgs, listT1, false, zy4.f207977h))) {
        }
    }

    @NotNull
    public final InterfaceC5625s0<TripsViewArgs> getInputs() {
        final InterfaceC5597e0<TripsAction.TripsViewAction> interfaceC5597e0 = this.action;
        return C5608k.m25683d0(new InterfaceC5604i<TripsViewArgs>() { // from class: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1$2 */
            public static final class C181162<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1$2", m123675f = "TripsTemplateFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C181162.this.emit(null, this);
                    }
                }

                public C181162(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1.C181162.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1$2$1 r0 = (com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1.C181162.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1$2$1 r0 = new com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.androidcommon.navigation.TripsAction$TripsViewAction r5 = (com.expedia.bookings.androidcommon.navigation.TripsAction.TripsViewAction) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.androidcommon.navigation.TripsViewArgs r5 = r5.getArgs()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$1.C181162.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super TripsViewArgs> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5597e0.collect(new C181162(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), null);
    }

    @NotNull
    public final InterfaceC5625s0<TripsAction> getLaunchDeeplink() {
        return this.launchDeeplink;
    }

    @NotNull
    public final InterfaceC5625s0<TripsTemplateViewState> getLegacyTripState() {
        final InterfaceC5597e0<TripsAction.TripsViewAction> interfaceC5597e0 = this.action;
        return C5608k.m25683d0(new InterfaceC5604i<TripsTemplateViewState>() { // from class: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2$2 */
            public static final class C181172<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TripsTemplateFragmentViewModel this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2$2", m123675f = "TripsTemplateFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C181172.this.emit(null, this);
                    }
                }

                public C181172(InterfaceC5606j interfaceC5606j, TripsTemplateFragmentViewModel tripsTemplateFragmentViewModel) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = tripsTemplateFragmentViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
                    /*
                        r16 = this;
                        r0 = r16
                        r1 = r18
                        boolean r2 = r1 instanceof com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2.C181172.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2$2$1 r2 = (com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2.C181172.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2$2$1 r2 = new com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L35
                        if (r4 != r5) goto L2d
                        kotlin.ResultKt.m122984b(r1)
                        goto L88
                    L2d:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L35:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r17
                        com.expedia.bookings.androidcommon.navigation.TripsAction$TripsViewAction r4 = (com.expedia.bookings.androidcommon.navigation.TripsAction.TripsViewAction) r4
                        if (r4 == 0) goto L5e
                        com.expedia.trips.legacy.TripsTemplateViewState r6 = new com.expedia.trips.legacy.TripsTemplateViewState
                        com.expedia.bookings.androidcommon.navigation.TripsViewArgs r7 = r4.getArgs()
                        java.util.List r8 = r4.getDeepLinkStackBuilderArgs()
                        com.expedia.trips.template.TripsTemplateFragmentViewModel r0 = r0.this$0
                        com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider r0 = com.expedia.trips.template.TripsTemplateFragmentViewModel.access$getBuildConfigProvider$p(r0)
                        java.lang.String r12 = r0.getVersionName()
                        r13 = 28
                        r14 = 0
                        r9 = 0
                        r10 = 0
                        r11 = 0
                        r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
                        goto L7f
                    L5e:
                        com.expedia.trips.legacy.TripsTemplateViewState r7 = new com.expedia.trips.legacy.TripsTemplateViewState
                        com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Overview r8 = new com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Overview
                        r14 = 30
                        r15 = 0
                        java.lang.String r9 = ""
                        r10 = 0
                        r11 = 0
                        r12 = 0
                        r13 = 0
                        r8.<init>(r9, r10, r11, r12, r13, r14, r15)
                        com.expedia.trips.template.TripsTemplateFragmentViewModel r0 = r0.this$0
                        com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider r0 = com.expedia.trips.template.TripsTemplateFragmentViewModel.access$getBuildConfigProvider$p(r0)
                        java.lang.String r13 = r0.getVersionName()
                        r9 = 0
                        r10 = 0
                        r11 = 0
                        r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
                        r6 = r7
                    L7f:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r6, r2)
                        if (r0 != r3) goto L88
                        return r3
                    L88:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.TripsTemplateFragmentViewModel$special$$inlined$map$2.C181172.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super TripsTemplateViewState> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5597e0.collect(new C181172(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), null);
    }

    public final void handleDeepLink() {
        this.deepLinkStackHandled = true;
    }

    /* renamed from: isInModalActivity, reason: from getter */
    public final boolean getIsInModalActivity() {
        return this.isInModalActivity;
    }

    public final void launchDeepLinkWebViewActivity(@NotNull String launchUrl, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, launchUrl, context, false, 4, null);
    }

    public final boolean needToSkipTripHomeOnBackNavigation() {
        boolean z14;
        TripsAction.TripsViewAction value = this.action.getValue();
        TripsViewArgs args = value != null ? value.getArgs() : null;
        TripsAction.TripsViewAction value2 = this.action.getValue();
        List<TripsViewArgs> deepLinkStackBuilderArgs = value2 != null ? value2.getDeepLinkStackBuilderArgs() : null;
        if (deepLinkStackBuilderArgs == null) {
            deepLinkStackBuilderArgs = C41063f.m123527n();
        }
        List<TripsViewArgs> list = deepLinkStackBuilderArgs;
        if ((list instanceof Collection) && list.isEmpty()) {
            z14 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((TripsViewArgs) it.next()) instanceof TripsViewArgs.ItemDetails) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
        }
        return ((args instanceof TripsViewArgs.Overview) && ((TripsViewArgs.Overview) args).getSkipTripHomeOnBack()) || (this.deeplinkStack.getValue().size() > 1 && !z14);
    }

    public final boolean shouldHandleDeepLink() {
        return !this.deepLinkStackHandled;
    }

    public final void updateArgsIfRequired(@NotNull C33747p navController) {
        Bundle bundleM100213d;
        Intrinsics.checkNotNullParameter(navController, "navController");
        C33744n c33744nM100249A = navController.m100249A();
        if (c33744nM100249A == null || (bundleM100213d = c33744nM100249A.getArguments()) == null || !bundleM100213d.containsKey("deepLinkStackJson")) {
            return;
        }
        navController.m100283f0();
        navController.m100267O(C9867R.id.trips_home_fragment);
    }

    public final void updateSaveStateHandle() {
        String str = (String) this.savedStateHandle.m18773g("actionJson");
        AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
        if (str == null) {
            str = "";
        }
        aVar.getSerializersModule();
        TripsAction.TripsViewAction.Companion companion = TripsAction.TripsViewAction.INSTANCE;
        TripsAction.TripsViewAction tripsViewAction = (TripsAction.TripsViewAction) aVar.mo175548b(companion.serializer(), str);
        TripsAction.TripsViewAction tripsViewActionCopy$default = TripsAction.TripsViewAction.copy$default(tripsViewAction, null, CollectionsKt.m123345n0(tripsViewAction.getDeepLinkStackBuilderArgs(), 1), false, null, 13, null);
        C4135s0 c4135s0 = this.savedStateHandle;
        aVar.getSerializersModule();
        c4135s0.m18777l("actionJson", aVar.mo175549c(companion.serializer(), tripsViewActionCopy$default));
    }
}
