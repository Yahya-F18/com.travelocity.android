package com.expedia.bookings.launch.template;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.data.template.TemplateComponentMetadata;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateOrderingUseCase.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%¢\u0006\u0004\b&\u0010'J\u001b\u0010+\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/launch/template/TemplateOrderingUseCase;", "", "Lcom/expedia/bookings/services/template/TemplateRepo;", "templateRepo", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/services/template/TemplateRepo;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/data/template/Template;", "template", "Lcom/expedia/bookings/launch/template/TemplateState;", "getTemplateState", "(Lcom/expedia/bookings/data/template/Template;)Lcom/expedia/bookings/launch/template/TemplateState;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "event", "", "", "data", "", "error", "logErrorAndReturnDefaultState", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/util/Map;Ljava/lang/Throwable;)Lcom/expedia/bookings/launch/template/TemplateState;", "Lcom/expedia/bookings/data/template/TemplateComponent;", "mabComponent", "", "Lcom/expedia/bookings/launch/template/TemplateID;", "extractOrder", "(Lcom/expedia/bookings/data/template/TemplateComponent;)Ljava/util/List;", "root", "findMabComponent", "(Lcom/expedia/bookings/data/template/TemplateComponent;)Lcom/expedia/bookings/data/template/TemplateComponent;", "getTemplateId", "()Ljava/lang/String;", "Law3/i;", "getOrder", "()Law3/i;", "Lkotlin/Function0;", "", "onSuccess", "refreshOrder", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/services/template/TemplateRepo;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "", "isSmartOrderingTnLEnabled", "Z", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TemplateOrderingUseCase {

    @NotNull
    public static final String BEX_TEMPLATE_ID = "home/home-smart-ordering-bex-v1";

    @NotNull
    public static final String CONFIG_BANDIT_ID = "banditId";

    @NotNull
    public static final String CONFIG_CAMPAIGN_ID = "campaignId";

    @NotNull
    public static final String CONFIG_PAYLOAD_ID = "payloadId";

    @NotNull
    public static final String HCOM_TEMPLATE_ID = "home/home-smart-ordering-hcom-v1";

    @NotNull
    public static final String MAB_COMPONENT = "internal-mab-component-ranking";

    @NotNull
    private final BuildConfigProvider buildConfigProvider;
    private final boolean isSmartOrderingTnLEnabled;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TemplateRepo templateRepo;
    public static final int $stable = 8;

    public TemplateOrderingUseCase(@NotNull TemplateRepo templateRepo, @NotNull BuildConfigProvider buildConfigProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(templateRepo, "templateRepo");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.templateRepo = templateRepo;
        this.buildConfigProvider = buildConfigProvider;
        this.systemEventLogger = systemEventLogger;
        this.isSmartOrderingTnLEnabled = tnLEvaluator.isVariant(TnLMVTValue.HOME_SMART_ORDERING, true);
    }

    private final List<TemplateID> extractOrder(TemplateComponent mabComponent) {
        Collection collectionM123527n;
        TemplateID next;
        List<TemplateComponent> children;
        String id4;
        if (mabComponent == null || (children = mabComponent.getChildren()) == null) {
            collectionM123527n = C41063f.m123527n();
        } else {
            List<TemplateComponent> list = children;
            collectionM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TemplateComponentMetadata metadata = ((TemplateComponent) it.next()).getMetadata();
                if (metadata == null || (id4 = metadata.getId()) == null) {
                    id4 = "";
                }
                collectionM123527n.add(id4);
            }
        }
        Collection<String> collection = collectionM123527n;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator it4 = collection.iterator();
            while (it4.hasNext()) {
                if (!TemplateOrderingUseCaseKt.getALLOWED_MODULE_IDS().contains((String) it4.next())) {
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str : collection) {
            Iterator<TemplateID> it5 = TemplateID.getEntries().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (Intrinsics.m123810e(str, next.getId())) {
                    break;
                }
            }
            TemplateID templateID = next;
            if (templateID != null) {
                arrayList.add(templateID);
            }
        }
        return arrayList;
    }

    private final TemplateComponent findMabComponent(TemplateComponent root) {
        List<TemplateComponent> children;
        if (Intrinsics.m123810e(root != null ? root.getType() : null, MAB_COMPONENT)) {
            return root;
        }
        if (root != null && (children = root.getChildren()) != null) {
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                TemplateComponent templateComponentFindMabComponent = findMabComponent((TemplateComponent) it.next());
                if (templateComponentFindMabComponent != null) {
                    return templateComponentFindMabComponent;
                }
            }
        }
        return null;
    }

    private final String getTemplateId() {
        return this.buildConfigProvider.getFlavor() == "hcom" ? HCOM_TEMPLATE_ID : BEX_TEMPLATE_ID;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemplateState getTemplateState(Template template) {
        List<TemplateComponent> components = template.getComponents();
        TemplateComponent templateComponentFindMabComponent = findMabComponent(components != null ? (TemplateComponent) CollectionsKt.m123361v0(components) : null);
        if (templateComponentFindMabComponent == null) {
            return logErrorAndReturnDefaultState$default(this, TemplateErrorSystemEvent.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("reason", "no_mab_component")), null, 4, null);
        }
        List<TemplateID> listExtractOrder = extractOrder(templateComponentFindMabComponent);
        if (listExtractOrder == null) {
            return logErrorAndReturnDefaultState$default(this, TemplateErrorSystemEvent.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("reason", "invalid_components_found")), null, 4, null);
        }
        TemplateOrder templateOrder = new TemplateOrder(listExtractOrder);
        Map<String, String> config = templateComponentFindMabComponent.getConfig();
        String str = config != null ? config.get("campaignId") : null;
        Map<String, String> config2 = templateComponentFindMabComponent.getConfig();
        String str2 = config2 != null ? config2.get(CONFIG_BANDIT_ID) : null;
        Map<String, String> config3 = templateComponentFindMabComponent.getConfig();
        return new TemplateState(templateOrder, false, str, str2, config3 != null ? config3.get(CONFIG_PAYLOAD_ID) : null, false, false, false, 226, null);
    }

    private final TemplateState logErrorAndReturnDefaultState(SystemEvent event, Map<String, String> data, Throwable error) {
        this.systemEventLogger.log(event, data, error);
        return new TemplateState(TemplateOrder.INSTANCE.m279879default(), false, null, null, null, false, false, false, 254, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateState logErrorAndReturnDefaultState$default(TemplateOrderingUseCase templateOrderingUseCase, SystemEvent systemEvent, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            map = C41077t.m123590j();
        }
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        return templateOrderingUseCase.logErrorAndReturnDefaultState(systemEvent, map, th4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean refreshOrder$lambda$2(TemplateOrderingUseCase templateOrderingUseCase, Template it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<TemplateComponent> components = it.getComponents();
        return GenericExtensionKt.isNotNull(templateOrderingUseCase.extractOrder(templateOrderingUseCase.findMabComponent(components != null ? (TemplateComponent) CollectionsKt.firstOrNull(components) : null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshOrder$lambda$3(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    @NotNull
    public final InterfaceC5604i<TemplateState> getOrder() {
        if (!this.isSmartOrderingTnLEnabled) {
            return C5608k.m25661L(new TemplateState(TemplateOrder.INSTANCE.m279879default(), false, null, null, null, false, false, false, 254, null));
        }
        final InterfaceC5604i<EGResult<Template>> interfaceC5604iLoadExternal = this.templateRepo.loadExternal(getTemplateId(), "", true);
        final InterfaceC5604i<EGResult<? extends Template>> interfaceC5604i = new InterfaceC5604i<EGResult<? extends Template>>() { // from class: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1$2 */
            public static final class C118912<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1$2", m123675f = "TemplateOrderingUseCase.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C118912.this.emit(null, this);
                    }
                }

                public C118912(InterfaceC5606j interfaceC5606j) {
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
                        boolean r0 = r6 instanceof com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1.C118912.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1$2$1 r0 = (com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1.C118912.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1$2$1 r0 = new com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        r6 = r5
                        com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                        boolean r2 = r6 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                        if (r2 != 0) goto L41
                        boolean r6 = r6 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                        if (r6 == 0) goto L4a
                    L41:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$filter$1.C118912.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends Template>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoadExternal.collect(new C118912(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        return new InterfaceC5604i<TemplateState>() { // from class: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1$2 */
            public static final class C118922<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TemplateOrderingUseCase this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1$2", m123675f = "TemplateOrderingUseCase.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C118922.this.emit(null, this);
                    }
                }

                public C118922(InterfaceC5606j interfaceC5606j, TemplateOrderingUseCase templateOrderingUseCase) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = templateOrderingUseCase;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1.C118922.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1.C118922.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r12)
                        goto L6d
                    L29:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L31:
                        kotlin.ResultKt.m122984b(r12)
                        aw3.j r12 = r10.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r11 = (com.expedia.bookings.platformfeatures.result.EGResult) r11
                        boolean r2 = r11 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                        if (r2 == 0) goto L4b
                        com.expedia.bookings.launch.template.TemplateOrderingUseCase r10 = r10.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r11 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r11
                        java.lang.Object r11 = r11.getData()
                        com.expedia.bookings.data.template.Template r11 = (com.expedia.bookings.data.template.Template) r11
                        com.expedia.bookings.launch.template.TemplateState r10 = com.expedia.bookings.launch.template.TemplateOrderingUseCase.access$getTemplateState(r10, r11)
                        goto L64
                    L4b:
                        boolean r2 = r11 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                        if (r2 == 0) goto L57
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r11 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r11
                        java.lang.Throwable r11 = r11.getThrowable()
                    L55:
                        r7 = r11
                        goto L59
                    L57:
                        r11 = 0
                        goto L55
                    L59:
                        com.expedia.bookings.launch.template.TemplateOrderingUseCase r4 = r10.this$0
                        com.expedia.bookings.launch.template.TemplateErrorSystemEvent r5 = com.expedia.bookings.launch.template.TemplateErrorSystemEvent.INSTANCE
                        r8 = 2
                        r9 = 0
                        r6 = 0
                        com.expedia.bookings.launch.template.TemplateState r10 = com.expedia.bookings.launch.template.TemplateOrderingUseCase.logErrorAndReturnDefaultState$default(r4, r5, r6, r7, r8, r9)
                    L64:
                        r0.label = r3
                        java.lang.Object r10 = r12.emit(r10, r0)
                        if (r10 != r1) goto L6d
                        return r1
                    L6d:
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.template.TemplateOrderingUseCase$getOrder$$inlined$map$1.C118922.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super TemplateState> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604i.collect(new C118922(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    public final void refreshOrder(@NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.templateRepo.refreshExternal(getTemplateId(), "", new Function1() { // from class: com.expedia.bookings.launch.template.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateOrderingUseCase.refreshOrder$lambda$2(this.f48805d, (Template) obj));
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.template.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateOrderingUseCase.refreshOrder$lambda$3(onSuccess);
            }
        });
    }
}
