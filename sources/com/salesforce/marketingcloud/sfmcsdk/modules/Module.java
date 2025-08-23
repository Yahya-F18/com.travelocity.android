package com.salesforce.marketingcloud.sfmcsdk.modules;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.sfmcsdk.InitializationState;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents;
import com.salesforce.marketingcloud.sfmcsdk.components.identity.ModuleIdentity;
import com.salesforce.marketingcloud.sfmcsdk.components.logging.SFMCSdkLogger;
import com.salesforce.marketingcloud.sfmcsdk.components.utils.NamedRunnable;
import com.salesforce.marketingcloud.sfmcsdk.modules.Module;
import com.salesforce.marketingcloud.sfmcsdk.modules.cdp.CdpModuleInterface;
import com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModule;
import com.salesforce.marketingcloud.sfmcsdk.modules.push.PushModuleInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: Module.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&J\u0006\u0010(\u001a\u00020\u001eR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0084\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/modules/Module;", "", "()V", "MODULE_INSTANCE_REQUESTS", "", "Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleReadyHandler;", "getMODULE_INSTANCE_REQUESTS$annotations", "getMODULE_INSTANCE_REQUESTS", "()Ljava/util/List;", "initializationState", "Lcom/salesforce/marketingcloud/sfmcsdk/InitializationState;", "getInitializationState", "()Lcom/salesforce/marketingcloud/sfmcsdk/InitializationState;", "setInitializationState", "(Lcom/salesforce/marketingcloud/sfmcsdk/InitializationState;)V", "module", "Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleInterface;", "getModule", "()Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleInterface;", "setModule", "(Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleInterface;)V", "name", "", "getName", "()Ljava/lang/String;", "getIdentity", "Lcom/salesforce/marketingcloud/sfmcsdk/components/identity/ModuleIdentity;", "getState", "Lorg/json/JSONObject;", "initModule", "", "context", "Landroid/content/Context;", "config", "Lcom/salesforce/marketingcloud/sfmcsdk/modules/Config;", "components", "Lcom/salesforce/marketingcloud/sfmcsdk/SFMCSdkComponents;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleReadyListener;", "requestModule", "tearDown", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class Module {

    @NotNull
    private final List<ModuleReadyHandler> MODULE_INSTANCE_REQUESTS = new ArrayList();

    @NotNull
    private InitializationState initializationState = InitializationState.NONE;
    private ModuleInterface module;

    /* compiled from: Module.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitializationState.values().length];
            try {
                iArr[InitializationState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializationState.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializationState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: Module.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014¨\u0006\u0004"}, m122960d2 = {"com/salesforce/marketingcloud/sfmcsdk/modules/Module$initModule$1", "Lcom/salesforce/marketingcloud/sfmcsdk/components/utils/NamedRunnable;", "execute", "", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.salesforce.marketingcloud.sfmcsdk.modules.Module$initModule$1 */
    public static final class C202841 extends NamedRunnable {
        final /* synthetic */ SFMCSdkComponents $components;
        final /* synthetic */ Config $config;
        final /* synthetic */ Context $context;
        final /* synthetic */ ModuleReadyListener $listener;

        /* compiled from: Module.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.salesforce.marketingcloud.sfmcsdk.modules.Module$initModule$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ModuleIdentifier.values().length];
                try {
                    iArr[ModuleIdentifier.PUSH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ModuleIdentifier.CDP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C202841(Config config, Context context, SFMCSdkComponents sFMCSdkComponents, ModuleReadyListener moduleReadyListener, String str, Object[] objArr) {
            super(str, objArr);
            this.$config = config;
            this.$context = context;
            this.$components = sFMCSdkComponents;
            this.$listener = moduleReadyListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void execute$lambda$2(C202841 this$0, Module this$1, final Config config, ModuleReadyListener listener, final ModuleInterface it) {
            ModuleInterface moduleInterface;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(config, "$config");
            Intrinsics.checkNotNullParameter(listener, "$listener");
            Intrinsics.checkNotNullParameter(it, "it");
            SFMCSdkLogger.INSTANCE.mo58708d(this$0.getName(), new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.Module$initModule$1$execute$2$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "~~ " + config.getModuleIdentifier().name() + " Module Initialization Completed ~~";
                }
            });
            int i14 = WhenMappings.$EnumSwitchMapping$0[config.getModuleIdentifier().ordinal()];
            if (i14 == 1) {
                moduleInterface = (PushModuleInterface) it;
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                moduleInterface = (CdpModuleInterface) it;
            }
            this$1.setModule(moduleInterface);
            listener.ready(it);
            this$1.setInitializationState(InitializationState.READY);
            synchronized (this$1.getMODULE_INSTANCE_REQUESTS()) {
                for (final ModuleReadyHandler moduleReadyHandler : this$1.getMODULE_INSTANCE_REQUESTS()) {
                    try {
                        moduleReadyHandler.deliverModule(it);
                    } catch (Exception e14) {
                        SFMCSdkLogger.INSTANCE.mo58709e(PushModule.TAG, e14, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.Module$initModule$1$execute$2$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final String invoke() {
                                return "Failure during module " + it + " delivery for " + moduleReadyHandler + TypeaheadConstants.DOT_VALUE;
                            }
                        });
                    }
                }
                this$1.getMODULE_INSTANCE_REQUESTS().clear();
                Unit unit = Unit.f159932a;
            }
        }

        @Override // com.salesforce.marketingcloud.sfmcsdk.components.utils.NamedRunnable
        public void execute() {
            Module.this.setInitializationState(InitializationState.INITIALIZING);
            SFMCSdkLogger sFMCSdkLogger = SFMCSdkLogger.INSTANCE;
            String name = getName();
            final Config config = this.$config;
            sFMCSdkLogger.mo58708d(name, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.Module$initModule$1$execute$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "~~ " + config.getModuleIdentifier().name() + " Module Initialization Started ~~";
                }
            });
            final Config config2 = this.$config;
            Context context = this.$context;
            SFMCSdkComponents sFMCSdkComponents = this.$components;
            final Module module = Module.this;
            final ModuleReadyListener moduleReadyListener = this.$listener;
            config2.init(context, sFMCSdkComponents, new ModuleReadyListener() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.a
                @Override // com.salesforce.marketingcloud.sfmcsdk.modules.ModuleReadyListener
                public final void ready(ModuleInterface moduleInterface) {
                    Module.C202841.execute$lambda$2(this.f69418a, module, config2, moduleReadyListener, moduleInterface);
                }
            });
        }
    }

    @NotNull
    public final ModuleIdentity getIdentity() {
        ModuleIdentity moduleIdentity;
        ModuleInterface moduleInterface = this.module;
        if (moduleInterface != null && (moduleIdentity = moduleInterface.getModuleIdentity()) != null) {
            return moduleIdentity;
        }
        throw new NotImplementedError("An operation is not implemented: Your module must implement getIdentity().");
    }

    @NotNull
    public final InitializationState getInitializationState() {
        return this.initializationState;
    }

    @NotNull
    public final List<ModuleReadyHandler> getMODULE_INSTANCE_REQUESTS() {
        return this.MODULE_INSTANCE_REQUESTS;
    }

    public final ModuleInterface getModule() {
        return this.module;
    }

    @NotNull
    public abstract String getName();

    @NotNull
    public final JSONObject getState() {
        JSONObject state;
        ModuleInterface moduleInterface = this.module;
        if (moduleInterface != null && (state = moduleInterface.getState()) != null) {
            return state;
        }
        JSONObject jSONObject = new JSONObject();
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.initializationState.ordinal()];
        JSONObject jSONObjectPut = i14 != 2 ? i14 != 3 ? jSONObject.put("INITIALIZATION_STATUS", "NOT READY") : jSONObject.put("INITIALIZATION_STATUS", "ERROR") : jSONObject.put("INITIALIZATION_STATUS", "NOT IMPLEMENTED OR NOT INITIALIZED");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "run(...)");
        return jSONObjectPut;
    }

    public final void initModule(@NotNull Context context, @NotNull Config config, @NotNull SFMCSdkComponents components, @NotNull ModuleReadyListener listener) {
        Module module;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            module = this;
        } catch (Error e14) {
            e = e14;
            module = this;
        } catch (Exception e15) {
            e = e15;
            module = this;
        }
        try {
            components.getExecutors().getDiskIO().execute(module.new C202841(config, context, components, listener, config.getModuleIdentifier().name() + "_init_thread", new Object[0]));
        } catch (Error e16) {
            e = e16;
            SFMCSdkLogger.INSTANCE.mo58711w(module.getName(), e, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.Module.initModule.3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "An error occurred while initializing module " + Module.this;
                }
            });
        } catch (Exception e17) {
            e = e17;
            SFMCSdkLogger.INSTANCE.mo58711w(module.getName(), e, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.Module.initModule.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "An exception occurred while initializing module " + Module.this;
                }
            });
        }
    }

    public final void requestModule(@NotNull ModuleReadyListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final ModuleReadyHandler moduleReadyHandler = new ModuleReadyHandler(listener);
        synchronized (this.MODULE_INSTANCE_REQUESTS) {
            if (WhenMappings.$EnumSwitchMapping$0[this.initializationState.ordinal()] == 1) {
                try {
                    ModuleInterface moduleInterface = this.module;
                    if (moduleInterface != null) {
                        moduleReadyHandler.deliverModule(moduleInterface);
                        Unit unit = Unit.f159932a;
                    }
                } catch (Exception e14) {
                    SFMCSdkLogger.INSTANCE.mo58709e(PushModule.TAG, e14, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.modules.Module$requestModule$1$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Failure during requestPush() delivery for " + moduleReadyHandler + TypeaheadConstants.DOT_VALUE;
                        }
                    });
                    Unit unit2 = Unit.f159932a;
                }
            } else {
                this.MODULE_INSTANCE_REQUESTS.add(moduleReadyHandler);
            }
        }
    }

    public final void setInitializationState(@NotNull InitializationState initializationState) {
        Intrinsics.checkNotNullParameter(initializationState, "<set-?>");
        this.initializationState = initializationState;
    }

    public final void setModule(ModuleInterface moduleInterface) {
        this.module = moduleInterface;
    }

    public final void tearDown() {
        this.MODULE_INSTANCE_REQUESTS.clear();
        this.module = null;
        this.initializationState = InitializationState.NONE;
    }

    public static /* synthetic */ void getMODULE_INSTANCE_REQUESTS$annotations() {
    }
}
